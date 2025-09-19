package com.google.zxing.oned;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.EncodeHintType;
import com.google.zxing.FormatException;
import com.google.zxing.WriterException;
import com.google.zxing.common.BitMatrix;
import java.util.Map;

public final class UPCEWriter extends UPCEANWriter {
   private static final int CODE_WIDTH = 51;

   public BitMatrix encode(String var1, BarcodeFormat var2, int var3, int var4, Map<EncodeHintType, ?> var5) throws WriterException {
      if (var2 == BarcodeFormat.UPC_E) {
         return super.encode(var1, var2, var3, var4, var5);
      } else {
         throw new IllegalArgumentException("Can only encode UPC_E, but got ".concat(String.valueOf(var2)));
      }
   }

   public boolean[] encode(String var1) {
      int var2 = var1.length();
      if (var2 != 7) {
         if (var2 != 8) {
            throw new IllegalArgumentException("Requested contents should be 7 or 8 digits long, but got ".concat(String.valueOf(var2)));
         }

         try {
            if (!UPCEANReader.checkStandardUPCEANChecksum(UPCEReader.convertUPCEtoUPCA(var1))) {
               IllegalArgumentException var10 = new IllegalArgumentException("Contents do not pass checksum");
               throw var10;
            }
         } catch (FormatException var9) {
            throw new IllegalArgumentException("Illegal contents");
         }
      } else {
         try {
            var2 = UPCEANReader.getStandardUPCEANChecksum(UPCEReader.convertUPCEtoUPCA(var1));
         } catch (FormatException var8) {
            throw new IllegalArgumentException(var8);
         }

         StringBuilder var7 = new StringBuilder();
         var7.append(var1);
         var7.append(var2);
         var1 = var7.toString();
      }

      checkNumeric(var1);
      int var3 = Character.digit(var1.charAt(0), 10);
      if (var3 != 0 && var3 != 1) {
         throw new IllegalArgumentException("Number system must be 0 or 1");
      } else {
         var2 = Character.digit(var1.charAt(7), 10);
         int var6 = UPCEReader.NUMSYS_AND_CHECK_DIGIT_PATTERNS[var3][var2];
         boolean[] var11 = new boolean[51];
         var3 = appendPattern(var11, 0, UPCEANReader.START_END_PATTERN, true) + 0;

         for(var2 = 1; var2 <= 6; ++var2) {
            int var5 = Character.digit(var1.charAt(var2), 10);
            int var4 = var5;
            if ((var6 >> 6 - var2 & 1) == 1) {
               var4 = var5 + 10;
            }

            var3 += appendPattern(var11, var3, UPCEANReader.L_AND_G_PATTERNS[var4], false);
         }

         appendPattern(var11, var3, UPCEANReader.END_PATTERN, false);
         return var11;
      }
   }
}
