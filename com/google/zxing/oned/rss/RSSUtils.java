package com.google.zxing.oned.rss;

public final class RSSUtils {
   private RSSUtils() {
   }

   private static int combins(int var0, int var1) {
      int var3 = var0 - var1;
      int var2;
      if (var3 > var1) {
         var2 = var1;
      } else {
         var2 = var3;
         var3 = var1;
      }

      var1 = 1;
      int var5 = 1;
      int var4 = var0;
      var0 = var5;

      while(true) {
         var5 = var1;
         int var6 = var0;
         if (var4 <= var3) {
            while(var6 <= var2) {
               var5 /= var6;
               ++var6;
            }

            return var5;
         }

         var6 = var1 * var4;
         var1 = var6;
         var5 = var0;
         if (var0 <= var2) {
            var1 = var6 / var0;
            var5 = var0 + 1;
         }

         --var4;
         var0 = var5;
      }
   }

   public static int getRSSvalue(int[] var0, int var1, boolean var2) {
      int var5 = var0.length;
      int var4 = 0;

      int var3;
      for(var3 = 0; var4 < var5; ++var4) {
         var3 += var0[var4];
      }

      int var11 = var0.length;
      int var6 = 0;
      int var8 = 0;
      var4 = 0;
      int var7 = var3;

      while(true) {
         int var13 = var11 - 1;
         if (var6 >= var13) {
            return var8;
         }

         int var12 = 1 << var6;
         var3 = var4 | var12;

         int var9;
         for(var9 = 1; var9 < var0[var6]; var3 &= ~var12) {
            int var14 = var7 - var9;
            int var15 = var11 - var6;
            int var10 = var15 - 2;
            var5 = combins(var14 - 1, var10);
            var4 = var5;
            if (var2) {
               var4 = var5;
               if (var3 == 0) {
                  int var16 = var15 - 1;
                  var4 = var5;
                  if (var14 - var16 >= var16) {
                     var4 = var5 - combins(var14 - var15, var10);
                  }
               }
            }

            if (var15 - 1 <= 1) {
               var5 = var4;
               if (var14 > var1) {
                  var5 = var4 - 1;
               }
            } else {
               var5 = var14 - var10;

               for(var10 = 0; var5 > var1; --var5) {
                  var10 += combins(var14 - var5 - 1, var15 - 3);
               }

               var5 = var4 - var10 * (var13 - var6);
            }

            var8 += var5;
            ++var9;
         }

         var7 -= var9;
         ++var6;
         var4 = var3;
      }
   }
}
