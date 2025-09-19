package com.google.zxing.client.result;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.Result;
import com.google.zxing.oned.UPCEReader;

public final class ProductResultParser extends ResultParser {
   public ProductParsedResult parse(Result var1) {
      BarcodeFormat var3 = var1.getBarcodeFormat();
      if (var3 != BarcodeFormat.UPC_A && var3 != BarcodeFormat.UPC_E && var3 != BarcodeFormat.EAN_8 && var3 != BarcodeFormat.EAN_13) {
         return null;
      } else {
         String var2 = getMassagedText(var1);
         if (!isStringOfDigits(var2, var2.length())) {
            return null;
         } else {
            String var4;
            if (var3 == BarcodeFormat.UPC_E && var2.length() == 8) {
               var4 = UPCEReader.convertUPCEtoUPCA(var2);
            } else {
               var4 = var2;
            }

            return new ProductParsedResult(var2, var4);
         }
      }
   }
}
