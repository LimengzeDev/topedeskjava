package io.netty.resolver.dns;

import java.net.InetSocketAddress;

abstract class DefaultDnsServerAddresses extends DnsServerAddresses {
   protected final InetSocketAddress[] addresses;
   private final String strVal;

   DefaultDnsServerAddresses(String var1, InetSocketAddress[] var2) {
      this.addresses = var2;
      StringBuilder var5 = new StringBuilder(var1.length() + 2 + var2.length * 16);
      var5.append(var1);
      var5.append('(');
      int var4 = var2.length;

      for(int var3 = 0; var3 < var4; ++var3) {
         var5.append(var2[var3]);
         var5.append(", ");
      }

      var5.setLength(var5.length() - 2);
      var5.append(')');
      this.strVal = var5.toString();
   }

   public String toString() {
      return this.strVal;
   }
}
