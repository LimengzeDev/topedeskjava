package io.netty.util.concurrent;

public class DefaultProgressivePromise<V> extends DefaultPromise<V> implements ProgressivePromise<V> {
   protected DefaultProgressivePromise() {
   }

   public DefaultProgressivePromise(EventExecutor var1) {
      super(var1);
   }

   public ProgressivePromise<V> addListener(GenericFutureListener<? extends Future<? super V>> var1) {
      super.addListener(var1);
      return this;
   }

   public ProgressivePromise<V> addListeners(GenericFutureListener<? extends Future<? super V>>... var1) {
      super.addListeners(var1);
      return this;
   }

   public ProgressivePromise<V> await() throws InterruptedException {
      super.await();
      return this;
   }

   public ProgressivePromise<V> awaitUninterruptibly() {
      super.awaitUninterruptibly();
      return this;
   }

   public ProgressivePromise<V> removeListener(GenericFutureListener<? extends Future<? super V>> var1) {
      super.removeListener(var1);
      return this;
   }

   public ProgressivePromise<V> removeListeners(GenericFutureListener<? extends Future<? super V>>... var1) {
      super.removeListeners(var1);
      return this;
   }

   public ProgressivePromise<V> setFailure(Throwable var1) {
      super.setFailure(var1);
      return this;
   }

   public ProgressivePromise<V> setProgress(long var1, long var3) {
      StringBuilder var5;
      if (var3 < 0L) {
         var3 = -1L;
         if (var1 < 0L) {
            var5 = new StringBuilder();
            var5.append("progress: ");
            var5.append(var1);
            var5.append(" (expected: >= 0)");
            throw new IllegalArgumentException(var5.toString());
         }
      } else if (var1 < 0L || var1 > var3) {
         var5 = new StringBuilder();
         var5.append("progress: ");
         var5.append(var1);
         var5.append(" (expected: 0 <= progress <= total (");
         var5.append(var3);
         var5.append("))");
         throw new IllegalArgumentException(var5.toString());
      }

      if (!this.isDone()) {
         this.notifyProgressiveListeners(var1, var3);
         return this;
      } else {
         throw new IllegalStateException("complete already");
      }
   }

   public ProgressivePromise<V> setSuccess(V var1) {
      super.setSuccess(var1);
      return this;
   }

   public ProgressivePromise<V> sync() throws InterruptedException {
      super.sync();
      return this;
   }

   public ProgressivePromise<V> syncUninterruptibly() {
      super.syncUninterruptibly();
      return this;
   }

   public boolean tryProgress(long var1, long var3) {
      if (var3 < 0L) {
         var3 = -1L;
         if (var1 < 0L || this.isDone()) {
            return false;
         }
      } else if (var1 < 0L || var1 > var3 || this.isDone()) {
         return false;
      }

      this.notifyProgressiveListeners(var1, var3);
      return true;
   }
}
