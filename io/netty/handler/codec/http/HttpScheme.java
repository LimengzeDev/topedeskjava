package io.netty.handler.codec.http;

import io.netty.util.AsciiString;

public final class HttpScheme {
   public static final HttpScheme HTTP = new HttpScheme(80, "http");
   public static final HttpScheme HTTPS = new HttpScheme(443, "https");
   private final AsciiString name;
   private final int port;

   private HttpScheme(int var1, String var2) {
      this.port = var1;
      this.name = AsciiString.cached(var2);
   }

   public boolean equals(Object var1) {
      boolean var2 = var1 instanceof HttpScheme;
      boolean var3 = false;
      if (!var2) {
         return false;
      } else {
         HttpScheme var4 = (HttpScheme)var1;
         var2 = var3;
         if (var4.port() == this.port) {
            var2 = var3;
            if (var4.name().equals(this.name)) {
               var2 = true;
            }
         }

         return var2;
      }
   }

   public int hashCode() {
      return this.port * 31 + this.name.hashCode();
   }

   public AsciiString name() {
      return this.name;
   }

   public int port() {
      return this.port;
   }

   public String toString() {
      return this.name.toString();
   }
}
