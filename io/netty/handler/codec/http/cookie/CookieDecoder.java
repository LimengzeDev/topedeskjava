package io.netty.handler.codec.http.cookie;

import io.netty.util.internal.logging.InternalLogger;
import io.netty.util.internal.logging.InternalLoggerFactory;
import java.nio.CharBuffer;

public abstract class CookieDecoder {
   private final InternalLogger logger = InternalLoggerFactory.getInstance(this.getClass());
   private final boolean strict;

   protected CookieDecoder(boolean var1) {
      this.strict = var1;
   }

   protected DefaultCookie initCookie(String var1, int var2, int var3, int var4, int var5) {
      if (var2 != -1 && var2 != var3) {
         if (var4 == -1) {
            this.logger.debug("Skipping cookie with null value");
            return null;
         } else {
            CharBuffer var8 = CharBuffer.wrap(var1, var4, var5);
            CharSequence var7 = CookieUtil.unwrapValue(var8);
            if (var7 == null) {
               this.logger.debug("Skipping cookie because starting quotes are not properly balanced in '{}'", (Object)var8);
               return null;
            } else {
               var1 = var1.substring(var2, var3);
               if (this.strict) {
                  var2 = CookieUtil.firstInvalidCookieNameOctet(var1);
                  if (var2 >= 0) {
                     if (this.logger.isDebugEnabled()) {
                        this.logger.debug("Skipping cookie because name '{}' contains invalid char '{}'", var1, var1.charAt(var2));
                     }

                     return null;
                  }
               }

               boolean var6;
               if (var7.length() != var5 - var4) {
                  var6 = true;
               } else {
                  var6 = false;
               }

               if (this.strict) {
                  var2 = CookieUtil.firstInvalidCookieValueOctet(var7);
                  if (var2 >= 0) {
                     if (this.logger.isDebugEnabled()) {
                        this.logger.debug("Skipping cookie because value '{}' contains invalid char '{}'", var7, var7.charAt(var2));
                     }

                     return null;
                  }
               }

               DefaultCookie var9 = new DefaultCookie(var1, var7.toString());
               var9.setWrap(var6);
               return var9;
            }
         }
      } else {
         this.logger.debug("Skipping cookie with null name");
         return null;
      }
   }
}
