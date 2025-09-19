package cat.ereza.customactivityoncrash;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.ResolveInfo;
import android.os.Build;
import android.os.Bundle;
import android.os.Process;
import android.os.Build.VERSION;
import android.util.Log;
import cat.ereza.customactivityoncrash.activity.DefaultErrorActivity;
import cat.ereza.customactivityoncrash.config.CaocConfig;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.io.PrintWriter;
import java.io.Serializable;
import java.io.StringWriter;
import java.lang.ref.WeakReference;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayDeque;
import java.util.Date;
import java.util.Deque;
import java.util.List;
import java.util.Locale;
import java.util.zip.ZipFile;

public final class CustomActivityOnCrash {
   private static final String CAOC_HANDLER_PACKAGE_NAME = "cat.ereza.customactivityoncrash";
   private static final String DEFAULT_HANDLER_PACKAGE_NAME = "com.android.internal.os";
   private static final String EXTRA_ACTIVITY_LOG = "cat.ereza.customactivityoncrash.EXTRA_ACTIVITY_LOG";
   private static final String EXTRA_CONFIG = "cat.ereza.customactivityoncrash.EXTRA_CONFIG";
   private static final String EXTRA_STACK_TRACE = "cat.ereza.customactivityoncrash.EXTRA_STACK_TRACE";
   private static final String INTENT_ACTION_ERROR_ACTIVITY = "cat.ereza.customactivityoncrash.ERROR";
   private static final String INTENT_ACTION_RESTART_ACTIVITY = "cat.ereza.customactivityoncrash.RESTART";
   private static final int MAX_ACTIVITIES_IN_LOG = 50;
   private static final int MAX_STACK_TRACE_SIZE = 131071;
   private static final String SHARED_PREFERENCES_FIELD_TIMESTAMP = "last_crash_timestamp";
   private static final String SHARED_PREFERENCES_FILE = "custom_activity_on_crash";
   private static final String TAG = "CustomActivityOnCrash";
   private static final int TIME_TO_CONSIDER_FOREGROUND_MS = 500;
   private static final Deque<String> activityLog = new ArrayDeque(50);
   private static Application application;
   private static CaocConfig config = new CaocConfig();
   private static boolean isInBackground = true;
   private static WeakReference<Activity> lastActivityCreated = new WeakReference((Object)null);
   private static long lastActivityCreatedTimestamp = 0L;

   private static String capitalize(String var0) {
      if (var0 != null && var0.length() != 0) {
         char var1 = var0.charAt(0);
         if (Character.isUpperCase(var1)) {
            return var0;
         } else {
            StringBuilder var2 = new StringBuilder();
            var2.append(Character.toUpperCase(var1));
            var2.append(var0.substring(1));
            return var2.toString();
         }
      } else {
         return "";
      }
   }

   public static void closeApplication(Activity var0, CaocConfig var1) {
      if (var1.getEventListener() != null) {
         var1.getEventListener().onCloseAppFromErrorActivity();
      }

      var0.finish();
      killCurrentProcess();
   }

   public static String getActivityLogFromIntent(Intent var0) {
      return var0.getStringExtra("cat.ereza.customactivityoncrash.EXTRA_ACTIVITY_LOG");
   }

   public static String getAllErrorDetailsFromIntent(Context var0, Intent var1) {
      Date var3 = new Date();
      SimpleDateFormat var4 = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.US);
      String var5 = getBuildDateAsString(var0, var4);
      String var6 = getVersionName(var0);
      StringBuilder var2 = new StringBuilder();
      var2.append("");
      var2.append("Build version: ");
      var2.append(var6);
      var2.append(" \n");
      String var9 = var2.toString();
      var6 = var9;
      StringBuilder var7;
      if (var5 != null) {
         var7 = new StringBuilder();
         var7.append(var9);
         var7.append("Build date: ");
         var7.append(var5);
         var7.append(" \n");
         var6 = var7.toString();
      }

