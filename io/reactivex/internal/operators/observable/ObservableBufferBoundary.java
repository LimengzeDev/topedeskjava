package io.reactivex.internal.operators.observable;

import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Function;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.queue.SpscLinkedArrayQueue;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

public final class ObservableBufferBoundary<T, U extends Collection<? super T>, Open, Close> extends AbstractObservableWithUpstream<T, U> {
   final Function<? super Open, ? extends ObservableSource<? extends Close>> bufferClose;
   final ObservableSource<? extends Open> bufferOpen;
   final Callable<U> bufferSupplier;

   public ObservableBufferBoundary(ObservableSource<T> var1, ObservableSource<? extends Open> var2, Function<? super Open, ? extends ObservableSource<? extends Close>> var3, Callable<U> var4) {
      super(var1);
      this.bufferOpen = var2;
      this.bufferClose = var3;
      this.bufferSupplier = var4;
   }

   protected void subscribeActual(Observer<? super U> var1) {
      BufferBoundaryObserver var2 = new BufferBoundaryObserver(var1, this.bufferOpen, this.bufferClose, this.bufferSupplier);
      var1.onSubscribe(var2);
      this.source.subscribe(var2);
   }

   static final class BufferBoundaryObserver<T, C extends Collection<? super T>, Open, Close> extends AtomicInteger implements Observer<T>, Disposable {
      private static final long serialVersionUID = -8466418554264089604L;
      final Function<? super Open, ? extends ObservableSource<? extends Close>> bufferClose;
      final ObservableSource<? extends Open> bufferOpen;
      final Callable<C> bufferSupplier;
      Map<Long, C> buffers;
      volatile boolean cancelled;
      volatile boolean done;
      final Observer<? super C> downstream;
      final AtomicThrowable errors;
      long index;
      final CompositeDisposable observers;
      final SpscLinkedArrayQueue<C> queue;
      final AtomicReference<Disposable> upstream;

      BufferBoundaryObserver(Observer<? super C> var1, ObservableSource<? extends Open> var2, Function<? super Open, ? extends ObservableSource<? extends Close>> var3, Callable<C> var4) {
         this.downstream = var1;
         this.bufferSupplier = var4;
         this.bufferOpen = var2;
         this.bufferClose = var3;
         this.queue = new SpscLinkedArrayQueue(Observable.bufferSize());
         this.observers = new CompositeDisposable();
         this.upstream = new AtomicReference();
         this.buffers = new LinkedHashMap();
         this.errors = new AtomicThrowable();
      }

      void boundaryError(Disposable var1, Throwable var2) {
         DisposableHelper.dispose(this.upstream);
         this.observers.delete(var1);
         this.onError(var2);
      }

      void close(BufferCloseObserver<T, C> var1, long var2) {
         this.observers.delete(var1);
         boolean var4;
         if (this.observers.size() == 0) {
            DisposableHelper.dispose(this.upstream);
            var4 = true;
         } else {
            var4 = false;
         }

         synchronized(this){}

         Throwable var10000;
         boolean var10001;
         label221: {
            Map var25;
            try {
               var25 = this.buffers;
            } catch (Throwable var24) {
               var10000 = var24;
               var10001 = false;
               break label221;
            }

            if (var25 == null) {
               label214:
               try {
                  return;
               } catch (Throwable var22) {
                  var10000 = var22;
                  var10001 = false;
                  break label214;
               }
            } else {
               label226: {
                  try {
                     this.queue.offer(var25.remove(var2));
                  } catch (Throwable var23) {
                     var10000 = var23;
                     var10001 = false;
                     break label226;
                  }

                  if (var4) {
                     this.done = true;
                  }

                  this.drain();
                  return;
               }
            }
         }

         while(true) {
            Throwable var26 = var10000;

            try {
               throw var26;
            } catch (Throwable var21) {
               var10000 = var21;
               var10001 = false;
               continue;
            }
         }
      }

      public void dispose() {
         // $FF: Couldn't be decompiled
      }

