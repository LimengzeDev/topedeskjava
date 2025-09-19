package io.netty.handler.codec.http.websocketx.extensions.compression;

import io.netty.handler.codec.http.websocketx.extensions.WebSocketClientExtension;
import io.netty.handler.codec.http.websocketx.extensions.WebSocketClientExtensionHandshaker;
import io.netty.handler.codec.http.websocketx.extensions.WebSocketExtensionData;
import io.netty.handler.codec.http.websocketx.extensions.WebSocketExtensionDecoder;
import io.netty.handler.codec.http.websocketx.extensions.WebSocketExtensionEncoder;
import java.util.Collections;

public final class DeflateFrameClientExtensionHandshaker implements WebSocketClientExtensionHandshaker {
   private final int compressionLevel;
   private final boolean useWebkitExtensionName;

   public DeflateFrameClientExtensionHandshaker(int var1, boolean var2) {
      if (var1 >= 0 && var1 <= 9) {
         this.compressionLevel = var1;
         this.useWebkitExtensionName = var2;
      } else {
         StringBuilder var3 = new StringBuilder();
         var3.append("compressionLevel: ");
         var3.append(var1);
         var3.append(" (expected: 0-9)");
         throw new IllegalArgumentException(var3.toString());
      }
   }

   public DeflateFrameClientExtensionHandshaker(boolean var1) {
      this(6, var1);
   }

   public WebSocketClientExtension handshakeExtension(WebSocketExtensionData var1) {
      if (!"x-webkit-deflate-frame".equals(var1.name()) && !"deflate-frame".equals(var1.name())) {
         return null;
      } else {
         return var1.parameters().isEmpty() ? new DeflateFrameClientExtension(this.compressionLevel) : null;
      }
   }

   public WebSocketExtensionData newRequestData() {
      String var1;
      if (this.useWebkitExtensionName) {
         var1 = "x-webkit-deflate-frame";
      } else {
         var1 = "deflate-frame";
      }

      return new WebSocketExtensionData(var1, Collections.emptyMap());
   }

   private static class DeflateFrameClientExtension implements WebSocketClientExtension {
      private final int compressionLevel;

      public DeflateFrameClientExtension(int var1) {
         this.compressionLevel = var1;
      }

      public WebSocketExtensionDecoder newExtensionDecoder() {
         return new PerFrameDeflateDecoder(false);
      }

      public WebSocketExtensionEncoder newExtensionEncoder() {
         return new PerFrameDeflateEncoder(this.compressionLevel, 15, false);
      }

      public int rsv() {
         return 4;
      }
   }
}
