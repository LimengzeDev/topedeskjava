package com.google.zxing.oned.rss.expanded.decoders;

import com.google.zxing.FormatException;
import com.google.zxing.NotFoundException;
import com.google.zxing.common.BitArray;

public abstract class AbstractExpandedDecoder {
   private final GeneralAppIdDecoder generalDecoder;
   private final BitArray information;

   AbstractExpandedDecoder(BitArray var1) {
      this.information = var1;
      this.generalDecoder = new GeneralAppIdDecoder(var1);
   }

   public static AbstractExpandedDecoder createDecoder(BitArray var0) {
      // $FF: Couldn't be decompiled
   }

   protected final GeneralAppIdDecoder getGeneralDecoder() {
      return this.generalDecoder;
   }

   protected final BitArray getInformation() {
      return this.information;
   }

   public abstract String parseInformation() throws NotFoundException, FormatException;
}
