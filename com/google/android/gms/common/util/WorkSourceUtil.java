package com.google.android.gms.common.util;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Process;
import android.os.WorkSource;
import android.util.Log;
import com.google.android.gms.common.wrappers.Wrappers;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class WorkSourceUtil {
   private static final int zzhj = Process.myUid();
   private static final Method zzhk = zzx();
   private static final Method zzhl = zzy();
   private static final Method zzhm = zzz();
   private static final Method zzhn = zzaa();
   private static final Method zzho = zzab();
   private static final Method zzhp = zzac();
   private static final Method zzhq = zzad();

   private WorkSourceUtil() {
   }

   public static WorkSource fromPackage(Context var0, String var1) {
      if (var0 != null && var0.getPackageManager() != null && var1 != null) {
         String var3;
         ApplicationInfo var4;
         try {
            var4 = Wrappers.packageManager(var0).getApplicationInfo(var1, 0);
         } catch (PackageManager.NameNotFoundException var2) {
            var3 = String.valueOf(var1);
            if (var3.length() != 0) {
               var3 = "Could not find package: ".concat(var3);
            } else {
               var3 = new String("Could not find package: ");
            }

            Log.e("WorkSourceUtil", var3);
            return null;
         }

         if (var4 == null) {
            var3 = String.valueOf(var1);
            if (var3.length() != 0) {
               var3 = "Could not get applicationInfo from package: ".concat(var3);
            } else {
               var3 = new String("Could not get applicationInfo from package: ");
            }

            Log.e("WorkSourceUtil", var3);
            return null;
         } else {
            return zza(var4.uid, var1);
         }
      } else {
         return null;
      }
   }

   public static WorkSource fromPackageAndModuleExperimentalPi(Context var0, String var1, String var2) {
      if (var0 != null && var0.getPackageManager() != null && var2 != null && var1 != null) {
         int var3 = zzd(var0, var1);
         if (var3 < 0) {
            return null;
         } else {
            WorkSource var10 = new WorkSource();
            Method var6 = zzhp;
            if (var6 != null) {
               Method var5 = zzhq;
               if (var5 != null) {
                  Exception var10000;
                  label54: {
                     int var4;
                     Object var12;
                     boolean var10001;
                     try {
                        var12 = var6.invoke(var10);
                        var4 = zzhj;
                     } catch (Exception var9) {
                        var10000 = var9;
                        var10001 = false;
                        break label54;
                     }

                     if (var3 != var4) {
                        try {
                           var5.invoke(var12, var3, var1);
                        } catch (Exception var8) {
                           var10000 = var8;
                           var10001 = false;
                           break label54;
                        }
                     }

                     try {
                        var5.invoke(var12, var4, var2);
                        return var10;
                     } catch (Exception var7) {
                        var10000 = var7;
                        var10001 = false;
                     }
                  }

                  Exception var11 = var10000;
                  Log.w("WorkSourceUtil", "Unable to assign chained blame through WorkSource", var11);
                  return var10;
               }
            }

            zza(var10, var3, var1);
            return var10;
         }
      } else {
         Log.w("WorkSourceUtil", "Unexpected null arguments");
         return null;
      }
   }

   public static List<String> getNames(WorkSource var0) {
      int var2 = 0;
      int var1;
      if (var0 == null) {
         var1 = 0;
      } else {
         var1 = zza(var0);
      }

      if (var1 == 0) {
         return Collections.emptyList();
      } else {
         ArrayList var3;
         for(var3 = new ArrayList(); var2 < var1; ++var2) {
            String var4 = zza(var0, var2);
            if (!Strings.isEmptyOrWhitespace(var4)) {
               var3.add(var4);
            }
         }

         return var3;
      }
   }

   public static boolean hasWorkSourcePermission(Context var0) {
      if (var0 == null) {
         return false;
      } else if (var0.getPackageManager() == null) {
         return false;
      } else {
         return Wrappers.packageManager(var0).checkPermission("android.permission.UPDATE_DEVICE_STATS", var0.getPackageName()) == 0;
      }
   }

   private static int zza(WorkSource var0) {
      Method var2 = zzhm;
      if (var2 != null) {
         try {
            int var1 = (Integer)var2.invoke(var0);
            return var1;
         } catch (Exception var3) {
            Log.wtf("WorkSourceUtil", "Unable to assign blame through WorkSource", var3);
         }
      }

      return 0;
   }

   private static WorkSource zza(int var0, String var1) {
      WorkSource var2 = new WorkSource();
      zza(var2, var0, var1);
      return var2;
   }

   private static String zza(WorkSource var0, int var1) {
      Method var2 = zzho;
      if (var2 != null) {
         try {
            String var4 = (String)var2.invoke(var0, var1);
            return var4;
         } catch (Exception var3) {
            Log.wtf("WorkSourceUtil", "Unable to assign blame through WorkSource", var3);
         }
      }

      return null;
   }

   private static void zza(WorkSource var0, int var1, String var2) {
      Method var4 = zzhl;
      if (var4 != null) {
         String var3 = var2;
         if (var2 == null) {
            var3 = "";
         }

         try {
            var4.invoke(var0, var1, var3);
         } catch (Exception var5) {
            Log.wtf("WorkSourceUtil", "Unable to assign blame through WorkSource", var5);
         }
      } else {
         Method var7 = zzhk;
         if (var7 != null) {
            try {
               var7.invoke(var0, var1);
               return;
            } catch (Exception var6) {
               Log.wtf("WorkSourceUtil", "Unable to assign blame through WorkSource", var6);
            }
         }

      }
   }

   private static Method zzaa() {
      Method var0;
      try {
         var0 = WorkSource.class.getMethod("get", Integer.TYPE);
      } catch (Exception var1) {
         var0 = null;
      }

      return var0;
   }

   private static Method zzab() {
      Method var0;
      if (PlatformVersion.isAtLeastJellyBeanMR2()) {
         try {
            var0 = WorkSource.class.getMethod("getName", Integer.TYPE);
            return var0;
         } catch (Exception var1) {
         }
      }

      var0 = null;
      return var0;
   }

   private static final Method zzac() {
      Method var0;
      if (PlatformVersion.isAtLeastP()) {
         try {
            var0 = WorkSource.class.getMethod("createWorkChain");
            return var0;
         } catch (Exception var1) {
            Log.w("WorkSourceUtil", "Missing WorkChain API createWorkChain", var1);
         }
      }

      var0 = null;
      return var0;
   }

   private static final Method zzad() {
      Method var0;
      if (PlatformVersion.isAtLeastP()) {
         try {
            var0 = Class.forName("android.os.WorkSource$WorkChain").getMethod("addNode", Integer.TYPE, String.class);
            return var0;
         } catch (Exception var1) {
            Log.w("WorkSourceUtil", "Missing WorkChain class", var1);
         }
      }

      var0 = null;
      return var0;
   }

   private static int zzd(Context var0, String var1) {
      String var3;
      ApplicationInfo var4;
      try {
         var4 = Wrappers.packageManager(var0).getApplicationInfo(var1, 0);
      } catch (PackageManager.NameNotFoundException var2) {
         var3 = String.valueOf(var1);
         if (var3.length() != 0) {
            var3 = "Could not find package: ".concat(var3);
         } else {
            var3 = new String("Could not find package: ");
         }

         Log.e("WorkSourceUtil", var3);
         return -1;
      }

      if (var4 == null) {
         var3 = String.valueOf(var1);
         if (var3.length() != 0) {
            var3 = "Could not get applicationInfo from package: ".concat(var3);
         } else {
            var3 = new String("Could not get applicationInfo from package: ");
         }

         Log.e("WorkSourceUtil", var3);
         return -1;
      } else {
         return var4.uid;
      }
   }

   private static Method zzx() {
      Method var0;
      try {
         var0 = WorkSource.class.getMethod("add", Integer.TYPE);
      } catch (Exception var1) {
         var0 = null;
      }

      return var0;
   }

   private static Method zzy() {
      Method var0;
      if (PlatformVersion.isAtLeastJellyBeanMR2()) {
         try {
            var0 = WorkSource.class.getMethod("add", Integer.TYPE, String.class);
            return var0;
         } catch (Exception var1) {
         }
      }

      var0 = null;
      return var0;
   }

   private static Method zzz() {
      Method var0;
      try {
         var0 = WorkSource.class.getMethod("size");
      } catch (Exception var1) {
         var0 = null;
      }

      return var0;
   }
}
