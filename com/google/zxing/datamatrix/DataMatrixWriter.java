package com.google.zxing.datamatrix;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.Dimension;
import com.google.zxing.EncodeHintType;
import com.google.zxing.Writer;
import com.google.zxing.common.BitMatrix;
import com.google.zxing.datamatrix.encoder.DefaultPlacement;
import com.google.zxing.datamatrix.encoder.ErrorCorrection;
import com.google.zxing.datamatrix.encoder.HighLevelEncoder;
import com.google.zxing.datamatrix.encoder.SymbolInfo;
import com.google.zxing.datamatrix.encoder.SymbolShapeHint;
import com.google.zxing.qrcode.encoder.ByteMatrix;
import java.util.Map;

public final class DataMatrixWriter implements Writer {
   private static BitMatrix convertByteMatrixToBitMatrix(ByteMatrix var0, int var1, int var2) {
      int var7 = var0.getWidth();
      int var8 = var0.getHeight();
      int var4 = Math.max(var1, var7);
      int var3 = Math.max(var2, var8);
      int var6 = Math.min(var4 / var7, var3 / var8);
      var4 = (var4 - var7 * var6) / 2;
      var3 = (var3 - var8 * var6) / 2;
      BitMatrix var9;
      if (var2 >= var8 && var1 >= var7) {
         var9 = new BitMatrix(var1, var2);
         var1 = var4;
         var2 = var3;
      } else {
         var9 = new BitMatrix(var7, var8);
         var1 = 0;
         var2 = 0;
      }

      var9.clear();

      for(var3 = 0; var3 < var8; var2 += var6) {
         int var5 = var1;

         for(var4 = 0; var4 < var7; var5 += var6) {
            if (var0.get(var4, var3) == 1) {
               var9.setRegion(var5, var2, var6, var6);
            }

            ++var4;
         }

         ++var3;
      }

      return var9;
   }

   private static BitMatrix encodeLowLevel(DefaultPlacement var0, SymbolInfo var1, int var2, int var3) {
      int var10 = var1.getSymbolDataWidth();
      int var9 = var1.getSymbolDataHeight();
      ByteMatrix var12 = new ByteMatrix(var1.getSymbolWidth(), var1.getSymbolHeight());
      int var5 = 0;

      for(int var4 = 0; var5 < var9; ++var5) {
         int var6 = var4;
         int var7;
         boolean var11;
         if (var5 % var1.matrixHeight == 0) {
            var7 = 0;

            for(var6 = 0; var7 < var1.getSymbolWidth(); ++var7) {
               if (var7 % 2 == 0) {
                  var11 = true;
               } else {
                  var11 = false;
               }

               var12.set(var6, var4, var11);
               ++var6;
            }

            var6 = var4 + 1;
         }

         var7 = 0;

         for(var4 = 0; var7 < var10; ++var7) {
            int var8 = var4;
            if (var7 % var1.matrixWidth == 0) {
               var12.set(var4, var6, true);
               var8 = var4 + 1;
            }

            var12.set(var8, var6, var0.getBit(var7, var5));
            ++var8;
            var4 = var8;
            if (var7 % var1.matrixWidth == var1.matrixWidth - 1) {
               if (var5 % 2 == 0) {
                  var11 = true;
               } else {
                  var11 = false;
               }

               var12.set(var8, var6, var11);
               var4 = var8 + 1;
            }
         }

         var7 = var6 + 1;
         var4 = var7;
         if (var5 % var1.matrixHeight == var1.matrixHeight - 1) {
            var4 = 0;

            for(var6 = 0; var4 < var1.getSymbolWidth(); ++var4) {
               var12.set(var6, var7, true);
               ++var6;
            }

            var4 = var7 + 1;
         }
      }

      return convertByteMatrixToBitMatrix(var12, var2, var3);
   }

   public BitMatrix encode(String var1, BarcodeFormat var2, int var3, int var4) {
      return this.encode(var1, var2, var3, var4, (Map)null);
   }

   public BitMatrix encode(String var1, BarcodeFormat var2, int var3, int var4, Map<EncodeHintType, ?> var5) {
      if (!var1.isEmpty()) {
         if (var2 == BarcodeFormat.DATA_MATRIX) {
            if (var3 >= 0 && var4 >= 0) {
               SymbolShapeHint var9 = SymbolShapeHint.FORCE_NONE;
               Dimension var6 = null;
               Dimension var11;
               if (var5 != null) {
                  SymbolShapeHint var12 = (SymbolShapeHint)var5.get(EncodeHintType.DATA_MATRIX_SHAPE);
                  if (var12 != null) {
                     var9 = var12;
                  }

                  var6 = (Dimension)var5.get(EncodeHintType.MIN_SIZE);
                  if (var6 == null) {
                     var6 = null;
                  }

                  var11 = (Dimension)var5.get(EncodeHintType.MAX_SIZE);
                  if (var11 == null) {
                     var11 = null;
                  }
               } else {
                  var11 = null;
               }

               var1 = HighLevelEncoder.encodeHighLevel(var1, var9, var6, var11);
               SymbolInfo var10 = SymbolInfo.lookup(var1.length(), var9, var6, var11, true);
               DefaultPlacement var8 = new DefaultPlacement(ErrorCorrection.encodeECC200(var1, var10), var10.getSymbolDataWidth(), var10.getSymbolDataHeight());
               var8.place();
               return encodeLowLevel(var8, var10, var3, var4);
            } else {
               StringBuilder var7 = new StringBuilder("Requested dimensions can't be negative: ");
               var7.append(var3);
               var7.append('x');
               var7.append(var4);
               throw new IllegalArgumentException(var7.toString());
            }
         } else {
            throw new IllegalArgumentException("Can only encode DATA_MATRIX, but got ".concat(String.valueOf(var2)));
         }
      } else {
         throw new IllegalArgumentException("Found empty contents");
      }
   }
}
