package com.alibaba.sdk.android.crashdefend.c;

import android.app.ActivityManager;
import android.app.Application;
import android.content.Context;
import android.os.Process;
import android.os.Build.VERSION;
import android.text.TextUtils;
import android.util.Log;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.lang.reflect.Method;
import java.util.Iterator;
import java.util.List;

public class a {
   private static String a() {
      int var0 = Process.myPid();
      Object var4 = null;
      BufferedReader var2 = null;

      String var105;
      label809: {
         String var107;
         label808: {
            label814: {
               Throwable var10000;
               BufferedReader var102;
               label824: {
                  Exception var3;
                  boolean var10001;
                  label816: {
                     label804: {
                        try {
                           StringBuilder var103 = new StringBuilder();
                           var103.append("/proc/");
                           var103.append(var0);
                           var103.append("/cmdline");
                           File var1 = new File(var103.toString());
                           if (!var1.exists()) {
                              break label814;
                           }

                           FileReader var106 = new FileReader(var1);
                           var2 = new BufferedReader(var106);
                           break label804;
                        } catch (Exception var100) {
                           var3 = var100;
                        } finally {
                           ;
                        }

                        var2 = null;
                        break label816;
                     }

                     var102 = var2;

                     try {
                        try {
                           var107 = var2.readLine().trim();
                           break label808;
                        } catch (Exception var98) {
                           var3 = var98;
                        }
                     } catch (Throwable var99) {
                        var10000 = var99;
                        var10001 = false;
                        break label824;
                     }
                  }

                  var102 = var2;

                  StringBuilder var5;
                  try {
                     var5 = new StringBuilder;
                  } catch (Throwable var97) {
                     var10000 = var97;
                     var10001 = false;
                     break label824;
                  }

                  var102 = var2;

                  try {
                     var5.<init>();
                  } catch (Throwable var96) {
                     var10000 = var96;
                     var10001 = false;
                     break label824;
                  }

                  var102 = var2;

                  try {
                     var5.append("getProcessNameByPid error: ");
                  } catch (Throwable var95) {
                     var10000 = var95;
                     var10001 = false;
                     break label824;
                  }

                  var102 = var2;

                  try {
                     var5.append(var3);
                  } catch (Throwable var94) {
                     var10000 = var94;
                     var10001 = false;
                     break label824;
                  }

                  var102 = var2;

                  try {
                     Log.d("CrashUtils", var5.toString());
                  } catch (Throwable var93) {
                     var10000 = var93;
                     var10001 = false;
                     break label824;
                  }

                  var105 = (String)var4;
                  if (var2 != null) {
                     try {
                        var2.close();
                     } catch (IOException var92) {
                        var92.printStackTrace();
                        var105 = (String)var4;
                        return var105;
                     }

                     var105 = (String)var4;
                  }

                  return var105;
               }

               Throwable var104 = var10000;
               if (var102 != null) {
                  try {
                     var102.close();
                  } catch (IOException var90) {
                     var90.printStackTrace();
                  }
               }

               throw var104;
            }

            var105 = null;
            break label809;
         }

         var105 = var107;
      }

      if (var2 != null) {
         try {
            var2.close();
         } catch (IOException var91) {
            var91.printStackTrace();
         }
      }

      return var105;
   }

   public static void a(Context param0, com.alibaba.sdk.android.crashdefend.a.a param1, List<com.alibaba.sdk.android.crashdefend.a.b> param2) {
      // $FF: Couldn't be decompiled
   }

   private static boolean a(Context var0) {
      String var1 = b(var0);
      return var0.getPackageName().equalsIgnoreCase(var1);
   }

   private static String b(Context var0) {
      String var1;
      label41:
      try {
         if (VERSION.SDK_INT >= 28) {
            var1 = Application.getProcessName();
            return var1;
         }
      } catch (Throwable var4) {
         StringBuilder var2 = new StringBuilder();
         var2.append("Application gerProcessName error: ");
         var2.append(Log.getStackTraceString(var4));
         Log.e("CrashUtils", var2.toString());
         break label41;
      }

      var1 = d(var0);
      if (!TextUtils.isEmpty(var1)) {
         return var1;
      } else {
         var1 = a();
         return !TextUtils.isEmpty(var1) ? var1 : c(var0);
      }
   }

   public static boolean b(Context param0, com.alibaba.sdk.android.crashdefend.a.a param1, List<com.alibaba.sdk.android.crashdefend.a.b> param2) {
      // $FF: Couldn't be decompiled
   }

   private static String c(Context var0) {
      ActivityManager var4 = (ActivityManager)var0.getSystemService("activity");
      String var2 = "";
      if (var4 == null) {
         return "";
      } else {
         List var5 = var4.getRunningAppProcesses();
         if (var5 == null) {
            return "";
         } else {
            int var1 = Process.myPid();
            Iterator var3 = var5.iterator();

            String var6;
            while(true) {
               var6 = var2;
               if (!var3.hasNext()) {
                  break;
               }

               ActivityManager.RunningAppProcessInfo var7 = (ActivityManager.RunningAppProcessInfo)var3.next();
               if (var7.pid == var1) {
                  var6 = var7.processName;
                  break;
               }
            }

            return var6;
         }
      }
   }

   private static String d(Context var0) {
      Object var1 = null;

      String var5;
      try {
         Method var6 = Class.forName("android.app.ActivityThread", false, var0.getClassLoader()).getDeclaredMethod("currentProcessName");
         var6.setAccessible(true);
         var5 = (String)var6.invoke((Object)null);
      } catch (Exception var3) {
         StringBuilder var4 = new StringBuilder();
         var4.append("getProcessNameByActivityThread error: ");
         var4.append(var3);
         Log.d("CrashUtils", var4.toString());
         var5 = (String)var1;
      }

      return var5;
   }
}
