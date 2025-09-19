package io.netty.handler.codec.http.cookie;

import io.netty.handler.codec.DateFormatter;
import io.netty.util.internal.ObjectUtil;
import java.util.Date;

public final class ClientCookieDecoder extends CookieDecoder {
   public static final ClientCookieDecoder LAX = new ClientCookieDecoder(false);
   public static final ClientCookieDecoder STRICT = new ClientCookieDecoder(true);

   private ClientCookieDecoder(boolean var1) {
      super(var1);
   }

   public Cookie decode(String var1) {
      int var7 = ((String)ObjectUtil.checkNotNull(var1, "header")).length();
      if (var7 == 0) {
         return null;
      } else {
         CookieBuilder var9 = null;
         int var3 = 0;

         while(var3 != var7) {
            int var2 = var1.charAt(var3);
            if (var2 == 44) {
               break;
            }

            if (var2 != 9 && var2 != 10 && var2 != 11 && var2 != 12 && var2 != 13 && var2 != 32 && var2 != 59) {
               var2 = var3;

               int var4;
               int var5;
               int var6;
               while(true) {
                  var4 = var1.charAt(var2);
                  if (var4 == 59) {
                     var4 = var2;
                     var5 = var2;
                  } else {
                     if (var4 == 61) {
                        var6 = var2 + 1;
                        if (var6 == var7) {
                           var5 = var2;
                           var4 = var6;
                           var2 = 0;
                           var6 = 0;
                        } else {
                           var4 = var1.indexOf(59, var6);
                           if (var4 <= 0) {
                              var4 = var7;
                           }

                           var5 = var2;
                           var2 = var4;
                        }
                        break;
                     }

                     var4 = var2 + 1;
                     var2 = var4;
                     if (var4 != var7) {
                        continue;
                     }

                     var5 = var7;
                  }

                  var2 = -1;
                  var6 = -1;
                  break;
               }

               int var8 = var2;
               if (var2 > 0) {
                  var8 = var2;
                  if (var1.charAt(var2 - 1) == ',') {
                     var8 = var2 - 1;
                  }
               }

               if (var9 == null) {
                  DefaultCookie var10 = this.initCookie(var1, var3, var5, var6, var8);
                  if (var10 == null) {
                     return null;
                  }

                  var9 = new CookieBuilder(var10, var1);
               } else {
                  var9.appendAttribute(var3, var5, var6, var8);
               }

               var3 = var4;
            } else {
               ++var3;
            }
         }

         return var9.cookie();
      }
   }

   private static class CookieBuilder {
      private final DefaultCookie cookie;
      private String domain;
      private int expiresEnd;
      private int expiresStart;
      private final String header;
      private boolean httpOnly;
      private long maxAge = Long.MIN_VALUE;
      private String path;
      private boolean secure;

      CookieBuilder(DefaultCookie var1, String var2) {
         this.cookie = var1;
         this.header = var2;
      }

      private String computeValue(int var1, int var2) {
         String var3;
         if (isValueDefined(var1, var2)) {
            var3 = this.header.substring(var1, var2);
         } else {
            var3 = null;
         }

         return var3;
      }

      private static boolean isValueDefined(int var0, int var1) {
         boolean var2;
         if (var0 != -1 && var0 != var1) {
            var2 = true;
         } else {
            var2 = false;
         }

         return var2;
      }

      private long mergeMaxAgeAndExpires() {
         long var2 = this.maxAge;
         if (var2 != Long.MIN_VALUE) {
            return var2;
         } else {
            if (isValueDefined(this.expiresStart, this.expiresEnd)) {
               Date var6 = DateFormatter.parseHttpDate(this.header, this.expiresStart, this.expiresEnd);
               if (var6 != null) {
                  var2 = var6.getTime() - System.currentTimeMillis();
                  long var4 = var2 / 1000L;
                  byte var1;
                  if (var2 % 1000L != 0L) {
                     var1 = 1;
                  } else {
                     var1 = 0;
                  }

                  return var4 + (long)var1;
               }
            }

            return Long.MIN_VALUE;
         }
      }

      private void parse4(int var1, int var2, int var3) {
         if (this.header.regionMatches(true, var1, "Path", 0, 4)) {
            this.path = this.computeValue(var2, var3);
         }

      }

      private void parse6(int var1, int var2, int var3) {
         if (this.header.regionMatches(true, var1, "Domain", 0, 5)) {
            this.domain = this.computeValue(var2, var3);
         } else if (this.header.regionMatches(true, var1, "Secure", 0, 5)) {
            this.secure = true;
         }

      }

      private void parse7(int var1, int var2, int var3) {
         if (this.header.regionMatches(true, var1, "Expires", 0, 7)) {
            this.expiresStart = var2;
            this.expiresEnd = var3;
         } else if (this.header.regionMatches(true, var1, "Max-Age", 0, 7)) {
            this.setMaxAge(this.computeValue(var2, var3));
         }

      }

      private void parse8(int var1) {
         if (this.header.regionMatches(true, var1, "HTTPOnly", 0, 8)) {
            this.httpOnly = true;
         }

      }

      private void setMaxAge(String var1) {
         try {
            this.maxAge = Math.max(Long.parseLong(var1), 0L);
         } catch (NumberFormatException var2) {
         }

      }

      void appendAttribute(int var1, int var2, int var3, int var4) {
         var2 -= var1;
         if (var2 == 4) {
            this.parse4(var1, var3, var4);
         } else if (var2 == 6) {
            this.parse6(var1, var3, var4);
         } else if (var2 == 7) {
            this.parse7(var1, var3, var4);
         } else if (var2 == 8) {
            this.parse8(var1);
         }

      }

      Cookie cookie() {
         this.cookie.setDomain(this.domain);
         this.cookie.setPath(this.path);
         this.cookie.setMaxAge(this.mergeMaxAgeAndExpires());
         this.cookie.setSecure(this.secure);
         this.cookie.setHttpOnly(this.httpOnly);
         return this.cookie;
      }
   }
}
