package com.tpln.core.utils;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build.VERSION;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import java.util.ArrayList;
import java.util.List;

@Deprecated
public class PermissionUtils {
   public static void checkAndRequestMorePermissions(Context var0, String[] var1, int var2) {
      requestMorePermissions(var0, checkMorePermissions(var0, var1), var2);
   }

   public static void checkAndRequestMorePermissions(Context var0, String[] var1, int var2, PermissionRequestSuccessCallBack var3) {
      List var4 = checkMorePermissions(var0, var1);
      if (var4.size() == 0) {
         var3.onHasPermission();
      } else {
         requestMorePermissions(var0, var4, var2);
      }

   }

   public static void checkAndRequestPermission(Context var0, String var1, int var2) {
      if (!checkPermission(var0, var1)) {
         requestPermission(var0, var1, var2);
      }

   }

   public static void checkAndRequestPermission(Context var0, String var1, int var2, PermissionRequestSuccessCallBack var3) {
      if (checkPermission(var0, var1)) {
         var3.onHasPermission();
      } else {
         requestPermission(var0, var1, var2);
      }

   }

   public static List<String> checkMorePermissions(Context var0, String[] var1) {
      ArrayList var3 = new ArrayList();

      for(int var2 = 0; var2 < var1.length; ++var2) {
         if (!checkPermission(var0, var1[var2])) {
            var3.add(var1[var2]);
         }
      }

      return var3;
   }

   public static void checkMorePermissions(Context var0, String[] var1, PermissionCheckCallBack var2) {
      List var6 = checkMorePermissions(var0, var1);
      if (var6.size() == 0) {
         var2.onHasPermission();
      } else {
         boolean var4 = false;
         int var3 = 0;

         boolean var7;
         while(true) {
            if (var3 >= var6.size()) {
               var7 = true;
               break;
            }

            if (judgePermission(var0, (String)var6.get(var3))) {
               var7 = var4;
               break;
            }

            ++var3;
         }

         String[] var5 = (String[])var6.toArray(new String[var6.size()]);
         if (var7) {
            var2.onUserHasAlreadyTurnedDownAndDontAsk(var5);
         } else {
            var2.onUserHasAlreadyTurnedDown(var5);
         }
      }

   }

   public static void checkPermission(Context var0, String var1, PermissionCheckCallBack var2) {
      if (checkPermission(var0, var1)) {
         var2.onHasPermission();
      } else if (judgePermission(var0, var1)) {
         var2.onUserHasAlreadyTurnedDown(var1);
      } else {
         var2.onUserHasAlreadyTurnedDownAndDontAsk(var1);
      }

   }

   public static boolean checkPermission(Context var0, String var1) {
      return ContextCompat.checkSelfPermission(var0, var1) == 0;
   }

   public static boolean isPermissionRequestSuccess(int[] var0) {
      return var0.length > 0 && var0[0] == 0;
   }

   public static boolean judgePermission(Context var0, String var1) {
      return ActivityCompat.shouldShowRequestPermissionRationale((Activity)var0, var1);
   }

   public static void onRequestMorePermissionsResult(Context var0, String[] var1, PermissionCheckCallBack var2) {
      List var6 = checkMorePermissions(var0, var1);
      if (var6.size() == 0) {
         var2.onHasPermission();
      } else {
         boolean var5 = false;
         int var3 = 0;

         boolean var4;
         while(true) {
            var4 = var5;
            if (var3 >= var6.size()) {
               break;
            }

            if (!judgePermission(var0, (String)var6.get(var3))) {
               var4 = true;
               break;
            }

            ++var3;
         }

         if (var4) {
            var2.onUserHasAlreadyTurnedDownAndDontAsk(var1);
         } else {
            var2.onUserHasAlreadyTurnedDown(var1);
         }
      }

   }

   public static void onRequestPermissionResult(Context var0, String var1, int[] var2, PermissionCheckCallBack var3) {
      if (isPermissionRequestSuccess(var2)) {
         var3.onHasPermission();
      } else if (judgePermission(var0, var1)) {
         var3.onUserHasAlreadyTurnedDown(var1);
      } else {
         var3.onUserHasAlreadyTurnedDownAndDontAsk(var1);
      }

   }

   public static void requestMorePermissions(Context var0, List var1, int var2) {
      requestMorePermissions(var0, (String[])var1.toArray(new String[var1.size()]), var2);
   }

   public static void requestMorePermissions(Context var0, String[] var1, int var2) {
      ActivityCompat.requestPermissions((Activity)var0, var1, var2);
   }

   public static void requestPermission(Context var0, String var1, int var2) {
      ActivityCompat.requestPermissions((Activity)var0, new String[]{var1}, var2);
   }

   public static void toAppSetting(Context var0) {
      Intent var1 = new Intent();
      var1.addFlags(268435456);
      if (VERSION.SDK_INT >= 9) {
         var1.setAction("android.settings.APPLICATION_DETAILS_SETTINGS");
         var1.setData(Uri.fromParts("package", var0.getPackageName(), (String)null));
      } else if (VERSION.SDK_INT <= 8) {
         var1.setAction("android.intent.action.VIEW");
         var1.setClassName("com.android.settings", "com.android.settings.InstalledAppDetails");
         var1.putExtra("com.android.settings.ApplicationPkgName", var0.getPackageName());
      }

      var0.startActivity(var1);
   }

   public interface PermissionCheckCallBack {
      void onHasPermission();

      void onUserHasAlreadyTurnedDown(String... var1);

      void onUserHasAlreadyTurnedDownAndDontAsk(String... var1);
   }

   public interface PermissionRequestSuccessCallBack {
      void onHasPermission();
   }
}
