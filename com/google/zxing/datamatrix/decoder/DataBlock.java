package com.google.zxing.datamatrix.decoder;

final class DataBlock {
   private final byte[] codewords;
   private final int numDataCodewords;

   private DataBlock(int var1, byte[] var2) {
      this.numDataCodewords = var1;
      this.codewords = var2;
   }

   static DataBlock[] getDataBlocks(byte[] var0, Version var1) {
      Version.ECBlocks var10 = var1.getECBlocks();
      Version.ECB[] var13 = var10.getECBlocks();
      int var4 = var13.length;
      int var2 = 0;

      int var3;
      for(var3 = 0; var2 < var4; ++var2) {
         var3 += var13[var2].getCount();
      }

      DataBlock[] var11 = new DataBlock[var3];
      int var5 = var13.length;
      var3 = 0;

      int var6;
      for(var2 = 0; var3 < var5; ++var3) {
         Version.ECB var12 = var13[var3];

         for(var4 = 0; var4 < var12.getCount(); ++var2) {
            var6 = var12.getDataCodewords();
            var11[var2] = new DataBlock(var6, new byte[var10.getECCodewords() + var6]);
            ++var4;
         }
      }

      int var7 = var11[0].codewords.length - var10.getECCodewords();
      int var8 = var7 - 1;
      var4 = 0;

      for(var3 = 0; var4 < var8; ++var4) {
         for(var5 = 0; var5 < var2; ++var3) {
            var11[var5].codewords[var4] = var0[var3];
            ++var5;
         }
      }

      boolean var14;
      if (var1.getVersionNumber() == 24) {
         var14 = true;
      } else {
         var14 = false;
      }

      if (var14) {
         var4 = 8;
      } else {
         var4 = var2;
      }

      for(var6 = 0; var6 < var4; ++var3) {
         var11[var6].codewords[var8] = var0[var3];
         ++var6;
      }

      int var9 = var11[0].codewords.length;
      var6 = var3;

      for(var3 = var7; var3 < var9; ++var3) {
         for(var4 = 0; var4 < var2; ++var6) {
            if (var14) {
               var7 = (var4 + 8) % var2;
            } else {
               var7 = var4;
            }

            if (var14 && var7 > 7) {
               var8 = var3 - 1;
            } else {
               var8 = var3;
            }

            var11[var7].codewords[var8] = var0[var6];
            ++var4;
         }
      }

      if (var6 == var0.length) {
         return var11;
      } else {
         throw new IllegalArgumentException();
      }
   }

   byte[] getCodewords() {
      return this.codewords;
   }

   int getNumDataCodewords() {
      return this.numDataCodewords;
   }
}
