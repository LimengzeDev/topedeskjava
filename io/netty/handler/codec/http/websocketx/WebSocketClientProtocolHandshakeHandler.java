package io.netty.handler.codec.http.websocketx;

import io.netty.channel.ChannelFuture;
import io.netty.channel.ChannelFutureListener;
import io.netty.channel.ChannelHandler;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelInboundHandlerAdapter;
import io.netty.handler.codec.http.FullHttpResponse;

class WebSocketClientProtocolHandshakeHandler extends ChannelInboundHandlerAdapter {
   private final WebSocketClientHandshaker handshaker;

   WebSocketClientProtocolHandshakeHandler(WebSocketClientHandshaker var1) {
      this.handshaker = var1;
   }

   public void channelActive(ChannelHandlerContext var1) throws Exception {
      super.channelActive(var1);
      this.handshaker.handshake(var1.channel()).addListener(new ChannelFutureListener(this, var1) {
         final WebSocketClientProtocolHandshakeHandler this$0;
         final ChannelHandlerContext val$ctx;

         {
            this.this$0 = var1;
            this.val$ctx = var2;
         }

         public void operationComplete(ChannelFuture var1) throws Exception {
            if (!var1.isSuccess()) {
               this.val$ctx.fireExceptionCaught(var1.cause());
            } else {
               this.val$ctx.fireUserEventTriggered(WebSocketClientProtocolHandler.ClientHandshakeStateEvent.HANDSHAKE_ISSUED);
            }

         }
      });
   }

   public void channelRead(ChannelHandlerContext var1, Object var2) throws Exception {
      if (!(var2 instanceof FullHttpResponse)) {
         var1.fireChannelRead(var2);
      } else {
         FullHttpResponse var6 = (FullHttpResponse)var2;

         try {
            if (this.handshaker.isHandshakeComplete()) {
               IllegalStateException var5 = new IllegalStateException("WebSocketClientHandshaker should have been non finished yet");
               throw var5;
            }

            this.handshaker.finishHandshake(var1.channel(), var6);
            var1.fireUserEventTriggered(WebSocketClientProtocolHandler.ClientHandshakeStateEvent.HANDSHAKE_COMPLETE);
            var1.pipeline().remove((ChannelHandler)this);
         } finally {
            var6.release();
         }

      }
   }
}
