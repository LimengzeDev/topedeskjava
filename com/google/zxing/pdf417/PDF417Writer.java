package com.google.zxing.pdf417;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.EncodeHintType;
import com.google.zxing.Writer;
import com.google.zxing.WriterException;
import com.google.zxing.common.BitMatrix;
import com.google.zxing.pdf417.encoder.Compaction;
import com.google.zxing.pdf417.encoder.Dimensions;
import com.google.zxing.pdf417.encoder.PDF417;
import java.nio.charset.Charset;
import java.util.Map;

public final class PDF417Writer implements Writer {
   private static final int DEFAULT_ERROR_CORRECTION_LEVEL = 2;
   private static final int WHITE_SPACE = 30;

   private static BitMatrix bitMatrixFromBitArray(byte[][] var0, int var1) {
      int var2 = var0[0].length;
      int var3 = var1 * 2;
      BitMatrix var5 = new BitMatrix(var2 + var3, var0.length + var3);
      var5.clear();
      var2 = var5.getHeight() - var1 - 1;

      for(var3 = 0; var3 < var0.length; --var2) {
         byte[] var6 = var0[var3];

         for(int var4 = 0; var4 < var0[0].length; ++var4) {
            if (var6[var4] == 1) {
               var5.set(var4 + var1, var2);
            }
         }

         ++var3;
      }

      return var5;
   }

   private static BitMatrix bitMatrixFromEncoder(PDF417 var0, String var1, int var2, int var3, int var4, int var5) throws WriterException {
      var0.generateBarcodeLogic(var1, var2);
      byte[][] var8 = var0.getBarcodeMatrix().getScaledMatrix(1, 4);
      boolean var9;
      if (var4 > var3) {
         var9 = true;
      } else {
         var9 = false;
      }

      boolean var6;
      if (var8[0].length < var8.length) {
         var6 = true;
      } else {
         var6 = false;
      }

      if (var9 != var6) {
         var8 = rotateArray(var8);
         var9 = true;
      } else {
         var9 = false;
      }

      var3 /= var8[0].length;
      var4 /= var8.length;
      if (var3 >= var4) {
         var3 = var4;
      }

      if (var3 > 1) {
         var8 = var0.getBarcodeMatrix().getScaledMatrix(var3, var3 << 2);
         byte[][] var7 = var8;
         if (var9) {
            var7 = rotateArray(var8);
         }

         return bitMatrixFromBitArray(var7, var5);
      } else {
         return bitMatrixFromBitArray(var8, var5);
      }
   }

   private static byte[][] rotateArray(byte[][] var0) {
      byte[][] var4 = new byte[var0[0].length][var0.length];

      for(int var1 = 0; var1 < var0.length; ++var1) {
         int var3 = var0.length;

         for(int var2 = 0; var2 < var0[0].length; ++var2) {
            var4[var2][var3 - var1 - 1] = var0[var1][var2];
         }
      }

      return var4;
   }

   public BitMatrix encode(String var1, BarcodeFormat var2, int var3, int var4) throws WriterException {
      return this.encode(var1, var2, var3, var4, (Map)null);
   }

   public BitMatrix encode(String var1, BarcodeFormat var2, int var3, int var4, Map<EncodeHintType, ?> var5) throws WriterException {
      if (var2 == BarcodeFormat.PDF_417) {
         PDF417 var9 = new PDF417();
         int var6 = 30;
         int var7 = 2;
         if (var5 != null) {
            if (var5.containsKey(EncodeHintType.PDF417_COMPACT)) {
               var9.setCompact(Boolean.valueOf(var5.get(EncodeHintType.PDF417_COMPACT).toString()));
            }

            if (var5.containsKey(EncodeHintType.PDF417_COMPACTION)) {
               var9.setCompaction(Compaction.valueOf(var5.get(EncodeHintType.PDF417_COMPACTION).toString()));
            }

            if (var5.containsKey(EncodeHintType.PDF417_DIMENSIONS)) {
               Dimensions var8 = (Dimensions)var5.get(EncodeHintType.PDF417_DIMENSIONS);
               var9.setDimensions(var8.getMaxCols(), var8.getMinCols(), var8.getMaxRows(), var8.getMinRows());
            }

            if (var5.containsKey(EncodeHintType.MARGIN)) {
               var6 = Integer.parseInt(var5.get(EncodeHintType.MARGIN).toString());
            }

            if (var5.containsKey(EncodeHintType.ERROR_CORRECTION)) {
               var7 = Integer.parseInt(var5.get(EncodeHintType.ERROR_CORRECTION).toString());
            }

            if (var5.containsKey(EncodeHintType.CHARACTER_SET)) {
               var9.setEncoding(Charset.forName(var5.get(EncodeHintType.CHARACTER_SET).toString()));
            }
         } else {
            var7 = 2;
            var6 = 30;
         }

         return bitMatrixFromEncoder(var9, var1, var7, var3, var4, var6);
      } else {
         throw new IllegalArgumentException("Can only encode PDF_417, but got ".concat(String.valueOf(var2)));
      }
   }
}
