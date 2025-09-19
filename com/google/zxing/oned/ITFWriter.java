package com.google.zxing.oned;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.EncodeHintType;
import com.google.zxing.WriterException;
import com.google.zxing.common.BitMatrix;
import java.util.Map;

public final class ITFWriter extends OneDimensionalCodeWriter {
   private static final int[] END_PATTERN = new int[]{3, 1, 1};
   private static final int N = 1;
   private static final int[][] PATTERNS;
   private static final int[] START_PATTERN = new int[]{1, 1, 1, 1};
   private static final int W = 3;

   static {
      int[] var3 = new int[]{1, 1, 3, 3, 1};
      int[] var7 = new int[]{3, 1, 1, 1, 3};
      int[] var6 = new int[]{1, 3, 1, 1, 3};
      int[] var4 = new int[]{1, 1, 3, 1, 3};
      int[] var0 = new int[]{1, 3, 3, 1, 1};
      int[] var1 = new int[]{1, 1, 1, 3, 3};
      int[] var5 = new int[]{3, 1, 1, 3, 1};
      int[] var2 = new int[]{1, 3, 1, 3, 1};
      PATTERNS = new int[][]{var3, var7, var6, {3, 3, 1, 1, 1}, var4, {3, 1, 3, 1, 1}, var0, var1, var5, var2};
   }

   public BitMatrix encode(String var1, BarcodeFormat var2, int var3, int var4, Map<EncodeHintType, ?> var5) throws WriterException {
      if (var2 == BarcodeFormat.ITF) {
         return super.encode(var1, var2, var3, var4, var5);
      } else {
         throw new IllegalArgumentException("Can only encode ITF, but got ".concat(String.valueOf(var2)));
      }
   }

   public boolean[] encode(String var1) {
      int var5 = var1.length();
      if (var5 % 2 != 0) {
         throw new IllegalArgumentException("The length of the input should be even");
      } else if (var5 > 80) {
         throw new IllegalArgumentException("Requested contents should be less than 80 digits long, but got ".concat(String.valueOf(var5)));
      } else {
         checkNumeric(var1);
         boolean[] var9 = new boolean[var5 * 9 + 9];
         int var3 = appendPattern(var9, 0, START_PATTERN, true);

         for(int var2 = 0; var2 < var5; var2 += 2) {
            int var7 = Character.digit(var1.charAt(var2), 10);
            int var6 = Character.digit(var1.charAt(var2 + 1), 10);
            int[] var11 = new int[10];

            for(int var4 = 0; var4 < 5; ++var4) {
               int var8 = var4 * 2;
               int[][] var10 = PATTERNS;
               var11[var8] = var10[var7][var4];
               var11[var8 + 1] = var10[var6][var4];
            }

            var3 += appendPattern(var9, var3, var11, true);
         }

         appendPattern(var9, var3, END_PATTERN, true);
         return var9;
      }
   }
}
