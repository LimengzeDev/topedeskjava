package com.google.zxing.client.result;

import com.google.zxing.Result;

public final class URLTOResultParser extends ResultParser {
   public URIParsedResult parse(Result var1) {
      String var4 = getMassagedText(var1);
      boolean var3 = var4.startsWith("urlto:");
      String var5 = null;
      if (!var3 && !var4.startsWith("URLTO:")) {
         return null;
      } else {
         int var2 = var4.indexOf(58, 6);
         if (var2 < 0) {
            return null;
         } else {
            if (var2 > 6) {
               var5 = var4.substring(6, var2);
            }

            return new URIParsedResult(var4.substring(var2 + 1), var5);
         }
      }
   }
}
