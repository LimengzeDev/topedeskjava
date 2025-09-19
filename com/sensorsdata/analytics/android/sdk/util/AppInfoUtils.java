package com.sensorsdata.analytics.android.sdk.util;

import android.app.ActivityManager;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Process;
import android.text.TextUtils;
import com.sensorsdata.analytics.android.sdk.SALog;
import java.util.Iterator;
import java.util.List;

public class AppInfoUtils {
   public static CharSequence getAppName(Context var0) {
      if (var0 == null) {
         return "";
      } else {
         try {
            PackageManager var1 = var0.getPackageManager();
            CharSequence var3 = var1.getApplicationInfo(var0.getPackageName(), 128).loadLabel(var1);
            return var3;
         } catch (Exception var2) {
            SALog.printStackTrace(var2);
            return "";
         }
      }
   }

   public static String getAppVersionName(Context var0) {
      if (var0 == null) {
         return "";
      } else {
         try {
            String var2 = var0.getPackageManager().getPackageInfo(var0.getPackageName(), 0).versionName;
            return var2;
         } catch (Exception var1) {
            SALog.printStackTrace(var1);
            return "";
         }
      }
   }

   private static String getCurrentProcessName(Context var0) {
      Exception var10000;
      label57: {
         int var1;
         ActivityManager var8;
         boolean var10001;
         try {
            var1 = Process.myPid();
            var8 = (ActivityManager)var0.getSystemService("activity");
         } catch (Exception var7) {
            var10000 = var7;
            var10001 = false;
            break label57;
         }

         if (var8 == null) {
            return null;
         }

         List var9;
         try {
            var9 = var8.getRunningAppProcesses();
         } catch (Exception var6) {
            var10000 = var6;
            var10001 = false;
            break label57;
         }

         if (var9 == null) {
            return null;
         }

         Iterator var2;
         try {
            var2 = var9.iterator();
         } catch (Exception var5) {
            var10000 = var5;
            var10001 = false;
            break label57;
         }

         while(true) {
            ActivityManager.RunningAppProcessInfo var10;
            try {
               if (!var2.hasNext()) {
                  return null;
               }

               var10 = (ActivityManager.RunningAppProcessInfo)var2.next();
            } catch (Exception var4) {
               var10000 = var4;
               var10001 = false;
               break;
            }

            if (var10 != null) {
               try {
                  if (var10.pid == var1) {
                     String var12 = var10.processName;
                     return var12;
                  }
               } catch (Exception var3) {
                  var10000 = var3;
                  var10001 = false;
                  break;
               }
            }
         }
      }

      Exception var11 = var10000;
      SALog.printStackTrace(var11);
      return null;
   }

   public static String getMainProcessName(Context var0) {
      if (var0 == null) {
         return "";
      } else {
         try {
            String var2 = var0.getApplicationContext().getApplicationInfo().processName;
            return var2;
         } catch (Exception var1) {
            SALog.printStackTrace(var1);
            return "";
         }
      }
   }

   public static String getProcessName(Context var0) {
      if (var0 == null) {
         return "";
      } else {
         try {
            String var2 = var0.getApplicationInfo().processName;
            return var2;
         } catch (Exception var1) {
            SALog.printStackTrace(var1);
            return "";
         }
      }
   }

   public static boolean isMainProcess(Context var0, String var1) {
      boolean var2 = false;
      if (var0 == null) {
         return false;
      } else if (TextUtils.isEmpty(var1)) {
         return true;
      } else {
         String var3 = getCurrentProcessName(var0.getApplicationContext());
         if (TextUtils.isEmpty(var3) || var1.equals(var3)) {
            var2 = true;
         }

         return var2;
      }
   }
}
