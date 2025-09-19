package com.google.zxing.qrcode.decoder;

public enum ErrorCorrectionLevel {
   private static final ErrorCorrectionLevel[] $VALUES;
   private static final ErrorCorrectionLevel[] FOR_BITS;
   H,
   L,
   M,
   Q;

   private final int bits;

   static {
      ErrorCorrectionLevel var1 = new ErrorCorrectionLevel("L", 0, 1);
      L = var1;
      ErrorCorrectionLevel var2 = new ErrorCorrectionLevel("M", 1, 0);
      M = var2;
      ErrorCorrectionLevel var0 = new ErrorCorrectionLevel("Q", 2, 3);
      Q = var0;
      ErrorCorrectionLevel var3 = new ErrorCorrectionLevel("H", 3, 2);
      H = var3;
      $VALUES = new ErrorCorrectionLevel[]{var1, var2, var0, var3};
      FOR_BITS = new ErrorCorrectionLevel[]{var2, var1, var3, var0};
   }

   private ErrorCorrectionLevel(int var3) {
      this.bits = var3;
   }

   public static ErrorCorrectionLevel forBits(int var0) {
      if (var0 >= 0) {
         ErrorCorrectionLevel[] var1 = FOR_BITS;
         if (var0 < var1.length) {
            return var1[var0];
         }
      }

      throw new IllegalArgumentException();
   }

   public int getBits() {
      return this.bits;
   }
}
