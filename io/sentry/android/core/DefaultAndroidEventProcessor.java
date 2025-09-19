package io.sentry.android.core;

import android.app.ActivityManager;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Environment;
import android.os.LocaleList;
import android.os.StatFs;
import android.os.SystemClock;
import android.os.Build.VERSION;
import android.provider.Settings.Global;
import android.util.DisplayMetrics;
import io.sentry.DateUtils;
import io.sentry.EventProcessor;
import io.sentry.Hint;
import io.sentry.SentryBaseEvent;
import io.sentry.SentryEvent;
import io.sentry.SentryLevel;
import io.sentry.android.core.internal.util.ConnectivityChecker;
import io.sentry.android.core.internal.util.DeviceOrientations;
import io.sentry.android.core.internal.util.MainThreadChecker;
import io.sentry.android.core.internal.util.RootChecker;
import io.sentry.protocol.App;
import io.sentry.protocol.Device;
import io.sentry.protocol.OperatingSystem;
import io.sentry.protocol.SentryThread;
import io.sentry.protocol.SentryTransaction;
import io.sentry.protocol.User;
import io.sentry.util.HintUtils;
import io.sentry.util.Objects;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

final class DefaultAndroidEventProcessor implements EventProcessor {
   static final String EMULATOR = "emulator";
   static final String KERNEL_VERSION = "kernelVersion";
   static final String ROOTED = "rooted";
   static final String SIDE_LOADED = "sideLoaded";
   private final BuildInfoProvider buildInfoProvider;
   final Context context;
   final Future<Map<String, Object>> contextData;
   private final SentryAndroidOptions options;
   private final RootChecker rootChecker;

   public DefaultAndroidEventProcessor(Context var1, BuildInfoProvider var2, SentryAndroidOptions var3) {
      this(var1, var2, new RootChecker(var1, var2, var3.getLogger()), var3);
   }

   DefaultAndroidEventProcessor(Context var1, BuildInfoProvider var2, RootChecker var3, SentryAndroidOptions var4) {
      this.context = (Context)Objects.requireNonNull(var1, "The application context is required.");
      this.buildInfoProvider = (BuildInfoProvider)Objects.requireNonNull(var2, "The BuildInfoProvider is required.");
      this.rootChecker = (RootChecker)Objects.requireNonNull(var3, "The RootChecker is required.");
      this.options = (SentryAndroidOptions)Objects.requireNonNull(var4, "The options object is required.");
      ExecutorService var5 = Executors.newSingleThreadExecutor();
      this.contextData = var5.submit(new DefaultAndroidEventProcessor$$ExternalSyntheticLambda0(this));
      var5.shutdown();
   }

   private String getAbi() {
      return Build.CPU_ABI;
   }

   private String getAbi2() {
      return Build.CPU_ABI2;
   }

   private String getApplicationName() {
      Throwable var10000;
      label161: {
         int var1;
         boolean var10001;
         ApplicationInfo var2;
         try {
            var2 = this.context.getApplicationInfo();
            var1 = var2.labelRes;
         } catch (Throwable var21) {
            var10000 = var21;
            var10001 = false;
            break label161;
         }

         if (var1 != 0) {
            label148:
            try {
               String var24 = this.context.getString(var1);
               return var24;
            } catch (Throwable var20) {
               var10000 = var20;
               var10001 = false;
               break label148;
            }
         } else {
            label162: {
               try {
                  if (var2.nonLocalizedLabel != null) {
                     return var2.nonLocalizedLabel.toString();
                  }
               } catch (Throwable var22) {
                  var10000 = var22;
                  var10001 = false;
                  break label162;
               }

               label146:
               try {
                  return this.context.getPackageManager().getApplicationLabel(var2).toString();
               } catch (Throwable var19) {
                  var10000 = var19;
                  var10001 = false;
                  break label146;
               }
            }
         }
      }

      Throwable var23 = var10000;
      this.options.getLogger().log(SentryLevel.ERROR, "Error getting application name.", var23);
      return null;
   }

