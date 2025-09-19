package com.google.zxing.client.result;

import com.google.zxing.Result;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Map;

public final class SMSMMSResultParser extends ResultParser {
   private static void addNumberVia(Collection<String> var0, Collection<String> var1, String var2) {
      int var3 = var2.indexOf(59);
      Object var4 = null;
      if (var3 < 0) {
         var0.add(var2);
         var1.add((Object)null);
      } else {
         var0.add(var2.substring(0, var3));
         var2 = var2.substring(var3 + 1);
         String var5 = (String)var4;
         if (var2.startsWith("via=")) {
            var5 = var2.substring(4);
         }

         var1.add(var5);
      }
   }

   public SMSParsedResult parse(Result var1) {
      String var7 = getMassagedText(var1);
      boolean var5 = var7.startsWith("sms:");
      String var6 = null;
      if (!var5 && !var7.startsWith("SMS:") && !var7.startsWith("mms:") && !var7.startsWith("MMS:")) {
         return null;
      } else {
         Map var10 = parseNameValuePairs(var7);
         boolean var2 = false;
         String var11;
         if (var10 != null && !var10.isEmpty()) {
            var6 = (String)var10.get("subject");
            var11 = (String)var10.get("body");
            var2 = true;
         } else {
            var11 = null;
         }

         int var3 = var7.indexOf(63, 4);
         if (var3 >= 0 && var2) {
            var7 = var7.substring(4, var3);
         } else {
            var7 = var7.substring(4);
         }

         int var12 = -1;
         ArrayList var9 = new ArrayList(1);
         ArrayList var8 = new ArrayList(1);

         while(true) {
            int var4 = var12 + 1;
            var3 = var7.indexOf(44, var4);
            if (var3 <= var12) {
               addNumberVia(var9, var8, var7.substring(var4));
               return new SMSParsedResult((String[])var9.toArray(EMPTY_STR_ARRAY), (String[])var8.toArray(EMPTY_STR_ARRAY), var6, var11);
            }

            addNumberVia(var9, var8, var7.substring(var4, var3));
            var12 = var3;
         }
      }
   }
}
