package io.netty.resolver.dns;

import io.netty.channel.ChannelFactory;
import io.netty.channel.EventLoop;
import io.netty.channel.ReflectiveChannelFactory;
import io.netty.channel.socket.DatagramChannel;
import io.netty.channel.socket.InternetProtocolFamily;
import io.netty.resolver.HostsFileEntriesResolver;
import io.netty.resolver.ResolvedAddressTypes;
import io.netty.util.internal.ObjectUtil;
import java.util.ArrayList;
import java.util.Iterator;

public final class DnsNameResolverBuilder {
   private DnsCache authoritativeDnsServerCache;
   private ChannelFactory<? extends DatagramChannel> channelFactory;
   private boolean decodeIdn;
   private DnsQueryLifecycleObserverFactory dnsQueryLifecycleObserverFactory;
   private DnsServerAddressStreamProvider dnsServerAddressStreamProvider;
   private final EventLoop eventLoop;
   private HostsFileEntriesResolver hostsFileEntriesResolver;
   private int maxPayloadSize;
   private int maxQueriesPerResolve;
   private Integer maxTtl;
   private Integer minTtl;
   private int ndots;
   private Integer negativeTtl;
   private boolean optResourceEnabled;
   private long queryTimeoutMillis = 5000L;
   private boolean recursionDesired;
   private DnsCache resolveCache;
   private ResolvedAddressTypes resolvedAddressTypes;
   private String[] searchDomains;
   private boolean traceEnabled;

   public DnsNameResolverBuilder(EventLoop var1) {
      this.resolvedAddressTypes = DnsNameResolver.DEFAULT_RESOLVE_ADDRESS_TYPES;
      this.recursionDesired = true;
      this.maxQueriesPerResolve = 16;
      this.maxPayloadSize = 4096;
      this.optResourceEnabled = true;
      this.hostsFileEntriesResolver = HostsFileEntriesResolver.DEFAULT;
      this.dnsServerAddressStreamProvider = DnsServerAddressStreamProviders.platformDefault();
      this.dnsQueryLifecycleObserverFactory = NoopDnsQueryLifecycleObserverFactory.INSTANCE;
      this.ndots = -1;
      this.decodeIdn = true;
      this.eventLoop = var1;
   }

   public static ResolvedAddressTypes computeResolvedAddressTypes(InternetProtocolFamily... var0) {
      if (var0 != null && var0.length != 0) {
         if (var0.length > 2) {
            throw new IllegalArgumentException("No more than 2 InternetProtocolFamilies");
         } else {
            int var1 = null.$SwitchMap$io$netty$channel$socket$InternetProtocolFamily[var0[0].ordinal()];
            ResolvedAddressTypes var2;
            if (var1 != 1) {
               if (var1 != 2) {
                  throw new IllegalArgumentException("Couldn't resolve ResolvedAddressTypes from InternetProtocolFamily array");
               } else {
                  if (var0.length >= 2 && var0[1] == InternetProtocolFamily.IPv4) {
                     var2 = ResolvedAddressTypes.IPV6_PREFERRED;
                  } else {
                     var2 = ResolvedAddressTypes.IPV6_ONLY;
                  }

                  return var2;
               }
            } else {
               if (var0.length >= 2 && var0[1] == InternetProtocolFamily.IPv6) {
                  var2 = ResolvedAddressTypes.IPV4_PREFERRED;
               } else {
                  var2 = ResolvedAddressTypes.IPV4_ONLY;
               }

               return var2;
            }
         }
      } else {
         return DnsNameResolver.DEFAULT_RESOLVE_ADDRESS_TYPES;
      }
   }

   private DnsCache newCache() {
      return new DefaultDnsCache(ObjectUtil.intValue(this.minTtl, 0), ObjectUtil.intValue(this.maxTtl, Integer.MAX_VALUE), ObjectUtil.intValue(this.negativeTtl, 0));
   }

   public DnsNameResolverBuilder authoritativeDnsServerCache(DnsCache var1) {
      this.authoritativeDnsServerCache = var1;
      return this;
   }

