package io.netty.util.concurrent;

import io.netty.util.internal.ObjectUtil;

public final class PromiseCombiner {
   private Promise<Void> aggregatePromise;
   private Throwable cause;
   private boolean doneAdding;
   private int doneCount;
   private int expectedCount;
   private final GenericFutureListener<Future<?>> listener = new GenericFutureListener<Future<?>>(this) {
      final PromiseCombiner this$0;

      {
         this.this$0 = var1;
      }

      public void operationComplete(Future<?> var1) throws Exception {
         PromiseCombiner.access$004(this.this$0);
         if (!var1.isSuccess() && this.this$0.cause == null) {
            this.this$0.cause = var1.cause();
         }

         if (this.this$0.doneCount == this.this$0.expectedCount && this.this$0.doneAdding) {
            this.this$0.tryPromise();
         }

      }
   };

   // $FF: synthetic method
   static int access$004(PromiseCombiner var0) {
      int var1 = var0.doneCount + 1;
      var0.doneCount = var1;
      return var1;
   }

   private void checkAddAllowed() {
      if (this.doneAdding) {
         throw new IllegalStateException("Adding promises is not allowed after finished adding");
      }
   }

   private boolean tryPromise() {
      Throwable var2 = this.cause;
      boolean var1;
      if (var2 == null) {
         var1 = this.aggregatePromise.trySuccess((Object)null);
      } else {
         var1 = this.aggregatePromise.tryFailure(var2);
      }

      return var1;
   }

   public void add(Future var1) {
      this.checkAddAllowed();
      ++this.expectedCount;
      var1.addListener(this.listener);
   }

   @Deprecated
   public void add(Promise var1) {
      this.add((Future)var1);
   }

   public void addAll(Future... var1) {
      int var3 = var1.length;

      for(int var2 = 0; var2 < var3; ++var2) {
         this.add(var1[var2]);
      }

   }

   @Deprecated
   public void addAll(Promise... var1) {
      this.addAll((Future[])var1);
   }

   public void finish(Promise<Void> var1) {
      if (!this.doneAdding) {
         this.doneAdding = true;
         this.aggregatePromise = (Promise)ObjectUtil.checkNotNull(var1, "aggregatePromise");
         if (this.doneCount == this.expectedCount) {
            this.tryPromise();
         }

      } else {
         throw new IllegalStateException("Already finished");
      }
   }
}
