package com.getkeepsafe.relinker;

final class TextUtils {
   private TextUtils() {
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
}
