package io.netty.resolver.dns;

import java.net.InetSocketAddress;

final class SingletonDnsServerAddresses extends DnsServerAddresses {
   private final InetSocketAddress address;
   private final DnsServerAddressStream stream = new DnsServerAddressStream(this) {
      final SingletonDnsServerAddresses this$0;

      {
         this.this$0 = var1;
      }

      public DnsServerAddressStream duplicate() {
         return this;
      }

      public InetSocketAddress next() {
         return this.this$0.address;
      }

      public int size() {
         return 1;
      }

      public String toString() {
         return this.this$0.toString();
      }
   };

   SingletonDnsServerAddresses(InetSocketAddress var1) {
      this.address = var1;
   }

   public DnsServerAddressStream stream() {
      return this.stream;
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("singleton(");
      var1.append(this.address);
      var1.append(")");
      return var1.toString();
   }
}
