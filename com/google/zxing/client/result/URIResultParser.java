package com.google.zxing.client.result;

import com.google.zxing.Result;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public final class URIResultParser extends ResultParser {
   private static final Pattern ALLOWED_URI_CHARS_PATTERN = Pattern.compile("[-._~:/?#\\[\\]@!$&'()*+,;=%A-Za-z0-9]+");
   private static final Pattern URL_WITHOUT_PROTOCOL_PATTERN = Pattern.compile("([a-zA-Z0-9\\-]+\\.){1,6}[a-zA-Z]{2,}(:\\d{1,5})?(/|\\?|$)");
   private static final Pattern URL_WITH_PROTOCOL_PATTERN = Pattern.compile("[a-zA-Z][a-zA-Z0-9+-.]+:");
   private static final Pattern USER_IN_HOST = Pattern.compile(":/*([^/@]+)@[^/]+");

   static boolean isBasicallyValidURI(String var0) {
      if (var0.contains(" ")) {
         return false;
      } else {
         Matcher var1 = URL_WITH_PROTOCOL_PATTERN.matcher(var0);
         if (var1.find() && var1.start() == 0) {
            return true;
         } else {
            Matcher var2 = URL_WITHOUT_PROTOCOL_PATTERN.matcher(var0);
            return var2.find() && var2.start() == 0;
         }
      }
   }

   static boolean isPossiblyMaliciousURI(String var0) {
      return !ALLOWED_URI_CHARS_PATTERN.matcher(var0).matches() || USER_IN_HOST.matcher(var0).find();
   }

   public URIParsedResult parse(Result var1) {
      String var2 = getMassagedText(var1);
      if (!var2.startsWith("URL:") && !var2.startsWith("URI:")) {
         var2 = var2.trim();
         return isBasicallyValidURI(var2) && !isPossiblyMaliciousURI(var2) ? new URIParsedResult(var2, (String)null) : null;
      } else {
         return new URIParsedResult(var2.substring(4).trim(), (String)null);
      }
   }
}
