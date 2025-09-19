package io.netty.resolver.dns;

import java.net.InetSocketAddress;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

final class RotationalDnsServerAddresses extends DefaultDnsServerAddresses {
   private static final AtomicIntegerFieldUpdater<RotationalDnsServerAddresses> startIdxUpdater = AtomicIntegerFieldUpdater.newUpdater(RotationalDnsServerAddresses.class, "startIdx");
   private volatile int startIdx;

   RotationalDnsServerAddresses(InetSocketAddress[] var1) {
      super("rotational", var1);
   }

   public DnsServerAddressStream stream() {
      int var1;
      int var3;
      do {
         var3 = this.startIdx;
         int var2 = var3 + 1;
         var1 = var2;
         if (var2 >= this.addresses.length) {
            var1 = 0;
         }
      } while(!startIdxUpdater.compareAndSet(this, var3, var1));

      return new SequentialDnsServerAddressStream(this.addresses, var3);
   }
}
