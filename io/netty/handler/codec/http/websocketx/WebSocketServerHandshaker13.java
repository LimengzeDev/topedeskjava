package io.netty.handler.codec.http.websocketx;

import io.netty.handler.codec.http.DefaultFullHttpResponse;
import io.netty.handler.codec.http.FullHttpRequest;
import io.netty.handler.codec.http.FullHttpResponse;
import io.netty.handler.codec.http.HttpHeaderNames;
import io.netty.handler.codec.http.HttpHeaderValues;
import io.netty.handler.codec.http.HttpHeaders;
import io.netty.handler.codec.http.HttpResponseStatus;
import io.netty.handler.codec.http.HttpVersion;
import io.netty.util.CharsetUtil;

public class WebSocketServerHandshaker13 extends WebSocketServerHandshaker {
   public static final String WEBSOCKET_13_ACCEPT_GUID = "258EAFA5-E914-47DA-95CA-C5AB0DC85B11";
   private final boolean allowExtensions;
   private final boolean allowMaskMismatch;

   public WebSocketServerHandshaker13(String var1, String var2, boolean var3, int var4) {
      this(var1, var2, var3, var4, false);
   }

   public WebSocketServerHandshaker13(String var1, String var2, boolean var3, int var4, boolean var5) {
      super(WebSocketVersion.V13, var1, var2, var4);
      this.allowExtensions = var3;
      this.allowMaskMismatch = var5;
   }

   protected FullHttpResponse newHandshakeResponse(FullHttpRequest var1, HttpHeaders var2) {
      DefaultFullHttpResponse var3 = new DefaultFullHttpResponse(HttpVersion.HTTP_1_1, HttpResponseStatus.SWITCHING_PROTOCOLS);
      if (var2 != null) {
         var3.headers().add(var2);
      }

      String var6 = var1.headers().get((CharSequence)HttpHeaderNames.SEC_WEBSOCKET_KEY);
      if (var6 != null) {
         StringBuilder var4 = new StringBuilder();
         var4.append(var6);
         var4.append("258EAFA5-E914-47DA-95CA-C5AB0DC85B11");
         String var7 = WebSocketUtil.base64(WebSocketUtil.sha1(var4.toString().getBytes(CharsetUtil.US_ASCII)));
         if (logger.isDebugEnabled()) {
            logger.debug("WebSocket version 13 server handshake key: {}, response: {}", var6, var7);
         }

         var3.headers().add((CharSequence)HttpHeaderNames.UPGRADE, (Object)HttpHeaderValues.WEBSOCKET);
         var3.headers().add((CharSequence)HttpHeaderNames.CONNECTION, (Object)HttpHeaderValues.UPGRADE);
         var3.headers().add((CharSequence)HttpHeaderNames.SEC_WEBSOCKET_ACCEPT, (Object)var7);
         String var5 = var1.headers().get((CharSequence)HttpHeaderNames.SEC_WEBSOCKET_PROTOCOL);
         if (var5 != null) {
            var6 = this.selectSubprotocol(var5);
            if (var6 == null) {
               if (logger.isDebugEnabled()) {
                  logger.debug("Requested subprotocol(s) not supported: {}", (Object)var5);
               }
            } else {
               var3.headers().add((CharSequence)HttpHeaderNames.SEC_WEBSOCKET_PROTOCOL, (Object)var6);
            }
         }

         return var3;
      } else {
         throw new WebSocketHandshakeException("not a WebSocket request: missing key");
      }
   }

   protected WebSocketFrameEncoder newWebSocketEncoder() {
      return new WebSocket13FrameEncoder(false);
   }

   protected WebSocketFrameDecoder newWebsocketDecoder() {
      return new WebSocket13FrameDecoder(true, this.allowExtensions, this.maxFramePayloadLength(), this.allowMaskMismatch);
   }
}