      void drain() {
         if (this.getAndIncrement() == 0) {
            Observer var6 = this.downstream;
            SpscLinkedArrayQueue var5 = this.queue;
            int var1 = 1;

            while(!this.cancelled) {
               boolean var3 = this.done;
               if (var3 && this.errors.get() != null) {
                  var5.clear();
                  var6.onError(this.errors.terminate());
                  return;
               }

               Collection var4 = (Collection)var5.poll();
               boolean var2;
               if (var4 == null) {
                  var2 = true;
               } else {
                  var2 = false;
               }

               if (var3 && var2) {
                  var6.onComplete();
                  return;
               }

               if (var2) {
                  int var7 = this.addAndGet(-var1);
                  var1 = var7;
                  if (var7 == 0) {
                     return;
                  }
               } else {
                  var6.onNext(var4);
               }
            }

            var5.clear();
         }
      }

      public boolean isDisposed() {
         return DisposableHelper.isDisposed((Disposable)this.upstream.get());
      }

      public void onComplete() {
         this.observers.dispose();
         synchronized(this){}

         Throwable var10000;
         boolean var10001;
         label361: {
            Map var1;
            try {
               var1 = this.buffers;
            } catch (Throwable var44) {
               var10000 = var44;
               var10001 = false;
               break label361;
            }

            if (var1 == null) {
               label344:
               try {
                  return;
               } catch (Throwable var40) {
                  var10000 = var40;
                  var10001 = false;
                  break label344;
               }
            } else {
               label365: {
                  Iterator var2;
                  try {
                     var2 = var1.values().iterator();
                  } catch (Throwable var42) {
                     var10000 = var42;
                     var10001 = false;
                     break label365;
                  }

                  while(true) {
                     try {
                        if (!var2.hasNext()) {
                           break;
                        }

                        Collection var45 = (Collection)var2.next();
                        this.queue.offer(var45);
                     } catch (Throwable var43) {
                        var10000 = var43;
                        var10001 = false;
                        break label365;
                     }
                  }

                  try {
                     this.buffers = null;
                  } catch (Throwable var41) {
                     var10000 = var41;
                     var10001 = false;
                     break label365;
                  }

                  this.done = true;
                  this.drain();
                  return;
               }
            }
         }

         while(true) {
            Throwable var46 = var10000;

            try {
               throw var46;
            } catch (Throwable var39) {
               var10000 = var39;
               var10001 = false;
               continue;
            }
         }
      }

      public void onError(Throwable param1) {
         // $FF: Couldn't be decompiled
      }

      public void onNext(T var1) {
         synchronized(this){}

         Throwable var10000;
         boolean var10001;
         label348: {
            Map var2;
            try {
               var2 = this.buffers;
            } catch (Throwable var44) {
               var10000 = var44;
               var10001 = false;
               break label348;
            }

            if (var2 == null) {
               label332:
               try {
                  return;
               } catch (Throwable var40) {
                  var10000 = var40;
                  var10001 = false;
                  break label332;
               }
            } else {
               label352: {
                  Iterator var46;
                  try {
                     var46 = var2.values().iterator();
                  } catch (Throwable var42) {
                     var10000 = var42;
                     var10001 = false;
                     break label352;
                  }

                  while(true) {
                     try {
                        if (!var46.hasNext()) {
                           break;
                        }

                        ((Collection)var46.next()).add(var1);
                     } catch (Throwable var43) {
                        var10000 = var43;
                        var10001 = false;
                        break label352;
                     }
                  }

                  label334:
                  try {
                     return;
                  } catch (Throwable var41) {
                     var10000 = var41;
                     var10001 = false;
                     break label334;
                  }
               }
            }
         }

         while(true) {
            Throwable var45 = var10000;

            try {
               throw var45;
            } catch (Throwable var39) {
               var10000 = var39;
               var10001 = false;
               continue;
            }
         }
      }

      public void onSubscribe(Disposable var1) {
         if (DisposableHelper.setOnce(this.upstream, var1)) {
            BufferOpenObserver var2 = new BufferOpenObserver(this);
            this.observers.add(var2);
            this.bufferOpen.subscribe(var2);
         }

      }

