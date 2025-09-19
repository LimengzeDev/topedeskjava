package com.google.zxing.qrcode.decoder;

final class FormatInformation {
   private static final int[][] FORMAT_INFO_DECODE_LOOKUP;
   private static final int FORMAT_INFO_MASK_QR = 21522;
   private final byte dataMask;
   private final ErrorCorrectionLevel errorCorrectionLevel;

   static {
      int[] var8 = new int[]{21522, 0};
      int[] var13 = new int[]{20773, 1};
      int[] var21 = new int[]{23371, 3};
      int[] var0 = new int[]{16590, 5};
      int[] var16 = new int[]{30660, 8};
      int[] var14 = new int[]{32170, 10};
      int[] var10 = new int[]{26159, 12};
      int[] var11 = new int[]{25368, 13};
      int[] var3 = new int[]{27713, 14};
      int[] var2 = new int[]{5769, 16};
      int[] var5 = new int[]{5054, 17};
      int[] var9 = new int[]{7399, 18};
      int[] var1 = new int[]{1890, 20};
      int[] var4 = new int[]{3340, 22};
      int[] var7 = new int[]{2107, 23};
      int[] var12 = new int[]{13663, 24};
      int[] var19 = new int[]{12392, 25};
      int[] var18 = new int[]{16177, 26};
      int[] var20 = new int[]{14854, 27};
      int[] var6 = new int[]{9396, 28};
      int[] var22 = new int[]{8579, 29};
      int[] var15 = new int[]{11994, 30};
      int[] var17 = new int[]{11245, 31};
      FORMAT_INFO_DECODE_LOOKUP = new int[][]{var8, var13, {24188, 2}, var21, {17913, 4}, var0, {20375, 6}, {19104, 7}, var16, {29427, 9}, var14, {30877, 11}, var10, var11, var3, {26998, 15}, var2, var5, var9, {6608, 19}, var1, {597, 21}, var4, var7, var12, var19, var18, var20, var6, var22, var15, var17};
   }

   private FormatInformation(int var1) {
      this.errorCorrectionLevel = ErrorCorrectionLevel.forBits(var1 >> 3 & 3);
      this.dataMask = (byte)(var1 & 7);
   }

   static FormatInformation decodeFormatInformation(int var0, int var1) {
      FormatInformation var2 = doDecodeFormatInformation(var0, var1);
      return var2 != null ? var2 : doDecodeFormatInformation(var0 ^ 21522, var1 ^ 21522);
   }

   private static FormatInformation doDecodeFormatInformation(int var0, int var1) {
      int[][] var10 = FORMAT_INFO_DECODE_LOOKUP;
      int var8 = var10.length;
      int var5 = Integer.MAX_VALUE;
      int var6 = 0;

      int var2;
      for(var2 = 0; var6 < var8; ++var6) {
         int[] var11 = var10[var6];
         int var9 = var11[0];
         if (var9 == var0 || var9 == var1) {
            return new FormatInformation(var11[1]);
         }

         int var7 = numBitsDiffering(var0, var9);
         int var3 = var5;
         int var4 = var2;
         if (var7 < var5) {
            var4 = var11[1];
            var3 = var7;
         }

         var5 = var3;
         var2 = var4;
         if (var0 != var1) {
            var7 = numBitsDiffering(var1, var9);
            var5 = var3;
            var2 = var4;
            if (var7 < var3) {
               var2 = var11[1];
               var5 = var7;
            }
         }
      }

      if (var5 <= 3) {
         return new FormatInformation(var2);
      } else {
         return null;
      }
   }

   static int numBitsDiffering(int var0, int var1) {
      return Integer.bitCount(var0 ^ var1);
   }

   public boolean equals(Object var1) {
      if (!(var1 instanceof FormatInformation)) {
         return false;
      } else {
         FormatInformation var2 = (FormatInformation)var1;
         return this.errorCorrectionLevel == var2.errorCorrectionLevel && this.dataMask == var2.dataMask;
      }
   }

   byte getDataMask() {
      return this.dataMask;
   }

   ErrorCorrectionLevel getErrorCorrectionLevel() {
      return this.errorCorrectionLevel;
   }

   public int hashCode() {
      return this.errorCorrectionLevel.ordinal() << 3 | this.dataMask;
   }
}
