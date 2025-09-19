package com.google.zxing.oned.rss.expanded.decoders;

import com.google.zxing.FormatException;
import com.google.zxing.NotFoundException;
import com.google.zxing.common.BitArray;

final class AI01393xDecoder extends AI01decoder {
   private static final int FIRST_THREE_DIGITS_SIZE = 10;
   private static final int HEADER_SIZE = 8;
   private static final int LAST_DIGIT_SIZE = 2;

   AI01393xDecoder(BitArray var1) {
      super(var1);
   }

   public String parseInformation() throws NotFoundException, FormatException {
      if (this.getInformation().getSize() >= 48) {
         StringBuilder var2 = new StringBuilder();
         this.encodeCompressedGtin(var2, 8);
         int var1 = this.getGeneralDecoder().extractNumericValueFromBitArray(48, 2);
         var2.append("(393");
         var2.append(var1);
         var2.append(')');
         var1 = this.getGeneralDecoder().extractNumericValueFromBitArray(50, 10);
         if (var1 / 100 == 0) {
            var2.append('0');
         }

         if (var1 / 10 == 0) {
            var2.append('0');
         }

         var2.append(var1);
         var2.append(this.getGeneralDecoder().decodeGeneralPurposeField(60, (String)null).getNewString());
         return var2.toString();
      } else {
         throw NotFoundException.getNotFoundInstance();
      }
   }
}