   private int getAvailableBlocksDep(StatFs var1) {
      return var1.getAvailableBlocks();
   }

   private long getAvailableBlocksLong(StatFs var1) {
      return VERSION.SDK_INT >= 18 ? var1.getAvailableBlocksLong() : (long)this.getAvailableBlocksDep(var1);
   }

   private Intent getBatteryIntent() {
      return this.context.registerReceiver((BroadcastReceiver)null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
   }

   private Float getBatteryLevel(Intent var1) {
      int var3;
      int var4;
      try {
         var4 = var1.getIntExtra("level", -1);
         var3 = var1.getIntExtra("scale", -1);
      } catch (Throwable var6) {
         this.options.getLogger().log(SentryLevel.ERROR, "Error getting device battery level.", var6);
         return null;
      }

      if (var4 != -1 && var3 != -1) {
         float var2 = (float)var4 / (float)var3;
         return var2 * 100.0F;
      } else {
         return null;
      }
   }

   private Float getBatteryTemperature(Intent var1) {
      int var3;
      try {
         var3 = var1.getIntExtra("temperature", -1);
      } catch (Throwable var5) {
         this.options.getLogger().log(SentryLevel.ERROR, "Error getting battery temperature.", var5);
         return null;
      }

      if (var3 != -1) {
         float var2 = (float)var3 / 10.0F;
         return var2;
      } else {
         return null;
      }
   }

   private int getBlockCountDep(StatFs var1) {
      return var1.getBlockCount();
   }

   private long getBlockCountLong(StatFs var1) {
      return VERSION.SDK_INT >= 18 ? var1.getBlockCountLong() : (long)this.getBlockCountDep(var1);
   }

   private int getBlockSizeDep(StatFs var1) {
      return var1.getBlockSize();
   }

   private long getBlockSizeLong(StatFs var1) {
      return VERSION.SDK_INT >= 18 ? var1.getBlockSizeLong() : (long)this.getBlockSizeDep(var1);
   }

   private Date getBootTime() {
      try {
         Date var1 = DateUtils.getDateTime(System.currentTimeMillis() - SystemClock.elapsedRealtime());
         return var1;
      } catch (IllegalArgumentException var2) {
         this.options.getLogger().log(SentryLevel.ERROR, var2, "Error getting the device's boot time.");
         return null;
      }
   }

   private Device getDevice(boolean var1, boolean var2) {
      Device var3 = new Device();
      var3.setName(this.getDeviceName());
      var3.setManufacturer(Build.MANUFACTURER);
      var3.setBrand(Build.BRAND);
      var3.setFamily(this.getFamily());
      var3.setModel(Build.MODEL);
      var3.setModelId(Build.ID);
      this.setArchitectures(var3);
      if (var1 && this.options.isCollectAdditionalContext()) {
         this.setDeviceIO(var3, var2);
      }

      var3.setOrientation(this.getOrientation());

      label136: {
         Throwable var10000;
         label142: {
            boolean var10001;
            Object var4;
            try {
               var4 = ((Map)this.contextData.get()).get("emulator");
            } catch (Throwable var10) {
               var10000 = var10;
               var10001 = false;
               break label142;
            }

            if (var4 == null) {
               break label136;
            }

            label131:
            try {
               var3.setSimulator((Boolean)var4);
               break label136;
            } catch (Throwable var9) {
               var10000 = var9;
               var10001 = false;
               break label131;
            }
         }

         Throwable var11 = var10000;
         this.options.getLogger().log(SentryLevel.ERROR, "Error getting emulator.", var11);
      }

      DisplayMetrics var12 = this.getDisplayMetrics();
      if (var12 != null) {
         var3.setScreenWidthPixels(var12.widthPixels);
         var3.setScreenHeightPixels(var12.heightPixels);
         var3.setScreenDensity(var12.density);
         var3.setScreenDpi(var12.densityDpi);
      }

      var3.setBootTime(this.getBootTime());
      var3.setTimezone(this.getTimeZone());
      if (var3.getId() == null) {
         var3.setId(this.getDeviceId());
      }

      Locale var13 = Locale.getDefault();
      if (var3.getLanguage() == null) {
         var3.setLanguage(var13.getLanguage());
      }

      if (var3.getLocale() == null) {
         var3.setLocale(var13.toString());
      }

      return var3;
   }

   private String getDeviceId() {
      try {
         String var1 = Installation.id(this.context);
         return var1;
      } catch (Throwable var3) {
         this.options.getLogger().log(SentryLevel.ERROR, "Error getting installationId.", var3);
         return null;
      }
   }

   private String getDeviceName() {
      return VERSION.SDK_INT >= 17 ? Global.getString(this.context.getContentResolver(), "device_name") : null;
   }

   private DisplayMetrics getDisplayMetrics() {
      try {
         DisplayMetrics var1 = this.context.getResources().getDisplayMetrics();
         return var1;
      } catch (Throwable var3) {
         this.options.getLogger().log(SentryLevel.ERROR, "Error getting DisplayMetrics.", var3);
         return null;
      }
   }

   private File[] getExternalFilesDirs() {
      int var1 = VERSION.SDK_INT;
      File[] var2 = null;
      if (var1 >= 19) {
         return this.context.getExternalFilesDirs((String)null);
      } else {
         File var3 = this.context.getExternalFilesDir((String)null);
         if (var3 != null) {
            var2 = new File[]{var3};
         }

         return var2;
      }
   }

   private File getExternalStorageDep(File var1) {
      File[] var4 = this.getExternalFilesDirs();
      int var2 = 0;
      if (var4 == null) {
         this.options.getLogger().log(SentryLevel.INFO, "Not possible to read getExternalFilesDirs");
      } else {
         String var6;
         if (var1 != null) {
            var6 = var1.getAbsolutePath();
         } else {
            var6 = null;
         }

         for(int var3 = var4.length; var2 < var3; ++var2) {
            File var5 = var4[var2];
            if (var5 != null && (var6 == null || var6.isEmpty() || !var5.getAbsolutePath().contains(var6))) {
               return var5;
            }
         }
      }

      return null;
   }

   private StatFs getExternalStorageStat(File var1) {
      if (!this.isExternalStorageMounted()) {
         var1 = this.getExternalStorageDep(var1);
         if (var1 != null) {
            return new StatFs(var1.getPath());
         } else {
            this.options.getLogger().log(SentryLevel.INFO, "Not possible to read external files directory");
            return null;
         }
      } else {
         this.options.getLogger().log(SentryLevel.INFO, "External storage is not mounted or emulated.");
         return null;
      }
   }

   private String getFamily() {
      try {
         String var1 = Build.MODEL.split(" ", -1)[0];
         return var1;
      } catch (Throwable var3) {
         this.options.getLogger().log(SentryLevel.ERROR, "Error getting device family.", var3);
         return null;
      }
   }

   private String getKernelVersion() {
      String var1 = System.getProperty("os.version");
      File var3 = new File("/proc/version");
      if (!var3.canRead()) {
         return var1;
      } else {
         IOException var10000;
         label134: {
            BufferedReader var2;
            boolean var10001;
            try {
               FileReader var4 = new FileReader(var3);
               var2 = new BufferedReader(var4);
            } catch (IOException var22) {
               var10000 = var22;
               var10001 = false;
               break label134;
            }

            String var26;
            try {
               var26 = var2.readLine();
            } catch (Throwable var21) {
               Throwable var25 = var21;

               try {
                  var2.close();
               } catch (Throwable var19) {
                  Throwable var23 = var19;

                  label116:
                  try {
                     var25.addSuppressed(var23);
                     break label116;
                  } catch (IOException var18) {
                     var10000 = var18;
                     var10001 = false;
                     break label134;
                  }
               }

               try {
                  throw var25;
               } catch (IOException var17) {
                  var10000 = var17;
                  var10001 = false;
                  break label134;
               }
            }

            try {
               var2.close();
               return var26;
            } catch (IOException var20) {
               var10000 = var20;
               var10001 = false;
            }
         }

         IOException var24 = var10000;
         this.options.getLogger().log(SentryLevel.ERROR, "Exception while attempting to read kernel information", (Throwable)var24);
         return var1;
      }
   }

   private ActivityManager.MemoryInfo getMemInfo() {
      Throwable var10000;
      label85: {
         ActivityManager var1;
         boolean var10001;
         ActivityManager.MemoryInfo var2;
         try {
            var1 = (ActivityManager)this.context.getSystemService("activity");
            var2 = new ActivityManager.MemoryInfo();
         } catch (Throwable var14) {
            var10000 = var14;
            var10001 = false;
            break label85;
         }

         if (var1 != null) {
            label79:
            try {
               var1.getMemoryInfo(var2);
               return var2;
            } catch (Throwable var12) {
               var10000 = var12;
               var10001 = false;
               break label79;
            }
         } else {
            label81:
            try {
               this.options.getLogger().log(SentryLevel.INFO, "Error getting MemoryInfo.");
               return null;
            } catch (Throwable var13) {
               var10000 = var13;
               var10001 = false;
               break label81;
            }
         }
      }

      Throwable var15 = var10000;
      this.options.getLogger().log(SentryLevel.ERROR, "Error getting MemoryInfo.", var15);
      return null;
   }

   private Long getMemorySize(ActivityManager.MemoryInfo var1) {
      return VERSION.SDK_INT >= 16 ? var1.totalMem : Runtime.getRuntime().totalMemory();
   }

   private OperatingSystem getOperatingSystem() {
      OperatingSystem var1 = new OperatingSystem();
      var1.setName("Android");
      var1.setVersion(VERSION.RELEASE);
      var1.setBuild(Build.DISPLAY);

      Throwable var10000;
      label186: {
         boolean var10001;
         Object var2;
         try {
            var2 = ((Map)this.contextData.get()).get("kernelVersion");
         } catch (Throwable var22) {
            var10000 = var22;
            var10001 = false;
            break label186;
         }

         if (var2 != null) {
            try {
               var1.setKernelVersion((String)var2);
            } catch (Throwable var21) {
               var10000 = var21;
               var10001 = false;
               break label186;
            }
         }

         try {
            var2 = ((Map)this.contextData.get()).get("rooted");
         } catch (Throwable var20) {
            var10000 = var20;
            var10001 = false;
            break label186;
         }

         if (var2 == null) {
            return var1;
         }

         label170:
         try {
            var1.setRooted((Boolean)var2);
            return var1;
         } catch (Throwable var19) {
            var10000 = var19;
            var10001 = false;
            break label170;
         }
      }

      Throwable var23 = var10000;
      this.options.getLogger().log(SentryLevel.ERROR, "Error getting OperatingSystem.", var23);
      return var1;
   }

   private Device.DeviceOrientation getOrientation() {
      Device.DeviceOrientation var1;
      try {
         var1 = DeviceOrientations.getOrientation(this.context.getResources().getConfiguration().orientation);
      } finally {
         ;
      }

      Device.DeviceOrientation var2 = var1;
      if (var1 == null) {
         try {
            this.options.getLogger().log(SentryLevel.INFO, "No device orientation available (ORIENTATION_SQUARE|ORIENTATION_UNDEFINED)");
            return null;
         } finally {
            this.options.getLogger().log(SentryLevel.ERROR, "Error getting device orientation.", (Throwable)var1);
            var2 = var1;
            return var2;
         }
      } else {
         return var2;
      }
   }

   private Map<String, String> getSideLoadedInfo() {
      String var10;
      label59: {
         boolean var10001;
         PackageManager var2;
         label52: {
            label57: {
               PackageInfo var1;
               try {
                  var1 = ContextUtils.getPackageInfo(this.context, this.options.getLogger(), this.buildInfoProvider);
                  var2 = this.context.getPackageManager();
               } catch (IllegalArgumentException var9) {
                  var10001 = false;
                  break label57;
               }

               if (var1 == null || var2 == null) {
                  return null;
               }

               try {
                  var10 = var1.packageName;
                  break label52;
               } catch (IllegalArgumentException var8) {
                  var10001 = false;
               }
            }

            var10 = null;
            break label59;
         }

         HashMap var3;
         String var11;
         try {
            var11 = var2.getInstallerPackageName(var10);
            var3 = new HashMap();
         } catch (IllegalArgumentException var7) {
            var10001 = false;
            break label59;
         }

         if (var11 != null) {
            try {
               var3.put("isSideLoaded", "false");
               var3.put("installerStore", var11);
            } catch (IllegalArgumentException var6) {
               var10001 = false;
               break label59;
            }
         } else {
            try {
               var3.put("isSideLoaded", "true");
            } catch (IllegalArgumentException var5) {
               var10001 = false;
               break label59;
            }
         }

         try {
            return var3;
         } catch (IllegalArgumentException var4) {
            var10001 = false;
         }
      }

      this.options.getLogger().log(SentryLevel.DEBUG, "%s package isn't installed.", var10);
      return null;
   }

   private TimeZone getTimeZone() {
      if (VERSION.SDK_INT >= 24) {
         LocaleList var1 = this.context.getResources().getConfiguration().getLocales();
         if (!var1.isEmpty()) {
            return Calendar.getInstance(var1.get(0)).getTimeZone();
         }
      }

      return Calendar.getInstance().getTimeZone();
   }

   private Long getTotalExternalStorage(StatFs var1) {
      long var2;
      long var4;
      try {
         var2 = this.getBlockSizeLong(var1);
         var4 = this.getBlockCountLong(var1);
      } catch (Throwable var7) {
         this.options.getLogger().log(SentryLevel.ERROR, "Error getting total external storage amount.", var7);
         return null;
      }

      return var4 * var2;
   }

   private Long getTotalInternalStorage(StatFs var1) {
      long var2;
      long var4;
      try {
         var4 = this.getBlockSizeLong(var1);
         var2 = this.getBlockCountLong(var1);
      } catch (Throwable var7) {
         this.options.getLogger().log(SentryLevel.ERROR, "Error getting total internal storage amount.", var7);
         return null;
      }

      return var2 * var4;
   }

   private Long getUnusedExternalStorage(StatFs var1) {
      long var2;
      long var4;
      try {
         var2 = this.getBlockSizeLong(var1);
         var4 = this.getAvailableBlocksLong(var1);
      } catch (Throwable var7) {
         this.options.getLogger().log(SentryLevel.ERROR, "Error getting unused external storage amount.", var7);
         return null;
      }

      return var4 * var2;
   }

   private Long getUnusedInternalStorage(StatFs var1) {
      long var2;
      long var4;
      try {
         var4 = this.getBlockSizeLong(var1);
         var2 = this.getAvailableBlocksLong(var1);
      } catch (Throwable var7) {
         this.options.getLogger().log(SentryLevel.ERROR, "Error getting unused internal storage amount.", var7);
         return null;
      }

      return var2 * var4;
   }

   private Boolean isCharging(Intent var1) {
      int var2;
      try {
         var2 = var1.getIntExtra("plugged", -1);
      } catch (Throwable var6) {
         this.options.getLogger().log(SentryLevel.ERROR, "Error getting device charging state.", var6);
         return null;
      }

      boolean var4 = true;
      boolean var3 = var4;
      if (var2 != 1) {
         if (var2 == 2) {
            var3 = var4;
         } else {
            var3 = false;
         }
      }

      return var3;
   }

   private boolean isExternalStorageMounted() {
      String var2 = Environment.getExternalStorageState();
      boolean var1;
      if (("mounted".equals(var2) || "mounted_ro".equals(var2)) && !Environment.isExternalStorageEmulated()) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   private Map<String, Object> loadContextData() {
      HashMap var1 = new HashMap();
      var1.put("rooted", this.rootChecker.isDeviceRooted());
      String var2 = this.getKernelVersion();
      if (var2 != null) {
         var1.put("kernelVersion", var2);
      }

      var1.put("emulator", this.buildInfoProvider.isEmulator());
      Map var3 = this.getSideLoadedInfo();
      if (var3 != null) {
         var1.put("sideLoaded", var3);
      }

      return var1;
   }

   private void mergeOS(SentryBaseEvent var1) {
      OperatingSystem var3 = var1.getContexts().getOperatingSystem();
      OperatingSystem var2 = this.getOperatingSystem();
      var1.getContexts().setOperatingSystem(var2);
      if (var3 != null) {
         String var5 = var3.getName();
         if (var5 != null && !var5.isEmpty()) {
            StringBuilder var4 = new StringBuilder();
            var4.append("os_");
            var4.append(var5.trim().toLowerCase(Locale.ROOT));
            var5 = var4.toString();
         } else {
            var5 = "os_1";
         }

         var1.getContexts().put(var5, var3);
      }

   }

   private void mergeUser(SentryBaseEvent var1) {
      User var2 = var1.getUser();
      if (var2 == null) {
         var1.setUser(this.getDefaultUser());
      } else if (var2.getId() == null) {
         var2.setId(this.getDeviceId());
      }

   }

   private void processNonCachedEvent(SentryBaseEvent var1) {
      App var3 = var1.getContexts().getApp();
      App var2 = var3;
      if (var3 == null) {
         var2 = new App();
      }

      this.setAppExtras(var2);
      this.setPackageInfo(var1, var2);
      var1.getContexts().setApp(var2);
   }

   private void setAppExtras(App var1) {
      var1.setAppName(this.getApplicationName());
      var1.setAppStartTime(AppStartState.getInstance().getAppStartTime());
   }

   private void setAppPackageInfo(App var1, PackageInfo var2) {
      var1.setAppIdentifier(var2.packageName);
      var1.setAppVersion(var2.versionName);
      var1.setAppBuild(ContextUtils.getVersionCode(var2, this.buildInfoProvider));
      if (this.buildInfoProvider.getSdkInfoVersion() >= 16) {
         HashMap var6 = new HashMap();
         String[] var7 = var2.requestedPermissions;
         int[] var8 = var2.requestedPermissionsFlags;
         if (var7 != null && var7.length > 0 && var8 != null && var8.length > 0) {
            for(int var3 = 0; var3 < var7.length; ++var3) {
               String var10 = var7[var3];
               int var5 = var10.lastIndexOf(46);
               boolean var4 = true;
               String var9 = var10.substring(var5 + 1);
               if ((var8[var3] & 2) != 2) {
                  var4 = false;
               }

               if (var4) {
                  var10 = "granted";
               } else {
                  var10 = "not_granted";
               }

               var6.put(var9, var10);
            }
         }

         var1.setPermissions(var6);
      }

   }

   private void setArchitectures(Device var1) {
      if (VERSION.SDK_INT >= 21) {
         var1.setArchs(Build.SUPPORTED_ABIS);
      } else {
         var1.setArchs(new String[]{this.getAbi(), this.getAbi2()});
      }

   }

   private void setCommons(SentryBaseEvent var1, boolean var2, boolean var3) {
      this.mergeUser(var1);
      this.setDevice(var1, var2, var3);
      this.mergeOS(var1);
      this.setSideLoadedInfo(var1);
   }

   private void setDevice(SentryBaseEvent var1, boolean var2, boolean var3) {
      if (var1.getContexts().getDevice() == null) {
         var1.getContexts().setDevice(this.getDevice(var2, var3));
      }

   }

   private void setDeviceIO(Device var1, boolean var2) {
      Intent var4 = this.getBatteryIntent();
      if (var4 != null) {
         var1.setBatteryLevel(this.getBatteryLevel(var4));
         var1.setCharging(this.isCharging(var4));
         var1.setBatteryTemperature(this.getBatteryTemperature(var4));
      }

      int var3 = null.$SwitchMap$io$sentry$android$core$internal$util$ConnectivityChecker$Status[ConnectivityChecker.getConnectionStatus(this.context, this.options.getLogger()).ordinal()];
      Boolean var6;
      if (var3 != 1) {
         if (var3 != 2) {
            var6 = null;
         } else {
            var6 = true;
         }
      } else {
         var6 = false;
      }

      var1.setOnline(var6);
      ActivityManager.MemoryInfo var7 = this.getMemInfo();
      if (var7 != null) {
         var1.setMemorySize(this.getMemorySize(var7));
         if (var2) {
            var1.setFreeMemory(var7.availMem);
            var1.setLowMemory(var7.lowMemory);
         }
      }

      File var5 = this.context.getExternalFilesDir((String)null);
      StatFs var8;
      if (var5 != null) {
         var8 = new StatFs(var5.getPath());
         var1.setStorageSize(this.getTotalInternalStorage(var8));
         var1.setFreeStorage(this.getUnusedInternalStorage(var8));
      }

      var8 = this.getExternalStorageStat(var5);
      if (var8 != null) {
         var1.setExternalStorageSize(this.getTotalExternalStorage(var8));
         var1.setExternalFreeStorage(this.getUnusedExternalStorage(var8));
      }

      if (var1.getConnectionType() == null) {
         var1.setConnectionType(ConnectivityChecker.getConnectionType(this.context, this.options.getLogger(), this.buildInfoProvider));
      }

   }

   private void setDist(SentryBaseEvent var1, String var2) {
      if (var1.getDist() == null) {
         var1.setDist(var2);
      }

   }

   private void setPackageInfo(SentryBaseEvent var1, App var2) {
      PackageInfo var3 = ContextUtils.getPackageInfo(this.context, 4096, this.options.getLogger(), this.buildInfoProvider);
      if (var3 != null) {
         this.setDist(var1, ContextUtils.getVersionCode(var3, this.buildInfoProvider));
         this.setAppPackageInfo(var2, var3);
      }

   }

   private void setSideLoadedInfo(SentryBaseEvent param1) {
      // $FF: Couldn't be decompiled
   }

   private void setThreads(SentryEvent var1) {
      if (var1.getThreads() != null) {
         Iterator var3 = var1.getThreads().iterator();

         while(var3.hasNext()) {
            SentryThread var2 = (SentryThread)var3.next();
            if (var2.isCurrent() == null) {
               var2.setCurrent(MainThreadChecker.isMainThread(var2));
            }
         }
      }

   }

   private boolean shouldApplyScopeData(SentryBaseEvent var1, Hint var2) {
      if (HintUtils.shouldApplyScopeData(var2)) {
         return true;
      } else {
         this.options.getLogger().log(SentryLevel.DEBUG, "Event was cached so not applying data relevant to the current app execution/version: %s", var1.getEventId());
         return false;
      }
   }

   public User getDefaultUser() {
      User var1 = new User();
      var1.setId(this.getDeviceId());
      return var1;
   }

   // $FF: synthetic method
   public Map lambda$new$0$io_sentry_android_core_DefaultAndroidEventProcessor/* $FF was: lambda$new$0$io-sentry-android-core-DefaultAndroidEventProcessor*/() throws Exception {
      return this.loadContextData();
   }

   public SentryEvent process(SentryEvent var1, Hint var2) {
      boolean var3 = this.shouldApplyScopeData(var1, var2);
      if (var3) {
         this.processNonCachedEvent(var1);
         this.setThreads(var1);
      }

      this.setCommons(var1, true, var3);
      return var1;
   }

   public SentryTransaction process(SentryTransaction var1, Hint var2) {
      boolean var3 = this.shouldApplyScopeData(var1, var2);
      if (var3) {
         this.processNonCachedEvent(var1);
      }

      this.setCommons(var1, false, var3);
      return var1;
   }
}
