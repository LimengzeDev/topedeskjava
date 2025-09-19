package io.netty.handler.codec.compression;

final class Bzip2HuffmanAllocator {
   private Bzip2HuffmanAllocator() {
   }

   static void allocateHuffmanCodeLengths(int[] var0, int var1) {
      int var2 = var0.length;
      if (var2 != 1) {
         if (var2 != 2) {
            setExtendedParentPointers(var0);
            var2 = findNodesToRelocate(var0, var1);
            if (var0[0] % var0.length >= var2) {
               allocateNodeLengths(var0);
            } else {
               allocateNodeLengthsWithRelocation(var0, var2, var1 - (32 - Integer.numberOfLeadingZeros(var2 - 1)));
            }

            return;
         }

         var0[1] = 1;
      }

      var0[0] = 1;
   }

   private static void allocateNodeLengths(int[] var0) {
      int var1 = var0.length;
      int var3 = 2;
      int var4 = var1 - 2;
      int var2 = var0.length;
      var1 = 1;
      --var2;

      while(var3 > 0) {
         int var5 = first(var0, var4 - 1, 0);
         var4 -= var5;

         for(var3 -= var4; var3 > 0; --var2) {
            var0[var2] = var1;
            --var3;
         }

         var3 = var4 << 1;
         ++var1;
         var4 = var5;
      }

   }

   private static void allocateNodeLengthsWithRelocation(int[] var0, int var1, int var2) {
      int var4 = var0.length;
      int var3 = 2;
      int var5 = var4 - 2;
      int var9 = var0.length - 1;
      if (var2 != 1) {
         var3 = 1;
      }

      if (var2 == 1) {
         var4 = var1 - 2;
      } else {
         var4 = var1;
      }

      int var10 = var3 << 1;
      int var7 = var4;

      for(int var8 = var3; var10 > 0; var5 = var4) {
         if (var5 <= var1) {
            var3 = var5;
         } else {
            var3 = first(var0, var5 - 1, var1);
         }

         int var6 = 0;
         if (var8 >= var2) {
            var6 = Math.min(var7, 1 << var8 - var2);
            var4 = var3;
         } else {
            var4 = var3;
            if (var8 == var2 - 1) {
               var4 = var3;
               if (var0[var3] == var5) {
                  var4 = var3 + 1;
               }

               var6 = 1;
            }
         }

         var5 = var5 - var4 + var6;

         for(var3 = var10 - var5; var3 > 0; --var9) {
            var0[var9] = var8;
            --var3;
         }

         var7 -= var6;
         var10 = var5 << 1;
         ++var8;
      }

   }

   private static int findNodesToRelocate(int[] var0, int var1) {
      int var3 = var0.length - 2;

      for(int var2 = 1; var2 < var1 - 1 && var3 > 1; ++var2) {
         var3 = first(var0, var3 - 1, 0);
      }

      return var3;
   }

   private static int first(int[] var0, int var1, int var2) {
      int var5 = var0.length;
      int var3 = var0.length - 2;

      int var4;
      for(var4 = var1; var4 >= var2 && var0[var4] % var5 > var1; var4 -= var1 - var4 + 1) {
         var3 = var4;
      }

      var2 = Math.max(var2 - 1, var4);

      while(var3 > var2 + 1) {
         var4 = var2 + var3 >>> 1;
         if (var0[var4] % var5 > var1) {
            var3 = var4;
         } else {
            var2 = var4;
         }
      }

      return var3;
   }

   private static void setExtendedParentPointers(int[] var0) {
      int var5 = var0.length;
      int var2 = 0;
      int var1 = var0[0];
      int var3 = 1;
      var0[0] = var1 + var0[1];

      for(var1 = 2; var3 < var5 - 1; ++var3) {
         int var4;
         if (var1 < var5 && var0[var2] >= var0[var1]) {
            var4 = var0[var1];
            ++var1;
         } else {
            var4 = var0[var2];
            var0[var2] = var3;
            ++var2;
         }

         if (var1 >= var5 || var2 < var3 && var0[var2] < var0[var1]) {
            var4 += var0[var2];
            var0[var2] = var3 + var5;
            ++var2;
         } else {
            var4 += var0[var1];
            ++var1;
         }

         var0[var3] = var4;
      }

   }
}
