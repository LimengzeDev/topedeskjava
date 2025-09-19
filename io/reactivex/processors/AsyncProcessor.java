package io.reactivex.processors;

import io.reactivex.annotations.CheckReturnValue;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.subscriptions.DeferredScalarSubscription;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

public final class AsyncProcessor<T> extends FlowableProcessor<T> {
   static final AsyncSubscription[] EMPTY = new AsyncSubscription[0];
   static final AsyncSubscription[] TERMINATED = new AsyncSubscription[0];
   Throwable error;
   final AtomicReference<AsyncSubscription<T>[]> subscribers;
   T value;

   AsyncProcessor() {
      this.subscribers = new AtomicReference(EMPTY);
   }

   @CheckReturnValue
   public static <T> AsyncProcessor<T> create() {
      return new AsyncProcessor();
   }

   boolean add(AsyncSubscription<T> var1) {
      AsyncSubscription[] var3;
      AsyncSubscription[] var4;
      do {
         var4 = (AsyncSubscription[])this.subscribers.get();
         if (var4 == TERMINATED) {
            return false;
         }

         int var2 = var4.length;
         var3 = new AsyncSubscription[var2 + 1];
         System.arraycopy(var4, 0, var3, 0, var2);
         var3[var2] = var1;
      } while(!this.subscribers.compareAndSet(var4, var3));

      return true;
   }

   public Throwable getThrowable() {
      Throwable var1;
      if (this.subscribers.get() == TERMINATED) {
         var1 = this.error;
      } else {
         var1 = null;
      }

      return var1;
   }

   public T getValue() {
      Object var1;
      if (this.subscribers.get() == TERMINATED) {
         var1 = this.value;
      } else {
         var1 = null;
      }

      return var1;
   }

   @Deprecated
   public Object[] getValues() {
      Object var2 = this.getValue();
      Object[] var1;
      if (var2 != null) {
         var1 = new Object[]{var2};
      } else {
         var1 = new Object[0];
      }

      return var1;
   }

   @Deprecated
   public T[] getValues(T[] var1) {
      Object var3 = this.getValue();
      if (var3 == null) {
         if (var1.length != 0) {
            var1[0] = null;
         }

         return var1;
      } else {
         Object[] var2 = var1;
         if (var1.length == 0) {
            var2 = Arrays.copyOf(var1, 1);
         }

         var2[0] = var3;
         if (var2.length != 1) {
            var2[1] = null;
         }

         return var2;
      }
   }

   public boolean hasComplete() {
      boolean var1;
      if (this.subscribers.get() == TERMINATED && this.error == null) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public boolean hasSubscribers() {
      boolean var1;
      if (((AsyncSubscription[])this.subscribers.get()).length != 0) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public boolean hasThrowable() {
      boolean var1;
      if (this.subscribers.get() == TERMINATED && this.error != null) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public boolean hasValue() {
      boolean var1;
      if (this.subscribers.get() == TERMINATED && this.value != null) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public void onComplete() {
      Object var4 = this.subscribers.get();
      AsyncSubscription[] var5 = TERMINATED;
      if (var4 != var5) {
         var4 = this.value;
         var5 = (AsyncSubscription[])this.subscribers.getAndSet(var5);
         int var2 = 0;
         int var1 = 0;
         if (var4 == null) {
            for(var2 = var5.length; var1 < var2; ++var1) {
               var5[var1].onComplete();
            }
         } else {
            int var3 = var5.length;

            for(var1 = var2; var1 < var3; ++var1) {
               var5[var1].complete(var4);
            }
         }

      }
   }

   public void onError(Throwable var1) {
      ObjectHelper.requireNonNull(var1, "onError called with null. Null values are generally not allowed in 2.x operators and sources.");
      Object var5 = this.subscribers.get();
      AsyncSubscription[] var4 = TERMINATED;
      if (var5 == var4) {
         RxJavaPlugins.onError(var1);
      } else {
         this.value = null;
         this.error = var1;
         var4 = (AsyncSubscription[])this.subscribers.getAndSet(var4);
         int var3 = var4.length;

         for(int var2 = 0; var2 < var3; ++var2) {
            var4[var2].onError(var1);
         }

      }
   }

   public void onNext(T var1) {
      ObjectHelper.requireNonNull(var1, "onNext called with null. Null values are generally not allowed in 2.x operators and sources.");
      if (this.subscribers.get() != TERMINATED) {
         this.value = var1;
      }
   }

   public void onSubscribe(Subscription var1) {
      if (this.subscribers.get() == TERMINATED) {
         var1.cancel();
      } else {
         var1.request(Long.MAX_VALUE);
      }
   }

   void remove(AsyncSubscription<T> var1) {
      AsyncSubscription[] var6;
      AsyncSubscription[] var7;
      do {
         var7 = (AsyncSubscription[])this.subscribers.get();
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
            var6 = new AsyncSubscription[var5 - 1];
            System.arraycopy(var7, 0, var6, 0, var3);
            System.arraycopy(var7, var3 + 1, var6, var3, var5 - var3 - 1);
         }
      } while(!this.subscribers.compareAndSet(var7, var6));

   }

   protected void subscribeActual(Subscriber<? super T> var1) {
      AsyncSubscription var2 = new AsyncSubscription(var1, this);
      var1.onSubscribe(var2);
      if (this.add(var2)) {
         if (var2.isCancelled()) {
            this.remove(var2);
         }
      } else {
         Throwable var3 = this.error;
         if (var3 != null) {
            var1.onError(var3);
         } else {
            Object var4 = this.value;
            if (var4 != null) {
               var2.complete(var4);
            } else {
               var2.onComplete();
            }
         }
      }

   }

   static final class AsyncSubscription<T> extends DeferredScalarSubscription<T> {
      private static final long serialVersionUID = 5629876084736248016L;
      final AsyncProcessor<T> parent;

      AsyncSubscription(Subscriber<? super T> var1, AsyncProcessor<T> var2) {
         super(var1);
         this.parent = var2;
      }

      public void cancel() {
         if (super.tryCancel()) {
            this.parent.remove(this);
         }

      }

      void onComplete() {
         if (!this.isCancelled()) {
            this.downstream.onComplete();
         }

      }

      void onError(Throwable var1) {
         if (this.isCancelled()) {
            RxJavaPlugins.onError(var1);
         } else {
            this.downstream.onError(var1);
         }

      }
   }
}
