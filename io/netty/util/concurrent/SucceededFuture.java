package io.netty.util.concurrent;

public final class SucceededFuture<V> extends CompleteFuture<V> {
   private final V result;

   public SucceededFuture(EventExecutor var1, V var2) {
      super(var1);
      this.result = var2;
   }

   public Throwable cause() {
      return null;
   }

   public V getNow() {
      return this.result;
   }

   public boolean isSuccess() {
      return true;
   }
}
