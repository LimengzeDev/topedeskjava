package io.reactivex.internal.operators.observable;

import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.observers.QueueDrainObserver;
import io.reactivex.internal.queue.MpscLinkedQueue;
import io.reactivex.internal.util.QueueDrainHelper;
import io.reactivex.observers.DisposableObserver;
import io.reactivex.observers.SerializedObserver;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.Collection;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicReference;

public final class ObservableBufferBoundarySupplier<T, U extends Collection<? super T>, B> extends AbstractObservableWithUpstream<T, U> {
   final Callable<? extends ObservableSource<B>> boundarySupplier;
   final Callable<U> bufferSupplier;

   public ObservableBufferBoundarySupplier(ObservableSource<T> var1, Callable<? extends ObservableSource<B>> var2, Callable<U> var3) {
      super(var1);
      this.boundarySupplier = var2;
      this.bufferSupplier = var3;
   }

   protected void subscribeActual(Observer<? super U> var1) {
      this.source.subscribe(new BufferBoundarySupplierObserver(new SerializedObserver(var1), this.bufferSupplier, this.boundarySupplier));
   }

   static final class BufferBoundaryObserver<T, U extends Collection<? super T>, B> extends DisposableObserver<B> {
      boolean once;
      final BufferBoundarySupplierObserver<T, U, B> parent;

      BufferBoundaryObserver(BufferBoundarySupplierObserver<T, U, B> var1) {
         this.parent = var1;
      }

      public void onComplete() {
         if (!this.once) {
            this.once = true;
            this.parent.next();
         }
      }

      public void onError(Throwable var1) {
         if (this.once) {
            RxJavaPlugins.onError(var1);
         } else {
            this.once = true;
            this.parent.onError(var1);
         }
      }

      public void onNext(B var1) {
         if (!this.once) {
            this.once = true;
            this.dispose();
            this.parent.next();
         }
      }
   }

   static final class BufferBoundarySupplierObserver<T, U extends Collection<? super T>, B> extends QueueDrainObserver<T, U, U> implements Observer<T>, Disposable {
      final Callable<? extends ObservableSource<B>> boundarySupplier;
      U buffer;
      final Callable<U> bufferSupplier;
      final AtomicReference<Disposable> other = new AtomicReference();
      Disposable upstream;

      BufferBoundarySupplierObserver(Observer<? super U> var1, Callable<U> var2, Callable<? extends ObservableSource<B>> var3) {
         super(var1, new MpscLinkedQueue());
         this.bufferSupplier = var2;
         this.boundarySupplier = var3;
      }

      public void accept(Observer<? super U> var1, U var2) {
         this.downstream.onNext(var2);
      }

      public void dispose() {
         if (!this.cancelled) {
            this.cancelled = true;
            this.upstream.dispose();
            this.disposeOther();
            if (this.enter()) {
               this.queue.clear();
            }
         }

      }

      void disposeOther() {
         DisposableHelper.dispose(this.other);
      }

      public boolean isDisposed() {
         return this.cancelled;
      }

      void next() {
         Collection var4;
         try {
            var4 = (Collection)ObjectHelper.requireNonNull(this.bufferSupplier.call(), "The buffer supplied is null");
         } catch (Throwable var42) {
            Exceptions.throwIfFatal(var42);
            this.dispose();
            this.downstream.onError(var42);
            return;
         }

         ObservableSource var2;
         try {
            var2 = (ObservableSource)ObjectHelper.requireNonNull(this.boundarySupplier.call(), "The boundary ObservableSource supplied is null");
         } catch (Throwable var41) {
            Exceptions.throwIfFatal(var41);
            this.cancelled = true;
            this.upstream.dispose();
            this.downstream.onError(var41);
            return;
         }

         Throwable var10000;
         boolean var10001;
         label333: {
            BufferBoundaryObserver var1 = new BufferBoundaryObserver(this);
            if (DisposableHelper.replace(this.other, var1)) {
               synchronized(this){}

               Collection var3;
               try {
                  var3 = this.buffer;
               } catch (Throwable var46) {
                  var10000 = var46;
                  var10001 = false;
                  break label333;
               }

               if (var3 == null) {
                  try {
                     return;
                  } catch (Throwable var44) {
                     var10000 = var44;
                     var10001 = false;
                     break label333;
                  }
               }

               try {
                  this.buffer = var4;
               } catch (Throwable var45) {
                  var10000 = var45;
                  var10001 = false;
                  break label333;
               }

               var2.subscribe(var1);
               this.fastPathEmit(var3, false, this);
            }

            return;
         }

         while(true) {
            Throwable var47 = var10000;

            try {
               throw var47;
            } catch (Throwable var43) {
               var10000 = var43;
               var10001 = false;
               continue;
            }
         }
      }

