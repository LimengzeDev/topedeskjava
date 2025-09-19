package com.tpln.core.utils.net;

import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.net.ConnectivityManager;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import android.net.NetworkInfo.State;
import android.net.wifi.WifiManager;
import android.os.Build.VERSION;
import android.text.TextUtils;
import android.text.format.Formatter;
import com.tpln.core.storage.TPSKV;
import com.tpln.core.utils.AppManagerKt;
import java.net.InetAddress;
import java.net.InterfaceAddress;
import java.net.NetworkInterface;
import java.net.SocketException;
import java.net.UnknownHostException;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

@Metadata(
   d1 = {"\u0000(\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0004\u001a\b\u0010\u0000\u001a\u0004\u0018\u00010\u0001\u001a\u0014\u0010\u0002\u001a\u0004\u0018\u00010\u00012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0001H\u0007\u001a\n\u0010\u0004\u001a\u0004\u0018\u00010\u0001H\u0007\u001a\u0010\u0010\u0005\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u0007H\u0007\u001a\n\u0010\b\u001a\u0004\u0018\u00010\u0001H\u0007\u001a\n\u0010\t\u001a\u0004\u0018\u00010\u0001H\u0007\u001a\u0012\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\f\u001a\u00020\rH\u0003\u001a\n\u0010\u000e\u001a\u0004\u0018\u00010\u0001H\u0007\u001a\u0006\u0010\u000f\u001a\u00020\u0007\u001a\u0006\u0010\u0010\u001a\u00020\u0007\u001a\u0006\u0010\u0011\u001a\u00020\u0007\u001a\u0006\u0010\u0012\u001a\u00020\u0007\u001a\u0006\u0010\u0013\u001a\u00020\u0014\u001a\u0006\u0010\u0015\u001a\u00020\u0014\u001a\u0010\u0010\u0016\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0007H\u0007¨\u0006\u0018"},
   d2 = {"getBroadcastIpAddress", "", "getDomainAddress", "domain", "getGatewayByWifi", "getIPAddress", "useIPv4", "", "getIpAddressByWifi", "getNetMaskByWifi", "getNetworkInfo", "Landroid/net/NetworkInfo;", "context", "Landroid/content/Context;", "getServerAddressByWifi", "is4GWithUs", "isConnectedBy4G", "isNetConnected", "isWifi", "openWifiSettings", "", "openWirelessSettings", "setWifiEnabled", "enabled", "core_release"},
   k = 2,
   mv = {1, 6, 0},
   xi = 48
)
public final class NetworkUtilsKt {
   public static final String getBroadcastIpAddress() {
      SocketException var10000;
      label61: {
         Enumeration var2;
         boolean var10001;
         try {
            var2 = NetworkInterface.getNetworkInterfaces();
         } catch (SocketException var9) {
            var10000 = var9;
            var10001 = false;
            break label61;
         }

         label60:
         while(true) {
            while(true) {
               NetworkInterface var3;
               try {
                  if (!var2.hasMoreElements()) {
                     return "";
                  }

                  var3 = (NetworkInterface)var2.nextElement();
                  if (!var3.isUp() || var3.isLoopback()) {
                     continue;
                  }
               } catch (SocketException var10) {
                  var10000 = var10;
                  var10001 = false;
                  break label60;
               }

               List var13;
               try {
                  var13 = var3.getInterfaceAddresses();
               } catch (SocketException var8) {
                  var10000 = var8;
                  var10001 = false;
                  break label60;
               }

               int var0 = 0;

               int var1;
               try {
                  var1 = var13.size();
               } catch (SocketException var7) {
                  var10000 = var7;
                  var10001 = false;
                  break label60;
               }

               while(var0 < var1) {
                  InetAddress var4;
                  try {
                     var4 = ((InterfaceAddress)var13.get(var0)).getBroadcast();
                  } catch (SocketException var6) {
                     var10000 = var6;
                     var10001 = false;
                     break label60;
                  }

                  if (var4 != null) {
                     try {
                        String var12 = var4.getHostAddress();
                        return var12;
                     } catch (SocketException var5) {
                        var10000 = var5;
                        var10001 = false;
                        break label60;
                     }
                  }

                  ++var0;
               }
            }
         }
      }

      SocketException var11 = var10000;
      var11.printStackTrace();
      return "";
   }

   public static final String getDomainAddress(String var0) {
      try {
         InetAddress var2 = InetAddress.getByName(var0);
         Intrinsics.checkNotNullExpressionValue(var2, "getByName(domain)");
         var0 = var2.getHostAddress();
      } catch (UnknownHostException var1) {
         var1.printStackTrace();
         var0 = "";
      }

      return var0;
   }

   public static final String getGatewayByWifi() {
      Application var0 = AppManagerKt.getApplication();
      Object var1;
      if (var0 != null) {
         var1 = var0.getSystemService("wifi");
      } else {
         var1 = null;
      }

      WifiManager var2 = (WifiManager)var1;
      return var2 == null ? "" : Formatter.formatIpAddress(var2.getDhcpInfo().gateway);
   }

