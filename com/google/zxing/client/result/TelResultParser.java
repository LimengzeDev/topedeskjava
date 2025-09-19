package com.google.zxing.client.result;

import com.google.zxing.Result;

public final class TelResultParser extends ResultParser {
   public TelParsedResult parse(Result var1) {
      String var3 = getMassagedText(var1);
      if (!var3.startsWith("tel:") && !var3.startsWith("TEL:")) {
         return null;
      } else {
         String var5;
         if (var3.startsWith("TEL:")) {
            StringBuilder var4 = new StringBuilder("tel:");
            var4.append(var3.substring(4));
            var5 = var4.toString();
         } else {
            var5 = var3;
         }

         int var2 = var3.indexOf(63, 4);
         if (var2 < 0) {
            var3 = var3.substring(4);
         } else {
            var3 = var3.substring(4, var2);
         }

         return new TelParsedResult(var3, var5, (String)null);
      }
   }
}
