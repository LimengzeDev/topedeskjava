package org.eclipse.paho.client.mqttv3.util;

public final class Strings {
   private static final int INDEX_NOT_FOUND = -1;

   private Strings() {
   }

   public static boolean containsAny(CharSequence var0, CharSequence var1) {
      return var1 == null ? false : containsAny(var0, toCharArray(var1));
   }

   public static boolean containsAny(CharSequence var0, char[] var1) {
      if (!isEmpty(var0) && !isEmpty(var1)) {
         int var6 = var0.length();
         int var5 = var1.length;

         for(int var3 = 0; var3 < var6; ++var3) {
            char var2 = var0.charAt(var3);

            for(int var4 = 0; var4 < var5; ++var4) {
               if (var1[var4] == var2) {
                  if (!Character.isHighSurrogate(var2)) {
                     return true;
                  }

                  if (var4 == var5 - 1) {
                     return true;
                  }

                  if (var3 < var6 - 1 && var1[var4 + 1] == var0.charAt(var3 + 1)) {
                     return true;
                  }
               }
            }
         }

         return false;
      } else {
         return false;
      }
   }

   public static int countMatches(CharSequence var0, CharSequence var1) {
      boolean var4 = isEmpty(var0);
      int var3 = 0;
      if (!var4 && !isEmpty(var1)) {
         int var2 = 0;

         while(true) {
            var3 = indexOf(var0, var1, var3);
            if (var3 == -1) {
               return var2;
            }

            ++var2;
            var3 += var1.length();
         }
      } else {
         return 0;
      }
   }

   public static boolean equalsAny(CharSequence var0, CharSequence[] var1) {
      boolean var3;
      if (var0 == null && var1 == null) {
         var3 = true;
      } else {
         var3 = false;
      }

      boolean var4 = var3;
      if (var1 != null) {
         for(int var2 = 0; var2 < var1.length; ++var2) {
            if (!var3 && !var1[var2].equals(var0)) {
               var3 = false;
            } else {
               var3 = true;
            }
         }

         var4 = var3;
      }

      return var4;
   }

   private static int indexOf(CharSequence var0, CharSequence var1, int var2) {
      return var0.toString().indexOf(var1.toString(), var2);
   }

   public static boolean isEmpty(CharSequence var0) {
      return var0 == null || var0.length() == 0;
   }

   private static boolean isEmpty(char[] var0) {
      return var0 == null || var0.length == 0;
   }

   private static char[] toCharArray(CharSequence var0) {
      if (var0 instanceof String) {
         return ((String)var0).toCharArray();
      } else {
         int var2 = var0.length();
         char[] var3 = new char[var0.length()];

         for(int var1 = 0; var1 < var2; ++var1) {
            var3[var1] = var0.charAt(var1);
         }

         return var3;
      }
   }
}
