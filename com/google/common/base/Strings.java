package com.google.common.base;

import java.util.logging.Level;
import java.util.logging.Logger;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;

public final class Strings {
   private Strings() {
   }

   public static String commonPrefix(CharSequence var0, CharSequence var1) {
      Preconditions.checkNotNull(var0);
      Preconditions.checkNotNull(var1);
      int var3 = Math.min(var0.length(), var1.length());

      int var2;
      for(var2 = 0; var2 < var3 && var0.charAt(var2) == var1.charAt(var2); ++var2) {
      }

      int var4 = var2 - 1;
      if (!validSurrogatePairAt(var0, var4)) {
         var3 = var2;
         if (!validSurrogatePairAt(var1, var4)) {
            return var0.subSequence(0, var3).toString();
         }
      }

      var3 = var2 - 1;
      return var0.subSequence(0, var3).toString();
   }

   public static String commonSuffix(CharSequence var0, CharSequence var1) {
      Preconditions.checkNotNull(var0);
      Preconditions.checkNotNull(var1);
      int var3 = Math.min(var0.length(), var1.length());

      int var2;
      for(var2 = 0; var2 < var3 && var0.charAt(var0.length() - var2 - 1) == var1.charAt(var1.length() - var2 - 1); ++var2) {
      }

      if (!validSurrogatePairAt(var0, var0.length() - var2 - 1)) {
         var3 = var2;
         if (!validSurrogatePairAt(var1, var1.length() - var2 - 1)) {
            return var0.subSequence(var0.length() - var3, var0.length()).toString();
         }
      }

      var3 = var2 - 1;
      return var0.subSequence(var0.length() - var3, var0.length()).toString();
   }

   @NullableDecl
   public static String emptyToNull(@NullableDecl String var0) {
      return Platform.emptyToNull(var0);
   }

   public static boolean isNullOrEmpty(@NullableDecl String var0) {
      return Platform.stringIsNullOrEmpty(var0);
   }

   public static String lenientFormat(@NullableDecl String var0, @NullableDecl Object... var1) {
      String var5 = String.valueOf(var0);
      int var4 = 0;
      int var2;
      Object[] var6;
      if (var1 == null) {
         var6 = new Object[]{"(Object[])null"};
      } else {
         var2 = 0;

         while(true) {
            var6 = var1;
            if (var2 >= var1.length) {
               break;
            }

            var1[var2] = lenientToString(var1[var2]);
            ++var2;
         }
      }

      StringBuilder var7 = new StringBuilder(var5.length() + var6.length * 16);
      int var3 = 0;

      for(var2 = var4; var2 < var6.length; ++var2) {
         var4 = var5.indexOf("%s", var3);
         if (var4 == -1) {
            break;
         }

         var7.append(var5, var3, var4);
         var7.append(var6[var2]);
         var3 = var4 + 2;
      }

      var7.append(var5, var3, var5.length());
      if (var2 < var6.length) {
         var7.append(" [");
         var3 = var2 + 1;
         var7.append(var6[var2]);

         for(var2 = var3; var2 < var6.length; ++var2) {
            var7.append(", ");
            var7.append(var6[var2]);
         }

         var7.append(']');
      }

      return var7.toString();
   }

   private static String lenientToString(@NullableDecl Object var0) {
      try {
         String var1 = String.valueOf(var0);
         return var1;
      } catch (Exception var5) {
         StringBuilder var2 = new StringBuilder();
         var2.append(var0.getClass().getName());
         var2.append('@');
         var2.append(Integer.toHexString(System.identityHashCode(var0)));
         String var6 = var2.toString();
         Logger var7 = Logger.getLogger("com.google.common.base.Strings");
         Level var3 = Level.WARNING;
         StringBuilder var4 = new StringBuilder();
         var4.append("Exception during lenientFormat for ");
         var4.append(var6);
         var7.log(var3, var4.toString(), var5);
         var2 = new StringBuilder();
         var2.append("<");
         var2.append(var6);
         var2.append(" threw ");
         var2.append(var5.getClass().getName());
         var2.append(">");
         return var2.toString();
      }
   }

   public static String nullToEmpty(@NullableDecl String var0) {
      return Platform.nullToEmpty(var0);
   }

   public static String padEnd(String var0, int var1, char var2) {
      Preconditions.checkNotNull(var0);
      if (var0.length() >= var1) {
         return var0;
      } else {
         StringBuilder var4 = new StringBuilder(var1);
         var4.append(var0);

         for(int var3 = var0.length(); var3 < var1; ++var3) {
            var4.append(var2);
         }

         return var4.toString();
      }
   }

   public static String padStart(String var0, int var1, char var2) {
      Preconditions.checkNotNull(var0);
      if (var0.length() >= var1) {
         return var0;
      } else {
         StringBuilder var4 = new StringBuilder(var1);

         for(int var3 = var0.length(); var3 < var1; ++var3) {
            var4.append(var2);
         }

         var4.append(var0);
         return var4.toString();
      }
   }

   public static String repeat(String var0, int var1) {
      Preconditions.checkNotNull(var0);
      boolean var6 = true;
      if (var1 <= 1) {
         if (var1 < 0) {
            var6 = false;
         }

         Preconditions.checkArgument(var6, "invalid count: %s", var1);
         if (var1 == 0) {
            var0 = "";
         }

         return var0;
      } else {
         int var2 = var0.length();
         long var4 = (long)var2 * (long)var1;
         int var3 = (int)var4;
         if ((long)var3 != var4) {
            StringBuilder var8 = new StringBuilder();
            var8.append("Required array size too large: ");
            var8.append(var4);
            throw new ArrayIndexOutOfBoundsException(var8.toString());
         } else {
            char[] var7 = new char[var3];
            var0.getChars(0, var2, var7, 0);
            var1 = var2;

            while(true) {
               var2 = var3 - var1;
               if (var1 >= var2) {
                  System.arraycopy(var7, 0, var7, var1, var2);
                  return new String(var7);
               }

               System.arraycopy(var7, 0, var7, var1, var1);
               var1 <<= 1;
            }
         }
      }
   }

   static boolean validSurrogatePairAt(CharSequence var0, int var1) {
      boolean var2 = true;
      if (var1 < 0 || var1 > var0.length() - 2 || !Character.isHighSurrogate(var0.charAt(var1)) || !Character.isLowSurrogate(var0.charAt(var1 + 1))) {
         var2 = false;
      }

      return var2;
   }
}
