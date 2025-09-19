package com.aliyun.ams.ipdetector;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import java.net.Inet4Address;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.net.InterfaceAddress;
import java.net.NetworkInterface;
import java.net.SocketException;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;

public class Inet64Util {
   private static final String TAG = "ams.Inet64Util";

   static {
      try {
         System.loadLibrary("ipdetector");
      } catch (Exception var1) {
      }

   }

   private static int detectIpStack(Context var0, boolean var1) {
      boolean var2 = false;
      int var97 = 0;

      StringBuilder var95;
      label887: {
         int var4;
         label886: {
            Throwable var10000;
            label892: {
               int var3;
               boolean var10001;
               try {
                  var3 = getIpStackByUdpConnect();
               } catch (Throwable var94) {
                  var10000 = var94;
                  var10001 = false;
                  break label892;
               }

               var97 = var3;
               if (!var1) {
                  break label887;
               }

               var97 = var3;
               if (var3 != 3) {
                  break label887;
               }

               var97 = var3;

               try {
                  var4 = getIpStackByLocalInterfaces(var0);
               } catch (Throwable var93) {
                  var10000 = var93;
                  var10001 = false;
                  break label892;
               }

               if (var4 != 1) {
                  var97 = var3;
                  if (var4 != 2) {
                     break label887;
                  }
               }

               var97 = var3;

               try {
                  var95 = new StringBuilder;
               } catch (Throwable var92) {
                  var10000 = var92;
                  var10001 = false;
                  break label892;
               }

               var97 = var3;

               try {
                  var95.<init>();
               } catch (Throwable var91) {
                  var10000 = var91;
                  var10001 = false;
                  break label892;
               }

               var97 = var3;

               try {
                  var95.append("startIpStackDetect ip stack: ");
               } catch (Throwable var90) {
                  var10000 = var90;
                  var10001 = false;
                  break label892;
               }

               var97 = var3;

               try {
                  var95.append(var3);
               } catch (Throwable var89) {
                  var10000 = var89;
                  var10001 = false;
                  break label892;
               }

               var97 = var3;

               try {
                  var95.append(", new stack: ");
               } catch (Throwable var88) {
                  var10000 = var88;
                  var10001 = false;
                  break label892;
               }

               var97 = var3;

               try {
                  var95.append(var4);
               } catch (Throwable var87) {
                  var10000 = var87;
                  var10001 = false;
                  break label892;
               }

               var97 = var3;

               label853:
               try {
                  LogUtils.i("ams.Inet64Util", var95.toString());
                  break label886;
               } catch (Throwable var86) {
                  var10000 = var86;
                  var10001 = false;
                  break label853;
               }
            }

            Throwable var96 = var10000;
            LogUtils.e("ams.Inet64Util", "[detectIpStack]error.", var96);
            break label887;
         }

         var97 = var4;
      }

      var95 = new StringBuilder();
      var95.append("detectIpStack ip stack: ");
      var95.append(var97);
      var95.append(", detectType: ");
      var95.append("udp_connect");
      var95.append("checkLocal: ");
      var95.append(var1);
      LogUtils.i("ams.Inet64Util", var95.toString());
      return var97;
   }

   private static boolean filterAddress(InetAddress var0) {
      boolean var1;
      if (!var0.isLoopbackAddress() && !var0.isLinkLocalAddress() && !var0.isAnyLocalAddress()) {
         var1 = false;
      } else {
         var1 = true;
      }

      return var1;
   }

   public static int getIpStack(Context var0) {
      return detectIpStack(var0, true);
   }

   private static int getIpStackByLocalInterfaces(Context var0) throws SocketException {
      TreeMap var5 = new TreeMap();
      Iterator var6 = Collections.list(NetworkInterface.getNetworkInterfaces()).iterator();

      while(true) {
         int var1;
         String var4;
         NetworkInterface var8;
         do {
            boolean var3 = var6.hasNext();
            int var2 = 0;
            var1 = 0;
            if (!var3) {
               if (var5.isEmpty()) {
                  return 0;
               }

               if (var5.size() == 1) {
                  return (Integer)var5.firstEntry().getValue();
               }

               var4 = null;
               if (isWifi(var0)) {
                  var4 = "wlan";
               } else if (isMobile(var0)) {
                  var4 = "rmnet";
               }

               var1 = var2;
               if (var4 != null) {
                  Iterator var10 = var5.entrySet().iterator();

                  while(true) {
                     var1 = var2;
                     if (!var10.hasNext()) {
                        break;
                     }

                     Map.Entry var11 = (Map.Entry)var10.next();
                     if (((String)var11.getKey()).startsWith(var4)) {
                        var1 = (Integer)var11.getValue();
                        break;
                     }
                  }
               }

               var2 = var1;
               if (var1 == 2) {
                  var2 = var1;
                  if (var5.containsKey("v4-wlan0")) {
                     var2 = var1 | (Integer)var5.remove("v4-wlan0");
                  }
               }

               return var2;
            }

            var8 = (NetworkInterface)var6.next();
         } while(var8.getInterfaceAddresses().isEmpty());

         var4 = var8.getDisplayName();
         StringBuilder var7 = new StringBuilder();
         var7.append("find NetworkInterface:");
         var7.append(var4);
         LogUtils.i("ams.Inet64Util", var7.toString());
         Iterator var12 = var8.getInterfaceAddresses().iterator();

         while(var12.hasNext()) {
            InetAddress var13 = ((InterfaceAddress)var12.next()).getAddress();
            StringBuilder var9;
            if (var13 instanceof Inet6Address) {
               Inet6Address var14 = (Inet6Address)var13;
               if (!filterAddress(var14)) {
                  var9 = new StringBuilder();
                  var9.append("Found IPv6 address:");
                  var9.append(var14.toString());
                  LogUtils.i("ams.Inet64Util", var9.toString());
                  if ((var1 & 2) != 2) {
                     var1 |= 2;
                  }
               }
            } else if (var13 instanceof Inet4Address) {
               Inet4Address var15 = (Inet4Address)var13;
               if (!filterAddress(var15) && !var15.getHostAddress().startsWith("192.168.43.")) {
                  var9 = new StringBuilder();
                  var9.append("Found IPv4 address:");
                  var9.append(var15.toString());
                  LogUtils.i("ams.Inet64Util", var9.toString());
                  if ((var1 & 1) != 1) {
                     var1 |= 1;
                  }
               }
            }
         }

         if (var1 != 0) {
            var5.put(var4.toLowerCase(), var1);
         }
      }
   }

   private static int getIpStackByUdpConnect() {
      byte var1 = UdpConnectType.testUdpConnectIpv4();
      int var0 = var1;
      if (UdpConnectType.testUdpConnectIpv6()) {
         var0 = var1 | 2;
      }

      return var0;
   }

   public static int getIpStackCheckLocal(Context var0) {
      return detectIpStack(var0, false);
   }

   private static boolean isMobile(Context var0) {
      NetworkInfo var2 = ((ConnectivityManager)var0.getSystemService("connectivity")).getActiveNetworkInfo();
      boolean var1;
      if (var2 != null && var2.getType() == 0) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   private static boolean isWifi(Context var0) {
      NetworkInfo var2 = ((ConnectivityManager)var0.getSystemService("connectivity")).getActiveNetworkInfo();
      boolean var1 = true;
      if (var2 == null || var2.getType() != 1) {
         var1 = false;
      }

      return var1;
   }
}
