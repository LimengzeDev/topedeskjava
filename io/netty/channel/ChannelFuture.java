package io.netty.channel;

import io.netty.util.concurrent.Future;
import io.netty.util.concurrent.GenericFutureListener;

public interface ChannelFuture extends Future<Void> {
   ChannelFuture addListener(GenericFutureListener<? extends Future<? super Void>> var1);

   ChannelFuture addListeners(GenericFutureListener<? extends Future<? super Void>>... var1);

   ChannelFuture await() throws InterruptedException;

   ChannelFuture awaitUninterruptibly();

   Channel channel();

   boolean isVoid();

   ChannelFuture removeListener(GenericFutureListener<? extends Future<? super Void>> var1);

   ChannelFuture removeListeners(GenericFutureListener<? extends Future<? super Void>>... var1);

   ChannelFuture sync() throws InterruptedException;

   ChannelFuture syncUninterruptibly();
}
