package com.google.zxing.client.result;

import com.google.zxing.Result;

public final class BookmarkDoCoMoResultParser extends AbstractDoCoMoResultParser {
   public URIParsedResult parse(Result var1) {
      String var4 = var1.getText();
      boolean var2 = var4.startsWith("MEBKM:");
      URIParsedResult var5 = null;
      if (!var2) {
         return null;
      } else {
         String var3 = matchSingleDoCoMoPrefixedField("TITLE:", var4, true);
         String[] var6 = matchDoCoMoPrefixedField("URL:", var4, true);
         if (var6 == null) {
            return null;
         } else {
            var4 = var6[0];
            if (URIResultParser.isBasicallyValidURI(var4)) {
               var5 = new URIParsedResult(var4, var3);
            }

            return var5;
         }
      }
   }
}
