package io.netty.handler.codec.http.cookie;

import java.util.Set;

public final class ServerCookieDecoder extends CookieDecoder {
   public static final ServerCookieDecoder LAX = new ServerCookieDecoder(false);
   private static final String RFC2965_DOMAIN = "$Domain";
   private static final String RFC2965_PATH = "$Path";
   private static final String RFC2965_PORT = "$Port";
   private static final String RFC2965_VERSION = "$Version";
   public static final ServerCookieDecoder STRICT = new ServerCookieDecoder(true);

   private ServerCookieDecoder(boolean var1) {
      super(var1);
   }

   public Set<Cookie> decode(String param1) {
      // $FF: Couldn't be decompiled
   }
}