      var2 = new StringBuilder();
      var2.append(var6);
      var2.append("Current date: ");
      var2.append(var4.format(var3));
      var2.append(" \n");
      var6 = var2.toString();
      var2 = new StringBuilder();
      var2.append(var6);
      var2.append("Device: ");
      var2.append(getDeviceModelName());
      var2.append(" \n");
      var6 = var2.toString();
      var2 = new StringBuilder();
      var2.append(var6);
      var2.append("OS version: Android ");
      var2.append(VERSION.RELEASE);
      var2.append(" (SDK ");
      var2.append(VERSION.SDK_INT);
      var2.append(") \n \n");
      var6 = var2.toString();
      var2 = new StringBuilder();
      var2.append(var6);
      var2.append("Stack trace:  \n");
      var6 = var2.toString();
      var2 = new StringBuilder();
      var2.append(var6);
      var2.append(getStackTraceFromIntent(var1));
      var9 = var2.toString();
      String var8 = getActivityLogFromIntent(var1);
      var6 = var9;
      if (var8 != null) {
         var7 = new StringBuilder();
         var7.append(var9);
         var7.append("\nUser actions: \n");
         var9 = var7.toString();
         var7 = new StringBuilder();
         var7.append(var9);
         var7.append(var8);
         var6 = var7.toString();
      }

