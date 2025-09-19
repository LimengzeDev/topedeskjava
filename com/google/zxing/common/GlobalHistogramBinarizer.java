package com.google.zxing.common;

import com.google.zxing.Binarizer;
import com.google.zxing.LuminanceSource;
import com.google.zxing.NotFoundException;

public class GlobalHistogramBinarizer extends Binarizer {
   private static final byte[] EMPTY = new byte[0];
   private static final int LUMINANCE_BITS = 5;
   private static final int LUMINANCE_BUCKETS = 32;
   private static final int LUMINANCE_SHIFT = 3;
   private final int[] buckets;
   private byte[] luminances;

   public GlobalHistogramBinarizer(LuminanceSource var1) {
      super(var1);
      this.luminances = EMPTY;
      this.buckets = new int[32];
   }

   private static int estimateBlackPoint(int[] var0) throws NotFoundException {
      int var8 = var0.length;
      int var7 = 0;
      int var2 = 0;
      int var5 = 0;
      int var4 = 0;

      int var1;
      int var3;
      int var6;
      for(var1 = 0; var2 < var8; var4 = var6) {
         var3 = var5;
         if (var0[var2] > var5) {
            var3 = var0[var2];
            var1 = var2;
         }

         var6 = var4;
         if (var0[var2] > var4) {
            var6 = var0[var2];
         }

         ++var2;
         var5 = var3;
      }

      var2 = 0;
      var5 = 0;

      for(var3 = var7; var3 < var8; var5 = var6) {
         var6 = var3 - var1;
         var7 = var0[var3] * var6 * var6;
         var6 = var5;
         if (var7 > var5) {
            var2 = var3;
            var6 = var7;
         }

         ++var3;
      }

      if (var1 > var2) {
         var3 = var1;
      } else {
         var3 = var2;
         var2 = var1;
      }

      if (var3 - var2 > var8 / 16) {
         var1 = var3 - 1;
         var7 = var1;

         for(var5 = -1; var1 > var2; var5 = var6) {
            var6 = var1 - var2;
            var8 = var6 * var6 * (var3 - var1) * (var4 - var0[var1]);
            var6 = var5;
            if (var8 > var5) {
               var7 = var1;
               var6 = var8;
            }

            --var1;
         }

         return var7 << 3;
      } else {
         throw NotFoundException.getNotFoundInstance();
      }
   }

   private void initArrays(int var1) {
      if (this.luminances.length < var1) {
         this.luminances = new byte[var1];
      }

      for(var1 = 0; var1 < 32; ++var1) {
         this.buckets[var1] = 0;
      }

   }

   public Binarizer createBinarizer(LuminanceSource var1) {
      return new GlobalHistogramBinarizer(var1);
   }

   public BitMatrix getBlackMatrix() throws NotFoundException {
      LuminanceSource var9 = this.getLuminanceSource();
      int var4 = var9.getWidth();
      int var3 = var9.getHeight();
      BitMatrix var7 = new BitMatrix(var4, var3);
      this.initArrays(var4);
      int[] var8 = this.buckets;

      int var1;
      int var2;
      int var5;
      for(var1 = 1; var1 < 5; ++var1) {
         byte[] var10 = var9.getRow(var3 * var1 / 5, this.luminances);
         var5 = (var4 << 2) / 5;

         for(var2 = var4 / 5; var2 < var5; ++var2) {
            int var6 = (var10[var2] & 255) >> 3;
            int var10002 = var8[var6]++;
         }
      }

      var5 = estimateBlackPoint(var8);
      byte[] var11 = var9.getMatrix();

      for(var1 = 0; var1 < var3; ++var1) {
         for(var2 = 0; var2 < var4; ++var2) {
            if ((var11[var1 * var4 + var2] & 255) < var5) {
               var7.set(var2, var1);
            }
         }
      }

      return var7;
   }

   public BitArray getBlackRow(int var1, BitArray var2) throws NotFoundException {
      LuminanceSource var9 = this.getLuminanceSource();
      int var7 = var9.getWidth();
      if (var2 != null && var2.getSize() >= var7) {
         var2.clear();
      } else {
         var2 = new BitArray(var7);
      }

      this.initArrays(var7);
      byte[] var10 = var9.getRow(var1, this.luminances);
      int[] var13 = this.buckets;
      int var3 = 0;

      int var4;
      for(var1 = 0; var1 < var7; ++var1) {
         var4 = (var10[var1] & 255) >> 3;
         int var10002 = var13[var4]++;
      }

      int var8 = estimateBlackPoint(var13);
      if (var7 < 3) {
         for(var1 = var3; var1 < var7; ++var1) {
            if ((var10[var1] & 255) < var8) {
               var2.set(var1);
            }
         }
      } else {
         byte var12 = var10[0];
         byte var11 = var10[1];
         var3 = 1;
         var4 = var12 & 255;

         int var5;
         for(var1 = var11 & 255; var3 < var7 - 1; var1 = var5) {
            int var6 = var3 + 1;
            var5 = var10[var6] & 255;
            if (((var1 << 2) - var4 - var5) / 2 < var8) {
               var2.set(var3);
            }

            var4 = var1;
            var3 = var6;
         }
      }

      return var2;
   }
}
