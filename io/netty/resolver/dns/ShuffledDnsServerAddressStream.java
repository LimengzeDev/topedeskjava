package io.netty.resolver.dns;

import io.netty.util.internal.PlatformDependent;
import java.net.InetSocketAddress;
import java.util.Random;

final class ShuffledDnsServerAddressStream implements DnsServerAddressStream {
   private final InetSocketAddress[] addresses;
   private int i;

   ShuffledDnsServerAddressStream(InetSocketAddress[] var1) {
      this.addresses = var1;
      this.shuffle();
   }

   private ShuffledDnsServerAddressStream(InetSocketAddress[] var1, int var2) {
      this.addresses = var1;
      this.i = var2;
   }

   private void shuffle() {
      InetSocketAddress[] var4 = this.addresses;
      Random var3 = PlatformDependent.threadLocalRandom();

      for(int var1 = var4.length - 1; var1 >= 0; --var1) {
         InetSocketAddress var5 = var4[var1];
         int var2 = var3.nextInt(var1 + 1);
         var4[var1] = var4[var2];
         var4[var2] = var5;
      }

   }

   public ShuffledDnsServerAddressStream duplicate() {
      return new ShuffledDnsServerAddressStream(this.addresses, this.i);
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
         this.shuffle();
      }

      return var2;
   }

   public int size() {
      return this.addresses.length;
   }

   public String toString() {
      return SequentialDnsServerAddressStream.toString("shuffled", this.i, this.addresses);
   }
}
