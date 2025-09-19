package io.netty.util.concurrent;

import java.util.concurrent.TimeUnit;

public interface Future<V> extends java.util.concurrent.Future<V> {
   Future<V> addListener(GenericFutureListener<? extends Future<? super V>> var1);

   Future<V> addListeners(GenericFutureListener<? extends Future<? super V>>... var1);

   Future<V> await() throws InterruptedException;

   boolean await(long var1) throws InterruptedException;

   boolean await(long var1, TimeUnit var3) throws InterruptedException;

   Future<V> awaitUninterruptibly();

   boolean awaitUninterruptibly(long var1);

   boolean awaitUninterruptibly(long var1, TimeUnit var3);

   boolean cancel(boolean var1);

   Throwable cause();

   V getNow();

   boolean isCancellable();

   boolean isSuccess();

   Future<V> removeListener(GenericFutureListener<? extends Future<? super V>> var1);

   Future<V> removeListeners(GenericFutureListener<? extends Future<? super V>>... var1);

   Future<V> sync() throws InterruptedException;

   Future<V> syncUninterruptibly();
}
