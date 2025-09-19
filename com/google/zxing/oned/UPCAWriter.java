package com.google.zxing.oned;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.EncodeHintType;
import com.google.zxing.Writer;
import com.google.zxing.WriterException;
import com.google.zxing.common.BitMatrix;
import java.util.Map;

public final class UPCAWriter implements Writer {
   private final EAN13Writer subWriter = new EAN13Writer();

   public BitMatrix encode(String var1, BarcodeFormat var2, int var3, int var4) throws WriterException {
      return this.encode(var1, var2, var3, var4, (Map)null);
   }

   public BitMatrix encode(String var1, BarcodeFormat var2, int var3, int var4, Map<EncodeHintType, ?> var5) throws WriterException {
      if (var2 == BarcodeFormat.UPC_A) {
         return this.subWriter.encode("0".concat(String.valueOf(var1)), BarcodeFormat.EAN_13, var3, var4, var5);
      } else {
         throw new IllegalArgumentException("Can only encode UPC-A, but got ".concat(String.valueOf(var2)));
      }
   }
}
