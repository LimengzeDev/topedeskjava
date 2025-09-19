package com.sensorsdata.analytics.android.sdk.util;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import android.os.Build.VERSION;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import com.sensorsdata.analytics.android.sdk.SALog;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;

public class NetworkUtils {
   private static final int HTTP_307 = 307;

   public static String getLocation(HttpURLConnection var0, String var1) throws MalformedURLException {
      if (var0 != null && !TextUtils.isEmpty(var1)) {
         String var3 = var0.getHeaderField("Location");
         String var2 = var3;
         if (TextUtils.isEmpty(var3)) {
            var2 = var0.getHeaderField("location");
         }

         if (TextUtils.isEmpty(var2)) {
            return null;
         } else {
            String var4 = var2;
            if (!var2.startsWith("http://")) {
               var4 = var2;
               if (!var2.startsWith("https://")) {
                  URL var6 = new URL(var1);
                  StringBuilder var5 = new StringBuilder();
                  var5.append(var6.getProtocol());
                  var5.append("://");
                  var5.append(var6.getHost());
                  var5.append(var2);
                  var4 = var5.toString();
               }
            }

            return var4;
         }
      } else {
         return null;
      }
   }

   public static boolean isNetworkAvailable(Context var0) {
      if (!SensorsDataUtils.checkHasPermission(var0, "android.permission.ACCESS_NETWORK_STATE")) {
         return false;
      } else {
         try {
            boolean var1 = isNetworkAvailable((ConnectivityManager)var0.getSystemService("connectivity"));
            return var1;
         } catch (Exception var2) {
            SALog.printStackTrace(var2);
            return false;
         }
      }
   }

   private static boolean isNetworkAvailable(ConnectivityManager var0) {
      boolean var2 = false;
      boolean var1 = var2;
      if (var0 != null) {
         if (VERSION.SDK_INT >= 23) {
            Network var3 = var0.getActiveNetwork();
            var1 = var2;
            if (var3 != null) {
               NetworkCapabilities var4 = var0.getNetworkCapabilities(var3);
               var1 = var2;
               if (var4 != null) {
                  return isNetworkValid(var4);
               }
            }
         } else {
            NetworkInfo var5 = var0.getActiveNetworkInfo();
            var1 = var2;
            if (var5 != null) {
               var1 = var2;
               if (var5.isConnected()) {
                  var1 = true;
               }
            }
         }
      }

      return var1;
   }

   public static boolean isNetworkValid(NetworkCapabilities var0) {
      boolean var2 = false;
      boolean var1 = var2;
      if (var0 != null) {
         if (!var0.hasTransport(1) && !var0.hasTransport(0) && !var0.hasTransport(3) && !var0.hasTransport(7) && !var0.hasTransport(4)) {
            var1 = var2;
            if (!var0.hasCapability(16)) {
               return var1;
            }
         }

         var1 = true;
      }

      return var1;
   }

   public static boolean isShouldFlush(String var0, int var1) {
      boolean var2;
      if ((toNetworkType(var0) & var1) != 0) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   private static boolean isWiFiNetwork(ConnectivityManager var0) {
      int var1 = VERSION.SDK_INT;
      boolean var3 = false;
      if (var1 >= 23) {
         Network var4 = var0.getActiveNetwork();
         if (var4 != null) {
            NetworkCapabilities var6 = var0.getNetworkCapabilities(var4);
            if (var6 != null) {
               return var6.hasTransport(1);
            }
         }

         return false;
      } else {
         NetworkInfo var5 = var0.getNetworkInfo(1);
         boolean var2 = var3;
         if (var5 != null) {
            var2 = var3;
            if (var5.isConnectedOrConnecting()) {
               var2 = true;
            }
         }

         return var2;
      }
   }

   private static String mobileNetworkType(Context var0, TelephonyManager var1, ConnectivityManager var2) {
      int var3;
      label44: {
         if (var1 != null) {
            if (VERSION.SDK_INT >= 30 && (SensorsDataUtils.checkHasPermission(var0, "android.permission.READ_PHONE_STATE") || var1.hasCarrierPrivileges())) {
               var3 = var1.getDataNetworkType();
               break label44;
            }

            try {
               var3 = var1.getNetworkType();
               break label44;
            } catch (Exception var5) {
               SALog.printStackTrace(var5);
            }
         }

         var3 = 0;
      }

      int var4 = var3;
      if (var3 == 0) {
         if (VERSION.SDK_INT >= 30) {
            return "NULL";
         }

         var4 = var3;
         if (var2 != null) {
            NetworkInfo var6 = var2.getActiveNetworkInfo();
            var4 = var3;
            if (var6 != null) {
               var4 = var6.getSubtype();
            }
         }
      }

      switch (var4) {
         case 1:
         case 2:
         case 4:
         case 7:
         case 11:
            return "2G";
         case 3:
         case 5:
         case 6:
         case 8:
         case 9:
         case 10:
         case 12:
         case 14:
         case 15:
            return "3G";
         case 13:
         case 18:
         case 19:
            return "4G";
         case 16:
         case 17:
         default:
            return "NULL";
         case 20:
            return "5G";
      }
   }

   public static boolean needRedirects(int var0) {
      boolean var1;
      if (var0 != 301 && var0 != 302 && var0 != 307) {
         var1 = false;
      } else {
         var1 = true;
      }

      return var1;
   }

   public static String networkType(Context var0) {
      Exception var10000;
      label53: {
         boolean var10001;
         try {
            if (!SensorsDataUtils.checkHasPermission(var0, "android.permission.ACCESS_NETWORK_STATE")) {
               return "NULL";
            }
         } catch (Exception var6) {
            var10000 = var6;
            var10001 = false;
            break label53;
         }

         ConnectivityManager var1;
         try {
            var1 = (ConnectivityManager)var0.getSystemService("connectivity");
         } catch (Exception var4) {
            var10000 = var4;
            var10001 = false;
            break label53;
         }

         if (var1 != null) {
            try {
               if (!isNetworkAvailable(var1)) {
                  return "NULL";
               }
            } catch (Exception var5) {
               var10000 = var5;
               var10001 = false;
               break label53;
            }

            try {
               if (isWiFiNetwork(var1)) {
                  return "WIFI";
               }
            } catch (Exception var3) {
               var10000 = var3;
               var10001 = false;
               break label53;
            }
         }

         try {
            String var8 = mobileNetworkType(var0, (TelephonyManager)var0.getSystemService("phone"), var1);
            return var8;
         } catch (Exception var2) {
            var10000 = var2;
            var10001 = false;
         }
      }

      Exception var7 = var10000;
      SALog.printStackTrace(var7);
      return "NULL";
   }

   private static int toNetworkType(String var0) {
      if ("NULL".equals(var0)) {
         return 255;
      } else if ("WIFI".equals(var0)) {
         return 8;
      } else if ("2G".equals(var0)) {
         return 1;
      } else if ("3G".equals(var0)) {
         return 2;
      } else if ("4G".equals(var0)) {
         return 4;
      } else {
         return "5G".equals(var0) ? 16 : 255;
      }
   }
}
