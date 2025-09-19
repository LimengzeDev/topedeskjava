package com.google.zxing.oned.rss.expanded.decoders;

import com.google.zxing.FormatException;
import com.google.zxing.NotFoundException;
import com.google.zxing.common.BitArray;

final class AI01392xDecoder extends AI01decoder {
   private static final int HEADER_SIZE = 8;
   private static final int LAST_DIGIT_SIZE = 2;

   AI01392xDecoder(BitArray var1) {
      super(var1);
   }

   public String parseInformation() throws NotFoundException, FormatException {
      if (this.getInformation().getSize() >= 48) {
         StringBuilder var2 = new StringBuilder();
         this.encodeCompressedGtin(var2, 8);
         int var1 = this.getGeneralDecoder().extractNumericValueFromBitArray(48, 2);
         var2.append("(392");
         var2.append(var1);
         var2.append(')');
         var2.append(this.getGeneralDecoder().decodeGeneralPurposeField(50, (String)null).getNewString());
         return var2.toString();
      } else {
         throw NotFoundException.getNotFoundInstance();
      }
   }
}
