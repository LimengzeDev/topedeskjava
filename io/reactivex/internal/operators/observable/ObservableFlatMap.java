package io.reactivex.internal.operators.observable;

import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Function;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.fuseable.QueueDisposable;
import io.reactivex.internal.fuseable.SimplePlainQueue;
import io.reactivex.internal.fuseable.SimpleQueue;
import io.reactivex.internal.queue.SpscArrayQueue;
import io.reactivex.internal.queue.SpscLinkedArrayQueue;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.ArrayDeque;
import java.util.Queue;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

public final class ObservableFlatMap<T, U> extends AbstractObservableWithUpstream<T, U> {
   final int bufferSize;
   final boolean delayErrors;
   final Function<? super T, ? extends ObservableSource<? extends U>> mapper;
   final int maxConcurrency;

   public ObservableFlatMap(ObservableSource<T> var1, Function<? super T, ? extends ObservableSource<? extends U>> var2, boolean var3, int var4, int var5) {
      super(var1);
      this.mapper = var2;
      this.delayErrors = var3;
      this.maxConcurrency = var4;
      this.bufferSize = var5;
   }

   public void subscribeActual(Observer<? super U> var1) {
      if (!ObservableScalarXMap.tryScalarXMapSubscribe(this.source, var1, this.mapper)) {
         this.source.subscribe(new MergeObserver(var1, this.mapper, this.delayErrors, this.maxConcurrency, this.bufferSize));
      }
   }

   static final class InnerObserver<T, U> extends AtomicReference<Disposable> implements Observer<U> {
      private static final long serialVersionUID = -4606175640614850599L;
      volatile boolean done;
      int fusionMode;
      final long id;
      final MergeObserver<T, U> parent;
      volatile SimpleQueue<U> queue;

      InnerObserver(MergeObserver<T, U> var1, long var2) {
         this.id = var2;
         this.parent = var1;
      }

      public void dispose() {
         DisposableHelper.dispose(this);
      }

      public void onComplete() {
         this.done = true;
         this.parent.drain();
      }

      public void onError(Throwable var1) {
         if (this.parent.errors.addThrowable(var1)) {
            if (!this.parent.delayErrors) {
               this.parent.disposeAll();
            }

            this.done = true;
            this.parent.drain();
         } else {
            RxJavaPlugins.onError(var1);
         }

      }

      public void onNext(U var1) {
         if (this.fusionMode == 0) {
            this.parent.tryEmit(var1, this);
         } else {
            this.parent.drain();
         }

      }

      public void onSubscribe(Disposable var1) {
         if (DisposableHelper.setOnce(this, var1) && var1 instanceof QueueDisposable) {
            QueueDisposable var3 = (QueueDisposable)var1;
            int var2 = var3.requestFusion(7);
            if (var2 == 1) {
               this.fusionMode = var2;
               this.queue = var3;
               this.done = true;
               this.parent.drain();
               return;
            }

            if (var2 == 2) {
               this.fusionMode = var2;
               this.queue = var3;
            }
         }

      }
   }

   static final class MergeObserver<T, U> extends AtomicInteger implements Disposable, Observer<T> {
      static final InnerObserver<?, ?>[] CANCELLED = new InnerObserver[0];
      static final InnerObserver<?, ?>[] EMPTY = new InnerObserver[0];
      private static final long serialVersionUID = -2117620485640801370L;
      final int bufferSize;
      volatile boolean cancelled;
      final boolean delayErrors;
      volatile boolean done;
      final Observer<? super U> downstream;
      final AtomicThrowable errors = new AtomicThrowable();
      long lastId;
      int lastIndex;
      final Function<? super T, ? extends ObservableSource<? extends U>> mapper;
      final int maxConcurrency;
      final AtomicReference<InnerObserver<?, ?>[]> observers;
      volatile SimplePlainQueue<U> queue;
      Queue<ObservableSource<? extends U>> sources;
      long uniqueId;
      Disposable upstream;
      int wip;

      MergeObserver(Observer<? super U> var1, Function<? super T, ? extends ObservableSource<? extends U>> var2, boolean var3, int var4, int var5) {
         this.downstream = var1;
         this.mapper = var2;
         this.delayErrors = var3;
         this.maxConcurrency = var4;
         this.bufferSize = var5;
         if (var4 != Integer.MAX_VALUE) {
            this.sources = new ArrayDeque(var4);
         }

         this.observers = new AtomicReference(EMPTY);
      }

