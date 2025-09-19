package io.netty.resolver.dns;

import io.netty.util.internal.logging.InternalLogger;
import java.net.InetSocketAddress;
import java.util.List;

public final class DefaultDnsServerAddressStreamProvider implements DnsServerAddressStreamProvider {
   private static final DnsServerAddresses DEFAULT_NAME_SERVERS;
   private static final InetSocketAddress[] DEFAULT_NAME_SERVER_ARRAY;
   private static final List<InetSocketAddress> DEFAULT_NAME_SERVER_LIST;
   static final int DNS_PORT = 53;
   public static final DefaultDnsServerAddressStreamProvider INSTANCE;
   private static final InternalLogger logger;

   static {
      // $FF: Couldn't be decompiled
   }

   private DefaultDnsServerAddressStreamProvider() {
   }

   static InetSocketAddress[] defaultAddressArray() {
      return (InetSocketAddress[])DEFAULT_NAME_SERVER_ARRAY.clone();
   }

   public static List<InetSocketAddress> defaultAddressList() {
      return DEFAULT_NAME_SERVER_LIST;
   }

   public static DnsServerAddresses defaultAddresses() {
      return DEFAULT_NAME_SERVERS;
   }

   public DnsServerAddressStream nameServerAddressStream(String var1) {
      return DEFAULT_NAME_SERVERS.stream();
   }
}
