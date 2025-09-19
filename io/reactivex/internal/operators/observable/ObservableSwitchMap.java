package io.reactivex.internal.operators.observable;

import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Function;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.fuseable.QueueDisposable;
import io.reactivex.internal.fuseable.SimpleQueue;
import io.reactivex.internal.queue.SpscLinkedArrayQueue;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

public final class ObservableSwitchMap<T, R> extends AbstractObservableWithUpstream<T, R> {
   final int bufferSize;
   final boolean delayErrors;
   final Function<? super T, ? extends ObservableSource<? extends R>> mapper;

   public ObservableSwitchMap(ObservableSource<T> var1, Function<? super T, ? extends ObservableSource<? extends R>> var2, int var3, boolean var4) {
      super(var1);
      this.mapper = var2;
      this.bufferSize = var3;
      this.delayErrors = var4;
   }

   public void subscribeActual(Observer<? super R> var1) {
      if (!ObservableScalarXMap.tryScalarXMapSubscribe(this.source, var1, this.mapper)) {
         this.source.subscribe(new SwitchMapObserver(var1, this.mapper, this.bufferSize, this.delayErrors));
      }
   }

   static final class SwitchMapInnerObserver<T, R> extends AtomicReference<Disposable> implements Observer<R> {
      private static final long serialVersionUID = 3837284832786408377L;
      final int bufferSize;
      volatile boolean done;
      final long index;
      final SwitchMapObserver<T, R> parent;
      volatile SimpleQueue<R> queue;

      SwitchMapInnerObserver(SwitchMapObserver<T, R> var1, long var2, int var4) {
         this.parent = var1;
         this.index = var2;
         this.bufferSize = var4;
      }

      public void cancel() {
         DisposableHelper.dispose(this);
      }

      public void onComplete() {
         if (this.index == this.parent.unique) {
            this.done = true;
            this.parent.drain();
         }

      }

      public void onError(Throwable var1) {
         this.parent.innerError(this, var1);
      }

      public void onNext(R var1) {
         if (this.index == this.parent.unique) {
            if (var1 != null) {
               this.queue.offer(var1);
            }

            this.parent.drain();
         }

      }

      public void onSubscribe(Disposable var1) {
         if (DisposableHelper.setOnce(this, var1)) {
            if (var1 instanceof QueueDisposable) {
               QueueDisposable var3 = (QueueDisposable)var1;
               int var2 = var3.requestFusion(7);
               if (var2 == 1) {
                  this.queue = var3;
                  this.done = true;
                  this.parent.drain();
                  return;
               }

               if (var2 == 2) {
                  this.queue = var3;
                  return;
               }
            }

            this.queue = new SpscLinkedArrayQueue(this.bufferSize);
         }

      }
   }

   static final class SwitchMapObserver<T, R> extends AtomicInteger implements Observer<T>, Disposable {
      static final SwitchMapInnerObserver<Object, Object> CANCELLED;
      private static final long serialVersionUID = -3491074160481096299L;
      final AtomicReference<SwitchMapInnerObserver<T, R>> active = new AtomicReference();
      final int bufferSize;
      volatile boolean cancelled;
      final boolean delayErrors;
      volatile boolean done;
      final Observer<? super R> downstream;
      final AtomicThrowable errors;
      final Function<? super T, ? extends ObservableSource<? extends R>> mapper;
      volatile long unique;
      Disposable upstream;

      static {
         SwitchMapInnerObserver var0 = new SwitchMapInnerObserver((SwitchMapObserver)null, -1L, 1);
         CANCELLED = var0;
         var0.cancel();
      }

      SwitchMapObserver(Observer<? super R> var1, Function<? super T, ? extends ObservableSource<? extends R>> var2, int var3, boolean var4) {
         this.downstream = var1;
         this.mapper = var2;
         this.bufferSize = var3;
         this.delayErrors = var4;
         this.errors = new AtomicThrowable();
      }

      public void dispose() {
         if (!this.cancelled) {
            this.cancelled = true;
            this.upstream.dispose();
            this.disposeInner();
         }

      }

      void disposeInner() {
         SwitchMapInnerObserver var2 = (SwitchMapInnerObserver)this.active.get();
         SwitchMapInnerObserver var1 = CANCELLED;
         if (var2 != var1) {
            var2 = (SwitchMapInnerObserver)this.active.getAndSet(var1);
            if (var2 != var1 && var2 != null) {
               var2.cancel();
            }
         }

      }

