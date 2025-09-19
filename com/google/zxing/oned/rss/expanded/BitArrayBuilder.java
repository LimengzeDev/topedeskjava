package com.google.zxing.oned.rss.expanded;

import com.google.zxing.common.BitArray;
import java.util.List;

final class BitArrayBuilder {
   private BitArrayBuilder() {
   }

   static BitArray buildBitArray(List<ExpandedPair> var0) {
      int var2 = (var0.size() << 1) - 1;
      int var1 = var2;
      if (((ExpandedPair)var0.get(var0.size() - 1)).getRightChar() == null) {
         var1 = var2 - 1;
      }

      BitArray var7 = new BitArray(var1 * 12);
      var1 = 0;
      int var3 = ((ExpandedPair)var0.get(0)).getRightChar().getValue();

      for(var2 = 11; var2 >= 0; --var2) {
         if ((1 << var2 & var3) != 0) {
            var7.set(var1);
         }

         ++var1;
      }

      for(var3 = 1; var3 < var0.size(); var1 = var2) {
         ExpandedPair var6 = (ExpandedPair)var0.get(var3);
         int var4 = var6.getLeftChar().getValue();

         for(var2 = 11; var2 >= 0; --var2) {
            if ((1 << var2 & var4) != 0) {
               var7.set(var1);
            }

            ++var1;
         }

         var2 = var1;
         if (var6.getRightChar() != null) {
            int var5 = var6.getRightChar().getValue();
            var4 = 11;

            while(true) {
               var2 = var1;
               if (var4 < 0) {
                  break;
               }

               if ((1 << var4 & var5) != 0) {
                  var7.set(var1);
               }

               ++var1;
               --var4;
            }
         }

         ++var3;
      }

      return var7;
   }
}
