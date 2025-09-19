package com.alibaba.sdk.android.httpdns.p;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import android.os.Build.VERSION;
import android.telephony.TelephonyManager;

public final class b {
   public static int a(Context var0) {
      if (var0 == null) {
         return 5;
      } else {
         ConnectivityManager var1 = (ConnectivityManager)var0.getSystemService("connectivity");
         if (VERSION.SDK_INT >= 23) {
            Network var3 = var1.getActiveNetwork();
            if (var3 == null) {
               return 5;
            }

            NetworkCapabilities var4 = var1.getNetworkCapabilities(var3);
            if (var4 == null || !var4.hasCapability(12)) {
               return 5;
            }

            if (var4.hasTransport(1)) {
               return 1;
            }
         } else {
            NetworkInfo var2 = var1.getActiveNetworkInfo();
            if (var2 == null) {
               return 5;
            }

            if (var2.getType() == 1) {
               return 1;
            }
         }

         return a(var0, (TelephonyManager)var0.getSystemService("phone"), var1);
      }
   }

   private static int a(Context var0, TelephonyManager var1, ConnectivityManager var2) {
      int var3;
      label50: {
         if (var1 != null) {
            var3 = VERSION.SDK_INT;
            if (var3 >= 24 && (var3 >= 33 && a(var0, "android.permission.READ_BASIC_PHONE_STATE") || a(var0, "android.permission.READ_PHONE_STATE") || var1.hasCarrierPrivileges())) {
               var3 = var1.getDataNetworkType();
               break label50;
            }

            if (a(var0, "android.permission.READ_PHONE_STATE")) {
               try {
                  var3 = var1.getNetworkType();
                  break label50;
               } catch (Exception var5) {
               }
            }
         }

         var3 = 0;
      }

      int var4 = var3;
      if (var3 == 0) {
         if (VERSION.SDK_INT >= 30) {
            return 5;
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
         case 3:
         case 5:
         case 6:
         case 8:
         case 9:
         case 10:
         case 12:
         case 14:
         case 15:
            return 4;
         case 4:
         case 7:
         case 11:
         case 16:
         case 17:
         default:
            return 6;
         case 13:
         case 18:
         case 19:
            return 3;
         case 20:
            return 2;
      }
   }

   private static boolean a(Context var0, String var1) {
      int var2 = VERSION.SDK_INT;
      boolean var4 = false;
      boolean var3 = var4;
      if (var2 >= 23) {
         var3 = var4;
         if (var0.checkSelfPermission(var1) == 0) {
            var3 = true;
         }
      }

      return var3;
   }
}
