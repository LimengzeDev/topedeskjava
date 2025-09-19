package io.netty.util.concurrent;

import java.util.Objects;
import java.util.concurrent.TimeUnit;

public abstract class CompleteFuture<V> extends AbstractFuture<V> {
   private final EventExecutor executor;

   protected CompleteFuture(EventExecutor var1) {
      this.executor = var1;
   }

   public Future<V> addListener(GenericFutureListener<? extends Future<? super V>> var1) {
      Objects.requireNonNull(var1, "listener");
      DefaultPromise.notifyListener(this.executor(), this, var1);
      return this;
   }

   public Future<V> addListeners(GenericFutureListener<? extends Future<? super V>>... var1) {
      Objects.requireNonNull(var1, "listeners");
      int var3 = var1.length;

      for(int var2 = 0; var2 < var3; ++var2) {
         GenericFutureListener var4 = var1[var2];
         if (var4 == null) {
            break;
         }

         DefaultPromise.notifyListener(this.executor(), this, var4);
      }

      return this;
   }

   public Future<V> await() throws InterruptedException {
      if (!Thread.interrupted()) {
         return this;
      } else {
         throw new InterruptedException();
      }
   }

   public boolean await(long var1) throws InterruptedException {
      if (!Thread.interrupted()) {
         return true;
      } else {
         throw new InterruptedException();
      }
   }

   public boolean await(long var1, TimeUnit var3) throws InterruptedException {
      if (!Thread.interrupted()) {
         return true;
      } else {
         throw new InterruptedException();
      }
   }

   public Future<V> awaitUninterruptibly() {
      return this;
   }

   public boolean awaitUninterruptibly(long var1) {
      return true;
   }

   public boolean awaitUninterruptibly(long var1, TimeUnit var3) {
      return true;
   }

   public boolean cancel(boolean var1) {
      return false;
   }

   protected EventExecutor executor() {
      return this.executor;
   }

   public boolean isCancellable() {
      return false;
   }

   public boolean isCancelled() {
      return false;
   }

   public boolean isDone() {
      return true;
   }

   public Future<V> removeListener(GenericFutureListener<? extends Future<? super V>> var1) {
      return this;
   }

   public Future<V> removeListeners(GenericFutureListener<? extends Future<? super V>>... var1) {
      return this;
   }

   public Future<V> sync() throws InterruptedException {
      return this;
   }

   public Future<V> syncUninterruptibly() {
      return this;
   }
}
