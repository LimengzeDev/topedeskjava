package io.netty.channel;

import io.netty.util.concurrent.Future;
import io.netty.util.concurrent.GenericFutureListener;
import io.netty.util.concurrent.Promise;

public interface ChannelPromise extends ChannelFuture, Promise<Void> {
   ChannelPromise addListener(GenericFutureListener<? extends Future<? super Void>> var1);

   ChannelPromise addListeners(GenericFutureListener<? extends Future<? super Void>>... var1);

   ChannelPromise await() throws InterruptedException;

   ChannelPromise awaitUninterruptibly();

   Channel channel();

   ChannelPromise removeListener(GenericFutureListener<? extends Future<? super Void>> var1);

   ChannelPromise removeListeners(GenericFutureListener<? extends Future<? super Void>>... var1);

   ChannelPromise setFailure(Throwable var1);

   ChannelPromise setSuccess();

   ChannelPromise setSuccess(Void var1);

   ChannelPromise sync() throws InterruptedException;

   ChannelPromise syncUninterruptibly();

   boolean trySuccess();

   ChannelPromise unvoid();
}
