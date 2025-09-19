package io.netty.handler.codec.http.websocketx.extensions.compression;

import io.netty.handler.codec.compression.ZlibCodecFactory;
import io.netty.handler.codec.http.websocketx.extensions.WebSocketExtensionData;
import io.netty.handler.codec.http.websocketx.extensions.WebSocketExtensionDecoder;
import io.netty.handler.codec.http.websocketx.extensions.WebSocketExtensionEncoder;
import io.netty.handler.codec.http.websocketx.extensions.WebSocketServerExtension;
import io.netty.handler.codec.http.websocketx.extensions.WebSocketServerExtensionHandshaker;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

public final class PerMessageDeflateServerExtensionHandshaker implements WebSocketServerExtensionHandshaker {
   static final String CLIENT_MAX_WINDOW = "client_max_window_bits";
   static final String CLIENT_NO_CONTEXT = "client_no_context_takeover";
   public static final int MAX_WINDOW_SIZE = 15;
   public static final int MIN_WINDOW_SIZE = 8;
   static final String PERMESSAGE_DEFLATE_EXTENSION = "permessage-deflate";
   static final String SERVER_MAX_WINDOW = "server_max_window_bits";
   static final String SERVER_NO_CONTEXT = "server_no_context_takeover";
   private final boolean allowServerNoContext;
   private final boolean allowServerWindowSize;
   private final int compressionLevel;
   private final boolean preferredClientNoContext;
   private final int preferredClientWindowSize;

   public PerMessageDeflateServerExtensionHandshaker() {
      this(6, ZlibCodecFactory.isSupportingWindowSizeAndMemLevel(), 15, false, false);
   }

   public PerMessageDeflateServerExtensionHandshaker(int var1, boolean var2, int var3, boolean var4, boolean var5) {
      StringBuilder var6;
      if (var3 <= 15 && var3 >= 8) {
         if (var1 >= 0 && var1 <= 9) {
            this.compressionLevel = var1;
            this.allowServerWindowSize = var2;
            this.preferredClientWindowSize = var3;
            this.allowServerNoContext = var4;
            this.preferredClientNoContext = var5;
         } else {
            var6 = new StringBuilder();
            var6.append("compressionLevel: ");
            var6.append(var1);
            var6.append(" (expected: 0-9)");
            throw new IllegalArgumentException(var6.toString());
         }
      } else {
         var6 = new StringBuilder();
         var6.append("preferredServerWindowSize: ");
         var6.append(var3);
         var6.append(" (expected: 8-15)");
         throw new IllegalArgumentException(var6.toString());
      }
   }

   public WebSocketServerExtension handshakeExtension(WebSocketExtensionData var1) {
      if (!"permessage-deflate".equals(var1.name())) {
         return null;
      } else {
         Iterator var10 = var1.parameters().entrySet().iterator();
         boolean var4 = true;
         boolean var8 = false;
         int var2 = 15;
         boolean var7 = false;
         int var3 = 15;

         while(var4 && var10.hasNext()) {
            Map.Entry var9 = (Map.Entry)var10.next();
            if ("client_max_window_bits".equalsIgnoreCase((String)var9.getKey())) {
               var3 = this.preferredClientWindowSize;
            } else {
               int var5;
               if ("server_max_window_bits".equalsIgnoreCase((String)var9.getKey())) {
                  var5 = var2;
                  if (this.allowServerWindowSize) {
                     int var6 = Integer.parseInt((String)var9.getValue());
                     var5 = var6;
                     if (var6 <= 15) {
                        var2 = var6;
                        if (var6 >= 8) {
                           continue;
                        }

                        var5 = var6;
                     }
                  }
               } else {
                  if ("client_no_context_takeover".equalsIgnoreCase((String)var9.getKey())) {
                     var7 = this.preferredClientNoContext;
                     continue;
                  }

                  var5 = var2;
                  if ("server_no_context_takeover".equalsIgnoreCase((String)var9.getKey())) {
                     var5 = var2;
                     if (this.allowServerNoContext) {
                        var8 = true;
                        continue;
                     }
                  }
               }

               var4 = false;
               var2 = var5;
            }
         }

         return var4 ? new PermessageDeflateExtension(this.compressionLevel, var8, var2, var7, var3) : null;
      }
   }

   private static class PermessageDeflateExtension implements WebSocketServerExtension {
      private final boolean clientNoContext;
      private final int clientWindowSize;
      private final int compressionLevel;
      private final boolean serverNoContext;
      private final int serverWindowSize;

      public PermessageDeflateExtension(int var1, boolean var2, int var3, boolean var4, int var5) {
         this.compressionLevel = var1;
         this.serverNoContext = var2;
         this.serverWindowSize = var3;
         this.clientNoContext = var4;
         this.clientWindowSize = var5;
      }

      public WebSocketExtensionDecoder newExtensionDecoder() {
         return new PerMessageDeflateDecoder(this.serverNoContext);
      }

      public WebSocketExtensionEncoder newExtensionEncoder() {
         return new PerMessageDeflateEncoder(this.compressionLevel, this.clientWindowSize, this.clientNoContext);
      }

      public WebSocketExtensionData newReponseData() {
         HashMap var2 = new HashMap(4);
         if (this.serverNoContext) {
            var2.put("server_no_context_takeover", (Object)null);
         }

         if (this.clientNoContext) {
            var2.put("client_no_context_takeover", (Object)null);
         }

         int var1 = this.serverWindowSize;
         if (var1 != 15) {
            var2.put("server_max_window_bits", Integer.toString(var1));
         }

         var1 = this.clientWindowSize;
         if (var1 != 15) {
            var2.put("client_max_window_bits", Integer.toString(var1));
         }

         return new WebSocketExtensionData("permessage-deflate", var2);
      }

      public int rsv() {
         return 4;
      }
   }
}
