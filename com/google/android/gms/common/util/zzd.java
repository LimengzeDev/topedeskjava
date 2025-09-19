package com.google.android.gms.common.util;

import android.text.TextUtils;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public final class zzd {
   private static final Pattern zzhi = Pattern.compile("\\\\u[0-9a-fA-F]{4}");

   public static String unescape(String var0) {
      String var1 = var0;
      if (!TextUtils.isEmpty(var0)) {
         Matcher var3 = zzhi.matcher(var0);

         StringBuffer var2;
         StringBuffer var4;
         for(var2 = null; var3.find(); var2 = var4) {
            var4 = var2;
            if (var2 == null) {
               var4 = new StringBuffer();
            }

            var3.appendReplacement(var4, new String(Character.toChars(Integer.parseInt(var3.group().substring(2), 16))));
         }

         if (var2 == null) {
            return var0;
         }

         var3.appendTail(var2);
         var1 = var2.toString();
      }

      return var1;
   }
}
