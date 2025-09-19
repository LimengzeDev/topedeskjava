package com.alibaba.sdk.android.oss.common.utils;

import java.util.zip.Checksum;

public class CRC64 implements Checksum {
   private static final int GF2_DIM = 64;
   private static final long POLY = -3932672073523589310L;
   private static final long[][] table = new long[8][256];
   private long value = 0L;

   static {
      int var0;
      int var1;
      long var2;
      for(var0 = 0; var0 < 256; ++var0) {
         var2 = (long)var0;

         for(var1 = 0; var1 < 8; ++var1) {
            if ((var2 & 1L) == 1L) {
               var2 = var2 >>> 1 ^ -3932672073523589310L;
            } else {
               var2 >>>= 1;
            }
         }

         table[0][var0] = var2;
      }

      for(var0 = 0; var0 < 256; ++var0) {
         var2 = table[0][var0];

         for(var1 = 1; var1 < 8; ++var1) {
            long[][] var4 = table;
            var2 = var2 >>> 8 ^ var4[0][(int)(255L & var2)];
            var4[var1][var0] = var2;
         }
      }

   }

   public static long combine(long var0, long var2, long var4) {
      if (var4 == 0L) {
         return var0;
      } else {
         long[] var12 = new long[64];
         long[] var11 = new long[64];
         var11[0] = -3932672073523589310L;
         long var7 = 1L;

         for(int var6 = 1; var6 < 64; ++var6) {
            var11[var6] = var7;
            var7 <<= 1;
         }

         gf2MatrixSquare(var12, var11);
         gf2MatrixSquare(var11, var12);
         long var9 = var4;
         var7 = var0;

         do {
            gf2MatrixSquare(var12, var11);
            var4 = var7;
            if ((var9 & 1L) == 1L) {
               var4 = gf2MatrixTimes(var12, var7);
            }

            var7 = var9 >>> 1;
            if (var7 == 0L) {
               var0 = var4;
               break;
            }

            gf2MatrixSquare(var11, var12);
            var0 = var4;
            if ((var7 & 1L) == 1L) {
               var0 = gf2MatrixTimes(var11, var4);
            }

            var4 = var7 >>> 1;
            var7 = var0;
            var9 = var4;
         } while(var4 != 0L);

         return var0 ^ var2;
      }
   }

   private static void gf2MatrixSquare(long[] var0, long[] var1) {
      for(int var2 = 0; var2 < 64; ++var2) {
         var0[var2] = gf2MatrixTimes(var1, var1[var2]);
      }

   }

   private static long gf2MatrixTimes(long[] var0, long var1) {
      int var3 = 0;

      long var4;
      long var6;
      for(var4 = 0L; var1 != 0L; var4 = var6) {
         var6 = var4;
         if ((var1 & 1L) == 1L) {
            var6 = var4 ^ var0[var3];
         }

         var1 >>>= 1;
         ++var3;
      }

      return var4;
   }

   public long getValue() {
      return this.value;
   }

   public void reset() {
      this.value = 0L;
   }

   public void update(int var1) {
      this.update(new byte[]{(byte)(var1 & 255)}, 1);
   }

   public void update(byte[] var1, int var2) {
      this.update(var1, 0, var2);
   }

   public void update(byte[] var1, int var2, int var3) {
      this.value = ~this.value;
      int var4 = var2;
      var2 = var3;
      var3 = var4;

      while(true) {
         var4 = var3;
         int var5 = var2;
         long var6;
         long[] var10;
         if (var2 < 8) {
            while(var5 > 0) {
               var10 = table[0];
               var6 = this.value;
               this.value = var6 >>> 8 ^ var10[(int)(((long)var1[var4] ^ var6) & 255L)];
               ++var4;
               --var5;
            }

            this.value = ~this.value;
            return;
         }

         long[][] var11 = table;
         var10 = var11[7];
         long var8 = this.value;
         var6 = var10[(int)(var8 & 255L ^ (long)(var1[var3] & 255))];
         this.value = var11[6][(int)((long)(var1[var3 + 1] & 255) ^ var8 >>> 8 & 255L)] ^ var6 ^ var11[5][(int)(var8 >>> 16 & 255L ^ (long)(var1[var3 + 2] & 255))] ^ var11[4][(int)(var8 >>> 24 & 255L ^ (long)(var1[var3 + 3] & 255))] ^ var11[3][(int)(var8 >>> 32 & 255L ^ (long)(var1[var3 + 4] & 255))] ^ var11[2][(int)(var8 >>> 40 & 255L ^ (long)(var1[var3 + 5] & 255))] ^ var11[1][(int)(255L & var8 >>> 48 ^ (long)(var1[var3 + 6] & 255))] ^ var11[0][(int)(var8 >>> 56 ^ (long)(var1[var3 + 7] & 255))];
         var3 += 8;
         var2 -= 8;
      }
   }
}
