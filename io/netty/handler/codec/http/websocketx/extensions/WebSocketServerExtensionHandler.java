package io.netty.handler.codec.http.websocketx.extensions;

import io.netty.channel.ChannelDuplexHandler;
import io.netty.channel.ChannelFuture;
import io.netty.channel.ChannelFutureListener;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelPromise;
import io.netty.handler.codec.http.HttpHeaderNames;
import io.netty.handler.codec.http.HttpRequest;
import io.netty.handler.codec.http.HttpResponse;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;

public class WebSocketServerExtensionHandler extends ChannelDuplexHandler {
   private final List<WebSocketServerExtensionHandshaker> extensionHandshakers;
   private List<WebSocketServerExtension> validExtensions;

   public WebSocketServerExtensionHandler(WebSocketServerExtensionHandshaker... var1) {
      Objects.requireNonNull(var1, "extensionHandshakers");
      if (var1.length != 0) {
         this.extensionHandshakers = Arrays.asList(var1);
      } else {
         throw new IllegalArgumentException("extensionHandshakers must contains at least one handshaker");
      }
   }

   public void channelRead(ChannelHandlerContext var1, Object var2) throws Exception {
      if (var2 instanceof HttpRequest) {
         HttpRequest var4 = (HttpRequest)var2;
         if (WebSocketExtensionUtil.isWebsocketUpgrade(var4.headers())) {
            String var8 = var4.headers().getAsString(HttpHeaderNames.SEC_WEBSOCKET_EXTENSIONS);
            if (var8 != null) {
               List var9 = WebSocketExtensionUtil.extractExtensions(var8);
               int var3 = 0;
               Iterator var5 = var9.iterator();

               while(var5.hasNext()) {
                  WebSocketExtensionData var7 = (WebSocketExtensionData)var5.next();
                  Iterator var6 = this.extensionHandshakers.iterator();

                  WebSocketServerExtension var10;
                  for(var10 = null; var10 == null && var6.hasNext(); var10 = ((WebSocketServerExtensionHandshaker)var6.next()).handshakeExtension(var7)) {
                  }

                  if (var10 != null && (var10.rsv() & var3) == 0) {
                     if (this.validExtensions == null) {
                        this.validExtensions = new ArrayList(1);
                     }

                     var3 |= var10.rsv();
                     this.validExtensions.add(var10);
                  }
               }
            }
         }
      }

      super.channelRead(var1, var2);
   }

   public void write(ChannelHandlerContext var1, Object var2, ChannelPromise var3) throws Exception {
      if (var2 instanceof HttpResponse) {
         HttpResponse var6 = (HttpResponse)var2;
         if (WebSocketExtensionUtil.isWebsocketUpgrade(var6.headers()) && this.validExtensions != null) {
            String var4 = var6.headers().getAsString(HttpHeaderNames.SEC_WEBSOCKET_EXTENSIONS);

            WebSocketExtensionData var7;
            for(Iterator var5 = this.validExtensions.iterator(); var5.hasNext(); var4 = WebSocketExtensionUtil.appendExtension(var4, var7.name(), var7.parameters())) {
               var7 = ((WebSocketServerExtension)var5.next()).newReponseData();
            }

            var3.addListener(new ChannelFutureListener(this, var1) {
               final WebSocketServerExtensionHandler this$0;
               final ChannelHandlerContext val$ctx;

               {
                  this.this$0 = var1;
                  this.val$ctx = var2;
               }

               public void operationComplete(ChannelFuture var1) throws Exception {
                  if (var1.isSuccess()) {
                     Iterator var2 = this.this$0.validExtensions.iterator();

                     while(var2.hasNext()) {
                        WebSocketServerExtension var3 = (WebSocketServerExtension)var2.next();
                        WebSocketExtensionDecoder var4 = var3.newExtensionDecoder();
                        WebSocketExtensionEncoder var5 = var3.newExtensionEncoder();
                        this.val$ctx.pipeline().addAfter(this.val$ctx.name(), var4.getClass().getName(), var4);
                        this.val$ctx.pipeline().addAfter(this.val$ctx.name(), var5.getClass().getName(), var5);
                     }
                  }

                  this.val$ctx.pipeline().remove(this.val$ctx.name());
               }
            });
            if (var4 != null) {
               var6.headers().set((CharSequence)HttpHeaderNames.SEC_WEBSOCKET_EXTENSIONS, (Object)var4);
            }
         }
      }

      super.write(var1, var2, var3);
   }
}