      void open(Open var1) {
         Collection var4;
         ObservableSource var36;
         try {
            var4 = (Collection)ObjectHelper.requireNonNull(this.bufferSupplier.call(), "The bufferSupplier returned a null Collection");
            var36 = (ObservableSource)ObjectHelper.requireNonNull(this.bufferClose.apply(var1), "The bufferClose returned a null ObservableSource");
         } catch (Throwable var31) {
            Exceptions.throwIfFatal(var31);
            DisposableHelper.dispose(this.upstream);
            this.onError(var31);
            return;
         }

         long var2 = (long)(this.index++);
         synchronized(this){}

         Throwable var10000;
         boolean var10001;
         label231: {
            Map var5;
            try {
               var5 = this.buffers;
            } catch (Throwable var35) {
               var10000 = var35;
               var10001 = false;
               break label231;
            }

            if (var5 == null) {
               label224:
               try {
                  return;
               } catch (Throwable var33) {
                  var10000 = var33;
                  var10001 = false;
                  break label224;
               }
            } else {
               label227: {
                  try {
                     var5.put(var2, var4);
                  } catch (Throwable var34) {
                     var10000 = var34;
                     var10001 = false;
                     break label227;
                  }

                  BufferCloseObserver var38 = new BufferCloseObserver(this, var2);
                  this.observers.add(var38);
                  var36.subscribe(var38);
                  return;
               }
            }
         }

         while(true) {
            Throwable var37 = var10000;

            try {
               throw var37;
            } catch (Throwable var32) {
               var10000 = var32;
               var10001 = false;
               continue;
            }
         }
      }

      void openComplete(BufferOpenObserver<Open> var1) {
         this.observers.delete(var1);
         if (this.observers.size() == 0) {
            DisposableHelper.dispose(this.upstream);
            this.done = true;
            this.drain();
         }

      }

      static final class BufferOpenObserver<Open> extends AtomicReference<Disposable> implements Observer<Open>, Disposable {
         private static final long serialVersionUID = -8498650778633225126L;
         final BufferBoundaryObserver<?, ?, Open, ?> parent;

         BufferOpenObserver(BufferBoundaryObserver<?, ?, Open, ?> var1) {
            this.parent = var1;
         }

         public void dispose() {
            DisposableHelper.dispose(this);
         }

         public boolean isDisposed() {
            boolean var1;
            if (this.get() == DisposableHelper.DISPOSED) {
               var1 = true;
            } else {
               var1 = false;
            }

            return var1;
         }

         public void onComplete() {
            this.lazySet(DisposableHelper.DISPOSED);
            this.parent.openComplete(this);
         }

         public void onError(Throwable var1) {
            this.lazySet(DisposableHelper.DISPOSED);
            this.parent.boundaryError(this, var1);
         }

         public void onNext(Open var1) {
            this.parent.open(var1);
         }

         public void onSubscribe(Disposable var1) {
            DisposableHelper.setOnce(this, var1);
         }
      }
   }

   static final class BufferCloseObserver<T, C extends Collection<? super T>> extends AtomicReference<Disposable> implements Observer<Object>, Disposable {
      private static final long serialVersionUID = -8498650778633225126L;
      final long index;
      final BufferBoundaryObserver<T, C, ?, ?> parent;

      BufferCloseObserver(BufferBoundaryObserver<T, C, ?, ?> var1, long var2) {
         this.parent = var1;
         this.index = var2;
      }

      public void dispose() {
         DisposableHelper.dispose(this);
      }

      public boolean isDisposed() {
         boolean var1;
         if (this.get() == DisposableHelper.DISPOSED) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      public void onComplete() {
         if (this.get() != DisposableHelper.DISPOSED) {
            this.lazySet(DisposableHelper.DISPOSED);
            this.parent.close(this, this.index);
         }

      }

      public void onError(Throwable var1) {
         if (this.get() != DisposableHelper.DISPOSED) {
            this.lazySet(DisposableHelper.DISPOSED);
            this.parent.boundaryError(this, var1);
         } else {
            RxJavaPlugins.onError(var1);
         }

      }

      public void onNext(Object var1) {
         Disposable var2 = (Disposable)this.get();
         if (var2 != DisposableHelper.DISPOSED) {
            this.lazySet(DisposableHelper.DISPOSED);
            var2.dispose();
            this.parent.close(this, this.index);
         }

      }

      public void onSubscribe(Disposable var1) {
         DisposableHelper.setOnce(this, var1);
      }
   }
}
