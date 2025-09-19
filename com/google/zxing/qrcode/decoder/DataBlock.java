package com.google.zxing.qrcode.decoder;

final class DataBlock {
   private final byte[] codewords;
   private final int numDataCodewords;

   private DataBlock(int var1, byte[] var2) {
      this.numDataCodewords = var1;
      this.codewords = var2;
   }

   static DataBlock[] getDataBlocks(byte[] var0, Version var1, ErrorCorrectionLevel var2) {
      if (var0.length != var1.getTotalCodewords()) {
         throw new IllegalArgumentException();
      } else {
         Version.ECBlocks var12 = var1.getECBlocksForLevel(var2);
         Version.ECB[] var11 = var12.getECBlocks();
         int var5 = var11.length;
         int var4 = 0;

         int var3;
         for(var3 = 0; var4 < var5; ++var4) {
            var3 += var11[var4].getCount();
         }

         DataBlock[] var13 = new DataBlock[var3];
         int var7 = var11.length;
         var4 = 0;

         int var6;
         int var8;
         for(var5 = 0; var4 < var7; ++var4) {
            Version.ECB var10 = var11[var4];

            for(var6 = 0; var6 < var10.getCount(); ++var5) {
               var8 = var10.getDataCodewords();
               var13[var5] = new DataBlock(var8, new byte[var12.getECCodewordsPerBlock() + var8]);
               ++var6;
            }
         }

         var4 = var13[0].codewords.length;
         --var3;

         while(var3 >= 0 && var13[var3].codewords.length != var4) {
            --var3;
         }

         var8 = var3 + 1;
         var7 = var4 - var12.getECCodewordsPerBlock();
         var4 = 0;

         for(var3 = 0; var4 < var7; ++var4) {
            for(var6 = 0; var6 < var5; ++var3) {
               var13[var6].codewords[var4] = var0[var3];
               ++var6;
            }
         }

         var6 = var8;

         for(var4 = var3; var6 < var5; ++var4) {
            var13[var6].codewords[var7] = var0[var4];
            ++var6;
         }

         int var9 = var13[0].codewords.length;

         for(var3 = var7; var3 < var9; ++var3) {
            for(var6 = 0; var6 < var5; ++var4) {
               if (var6 < var8) {
                  var7 = var3;
               } else {
                  var7 = var3 + 1;
               }

               var13[var6].codewords[var7] = var0[var4];
               ++var6;
            }
         }

         return var13;
      }
   }

   byte[] getCodewords() {
      return this.codewords;
   }

   int getNumDataCodewords() {
      return this.numDataCodewords;
   }
}