   public static final String getIPAddress(boolean var0) {
      SocketException var10000;
      label108: {
         Enumeration var2;
         LinkedList var3;
         boolean var10001;
         try {
            var2 = NetworkInterface.getNetworkInterfaces();
            var3 = new LinkedList();
         } catch (SocketException var12) {
            var10000 = var12;
            var10001 = false;
            break label108;
         }

         label103:
         while(true) {
            while(true) {
               NetworkInterface var4;
               try {
                  if (!var2.hasMoreElements()) {
                     break label103;
                  }

                  var4 = (NetworkInterface)var2.nextElement();
                  if (!var4.isUp() || var4.isLoopback()) {
                     continue;
                  }
               } catch (SocketException var14) {
                  var10000 = var14;
                  var10001 = false;
                  break label108;
               }

               Enumeration var23;
               try {
                  var23 = var4.getInetAddresses();
               } catch (SocketException var11) {
                  var10000 = var11;
                  var10001 = false;
                  break label108;
               }

               while(true) {
                  try {
                     if (!var23.hasMoreElements()) {
                        break;
                     }

                     var3.addFirst(var23.nextElement());
                  } catch (SocketException var13) {
                     var10000 = var13;
                     var10001 = false;
                     break label108;
                  }
               }
            }
         }

         Iterator var15;
         try {
            var15 = var3.iterator();
         } catch (SocketException var9) {
            var10000 = var9;
            var10001 = false;
            break label108;
         }

         while(true) {
            boolean var1;
            String var20;
            label78: {
               label77: {
                  try {
                     InetAddress var19;
                     do {
                        if (!var15.hasNext()) {
                           return "";
                        }

                        var19 = (InetAddress)var15.next();
                     } while(var19.isLoopbackAddress());

                     var20 = var19.getHostAddress();
                     Intrinsics.checkNotNullExpressionValue(var20, "hostAddress");
                     if (StringsKt.indexOf$default((CharSequence)var20, ':', 0, false, 6, (Object)null) < 0) {
                        break label77;
                     }
                  } catch (SocketException var10) {
                     var10000 = var10;
                     var10001 = false;
                     break;
                  }

                  var1 = false;
                  break label78;
               }

               var1 = true;
            }

            if (var0) {
               if (var1) {
                  return var20;
               }
            } else if (!var1) {
               int var16;
               try {
                  var16 = StringsKt.indexOf$default((CharSequence)var20, '%', 0, false, 6, (Object)null);
               } catch (SocketException var8) {
                  var10000 = var8;
                  var10001 = false;
                  break;
               }

               String var18;
               if (var16 < 0) {
                  try {
                     Locale var17 = Locale.ROOT;
                     Intrinsics.checkNotNullExpressionValue(var17, "ROOT");
                     var18 = var20.toUpperCase(var17);
                     Intrinsics.checkNotNullExpressionValue(var18, "this as java.lang.String).toUpperCase(locale)");
                  } catch (SocketException var7) {
                     var10000 = var7;
                     var10001 = false;
                     break;
                  }
               } else {
                  try {
                     var18 = var20.substring(0, var16);
                     Intrinsics.checkNotNullExpressionValue(var18, "this as java.lang.String…ing(startIndex, endIndex)");
                     Locale var22 = Locale.ROOT;
                     Intrinsics.checkNotNullExpressionValue(var22, "ROOT");
                     var18 = var18.toUpperCase(var22);
                     Intrinsics.checkNotNullExpressionValue(var18, "this as java.lang.String).toUpperCase(locale)");
                  } catch (SocketException var6) {
                     var10000 = var6;
                     var10001 = false;
                     break;
                  }
               }

               try {
                  return var18;
               } catch (SocketException var5) {
                  var10000 = var5;
                  var10001 = false;
                  break;
               }
            }
         }
      }

      SocketException var21 = var10000;
      var21.printStackTrace();
      return "";
   }

   public static final String getIpAddressByWifi() {
      Application var0 = AppManagerKt.getApplication();
      Object var1;
      if (var0 != null) {
         var1 = var0.getSystemService("wifi");
      } else {
         var1 = null;
      }

      WifiManager var2 = (WifiManager)var1;
      return var2 == null ? "" : Formatter.formatIpAddress(var2.getDhcpInfo().ipAddress);
   }

   public static final String getNetMaskByWifi() {
      Application var0 = AppManagerKt.getApplication();
      Object var1;
      if (var0 != null) {
         var1 = var0.getSystemService("wifi");
      } else {
         var1 = null;
      }

      WifiManager var2 = (WifiManager)var1;
      return var2 == null ? "" : Formatter.formatIpAddress(var2.getDhcpInfo().netmask);
   }

