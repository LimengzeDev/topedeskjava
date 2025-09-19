package io.netty.resolver.dns;

import java.util.List;

public final class MultiDnsServerAddressStreamProvider implements DnsServerAddressStreamProvider {
   private final DnsServerAddressStreamProvider[] providers;

   public MultiDnsServerAddressStreamProvider(List<DnsServerAddressStreamProvider> var1) {
      this.providers = (DnsServerAddressStreamProvider[])var1.toArray(new DnsServerAddressStreamProvider[0]);
   }

   public MultiDnsServerAddressStreamProvider(DnsServerAddressStreamProvider... var1) {
      this.providers = (DnsServerAddressStreamProvider[])var1.clone();
   }

   public DnsServerAddressStream nameServerAddressStream(String var1) {
      DnsServerAddressStreamProvider[] var4 = this.providers;
      int var3 = var4.length;

      for(int var2 = 0; var2 < var3; ++var2) {
         DnsServerAddressStream var5 = var4[var2].nameServerAddressStream(var1);
         if (var5 != null) {
            return var5;
         }
      }

      return null;
   }
}
