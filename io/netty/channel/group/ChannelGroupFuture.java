package io.netty.channel.group;

import io.netty.channel.Channel;
import io.netty.channel.ChannelFuture;
import io.netty.util.concurrent.Future;
import io.netty.util.concurrent.GenericFutureListener;
import java.util.Iterator;

public interface ChannelGroupFuture extends Future<Void>, Iterable<ChannelFuture> {
   ChannelGroupFuture addListener(GenericFutureListener<? extends Future<? super Void>> var1);

   ChannelGroupFuture addListeners(GenericFutureListener<? extends Future<? super Void>>... var1);

   ChannelGroupFuture await() throws InterruptedException;

   ChannelGroupFuture awaitUninterruptibly();

   ChannelGroupException cause();

   ChannelFuture find(Channel var1);

   ChannelGroup group();

   boolean isPartialFailure();

   boolean isPartialSuccess();

   boolean isSuccess();

   Iterator<ChannelFuture> iterator();

   ChannelGroupFuture removeListener(GenericFutureListener<? extends Future<? super Void>> var1);

   ChannelGroupFuture removeListeners(GenericFutureListener<? extends Future<? super Void>>... var1);

   ChannelGroupFuture sync() throws InterruptedException;

   ChannelGroupFuture syncUninterruptibly();
}
