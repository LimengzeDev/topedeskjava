package org.reactivestreams;

public interface Subscriber<T> {
   void onComplete();

   void onError(Throwable var1);

   void onNext(T var1);

   void onSubscribe(Subscription var1);
}
