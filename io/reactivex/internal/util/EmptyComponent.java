package io.reactivex.internal.util;

import io.reactivex.CompletableObserver;
import io.reactivex.FlowableSubscriber;
import io.reactivex.MaybeObserver;
import io.reactivex.Observer;
import io.reactivex.SingleObserver;
import io.reactivex.disposables.Disposable;
import io.reactivex.plugins.RxJavaPlugins;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

public enum EmptyComponent implements FlowableSubscriber<Object>, Observer<Object>, MaybeObserver<Object>, SingleObserver<Object>, CompletableObserver, Subscription, Disposable {
   private static final EmptyComponent[] $VALUES;
   INSTANCE;

   static {
      EmptyComponent var0 = new EmptyComponent("INSTANCE", 0);
      INSTANCE = var0;
      $VALUES = new EmptyComponent[]{var0};
   }

   public static <T> Observer<T> asObserver() {
      return INSTANCE;
   }

   public static <T> Subscriber<T> asSubscriber() {
      return INSTANCE;
   }

   public void cancel() {
   }

   public void dispose() {
   }

   public boolean isDisposed() {
      return true;
   }

   public void onComplete() {
   }

   public void onError(Throwable var1) {
      RxJavaPlugins.onError(var1);
   }

   public void onNext(Object var1) {
   }

   public void onSubscribe(Disposable var1) {
      var1.dispose();
   }

   public void onSubscribe(Subscription var1) {
      var1.cancel();
   }

   public void onSuccess(Object var1) {
   }

   public void request(long var1) {
   }
}
