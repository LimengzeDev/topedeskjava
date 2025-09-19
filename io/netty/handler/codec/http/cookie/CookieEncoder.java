package io.netty.handler.codec.http.cookie;

public abstract class CookieEncoder {
   protected final boolean strict;

   protected CookieEncoder(boolean var1) {
      this.strict = var1;
   }

   protected void validateCookie(String var1, String var2) {
      if (this.strict) {
         int var3 = CookieUtil.firstInvalidCookieNameOctet(var1);
         if (var3 >= 0) {
            StringBuilder var6 = new StringBuilder();
            var6.append("Cookie name contains an invalid char: ");
            var6.append(var1.charAt(var3));
            throw new IllegalArgumentException(var6.toString());
         }

         CharSequence var4 = CookieUtil.unwrapValue(var2);
         StringBuilder var5;
         if (var4 == null) {
            var5 = new StringBuilder();
            var5.append("Cookie value wrapping quotes are not balanced: ");
            var5.append(var2);
            throw new IllegalArgumentException(var5.toString());
         }

         var3 = CookieUtil.firstInvalidCookieValueOctet(var4);
         if (var3 >= 0) {
            var5 = new StringBuilder();
            var5.append("Cookie value contains an invalid char: ");
            var5.append(var2.charAt(var3));
            throw new IllegalArgumentException(var5.toString());
         }
      }

   }
}
