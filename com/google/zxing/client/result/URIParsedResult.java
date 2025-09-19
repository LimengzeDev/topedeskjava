package com.google.zxing.client.result;

public final class URIParsedResult extends ParsedResult {
   private final String title;
   private final String uri;

   public URIParsedResult(String var1, String var2) {
      super(ParsedResultType.URI);
      this.uri = massageURI(var1);
      this.title = var2;
   }

   private static boolean isColonFollowedByPortNumber(String var0, int var1) {
      int var3 = var1 + 1;
      int var2 = var0.indexOf(47, var3);
      var1 = var2;
      if (var2 < 0) {
         var1 = var0.length();
      }

      return ResultParser.isSubstringOfDigits(var0, var3, var1 - var3);
   }

   private static String massageURI(String var0) {
      String var2 = var0.trim();
      int var1 = var2.indexOf(58);
      if (var1 >= 0) {
         var0 = var2;
         if (!isColonFollowedByPortNumber(var2, var1)) {
            return var0;
         }
      }

      var0 = "http://".concat(String.valueOf(var2));
      return var0;
   }

   public String getDisplayResult() {
      StringBuilder var1 = new StringBuilder(30);
      maybeAppend(this.title, var1);
      maybeAppend(this.uri, var1);
      return var1.toString();
   }

   public String getTitle() {
      return this.title;
   }

   public String getURI() {
      return this.uri;
   }

   @Deprecated
   public boolean isPossiblyMaliciousURI() {
      return URIResultParser.isPossiblyMaliciousURI(this.uri);
   }
}
