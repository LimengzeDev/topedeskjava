package com.alibaba.android.arouter.utils;

import android.net.Uri;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

public class TextUtils {
   public static String formatStackTrace(StackTraceElement[] var0) {
      StringBuilder var3 = new StringBuilder();
      int var2 = var0.length;

      for(int var1 = 0; var1 < var2; ++var1) {
         StackTraceElement var4 = var0[var1];
         var3.append("    at ");
         var3.append(var4.toString());
         var3.append("\n");
      }

      return var3.toString();
   }

   public static String getLeft(String var0) {
      String var1 = var0;
      if (var0.contains("|")) {
         var1 = var0;
         if (!var0.endsWith("|")) {
            var1 = var0.substring(0, var0.indexOf("|"));
         }
      }

      return var1;
   }

   public static String getRight(String var0) {
      String var1 = var0;
      if (var0.contains("|")) {
         var1 = var0;
         if (!var0.startsWith("|")) {
            var1 = var0.substring(var0.indexOf("|") + 1);
         }
      }

      return var1;
   }

   public static boolean isEmpty(CharSequence var0) {
      boolean var1;
      if (var0 != null && var0.length() != 0) {
         var1 = false;
      } else {
         var1 = true;
      }

      return var1;
   }

   public static Map<String, String> splitQueryParameters(Uri var0) {
      String var7 = var0.getEncodedQuery();
      if (var7 == null) {
         return Collections.emptyMap();
      } else {
         LinkedHashMap var5 = new LinkedHashMap();
         int var2 = 0;

         int var1;
         do {
            int var3 = var7.indexOf(38, var2);
            var1 = var3;
            if (var3 == -1) {
               var1 = var7.length();
            }

            label30: {
               int var4 = var7.indexOf(61, var2);
               if (var4 <= var1) {
                  var3 = var4;
                  if (var4 != -1) {
                     break label30;
                  }
               }

               var3 = var1;
            }

            String var6 = var7.substring(var2, var3);
            if (!android.text.TextUtils.isEmpty(var6)) {
               String var8;
               if (var3 == var1) {
                  var8 = "";
               } else {
                  var8 = var7.substring(var3 + 1, var1);
               }

               var5.put(Uri.decode(var6), Uri.decode(var8));
            }

            ++var1;
            var2 = var1;
         } while(var1 < var7.length());

         return Collections.unmodifiableMap(var5);
      }
   }
}
