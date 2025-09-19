package com.tpln.clauncher.utils;

import android.content.Context;
import android.os.Environment;
import com.tpln.core.base.constants.ConstantsKt;
import com.tpln.core.utils.AppManagerKt;
import com.tpln.core.utils.FileUtilKt;
import java.io.File;
import java.math.BigDecimal;

public class CleanDataUtils {
   public static void clearAllCache(Context var0) {
      deleteDir(var0.getCacheDir());
      if (Environment.getExternalStorageState().equals("mounted")) {
         deleteDir(var0.getExternalCacheDir());
         var0.deleteDatabase("webview.db");
         var0.deleteDatabase("webviewCache.db");
      }

      AppManagerKt.clearSDCard();
      StringBuilder var1 = new StringBuilder();
      var1.append(ConstantsKt.getEnvPath());
      var1.append("/tpln/download/apps/");
      FileUtilKt.deleteFileByPath(var1.toString());
   }

   private static boolean deleteDir(File var0) {
      if (var0 != null && var0.isDirectory()) {
         String[] var2 = var0.list();

         for(int var1 = 0; var1 < var2.length; ++var1) {
            if (!deleteDir(new File(var0, var2[var1]))) {
               return false;
            }
         }

         return var0.delete();
      } else {
         return var0 != null ? var0.delete() : false;
      }
   }

   public static long getFolderSize(File var0) {
      long var2 = 0L;
      long var4 = var2;
      if (var0 != null) {
         File[] var6 = var0.listFiles();
         var4 = var2;
         if (var6 != null) {
            var4 = var2;
            if (var6.length > 0) {
               int var1 = 0;

               while(true) {
                  var4 = var2;
                  if (var1 >= var6.length) {
                     break;
                  }

                  if (var6[var1].isDirectory()) {
                     var4 = getFolderSize(var6[var1]);
                  } else {
                     var4 = var6[var1].length();
                  }

                  var2 += var4;
                  ++var1;
               }
            }
         }
      }

      return var4;
   }

   public static String getFormatSize(double var0) {
      double var2 = var0 / 1024.0 / 1024.0;
      var0 = var2 / 1024.0;
      BigDecimal var6;
      StringBuilder var7;
      if (var0 < 1.0) {
         var6 = new BigDecimal(Double.toString(var2));
         var7 = new StringBuilder();
         var7.append(var6.setScale(2, 4).toPlainString());
         var7.append("MB");
         return var7.toString();
      } else {
         var2 = var0 / 1024.0;
         if (var2 < 1.0) {
            var6 = new BigDecimal(Double.toString(var0));
            var7 = new StringBuilder();
            var7.append(var6.setScale(2, 4).toPlainString());
            var7.append("GB");
            return var7.toString();
         } else {
            BigDecimal var5 = BigDecimal.valueOf(var2);
            StringBuilder var4 = new StringBuilder();
            var4.append(var5.setScale(2, 4).toPlainString());
            var4.append("TB");
            return var4.toString();
         }
      }
   }

   public static String getTotalCacheSize(Context var0) {
      long var3 = getFolderSize(var0.getCacheDir());
      long var1 = var3;
      if (Environment.getExternalStorageState().equals("mounted")) {
         var1 = var3 + getFolderSize(var0.getExternalCacheDir());
      }

      return getFormatSize((double)var1);
   }
}
