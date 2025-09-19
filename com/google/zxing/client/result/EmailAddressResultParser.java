package com.google.zxing.client.result;

import com.google.zxing.Result;
import java.util.Map;
import java.util.regex.Pattern;

public final class EmailAddressResultParser extends ResultParser {
   private static final Pattern COMMA = Pattern.compile(",");

   public EmailAddressParsedResult parse(Result var1) {
      String var6 = getMassagedText(var1);
      boolean var3 = var6.startsWith("mailto:");
      String[] var5 = null;
      if (!var3 && !var6.startsWith("MAILTO:")) {
         return !EmailDoCoMoResultParser.isBasicallyValidEmailAddress(var6) ? null : new EmailAddressParsedResult(var6);
      } else {
         String var4 = var6.substring(7);
         int var2 = var4.indexOf(63);
         String var11 = var4;
         if (var2 >= 0) {
            var11 = var4.substring(0, var2);
         }

         try {
            var11 = urlDecode(var11);
         } catch (IllegalArgumentException var10) {
            return null;
         }

         String[] var12;
         if (!var11.isEmpty()) {
            var12 = COMMA.split(var11);
         } else {
            var12 = null;
         }

         Map var15 = parseNameValuePairs(var6);
         String var8;
         Object var14;
         String[] var16;
         Object var18;
         if (var15 != null) {
            String[] var13 = var12;
            String var7;
            if (var12 == null) {
               var7 = (String)var15.get("to");
               var13 = var12;
               if (var7 != null) {
                  var13 = COMMA.split(var7);
               }
            }

            var11 = (String)var15.get("cc");
            if (var11 != null) {
               var12 = COMMA.split(var11);
            } else {
               var12 = null;
            }

            var7 = (String)var15.get("bcc");
            if (var7 != null) {
               var5 = COMMA.split(var7);
            }

            String var9 = (String)var15.get("subject");
            var8 = (String)var15.get("body");
            String[] var17 = var13;
            var16 = var5;
            var14 = var9;
            var5 = var17;
            var18 = var8;
         } else {
            var5 = var12;
            var8 = null;
            var16 = null;
            var18 = var16;
            var14 = var16;
            var12 = var8;
         }

         return new EmailAddressParsedResult(var5, var12, var16, (String)var14, (String)var18);
      }
   }
}
