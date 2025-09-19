package io.netty.handler.codec.http.websocketx.extensions.compression;

import io.netty.handler.codec.http.websocketx.extensions.WebSocketExtensionData;
import io.netty.handler.codec.http.websocketx.extensions.WebSocketExtensionDecoder;
import io.netty.handler.codec.http.websocketx.extensions.WebSocketExtensionEncoder;
import io.netty.handler.codec.http.websocketx.extensions.WebSocketServerExtension;
import io.netty.handler.codec.http.websocketx.extensions.WebSocketServerExtensionHandshaker;
import java.util.Collections;

public final class DeflateFrameServerExtensionHandshaker implements WebSocketServerExtensionHandshaker {
   static final String DEFLATE_FRAME_EXTENSION = "deflate-frame";
   static final String X_WEBKIT_DEFLATE_FRAME_EXTENSION = "x-webkit-deflate-frame";
   private final int compressionLevel;

   public DeflateFrameServerExtensionHandshaker() {
      this(6);
   }

   public DeflateFrameServerExtensionHandshaker(int var1) {
      if (var1 >= 0 && var1 <= 9) {
         this.compressionLevel = var1;
      } else {
         StringBuilder var2 = new StringBuilder();
         var2.append("compressionLevel: ");
         var2.append(var1);
         var2.append(" (expected: 0-9)");
         throw new IllegalArgumentException(var2.toString());
      }
   }

   public WebSocketServerExtension handshakeExtension(WebSocketExtensionData var1) {
      if (!"x-webkit-deflate-frame".equals(var1.name()) && !"deflate-frame".equals(var1.name())) {
         return null;
      } else {
         return var1.parameters().isEmpty() ? new DeflateFrameServerExtension(this.compressionLevel, var1.name()) : null;
      }
   }

   private static class DeflateFrameServerExtension implements WebSocketServerExtension {
      private final int compressionLevel;
      private final String extensionName;

      public DeflateFrameServerExtension(int var1, String var2) {
         this.extensionName = var2;
         this.compressionLevel = var1;
      }

      public WebSocketExtensionDecoder newExtensionDecoder() {
         return new PerFrameDeflateDecoder(false);
      }

      public WebSocketExtensionEncoder newExtensionEncoder() {
         return new PerFrameDeflateEncoder(this.compressionLevel, 15, false);
      }

      public WebSocketExtensionData newReponseData() {
         return new WebSocketExtensionData(this.extensionName, Collections.emptyMap());
      }

      public int rsv() {
         return 4;
      }
   }
}
