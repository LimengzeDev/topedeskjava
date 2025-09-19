package io.netty.handler.codec.http.websocketx;

import io.netty.buffer.ByteBuf;
import io.netty.buffer.Unpooled;
import io.netty.channel.Channel;
import io.netty.channel.ChannelFuture;
import io.netty.channel.ChannelPromise;
import io.netty.handler.codec.http.DefaultFullHttpResponse;
import io.netty.handler.codec.http.FullHttpRequest;
import io.netty.handler.codec.http.FullHttpResponse;
import io.netty.handler.codec.http.HttpHeaderNames;
import io.netty.handler.codec.http.HttpHeaderValues;
import io.netty.handler.codec.http.HttpHeaders;
import io.netty.handler.codec.http.HttpResponseStatus;
import io.netty.handler.codec.http.HttpVersion;
import io.netty.util.AsciiString;
import java.util.regex.Pattern;

public class WebSocketServerHandshaker00 extends WebSocketServerHandshaker {
   private static final Pattern BEGINNING_DIGIT = Pattern.compile("[^0-9]");
   private static final Pattern BEGINNING_SPACE = Pattern.compile("[^ ]");

   public WebSocketServerHandshaker00(String var1, String var2, int var3) {
      super(WebSocketVersion.V00, var1, var2, var3);
   }

   public ChannelFuture close(Channel var1, CloseWebSocketFrame var2, ChannelPromise var3) {
      return var1.writeAndFlush(var2, var3);
   }

   protected FullHttpResponse newHandshakeResponse(FullHttpRequest var1, HttpHeaders var2) {
      HttpHeaders var8 = var1.headers();
      AsciiString var9 = HttpHeaderNames.CONNECTION;
      AsciiString var7 = HttpHeaderValues.UPGRADE;
      boolean var3 = true;
      if (var8.containsValue(var9, var7, true) && HttpHeaderValues.WEBSOCKET.contentEqualsIgnoreCase(var1.headers().get((CharSequence)HttpHeaderNames.UPGRADE))) {
         if (!var1.headers().contains((CharSequence)HttpHeaderNames.SEC_WEBSOCKET_KEY1) || !var1.headers().contains((CharSequence)HttpHeaderNames.SEC_WEBSOCKET_KEY2)) {
            var3 = false;
         }

         HttpVersion var16 = HttpVersion.HTTP_1_1;
         String var15;
         if (var3) {
            var15 = "WebSocket Protocol Handshake";
         } else {
            var15 = "Web Socket Protocol Handshake";
         }

         DefaultFullHttpResponse var17 = new DefaultFullHttpResponse(var16, new HttpResponseStatus(101, var15));
         if (var2 != null) {
            var17.headers().add(var2);
         }

         var17.headers().add((CharSequence)HttpHeaderNames.UPGRADE, (Object)HttpHeaderValues.WEBSOCKET);
         var17.headers().add((CharSequence)HttpHeaderNames.CONNECTION, (Object)HttpHeaderValues.UPGRADE);
         if (var3) {
            var17.headers().add((CharSequence)HttpHeaderNames.SEC_WEBSOCKET_ORIGIN, (Object)var1.headers().get((CharSequence)HttpHeaderNames.ORIGIN));
            var17.headers().add((CharSequence)HttpHeaderNames.SEC_WEBSOCKET_LOCATION, (Object)this.uri());
            String var18 = var1.headers().get((CharSequence)HttpHeaderNames.SEC_WEBSOCKET_PROTOCOL);
            String var13;
            if (var18 != null) {
               var13 = this.selectSubprotocol(var18);
               if (var13 == null) {
                  if (logger.isDebugEnabled()) {
                     logger.debug("Requested subprotocol(s) not supported: {}", (Object)var18);
                  }
               } else {
                  var17.headers().add((CharSequence)HttpHeaderNames.SEC_WEBSOCKET_PROTOCOL, (Object)var13);
               }
            }

            var13 = var1.headers().get((CharSequence)HttpHeaderNames.SEC_WEBSOCKET_KEY1);
            String var20 = var1.headers().get((CharSequence)HttpHeaderNames.SEC_WEBSOCKET_KEY2);
            Pattern var19 = BEGINNING_DIGIT;
            long var5 = Long.parseLong(var19.matcher(var13).replaceAll(""));
            Pattern var10 = BEGINNING_SPACE;
            int var4 = (int)(var5 / (long)var10.matcher(var13).replaceAll("").length());
            int var14 = (int)(Long.parseLong(var19.matcher(var20).replaceAll("")) / (long)var10.matcher(var20).replaceAll("").length());
            var5 = var1.content().readLong();
            ByteBuf var11 = Unpooled.buffer(16);
            var11.writeInt(var4);
            var11.writeInt(var14);
            var11.writeLong(var5);
            var17.content().writeBytes(WebSocketUtil.md5(var11.array()));
         } else {
            var17.headers().add((CharSequence)HttpHeaderNames.WEBSOCKET_ORIGIN, (Object)var1.headers().get((CharSequence)HttpHeaderNames.ORIGIN));
            var17.headers().add((CharSequence)HttpHeaderNames.WEBSOCKET_LOCATION, (Object)this.uri());
            String var12 = var1.headers().get((CharSequence)HttpHeaderNames.WEBSOCKET_PROTOCOL);
            if (var12 != null) {
               var17.headers().add((CharSequence)HttpHeaderNames.WEBSOCKET_PROTOCOL, (Object)this.selectSubprotocol(var12));
            }
         }

         return var17;
      } else {
         throw new WebSocketHandshakeException("not a WebSocket handshake request: missing upgrade");
      }
   }

   protected WebSocketFrameEncoder newWebSocketEncoder() {
      return new WebSocket00FrameEncoder();
   }

   protected WebSocketFrameDecoder newWebsocketDecoder() {
      return new WebSocket00FrameDecoder(this.maxFramePayloadLength());
   }
}
