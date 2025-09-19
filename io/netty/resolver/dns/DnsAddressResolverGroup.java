package io.netty.resolver.dns;

import io.netty.channel.ChannelFactory;
import io.netty.channel.EventLoop;
import io.netty.channel.ReflectiveChannelFactory;
import io.netty.channel.socket.DatagramChannel;
import io.netty.resolver.AddressResolver;
import io.netty.resolver.AddressResolverGroup;
import io.netty.resolver.InetSocketAddressResolver;
import io.netty.resolver.NameResolver;
import io.netty.util.concurrent.EventExecutor;
import io.netty.util.concurrent.Promise;
import io.netty.util.internal.PlatformDependent;
import io.netty.util.internal.StringUtil;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.util.List;
import java.util.concurrent.ConcurrentMap;

public class DnsAddressResolverGroup extends AddressResolverGroup<InetSocketAddress> {
   private final ChannelFactory<? extends DatagramChannel> channelFactory;
   private final DnsServerAddressStreamProvider nameServerProvider;
   private final ConcurrentMap<String, Promise<List<InetAddress>>> resolveAllsInProgress;
   private final ConcurrentMap<String, Promise<InetAddress>> resolvesInProgress;

   public DnsAddressResolverGroup(ChannelFactory<? extends DatagramChannel> var1, DnsServerAddressStreamProvider var2) {
      this.resolvesInProgress = PlatformDependent.newConcurrentHashMap();
      this.resolveAllsInProgress = PlatformDependent.newConcurrentHashMap();
      this.channelFactory = var1;
      this.nameServerProvider = var2;
   }

   public DnsAddressResolverGroup(Class<? extends DatagramChannel> var1, DnsServerAddressStreamProvider var2) {
      this((ChannelFactory)(new ReflectiveChannelFactory(var1)), var2);
   }

   protected AddressResolver<InetSocketAddress> newAddressResolver(EventLoop var1, NameResolver<InetAddress> var2) throws Exception {
      return new InetSocketAddressResolver(var1, var2);
   }

   protected NameResolver<InetAddress> newNameResolver(EventLoop var1, ChannelFactory<? extends DatagramChannel> var2, DnsServerAddressStreamProvider var3) throws Exception {
      return (new DnsNameResolverBuilder(var1)).channelFactory(var2).nameServerProvider(var3).build();
   }

   @Deprecated
   protected AddressResolver<InetSocketAddress> newResolver(EventLoop var1, ChannelFactory<? extends DatagramChannel> var2, DnsServerAddressStreamProvider var3) throws Exception {
      return this.newAddressResolver(var1, new InflightNameResolver(var1, this.newNameResolver(var1, var2, var3), this.resolvesInProgress, this.resolveAllsInProgress));
   }

   protected final AddressResolver<InetSocketAddress> newResolver(EventExecutor var1) throws Exception {
      if (var1 instanceof EventLoop) {
         return this.newResolver((EventLoop)var1, this.channelFactory, this.nameServerProvider);
      } else {
         StringBuilder var2 = new StringBuilder();
         var2.append("unsupported executor type: ");
         var2.append(StringUtil.simpleClassName((Object)var1));
         var2.append(" (expected: ");
         var2.append(StringUtil.simpleClassName(EventLoop.class));
         throw new IllegalStateException(var2.toString());
      }
   }
}
