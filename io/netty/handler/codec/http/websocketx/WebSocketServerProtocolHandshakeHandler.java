package io.netty.handler.codec.http.websocketx;

import io.netty.channel.ChannelFuture;
import io.netty.channel.ChannelFutureListener;
import io.netty.channel.ChannelHandler;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelInboundHandlerAdapter;
import io.netty.channel.ChannelPipeline;
import io.netty.handler.codec.http.DefaultFullHttpResponse;
import io.netty.handler.codec.http.FullHttpRequest;
import io.netty.handler.codec.http.HttpHeaderNames;
import io.netty.handler.codec.http.HttpMethod;
import io.netty.handler.codec.http.HttpRequest;
import io.netty.handler.codec.http.HttpResponse;
import io.netty.handler.codec.http.HttpResponseStatus;
import io.netty.handler.codec.http.HttpUtil;
import io.netty.handler.codec.http.HttpVersion;
import io.netty.handler.ssl.SslHandler;

class WebSocketServerProtocolHandshakeHandler extends ChannelInboundHandlerAdapter {
   private final boolean allowExtensions;
   private final boolean allowMaskMismatch;
   private final boolean checkStartsWith;
   private final int maxFramePayloadSize;
   private final String subprotocols;
   private final String websocketPath;

   WebSocketServerProtocolHandshakeHandler(String var1, String var2, boolean var3, int var4, boolean var5) {
      this(var1, var2, var3, var4, var5, false);
   }

   WebSocketServerProtocolHandshakeHandler(String var1, String var2, boolean var3, int var4, boolean var5, boolean var6) {
      this.websocketPath = var1;
      this.subprotocols = var2;
      this.allowExtensions = var3;
      this.maxFramePayloadSize = var4;
      this.allowMaskMismatch = var5;
      this.checkStartsWith = var6;
   }

   private static String getWebSocketLocation(ChannelPipeline var0, HttpRequest var1, String var2) {
      String var4;
      if (var0.get(SslHandler.class) != null) {
         var4 = "wss";
      } else {
         var4 = "ws";
      }

      String var3 = var1.headers().get((CharSequence)HttpHeaderNames.HOST);
      StringBuilder var5 = new StringBuilder();
      var5.append(var4);
      var5.append("://");
      var5.append(var3);
      var5.append(var2);
      return var5.toString();
   }

   private boolean isNotWebSocketPath(FullHttpRequest var1) {
      boolean var3 = this.checkStartsWith;
      boolean var2 = true;
      String var4 = var1.uri();
      if (var3) {
         if (!var4.startsWith(this.websocketPath)) {
            return var2;
         }
      } else if (!var4.equals(this.websocketPath)) {
         return var2;
      }

      var2 = false;
      return var2;
   }

   private static void sendHttpResponse(ChannelHandlerContext var0, HttpRequest var1, HttpResponse var2) {
      ChannelFuture var3 = var0.channel().writeAndFlush(var2);
      if (!HttpUtil.isKeepAlive(var1) || var2.status().code() != 200) {
         var3.addListener(ChannelFutureListener.CLOSE);
      }

   }

   public void channelRead(ChannelHandlerContext var1, Object var2) throws Exception {
      FullHttpRequest var3 = (FullHttpRequest)var2;
      if (this.isNotWebSocketPath(var3)) {
         var1.fireChannelRead(var2);
      } else {
         Throwable var10000;
         label203: {
            boolean var10001;
            label198: {
               try {
                  if (var3.method() == HttpMethod.GET) {
                     break label198;
                  }

                  DefaultFullHttpResponse var27 = new DefaultFullHttpResponse(HttpVersion.HTTP_1_1, HttpResponseStatus.FORBIDDEN);
                  sendHttpResponse(var1, var3, var27);
               } catch (Throwable var25) {
                  var10000 = var25;
                  var10001 = false;
                  break label203;
               }

               var3.release();
               return;
            }

            WebSocketServerHandshaker var4;
            try {
               WebSocketServerHandshakerFactory var28 = new WebSocketServerHandshakerFactory(getWebSocketLocation(var1.pipeline(), var3, this.websocketPath), this.subprotocols, this.allowExtensions, this.maxFramePayloadSize, this.allowMaskMismatch);
               var4 = var28.newHandshaker(var3);
            } catch (Throwable var24) {
               var10000 = var24;
               var10001 = false;
               break label203;
            }

            if (var4 == null) {
               try {
                  WebSocketServerHandshakerFactory.sendUnsupportedVersionResponse(var1.channel());
               } catch (Throwable var23) {
                  var10000 = var23;
                  var10001 = false;
                  break label203;
               }
            } else {
               try {
                  ChannelFuture var5 = var4.handshake(var1.channel(), var3);
                  ChannelFutureListener var29 = new ChannelFutureListener(this, var1, var3, var4) {
                     final WebSocketServerProtocolHandshakeHandler this$0;
                     final ChannelHandlerContext val$ctx;
                     final WebSocketServerHandshaker val$handshaker;
                     final FullHttpRequest val$req;

                     {
                        this.this$0 = var1;
                        this.val$ctx = var2;
                        this.val$req = var3;
                        this.val$handshaker = var4;
                     }

                     public void operationComplete(ChannelFuture var1) throws Exception {
                        if (!var1.isSuccess()) {
                           this.val$ctx.fireExceptionCaught(var1.cause());
                        } else {
                           this.val$ctx.fireUserEventTriggered(WebSocketServerProtocolHandler.ServerHandshakeStateEvent.HANDSHAKE_COMPLETE);
                           this.val$ctx.fireUserEventTriggered(new WebSocketServerProtocolHandler.HandshakeComplete(this.val$req.uri(), this.val$req.headers(), this.val$handshaker.selectedSubprotocol()));
                        }

                     }
                  };
                  var5.addListener(var29);
                  WebSocketServerProtocolHandler.setHandshaker(var1.channel(), var4);
                  var1.pipeline().replace((ChannelHandler)this, "WS403Responder", WebSocketServerProtocolHandler.forbiddenHttpRequestResponder());
               } catch (Throwable var22) {
                  var10000 = var22;
                  var10001 = false;
                  break label203;
               }
            }

            var3.release();
            return;
         }

         Throwable var26 = var10000;
         var3.release();
         throw var26;
      }
   }
}
