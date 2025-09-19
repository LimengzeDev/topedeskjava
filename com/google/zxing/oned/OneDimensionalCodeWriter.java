package com.google.zxing.oned;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.EncodeHintType;
import com.google.zxing.Writer;
import com.google.zxing.WriterException;
import com.google.zxing.common.BitMatrix;
import java.util.Map;
import java.util.regex.Pattern;

public abstract class OneDimensionalCodeWriter implements Writer {
   private static final Pattern NUMERIC = Pattern.compile("[0-9]+");

   protected static int appendPattern(boolean[] var0, int var1, int[] var2, boolean var3) {
      int var7 = var2.length;
      int var6 = 0;
      int var4 = 0;
      int var5 = var1;

      for(var1 = var6; var1 < var7; ++var1) {
         int var8 = var2[var1];

         for(var6 = 0; var6 < var8; ++var5) {
            var0[var5] = var3;
            ++var6;
         }

         var4 += var8;
         var3 ^= true;
      }

      return var4;
   }

   protected static void checkNumeric(String var0) {
      if (!NUMERIC.matcher(var0).matches()) {
         throw new IllegalArgumentException("Input should only contain digits 0-9");
      }
   }

   private static BitMatrix renderResult(boolean[] var0, int var1, int var2, int var3) {
      int var4 = var0.length;
      int var5 = var3 + var4;
      var1 = Math.max(var1, var5);
      var3 = Math.max(1, var2);
      var5 = var1 / var5;
      var2 = (var1 - var4 * var5) / 2;
      BitMatrix var6 = new BitMatrix(var1, var3);

      for(var1 = 0; var1 < var4; var2 += var5) {
         if (var0[var1]) {
            var6.setRegion(var2, 0, var5, var3);
         }

         ++var1;
      }

      return var6;
   }

   public final BitMatrix encode(String var1, BarcodeFormat var2, int var3, int var4) throws WriterException {
      return this.encode(var1, var2, var3, var4, (Map)null);
   }

   public BitMatrix encode(String var1, BarcodeFormat var2, int var3, int var4, Map<EncodeHintType, ?> var5) throws WriterException {
      if (!var1.isEmpty()) {
         if (var3 >= 0 && var4 >= 0) {
            int var7 = this.getDefaultMargin();
            int var6 = var7;
            if (var5 != null) {
               var6 = var7;
               if (var5.containsKey(EncodeHintType.MARGIN)) {
                  var6 = Integer.parseInt(var5.get(EncodeHintType.MARGIN).toString());
               }
            }

            return renderResult(this.encode(var1), var3, var4, var6);
         } else {
            StringBuilder var8 = new StringBuilder("Negative size is not allowed. Input: ");
            var8.append(var3);
            var8.append('x');
            var8.append(var4);
            throw new IllegalArgumentException(var8.toString());
         }
      } else {
         throw new IllegalArgumentException("Found empty contents");
      }
   }

   public abstract boolean[] encode(String var1);

   public int getDefaultMargin() {
      return 10;
   }
}
