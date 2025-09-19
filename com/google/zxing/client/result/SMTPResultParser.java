package com.google.zxing.client.result;

import com.google.zxing.Result;

public final class SMTPResultParser extends ResultParser {
   public EmailAddressParsedResult parse(Result var1) {
      String var5 = getMassagedText(var1);
      if (!var5.startsWith("smtp:") && !var5.startsWith("SMTP:")) {
         return null;
      } else {
         String var4 = var5.substring(5);
         int var2 = var4.indexOf(58);
         String var3;
         if (var2 >= 0) {
            var5 = var4.substring(var2 + 1);
            var4 = var4.substring(0, var2);
            var2 = var5.indexOf(58);
            if (var2 >= 0) {
               var3 = var5.substring(var2 + 1);
               var5 = var5.substring(0, var2);
            } else {
               var3 = null;
            }
         } else {
            var5 = null;
            var3 = null;
         }

         return new EmailAddressParsedResult(new String[]{var4}, (String[])null, (String[])null, var5, var3);
      }
   }
}