      boolean addInner(InnerObserver<T, U> var1) {
         InnerObserver[] var3;
         InnerObserver[] var4;
         do {
            var3 = (InnerObserver[])this.observers.get();
            if (var3 == CANCELLED) {
               var1.dispose();
               return false;
            }

            int var2 = var3.length;
            var4 = new InnerObserver[var2 + 1];
            System.arraycopy(var3, 0, var4, 0, var2);
            var4[var2] = var1;
         } while(!this.observers.compareAndSet(var3, var4));

         return true;
      }

      boolean checkTerminate() {
         if (this.cancelled) {
            return true;
         } else {
            Throwable var1 = (Throwable)this.errors.get();
            if (!this.delayErrors && var1 != null) {
               this.disposeAll();
               var1 = this.errors.terminate();
               if (var1 != ExceptionHelper.TERMINATED) {
                  this.downstream.onError(var1);
               }

               return true;
            } else {
               return false;
            }
         }
      }

      public void dispose() {
         if (!this.cancelled) {
            this.cancelled = true;
            if (this.disposeAll()) {
               Throwable var1 = this.errors.terminate();
               if (var1 != null && var1 != ExceptionHelper.TERMINATED) {
                  RxJavaPlugins.onError(var1);
               }
            }
         }

      }

      boolean disposeAll() {
         this.upstream.dispose();
         InnerObserver[] var4 = (InnerObserver[])this.observers.get();
         InnerObserver[] var3 = CANCELLED;
         int var1 = 0;
         if (var4 != var3) {
            var4 = (InnerObserver[])this.observers.getAndSet(var3);
            if (var4 != var3) {
               for(int var2 = var4.length; var1 < var2; ++var1) {
                  var4[var1].dispose();
               }

               return true;
            }
         }

         return false;
      }

      void drain() {
         if (this.getAndIncrement() == 0) {
            this.drainLoop();
         }

      }

      void drainLoop() {
         // $FF: Couldn't be decompiled
      }

      public boolean isDisposed() {
         return this.cancelled;
      }

      public void onComplete() {
         if (!this.done) {
            this.done = true;
            this.drain();
         }
      }

      public void onError(Throwable var1) {
         if (this.done) {
            RxJavaPlugins.onError(var1);
         } else {
            if (this.errors.addThrowable(var1)) {
               this.done = true;
               this.drain();
            } else {
               RxJavaPlugins.onError(var1);
            }

         }
      }

      public void onNext(T var1) {
         if (!this.done) {
            ObservableSource var23;
            try {
               var23 = (ObservableSource)ObjectHelper.requireNonNull(this.mapper.apply(var1), "The mapper returned a null ObservableSource");
            } catch (Throwable var19) {
               Exceptions.throwIfFatal(var19);
               this.upstream.dispose();
               this.onError(var19);
               return;
            }

            Throwable var10000;
            boolean var10001;
            label235: {
               if (this.maxConcurrency != Integer.MAX_VALUE) {
                  synchronized(this){}

                  int var2;
                  try {
                     var2 = this.wip;
                     if (var2 == this.maxConcurrency) {
                        this.sources.offer(var23);
                        return;
                     }
                  } catch (Throwable var22) {
                     var10000 = var22;
                     var10001 = false;
                     break label235;
                  }

                  try {
                     this.wip = var2 + 1;
                  } catch (Throwable var21) {
                     var10000 = var21;
                     var10001 = false;
                     break label235;
                  }
               }

               this.subscribeInner(var23);
               return;
            }

            while(true) {
               Throwable var24 = var10000;

               try {
                  throw var24;
               } catch (Throwable var20) {
                  var10000 = var20;
                  var10001 = false;
                  continue;
               }
            }
         }
      }

      public void onSubscribe(Disposable var1) {
         if (DisposableHelper.validate(this.upstream, var1)) {
            this.upstream = var1;
            this.downstream.onSubscribe(this);
         }

      }

