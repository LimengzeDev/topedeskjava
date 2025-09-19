package io.netty.handler.codec.http.websocketx.extensions.compression;

import io.netty.handler.codec.compression.ZlibCodecFactory;
import io.netty.handler.codec.http.websocketx.extensions.WebSocketClientExtension;
import io.netty.handler.codec.http.websocketx.extensions.WebSocketClientExtensionHandshaker;
import io.netty.handler.codec.http.websocketx.extensions.WebSocketExtensionData;
import io.netty.handler.codec.http.websocketx.extensions.WebSocketExtensionDecoder;
import io.netty.handler.codec.http.websocketx.extensions.WebSocketExtensionEncoder;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

public final class PerMessageDeflateClientExtensionHandshaker implements WebSocketClientExtensionHandshaker {
   private final boolean allowClientNoContext;
   private final boolean allowClientWindowSize;
   private final int compressionLevel;
   private final boolean requestedServerNoContext;
   private final int requestedServerWindowSize;

   public PerMessageDeflateClientExtensionHandshaker() {
      this(6, ZlibCodecFactory.isSupportingWindowSizeAndMemLevel(), 15, false, false);
   }

   public PerMessageDeflateClientExtensionHandshaker(int var1, boolean var2, int var3, boolean var4, boolean var5) {
      StringBuilder var6;
      if (var3 <= 15 && var3 >= 8) {
         if (var1 >= 0 && var1 <= 9) {
            this.compressionLevel = var1;
            this.allowClientWindowSize = var2;
            this.requestedServerWindowSize = var3;
            this.allowClientNoContext = var4;
            this.requestedServerNoContext = var5;
         } else {
            var6 = new StringBuilder();
            var6.append("compressionLevel: ");
            var6.append(var1);
            var6.append(" (expected: 0-9)");
            throw new IllegalArgumentException(var6.toString());
         }
      } else {
         var6 = new StringBuilder();
         var6.append("requestedServerWindowSize: ");
         var6.append(var3);
         var6.append(" (expected: 8-15)");
         throw new IllegalArgumentException(var6.toString());
      }
   }

   public WebSocketClientExtension handshakeExtension(WebSocketExtensionData var1) {
      if (!"permessage-deflate".equals(var1.name())) {
         return null;
      } else {
         Iterator var10 = var1.parameters().entrySet().iterator();
         boolean var7 = false;
         boolean var3 = true;
         boolean var9 = false;
         int var2 = 15;
         boolean var8 = false;
         int var4 = 15;

         while(var3 && var10.hasNext()) {
            Map.Entry var11 = (Map.Entry)var10.next();
            int var5;
            if ("client_max_window_bits".equalsIgnoreCase((String)var11.getKey())) {
               var5 = var2;
               if (this.allowClientWindowSize) {
                  var4 = Integer.parseInt((String)var11.getValue());
                  continue;
               }
            } else if ("server_max_window_bits".equalsIgnoreCase((String)var11.getKey())) {
               int var6 = Integer.parseInt((String)var11.getValue());
               var5 = var6;
               if (var4 <= 15) {
                  var2 = var6;
                  if (var4 >= 8) {
                     continue;
                  }

                  var5 = var6;
               }
            } else if ("client_no_context_takeover".equalsIgnoreCase((String)var11.getKey())) {
               var5 = var2;
               if (this.allowClientNoContext) {
                  var8 = true;
                  continue;
               }
            } else {
               var5 = var2;
               if ("server_no_context_takeover".equalsIgnoreCase((String)var11.getKey())) {
                  var5 = var2;
                  if (this.requestedServerNoContext) {
                     var9 = true;
                     continue;
                  }
               }
            }

            var3 = false;
            var2 = var5;
         }

         boolean var12;
         if (this.requestedServerNoContext) {
            var12 = var7;
            if (!var9) {
               return var12 ? new PermessageDeflateExtension(this, var9, var2, var8, var4) : null;
            }
         }

         if (this.requestedServerWindowSize != var2) {
            var12 = var7;
         } else {
            var12 = var3;
         }

         return var12 ? new PermessageDeflateExtension(this, var9, var2, var8, var4) : null;
      }
   }

   public WebSocketExtensionData newRequestData() {
      HashMap var2 = new HashMap(4);
      if (this.requestedServerWindowSize != 15) {
         var2.put("server_no_context_takeover", (Object)null);
      }

      if (this.allowClientNoContext) {
         var2.put("client_no_context_takeover", (Object)null);
      }

      int var1 = this.requestedServerWindowSize;
      if (var1 != 15) {
         var2.put("server_max_window_bits", Integer.toString(var1));
      }

      if (this.allowClientWindowSize) {
         var2.put("client_max_window_bits", (Object)null);
      }

      return new WebSocketExtensionData("permessage-deflate", var2);
   }

   private final class PermessageDeflateExtension implements WebSocketClientExtension {
      private final boolean clientNoContext;
      private final int clientWindowSize;
      private final boolean serverNoContext;
      private final int serverWindowSize;
      final PerMessageDeflateClientExtensionHandshaker this$0;

      public PermessageDeflateExtension(PerMessageDeflateClientExtensionHandshaker var1, boolean var2, int var3, boolean var4, int var5) {
         this.this$0 = var1;
         this.serverNoContext = var2;
         this.serverWindowSize = var3;
         this.clientNoContext = var4;
         this.clientWindowSize = var5;
      }

      public WebSocketExtensionDecoder newExtensionDecoder() {
         return new PerMessageDeflateDecoder(this.clientNoContext);
      }

      public WebSocketExtensionEncoder newExtensionEncoder() {
         return new PerMessageDeflateEncoder(this.this$0.compressionLevel, this.serverWindowSize, this.serverNoContext);
      }

      public int rsv() {
         return 4;
      }
   }
}
