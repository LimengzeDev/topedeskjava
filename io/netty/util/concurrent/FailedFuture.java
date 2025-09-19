package io.netty.util.concurrent;

import io.netty.util.internal.PlatformDependent;
import java.util.Objects;

public final class FailedFuture<V> extends CompleteFuture<V> {
   private final Throwable cause;

   public FailedFuture(EventExecutor var1, Throwable var2) {
      super(var1);
      Objects.requireNonNull(var2, "cause");
      this.cause = var2;
   }

   public Throwable cause() {
      return this.cause;
   }

   public V getNow() {
      return null;
   }

   public boolean isSuccess() {
      return false;
   }

   public Future<V> sync() {
      PlatformDependent.throwException(this.cause);
      return this;
   }

   public Future<V> syncUninterruptibly() {
      PlatformDependent.throwException(this.cause);
      return this;
   }
}
