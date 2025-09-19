package io.netty.channel.group;

import io.netty.channel.Channel;
import io.netty.channel.ChannelId;
import java.util.Set;

public interface ChannelGroup extends Set<Channel>, Comparable<ChannelGroup> {
   ChannelGroupFuture close();

   ChannelGroupFuture close(ChannelMatcher var1);

   @Deprecated
   ChannelGroupFuture deregister();

   @Deprecated
   ChannelGroupFuture deregister(ChannelMatcher var1);

   ChannelGroupFuture disconnect();

   ChannelGroupFuture disconnect(ChannelMatcher var1);

   Channel find(ChannelId var1);

   ChannelGroup flush();

   ChannelGroup flush(ChannelMatcher var1);

   @Deprecated
   ChannelGroupFuture flushAndWrite(Object var1);

   @Deprecated
   ChannelGroupFuture flushAndWrite(Object var1, ChannelMatcher var2);

   String name();

   ChannelGroupFuture newCloseFuture();

   ChannelGroupFuture newCloseFuture(ChannelMatcher var1);

   ChannelGroupFuture write(Object var1);

   ChannelGroupFuture write(Object var1, ChannelMatcher var2);

   ChannelGroupFuture write(Object var1, ChannelMatcher var2, boolean var3);

   ChannelGroupFuture writeAndFlush(Object var1);

   ChannelGroupFuture writeAndFlush(Object var1, ChannelMatcher var2);

   ChannelGroupFuture writeAndFlush(Object var1, ChannelMatcher var2, boolean var3);
}
