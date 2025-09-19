package com.google.zxing.oned;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.NotFoundException;
import com.google.zxing.Result;
import com.google.zxing.ResultMetadataType;
import com.google.zxing.ResultPoint;
import com.google.zxing.common.BitArray;
import java.util.EnumMap;
import java.util.Map;

final class UPCEANExtension2Support {
   private final int[] decodeMiddleCounters = new int[4];
   private final StringBuilder decodeRowStringBuffer = new StringBuilder();

   private int decodeMiddle(BitArray var1, int[] var2, StringBuilder var3) throws NotFoundException {
      int[] var11 = this.decodeMiddleCounters;
      var11[0] = 0;
      var11[1] = 0;
      var11[2] = 0;
      var11[3] = 0;
      int var9 = var1.getSize();
      int var4 = var2[1];
      int var6 = 0;

      int var5;
      int var7;
      for(var7 = 0; var6 < 2 && var4 < var9; var4 = var5) {
         int var10 = UPCEANReader.decodeDigit(var1, var11, var4, UPCEANReader.L_AND_G_PATTERNS);
         var3.append((char)(var10 % 10 + 48));
         int var8 = var11.length;

         for(var5 = 0; var5 < var8; ++var5) {
            var4 += var11[var5];
         }

         var8 = var7;
         if (var10 >= 10) {
            var8 = var7 | 1 << 1 - var6;
         }

         var5 = var4;
         if (var6 != 1) {
            var5 = var1.getNextUnset(var1.getNextSet(var4));
         }

         ++var6;
         var7 = var8;
      }

      if (var3.length() == 2) {
         if (Integer.parseInt(var3.toString()) % 4 == var7) {
            return var4;
         } else {
            throw NotFoundException.getNotFoundInstance();
         }
      } else {
         throw NotFoundException.getNotFoundInstance();
      }
   }

   private static Map<ResultMetadataType, Object> parseExtensionString(String var0) {
      if (var0.length() != 2) {
         return null;
      } else {
         EnumMap var1 = new EnumMap(ResultMetadataType.class);
         var1.put(ResultMetadataType.ISSUE_NUMBER, Integer.valueOf(var0));
         return var1;
      }
   }

   Result decodeRow(int var1, BitArray var2, int[] var3) throws NotFoundException {
      StringBuilder var7 = this.decodeRowStringBuffer;
      var7.setLength(0);
      int var6 = this.decodeMiddle(var2, var3, var7);
      String var13 = var7.toString();
      Map var10 = parseExtensionString(var13);
      float var5 = (float)(var3[0] + var3[1]) / 2.0F;
      float var4 = (float)var1;
      ResultPoint var9 = new ResultPoint(var5, var4);
      ResultPoint var8 = new ResultPoint((float)var6, var4);
      BarcodeFormat var11 = BarcodeFormat.UPC_EAN_EXTENSION;
      Result var12 = new Result(var13, (byte[])null, new ResultPoint[]{var9, var8}, var11);
      if (var10 != null) {
         var12.putAllMetadata(var10);
      }

      return var12;
   }
}
