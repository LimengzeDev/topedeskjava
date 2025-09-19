package com.google.zxing.oned;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.FormatException;
import com.google.zxing.NotFoundException;
import com.google.zxing.common.BitArray;

public final class UPCEReader extends UPCEANReader {
   private static final int[] MIDDLE_END_PATTERN = new int[]{1, 1, 1, 1, 1, 1};
   static final int[][] NUMSYS_AND_CHECK_DIGIT_PATTERNS = new int[][]{{56, 52, 50, 49, 44, 38, 35, 42, 41, 37}, {7, 11, 13, 14, 19, 25, 28, 21, 22, 26}};
   private final int[] decodeMiddleCounters = new int[4];

   public static String convertUPCEtoUPCA(String var0) {
      char[] var2 = new char[6];
      var0.getChars(1, 7, var2, 0);
      StringBuilder var3 = new StringBuilder(12);
      var3.append(var0.charAt(0));
      char var1 = var2[5];
      switch (var1) {
         case '0':
         case '1':
         case '2':
            var3.append(var2, 0, 2);
            var3.append(var1);
            var3.append("0000");
            var3.append(var2, 2, 3);
            break;
         case '3':
            var3.append(var2, 0, 3);
            var3.append("00000");
            var3.append(var2, 3, 2);
            break;
         case '4':
            var3.append(var2, 0, 4);
            var3.append("00000");
            var3.append(var2[4]);
            break;
         default:
            var3.append(var2, 0, 5);
            var3.append("0000");
            var3.append(var1);
      }

      if (var0.length() >= 8) {
         var3.append(var0.charAt(7));
      }

      return var3.toString();
   }

   private static void determineNumSysAndCheckDigit(StringBuilder var0, int var1) throws NotFoundException {
      for(int var2 = 0; var2 <= 1; ++var2) {
         for(int var3 = 0; var3 < 10; ++var3) {
            if (var1 == NUMSYS_AND_CHECK_DIGIT_PATTERNS[var2][var3]) {
               var0.insert(0, (char)(var2 + 48));
               var0.append((char)(var3 + 48));
               return;
            }
         }
      }

      throw NotFoundException.getNotFoundInstance();
   }

   protected boolean checkChecksum(String var1) throws FormatException {
      return super.checkChecksum(convertUPCEtoUPCA(var1));
   }

   protected int[] decodeEnd(BitArray var1, int var2) throws NotFoundException {
      return findGuardPattern(var1, var2, true, MIDDLE_END_PATTERN);
   }

   protected int decodeMiddle(BitArray var1, int[] var2, StringBuilder var3) throws NotFoundException {
      int[] var11 = this.decodeMiddleCounters;
      var11[0] = 0;
      var11[1] = 0;
      var11[2] = 0;
      var11[3] = 0;
      int var8 = var1.getSize();
      int var6 = var2[1];
      int var5 = 0;

      int var4;
      int var7;
      for(var4 = 0; var5 < 6 && var6 < var8; var4 = var7) {
         int var9 = decodeDigit(var1, var11, var6, L_AND_G_PATTERNS);
         var3.append((char)(var9 % 10 + 48));
         int var10 = var11.length;

         for(var7 = 0; var7 < var10; ++var7) {
            var6 += var11[var7];
         }

         var7 = var4;
         if (var9 >= 10) {
            var7 = var4 | 1 << 5 - var5;
         }

         ++var5;
      }

      determineNumSysAndCheckDigit(var3, var4);
      return var6;
   }

   BarcodeFormat getBarcodeFormat() {
      return BarcodeFormat.UPC_E;
   }
}
