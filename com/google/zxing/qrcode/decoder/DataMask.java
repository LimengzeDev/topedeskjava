package com.google.zxing.qrcode.decoder;

import com.google.zxing.common.BitMatrix;

enum DataMask {
   private static final DataMask[] $VALUES;
   DATA_MASK_000,
   DATA_MASK_001,
   DATA_MASK_010,
   DATA_MASK_011,
   DATA_MASK_100,
   DATA_MASK_101,
   DATA_MASK_110,
   DATA_MASK_111;

   static {
      DataMask var4 = new DataMask("DATA_MASK_000", 0) {
         boolean isMasked(int var1, int var2) {
            return (var1 + var2 & 1) == 0;
         }
      };
      DATA_MASK_000 = var4;
      DataMask var0 = new DataMask("DATA_MASK_001", 1) {
         boolean isMasked(int var1, int var2) {
            return (var1 & 1) == 0;
         }
      };
      DATA_MASK_001 = var0;
      DataMask var7 = new DataMask("DATA_MASK_010", 2) {
         boolean isMasked(int var1, int var2) {
            return var2 % 3 == 0;
         }
      };
      DATA_MASK_010 = var7;
      DataMask var6 = new DataMask("DATA_MASK_011", 3) {
         boolean isMasked(int var1, int var2) {
            return (var1 + var2) % 3 == 0;
         }
      };
      DATA_MASK_011 = var6;
      DataMask var2 = new DataMask("DATA_MASK_100", 4) {
         boolean isMasked(int var1, int var2) {
            return (var1 / 2 + var2 / 3 & 1) == 0;
         }
      };
      DATA_MASK_100 = var2;
      DataMask var5 = new DataMask("DATA_MASK_101", 5) {
         boolean isMasked(int var1, int var2) {
            return var1 * var2 % 6 == 0;
         }
      };
      DATA_MASK_101 = var5;
      DataMask var3 = new DataMask("DATA_MASK_110", 6) {
         boolean isMasked(int var1, int var2) {
            return var1 * var2 % 6 < 3;
         }
      };
      DATA_MASK_110 = var3;
      DataMask var1 = new DataMask("DATA_MASK_111", 7) {
         boolean isMasked(int var1, int var2) {
            return (var1 + var2 + var1 * var2 % 3 & 1) == 0;
         }
      };
      DATA_MASK_111 = var1;
      $VALUES = new DataMask[]{var4, var0, var7, var6, var2, var5, var3, var1};
   }

   private DataMask() {
   }

   // $FF: synthetic method
   DataMask(Object var3) {
      this();
   }

   abstract boolean isMasked(int var1, int var2);

   final void unmaskBitMatrix(BitMatrix var1, int var2) {
      for(int var3 = 0; var3 < var2; ++var3) {
         for(int var4 = 0; var4 < var2; ++var4) {
            if (this.isMasked(var3, var4)) {
               var1.flip(var4, var3);
            }
         }
      }

   }
}
