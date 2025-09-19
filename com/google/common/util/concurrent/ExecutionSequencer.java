package com.google.common.util.concurrent;

import com.google.common.base.Preconditions;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;

public final class ExecutionSequencer {
   private final AtomicReference<ListenableFuture<Object>> ref = new AtomicReference(Futures.immediateFuture((Object)null));

   private ExecutionSequencer() {
   }

   public static ExecutionSequencer create() {
      return new ExecutionSequencer();
   }

   public <T> ListenableFuture<T> submit(Callable<T> var1, Executor var2) {
      Preconditions.checkNotNull(var1);
      return this.submitAsync(new AsyncCallable<T>(this, var1) {
         final ExecutionSequencer this$0;
         final Callable val$callable;

         {
            this.this$0 = var1;
            this.val$callable = var2;
         }

         public ListenableFuture<T> call() throws Exception {
            return Futures.immediateFuture(this.val$callable.call());
         }

         public String toString() {
            return this.val$callable.toString();
         }
      }, var2);
   }

   public <T> ListenableFuture<T> submitAsync(AsyncCallable<T> var1, Executor var2) {
      Preconditions.checkNotNull(var1);
      AtomicReference var3 = new AtomicReference(ExecutionSequencer.RunningState.NOT_RUN);
      AsyncCallable var5 = new AsyncCallable<T>(this, var3, var1) {
         final ExecutionSequencer this$0;
         final AsyncCallable val$callable;
         final AtomicReference val$runningState;

         {
            this.this$0 = var1;
            this.val$runningState = var2;
            this.val$callable = var3;
         }

         public ListenableFuture<T> call() throws Exception {
            return !this.val$runningState.compareAndSet(ExecutionSequencer.RunningState.NOT_RUN, ExecutionSequencer.RunningState.STARTED) ? Futures.immediateCancelledFuture() : this.val$callable.call();
         }

         public String toString() {
            return this.val$callable.toString();
         }
      };
      SettableFuture var7 = SettableFuture.create();
      ListenableFuture var4 = (ListenableFuture)this.ref.getAndSet(var7);
      ListenableFuture var9 = Futures.submitAsync(var5, new Executor(this, var4, var2) {
         final ExecutionSequencer this$0;
         final Executor val$executor;
         final ListenableFuture val$oldFuture;

         {
            this.this$0 = var1;
            this.val$oldFuture = var2;
            this.val$executor = var3;
         }

         public void execute(Runnable var1) {
            this.val$oldFuture.addListener(var1, this.val$executor);
         }
      });
      ListenableFuture var6 = Futures.nonCancellationPropagating(var9);
      Runnable var8 = new Runnable(this, var9, var6, var3, var7, var4) {
         final ExecutionSequencer this$0;
         final SettableFuture val$newFuture;
         final ListenableFuture val$oldFuture;
         final ListenableFuture val$outputFuture;
         final AtomicReference val$runningState;
         final ListenableFuture val$taskFuture;

         {
            this.this$0 = var1;
            this.val$taskFuture = var2;
            this.val$outputFuture = var3;
            this.val$runningState = var4;
            this.val$newFuture = var5;
            this.val$oldFuture = var6;
         }

         public void run() {
            if (this.val$taskFuture.isDone() || this.val$outputFuture.isCancelled() && this.val$runningState.compareAndSet(ExecutionSequencer.RunningState.NOT_RUN, ExecutionSequencer.RunningState.CANCELLED)) {
               this.val$newFuture.setFuture(this.val$oldFuture);
            }

         }
      };
      var6.addListener(var8, MoreExecutors.directExecutor());
      var9.addListener(var8, MoreExecutors.directExecutor());
      return var6;
   }

   static enum RunningState {
      private static final RunningState[] $VALUES;
      CANCELLED,
      NOT_RUN,
      STARTED;

      static {
         RunningState var0 = new RunningState("NOT_RUN", 0);
         NOT_RUN = var0;
         RunningState var1 = new RunningState("CANCELLED", 1);
         CANCELLED = var1;
         RunningState var2 = new RunningState("STARTED", 2);
         STARTED = var2;
         $VALUES = new RunningState[]{var0, var1, var2};
      }
   }
}
