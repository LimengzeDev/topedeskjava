package io.netty.resolver.dns;

import io.netty.channel.EventLoop;
import io.netty.handler.codec.dns.DnsRecord;
import io.netty.handler.codec.dns.DnsRecordType;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.List;

final class DnsAddressResolveContext extends DnsResolveContext<InetAddress> {
   private final DnsCache resolveCache;

   DnsAddressResolveContext(DnsNameResolver var1, String var2, DnsRecord[] var3, DnsServerAddressStream var4, DnsCache var5) {
      super(var1, var2, 1, var1.resolveRecordTypes(), var3, var4);
      this.resolveCache = var5;
   }

   void cache(String var1, DnsRecord[] var2, DnsRecord var3, InetAddress var4) {
      this.resolveCache.cache(var1, var2, var4, var3.timeToLive(), this.parent.ch.eventLoop());
   }

   void cache(String var1, DnsRecord[] var2, UnknownHostException var3) {
      this.resolveCache.cache(var1, var2, var3, this.parent.ch.eventLoop());
   }

   boolean containsExpectedResult(List<InetAddress> var1) {
      int var3 = var1.size();
      Class var4 = this.parent.preferredAddressType().addressType();

      for(int var2 = 0; var2 < var3; ++var2) {
         if (var4.isInstance((InetAddress)var1.get(var2))) {
            return true;
         }
      }

      return false;
   }

   InetAddress convertRecord(DnsRecord var1, String var2, DnsRecord[] var3, EventLoop var4) {
      return DnsAddressDecoder.decodeAddress(var1, var2, this.parent.isDecodeIdn());
   }

   DnsResolveContext<InetAddress> newResolverContext(DnsNameResolver var1, String var2, int var3, DnsRecordType[] var4, DnsRecord[] var5, DnsServerAddressStream var6) {
      return new DnsAddressResolveContext(var1, var2, var5, var6, this.resolveCache);
   }
}
