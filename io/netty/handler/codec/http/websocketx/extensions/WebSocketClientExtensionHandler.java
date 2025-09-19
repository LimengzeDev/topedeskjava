package io.netty.handler.codec.http.websocketx.extensions;

import io.netty.channel.ChannelDuplexHandler;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelPromise;
import io.netty.handler.codec.CodecException;
import io.netty.handler.codec.http.HttpHeaderNames;
import io.netty.handler.codec.http.HttpRequest;
import io.netty.handler.codec.http.HttpResponse;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;

public class WebSocketClientExtensionHandler extends ChannelDuplexHandler {
   private final List<WebSocketClientExtensionHandshaker> extensionHandshakers;

   public WebSocketClientExtensionHandler(WebSocketClientExtensionHandshaker... var1) {
      Objects.requireNonNull(var1, "extensionHandshakers");
      if (var1.length != 0) {
         this.extensionHandshakers = Arrays.asList(var1);
      } else {
         throw new IllegalArgumentException("extensionHandshakers must contains at least one handshaker");
      }
   }

   public void channelRead(ChannelHandlerContext var1, Object var2) throws Exception {
      if (var2 instanceof HttpResponse) {
         HttpResponse var4 = (HttpResponse)var2;
         if (WebSocketExtensionUtil.isWebsocketUpgrade(var4.headers())) {
            String var5 = var4.headers().getAsString(HttpHeaderNames.SEC_WEBSOCKET_EXTENSIONS);
            if (var5 != null) {
               List var11 = WebSocketExtensionUtil.extractExtensions(var5);
               ArrayList var6 = new ArrayList(var11.size());
               int var3 = 0;
               Iterator var7 = var11.iterator();

               label50:
               while(true) {
                  if (!var7.hasNext()) {
                     Iterator var13 = var6.iterator();

                     while(true) {
                        if (!var13.hasNext()) {
                           break label50;
                        }

                        WebSocketClientExtension var15 = (WebSocketClientExtension)var13.next();
                        WebSocketExtensionDecoder var14 = var15.newExtensionDecoder();
                        WebSocketExtensionEncoder var16 = var15.newExtensionEncoder();
                        var1.pipeline().addAfter(var1.name(), var14.getClass().getName(), var14);
                        var1.pipeline().addAfter(var1.name(), var16.getClass().getName(), var16);
                     }
                  }

                  WebSocketExtensionData var8 = (WebSocketExtensionData)var7.next();
                  Iterator var9 = this.extensionHandshakers.iterator();

                  WebSocketClientExtension var12;
                  for(var12 = null; var12 == null && var9.hasNext(); var12 = ((WebSocketClientExtensionHandshaker)var9.next()).handshakeExtension(var8)) {
                  }

                  if (var12 == null || (var12.rsv() & var3) != 0) {
                     StringBuilder var10 = new StringBuilder();
                     var10.append("invalid WebSocket Extension handshake for \"");
                     var10.append(var5);
                     var10.append('"');
                     throw new CodecException(var10.toString());
                  }

                  var3 |= var12.rsv();
                  var6.add(var12);
               }
            }

            var1.pipeline().remove(var1.name());
         }
      }

      super.channelRead(var1, var2);
   }

   public void write(ChannelHandlerContext var1, Object var2, ChannelPromise var3) throws Exception {
      if (var2 instanceof HttpRequest) {
         HttpRequest var5 = (HttpRequest)var2;
         if (WebSocketExtensionUtil.isWebsocketUpgrade(var5.headers())) {
            String var4 = var5.headers().getAsString(HttpHeaderNames.SEC_WEBSOCKET_EXTENSIONS);

            WebSocketExtensionData var7;
            for(Iterator var6 = this.extensionHandshakers.iterator(); var6.hasNext(); var4 = WebSocketExtensionUtil.appendExtension(var4, var7.name(), var7.parameters())) {
               var7 = ((WebSocketClientExtensionHandshaker)var6.next()).newRequestData();
            }

            var5.headers().set((CharSequence)HttpHeaderNames.SEC_WEBSOCKET_EXTENSIONS, (Object)var4);
         }
      }

      super.write(var1, var2, var3);
   }
}