      void removeInner(InnerObserver<T, U> var1) {
         InnerObserver[] var6;
         InnerObserver[] var7;
         do {
            var7 = (InnerObserver[])this.observers.get();
            int var5 = var7.length;
            if (var5 == 0) {
               return;
            }

            byte var4 = -1;
            int var2 = 0;

            int var3;
            while(true) {
               var3 = var4;
               if (var2 >= var5) {
                  break;
               }

               if (var7[var2] == var1) {
                  var3 = var2;
                  break;
               }

               ++var2;
            }

            if (var3 < 0) {
               return;
            }

            if (var5 == 1) {
               var6 = EMPTY;
            } else {
               var6 = new InnerObserver[var5 - 1];
               System.arraycopy(var7, 0, var6, 0, var3);
               System.arraycopy(var7, var3 + 1, var6, var3, var5 - var3 - 1);
            }
         } while(!this.observers.compareAndSet(var7, var6));

      }

      void subscribeInner(ObservableSource<? extends U> var1) {
         while(true) {
            if (var1 instanceof Callable) {
               if (!this.tryEmitScalar((Callable)var1) || this.maxConcurrency == Integer.MAX_VALUE) {
                  break;
               }

               boolean var2 = false;
               synchronized(this){}

               label300: {
                  Throwable var10000;
                  boolean var10001;
                  label301: {
                     try {
                        var1 = (ObservableSource)this.sources.poll();
                     } catch (Throwable var25) {
                        var10000 = var25;
                        var10001 = false;
                        break label301;
                     }

                     if (var1 == null) {
                        try {
                           --this.wip;
                        } catch (Throwable var24) {
                           var10000 = var24;
                           var10001 = false;
                           break label301;
                        }

                        var2 = true;
                     }

                     label282:
                     try {
                        break label300;
                     } catch (Throwable var23) {
                        var10000 = var23;
                        var10001 = false;
                        break label282;
                     }
                  }

                  while(true) {
                     Throwable var26 = var10000;

                     try {
                        throw var26;
                     } catch (Throwable var22) {
                        var10000 = var22;
                        var10001 = false;
                        continue;
                     }
                  }
               }

               if (!var2) {
                  continue;
               }

               this.drain();
               break;
            }

            long var3 = (long)(this.uniqueId++);
            InnerObserver var5 = new InnerObserver(this, var3);
            if (this.addInner(var5)) {
               var1.subscribe(var5);
            }
            break;
         }

      }

      void tryEmit(U var1, InnerObserver<T, U> var2) {
         if (this.get() == 0 && this.compareAndSet(0, 1)) {
            this.downstream.onNext(var1);
            if (this.decrementAndGet() == 0) {
               return;
            }
         } else {
            SimpleQueue var4 = var2.queue;
            Object var3 = var4;
            if (var4 == null) {
               var3 = new SpscLinkedArrayQueue(this.bufferSize);
               var2.queue = (SimpleQueue)var3;
            }

            ((SimpleQueue)var3).offer(var1);
            if (this.getAndIncrement() != 0) {
               return;
            }
         }

         this.drainLoop();
      }

      boolean tryEmitScalar(Callable<? extends U> var1) {
         Object var3;
         try {
            var3 = var1.call();
         } catch (Throwable var5) {
            Exceptions.throwIfFatal(var5);
            this.errors.addThrowable(var5);
            this.drain();
            return true;
         }

         if (var3 == null) {
            return true;
         } else {
            if (this.get() == 0 && this.compareAndSet(0, 1)) {
               this.downstream.onNext(var3);
               if (this.decrementAndGet() == 0) {
                  return true;
               }
            } else {
               SimplePlainQueue var2 = this.queue;
               Object var6 = var2;
               if (var2 == null) {
                  if (this.maxConcurrency == Integer.MAX_VALUE) {
                     var6 = new SpscLinkedArrayQueue(this.bufferSize);
                  } else {
                     var6 = new SpscArrayQueue(this.maxConcurrency);
                  }

                  this.queue = (SimplePlainQueue)var6;
               }

               if (!((SimplePlainQueue)var6).offer(var3)) {
                  this.onError(new IllegalStateException("Scalar queue full?!"));
                  return true;
               }

               if (this.getAndIncrement() != 0) {
                  return false;
               }
            }

            this.drainLoop();
            return true;
         }
      }
   }
}
