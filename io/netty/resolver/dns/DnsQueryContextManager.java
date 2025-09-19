package io.netty.resolver.dns;

import io.netty.util.NetUtil;
import io.netty.util.collection.IntObjectHashMap;
import io.netty.util.collection.IntObjectMap;
import io.netty.util.internal.PlatformDependent;
import java.net.Inet4Address;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.UnknownHostException;
import java.util.HashMap;
import java.util.Map;

final class DnsQueryContextManager {
   final Map<InetSocketAddress, IntObjectMap<DnsQueryContext>> map = new HashMap();

   private IntObjectMap<DnsQueryContext> getContextMap(InetSocketAddress param1) {
      // $FF: Couldn't be decompiled
   }

   private IntObjectMap<DnsQueryContext> getOrCreateContextMap(InetSocketAddress var1) {
      Map var3 = this.map;
      synchronized(var3){}

      Throwable var10000;
      boolean var10001;
      label713: {
         IntObjectMap var4;
         try {
            var4 = (IntObjectMap)this.map.get(var1);
         } catch (Throwable var78) {
            var10000 = var78;
            var10001 = false;
            break label713;
         }

         if (var4 != null) {
            label682:
            try {
               return var4;
            } catch (Throwable var72) {
               var10000 = var72;
               var10001 = false;
               break label682;
            }
         } else {
            label709: {
               IntObjectHashMap var82;
               label717: {
                  int var2;
                  InetSocketAddress var6;
                  Inet4Address var79;
                  Map var83;
                  label722: {
                     InetAddress var5;
                     try {
                        var82 = new IntObjectHashMap();
                        var5 = var1.getAddress();
                        var2 = var1.getPort();
                        this.map.put(var1, var82);
                        if (var5 instanceof Inet4Address) {
                           var79 = (Inet4Address)var5;
                           if (!var79.isLoopbackAddress()) {
                              break label722;
                           }

                           var83 = this.map;
                           var1 = new InetSocketAddress(NetUtil.LOCALHOST6, var2);
                           var83.put(var1, var82);
                           break label717;
                        }
                     } catch (Throwable var77) {
                        var10000 = var77;
                        var10001 = false;
                        break label709;
                     }

                     Map var80;
                     Inet6Address var84;
                     label695:
                     try {
                        if (var5 instanceof Inet6Address) {
                           var84 = (Inet6Address)var5;
                           if (!var84.isLoopbackAddress()) {
                              break label695;
                           }

                           var80 = this.map;
                           InetSocketAddress var85 = new InetSocketAddress(NetUtil.LOCALHOST4, var2);
                           var80.put(var85, var82);
                        }
                        break label717;
                     } catch (Throwable var76) {
                        var10000 = var76;
                        var10001 = false;
                        break label709;
                     }

                     try {
                        if (var84.isIPv4CompatibleAddress()) {
                           var80 = this.map;
                           var6 = new InetSocketAddress(toIPv4Address(var84), var2);
                           var80.put(var6, var82);
                        }
                        break label717;
                     } catch (Throwable var74) {
                        var10000 = var74;
                        var10001 = false;
                        break label709;
                     }
                  }

                  try {
                     var83 = this.map;
                     var6 = new InetSocketAddress(toCompactAddress(var79), var2);
                     var83.put(var6, var82);
                  } catch (Throwable var75) {
                     var10000 = var75;
                     var10001 = false;
                     break label709;
                  }
               }

               label684:
               try {
                  return var82;
               } catch (Throwable var73) {
                  var10000 = var73;
                  var10001 = false;
                  break label684;
               }
            }
         }
      }

      while(true) {
         Throwable var81 = var10000;

         try {
            throw var81;
         } catch (Throwable var71) {
            var10000 = var71;
            var10001 = false;
            continue;
         }
      }
   }

   private static Inet6Address toCompactAddress(Inet4Address var0) {
      byte[] var6 = var0.getAddress();
      byte var2 = var6[0];
      byte var4 = var6[1];
      byte var1 = var6[2];
      byte var3 = var6[3];

      try {
         Inet6Address var7 = (Inet6Address)InetAddress.getByAddress(new byte[]{0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, var2, var4, var1, var3});
         return var7;
      } catch (UnknownHostException var5) {
         throw new Error(var5);
      }
   }

   private static Inet4Address toIPv4Address(Inet6Address var0) {
      byte[] var6 = var0.getAddress();
      byte var1 = var6[12];
      byte var2 = var6[13];
      byte var4 = var6[14];
      byte var3 = var6[15];

      try {
         Inet4Address var7 = (Inet4Address)InetAddress.getByAddress(new byte[]{var1, var2, var4, var3});
         return var7;
      } catch (UnknownHostException var5) {
         throw new Error(var5);
      }
   }

   int add(DnsQueryContext var1) {
      IntObjectMap var4 = this.getOrCreateContextMap(var1.nameServerAddr());
      int var3 = PlatformDependent.threadLocalRandom().nextInt(65535) + 1;
      synchronized(var4){}
      int var2 = 0;

      Throwable var10000;
      boolean var10001;
      while(true) {
         try {
            if (!var4.containsKey(var3)) {
               var4.put(var3, var1);
               return var3;
            }
         } catch (Throwable var18) {
            var10000 = var18;
            var10001 = false;
            break;
         }

         var3 = var3 + 1 & '\uffff';
         ++var2;
         if (var2 >= 131070) {
            try {
               StringBuilder var6 = new StringBuilder();
               var6.append("query ID space exhausted: ");
               var6.append(var1.question());
               IllegalStateException var5 = new IllegalStateException(var6.toString());
               throw var5;
            } catch (Throwable var17) {
               var10000 = var17;
               var10001 = false;
               break;
            }
         }
      }

      while(true) {
         Throwable var19 = var10000;

         try {
            throw var19;
         } catch (Throwable var16) {
            var10000 = var16;
            var10001 = false;
            continue;
         }
      }
   }

   DnsQueryContext get(InetSocketAddress param1, int param2) {
      // $FF: Couldn't be decompiled
   }

   DnsQueryContext remove(InetSocketAddress param1, int param2) {
      // $FF: Couldn't be decompiled
   }
}