   public DnsNameResolver build() {
      DnsCache var1 = this.resolveCache;
      if (var1 != null && (this.minTtl != null || this.maxTtl != null || this.negativeTtl != null)) {
         throw new IllegalStateException("resolveCache and TTLs are mutually exclusive");
      } else if (this.authoritativeDnsServerCache != null && (this.minTtl != null || this.maxTtl != null || this.negativeTtl != null)) {
         throw new IllegalStateException("authoritativeDnsServerCache and TTLs are mutually exclusive");
      } else {
         if (var1 == null) {
            var1 = this.newCache();
         }

         DnsCache var2 = this.authoritativeDnsServerCache;
         if (var2 == null) {
            var2 = this.newCache();
         }

         return new DnsNameResolver(this.eventLoop, this.channelFactory, var1, var2, this.dnsQueryLifecycleObserverFactory, this.queryTimeoutMillis, this.resolvedAddressTypes, this.recursionDesired, this.maxQueriesPerResolve, this.traceEnabled, this.maxPayloadSize, this.optResourceEnabled, this.hostsFileEntriesResolver, this.dnsServerAddressStreamProvider, this.searchDomains, this.ndots, this.decodeIdn);
      }
   }

   public DnsNameResolverBuilder channelFactory(ChannelFactory<? extends DatagramChannel> var1) {
      this.channelFactory = var1;
      return this;
   }

   public DnsNameResolverBuilder channelType(Class<? extends DatagramChannel> var1) {
      return this.channelFactory(new ReflectiveChannelFactory(var1));
   }

   public DnsNameResolverBuilder decodeIdn(boolean var1) {
      this.decodeIdn = var1;
      return this;
   }

   public DnsNameResolverBuilder dnsQueryLifecycleObserverFactory(DnsQueryLifecycleObserverFactory var1) {
      this.dnsQueryLifecycleObserverFactory = (DnsQueryLifecycleObserverFactory)ObjectUtil.checkNotNull(var1, "lifecycleObserverFactory");
      return this;
   }

   public DnsNameResolverBuilder hostsFileEntriesResolver(HostsFileEntriesResolver var1) {
      this.hostsFileEntriesResolver = var1;
      return this;
   }

   public DnsNameResolverBuilder maxPayloadSize(int var1) {
      this.maxPayloadSize = var1;
      return this;
   }

   public DnsNameResolverBuilder maxQueriesPerResolve(int var1) {
      this.maxQueriesPerResolve = var1;
      return this;
   }

   public DnsNameResolverBuilder nameServerProvider(DnsServerAddressStreamProvider var1) {
      this.dnsServerAddressStreamProvider = (DnsServerAddressStreamProvider)ObjectUtil.checkNotNull(var1, "dnsServerAddressStreamProvider");
      return this;
   }

   public DnsNameResolverBuilder ndots(int var1) {
      this.ndots = var1;
      return this;
   }

   public DnsNameResolverBuilder negativeTtl(int var1) {
      this.negativeTtl = var1;
      return this;
   }

   public DnsNameResolverBuilder optResourceEnabled(boolean var1) {
      this.optResourceEnabled = var1;
      return this;
   }

   public DnsNameResolverBuilder queryTimeoutMillis(long var1) {
      this.queryTimeoutMillis = var1;
      return this;
   }

   public DnsNameResolverBuilder recursionDesired(boolean var1) {
      this.recursionDesired = var1;
      return this;
   }

   public DnsNameResolverBuilder resolveCache(DnsCache var1) {
      this.resolveCache = var1;
      return this;
   }

   public DnsNameResolverBuilder resolvedAddressTypes(ResolvedAddressTypes var1) {
      this.resolvedAddressTypes = var1;
      return this;
   }

   public DnsNameResolverBuilder searchDomains(Iterable<String> var1) {
      ObjectUtil.checkNotNull(var1, "searchDomains");
      ArrayList var2 = new ArrayList(4);
      Iterator var3 = var1.iterator();

      while(var3.hasNext()) {
         String var4 = (String)var3.next();
         if (var4 == null) {
            break;
         }

         if (!var2.contains(var4)) {
            var2.add(var4);
         }
      }

      this.searchDomains = (String[])var2.toArray(new String[var2.size()]);
      return this;
   }

   public DnsNameResolverBuilder traceEnabled(boolean var1) {
      this.traceEnabled = var1;
      return this;
   }

   public DnsNameResolverBuilder ttl(int var1, int var2) {
      this.maxTtl = var2;
      this.minTtl = var1;
      return this;
   }
}
