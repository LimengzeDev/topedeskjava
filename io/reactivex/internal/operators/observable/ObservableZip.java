package io.reactivex.internal.operators.observable;

import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Function;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.queue.SpscLinkedArrayQueue;
import java.util.Arrays;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

public final class ObservableZip<T, R> extends Observable<R> {
   final int bufferSize;
   final boolean delayError;
   final ObservableSource<? extends T>[] sources;
   final Iterable<? extends ObservableSource<? extends T>> sourcesIterable;
   final Function<? super Object[], ? extends R> zipper;

   public ObservableZip(ObservableSource<? extends T>[] var1, Iterable<? extends ObservableSource<? extends T>> var2, Function<? super Object[], ? extends R> var3, int var4, boolean var5) {
      this.sources = var1;
      this.sourcesIterable = var2;
      this.zipper = var3;
      this.bufferSize = var4;
      this.delayError = var5;
   }

   public void subscribeActual(Observer<? super R> var1) {
      Object var5 = this.sources;
      int var3;
      if (var5 == null) {
         Object var4 = new Observable[8];
         Iterator var6 = this.sourcesIterable.iterator();
         int var2 = 0;

         while(true) {
            var5 = var4;
            var3 = var2;
            if (!var6.hasNext()) {
               break;
            }

            ObservableSource var7 = (ObservableSource)var6.next();
            var5 = var4;
            if (var2 == ((Object[])var4).length) {
               var5 = new ObservableSource[(var2 >> 2) + var2];
               System.arraycopy(var4, 0, var5, 0, var2);
            }

            ((Object[])var5)[var2] = var7;
            ++var2;
            var4 = var5;
         }
      } else {
         var3 = ((Object[])var5).length;
      }

      if (var3 == 0) {
         EmptyDisposable.complete(var1);
      } else {
         (new ZipCoordinator(var1, this.zipper, var3, this.delayError)).subscribe((ObservableSource[])var5, this.bufferSize);
      }
   }

   static final class ZipCoordinator<T, R> extends AtomicInteger implements Disposable {
      private static final long serialVersionUID = 2983708048395377667L;
      volatile boolean cancelled;
      final boolean delayError;
      final Observer<? super R> downstream;
      final ZipObserver<T, R>[] observers;
      final T[] row;
      final Function<? super Object[], ? extends R> zipper;

      ZipCoordinator(Observer<? super R> var1, Function<? super Object[], ? extends R> var2, int var3, boolean var4) {
         this.downstream = var1;
         this.zipper = var2;
         this.observers = new ZipObserver[var3];
         this.row = (Object[])(new Object[var3]);
         this.delayError = var4;
      }

      void cancel() {
         this.clear();
         this.cancelSources();
      }

      void cancelSources() {
         ZipObserver[] var3 = this.observers;
         int var2 = var3.length;

         for(int var1 = 0; var1 < var2; ++var1) {
            var3[var1].dispose();
         }

      }

      boolean checkTerminated(boolean var1, boolean var2, Observer<? super R> var3, boolean var4, ZipObserver<?, ?> var5) {
         if (this.cancelled) {
            this.cancel();
            return true;
         } else {
            if (var1) {
               Throwable var6;
               if (var4) {
                  if (var2) {
                     var6 = var5.error;
                     this.cancelled = true;
                     this.cancel();
                     if (var6 != null) {
                        var3.onError(var6);
                     } else {
                        var3.onComplete();
                     }

                     return true;
                  }
               } else {
                  var6 = var5.error;
                  if (var6 != null) {
                     this.cancelled = true;
                     this.cancel();
                     var3.onError(var6);
                     return true;
                  }

                  if (var2) {
                     this.cancelled = true;
                     this.cancel();
                     var3.onComplete();
                     return true;
                  }
               }
            }

            return false;
         }
      }

