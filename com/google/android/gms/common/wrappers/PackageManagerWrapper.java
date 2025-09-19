package com.google.android.gms.common.wrappers;

import android.app.AppOpsManager;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Binder;
import android.os.Process;
import com.google.android.gms.common.util.PlatformVersion;

public class PackageManagerWrapper {
   private final Context zzhx;

   public PackageManagerWrapper(Context var1) {
      this.zzhx = var1;
   }

   public int checkCallingOrSelfPermission(String var1) {
      return this.zzhx.checkCallingOrSelfPermission(var1);
   }

   public int checkPermission(String var1, String var2) {
      return this.zzhx.getPackageManager().checkPermission(var1, var2);
   }

   public ApplicationInfo getApplicationInfo(String var1, int var2) throws PackageManager.NameNotFoundException {
      return this.zzhx.getPackageManager().getApplicationInfo(var1, var2);
   }

   public CharSequence getApplicationLabel(String var1) throws PackageManager.NameNotFoundException {
      return this.zzhx.getPackageManager().getApplicationLabel(this.zzhx.getPackageManager().getApplicationInfo(var1, 0));
   }

   public PackageInfo getPackageInfo(String var1, int var2) throws PackageManager.NameNotFoundException {
      return this.zzhx.getPackageManager().getPackageInfo(var1, var2);
   }

   public final String[] getPackagesForUid(int var1) {
      return this.zzhx.getPackageManager().getPackagesForUid(var1);
   }

   public boolean isCallerInstantApp() {
      if (Binder.getCallingUid() == Process.myUid()) {
         return InstantApps.isInstantApp(this.zzhx);
      } else {
         if (PlatformVersion.isAtLeastO()) {
            String var1 = this.zzhx.getPackageManager().getNameForUid(Binder.getCallingUid());
            if (var1 != null) {
               return this.zzhx.getPackageManager().isInstantApp(var1);
            }
         }

         return false;
      }
   }

   public final PackageInfo zza(String var1, int var2, int var3) throws PackageManager.NameNotFoundException {
      return this.zzhx.getPackageManager().getPackageInfo(var1, 64);
   }

   public final boolean zzb(int var1, String var2) {
      if (PlatformVersion.isAtLeastKitKat()) {
         try {
            ((AppOpsManager)this.zzhx.getSystemService("appops")).checkPackage(var1, var2);
            return true;
         } catch (SecurityException var4) {
            return false;
         }
      } else {
         String[] var3 = this.zzhx.getPackageManager().getPackagesForUid(var1);
         if (var2 != null && var3 != null) {
            for(var1 = 0; var1 < var3.length; ++var1) {
               if (var2.equals(var3[var1])) {
                  return true;
               }
            }
         }

         return false;
      }
   }
}
