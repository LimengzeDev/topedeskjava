package com.google.zxing.oned;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.EncodeHintType;
import com.google.zxing.FormatException;
import com.google.zxing.WriterException;
import com.google.zxing.common.BitMatrix;
import java.util.Map;

public final class EAN8Writer extends UPCEANWriter {
   private static final int CODE_WIDTH = 67;

   public BitMatrix encode(String var1, BarcodeFormat var2, int var3, int var4, Map<EncodeHintType, ?> var5) throws WriterException {
      if (var2 == BarcodeFormat.EAN_8) {
         return super.encode(var1, var2, var3, var4, var5);
      } else {
         throw new IllegalArgumentException("Can only encode EAN_8, but got ".concat(String.valueOf(var2)));
      }
   }

   public boolean[] encode(String var1) {
      int var2 = var1.length();
      if (var2 != 7) {
         if (var2 != 8) {
            throw new IllegalArgumentException("Requested contents should be 7 or 8 digits long, but got ".concat(String.valueOf(var2)));
         }

         try {
            if (!UPCEANReader.checkStandardUPCEANChecksum(var1)) {
               IllegalArgumentException var8 = new IllegalArgumentException("Contents do not pass checksum");
               throw var8;
            }
         } catch (FormatException var7) {
            throw new IllegalArgumentException("Illegal contents");
         }
      } else {
         try {
            var2 = UPCEANReader.getStandardUPCEANChecksum(var1);
         } catch (FormatException var6) {
            throw new IllegalArgumentException(var6);
         }

         StringBuilder var5 = new StringBuilder();
         var5.append(var1);
         var5.append(var2);
         var1 = var5.toString();
      }

      checkNumeric(var1);
      boolean[] var9 = new boolean[67];
      int var3 = appendPattern(var9, 0, UPCEANReader.START_END_PATTERN, true) + 0;

      int var4;
      for(var2 = 0; var2 <= 3; ++var2) {
         var4 = Character.digit(var1.charAt(var2), 10);
         var3 += appendPattern(var9, var3, UPCEANReader.L_PATTERNS[var4], false);
      }

      var3 += appendPattern(var9, var3, UPCEANReader.MIDDLE_PATTERN, false);

      for(var2 = 4; var2 <= 7; ++var2) {
         var4 = Character.digit(var1.charAt(var2), 10);
         var3 += appendPattern(var9, var3, UPCEANReader.L_PATTERNS[var4], true);
      }

      appendPattern(var9, var3, UPCEANReader.START_END_PATTERN, true);
      return var9;
   }
}
