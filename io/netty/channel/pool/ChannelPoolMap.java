package io.netty.channel.pool;

public interface ChannelPoolMap<K, P extends ChannelPool> {
   boolean contains(K var1);

   P get(K var1);
}
