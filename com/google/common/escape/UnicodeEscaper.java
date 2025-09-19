package com.google.common.escape;

import com.google.common.base.Preconditions;

public abstract class UnicodeEscaper extends Escaper {
   private static final int DEST_PAD = 32;

   protected UnicodeEscaper() {
   }

   protected static int codePointAt(CharSequence var0, int var1, int var2) {
      Preconditions.checkNotNull(var0);
      if (var1 < var2) {
         int var5 = var1 + 1;
         char var3 = var0.charAt(var1);
         if (var3 >= '\ud800' && var3 <= '\udfff') {
            StringBuilder var6;
            if (var3 <= '\udbff') {
               if (var5 == var2) {
                  return -var3;
               } else {
                  char var4 = var0.charAt(var5);
                  if (Character.isLowSurrogate(var4)) {
                     return Character.toCodePoint(var3, var4);
                  } else {
                     var6 = new StringBuilder();
                     var6.append("Expected low surrogate but got char '");
                     var6.append(var4);
                     var6.append("' with value ");
                     var6.append(var4);
                     var6.append(" at index ");
                     var6.append(var5);
                     var6.append(" in '");
                     var6.append(var0);
                     var6.append("'");
                     throw new IllegalArgumentException(var6.toString());
                  }
               }
            } else {
               var6 = new StringBuilder();
               var6.append("Unexpected low surrogate character '");
               var6.append(var3);
               var6.append("' with value ");
               var6.append(var3);
               var6.append(" at index ");
               var6.append(var5 - 1);
               var6.append(" in '");
               var6.append(var0);
               var6.append("'");
               throw new IllegalArgumentException(var6.toString());
            }
         } else {
            return var3;
         }
      } else {
         throw new IndexOutOfBoundsException("Index exceeds specified range");
      }
   }

   private static char[] growBuffer(char[] var0, int var1, int var2) {
      if (var2 >= 0) {
         char[] var3 = new char[var2];
         if (var1 > 0) {
            System.arraycopy(var0, 0, var3, 0, var1);
         }

         return var3;
      } else {
         throw new AssertionError("Cannot increase internal buffer any further");
      }
   }

   public String escape(String var1) {
      Preconditions.checkNotNull(var1);
      int var2 = var1.length();
      int var3 = this.nextEscapeIndex(var1, 0, var2);
      if (var3 != var2) {
         var1 = this.escapeSlow(var1, var3);
      }

      return var1;
   }

   protected abstract char[] escape(int var1);

   protected final String escapeSlow(String var1, int var2) {
      int var8 = var1.length();
      char[] var10 = Platform.charBufferFromThreadLocal();
      int var4 = 0;
      int var3 = 0;
      int var5 = var2;

      char[] var11;
      for(var2 = var3; var5 < var8; var2 = var3) {
         var3 = codePointAt(var1, var5, var8);
         if (var3 < 0) {
            throw new IllegalArgumentException("Trailing high surrogate at end of input");
         }

         char[] var12 = this.escape(var3);
         byte var13;
         if (Character.isSupplementaryCodePoint(var3)) {
            var13 = 2;
         } else {
            var13 = 1;
         }

         int var7 = var13 + var5;
         var11 = var10;
         int var6 = var4;
         var3 = var2;
         if (var12 != null) {
            int var9 = var5 - var4;
            var6 = var2 + var9;
            var3 = var12.length + var6;
            var11 = var10;
            if (var10.length < var3) {
               var11 = growBuffer(var10, var2, var3 + (var8 - var5) + 32);
            }

            var3 = var2;
            if (var9 > 0) {
               var1.getChars(var4, var5, var11, var2);
               var3 = var6;
            }

            var2 = var3;
            if (var12.length > 0) {
               System.arraycopy(var12, 0, var11, var3, var12.length);
               var2 = var3 + var12.length;
            }

            var6 = var7;
            var3 = var2;
         }

         var5 = this.nextEscapeIndex(var1, var7, var8);
         var10 = var11;
         var4 = var6;
      }

      var5 = var8 - var4;
      var11 = var10;
      var3 = var2;
      if (var5 > 0) {
         var3 = var5 + var2;
         var11 = var10;
         if (var10.length < var3) {
            var11 = growBuffer(var10, var2, var3);
         }

         var1.getChars(var4, var8, var11, var2);
      }

      return new String(var11, 0, var3);
   }

   protected int nextEscapeIndex(CharSequence var1, int var2, int var3) {
      while(true) {
         if (var2 < var3) {
            int var4 = codePointAt(var1, var2, var3);
            if (var4 >= 0 && this.escape(var4) == null) {
               byte var5;
               if (Character.isSupplementaryCodePoint(var4)) {
                  var5 = 2;
               } else {
                  var5 = 1;
               }

               var2 += var5;
               continue;
            }
         }

         return var2;
      }
   }
}
