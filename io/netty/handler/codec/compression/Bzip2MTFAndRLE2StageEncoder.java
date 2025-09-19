package io.netty.handler.codec.compression;

final class Bzip2MTFAndRLE2StageEncoder {
   private int alphabetSize;
   private final int[] bwtBlock;
   private final int bwtLength;
   private final boolean[] bwtValuesPresent;
   private final char[] mtfBlock;
   private int mtfLength;
   private final int[] mtfSymbolFrequencies = new int[258];

   Bzip2MTFAndRLE2StageEncoder(int[] var1, int var2, boolean[] var3) {
      this.bwtBlock = var1;
      this.bwtLength = var2;
      this.bwtValuesPresent = var3;
      this.mtfBlock = new char[var2 + 1];
   }

   void encode() {
      int var11 = this.bwtLength;
      boolean[] var13 = this.bwtValuesPresent;
      int[] var16 = this.bwtBlock;
      char[] var17 = this.mtfBlock;
      int[] var14 = this.mtfSymbolFrequencies;
      byte[] var15 = new byte[256];
      Bzip2MoveToFrontTable var18 = new Bzip2MoveToFrontTable();
      int var3 = 0;

      int var1;
      int var2;
      for(var2 = 0; var3 < 256; var2 = var1) {
         var1 = var2;
         if (var13[var3]) {
            var15[var3] = (byte)var2;
            var1 = var2 + 1;
         }

         ++var3;
      }

      int var10 = var2 + 1;
      int var8 = 0;
      int var5 = 0;
      var1 = 0;
      var2 = 0;

      int var4;
      int var6;
      int var7;
      int var10002;
      for(var3 = 0; var8 < var11; var5 = var4) {
         int var12 = var18.valueToFront(var15[var16[var8] & 255]);
         if (var12 == 0) {
            var4 = var5 + 1;
         } else {
            var4 = var5;
            int var9 = var1;
            var6 = var2;
            var7 = var3;
            if (var5 > 0) {
               --var5;
               var4 = var3;
               var6 = var2;
               var2 = var1;
               var3 = var5;

               while(true) {
                  if ((var3 & 1) == 0) {
                     var5 = var2 + 1;
                     var17[var2] = 0;
                     ++var6;
                     var1 = var4;
                     var2 = var5;
                  } else {
                     var1 = var2 + 1;
                     var17[var2] = 1;
                     ++var4;
                     var2 = var1;
                     var1 = var4;
                  }

                  if (var3 <= 1) {
                     var4 = 0;
                     var9 = var2;
                     var7 = var1;
                     break;
                  }

                  var3 = var3 - 2 >>> 1;
                  var4 = var1;
               }
            }

            var1 = var12 + 1;
            var17[var9] = (char)var1;
            var10002 = var14[var1]++;
            var1 = var9 + 1;
            var3 = var7;
            var2 = var6;
         }

         ++var8;
      }

      var4 = var1;
      var6 = var2;
      var7 = var3;
      if (var5 > 0) {
         var4 = var5 - 1;
         var5 = var3;
         var3 = var1;

         while(true) {
            if ((var4 & 1) == 0) {
               var1 = var3 + 1;
               var17[var3] = 0;
               ++var2;
               var3 = var1;
               var1 = var5;
            } else {
               var6 = var3 + 1;
               var17[var3] = 1;
               var1 = var5 + 1;
               var3 = var6;
            }

            if (var4 <= 1) {
               var4 = var3;
               var6 = var2;
               var7 = var1;
               break;
            }

            var4 = var4 - 2 >>> 1;
            var5 = var1;
         }
      }

      var17[var4] = (char)var10;
      var10002 = var14[var10]++;
      var14[0] += var6;
      var14[1] += var7;
      this.mtfLength = var4 + 1;
      this.alphabetSize = var10 + 1;
   }

   int mtfAlphabetSize() {
      return this.alphabetSize;
   }

   char[] mtfBlock() {
      return this.mtfBlock;
   }

   int mtfLength() {
      return this.mtfLength;
   }

   int[] mtfSymbolFrequencies() {
      return this.mtfSymbolFrequencies;
   }
}
