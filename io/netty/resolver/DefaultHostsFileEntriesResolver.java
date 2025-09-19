package io.netty.resolver;

import java.net.Inet4Address;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.util.Locale;
import java.util.Map;

public final class DefaultHostsFileEntriesResolver implements HostsFileEntriesResolver {
   private final Map<String, Inet4Address> inet4Entries;
   private final Map<String, Inet6Address> inet6Entries;

   public DefaultHostsFileEntriesResolver() {
      this(HostsFileParser.parseSilently());
   }

   DefaultHostsFileEntriesResolver(HostsFileEntries var1) {
      this.inet4Entries = var1.inet4Entries();
      this.inet6Entries = var1.inet6Entries();
   }

   public InetAddress address(String var1, ResolvedAddressTypes var2) {
      String var4 = this.normalize(var1);
      int var3 = null.$SwitchMap$io$netty$resolver$ResolvedAddressTypes[var2.ordinal()];
      if (var3 != 1) {
         if (var3 != 2) {
            Object var5;
            if (var3 != 3) {
               if (var3 == 4) {
                  var5 = (Inet6Address)this.inet6Entries.get(var4);
                  if (var5 == null) {
                     var5 = (InetAddress)this.inet4Entries.get(var4);
                  }

                  return (InetAddress)var5;
               } else {
                  StringBuilder var6 = new StringBuilder();
                  var6.append("Unknown ResolvedAddressTypes ");
                  var6.append(var2);
                  throw new IllegalArgumentException(var6.toString());
               }
            } else {
               var5 = (Inet4Address)this.inet4Entries.get(var4);
               if (var5 == null) {
                  var5 = (InetAddress)this.inet6Entries.get(var4);
               }

               return (InetAddress)var5;
            }
         } else {
            return (InetAddress)this.inet6Entries.get(var4);
         }
      } else {
         return (InetAddress)this.inet4Entries.get(var4);
      }
   }

   String normalize(String var1) {
      return var1.toLowerCase(Locale.ENGLISH);
   }
}
