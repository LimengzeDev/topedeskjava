package io.netty.util.concurrent;

import java.util.concurrent.Callable;
import java.util.concurrent.RunnableFuture;

class PromiseTask<V> extends DefaultPromise<V> implements RunnableFuture<V> {
   protected final Callable<V> task;

   PromiseTask(EventExecutor var1, Runnable var2, V var3) {
      this(var1, toCallable(var2, var3));
   }

   PromiseTask(EventExecutor var1, Callable<V> var2) {
      super(var1);
      this.task = var2;
   }

   static <T> Callable<T> toCallable(Runnable var0, T var1) {
      return new RunnableAdapter(var0, var1);
   }

   public final boolean equals(Object var1) {
      boolean var2;
      if (this == var1) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   public final int hashCode() {
      return System.identityHashCode(this);
   }

   public void run() {
      try {
         if (this.setUncancellableInternal()) {
            this.setSuccessInternal(this.task.call());
         }
      } catch (Throwable var3) {
         this.setFailureInternal(var3);
         return;
      }

   }

   public final Promise<V> setFailure(Throwable var1) {
      throw new IllegalStateException();
   }

   protected final Promise<V> setFailureInternal(Throwable var1) {
      super.setFailure(var1);
      return this;
   }

   public final Promise<V> setSuccess(V var1) {
      throw new IllegalStateException();
   }

   protected final Promise<V> setSuccessInternal(V var1) {
      super.setSuccess(var1);
      return this;
   }

   public final boolean setUncancellable() {
      throw new IllegalStateException();
   }

   protected final boolean setUncancellableInternal() {
      return super.setUncancellable();
   }

   protected StringBuilder toStringBuilder() {
      StringBuilder var1 = super.toStringBuilder();
      var1.setCharAt(var1.length() - 1, ',');
      var1.append(" task: ");
      var1.append(this.task);
      var1.append(')');
      return var1;
   }

   public final boolean tryFailure(Throwable var1) {
      return false;
   }

   protected final boolean tryFailureInternal(Throwable var1) {
      return super.tryFailure(var1);
   }

   public final boolean trySuccess(V var1) {
      return false;
   }

   protected final boolean trySuccessInternal(V var1) {
      return super.trySuccess(var1);
   }

   private static final class RunnableAdapter<T> implements Callable<T> {
      final T result;
      final Runnable task;

      RunnableAdapter(Runnable var1, T var2) {
         this.task = var1;
         this.result = var2;
      }

      public T call() {
         this.task.run();
         return this.result;
      }

      public String toString() {
         StringBuilder var1 = new StringBuilder();
         var1.append("Callable(task: ");
         var1.append(this.task);
         var1.append(", result: ");
         var1.append(this.result);
         var1.append(')');
         return var1.toString();
      }
   }
}