      public void onComplete() {
         synchronized(this){}

         Throwable var10000;
         boolean var10001;
         label197: {
            Collection var1;
            try {
               var1 = this.buffer;
            } catch (Throwable var21) {
               var10000 = var21;
               var10001 = false;
               break label197;
            }

            if (var1 == null) {
               label190:
               try {
                  return;
               } catch (Throwable var19) {
                  var10000 = var19;
                  var10001 = false;
                  break label190;
               }
            } else {
               label201: {
                  try {
                     this.buffer = null;
                  } catch (Throwable var20) {
                     var10000 = var20;
                     var10001 = false;
                     break label201;
                  }

                  this.queue.offer(var1);
                  this.done = true;
                  if (this.enter()) {
                     QueueDrainHelper.drainLoop(this.queue, this.downstream, false, this, this);
                  }

                  return;
               }
            }
         }

         while(true) {
            Throwable var22 = var10000;

            try {
               throw var22;
            } catch (Throwable var18) {
               var10000 = var18;
               var10001 = false;
               continue;
            }
         }
      }

      public void onError(Throwable var1) {
         this.dispose();
         this.downstream.onError(var1);
      }

      public void onNext(T var1) {
         synchronized(this){}

         Throwable var10000;
         boolean var10001;
         label164: {
            Collection var2;
            try {
               var2 = this.buffer;
            } catch (Throwable var22) {
               var10000 = var22;
               var10001 = false;
               break label164;
            }

            if (var2 == null) {
               label158:
               try {
                  return;
               } catch (Throwable var20) {
                  var10000 = var20;
                  var10001 = false;
                  break label158;
               }
            } else {
               label160:
               try {
                  var2.add(var1);
                  return;
               } catch (Throwable var21) {
                  var10000 = var21;
                  var10001 = false;
                  break label160;
               }
            }
         }

         while(true) {
            Throwable var23 = var10000;

            try {
               throw var23;
            } catch (Throwable var19) {
               var10000 = var19;
               var10001 = false;
               continue;
            }
         }
      }

      public void onSubscribe(Disposable var1) {
         if (DisposableHelper.validate(this.upstream, var1)) {
            this.upstream = var1;
            Observer var2 = this.downstream;

            Collection var3;
            try {
               var3 = (Collection)ObjectHelper.requireNonNull(this.bufferSupplier.call(), "The buffer supplied is null");
            } catch (Throwable var9) {
               Exceptions.throwIfFatal(var9);
               this.cancelled = true;
               var1.dispose();
               EmptyDisposable.error(var9, var2);
               return;
            }

            this.buffer = var3;

            ObservableSource var11;
            try {
               var11 = (ObservableSource)ObjectHelper.requireNonNull(this.boundarySupplier.call(), "The boundary ObservableSource supplied is null");
            } catch (Throwable var8) {
               Exceptions.throwIfFatal(var8);
               this.cancelled = true;
               var1.dispose();
               EmptyDisposable.error(var8, var2);
               return;
            }

            BufferBoundaryObserver var10 = new BufferBoundaryObserver(this);
            this.other.set(var10);
            var2.onSubscribe(this);
            if (!this.cancelled) {
               var11.subscribe(var10);
            }
         }

      }
   }
}
