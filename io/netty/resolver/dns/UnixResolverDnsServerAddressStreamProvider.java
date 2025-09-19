package io.netty.resolver.dns;

import io.netty.util.internal.ObjectUtil;
import io.netty.util.internal.logging.InternalLogger;
import io.netty.util.internal.logging.InternalLoggerFactory;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.net.InetSocketAddress;
import java.util.Collection;
import java.util.List;
import java.util.Map;

public final class UnixResolverDnsServerAddressStreamProvider implements DnsServerAddressStreamProvider {
   static final int DEFAULT_NDOTS = 1;
   private static final String DOMAIN_ROW_LABEL = "domain";
   private static final String ETC_RESOLVER_DIR = "/etc/resolver";
   private static final String ETC_RESOLV_CONF_FILE = "/etc/resolv.conf";
   private static final String NAMESERVER_ROW_LABEL = "nameserver";
   private static final String NDOTS_LABEL = "ndots:";
   private static final String OPTIONS_ROW_LABEL = "options";
   private static final String PORT_ROW_LABEL = "port";
   private static final String SORTLIST_ROW_LABEL = "sortlist";
   private static final InternalLogger logger = InternalLoggerFactory.getInstance(UnixResolverDnsServerAddressStreamProvider.class);
   private final DnsServerAddresses defaultNameServerAddresses;
   private final Map<String, DnsServerAddresses> domainToNameServerStreamMap;

   public UnixResolverDnsServerAddressStreamProvider(File var1, File... var2) throws IOException {
      boolean var3 = true;
      Map var4 = parse((File)ObjectUtil.checkNotNull(var1, "etcResolvConf"));
      if (var2 == null || var2.length == 0) {
         var3 = false;
      }

      Map var6;
      if (var3) {
         var6 = parse(var2);
      } else {
         var6 = var4;
      }

      this.domainToNameServerStreamMap = var6;
      DnsServerAddresses var5 = (DnsServerAddresses)var4.get(var1.getName());
      if (var5 == null) {
         Collection var8 = var4.values();
         if (var8.isEmpty()) {
            StringBuilder var7 = new StringBuilder();
            var7.append(var1);
            var7.append(" didn't provide any name servers");
            throw new IllegalArgumentException(var7.toString());
         }

         this.defaultNameServerAddresses = (DnsServerAddresses)var8.iterator().next();
      } else {
         this.defaultNameServerAddresses = var5;
      }

      if (var3) {
         var6.putAll(var4);
      }

   }

   public UnixResolverDnsServerAddressStreamProvider(String var1, String var2) throws IOException {
      Object var3 = null;
      File var4;
      if (var1 == null) {
         var4 = null;
      } else {
         var4 = new File(var1);
      }

      File[] var5;
      if (var2 == null) {
         var5 = (File[])var3;
      } else {
         var5 = (new File(var2)).listFiles();
      }

      this(var4, var5);
   }

   private boolean mayOverrideNameServers() {
      boolean var1;
      if (this.domainToNameServerStreamMap.isEmpty() && this.defaultNameServerAddresses.stream().next() == null) {
         var1 = false;
      } else {
         var1 = true;
      }

      return var1;
   }

   private static Map<String, DnsServerAddresses> parse(File... param0) throws IOException {
      // $FF: Couldn't be decompiled
   }

   static int parseEtcResolverFirstNdots() throws IOException {
      return parseEtcResolverFirstNdots(new File("/etc/resolv.conf"));
   }

   static int parseEtcResolverFirstNdots(File var0) throws IOException {
      FileReader var5 = new FileReader(var0);

      BufferedReader var4;
      try {
         var4 = new BufferedReader(var5);
      } finally {
         ;
      }

      Throwable var10000;
      while(true) {
         String var48;
         boolean var10001;
         try {
            var48 = var4.readLine();
         } catch (Throwable var47) {
            var10000 = var47;
            var10001 = false;
            break;
         }

         if (var48 != null) {
            int var1;
            try {
               if (!var48.startsWith("options")) {
                  continue;
               }

               var1 = var48.indexOf("ndots:");
            } catch (Throwable var46) {
               var10000 = var46;
               var10001 = false;
               break;
            }

            if (var1 >= 0) {
               int var3 = var1 + 6;

               int var2;
               try {
                  var2 = var48.indexOf(32, var3);
               } catch (Throwable var45) {
                  var10000 = var45;
                  var10001 = false;
                  break;
               }

               var1 = var2;
               if (var2 < 0) {
                  try {
                     var1 = var48.length();
                  } catch (Throwable var44) {
                     var10000 = var44;
                     var10001 = false;
                     break;
                  }
               }

               try {
                  var1 = Integer.parseInt(var48.substring(var3, var1));
               } catch (Throwable var43) {
                  var10000 = var43;
                  var10001 = false;
                  break;
               }

               var4.close();
               return var1;
            }
         }

         var4.close();
         return 1;
      }

      Throwable var49 = var10000;
      if (var4 == null) {
         var5.close();
      } else {
         var4.close();
      }

      throw var49;
   }

   static DnsServerAddressStreamProvider parseSilently() {
      try {
         Object var0 = new UnixResolverDnsServerAddressStreamProvider("/etc/resolv.conf", "/etc/resolver");
         if (!((UnixResolverDnsServerAddressStreamProvider)var0).mayOverrideNameServers()) {
            var0 = DefaultDnsServerAddressStreamProvider.INSTANCE;
         }

         return (DnsServerAddressStreamProvider)var0;
      } catch (Exception var1) {
         logger.debug("failed to parse {} and/or {}", "/etc/resolv.conf", "/etc/resolver", var1);
         return DefaultDnsServerAddressStreamProvider.INSTANCE;
      }
   }

   private static void putIfAbsent(Map<String, DnsServerAddresses> var0, String var1, DnsServerAddresses var2) {
      DnsServerAddresses var3 = (DnsServerAddresses)var0.put(var1, var2);
      if (var3 != null) {
         var0.put(var1, var3);
         logger.debug("Domain name {} already maps to addresses {} so new addresses {} will be discarded", var1, var3, var2);
      }

   }

   private static void putIfAbsent(Map<String, DnsServerAddresses> var0, String var1, List<InetSocketAddress> var2) {
      putIfAbsent(var0, var1, DnsServerAddresses.sequential((Iterable)var2));
   }

   public DnsServerAddressStream nameServerAddressStream(String var1) {
      while(true) {
         int var2 = var1.indexOf(46, 1);
         if (var2 < 0 || var2 == var1.length() - 1) {
            return this.defaultNameServerAddresses.stream();
         }

         DnsServerAddresses var3 = (DnsServerAddresses)this.domainToNameServerStreamMap.get(var1);
         if (var3 != null) {
            return var3.stream();
         }

         var1 = var1.substring(var2 + 1);
      }
   }
}
