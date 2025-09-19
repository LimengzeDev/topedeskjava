package io.netty.handler.codec.http.websocketx;

import io.netty.util.AsciiString;

public final class WebSocketScheme {
   public static final WebSocketScheme WS = new WebSocketScheme(80, "ws");
   public static final WebSocketScheme WSS = new WebSocketScheme(443, "wss");
   private final AsciiString name;
   private final int port;

   private WebSocketScheme(int var1, String var2) {
      this.port = var1;
      this.name = AsciiString.cached(var2);
   }

   public boolean equals(Object var1) {
      boolean var2 = var1 instanceof WebSocketScheme;
      boolean var3 = false;
      if (!var2) {
         return false;
      } else {
         WebSocketScheme var4 = (WebSocketScheme)var1;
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
