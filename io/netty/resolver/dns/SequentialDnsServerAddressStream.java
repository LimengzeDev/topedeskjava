package io.netty.resolver.dns;

import java.net.InetSocketAddress;

final class SequentialDnsServerAddressStream implements DnsServerAddressStream {
   private final InetSocketAddress[] addresses;
   private int i;

   SequentialDnsServerAddressStream(InetSocketAddress[] var1, int var2) {
      this.addresses = var1;
      this.i = var2;
   }

   static String toString(String var0, int var1, InetSocketAddress[] var2) {
      StringBuilder var4 = new StringBuilder(var0.length() + 2 + var2.length * 16);
      var4.append(var0);
      var4.append("(index: ");
      var4.append(var1);
      var4.append(", addrs: (");
      int var3 = var2.length;

      for(var1 = 0; var1 < var3; ++var1) {
         var4.append(var2[var1]);
         var4.append(", ");
      }

      var4.setLength(var4.length() - 2);
      var4.append("))");
      return var4.toString();
   }

   public SequentialDnsServerAddressStream duplicate() {
      return new SequentialDnsServerAddressStream(this.addresses, this.i);
   }

   public InetSocketAddress next() {
      int var1 = this.i;
      InetSocketAddress[] var3 = this.addresses;
      InetSocketAddress var2 = var3[var1];
      ++var1;
      if (var1 < var3.length) {
         this.i = var1;
      } else {
         this.i = 0;
      }

      return var2;
   }

   public int size() {
      return this.addresses.length;
   }

   public String toString() {
      return toString("sequential", this.i, this.addresses);
   }
}
