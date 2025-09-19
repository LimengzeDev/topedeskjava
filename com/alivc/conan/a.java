package com.alivc.conan;

import android.app.ActivityManager;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.ConfigurationInfo;
import android.os.Build;
import android.os.Environment;
import android.os.Process;
import android.os.Build.VERSION;
import android.text.TextUtils;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Properties;
import java.util.Timer;
import java.util.TimerTask;
import java.util.UUID;

public class a {
   public static final File a = new File(Environment.getExternalStorageDirectory(), "AlivcData");
   private static String b;
   private static String c;
   private static String d;
   private static Context e;
   private static int f;
   private static b g;

   public static Context a() {
      return e;
   }

   public static String b() {
      Class var1 = a.class;
      synchronized(var1){}

      Throwable var10000;
      label499: {
         String var48;
         boolean var10001;
         try {
            if (!TextUtils.isEmpty(b)) {
               var48 = b;
               return var48;
            }
         } catch (Throwable var46) {
            var10000 = var46;
            var10001 = false;
            break label499;
         }

         File var2;
         File var3;
         try {
            var3 = a;
            var2 = new File(var3, "alivc_data.txt");
         } catch (Throwable var45) {
            var10000 = var45;
            var10001 = false;
            break label499;
         }

         label498: {
            boolean var0;
            label472: {
               label471: {
                  try {
                     if (!var3.exists() && !var3.mkdir()) {
                        break label471;
                     }
                  } catch (Throwable var42) {
                     var10001 = false;
                     break label498;
                  }

                  var0 = true;
                  break label472;
               }

               var0 = false;
            }

            if (var0) {
               label461:
               try {
                  Properties var49 = new Properties();
                  FileReader var4 = new FileReader(var2);
                  var49.load(var4);
                  var4.close();
                  b = var49.getProperty("UUID");
               } catch (Throwable var41) {
                  var10001 = false;
                  break label461;
               }
            }
         }

         try {
            if (TextUtils.isEmpty(b)) {
               f = 0;
               String var50 = UUID.randomUUID().toString().replace("-", "");
               b = var50;
               b(var2, var50);
            }
         } catch (Throwable var44) {
            var10000 = var44;
            var10001 = false;
            break label499;
         }

         try {
            var48 = b;
         } catch (Throwable var43) {
            var10000 = var43;
            var10001 = false;
            break label499;
         }

         return var48;
      }

      Throwable var47 = var10000;
      throw var47;
   }

   private static void b(File var0, String var1) {
      if (var0 != null && !TextUtils.isEmpty(var1)) {
         (new Timer()).schedule(new TimerTask(var0, var1) {
            final File a;
            final String b;

            {
               this.a = var1;
               this.b = var2;
            }

            public void run() {
               boolean var3 = false;

               boolean var1;
               label197: {
                  label196: {
                     label201: {
                        boolean var10001;
                        boolean var2;
                        label194: {
                           label193: {
                              try {
                                 if (!this.a.exists() && !this.a.createNewFile()) {
                                    break label193;
                                 }
                              } catch (Throwable var17) {
                                 var10001 = false;
                                 break label201;
                              }

                              var2 = true;
                              break label194;
                           }

                           var2 = false;
                        }

                        Properties var4;
                        try {
                           var4 = new Properties();
                           var4.setProperty("UUID", this.b);
                        } catch (Throwable var16) {
                           var10001 = false;
                           break label201;
                        }

                        var1 = var3;
                        if (!var2) {
                           break label197;
                        }

                        label180:
                        try {
                           FileWriter var5 = new FileWriter(this.a);
                           var4.store(var5, (String)null);
                           var5.close();
                           break label196;
                        } catch (Throwable var15) {
                           var10001 = false;
                           break label180;
                        }
                     }

                     var1 = var3;
                     break label197;
                  }

                  var1 = true;
               }

               com.alivc.conan.a.s();
               if (!var1 && com.alivc.conan.a.f < 10) {
                  com.alivc.conan.a.b(this.a, this.b);
               }

            }
         }, 3000L);
      }

   }

   public static String c() {
      String var1 = "phone";

      String var0;
      label248: {
         label235: {
            boolean var10001;
            Context var2;
            try {
               var2 = e;
            } catch (Throwable var22) {
               var10001 = false;
               break label235;
            }

            var0 = var1;
            if (var2 == null) {
               return var0;
            }

            var0 = var1;

            try {
               if (var2.getResources() == null) {
                  return var0;
               }
            } catch (Throwable var21) {
               var10001 = false;
               break label235;
            }

            var0 = var1;

            try {
               if (e.getResources().getConfiguration() == null) {
                  return var0;
               }
            } catch (Throwable var20) {
               var10001 = false;
               break label235;
            }

            var0 = var1;

            label217:
            try {
               if ((e.getResources().getConfiguration().screenLayout & 15) < 3) {
                  return var0;
               }
               break label248;
            } catch (Throwable var19) {
               var10001 = false;
               break label217;
            }
         }

         var0 = var1;
         return var0;
      }

      var0 = "pad";
      return var0;
   }

