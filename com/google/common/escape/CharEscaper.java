package com.google.common.escape;

import com.google.common.base.Preconditions;

public abstract class CharEscaper extends Escaper {
   private static final int DEST_PAD_MULTIPLIER = 2;

   protected CharEscaper() {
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
      int var3 = var1.length();

      for(int var2 = 0; var2 < var3; ++var2) {
         if (this.escape(var1.charAt(var2)) != null) {
            return this.escapeSlow(var1, var2);
         }
      }

      return var1;
   }

   protected abstract char[] escape(char var1);

   protected final String escapeSlow(String var1, int var2) {
      int var8 = var1.length();
      char[] var12 = Platform.charBufferFromThreadLocal();
      int var4 = var12.length;
      int var6 = 0;
      int var3 = 0;
      int var5 = var2;

      char[] var13;
      for(var2 = var3; var5 < var8; var4 = var3) {
         char[] var14 = this.escape(var1.charAt(var5));
         if (var14 == null) {
            var3 = var4;
         } else {
            int var9 = var14.length;
            int var10 = var5 - var6;
            int var7 = var2 + var10;
            int var11 = var7 + var9;
            var13 = var12;
            var3 = var4;
            if (var4 < var11) {
               var3 = (var8 - var5) * 2 + var11;
               var13 = growBuffer(var12, var2, var3);
            }

            var4 = var2;
            if (var10 > 0) {
               var1.getChars(var6, var5, var13, var2);
               var4 = var7;
            }

            var2 = var4;
            if (var9 > 0) {
               System.arraycopy(var14, 0, var13, var4, var9);
               var2 = var4 + var9;
            }

            var6 = var5 + 1;
            var12 = var13;
         }

         ++var5;
      }

      var5 = var8 - var6;
      var13 = var12;
      var3 = var2;
      if (var5 > 0) {
         var3 = var5 + var2;
         var13 = var12;
         if (var4 < var3) {
            var13 = growBuffer(var12, var2, var3);
         }

         var1.getChars(var6, var8, var13, var2);
      }

      return new String(var13, 0, var3);
   }
}
