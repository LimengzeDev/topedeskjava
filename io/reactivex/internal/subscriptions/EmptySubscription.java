package io.reactivex.internal.subscriptions;

import io.reactivex.internal.fuseable.QueueSubscription;
import org.reactivestreams.Subscriber;

public enum EmptySubscription implements QueueSubscription<Object> {
   private static final EmptySubscription[] $VALUES;
   INSTANCE;

   static {
      EmptySubscription var0 = new EmptySubscription("INSTANCE", 0);
      INSTANCE = var0;
      $VALUES = new EmptySubscription[]{var0};
   }

   public static void complete(Subscriber<?> var0) {
      var0.onSubscribe(INSTANCE);
      var0.onComplete();
   }

   public static void error(Throwable var0, Subscriber<?> var1) {
      var1.onSubscribe(INSTANCE);
      var1.onError(var0);
   }

   public void cancel() {
   }

   public void clear() {
   }

   public boolean isEmpty() {
      return true;
   }

   public boolean offer(Object var1) {
      throw new UnsupportedOperationException("Should not be called!");
   }

   public boolean offer(Object var1, Object var2) {
      throw new UnsupportedOperationException("Should not be called!");
   }

   public Object poll() {
      return null;
   }

   public void request(long var1) {
      SubscriptionHelper.validate(var1);
   }

   public int requestFusion(int var1) {
      return var1 & 2;
   }

   public String toString() {
      return "EmptySubscription";
   }
}
