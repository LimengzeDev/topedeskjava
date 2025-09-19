package io.netty.channel.socket;

import io.netty.util.NetUtil;
import java.net.Inet4Address;
import java.net.Inet6Address;
import java.net.InetAddress;

public enum InternetProtocolFamily {
   private static final InternetProtocolFamily[] $VALUES;
   IPv4,
   IPv6;

   private final int addressNumber;
   private final Class<? extends InetAddress> addressType;
   private final InetAddress localHost;

   static {
      InternetProtocolFamily var1 = new InternetProtocolFamily("IPv4", 0, Inet4Address.class, 1, NetUtil.LOCALHOST4);
      IPv4 = var1;
      InternetProtocolFamily var0 = new InternetProtocolFamily("IPv6", 1, Inet6Address.class, 2, NetUtil.LOCALHOST6);
      IPv6 = var0;
      $VALUES = new InternetProtocolFamily[]{var1, var0};
   }

   private InternetProtocolFamily(Class var3, int var4, InetAddress var5) {
      this.addressType = var3;
      this.addressNumber = var4;
      this.localHost = var5;
   }

   public static InternetProtocolFamily of(InetAddress var0) {
      if (var0 instanceof Inet4Address) {
         return IPv4;
      } else if (var0 instanceof Inet6Address) {
         return IPv6;
      } else {
         StringBuilder var1 = new StringBuilder();
         var1.append("address ");
         var1.append(var0);
         var1.append(" not supported");
         throw new IllegalArgumentException(var1.toString());
      }
   }

   public int addressNumber() {
      return this.addressNumber;
   }

   public Class<? extends InetAddress> addressType() {
      return this.addressType;
   }

   public InetAddress localhost() {
      return this.localHost;
   }
}
