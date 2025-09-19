package androidx.work.impl.utils;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import androidx.work.Logger;

public class PackageManagerHelper {
   private static final String TAG = Logger.tagWithPrefix("PackageManagerHelper");

   private PackageManagerHelper() {
   }

   public static boolean isComponentExplicitlyEnabled(Context var0, Class<?> var1) {
      return isComponentExplicitlyEnabled(var0, var1.getName());
   }

   public static boolean isComponentExplicitlyEnabled(Context var0, String var1) {
      int var2 = var0.getPackageManager().getComponentEnabledSetting(new ComponentName(var0, var1));
      boolean var3 = true;
      if (var2 != 1) {
         var3 = false;
      }

      return var3;
   }

   public static void setComponentEnabled(Context var0, Class<?> var1, boolean var2) {
      String var4 = "enabled";

      String var11;
      Logger var13;
      String var14;
      Exception var10000;
      label47: {
         PackageManager var5;
         ComponentName var6;
         boolean var10001;
         try {
            var5 = var0.getPackageManager();
            var6 = new ComponentName(var0, var1.getName());
         } catch (Exception var10) {
            var10000 = var10;
            var10001 = false;
            break label47;
         }

         byte var3;
         if (var2) {
            var3 = 1;
         } else {
            var3 = 2;
         }

         String var7;
         try {
            var5.setComponentEnabledSetting(var6, var3, 1);
            var13 = Logger.get();
            var7 = TAG;
            var14 = var1.getName();
         } catch (Exception var9) {
            var10000 = var9;
            var10001 = false;
            break label47;
         }

         if (var2) {
            var11 = "enabled";
         } else {
            var11 = "disabled";
         }

         try {
            var13.debug(var7, String.format("%s %s", var14, var11));
            return;
         } catch (Exception var8) {
            var10000 = var8;
            var10001 = false;
         }
      }

      Exception var15 = var10000;
      var13 = Logger.get();
      var14 = TAG;
      String var12 = var1.getName();
      if (var2) {
         var11 = var4;
      } else {
         var11 = "disabled";
      }

      var13.debug(var14, String.format("%s could not be %s", var12, var11), var15);
   }
}
