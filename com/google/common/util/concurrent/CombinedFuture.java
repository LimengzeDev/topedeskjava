package com.google.common.util.concurrent;

import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableCollection;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;

final class CombinedFuture<V> extends AggregateFuture<Object, V> {
   CombinedFuture(ImmutableCollection<? extends ListenableFuture<?>> var1, boolean var2, Executor var3, AsyncCallable<V> var4) {
      this.init(new CombinedFutureRunningState(this, var1, var2, new AsyncCallableInterruptibleTask(this, var4, var3)));
   }

   CombinedFuture(ImmutableCollection<? extends ListenableFuture<?>> var1, boolean var2, Executor var3, Callable<V> var4) {
      this.init(new CombinedFutureRunningState(this, var1, var2, new CallableInterruptibleTask(this, var4, var3)));
   }

   private final class AsyncCallableInterruptibleTask extends CombinedFuture<V>.CombinedFutureInterruptibleTask<ListenableFuture<V>> {
      private final AsyncCallable<V> callable;
      final CombinedFuture this$0;

      public AsyncCallableInterruptibleTask(CombinedFuture var1, AsyncCallable var2, Executor var3) {
         super(var1, var3);
         this.this$0 = var1;
         this.callable = (AsyncCallable)Preconditions.checkNotNull(var2);
      }

      ListenableFuture<V> runInterruptibly() throws Exception {
         this.thrownByExecute = false;
         return (ListenableFuture)Preconditions.checkNotNull(this.callable.call(), "AsyncCallable.call returned null instead of a Future. Did you mean to return immediateFuture(null)? %s", this.callable);
      }

      void setValue(ListenableFuture<V> var1) {
         this.this$0.setFuture(var1);
         this.this$0.releaseResources();
      }

      String toPendingString() {
         return this.callable.toString();
      }
   }

   private final class CallableInterruptibleTask extends CombinedFuture<V>.CombinedFutureInterruptibleTask<V> {
      private final Callable<V> callable;
      final CombinedFuture this$0;

      public CallableInterruptibleTask(CombinedFuture var1, Callable var2, Executor var3) {
         super(var1, var3);
         this.this$0 = var1;
         this.callable = (Callable)Preconditions.checkNotNull(var2);
      }

      V runInterruptibly() throws Exception {
         this.thrownByExecute = false;
         return this.callable.call();
      }

      void setValue(V var1) {
         this.this$0.set(var1);
      }

      String toPendingString() {
         return this.callable.toString();
      }
   }

   private abstract class CombinedFutureInterruptibleTask<T> extends InterruptibleTask<T> {
      private final Executor listenerExecutor;
      final CombinedFuture this$0;
      boolean thrownByExecute;

      public CombinedFutureInterruptibleTask(CombinedFuture var1, Executor var2) {
         this.this$0 = var1;
         this.thrownByExecute = true;
         this.listenerExecutor = (Executor)Preconditions.checkNotNull(var2);
      }

      final void afterRanInterruptibly(T var1, Throwable var2) {
         if (var2 != null) {
            if (var2 instanceof ExecutionException) {
               this.this$0.setException(var2.getCause());
            } else if (var2 instanceof CancellationException) {
               this.this$0.cancel(false);
            } else {
               this.this$0.setException(var2);
            }
         } else {
            this.setValue(var1);
         }

      }

      final void execute() {
         try {
            this.listenerExecutor.execute(this);
         } catch (RejectedExecutionException var2) {
            if (this.thrownByExecute) {
               this.this$0.setException(var2);
            }
         }

      }

      final boolean isDone() {
         return this.this$0.isDone();
      }

      abstract void setValue(T var1);
   }

   private final class CombinedFutureRunningState extends AggregateFuture<Object, V>.RunningState {
      private CombinedFutureInterruptibleTask task;
      final CombinedFuture this$0;

      CombinedFutureRunningState(CombinedFuture var1, ImmutableCollection var2, boolean var3, CombinedFutureInterruptibleTask var4) {
         super(var2, var3, false);
         this.this$0 = var1;
         this.task = var4;
      }

      void collectOneValue(boolean var1, int var2, @NullableDecl Object var3) {
      }

      void handleAllCompleted() {
         CombinedFutureInterruptibleTask var1 = this.task;
         if (var1 != null) {
            var1.execute();
         } else {
            Preconditions.checkState(this.this$0.isDone());
         }

      }

      void interruptTask() {
         CombinedFutureInterruptibleTask var1 = this.task;
         if (var1 != null) {
            var1.interruptTask();
         }

      }

      void releaseResourcesAfterFailure() {
         super.releaseResourcesAfterFailure();
         this.task = null;
      }
   }
}
