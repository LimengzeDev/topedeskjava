package com.google.zxing.oned;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.NotFoundException;
import com.google.zxing.common.BitArray;

public final class EAN8Reader extends UPCEANReader {
   private final int[] decodeMiddleCounters = new int[4];

   protected int decodeMiddle(BitArray var1, int[] var2, StringBuilder var3) throws NotFoundException {
      int[] var9 = this.decodeMiddleCounters;
      var9[0] = 0;
      var9[1] = 0;
      var9[2] = 0;
      var9[3] = 0;
      int var7 = var1.getSize();
      int var5 = var2[1];

      int var4;
      int var6;
      int var8;
      for(var4 = 0; var4 < 4 && var5 < var7; ++var4) {
         var3.append((char)(decodeDigit(var1, var9, var5, L_PATTERNS) + 48));
         var8 = var9.length;

         for(var6 = 0; var6 < var8; ++var6) {
            var5 += var9[var6];
         }
      }

      var5 = findGuardPattern(var1, var5, true, MIDDLE_PATTERN)[1];

      for(var4 = 0; var4 < 4 && var5 < var7; ++var4) {
         var3.append((char)(decodeDigit(var1, var9, var5, L_PATTERNS) + 48));
         var8 = var9.length;

         for(var6 = 0; var6 < var8; ++var6) {
            var5 += var9[var6];
         }
      }

      return var5;
   }

   BarcodeFormat getBarcodeFormat() {
      return BarcodeFormat.EAN_8;
   }
}