   public static String d() {
      String var0 = UUID.randomUUID().toString().replace("-", "");
      c = var0;
      return var0;
   }

   public static String e() {
      if (g == null) {
         g = new b();
      }

      g.a(a());
      return String.valueOf(g.a());
   }

   public static String f() {
      Context var1 = e;
      if (var1 != null) {
         boolean var10001;
         ActivityManager var2;
         try {
            var2 = (ActivityManager)var1.getSystemService("activity");
         } catch (Throwable var8) {
            var10001 = false;
            return "0";
         }

         if (var2 != null) {
            try {
               ActivityManager.MemoryInfo var9 = new ActivityManager.MemoryInfo();
               var2.getMemoryInfo(var9);
               if (var9.totalMem > 0L) {
                  int var0 = (int)((1.0F - (float)var9.availMem * 1.0F / (float)var9.totalMem) * 100.0F);
                  return String.valueOf(var0);
               }
            } catch (Throwable var7) {
               var10001 = false;
               return "0";
            }
         }
      }

      return "0";
   }

   public static String g() {
      if (e != null) {
         boolean var10001;
         Intent var15;
         try {
            IntentFilter var2 = new IntentFilter("android.intent.action.BATTERY_CHANGED");
            var15 = e.registerReceiver((BroadcastReceiver)null, var2);
         } catch (Throwable var14) {
            var10001 = false;
            return "0";
         }

         int var1 = -1;
         int var0;
         if (var15 != null) {
            try {
               var0 = var15.getIntExtra("level", -1);
            } catch (Throwable var13) {
               var10001 = false;
               return "0";
            }
         } else {
            var0 = -1;
         }

         if (var15 != null) {
            try {
               var1 = var15.getIntExtra("scale", -1);
            } catch (Throwable var12) {
               var10001 = false;
               return "0";
            }
         }

         var0 = (int)((float)var0 / (float)var1 * 100.0F);
         return String.valueOf(var0);
      } else {
         return "0";
      }
   }

   public static String h() {
      String var0;
      try {
         var0 = (String)Class.forName("android.os.SystemProperties").getDeclaredMethod("get", String.class, String.class).invoke((Object)null, "ro.board.platform", "");
      } catch (Exception var2) {
         var2.printStackTrace();
         var0 = "";
      }

      String var1 = var0;
      if (var0.equals("")) {
         var1 = Build.HARDWARE;
      }

      return var1;
   }

   public static String i() {
      if (!TextUtils.isEmpty(d)) {
         return d;
      } else {
         u();
         return d;
      }
   }

   public static String j() {
      return "";
   }

   public static String k() {
      Context var2 = e;
      Object var1 = null;
      String var0 = (String)var1;
      if (var2 != null) {
         label128: {
            ActivityManager var16;
            boolean var10001;
            try {
               var16 = (ActivityManager)var2.getSystemService("activity");
            } catch (Throwable var14) {
               var10001 = false;
               break label128;
            }

            var0 = (String)var1;
            if (var16 == null) {
               return var0;
            }

            ConfigurationInfo var17;
            try {
               var17 = var16.getDeviceConfigurationInfo();
            } catch (Throwable var13) {
               var10001 = false;
               break label128;
            }

            var0 = (String)var1;
            if (var17 == null) {
               return var0;
            }

            label116:
            try {
               StringBuilder var15 = new StringBuilder();
               var15.append(var17.reqGlEsVersion);
               var15.append("");
               var0 = Integer.toHexString(Integer.parseInt(var15.toString()));
               return var0;
            } catch (Throwable var12) {
               var10001 = false;
               break label116;
            }
         }

         var0 = (String)var1;
      }

      return var0;
   }

   public static String l() {
      return Build.BRAND;
   }

   public static String m() {
      return Build.MANUFACTURER;
   }

   public static String n() {
      return Build.MODEL;
   }

   public static String o() {
      return VERSION.RELEASE;
   }

   public static String p() {
      return (new SimpleDateFormat("yyyy-MM-dd-HH-mm-ss")).format(new Date());
   }

   public static boolean q() {
      Context var1 = e;
      boolean var0;
      if (var1 != null && var1.checkPermission("android.permission.WRITE_EXTERNAL_STORAGE", Process.myPid(), Process.myUid()) == 0) {
         var0 = true;
      } else {
         var0 = false;
      }

      return var0;
   }

   public static boolean r() {
      Context var1 = e;
      boolean var0;
      if (var1 != null && var1.checkPermission("android.permission.ACCESS_NETWORK_STATE", Process.myPid(), Process.myUid()) == 0) {
         var0 = true;
      } else {
         var0 = false;
      }

      return var0;
   }

   // $FF: synthetic method
   static int s() {
      int var0 = f++;
      return var0;
   }

   public static void setSDKContext(Context var0) {
      Context var1;
      if (var0 != null) {
         var1 = var0.getApplicationContext();
      } else {
         var1 = var0;
      }

      e = var1;
      if (g == null) {
         g = new b();
      }

      g.a(var0);
   }

   private static void u() {
      // $FF: Couldn't be decompiled
   }
}
