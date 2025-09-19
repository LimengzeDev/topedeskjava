package io.netty.util.concurrent;

public interface EventExecutor extends EventExecutorGroup {
   boolean inEventLoop();

   boolean inEventLoop(Thread var1);

   <V> Future<V> newFailedFuture(Throwable var1);

   <V> ProgressivePromise<V> newProgressivePromise();

   <V> Promise<V> newPromise();

   <V> Future<V> newSucceededFuture(V var1);

   EventExecutor next();

   EventExecutorGroup parent();
}
