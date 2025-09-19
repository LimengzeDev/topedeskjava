package ren.yale.android.cachewebviewlib.utils;

import android.text.TextUtils;
import android.webkit.MimeTypeMap;

public class MimeTypeMapUtils {
   public static String getFileExtensionFromUrl(String var0) {
      String var2 = var0.toLowerCase();
      if (!TextUtils.isEmpty(var2)) {
         int var1 = var2.lastIndexOf(35);
         var0 = var2;
         if (var1 > 0) {
            var0 = var2.substring(0, var1);
         }

         var1 = var0.lastIndexOf(63);
         var2 = var0;
         if (var1 > 0) {
            var2 = var0.substring(0, var1);
         }

         var1 = var2.lastIndexOf(47);
         var0 = var2;
         if (var1 >= 0) {
            var0 = var2.substring(var1 + 1);
         }

         if (!var0.isEmpty()) {
            var1 = var0.lastIndexOf(46);
            if (var1 >= 0) {
               return var0.substring(var1 + 1);
            }
         }
      }

      return "";
   }

   public static String getMimeTypeFromExtension(String var0) {
      return MimeTypeMap.getSingleton().getMimeTypeFromExtension(var0);
   }

   public static String getMimeTypeFromUrl(String var0) {
      return MimeTypeMap.getSingleton().getMimeTypeFromExtension(getFileExtensionFromUrl(var0));
   }
}