      void drain() {
         if (this.getAndIncrement() == 0) {
            Observer var7 = this.downstream;
            AtomicReference var9 = this.active;
            boolean var4 = this.delayErrors;
            int var2 = 1;

            while(true) {
               while(!this.cancelled) {
                  boolean var1;
                  if (this.done) {
                     if (var9.get() == null) {
                        var1 = true;
                     } else {
                        var1 = false;
                     }

                     if (var4) {
                        if (var1) {
                           Throwable var6 = (Throwable)this.errors.get();
                           if (var6 != null) {
                              var7.onError(var6);
                           } else {
                              var7.onComplete();
                           }

                           return;
                        }
                     } else {
                        if ((Throwable)this.errors.get() != null) {
                           var7.onError(this.errors.terminate());
                           return;
                        }

                        if (var1) {
                           var7.onComplete();
                           return;
                        }
                     }
                  }

                  SwitchMapInnerObserver var8 = (SwitchMapInnerObserver)var9.get();
                  if (var8 != null) {
                     SimpleQueue var10 = var8.queue;
                     if (var10 != null) {
                        boolean var5;
                        if (var8.done) {
                           var5 = var10.isEmpty();
                           if (var4) {
                              if (var5) {
                                 var9.compareAndSet(var8, (Object)null);
                                 continue;
                              }
                           } else {
                              if ((Throwable)this.errors.get() != null) {
                                 var7.onError(this.errors.terminate());
                                 return;
                              }

                              if (var5) {
                                 var9.compareAndSet(var8, (Object)null);
                                 continue;
                              }
                           }
                        }

                        var1 = false;

                        label232: {
                           while(true) {
                              if (this.cancelled) {
                                 return;
                              }

                              if (var8 != var9.get()) {
                                 break;
                              }

                              if (!var4 && (Throwable)this.errors.get() != null) {
                                 var7.onError(this.errors.terminate());
                                 return;
                              }

                              var5 = var8.done;

                              Object var14;
                              try {
                                 var14 = var10.poll();
                              } catch (Throwable var12) {
                                 label248: {
                                    Exceptions.throwIfFatal(var12);
                                    this.errors.addThrowable(var12);
                                    var9.compareAndSet(var8, (Object)null);
                                    if (!var4) {
                                       this.disposeInner();
                                       this.upstream.dispose();
                                       this.done = true;
                                    } else {
                                       var8.cancel();
                                    }

                                    var14 = null;
                                    var1 = true;
                                    break label248;
                                 }
                              }

                              boolean var3;
                              if (var14 == null) {
                                 var3 = true;
                              } else {
                                 var3 = false;
                              }

                              if (var5 && var3) {
                                 var9.compareAndSet(var8, (Object)null);
                                 break;
                              }

                              if (var3) {
                                 break label232;
                              }

                              var7.onNext(var14);
                           }

                           var1 = true;
                        }

                        if (var1) {
                           continue;
                        }
                     }
                  }

                  int var13 = this.addAndGet(-var2);
                  var2 = var13;
                  if (var13 == 0) {
                     return;
                  }
               }

               return;
            }
         }
      }

      void innerError(SwitchMapInnerObserver<T, R> var1, Throwable var2) {
         if (var1.index == this.unique && this.errors.addThrowable(var2)) {
            if (!this.delayErrors) {
               this.upstream.dispose();
               this.done = true;
            }

            var1.done = true;
            this.drain();
         } else {
            RxJavaPlugins.onError(var2);
         }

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
         if (!this.done && this.errors.addThrowable(var1)) {
            if (!this.delayErrors) {
               this.disposeInner();
            }

            this.done = true;
            this.drain();
         } else {
            RxJavaPlugins.onError(var1);
         }

      }

      public void onNext(T var1) {
         long var2 = this.unique + 1L;
         this.unique = var2;
         SwitchMapInnerObserver var4 = (SwitchMapInnerObserver)this.active.get();
         if (var4 != null) {
            var4.cancel();
         }

         ObservableSource var5;
         try {
            var5 = (ObservableSource)ObjectHelper.requireNonNull(this.mapper.apply(var1), "The ObservableSource returned is null");
         } catch (Throwable var7) {
            Exceptions.throwIfFatal(var7);
            this.upstream.dispose();
            this.onError(var7);
            return;
         }

         SwitchMapInnerObserver var8 = new SwitchMapInnerObserver(this, var2, this.bufferSize);

         while(true) {
            var4 = (SwitchMapInnerObserver)this.active.get();
            if (var4 == CANCELLED) {
               break;
            }

            if (this.active.compareAndSet(var4, var8)) {
               var5.subscribe(var8);
               break;
            }
         }

      }

      public void onSubscribe(Disposable var1) {
         if (DisposableHelper.validate(this.upstream, var1)) {
            this.upstream = var1;
            this.downstream.onSubscribe(this);
         }

      }
   }
}
