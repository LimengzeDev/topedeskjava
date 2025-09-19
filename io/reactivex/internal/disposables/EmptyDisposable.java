package io.reactivex.internal.disposables;

import io.reactivex.CompletableObserver;
import io.reactivex.MaybeObserver;
import io.reactivex.Observer;
import io.reactivex.SingleObserver;
import io.reactivex.internal.fuseable.QueueDisposable;

public enum EmptyDisposable implements QueueDisposable<Object> {
   private static final EmptyDisposable[] $VALUES;
   INSTANCE,
   NEVER;

   static {
      EmptyDisposable var1 = new EmptyDisposable("INSTANCE", 0);
      INSTANCE = var1;
      EmptyDisposable var0 = new EmptyDisposable("NEVER", 1);
      NEVER = var0;
      $VALUES = new EmptyDisposable[]{var1, var0};
   }

   public static void complete(CompletableObserver var0) {
      var0.onSubscribe(INSTANCE);
      var0.onComplete();
   }

   public static void complete(MaybeObserver<?> var0) {
      var0.onSubscribe(INSTANCE);
      var0.onComplete();
   }

   public static void complete(Observer<?> var0) {
      var0.onSubscribe(INSTANCE);
      var0.onComplete();
   }

   public static void error(Throwable var0, CompletableObserver var1) {
      var1.onSubscribe(INSTANCE);
      var1.onError(var0);
   }

   public static void error(Throwable var0, MaybeObserver<?> var1) {
      var1.onSubscribe(INSTANCE);
      var1.onError(var0);
   }

   public static void error(Throwable var0, Observer<?> var1) {
      var1.onSubscribe(INSTANCE);
      var1.onError(var0);
   }

   public static void error(Throwable var0, SingleObserver<?> var1) {
      var1.onSubscribe(INSTANCE);
      var1.onError(var0);
   }

   public void clear() {
   }

   public void dispose() {
   }

   public boolean isDisposed() {
      boolean var1;
      if (this == INSTANCE) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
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

   public Object poll() throws Exception {
      return null;
   }

   public int requestFusion(int var1) {
      return var1 & 2;
   }
}
