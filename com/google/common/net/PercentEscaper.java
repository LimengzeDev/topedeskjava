package com.google.common.net;

import com.google.common.base.Preconditions;
import com.google.common.escape.UnicodeEscaper;

public final class PercentEscaper extends UnicodeEscaper {
   private static final char[] PLUS_SIGN = new char[]{'+'};
   private static final char[] UPPER_HEX_DIGITS = "0123456789ABCDEF".toCharArray();
   private final boolean plusForSpace;
   private final boolean[] safeOctets;

   public PercentEscaper(String var1, boolean var2) {
      Preconditions.checkNotNull(var1);
      if (!var1.matches(".*[0-9A-Za-z].*")) {
         StringBuilder var3 = new StringBuilder();
         var3.append(var1);
         var3.append("abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789");
         var1 = var3.toString();
         if (var2 && var1.contains(" ")) {
            throw new IllegalArgumentException("plusForSpace cannot be specified when space is a 'safe' character");
         } else {
            this.plusForSpace = var2;
            this.safeOctets = createSafeOctets(var1);
         }
      } else {
         throw new IllegalArgumentException("Alphanumeric characters are always 'safe' and should not be explicitly specified");
      }
   }

   private static boolean[] createSafeOctets(String var0) {
      char[] var5 = var0.toCharArray();
      int var4 = var5.length;
      byte var3 = 0;
      int var2 = -1;

      int var1;
      for(var1 = 0; var1 < var4; ++var1) {
         var2 = Math.max(var5[var1], var2);
      }

      boolean[] var6 = new boolean[var2 + 1];
      var2 = var5.length;

      for(var1 = var3; var1 < var2; ++var1) {
         var6[var5[var1]] = true;
      }

      return var6;
   }

   public String escape(String var1) {
      Preconditions.checkNotNull(var1);
      int var3 = var1.length();
      int var2 = 0;

      String var5;
      while(true) {
         var5 = var1;
         if (var2 >= var3) {
            break;
         }

         char var4 = var1.charAt(var2);
         boolean[] var6 = this.safeOctets;
         if (var4 >= var6.length || !var6[var4]) {
            var5 = this.escapeSlow(var1, var2);
            break;
         }

         ++var2;
      }

      return var5;
   }

   protected char[] escape(int var1) {
      boolean[] var8 = this.safeOctets;
      if (var1 < var8.length && var8[var1]) {
         return null;
      } else if (var1 == 32 && this.plusForSpace) {
         return PLUS_SIGN;
      } else {
         char var2;
         char[] var10;
         if (var1 <= 127) {
            var10 = UPPER_HEX_DIGITS;
            var2 = var10[var1 & 15];
            return new char[]{'%', var10[var1 >>> 4], var2};
         } else {
            char var3;
            char var4;
            if (var1 <= 2047) {
               var10 = UPPER_HEX_DIGITS;
               var3 = var10[var1 & 15];
               var1 >>>= 4;
               var4 = var10[var1 & 3 | 8];
               var1 >>>= 2;
               var2 = var10[var1 & 15];
               return new char[]{'%', var10[var1 >>> 4 | 12], var2, '%', var4, var3};
            } else {
               char var5;
               if (var1 <= 65535) {
                  var10 = UPPER_HEX_DIGITS;
                  var3 = var10[var1 & 15];
                  var1 >>>= 4;
                  var2 = var10[var1 & 3 | 8];
                  var1 >>>= 2;
                  var5 = var10[var1 & 15];
                  var1 >>>= 4;
                  var4 = var10[var1 & 3 | 8];
                  return new char[]{'%', 'E', var10[var1 >>> 2], '%', var4, var5, '%', var2, var3};
               } else if (var1 <= 1114111) {
                  var10 = UPPER_HEX_DIGITS;
                  var2 = var10[var1 & 15];
                  var1 >>>= 4;
                  var4 = var10[var1 & 3 | 8];
                  var1 >>>= 2;
                  var3 = var10[var1 & 15];
                  var1 >>>= 4;
                  char var7 = var10[var1 & 3 | 8];
                  var1 >>>= 2;
                  var5 = var10[var1 & 15];
                  var1 >>>= 4;
                  char var6 = var10[var1 & 3 | 8];
                  return new char[]{'%', 'F', var10[var1 >>> 2 & 7], '%', var6, var5, '%', var7, var3, '%', var4, var2};
               } else {
                  StringBuilder var9 = new StringBuilder();
                  var9.append("Invalid unicode character value ");
                  var9.append(var1);
                  throw new IllegalArgumentException(var9.toString());
               }
            }
         }
      }
   }

   protected int nextEscapeIndex(CharSequence var1, int var2, int var3) {
      Preconditions.checkNotNull(var1);

      while(var2 < var3) {
         char var4 = var1.charAt(var2);
         boolean[] var5 = this.safeOctets;
         if (var4 >= var5.length || !var5[var4]) {
            break;
         }

         ++var2;
      }

      return var2;
   }
}
