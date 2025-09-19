package io.reactivex.processors;

import io.reactivex.annotations.CheckReturnValue;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.BackpressureHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

public final class PublishProcessor<T> extends FlowableProcessor<T> {
   static final PublishSubscription[] EMPTY = new PublishSubscription[0];
   static final PublishSubscription[] TERMINATED = new PublishSubscription[0];
   Throwable error;
   final AtomicReference<PublishSubscription<T>[]> subscribers;

   PublishProcessor() {
      this.subscribers = new AtomicReference(EMPTY);
   }

   @CheckReturnValue
   public static <T> PublishProcessor<T> create() {
      return new PublishProcessor();
   }

   boolean add(PublishSubscription<T> var1) {
      PublishSubscription[] var3;
      PublishSubscription[] var4;
      do {
         var3 = (PublishSubscription[])this.subscribers.get();
         if (var3 == TERMINATED) {
            return false;
         }

         int var2 = var3.length;
         var4 = new PublishSubscription[var2 + 1];
         System.arraycopy(var3, 0, var4, 0, var2);
         var4[var2] = var1;
      } while(!this.subscribers.compareAndSet(var3, var4));

      return true;
   }

   public Throwable getThrowable() {
      return this.subscribers.get() == TERMINATED ? this.error : null;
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
      if (((PublishSubscription[])this.subscribers.get()).length != 0) {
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

   public boolean offer(T var1) {
      if (var1 == null) {
         this.onError(new NullPointerException("onNext called with null. Null values are generally not allowed in 2.x operators and sources."));
         return true;
      } else {
         PublishSubscription[] var5 = (PublishSubscription[])this.subscribers.get();
         int var4 = var5.length;
         byte var3 = 0;

         int var2;
         for(var2 = 0; var2 < var4; ++var2) {
            if (var5[var2].isFull()) {
               return false;
            }
         }

         var4 = var5.length;

         for(var2 = var3; var2 < var4; ++var2) {
            var5[var2].onNext(var1);
         }

         return true;
      }
   }

   public void onComplete() {
      Object var4 = this.subscribers.get();
      PublishSubscription[] var3 = TERMINATED;
      if (var4 != var3) {
         var3 = (PublishSubscription[])this.subscribers.getAndSet(var3);
         int var2 = var3.length;

         for(int var1 = 0; var1 < var2; ++var1) {
            var3[var1].onComplete();
         }

      }
   }

   public void onError(Throwable var1) {
      ObjectHelper.requireNonNull(var1, "onError called with null. Null values are generally not allowed in 2.x operators and sources.");
      Object var5 = this.subscribers.get();
      PublishSubscription[] var4 = TERMINATED;
      if (var5 == var4) {
         RxJavaPlugins.onError(var1);
      } else {
         this.error = var1;
         var4 = (PublishSubscription[])this.subscribers.getAndSet(var4);
         int var3 = var4.length;

         for(int var2 = 0; var2 < var3; ++var2) {
            var4[var2].onError(var1);
         }

      }
   }

   public void onNext(T var1) {
      ObjectHelper.requireNonNull(var1, "onNext called with null. Null values are generally not allowed in 2.x operators and sources.");
      PublishSubscription[] var4 = (PublishSubscription[])this.subscribers.get();
      int var3 = var4.length;

      for(int var2 = 0; var2 < var3; ++var2) {
         var4[var2].onNext(var1);
      }

   }

   public void onSubscribe(Subscription var1) {
      if (this.subscribers.get() == TERMINATED) {
         var1.cancel();
      } else {
         var1.request(Long.MAX_VALUE);
      }
   }

   void remove(PublishSubscription<T> var1) {
      while(true) {
         PublishSubscription[] var7 = (PublishSubscription[])this.subscribers.get();
         if (var7 != TERMINATED && var7 != EMPTY) {
            int var5 = var7.length;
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

            PublishSubscription[] var6;
            if (var5 == 1) {
               var6 = EMPTY;
            } else {
               var6 = new PublishSubscription[var5 - 1];
               System.arraycopy(var7, 0, var6, 0, var3);
               System.arraycopy(var7, var3 + 1, var6, var3, var5 - var3 - 1);
            }

            if (!this.subscribers.compareAndSet(var7, var6)) {
               continue;
            }
         }

         return;
      }
   }

   protected void subscribeActual(Subscriber<? super T> var1) {
      PublishSubscription var2 = new PublishSubscription(var1, this);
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
            var1.onComplete();
         }
      }

   }

   static final class PublishSubscription<T> extends AtomicLong implements Subscription {
      private static final long serialVersionUID = 3562861878281475070L;
      final Subscriber<? super T> downstream;
      final PublishProcessor<T> parent;

      PublishSubscription(Subscriber<? super T> var1, PublishProcessor<T> var2) {
         this.downstream = var1;
         this.parent = var2;
      }

      public void cancel() {
         if (this.getAndSet(Long.MIN_VALUE) != Long.MIN_VALUE) {
            this.parent.remove(this);
         }

      }

      public boolean isCancelled() {
         boolean var1;
         if (this.get() == Long.MIN_VALUE) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      boolean isFull() {
         boolean var1;
         if (this.get() == 0L) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      public void onComplete() {
         if (this.get() != Long.MIN_VALUE) {
            this.downstream.onComplete();
         }

      }

      public void onError(Throwable var1) {
         if (this.get() != Long.MIN_VALUE) {
            this.downstream.onError(var1);
         } else {
            RxJavaPlugins.onError(var1);
         }

      }

      public void onNext(T var1) {
         long var2 = this.get();
         if (var2 != Long.MIN_VALUE) {
            if (var2 != 0L) {
               this.downstream.onNext(var1);
               BackpressureHelper.producedCancel(this, 1L);
            } else {
               this.cancel();
               this.downstream.onError(new MissingBackpressureException("Could not emit value due to lack of requests"));
            }

         }
      }

      public void request(long var1) {
         if (SubscriptionHelper.validate(var1)) {
            BackpressureHelper.addCancel(this, var1);
         }

      }
   }
}
