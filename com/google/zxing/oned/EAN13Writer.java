package com.google.zxing.oned;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.EncodeHintType;
import com.google.zxing.FormatException;
import com.google.zxing.WriterException;
import com.google.zxing.common.BitMatrix;
import java.util.Map;

public final class EAN13Writer extends UPCEANWriter {
   private static final int CODE_WIDTH = 95;

   public BitMatrix encode(String var1, BarcodeFormat var2, int var3, int var4, Map<EncodeHintType, ?> var5) throws WriterException {
      if (var2 == BarcodeFormat.EAN_13) {
         return super.encode(var1, var2, var3, var4, var5);
      } else {
         throw new IllegalArgumentException("Can only encode EAN_13, but got ".concat(String.valueOf(var2)));
      }
   }

   public boolean[] encode(String var1) {
      int var2 = var1.length();
      if (var2 != 12) {
         if (var2 != 13) {
            throw new IllegalArgumentException("Requested contents should be 12 or 13 digits long, but got ".concat(String.valueOf(var2)));
         }

         try {
            if (!UPCEANReader.checkStandardUPCEANChecksum(var1)) {
               IllegalArgumentException var10 = new IllegalArgumentException("Contents do not pass checksum");
               throw var10;
            }
         } catch (FormatException var9) {
            throw new IllegalArgumentException("Illegal contents");
         }
      } else {
         try {
            var2 = UPCEANReader.getStandardUPCEANChecksum(var1);
         } catch (FormatException var8) {
            throw new IllegalArgumentException(var8);
         }

         StringBuilder var7 = new StringBuilder();
         var7.append(var1);
         var7.append(var2);
         var1 = var7.toString();
      }

      checkNumeric(var1);
      var2 = Character.digit(var1.charAt(0), 10);
      int var6 = EAN13Reader.FIRST_DIGIT_ENCODINGS[var2];
      boolean[] var11 = new boolean[95];
      int var3 = appendPattern(var11, 0, UPCEANReader.START_END_PATTERN, true) + 0;

      int var4;
      for(var2 = 1; var2 <= 6; ++var2) {
         int var5 = Character.digit(var1.charAt(var2), 10);
         var4 = var5;
         if ((var6 >> 6 - var2 & 1) == 1) {
            var4 = var5 + 10;
         }

         var3 += appendPattern(var11, var3, UPCEANReader.L_AND_G_PATTERNS[var4], false);
      }

      var3 += appendPattern(var11, var3, UPCEANReader.MIDDLE_PATTERN, false);

      for(var2 = 7; var2 <= 12; ++var2) {
         var4 = Character.digit(var1.charAt(var2), 10);
         var3 += appendPattern(var11, var3, UPCEANReader.L_PATTERNS[var4], true);
      }

      appendPattern(var11, var3, UPCEANReader.START_END_PATTERN, true);
      return var11;
   }
}
