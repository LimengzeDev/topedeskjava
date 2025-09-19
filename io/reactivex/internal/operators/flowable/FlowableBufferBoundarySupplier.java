package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.queue.MpscLinkedQueue;
import io.reactivex.internal.subscribers.QueueDrainSubscriber;
import io.reactivex.internal.subscriptions.EmptySubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.QueueDrainHelper;
import io.reactivex.plugins.RxJavaPlugins;
import io.reactivex.subscribers.DisposableSubscriber;
import io.reactivex.subscribers.SerializedSubscriber;
import java.util.Collection;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

public final class FlowableBufferBoundarySupplier<T, U extends Collection<? super T>, B> extends AbstractFlowableWithUpstream<T, U> {
   final Callable<? extends Publisher<B>> boundarySupplier;
   final Callable<U> bufferSupplier;

   public FlowableBufferBoundarySupplier(Flowable<T> var1, Callable<? extends Publisher<B>> var2, Callable<U> var3) {
      super(var1);
      this.boundarySupplier = var2;
      this.bufferSupplier = var3;
   }

   protected void subscribeActual(Subscriber<? super U> var1) {
      this.source.subscribe((FlowableSubscriber)(new BufferBoundarySupplierSubscriber(new SerializedSubscriber(var1), this.bufferSupplier, this.boundarySupplier)));
   }

   static final class BufferBoundarySubscriber<T, U extends Collection<? super T>, B> extends DisposableSubscriber<B> {
      boolean once;
      final BufferBoundarySupplierSubscriber<T, U, B> parent;

      BufferBoundarySubscriber(BufferBoundarySupplierSubscriber<T, U, B> var1) {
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
            this.cancel();
            this.parent.next();
         }
      }
   }

   static final class BufferBoundarySupplierSubscriber<T, U extends Collection<? super T>, B> extends QueueDrainSubscriber<T, U, U> implements FlowableSubscriber<T>, Subscription, Disposable {
      final Callable<? extends Publisher<B>> boundarySupplier;
      U buffer;
      final Callable<U> bufferSupplier;
      final AtomicReference<Disposable> other = new AtomicReference();
      Subscription upstream;

      BufferBoundarySupplierSubscriber(Subscriber<? super U> var1, Callable<U> var2, Callable<? extends Publisher<B>> var3) {
         super(var1, new MpscLinkedQueue());
         this.bufferSupplier = var2;
         this.boundarySupplier = var3;
      }

      public boolean accept(Subscriber<? super U> var1, U var2) {
         this.downstream.onNext(var2);
         return true;
      }

      public void cancel() {
         if (!this.cancelled) {
            this.cancelled = true;
            this.upstream.cancel();
            this.disposeOther();
            if (this.enter()) {
               this.queue.clear();
            }
         }

      }

      public void dispose() {
         this.upstream.cancel();
         this.disposeOther();
      }

      void disposeOther() {
         DisposableHelper.dispose(this.other);
      }

      public boolean isDisposed() {
         boolean var1;
         if (this.other.get() == DisposableHelper.DISPOSED) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      void next() {
         Collection var3;
         try {
            var3 = (Collection)ObjectHelper.requireNonNull(this.bufferSupplier.call(), "The buffer supplied is null");
         } catch (Throwable var42) {
            Exceptions.throwIfFatal(var42);
            this.cancel();
            this.downstream.onError(var42);
            return;
         }

         Publisher var4;
         try {
            var4 = (Publisher)ObjectHelper.requireNonNull(this.boundarySupplier.call(), "The boundary publisher supplied is null");
         } catch (Throwable var41) {
            Exceptions.throwIfFatal(var41);
            this.cancelled = true;
            this.upstream.cancel();
            this.downstream.onError(var41);
            return;
         }

         Throwable var10000;
         boolean var10001;
         label333: {
            BufferBoundarySubscriber var2 = new BufferBoundarySubscriber(this);
            if (DisposableHelper.replace(this.other, var2)) {
               synchronized(this){}

               Collection var1;
               try {
                  var1 = this.buffer;
               } catch (Throwable var46) {
                  var10000 = var46;
                  var10001 = false;
                  break label333;
               }

               if (var1 == null) {
                  try {
                     return;
                  } catch (Throwable var44) {
                     var10000 = var44;
                     var10001 = false;
                     break label333;
                  }
               }

               try {
                  this.buffer = var3;
               } catch (Throwable var45) {
                  var10000 = var45;
                  var10001 = false;
                  break label333;
               }

               var4.subscribe(var2);
               this.fastPathEmitMax(var1, false, this);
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
                     QueueDrainHelper.drainMaxLoop(this.queue, this.downstream, false, this, this);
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
         this.cancel();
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

      public void onSubscribe(Subscription var1) {
         if (SubscriptionHelper.validate(this.upstream, var1)) {
            this.upstream = var1;
            Subscriber var2 = this.downstream;

            Collection var3;
            try {
               var3 = (Collection)ObjectHelper.requireNonNull(this.bufferSupplier.call(), "The buffer supplied is null");
            } catch (Throwable var10) {
               Exceptions.throwIfFatal(var10);
               this.cancelled = true;
               var1.cancel();
               EmptySubscription.error(var10, var2);
               return;
            }

            this.buffer = var3;

            Publisher var11;
            try {
               var11 = (Publisher)ObjectHelper.requireNonNull(this.boundarySupplier.call(), "The boundary publisher supplied is null");
            } catch (Throwable var9) {
               Exceptions.throwIfFatal(var9);
               this.cancelled = true;
               var1.cancel();
               EmptySubscription.error(var9, var2);
               return;
            }

            BufferBoundarySubscriber var4 = new BufferBoundarySubscriber(this);
            this.other.set(var4);
            var2.onSubscribe(this);
            if (!this.cancelled) {
               var1.request(Long.MAX_VALUE);
               var11.subscribe(var4);
            }

         }
      }

      public void request(long var1) {
         this.requested(var1);
      }
   }
}
