package io.sentry.android.core.internal.util;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import io.sentry.ILogger;
import io.sentry.SentryLevel;
import io.sentry.android.core.BuildInfoProvider;

public final class ConnectivityChecker {
   private ConnectivityChecker() {
   }

   private static Status getConnectionStatus(Context var0, ConnectivityManager var1, ILogger var2) {
      if (!Permissions.hasPermission(var0, "android.permission.ACCESS_NETWORK_STATE")) {
         var2.log(SentryLevel.INFO, "No permission (ACCESS_NETWORK_STATE) to check network status.");
         return ConnectivityChecker.Status.NO_PERMISSION;
      } else {
         NetworkInfo var3 = var1.getActiveNetworkInfo();
         if (var3 == null) {
            var2.log(SentryLevel.INFO, "NetworkInfo is null, there's no active network.");
            return ConnectivityChecker.Status.NOT_CONNECTED;
         } else {
            Status var4;
            if (var3.isConnected()) {
               var4 = ConnectivityChecker.Status.CONNECTED;
            } else {
               var4 = ConnectivityChecker.Status.NOT_CONNECTED;
            }

            return var4;
         }
      }
   }

   public static Status getConnectionStatus(Context var0, ILogger var1) {
      ConnectivityManager var2 = getConnectivityManager(var0, var1);
      return var2 == null ? ConnectivityChecker.Status.UNKNOWN : getConnectionStatus(var0, var2, var1);
   }

   public static String getConnectionType(Context var0, ILogger var1, BuildInfoProvider var2) {
      ConnectivityManager var8 = getConnectivityManager(var0, var1);
      if (var8 == null) {
         return null;
      } else {
         boolean var4 = Permissions.hasPermission(var0, "android.permission.ACCESS_NETWORK_STATE");
         boolean var5 = false;
         boolean var6 = false;
         if (!var4) {
            var1.log(SentryLevel.INFO, "No permission (ACCESS_NETWORK_STATE) to check network status.");
            return null;
         } else {
            int var3 = var2.getSdkInfoVersion();
            boolean var7 = true;
            if (var3 >= 23) {
               Network var9 = var8.getActiveNetwork();
               if (var9 == null) {
                  var1.log(SentryLevel.INFO, "Network is null and cannot check network status");
                  return null;
               }

               NetworkCapabilities var10 = var8.getNetworkCapabilities(var9);
               if (var10 == null) {
                  var1.log(SentryLevel.INFO, "NetworkCapabilities is null and cannot check network type");
                  return null;
               }

               var5 = var10.hasTransport(3);
               var4 = var10.hasTransport(1);
               var6 = var10.hasTransport(0);
            } else {
               NetworkInfo var11 = var8.getActiveNetworkInfo();
               if (var11 == null) {
                  var1.log(SentryLevel.INFO, "NetworkInfo is null, there's no active network.");
                  return null;
               }

               var3 = var11.getType();
               if (var3 != 0) {
                  if (var3 != 1) {
                     if (var3 != 9) {
                        var4 = false;
                        var5 = var6;
                     } else {
                        var4 = false;
                        var5 = true;
                     }
                  } else {
                     var4 = true;
                     var5 = var6;
                  }

                  var6 = false;
               } else {
                  var4 = false;
                  var6 = var7;
               }
            }

            if (var5) {
               return "ethernet";
            } else if (var4) {
               return "wifi";
            } else {
               return var6 ? "cellular" : null;
            }
         }
      }
   }

   private static ConnectivityManager getConnectivityManager(Context var0, ILogger var1) {
      ConnectivityManager var2 = (ConnectivityManager)var0.getSystemService("connectivity");
      if (var2 == null) {
         var1.log(SentryLevel.INFO, "ConnectivityManager is null and cannot check network status");
      }

      return var2;
   }

   public static enum Status {
      private static final Status[] $VALUES;
      CONNECTED,
      NOT_CONNECTED,
      NO_PERMISSION,
      UNKNOWN;

      static {
         Status var1 = new Status("CONNECTED", 0);
         CONNECTED = var1;
         Status var2 = new Status("NOT_CONNECTED", 1);
         NOT_CONNECTED = var2;
         Status var3 = new Status("NO_PERMISSION", 2);
         NO_PERMISSION = var3;
         Status var0 = new Status("UNKNOWN", 3);
         UNKNOWN = var0;
         $VALUES = new Status[]{var1, var2, var3, var0};
      }
   }
}
