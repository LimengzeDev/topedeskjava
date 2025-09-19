package io.netty.resolver.dns;

import io.netty.util.internal.PlatformDependent;

public final class DnsServerAddressStreamProviders {
   private static final DnsServerAddressStreamProvider DEFAULT_DNS_SERVER_ADDRESS_STREAM_PROVIDER;

   static {
      Object var0;
      if (PlatformDependent.isWindows()) {
         var0 = DefaultDnsServerAddressStreamProvider.INSTANCE;
      } else {
         var0 = UnixResolverDnsServerAddressStreamProvider.parseSilently();
      }

      DEFAULT_DNS_SERVER_ADDRESS_STREAM_PROVIDER = (DnsServerAddressStreamProvider)var0;
   }

   private DnsServerAddressStreamProviders() {
   }

   public static DnsServerAddressStreamProvider platformDefault() {
      return DEFAULT_DNS_SERVER_ADDRESS_STREAM_PROVIDER;
   }
}
