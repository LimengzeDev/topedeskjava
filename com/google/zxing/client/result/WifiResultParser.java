package com.google.zxing.client.result;

import com.google.zxing.Result;

public final class WifiResultParser extends ResultParser {
   public WifiParsedResult parse(Result var1) {
      String var6 = getMassagedText(var1);
      if (!var6.startsWith("WIFI:")) {
         return null;
      } else {
         String var4 = var6.substring(5);
         String var5 = matchSinglePrefixedField("S:", var4, ';', false);
         if (var5 != null && !var5.isEmpty()) {
            String var3 = matchSinglePrefixedField("P:", var4, ';', false);
            String var2 = matchSinglePrefixedField("T:", var4, ';', false);
            var6 = var2;
            if (var2 == null) {
               var6 = "nopass";
            }

            return new WifiParsedResult(var6, var5, var3, Boolean.parseBoolean(matchSinglePrefixedField("H:", var4, ';', false)), matchSinglePrefixedField("I:", var4, ';', false), matchSinglePrefixedField("A:", var4, ';', false), matchSinglePrefixedField("E:", var4, ';', false), matchSinglePrefixedField("H:", var4, ';', false));
         } else {
            return null;
         }
      }
   }
}