      void clear() {
         ZipObserver[] var3 = this.observers;
         int var2 = var3.length;

         for(int var1 = 0; var1 < var2; ++var1) {
            var3[var1].queue.clear();
         }

      }

      public void dispose() {
         if (!this.cancelled) {
            this.cancelled = true;
            this.cancelSources();
            if (this.getAndIncrement() == 0) {
               this.clear();
            }
         }

      }

      public void drain() {
         if (this.getAndIncrement() == 0) {
            ZipObserver[] var11 = this.observers;
            Observer var10 = this.downstream;
            Object[] var12 = this.row;
            boolean var9 = this.delayError;
            int var1 = 1;

            while(true) {
               int var6 = var11.length;
               int var4 = 0;
               int var3 = 0;

               int var2;
               int var5;
               for(var2 = 0; var4 < var6; var3 = var5) {
                  ZipObserver var13 = var11[var4];
                  if (var12[var2] == null) {
                     boolean var8 = var13.done;
                     Object var14 = var13.queue.poll();
                     boolean var7;
                     if (var14 == null) {
                        var7 = true;
                     } else {
                        var7 = false;
                     }

                     if (this.checkTerminated(var8, var7, var10, var9, var13)) {
                        return;
                     }

                     if (!var7) {
                        var12[var2] = var14;
                        var5 = var3;
                     } else {
                        var5 = var3 + 1;
                     }
                  } else {
                     var5 = var3;
                     if (var13.done) {
                        var5 = var3;
                        if (!var9) {
                           Throwable var17 = var13.error;
                           var5 = var3;
                           if (var17 != null) {
                              this.cancelled = true;
                              this.cancel();
                              var10.onError(var17);
                              return;
                           }
                        }
                     }
                  }

                  ++var2;
                  ++var4;
               }

               if (var3 != 0) {
                  var2 = this.addAndGet(-var1);
                  var1 = var2;
                  if (var2 == 0) {
                     return;
                  }
               } else {
                  Object var18;
                  try {
                     var18 = ObjectHelper.requireNonNull(this.zipper.apply(var12.clone()), "The zipper returned a null value");
                  } catch (Throwable var16) {
                     Exceptions.throwIfFatal(var16);
                     this.cancel();
                     var10.onError(var16);
                     return;
                  }

                  var10.onNext(var18);
                  Arrays.fill(var12, (Object)null);
               }
            }
         }
      }

      public boolean isDisposed() {
         return this.cancelled;
      }

      public void subscribe(ObservableSource<? extends T>[] var1, int var2) {
         ZipObserver[] var6 = this.observers;
         int var5 = var6.length;
         byte var4 = 0;

         for(int var3 = 0; var3 < var5; ++var3) {
            var6[var3] = new ZipObserver(this, var2);
         }

         this.lazySet(0);
         this.downstream.onSubscribe(this);

         for(var2 = var4; var2 < var5; ++var2) {
            if (this.cancelled) {
               return;
            }

            var1[var2].subscribe(var6[var2]);
         }

      }
   }

   static final class ZipObserver<T, R> implements Observer<T> {
      volatile boolean done;
      Throwable error;
      final ZipCoordinator<T, R> parent;
      final SpscLinkedArrayQueue<T> queue;
      final AtomicReference<Disposable> upstream = new AtomicReference();

      ZipObserver(ZipCoordinator<T, R> var1, int var2) {
         this.parent = var1;
         this.queue = new SpscLinkedArrayQueue(var2);
      }

      public void dispose() {
         DisposableHelper.dispose(this.upstream);
      }

      public void onComplete() {
         this.done = true;
         this.parent.drain();
      }

      public void onError(Throwable var1) {
         this.error = var1;
         this.done = true;
         this.parent.drain();
      }

      public void onNext(T var1) {
         this.queue.offer(var1);
         this.parent.drain();
      }

      public void onSubscribe(Disposable var1) {
         DisposableHelper.setOnce(this.upstream, var1);
      }
   }
}
