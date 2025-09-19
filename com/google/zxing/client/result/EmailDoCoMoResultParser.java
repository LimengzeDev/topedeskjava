package com.google.zxing.client.result;

import com.google.zxing.Result;
import java.util.regex.Pattern;

public final class EmailDoCoMoResultParser extends AbstractDoCoMoResultParser {
   private static final Pattern ATEXT_ALPHANUMERIC = Pattern.compile("[a-zA-Z0-9@.!#$%&'*+\\-/=?^_`{|}~]+");

   static boolean isBasicallyValidEmailAddress(String var0) {
      return var0 != null && ATEXT_ALPHANUMERIC.matcher(var0).matches() && var0.indexOf(64) >= 0;
   }

   public EmailAddressParsedResult parse(Result var1) {
      String var4 = getMassagedText(var1);
      if (!var4.startsWith("MATMSG:")) {
         return null;
      } else {
         String[] var5 = matchDoCoMoPrefixedField("TO:", var4, true);
         if (var5 == null) {
            return null;
         } else {
            int var3 = var5.length;

            for(int var2 = 0; var2 < var3; ++var2) {
               if (!isBasicallyValidEmailAddress(var5[var2])) {
                  return null;
               }
            }

            return new EmailAddressParsedResult(var5, (String[])null, (String[])null, matchSingleDoCoMoPrefixedField("SUB:", var4, false), matchSingleDoCoMoPrefixedField("BODY:", var4, false));
         }
      }
   }
}
