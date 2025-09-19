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
import java.util.Collection;
import java.util.concurrent.Callable;

public final class ObservableBufferExactBoundary<T, U extends Collection<? super T>, B> extends AbstractObservableWithUpstream<T, U> {
   final ObservableSource<B> boundary;
   final Callable<U> bufferSupplier;

   public ObservableBufferExactBoundary(ObservableSource<T> var1, ObservableSource<B> var2, Callable<U> var3) {
      super(var1);
      this.boundary = var2;
      this.bufferSupplier = var3;
   }

   protected void subscribeActual(Observer<? super U> var1) {
      this.source.subscribe(new BufferExactBoundaryObserver(new SerializedObserver(var1), this.bufferSupplier, this.boundary));
   }

   static final class BufferBoundaryObserver<T, U extends Collection<? super T>, B> extends DisposableObserver<B> {
      final BufferExactBoundaryObserver<T, U, B> parent;

      BufferBoundaryObserver(BufferExactBoundaryObserver<T, U, B> var1) {
         this.parent = var1;
      }

      public void onComplete() {
         this.parent.onComplete();
      }

      public void onError(Throwable var1) {
         this.parent.onError(var1);
      }

      public void onNext(B var1) {
         this.parent.next();
      }
   }

   static final class BufferExactBoundaryObserver<T, U extends Collection<? super T>, B> extends QueueDrainObserver<T, U, U> implements Observer<T>, Disposable {
      final ObservableSource<B> boundary;
      U buffer;
      final Callable<U> bufferSupplier;
      Disposable other;
      Disposable upstream;

      BufferExactBoundaryObserver(Observer<? super U> var1, Callable<U> var2, ObservableSource<B> var3) {
         super(var1, new MpscLinkedQueue());
         this.bufferSupplier = var2;
         this.boundary = var3;
      }

      public void accept(Observer<? super U> var1, U var2) {
         this.downstream.onNext(var2);
      }

      public void dispose() {
         if (!this.cancelled) {
            this.cancelled = true;
            this.other.dispose();
            this.upstream.dispose();
            if (this.enter()) {
               this.queue.clear();
            }
         }

      }

      public boolean isDisposed() {
         return this.cancelled;
      }

      void next() {
         Collection var1;
         try {
            var1 = (Collection)ObjectHelper.requireNonNull(this.bufferSupplier.call(), "The buffer supplied is null");
         } catch (Throwable var28) {
            Exceptions.throwIfFatal(var28);
            this.dispose();
            this.downstream.onError(var28);
            return;
         }

         synchronized(this){}

         Throwable var10000;
         boolean var10001;
         label231: {
            Collection var2;
            try {
               var2 = this.buffer;
            } catch (Throwable var32) {
               var10000 = var32;
               var10001 = false;
               break label231;
            }

            if (var2 == null) {
               label224:
               try {
                  return;
               } catch (Throwable var30) {
                  var10000 = var30;
                  var10001 = false;
                  break label224;
               }
            } else {
               label227: {
                  try {
                     this.buffer = var1;
                  } catch (Throwable var31) {
                     var10000 = var31;
                     var10001 = false;
                     break label227;
                  }

                  this.fastPathEmit(var2, false, this);
                  return;
               }
            }
         }

         while(true) {
            Throwable var33 = var10000;

            try {
               throw var33;
            } catch (Throwable var29) {
               var10000 = var29;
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

            Collection var2;
            try {
               var2 = (Collection)ObjectHelper.requireNonNull(this.bufferSupplier.call(), "The buffer supplied is null");
            } catch (Throwable var4) {
               Exceptions.throwIfFatal(var4);
               this.cancelled = true;
               var1.dispose();
               EmptyDisposable.error(var4, this.downstream);
               return;
            }

            this.buffer = var2;
            BufferBoundaryObserver var5 = new BufferBoundaryObserver(this);
            this.other = var5;
            this.downstream.onSubscribe(this);
            if (!this.cancelled) {
               this.boundary.subscribe(var5);
            }
         }

      }
   }
}