   private static final NetworkInfo getNetworkInfo(Context var0) {
      Object var3 = var0.getSystemService("connectivity");
      Objects.requireNonNull(var3, "null cannot be cast to non-null type android.net.ConnectivityManager");
      ConnectivityManager var2 = (ConnectivityManager)var3;
      NetworkInfo var5;
      if (VERSION.SDK_INT >= 23) {
         NetworkCapabilities var4 = var2.getNetworkCapabilities(var2.getActiveNetwork());
         if (var4 != null) {
            byte var1 = 1;
            if (!var4.hasTransport(1)) {
               if (var4.hasTransport(0)) {
                  var1 = 0;
               } else {
                  var1 = -1;
               }
            }

            var5 = var2.getNetworkInfo(var1);
         } else {
            var5 = null;
            NetworkInfo var6 = (NetworkInfo)null;
         }
      } else {
         var5 = var2.getActiveNetworkInfo();
      }

      return var5;
   }

   public static final String getServerAddressByWifi() {
      Application var0 = AppManagerKt.getApplication();
      Object var1;
      if (var0 != null) {
         var1 = var0.getSystemService("wifi");
      } else {
         var1 = null;
      }

      WifiManager var2 = (WifiManager)var1;
      return var2 == null ? "" : Formatter.formatIpAddress(var2.getDhcpInfo().serverAddress);
   }

   public static final boolean is4GWithUs() {
      return TextUtils.equals((CharSequence)TPSKV.INSTANCE.get4GState(), (CharSequence)"0");
   }

   public static final boolean isConnectedBy4G() {
      NetworkInfo var1;
      ConnectivityManager var4;
      label24: {
         Application var2 = AppManagerKt.getApplication();
         var1 = null;
         if (var2 != null) {
            Context var3 = var2.getApplicationContext();
            if (var3 != null) {
               Object var5 = var3.getSystemService("connectivity");
               Objects.requireNonNull(var5, "null cannot be cast to non-null type android.net.ConnectivityManager");
               var4 = (ConnectivityManager)var5;
               break label24;
            }
         }

         var4 = null;
      }

      boolean var0 = false;
      if (var4 != null) {
         var1 = var4.getNetworkInfo(0);
      }

      NetworkInfo.State var6 = State.UNKNOWN;
      if (var1 != null) {
         var6 = var1.getState();
         Intrinsics.checkNotNullExpressionValue(var6, "mobileNetworkInfo.state");
      }

      if (State.CONNECTED == var6) {
         var0 = true;
      }

      return var0;
   }

   public static final boolean isNetConnected() {
      Application var3 = AppManagerKt.getApplication();
      boolean var2 = false;
      boolean var1 = false;
      boolean var0 = var2;
      if (var3 != null) {
         Context var4 = var3.getApplicationContext();
         var0 = var2;
         if (var4 != null) {
            if (VERSION.SDK_INT < 23) {
               NetworkInfo var8 = getNetworkInfo(var4);
               var0 = var1;
               if (var8 != null) {
                  var0 = var1;
                  if (var8.isConnected()) {
                     var0 = true;
                  }
               }

               return var0;
            }

            Object var5 = var4.getSystemService("connectivity");
            Objects.requireNonNull(var5, "null cannot be cast to non-null type android.net.ConnectivityManager");
            ConnectivityManager var6 = (ConnectivityManager)var5;
            NetworkCapabilities var7 = var6.getNetworkCapabilities(var6.getActiveNetwork());
            var0 = var2;
            if (var7 != null) {
               var0 = var2;
               if (var7.hasCapability(12)) {
                  var0 = true;
               }
            }
         }
      }

      return var0;
   }

   public static final boolean isWifi() {
      Application var1 = AppManagerKt.getApplication();
      Object var2;
      if (var1 != null) {
         var2 = var1.getSystemService("connectivity");
      } else {
         var2 = null;
      }

      ConnectivityManager var3 = (ConnectivityManager)var2;
      boolean var0 = true;
      if (var3 != null) {
         NetworkInfo var4 = var3.getActiveNetworkInfo();
         if (var4 != null && var4.getType() == 1) {
            return var0;
         }
      }

      var0 = false;
      return var0;
   }

   public static final void openWifiSettings() {
      Intent var1 = new Intent("android.settings.WIFI_SETTINGS");
      var1.addFlags(268435456);
      Application var0 = AppManagerKt.getApplication();
      if (var0 != null) {
         var0.startActivity(var1);
      }

   }

   public static final void openWirelessSettings() {
      Intent var0 = new Intent("android.settings.WIRELESS_SETTINGS");
      var0.setFlags(268435456);
      Application var1 = AppManagerKt.getApplication();
      if (var1 != null) {
         var1.startActivity(var0);
      }

   }

   public static final void setWifiEnabled(boolean var0) {
      Application var3 = AppManagerKt.getApplication();
      WifiManager var4 = null;
      Object var5;
      if (var3 != null) {
         var5 = var3.getSystemService("wifi");
      } else {
         var5 = null;
      }

      if (var5 instanceof WifiManager) {
         var4 = (WifiManager)var5;
      }

      boolean var2 = false;
      boolean var1 = var2;
      if (var4 != null) {
         var1 = var2;
         if (var4.isWifiEnabled() == var0) {
            var1 = true;
         }
      }

      if (!var1) {
         if (var4 != null) {
            var4.setWifiEnabled(var0);
         }

      }
   }
}
