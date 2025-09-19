package com.google.zxing.oned;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.DecodeHintType;
import com.google.zxing.NotFoundException;
import com.google.zxing.ReaderException;
import com.google.zxing.Result;
import com.google.zxing.common.BitArray;
import com.google.zxing.oned.rss.RSS14Reader;
import com.google.zxing.oned.rss.expanded.RSSExpandedReader;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Map;

public final class MultiFormatOneDReader extends OneDReader {
   private static final OneDReader[] EMPTY_ONED_ARRAY = new OneDReader[0];
   private final OneDReader[] readers;

   public MultiFormatOneDReader(Map<DecodeHintType, ?> var1) {
      Collection var3;
      if (var1 == null) {
         var3 = null;
      } else {
         var3 = (Collection)var1.get(DecodeHintType.POSSIBLE_FORMATS);
      }

      boolean var2;
      if (var1 != null && var1.get(DecodeHintType.ASSUME_CODE_39_CHECK_DIGIT) != null) {
         var2 = true;
      } else {
         var2 = false;
      }

      ArrayList var4 = new ArrayList();
      if (var3 != null) {
         if (var3.contains(BarcodeFormat.EAN_13) || var3.contains(BarcodeFormat.UPC_A) || var3.contains(BarcodeFormat.EAN_8) || var3.contains(BarcodeFormat.UPC_E)) {
            var4.add(new MultiFormatUPCEANReader(var1));
         }

         if (var3.contains(BarcodeFormat.CODE_39)) {
            var4.add(new Code39Reader(var2));
         }

         if (var3.contains(BarcodeFormat.CODE_93)) {
            var4.add(new Code93Reader());
         }

         if (var3.contains(BarcodeFormat.CODE_128)) {
            var4.add(new Code128Reader());
         }

         if (var3.contains(BarcodeFormat.ITF)) {
            var4.add(new ITFReader());
         }

         if (var3.contains(BarcodeFormat.CODABAR)) {
            var4.add(new CodaBarReader());
         }

         if (var3.contains(BarcodeFormat.RSS_14)) {
            var4.add(new RSS14Reader());
         }

         if (var3.contains(BarcodeFormat.RSS_EXPANDED)) {
            var4.add(new RSSExpandedReader());
         }
      }

      if (var4.isEmpty()) {
         var4.add(new MultiFormatUPCEANReader(var1));
         var4.add(new Code39Reader());
         var4.add(new CodaBarReader());
         var4.add(new Code93Reader());
         var4.add(new Code128Reader());
         var4.add(new ITFReader());
         var4.add(new RSS14Reader());
         var4.add(new RSSExpandedReader());
      }

      this.readers = (OneDReader[])var4.toArray(EMPTY_ONED_ARRAY);
   }

   public Result decodeRow(int var1, BitArray var2, Map<DecodeHintType, ?> var3) throws NotFoundException {
      OneDReader[] var6 = this.readers;
      int var5 = var6.length;
      int var4 = 0;

      while(var4 < var5) {
         OneDReader var7 = var6[var4];

         try {
            Result var9 = var7.decodeRow(var1, var2, var3);
            return var9;
         } catch (ReaderException var8) {
            ++var4;
         }
      }

      throw NotFoundException.getNotFoundInstance();
   }

   public void reset() {
      OneDReader[] var3 = this.readers;
      int var2 = var3.length;

      for(int var1 = 0; var1 < var2; ++var1) {
         var3[var1].reset();
      }

   }
}