      return var6;
   }

   private static String getBuildDateAsString(Context var0, DateFormat var1) {
      long var2;
      try {
         ApplicationInfo var6 = var0.getPackageManager().getApplicationInfo(var0.getPackageName(), 0);
         ZipFile var4 = new ZipFile(var6.sourceDir);
         var2 = var4.getEntry("classes.dex").getTime();
         var4.close();
      } catch (Exception var5) {
         var2 = 0L;
      }

      return var2 > 312764400000L ? var1.format(new Date(var2)) : null;
   }

   public static CaocConfig getConfig() {
      return config;
   }

   public static CaocConfig getConfigFromIntent(Intent var0) {
      CaocConfig var2 = (CaocConfig)var0.getSerializableExtra("cat.ereza.customactivityoncrash.EXTRA_CONFIG");
      if (var2 != null && var2.isLogErrorOnRestart() && getStackTraceFromIntent(var0) != null) {
         StringBuilder var1 = new StringBuilder();
         var1.append("The previous app process crashed. This is the stack trace of the crash:\n");
         var1.append(getStackTraceFromIntent(var0));
         Log.e("CustomActivityOnCrash", var1.toString());
      }

      return var2;
   }

   private static String getDeviceModelName() {
      String var1 = Build.MANUFACTURER;
      String var0 = Build.MODEL;
      if (var0.startsWith(var1)) {
         return capitalize(var0);
      } else {
         StringBuilder var2 = new StringBuilder();
         var2.append(capitalize(var1));
         var2.append(" ");
         var2.append(var0);
         return var2.toString();
      }
   }

   private static Class<? extends Activity> getErrorActivityClassWithIntentFilter(Context var0) {
      Intent var1 = (new Intent()).setAction("cat.ereza.customactivityoncrash.ERROR").setPackage(var0.getPackageName());
      List var3 = var0.getPackageManager().queryIntentActivities(var1, 64);
      if (var3.size() > 0) {
         ResolveInfo var4 = (ResolveInfo)var3.get(0);

         try {
            Class var5 = Class.forName(var4.activityInfo.name);
            return var5;
         } catch (ClassNotFoundException var2) {
            Log.e("CustomActivityOnCrash", "Failed when resolving the error activity class via intent filter, stack trace follows!", var2);
         }
      }

      return null;
   }

   private static long getLastCrashTimestamp(Context var0) {
      return var0.getSharedPreferences("custom_activity_on_crash", 0).getLong("last_crash_timestamp", -1L);
   }

   private static Class<? extends Activity> getLauncherActivity(Context var0) {
      Intent var2 = var0.getPackageManager().getLaunchIntentForPackage(var0.getPackageName());
      if (var2 != null && var2.getComponent() != null) {
         try {
            Class var3 = Class.forName(var2.getComponent().getClassName());
            return var3;
         } catch (ClassNotFoundException var1) {
            Log.e("CustomActivityOnCrash", "Failed when resolving the restart activity class via getLaunchIntentForPackage, stack trace follows!", var1);
         }
      }

      return null;
   }

   private static Class<? extends Activity> getRestartActivityClassWithIntentFilter(Context var0) {
      Intent var1 = (new Intent()).setAction("cat.ereza.customactivityoncrash.RESTART").setPackage(var0.getPackageName());
      List var3 = var0.getPackageManager().queryIntentActivities(var1, 64);
      if (var3.size() > 0) {
         ResolveInfo var4 = (ResolveInfo)var3.get(0);

         try {
            Class var5 = Class.forName(var4.activityInfo.name);
            return var5;
         } catch (ClassNotFoundException var2) {
            Log.e("CustomActivityOnCrash", "Failed when resolving the restart activity class via intent filter, stack trace follows!", var2);
         }
      }

      return null;
   }

   public static String getStackTraceFromIntent(Intent var0) {
      return var0.getStringExtra("cat.ereza.customactivityoncrash.EXTRA_STACK_TRACE");
   }

   private static String getVersionName(Context var0) {
      try {
         String var2 = var0.getPackageManager().getPackageInfo(var0.getPackageName(), 0).versionName;
         return var2;
      } catch (Exception var1) {
         return "Unknown";
      }
   }

   private static Class<? extends Activity> guessErrorActivityClass(Context var0) {
      Class var1 = getErrorActivityClassWithIntentFilter(var0);
      Class var2 = var1;
      if (var1 == null) {
         var2 = DefaultErrorActivity.class;
      }

      return var2;
   }

   private static Class<? extends Activity> guessRestartActivityClass(Context var0) {
      Class var2 = getRestartActivityClassWithIntentFilter(var0);
      Class var1 = var2;
      if (var2 == null) {
         var1 = getLauncherActivity(var0);
      }

      return var1;
   }

   private static boolean hasCrashedInTheLastSeconds(Context var0) {
      long var2 = getLastCrashTimestamp(var0);
      long var4 = (new Date()).getTime();
      boolean var1;
      if (var2 <= var4 && var4 - var2 < (long)config.getMinTimeBetweenCrashesMs()) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public static void install(Context var0) {
      Throwable var10000;
      boolean var10001;
      if (var0 == null) {
         label342:
         try {
            Log.e("CustomActivityOnCrash", "Install failed: context is null!");
            return;
         } catch (Throwable var38) {
            var10000 = var38;
            var10001 = false;
            break label342;
         }
      } else {
         label366: {
            Thread.UncaughtExceptionHandler var1;
            try {
               var1 = Thread.getDefaultUncaughtExceptionHandler();
            } catch (Throwable var43) {
               var10000 = var43;
               var10001 = false;
               break label366;
            }

            label365: {
               if (var1 != null) {
                  try {
                     if (var1.getClass().getName().startsWith("cat.ereza.customactivityoncrash")) {
                        Log.e("CustomActivityOnCrash", "CustomActivityOnCrash was already installed, doing nothing!");
                        break label365;
                     }
                  } catch (Throwable var42) {
                     var10000 = var42;
                     var10001 = false;
                     break label366;
                  }
               }

               if (var1 != null) {
                  try {
                     if (!var1.getClass().getName().startsWith("com.android.internal.os")) {
                        Log.e("CustomActivityOnCrash", "IMPORTANT WARNING! You already have an UncaughtExceptionHandler, are you sure this is correct? If you use a custom UncaughtExceptionHandler, you must initialize it AFTER CustomActivityOnCrash! Installing anyway, but your original handler will not be called.");
                     }
                  } catch (Throwable var41) {
                     var10000 = var41;
                     var10001 = false;
                     break label366;
                  }
               }

               try {
                  application = (Application)var0.getApplicationContext();
                  Thread.UncaughtExceptionHandler var44 = new Thread.UncaughtExceptionHandler(var1) {
                     final Thread.UncaughtExceptionHandler val$oldHandler;

                     {
                        this.val$oldHandler = var1;
                     }

                     public void uncaughtException(Thread var1, Throwable var2) {
                        Thread.UncaughtExceptionHandler var11;
                        if (CustomActivityOnCrash.config.isEnabled()) {
                           Log.e("CustomActivityOnCrash", "App has crashed, executing CustomActivityOnCrash's UncaughtExceptionHandler", var2);
                           if (CustomActivityOnCrash.hasCrashedInTheLastSeconds(CustomActivityOnCrash.application)) {
                              Log.e("CustomActivityOnCrash", "App already crashed recently, not starting custom error activity because we could enter a restart loop. Are you sure that your app does not crash directly on init?", var2);
                              var11 = this.val$oldHandler;
                              if (var11 != null) {
                                 var11.uncaughtException(var1, var2);
                                 return;
                              }
                           } else {
                              CustomActivityOnCrash.setLastCrashTimestamp(CustomActivityOnCrash.application, (new Date()).getTime());
                              Class var4 = CustomActivityOnCrash.config.getErrorActivityClass();
                              Class var3 = var4;
                              if (var4 == null) {
                                 var3 = CustomActivityOnCrash.guessErrorActivityClass(CustomActivityOnCrash.application);
                              }

                              if (CustomActivityOnCrash.isStackTraceLikelyConflictive(var2, var3)) {
                                 Log.e("CustomActivityOnCrash", "Your application class or your error activity have crashed, the custom activity will not be launched!");
                                 var11 = this.val$oldHandler;
                                 if (var11 != null) {
                                    var11.uncaughtException(var1, var2);
                                    return;
                                 }
                              } else if (CustomActivityOnCrash.config.getBackgroundMode() != 1 && CustomActivityOnCrash.isInBackground && CustomActivityOnCrash.lastActivityCreatedTimestamp < (new Date()).getTime() - 500L) {
                                 if (CustomActivityOnCrash.config.getBackgroundMode() == 2) {
                                    var11 = this.val$oldHandler;
                                    if (var11 != null) {
                                       var11.uncaughtException(var1, var2);
                                       return;
                                    }
                                 }
                              } else {
                                 Intent var10 = new Intent(CustomActivityOnCrash.application, var3);
                                 StringWriter var5 = new StringWriter();
                                 var2.printStackTrace(new PrintWriter(var5));
                                 String var8 = var5.toString();
                                 String var6 = var8;
                                 StringBuilder var7;
                                 if (var8.length() > 131071) {
                                    var7 = new StringBuilder();
                                    var7.append(var8.substring(0, 131047));
                                    var7.append(" [stack trace too large]");
                                    var6 = var7.toString();
                                 }

                                 var10.putExtra("cat.ereza.customactivityoncrash.EXTRA_STACK_TRACE", var6);
                                 if (CustomActivityOnCrash.config.isTrackActivities()) {
                                    var7 = new StringBuilder();

                                    while(!CustomActivityOnCrash.activityLog.isEmpty()) {
                                       var7.append((String)CustomActivityOnCrash.activityLog.poll());
                                    }

                                    var10.putExtra("cat.ereza.customactivityoncrash.EXTRA_ACTIVITY_LOG", var7.toString());
                                 }

                                 if (CustomActivityOnCrash.config.isShowRestartButton() && CustomActivityOnCrash.config.getRestartActivityClass() == null) {
                                    CustomActivityOnCrash.config.setRestartActivityClass(CustomActivityOnCrash.guessRestartActivityClass(CustomActivityOnCrash.application));
                                 }

                                 var10.putExtra("cat.ereza.customactivityoncrash.EXTRA_CONFIG", CustomActivityOnCrash.config);
                                 var10.setFlags(268468224);
                                 if (CustomActivityOnCrash.config.getEventListener() != null) {
                                    CustomActivityOnCrash.config.getEventListener().onLaunchErrorActivity();
                                 }

                                 CustomActivityOnCrash.application.startActivity(var10);
                              }
                           }

                           Activity var9 = (Activity)CustomActivityOnCrash.lastActivityCreated.get();
                           if (var9 != null) {
                              var9.finish();
                              CustomActivityOnCrash.lastActivityCreated.clear();
                           }

                           CustomActivityOnCrash.killCurrentProcess();
                        } else {
                           var11 = this.val$oldHandler;
                           if (var11 != null) {
                              var11.uncaughtException(var1, var2);
                           }
                        }

                     }
                  };
                  Thread.setDefaultUncaughtExceptionHandler(var44);
                  Application var47 = application;
                  Application.ActivityLifecycleCallbacks var45 = new Application.ActivityLifecycleCallbacks() {
                     int currentlyStartedActivities = 0;
                     final DateFormat dateFormat;

                     {
                        this.dateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.US);
                     }

                     public void onActivityCreated(Activity var1, Bundle var2) {
                        if (var1.getClass() != CustomActivityOnCrash.config.getErrorActivityClass()) {
                           CustomActivityOnCrash.lastActivityCreated = new WeakReference(var1);
                           CustomActivityOnCrash.lastActivityCreatedTimestamp = (new Date()).getTime();
                        }

                        if (CustomActivityOnCrash.config.isTrackActivities()) {
                           Deque var4 = CustomActivityOnCrash.activityLog;
                           StringBuilder var3 = new StringBuilder();
                           var3.append(this.dateFormat.format(new Date()));
                           var3.append(": ");
                           var3.append(var1.getClass().getSimpleName());
                           var3.append(" created\n");
                           var4.add(var3.toString());
                        }

                     }

                     public void onActivityDestroyed(Activity var1) {
                        if (CustomActivityOnCrash.config.isTrackActivities()) {
                           Deque var2 = CustomActivityOnCrash.activityLog;
                           StringBuilder var3 = new StringBuilder();
                           var3.append(this.dateFormat.format(new Date()));
                           var3.append(": ");
                           var3.append(var1.getClass().getSimpleName());
                           var3.append(" destroyed\n");
                           var2.add(var3.toString());
                        }

                     }

                     public void onActivityPaused(Activity var1) {
                        if (CustomActivityOnCrash.config.isTrackActivities()) {
                           Deque var2 = CustomActivityOnCrash.activityLog;
                           StringBuilder var3 = new StringBuilder();
                           var3.append(this.dateFormat.format(new Date()));
                           var3.append(": ");
                           var3.append(var1.getClass().getSimpleName());
                           var3.append(" paused\n");
                           var2.add(var3.toString());
                        }

                     }

                     public void onActivityResumed(Activity var1) {
                        if (CustomActivityOnCrash.config.isTrackActivities()) {
                           Deque var3 = CustomActivityOnCrash.activityLog;
                           StringBuilder var2 = new StringBuilder();
                           var2.append(this.dateFormat.format(new Date()));
                           var2.append(": ");
                           var2.append(var1.getClass().getSimpleName());
                           var2.append(" resumed\n");
                           var3.add(var2.toString());
                        }

                     }

                     public void onActivitySaveInstanceState(Activity var1, Bundle var2) {
                     }

                     public void onActivityStarted(Activity var1) {
                        int var2 = this.currentlyStartedActivities;
                        boolean var3 = true;
                        ++var2;
                        this.currentlyStartedActivities = var2;
                        if (var2 != 0) {
                           var3 = false;
                        }

                        CustomActivityOnCrash.isInBackground = var3;
                     }

                     public void onActivityStopped(Activity var1) {
                        int var2 = this.currentlyStartedActivities;
                        boolean var3 = true;
                        --var2;
                        this.currentlyStartedActivities = var2;
                        if (var2 != 0) {
                           var3 = false;
                        }

                        CustomActivityOnCrash.isInBackground = var3;
                     }
                  };
                  var47.registerActivityLifecycleCallbacks(var45);
               } catch (Throwable var40) {
                  var10000 = var40;
                  var10001 = false;
                  break label366;
               }
            }

            label344:
            try {
               Log.i("CustomActivityOnCrash", "CustomActivityOnCrash has been installed.");
               return;
            } catch (Throwable var39) {
               var10000 = var39;
               var10001 = false;
               break label344;
            }
         }
      }

      Throwable var46 = var10000;
      Log.e("CustomActivityOnCrash", "An unknown error occurred while installing CustomActivityOnCrash, it may not have been properly initialized. Please report this as a bug if needed.", var46);
   }

   private static boolean isStackTraceLikelyConflictive(Throwable var0, Class<? extends Activity> var1) {
      String var4;
      try {
         FileReader var9 = new FileReader("/proc/self/cmdline");
         BufferedReader var7 = new BufferedReader(var9);
         var4 = var7.readLine().trim();
         var7.close();
      } catch (IOException var5) {
         var4 = null;
      }

      Throwable var8 = var0;
      if (var4 != null) {
         var8 = var0;
         if (var4.endsWith(":error_activity")) {
            return true;
         }
      }

      do {
         StackTraceElement[] var6 = var8.getStackTrace();
         int var3 = var6.length;

         for(int var2 = 0; var2 < var3; ++var2) {
            StackTraceElement var10 = var6[var2];
            if (var10.getClassName().equals("android.app.ActivityThread") && var10.getMethodName().equals("handleBindApplication")) {
               return true;
            }
         }

         var0 = var8.getCause();
         var8 = var0;
      } while(var0 != null);

      return false;
   }

   private static void killCurrentProcess() {
      Process.killProcess(Process.myPid());
      System.exit(10);
   }

   public static void restartApplication(Activity var0, CaocConfig var1) {
      restartApplicationWithIntent(var0, new Intent(var0, var1.getRestartActivityClass()), var1);
   }

   public static void restartApplicationWithIntent(Activity var0, Intent var1, CaocConfig var2) {
      var1.addFlags(270565376);
      if (var1.getComponent() != null) {
         var1.setAction("android.intent.action.MAIN");
         var1.addCategory("android.intent.category.LAUNCHER");
      }

      if (var2.getEventListener() != null) {
         var2.getEventListener().onRestartAppFromErrorActivity();
      }

      var0.finish();
      var0.startActivity(var1);
      killCurrentProcess();
   }

   public static void setConfig(CaocConfig var0) {
      config = var0;
   }

   private static void setLastCrashTimestamp(Context var0, long var1) {
      var0.getSharedPreferences("custom_activity_on_crash", 0).edit().putLong("last_crash_timestamp", var1).commit();
   }

   public interface EventListener extends Serializable {
      void onCloseAppFromErrorActivity();

      void onLaunchErrorActivity();

      void onRestartAppFromErrorActivity();
   }
}
