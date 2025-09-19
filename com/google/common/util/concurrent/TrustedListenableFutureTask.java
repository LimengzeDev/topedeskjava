package com.google.common.util.concurrent;

import com.google.common.base.Preconditions;
import java.util.concurrent.Callable;
import java.util.concurrent.Executors;
import java.util.concurrent.RunnableFuture;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;

class TrustedListenableFutureTask<V> extends FluentFuture.TrustedFuture<V> implements RunnableFuture<V> {
   private volatile InterruptibleTask<?> task;

   TrustedListenableFutureTask(AsyncCallable<V> var1) {
      this.task = new TrustedFutureInterruptibleAsyncTask(this, var1);
   }

   TrustedListenableFutureTask(Callable<V> var1) {
      this.task = new TrustedFutureInterruptibleTask(this, var1);
   }

   static <V> TrustedListenableFutureTask<V> create(AsyncCallable<V> var0) {
      return new TrustedListenableFutureTask(var0);
   }

   static <V> TrustedListenableFutureTask<V> create(Runnable var0, @NullableDecl V var1) {
      return new TrustedListenableFutureTask(Executors.callable(var0, var1));
   }

   static <V> TrustedListenableFutureTask<V> create(Callable<V> var0) {
      return new TrustedListenableFutureTask(var0);
   }

   protected void afterDone() {
      super.afterDone();
      if (this.wasInterrupted()) {
         InterruptibleTask var1 = this.task;
         if (var1 != null) {
            var1.interruptTask();
         }
      }

      this.task = null;
   }

   protected String pendingToString() {
      InterruptibleTask var2 = this.task;
      if (var2 != null) {
         StringBuilder var1 = new StringBuilder();
         var1.append("task=[");
         var1.append(var2);
         var1.append("]");
         return var1.toString();
      } else {
         return super.pendingToString();
      }
   }

   public void run() {
      InterruptibleTask var1 = this.task;
      if (var1 != null) {
         var1.run();
      }

      this.task = null;
   }

   private final class TrustedFutureInterruptibleAsyncTask extends InterruptibleTask<ListenableFuture<V>> {
      private final AsyncCallable<V> callable;
      final TrustedListenableFutureTask this$0;

      TrustedFutureInterruptibleAsyncTask(TrustedListenableFutureTask var1, AsyncCallable var2) {
         this.this$0 = var1;
         this.callable = (AsyncCallable)Preconditions.checkNotNull(var2);
      }

      void afterRanInterruptibly(ListenableFuture<V> var1, Throwable var2) {
         if (var2 == null) {
            this.this$0.setFuture(var1);
         } else {
            this.this$0.setException(var2);
         }

      }

      final boolean isDone() {
         return this.this$0.isDone();
      }

      ListenableFuture<V> runInterruptibly() throws Exception {
         return (ListenableFuture)Preconditions.checkNotNull(this.callable.call(), "AsyncCallable.call returned null instead of a Future. Did you mean to return immediateFuture(null)? %s", this.callable);
      }

      String toPendingString() {
         return this.callable.toString();
      }
   }

   private final class TrustedFutureInterruptibleTask extends InterruptibleTask<V> {
      private final Callable<V> callable;
      final TrustedListenableFutureTask this$0;

      TrustedFutureInterruptibleTask(TrustedListenableFutureTask var1, Callable var2) {
         this.this$0 = var1;
         this.callable = (Callable)Preconditions.checkNotNull(var2);
      }

      void afterRanInterruptibly(V var1, Throwable var2) {
         if (var2 == null) {
            this.this$0.set(var1);
         } else {
            this.this$0.setException(var2);
         }

      }

      final boolean isDone() {
         return this.this$0.isDone();
      }

      V runInterruptibly() throws Exception {
         return this.callable.call();
      }

      String toPendingString() {
         return this.callable.toString();
      }
   }
}
