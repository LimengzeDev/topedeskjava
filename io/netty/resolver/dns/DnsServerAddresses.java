package io.netty.resolver.dns;

import java.net.InetSocketAddress;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;

public abstract class DnsServerAddresses {
   @Deprecated
   public static List<InetSocketAddress> defaultAddressList() {
      return DefaultDnsServerAddressStreamProvider.defaultAddressList();
   }

   @Deprecated
   public static DnsServerAddresses defaultAddresses() {
      return DefaultDnsServerAddressStreamProvider.defaultAddresses();
   }

   public static DnsServerAddresses rotational(Iterable<? extends InetSocketAddress> var0) {
      return rotational0(sanitize(var0));
   }

   public static DnsServerAddresses rotational(InetSocketAddress... var0) {
      return rotational0(sanitize(var0));
   }

   private static DnsServerAddresses rotational0(InetSocketAddress[] var0) {
      return (DnsServerAddresses)(var0.length == 1 ? singleton(var0[0]) : new RotationalDnsServerAddresses(var0));
   }

   private static InetSocketAddress[] sanitize(Iterable<? extends InetSocketAddress> var0) {
      Objects.requireNonNull(var0, "addresses");
      ArrayList var1;
      if (var0 instanceof Collection) {
         var1 = new ArrayList(((Collection)var0).size());
      } else {
         var1 = new ArrayList(4);
      }

      Iterator var2 = var0.iterator();

      while(var2.hasNext()) {
         InetSocketAddress var3 = (InetSocketAddress)var2.next();
         if (var3 == null) {
            break;
         }

         if (var3.isUnresolved()) {
            StringBuilder var4 = new StringBuilder();
            var4.append("cannot use an unresolved DNS server address: ");
            var4.append(var3);
            throw new IllegalArgumentException(var4.toString());
         }

         var1.add(var3);
      }

      if (!var1.isEmpty()) {
         return (InetSocketAddress[])var1.toArray(new InetSocketAddress[var1.size()]);
      } else {
         throw new IllegalArgumentException("empty addresses");
      }
   }

   private static InetSocketAddress[] sanitize(InetSocketAddress[] var0) {
      Objects.requireNonNull(var0, "addresses");
      ArrayList var4 = new ArrayList(var0.length);
      int var2 = var0.length;

      for(int var1 = 0; var1 < var2; ++var1) {
         InetSocketAddress var3 = var0[var1];
         if (var3 == null) {
            break;
         }

         if (var3.isUnresolved()) {
            StringBuilder var5 = new StringBuilder();
            var5.append("cannot use an unresolved DNS server address: ");
            var5.append(var3);
            throw new IllegalArgumentException(var5.toString());
         }

         var4.add(var3);
      }

      return var4.isEmpty() ? DefaultDnsServerAddressStreamProvider.defaultAddressArray() : (InetSocketAddress[])var4.toArray(new InetSocketAddress[var4.size()]);
   }

   public static DnsServerAddresses sequential(Iterable<? extends InetSocketAddress> var0) {
      return sequential0(sanitize(var0));
   }

   public static DnsServerAddresses sequential(InetSocketAddress... var0) {
      return sequential0(sanitize(var0));
   }

   private static DnsServerAddresses sequential0(InetSocketAddress... var0) {
      return (DnsServerAddresses)(var0.length == 1 ? singleton(var0[0]) : new DefaultDnsServerAddresses("sequential", var0) {
         public DnsServerAddressStream stream() {
            return new SequentialDnsServerAddressStream(this.addresses, 0);
         }
      });
   }

   public static DnsServerAddresses shuffled(Iterable<? extends InetSocketAddress> var0) {
      return shuffled0(sanitize(var0));
   }

   public static DnsServerAddresses shuffled(InetSocketAddress... var0) {
      return shuffled0(sanitize(var0));
   }

   private static DnsServerAddresses shuffled0(InetSocketAddress[] var0) {
      return (DnsServerAddresses)(var0.length == 1 ? singleton(var0[0]) : new DefaultDnsServerAddresses("shuffled", var0) {
         public DnsServerAddressStream stream() {
            return new ShuffledDnsServerAddressStream(this.addresses);
         }
      });
   }

   public static DnsServerAddresses singleton(InetSocketAddress var0) {
      Objects.requireNonNull(var0, "address");
      if (!var0.isUnresolved()) {
         return new SingletonDnsServerAddresses(var0);
      } else {
         StringBuilder var1 = new StringBuilder();
         var1.append("cannot use an unresolved DNS server address: ");
         var1.append(var0);
         throw new IllegalArgumentException(var1.toString());
      }
   }

   public abstract DnsServerAddressStream stream();
}
