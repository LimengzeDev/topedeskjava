package com.tpln.clauncher.utils;

import android.app.Activity;
import android.app.ActivityManager;
import android.app.AppOpsManager;
import android.app.usage.UsageStats;
import android.app.usage.UsageStatsManager;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Environment;
import android.os.Process;
import android.os.Build.VERSION;
import android.text.TextUtils;
import android.util.Log;
import androidx.core.content.FileProvider;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

public final class AppUtils {
   private static final char[] HEX_DIGITS = new char[]{'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

   private AppUtils() {
      throw new UnsupportedOperationException("u can't instantiate me...");
   }

   private static String bytes2HexString(byte[] var0) {
      if (var0 == null) {
         return "";
      } else {
         int var3 = var0.length;
         if (var3 <= 0) {
            return "";
         } else {
            char[] var6 = new char[var3 << 1];
            int var2 = 0;

            for(int var1 = 0; var2 < var3; ++var2) {
               int var4 = var1 + 1;
               char[] var5 = HEX_DIGITS;
               var6[var1] = var5[var0[var2] >> 4 & 15];
               var1 = var4 + 1;
               var6[var4] = var5[var0[var2] & 15];
            }

            return new String(var6);
         }
      }
   }

   public static void exitApp() {
      LinkedList var1 = Utils.getActivityList();

      for(int var0 = var1.size() - 1; var0 >= 0; --var0) {
         ((Activity)var1.get(var0)).finish();
      }

      System.exit(0);
   }

   public static AppInfo getApkInfo(File var0) {
      return var0 != null && var0.isFile() && var0.exists() ? getApkInfo(var0.getAbsolutePath()) : null;
   }

   public static AppInfo getApkInfo(String var0) {
      if (isSpace(var0)) {
         return null;
      } else {
         PackageManager var2 = Utils.getApp().getPackageManager();
         PackageInfo var1 = var2.getPackageArchiveInfo(var0, 0);
         var1.applicationInfo.sourceDir = var0;
         return getBean(var2, var1);
      }
   }

   public static Drawable getAppIcon() {
      return getAppIcon(Utils.getApp().getPackageName());
   }

   public static Drawable getAppIcon(String var0) {
      boolean var1 = isSpace(var0);
      Object var2 = null;
      if (var1) {
         return null;
      } else {
         PackageManager.NameNotFoundException var10000;
         label30: {
            boolean var10001;
            PackageManager var3;
            PackageInfo var6;
            try {
               var3 = Utils.getApp().getPackageManager();
               var6 = var3.getPackageInfo(var0, 0);
            } catch (PackageManager.NameNotFoundException var5) {
               var10000 = var5;
               var10001 = false;
               break label30;
            }

            Drawable var8;
            if (var6 == null) {
               var8 = (Drawable)var2;
               return var8;
            }

            try {
               var8 = var6.applicationInfo.loadIcon(var3);
               return var8;
            } catch (PackageManager.NameNotFoundException var4) {
               var10000 = var4;
               var10001 = false;
            }
         }

         PackageManager.NameNotFoundException var7 = var10000;
         var7.printStackTrace();
         return null;
      }
   }

   public static AppInfo getAppInfo() {
      return getAppInfo(Utils.getApp().getPackageName());
   }

   public static AppInfo getAppInfo(String var0) {
      try {
         PackageManager var1 = Utils.getApp().getPackageManager();
         AppInfo var3 = getBean(var1, var1.getPackageInfo(var0, 0));
         return var3;
      } catch (PackageManager.NameNotFoundException var2) {
         var2.printStackTrace();
         return null;
      }
   }

   public static String getAppName() {
      return getAppName(Utils.getApp().getPackageName());
   }

   public static String getAppName(String var0) {
      if (isSpace(var0)) {
         return "";
      } else {
         PackageManager.NameNotFoundException var10000;
         label30: {
            PackageManager var1;
            boolean var10001;
            PackageInfo var4;
            try {
               var1 = Utils.getApp().getPackageManager();
               var4 = var1.getPackageInfo(var0, 0);
            } catch (PackageManager.NameNotFoundException var3) {
               var10000 = var3;
               var10001 = false;
               break label30;
            }

            if (var4 == null) {
               var0 = null;
               return var0;
            }

            try {
               var0 = var4.applicationInfo.loadLabel(var1).toString();
               return var0;
            } catch (PackageManager.NameNotFoundException var2) {
               var10000 = var2;
               var10001 = false;
            }
         }

         PackageManager.NameNotFoundException var5 = var10000;
         var5.printStackTrace();
         return "";
      }
   }

   public static String getAppPackageName() {
      return Utils.getApp().getPackageName();
   }

   public static String getAppPath() {
      return getAppPath(Utils.getApp().getPackageName());
   }

   public static String getAppPath(String var0) {
      if (isSpace(var0)) {
         return "";
      } else {
         PackageManager.NameNotFoundException var10000;
         label30: {
            boolean var10001;
            PackageInfo var3;
            try {
               var3 = Utils.getApp().getPackageManager().getPackageInfo(var0, 0);
            } catch (PackageManager.NameNotFoundException var2) {
               var10000 = var2;
               var10001 = false;
               break label30;
            }

            if (var3 == null) {
               var0 = null;
               return var0;
            }

            try {
               var0 = var3.applicationInfo.sourceDir;
               return var0;
            } catch (PackageManager.NameNotFoundException var1) {
               var10000 = var1;
               var10001 = false;
            }
         }

         PackageManager.NameNotFoundException var4 = var10000;
         var4.printStackTrace();
         return "";
      }
   }

   public static Signature[] getAppSignature() {
      return getAppSignature(Utils.getApp().getPackageName());
   }

   public static Signature[] getAppSignature(String var0) {
      boolean var1 = isSpace(var0);
      Object var2 = null;
      if (var1) {
         return null;
      } else {
         PackageManager.NameNotFoundException var10000;
         label30: {
            boolean var10001;
            PackageInfo var5;
            try {
               var5 = Utils.getApp().getPackageManager().getPackageInfo(var0, 64);
            } catch (PackageManager.NameNotFoundException var4) {
               var10000 = var4;
               var10001 = false;
               break label30;
            }

            Signature[] var7;
            if (var5 == null) {
               var7 = (Signature[])var2;
               return var7;
            }

            try {
               var7 = var5.signatures;
               return var7;
            } catch (PackageManager.NameNotFoundException var3) {
               var10000 = var3;
               var10001 = false;
            }
         }

         PackageManager.NameNotFoundException var6 = var10000;
         var6.printStackTrace();
         return null;
      }
   }

   private static String getAppSignatureHash(String var0, String var1) {
      if (isSpace(var0)) {
         return "";
      } else {
         Signature[] var2 = getAppSignature(var0);
         return var2 != null && var2.length > 0 ? bytes2HexString(hashTemplate(var2[0].toByteArray(), var1)).replaceAll("(?<=[0-9A-F]{2})[0-9A-F]{2}", ":$0") : "";
      }
   }

   public static String getAppSignatureMD5() {
      return getAppSignatureMD5(Utils.getApp().getPackageName());
   }

   public static String getAppSignatureMD5(String var0) {
      return getAppSignatureHash(var0, "MD5");
   }

   public static String getAppSignatureSHA1() {
      return getAppSignatureSHA1(Utils.getApp().getPackageName());
   }

   public static String getAppSignatureSHA1(String var0) {
      return getAppSignatureHash(var0, "SHA1");
   }

   public static String getAppSignatureSHA256() {
      return getAppSignatureSHA256(Utils.getApp().getPackageName());
   }

   public static String getAppSignatureSHA256(String var0) {
      return getAppSignatureHash(var0, "SHA256");
   }

   public static int getAppVersionCode() {
      return getAppVersionCode(Utils.getApp().getPackageName());
   }

   public static int getAppVersionCode(String var0) {
      boolean var2 = isSpace(var0);
      int var1 = -1;
      if (var2) {
         return -1;
      } else {
         PackageManager.NameNotFoundException var10000;
         label30: {
            boolean var10001;
            PackageInfo var5;
            try {
               var5 = Utils.getApp().getPackageManager().getPackageInfo(var0, 0);
            } catch (PackageManager.NameNotFoundException var4) {
               var10000 = var4;
               var10001 = false;
               break label30;
            }

            if (var5 == null) {
               return var1;
            }

            try {
               var1 = var5.versionCode;
               return var1;
            } catch (PackageManager.NameNotFoundException var3) {
               var10000 = var3;
               var10001 = false;
            }
         }

         PackageManager.NameNotFoundException var6 = var10000;
         var6.printStackTrace();
         return -1;
      }
   }

   public static String getAppVersionName() {
      return getAppVersionName(Utils.getApp().getPackageName());
   }

   public static String getAppVersionName(String var0) {
      if (isSpace(var0)) {
         return "";
      } else {
         PackageManager.NameNotFoundException var10000;
         label30: {
            boolean var10001;
            PackageInfo var3;
            try {
               var3 = Utils.getApp().getPackageManager().getPackageInfo(var0, 0);
            } catch (PackageManager.NameNotFoundException var2) {
               var10000 = var2;
               var10001 = false;
               break label30;
            }

            if (var3 == null) {
               var0 = null;
               return var0;
            }

            try {
               var0 = var3.versionName;
               return var0;
            } catch (PackageManager.NameNotFoundException var1) {
               var10000 = var1;
               var10001 = false;
            }
         }

         PackageManager.NameNotFoundException var4 = var10000;
         var4.printStackTrace();
         return "";
      }
   }

   public static List<AppInfo> getAppsInfo() {
      ArrayList var0 = new ArrayList();
      PackageManager var2 = Utils.getApp().getPackageManager();
      Iterator var1 = var2.getInstalledPackages(0).iterator();

      while(var1.hasNext()) {
         AppInfo var3 = getBean(var2, (PackageInfo)var1.next());
         if (var3 != null) {
            var0.add(var3);
         }
      }

      return var0;
   }

   public static AppInfo getBean(PackageManager var0, PackageInfo var1) {
      if (var0 != null && var1 != null) {
         ApplicationInfo var5 = var1.applicationInfo;
         String var6 = var1.packageName;
         String var4 = var5.loadLabel(var0).toString();
         Drawable var7 = var5.loadIcon(var0);
         String var9 = var5.sourceDir;
         String var8 = var1.versionName;
         int var2 = var1.versionCode;
         boolean var3;
         if ((var5.flags & 1) != 0) {
            var3 = true;
         } else {
            var3 = false;
         }

         return new AppInfo(var6, var4, var7, var9, var8, var2, var3);
      } else {
         return null;
      }
   }

   private static File getFileByPath(String var0) {
      File var1;
      if (isSpace(var0)) {
         var1 = null;
      } else {
         var1 = new File(var0);
      }

      return var1;
   }

   private static String getForegroundProcessName() {
      List var2 = ((ActivityManager)Utils.getApp().getSystemService("activity")).getRunningAppProcesses();
      if (var2 != null && var2.size() > 0) {
         Iterator var3 = var2.iterator();

         while(var3.hasNext()) {
            ActivityManager.RunningAppProcessInfo var15 = (ActivityManager.RunningAppProcessInfo)var3.next();
            if (var15.importance == 100) {
               return var15.processName;
            }
         }
      }

      if (VERSION.SDK_INT > 21) {
         PackageManager var18 = Utils.getApp().getPackageManager();
         Intent var16 = new Intent("android.settings.USAGE_ACCESS_SETTINGS");
         List var4 = var18.queryIntentActivities(var16, 65536);
         Log.i("ProcessUtils", var4.toString());
         if (var4.size() <= 0) {
            Log.i("ProcessUtils", "getForegroundProcessName: noun of access to usage information.");
            return "";
         }

         PackageManager.NameNotFoundException var10000;
         label123: {
            boolean var10001;
            AppOpsManager var19;
            ApplicationInfo var21;
            try {
               var21 = var18.getApplicationInfo(Utils.getApp().getPackageName(), 0);
               var19 = (AppOpsManager)Utils.getApp().getSystemService("appops");
               if (var19.checkOpNoThrow("android:get_usage_stats", var21.uid, var21.packageName) != 0) {
                  var16.addFlags(268435456);
                  Utils.getApp().startActivity(var16);
               }
            } catch (PackageManager.NameNotFoundException var13) {
               var10000 = var13;
               var10001 = false;
               break label123;
            }

            try {
               if (var19.checkOpNoThrow("android:get_usage_stats", var21.uid, var21.packageName) != 0) {
                  Log.i("ProcessUtils", "getForegroundProcessName: refuse to device usage stats.");
                  return "";
               }
            } catch (PackageManager.NameNotFoundException var14) {
               var10000 = var14;
               var10001 = false;
               break label123;
            }

            UsageStatsManager var17;
            try {
               var17 = (UsageStatsManager)Utils.getApp().getSystemService("usagestats");
            } catch (PackageManager.NameNotFoundException var12) {
               var10000 = var12;
               var10001 = false;
               break label123;
            }

            var4 = null;
            if (var17 != null) {
               try {
                  long var0 = System.currentTimeMillis();
                  var2 = var17.queryUsageStats(4, var0 - 604800000L, var0);
               } catch (PackageManager.NameNotFoundException var11) {
                  var10000 = var11;
                  var10001 = false;
                  break label123;
               }
            } else {
               var2 = null;
            }

            String var20 = var4;
            if (var2 != null) {
               label131: {
                  try {
                     if (!var2.isEmpty()) {
                        break label131;
                     }
                  } catch (PackageManager.NameNotFoundException var10) {
                     var10000 = var10;
                     var10001 = false;
                     break label123;
                  }

                  var20 = var4;
                  return var20;
               }

               Iterator var5;
               try {
                  var5 = var2.iterator();
               } catch (PackageManager.NameNotFoundException var7) {
                  var10000 = var7;
                  var10001 = false;
                  break label123;
               }

               UsageStats var22 = null;

               label78:
               while(true) {
                  UsageStats var23;
                  while(true) {
                     try {
                        if (!var5.hasNext()) {
                           break label78;
                        }

                        var23 = (UsageStats)var5.next();
                     } catch (PackageManager.NameNotFoundException var8) {
                        var10000 = var8;
                        var10001 = false;
                        break label123;
                     }

                     if (var22 == null) {
                        break;
                     }

                     try {
                        if (var23.getLastTimeUsed() > var22.getLastTimeUsed()) {
                           break;
                        }
                     } catch (PackageManager.NameNotFoundException var9) {
                        var10000 = var9;
                        var10001 = false;
                        break label123;
                     }
                  }

                  var22 = var23;
               }

               if (var22 == null) {
                  var20 = var4;
               } else {
                  try {
                     var20 = var22.getPackageName();
                  } catch (PackageManager.NameNotFoundException var6) {
                     var10000 = var6;
                     var10001 = false;
                     break label123;
                  }
               }
            }

            return var20;
         }

         PackageManager.NameNotFoundException var24 = var10000;
         var24.printStackTrace();
      }

      return "";
   }

   private static Intent getInstallAppIntent(File var0) {
      return getInstallAppIntent(var0, false);
   }

   private static Intent getInstallAppIntent(File var0, boolean var1) {
      Intent var2 = new Intent("android.intent.action.VIEW");
      Uri var4;
      if (VERSION.SDK_INT < 24) {
         var4 = Uri.fromFile(var0);
      } else {
         StringBuilder var3 = new StringBuilder();
         var3.append(Utils.getApp().getPackageName());
         var3.append(".fileprovider");
         String var6 = var3.toString();
         var4 = FileProvider.getUriForFile(Utils.getApp(), var6, var0);
         var2.setFlags(1);
      }

      Utils.getApp().grantUriPermission(Utils.getApp().getPackageName(), var4, 1);
      var2.setDataAndType(var4, "application/vnd.android.package-archive");
      Intent var5 = var2;
      if (var1) {
         var5 = var2.addFlags(268435456);
      }

      return var5;
   }

   private static Intent getLaunchAppIntent(String var0) {
      return getLaunchAppIntent(var0, false);
   }

   private static Intent getLaunchAppIntent(String var0, boolean var1) {
      Intent var2 = Utils.getApp().getPackageManager().getLaunchIntentForPackage(var0);
      if (var2 == null) {
         return null;
      } else {
         Intent var3 = var2;
         if (var1) {
            var3 = var2.addFlags(268435456);
         }

         return var3;
      }
   }

   public static String getProcessName(int var0) {
      BufferedReader var3;
      try {
         StringBuilder var1 = new StringBuilder();
         var1.append("/proc/");
         var1.append(var0);
         var1.append("/cmdline");
         FileReader var2 = new FileReader(var1.toString());
         var3 = new BufferedReader(var2);
      } finally {
         ;
      }

      String var35;
      label267: {
         Throwable var10000;
         label268: {
            String var37;
            boolean var10001;
            try {
               var37 = var3.readLine();
            } catch (Throwable var34) {
               var10000 = var34;
               var10001 = false;
               break label268;
            }

            var35 = var37;

            label258:
            try {
               if (!TextUtils.isEmpty(var37)) {
                  var35 = var37.trim();
               }
               break label267;
            } catch (Throwable var33) {
               var10000 = var33;
               var10001 = false;
               break label258;
            }
         }

         Throwable var38 = var10000;
         BufferedReader var36 = var3;

         try {
            var38.printStackTrace();
         } finally {
            if (var3 != null) {
               try {
                  var36.close();
               } catch (Exception var29) {
                  var29.printStackTrace();
               }
            }

         }

         return null;
      }

      try {
         var3.close();
      } catch (Exception var30) {
         var30.printStackTrace();
      }

      return var35;
   }

   private static Intent getUninstallAppIntent(String var0) {
      return getUninstallAppIntent(var0, false);
   }

   private static Intent getUninstallAppIntent(String var0, boolean var1) {
      Intent var2 = new Intent("android.intent.action.DELETE");
      StringBuilder var3 = new StringBuilder();
      var3.append("package:");
      var3.append(var0);
      var2.setData(Uri.parse(var3.toString()));
      Intent var4 = var2;
      if (var1) {
         var4 = var2.addFlags(268435456);
      }

      return var4;
   }

   private static byte[] hashTemplate(byte[] var0, String var1) {
      if (var0 != null && var0.length > 0) {
         try {
            MessageDigest var3 = MessageDigest.getInstance(var1);
            var3.update(var0);
            var0 = var3.digest();
            return var0;
         } catch (NoSuchAlgorithmException var2) {
            var2.printStackTrace();
         }
      }

      return null;
   }

   public static void installApk(Activity var0, String var1, int var2) {
      StringBuilder var3 = new StringBuilder();
      var3.append(Environment.getExternalStorageDirectory().getAbsolutePath());
      var3.append(var1);
      var3.append(".apk");
      File var4 = new File(var3.toString());
      Intent var7 = new Intent("android.intent.action.VIEW");
      var7.setFlags(268435456);
      Uri var6;
      if (VERSION.SDK_INT >= 24) {
         StringBuilder var5 = new StringBuilder();
         var5.append(Utils.getApp().getPackageName());
         var5.append(".fileprovider");
         var1 = var5.toString();
         var6 = FileProvider.getUriForFile(Utils.getApp(), var1, var4);
         var7.addFlags(1);
      } else {
         var6 = Uri.fromFile(var4);
      }

      var7.setDataAndType(var6, "application/vnd.android.package-archive");
      var0.startActivityForResult(getInstallAppIntent(var4), var2);
   }

   public static void installApk(String var0) {
      StringBuilder var1 = new StringBuilder();
      var1.append(Environment.getExternalStorageDirectory().getAbsolutePath());
      var1.append(var0);
      var1.append(".apk");
      File var3 = new File(var1.toString());
      Intent var5 = new Intent("android.intent.action.VIEW");
      var5.setFlags(268435456);
      Uri var4;
      if (VERSION.SDK_INT >= 24) {
         StringBuilder var2 = new StringBuilder();
         var2.append(Utils.getApp().getPackageName());
         var2.append(".fileprovider");
         String var6 = var2.toString();
         var4 = FileProvider.getUriForFile(Utils.getApp(), var6, var3);
         var5.addFlags(1);
      } else {
         var4 = Uri.fromFile(var3);
      }

      var5.setDataAndType(var4, "application/vnd.android.package-archive");
      Utils.getApp().startActivity(var5);
   }

   public static void installApp(Activity var0, File var1, int var2) {
      if (isFileExists(var1)) {
         var0.startActivityForResult(getInstallAppIntent(var1), var2);
      }
   }

   public static void installApp(Activity var0, String var1, int var2) {
      installApp(var0, getFileByPath(var1), var2);
   }

   public static void installApp(File var0) {
      if (isFileExists(var0)) {
         Utils.getApp().startActivity(getInstallAppIntent(var0, true));
      }
   }

   public static void installApp(String var0) {
      installApp(getFileByPath(var0));
   }

   public static boolean installAppSilent(File var0) {
      return installAppSilent((File)var0, (String)null);
   }

   public static boolean installAppSilent(File var0, String var1) {
      return installAppSilent(var0, var1, isDeviceRooted());
   }

   public static boolean installAppSilent(File var0, String var1, boolean var2) {
      if (!isFileExists(var0)) {
         return false;
      } else {
         StringBuilder var3 = new StringBuilder();
         var3.append('"');
         var3.append(var0.getAbsolutePath());
         var3.append('"');
         String var4 = var3.toString();
         var3 = new StringBuilder();
         var3.append("LD_LIBRARY_PATH=/vendor/lib*:/system/lib* pm install ");
         String var5;
         StringBuilder var6;
         if (var1 == null) {
            var5 = "";
         } else {
            var6 = new StringBuilder();
            var6.append(var1);
            var6.append(" ");
            var5 = var6.toString();
         }

         var3.append(var5);
         var3.append(var4);
         ShellUtils.CommandResult var7 = ShellUtils.execCmd(var3.toString(), var2);
         if (var7.successMsg != null && var7.successMsg.toLowerCase().contains("success")) {
            return true;
         } else {
            var6 = new StringBuilder();
            var6.append("installAppSilent successMsg: ");
            var6.append(var7.successMsg);
            var6.append(", errorMsg: ");
            var6.append(var7.errorMsg);
            Log.e("AppUtils", var6.toString());
            return false;
         }
      }
   }

   public static boolean installAppSilent(String var0) {
      return installAppSilent((File)getFileByPath(var0), (String)null);
   }

   public static boolean installAppSilent(String var0, String var1) {
      return installAppSilent(getFileByPath(var0), var1);
   }

   public static boolean isAppDebug() {
      return isAppDebug(Utils.getApp().getPackageName());
   }

   public static boolean isAppDebug(String var0) {
      boolean var2 = isSpace(var0);
      boolean var3 = false;
      if (var2) {
         return false;
      } else {
         int var1;
         label28: {
            PackageManager.NameNotFoundException var10000;
            label34: {
               boolean var10001;
               ApplicationInfo var6;
               try {
                  var6 = Utils.getApp().getPackageManager().getApplicationInfo(var0, 0);
               } catch (PackageManager.NameNotFoundException var5) {
                  var10000 = var5;
                  var10001 = false;
                  break label34;
               }

               var2 = var3;
               if (var6 == null) {
                  return var2;
               }

               try {
                  var1 = var6.flags;
                  break label28;
               } catch (PackageManager.NameNotFoundException var4) {
                  var10000 = var4;
                  var10001 = false;
               }
            }

            PackageManager.NameNotFoundException var7 = var10000;
            var7.printStackTrace();
            return false;
         }

         var2 = var3;
         if ((var1 & 2) != 0) {
            var2 = true;
         }

         return var2;
      }
   }

   public static boolean isAppForeground() {
      return Utils.isAppForeground();
   }

   public static boolean isAppForeground(String var0) {
      boolean var1;
      if (!isSpace(var0) && var0.equals(getForegroundProcessName())) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public static boolean isAppInstalled(String var0) {
      PackageManager var2 = Utils.getApp().getPackageManager();
      boolean var1 = false;

      ApplicationInfo var4;
      try {
         var4 = var2.getApplicationInfo(var0, 0);
      } catch (PackageManager.NameNotFoundException var3) {
         var3.printStackTrace();
         return false;
      }

      if (var4 != null) {
         var1 = true;
      }

      return var1;
   }

   public static boolean isAppRoot() {
      ShellUtils.CommandResult var1 = ShellUtils.execCmd("echo root", true);
      if (var1.result == 0) {
         return true;
      } else {
         if (var1.errorMsg != null) {
            StringBuilder var0 = new StringBuilder();
            var0.append("isAppRoot() called");
            var0.append(var1.errorMsg);
            Log.d("AppUtils", var0.toString());
         }

         return false;
      }
   }

   public static boolean isAppSystem() {
      return isAppSystem(Utils.getApp().getPackageName());
   }

   public static boolean isAppSystem(String var0) {
      boolean var2 = isSpace(var0);
      boolean var3 = false;
      if (var2) {
         return false;
      } else {
         int var1;
         label28: {
            PackageManager.NameNotFoundException var10000;
            label34: {
               boolean var10001;
               ApplicationInfo var6;
               try {
                  var6 = Utils.getApp().getPackageManager().getApplicationInfo(var0, 0);
               } catch (PackageManager.NameNotFoundException var5) {
                  var10000 = var5;
                  var10001 = false;
                  break label34;
               }

               var2 = var3;
               if (var6 == null) {
                  return var2;
               }

               try {
                  var1 = var6.flags;
                  break label28;
               } catch (PackageManager.NameNotFoundException var4) {
                  var10000 = var4;
                  var10001 = false;
               }
            }

            PackageManager.NameNotFoundException var7 = var10000;
            var7.printStackTrace();
            return false;
         }

         var2 = var3;
         if ((var1 & 1) != 0) {
            var2 = true;
         }

         return var2;
      }
   }

   private static boolean isDeviceRooted() {
      for(int var0 = 0; var0 < 11; ++var0) {
         String var1 = (new String[]{"/system/bin/", "/system/xbin/", "/sbin/", "/system/sd/xbin/", "/system/bin/failsafe/", "/data/local/xbin/", "/data/local/bin/", "/data/local/", "/system/sbin/", "/usr/bin/", "/vendor/bin/"})[var0];
         StringBuilder var2 = new StringBuilder();
         var2.append(var1);
         var2.append("su");
         if ((new File(var2.toString())).exists()) {
            return true;
         }
      }

      return false;
   }

   private static boolean isFileExists(File var0) {
      boolean var1;
      if (var0 != null && var0.exists()) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   private static boolean isSpace(String var0) {
      if (var0 == null) {
         return true;
      } else {
         int var2 = var0.length();

         for(int var1 = 0; var1 < var2; ++var1) {
            if (!Character.isWhitespace(var0.charAt(var1))) {
               return false;
            }
         }

         return true;
      }
   }

   public static void launchApp(Activity var0, String var1, int var2) {
      if (!isSpace(var1)) {
         var0.startActivityForResult(getLaunchAppIntent(var1), var2);
      }
   }

   public static void launchApp(String var0) {
      if (!isSpace(var0)) {
         Utils.getApp().startActivity(getLaunchAppIntent(var0, true));
      }
   }

   public static void launchAppDetailsSettings() {
      launchAppDetailsSettings(Utils.getApp().getPackageName());
   }

   public static void launchAppDetailsSettings(String var0) {
      if (!isSpace(var0)) {
         Intent var1 = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
         StringBuilder var2 = new StringBuilder();
         var2.append("package:");
         var2.append(var0);
         var1.setData(Uri.parse(var2.toString()));
         Utils.getApp().startActivity(var1.addFlags(268435456));
      }
   }

   public static void registerAppStatusChangedListener(Object var0, Utils.OnAppStatusChangedListener var1) {
      Utils.getActivityLifecycle().addOnAppStatusChangedListener(var0, var1);
   }

   public static void relaunchApp() {
      relaunchApp(false);
   }

   public static void relaunchApp(boolean var0) {
      Intent var1 = Utils.getApp().getPackageManager().getLaunchIntentForPackage(Utils.getApp().getPackageName());
      if (var1 != null) {
         var1.addFlags(67108864);
         Utils.getApp().startActivity(var1);
         if (var0) {
            Process.killProcess(Process.myPid());
            System.exit(0);
         }
      }
   }

   public static void uninstallApp(Activity var0, String var1, int var2) {
      if (!isSpace(var1)) {
         var0.startActivityForResult(getUninstallAppIntent(var1), var2);
      }
   }

   public static void uninstallApp(String var0) {
      if (!isSpace(var0)) {
         Utils.getApp().startActivity(getUninstallAppIntent(var0, true));
      }
   }

   public static boolean uninstallAppSilent(String var0) {
      return uninstallAppSilent(var0, false);
   }

   public static boolean uninstallAppSilent(String var0, boolean var1) {
      return uninstallAppSilent(var0, var1, isDeviceRooted());
   }

   public static boolean uninstallAppSilent(String var0, boolean var1, boolean var2) {
      if (isSpace(var0)) {
         return false;
      } else {
         StringBuilder var4 = new StringBuilder();
         var4.append("LD_LIBRARY_PATH=/vendor/lib*:/system/lib* pm uninstall ");
         String var3;
         if (var1) {
            var3 = "-k ";
         } else {
            var3 = "";
         }

         var4.append(var3);
         var4.append(var0);
         ShellUtils.CommandResult var5 = ShellUtils.execCmd(var4.toString(), var2);
         if (var5.successMsg != null && var5.successMsg.toLowerCase().contains("success")) {
            return true;
         } else {
            StringBuilder var6 = new StringBuilder();
            var6.append("uninstallAppSilent successMsg: ");
            var6.append(var5.successMsg);
            var6.append(", errorMsg: ");
            var6.append(var5.errorMsg);
            Log.e("AppUtils", var6.toString());
            return false;
         }
      }
   }

   public static void unregisterAppStatusChangedListener(Object var0) {
      Utils.getActivityLifecycle().removeOnAppStatusChangedListener(var0);
   }

   public static class AppInfo {
      private Drawable icon;
      private boolean isSystem;
      private String name;
      private String packageName;
      private String packagePath;
      private int versionCode;
      private String versionName;

      public AppInfo(String var1, String var2, Drawable var3, String var4, String var5, int var6, boolean var7) {
         this.setName(var2);
         this.setIcon(var3);
         this.setPackageName(var1);
         this.setPackagePath(var4);
         this.setVersionName(var5);
         this.setVersionCode(var6);
         this.setSystem(var7);
      }

      public Drawable getIcon() {
         return this.icon;
      }

      public String getName() {
         return this.name;
      }

      public String getPackageName() {
         return this.packageName;
      }

      public String getPackagePath() {
         return this.packagePath;
      }

      public int getVersionCode() {
         return this.versionCode;
      }

      public String getVersionName() {
         return this.versionName;
      }

      public boolean isSystem() {
         return this.isSystem;
      }

      public void setIcon(Drawable var1) {
         this.icon = var1;
      }

      public void setName(String var1) {
         this.name = var1;
      }

      public void setPackageName(String var1) {
         this.packageName = var1;
      }

      public void setPackagePath(String var1) {
         this.packagePath = var1;
      }

      public void setSystem(boolean var1) {
         this.isSystem = var1;
      }

      public void setVersionCode(int var1) {
         this.versionCode = var1;
      }

      public void setVersionName(String var1) {
         this.versionName = var1;
      }

      public String toString() {
         StringBuilder var1 = new StringBuilder();
         var1.append("{\n  pkg name: ");
         var1.append(this.getPackageName());
         var1.append("\n  app icon: ");
         var1.append(this.getIcon());
         var1.append("\n  app name: ");
         var1.append(this.getName());
         var1.append("\n  app path: ");
         var1.append(this.getPackagePath());
         var1.append("\n  app v name: ");
         var1.append(this.getVersionName());
         var1.append("\n  app v code: ");
         var1.append(this.getVersionCode());
         var1.append("\n  is system: ");
         var1.append(this.isSystem());
         var1.append("}");
         return var1.toString();
      }
   }
}
