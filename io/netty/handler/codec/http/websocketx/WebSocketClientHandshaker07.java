package io.netty.handler.codec.http.websocketx;

import io.netty.handler.codec.http.DefaultFullHttpRequest;
import io.netty.handler.codec.http.FullHttpRequest;
import io.netty.handler.codec.http.FullHttpResponse;
import io.netty.handler.codec.http.HttpHeaderNames;
import io.netty.handler.codec.http.HttpHeaderValues;
import io.netty.handler.codec.http.HttpHeaders;
import io.netty.handler.codec.http.HttpMethod;
import io.netty.handler.codec.http.HttpResponseStatus;
import io.netty.handler.codec.http.HttpVersion;
import io.netty.util.CharsetUtil;
import io.netty.util.internal.logging.InternalLogger;
import io.netty.util.internal.logging.InternalLoggerFactory;
import java.net.URI;

public class WebSocketClientHandshaker07 extends WebSocketClientHandshaker {
   public static final String MAGIC_GUID = "258EAFA5-E914-47DA-95CA-C5AB0DC85B11";
   private static final InternalLogger logger = InternalLoggerFactory.getInstance(WebSocketClientHandshaker07.class);
   private final boolean allowExtensions;
   private final boolean allowMaskMismatch;
   private String expectedChallengeResponseString;
   private final boolean performMasking;

   public WebSocketClientHandshaker07(URI var1, WebSocketVersion var2, String var3, boolean var4, HttpHeaders var5, int var6) {
      this(var1, var2, var3, var4, var5, var6, true, false);
   }

   public WebSocketClientHandshaker07(URI var1, WebSocketVersion var2, String var3, boolean var4, HttpHeaders var5, int var6, boolean var7, boolean var8) {
      super(var1, var2, var3, var5, var6);
      this.allowExtensions = var4;
      this.performMasking = var7;
      this.allowMaskMismatch = var8;
   }

   protected FullHttpRequest newHandshakeRequest() {
      URI var1 = this.uri();
      String var3 = rawPath(var1);
      String var2 = WebSocketUtil.base64(WebSocketUtil.randomBytes(16));
      StringBuilder var4 = new StringBuilder();
      var4.append(var2);
      var4.append("258EAFA5-E914-47DA-95CA-C5AB0DC85B11");
      this.expectedChallengeResponseString = WebSocketUtil.base64(WebSocketUtil.sha1(var4.toString().getBytes(CharsetUtil.US_ASCII)));
      InternalLogger var7 = logger;
      if (var7.isDebugEnabled()) {
         var7.debug("WebSocket version 07 client handshake key: {}, expected response: {}", var2, this.expectedChallengeResponseString);
      }

      DefaultFullHttpRequest var8 = new DefaultFullHttpRequest(HttpVersion.HTTP_1_1, HttpMethod.GET, var3);
      HttpHeaders var6 = var8.headers();
      var6.add((CharSequence)HttpHeaderNames.UPGRADE, (Object)HttpHeaderValues.WEBSOCKET).add((CharSequence)HttpHeaderNames.CONNECTION, (Object)HttpHeaderValues.UPGRADE).add((CharSequence)HttpHeaderNames.SEC_WEBSOCKET_KEY, (Object)var2).add((CharSequence)HttpHeaderNames.HOST, (Object)websocketHostValue(var1)).add((CharSequence)HttpHeaderNames.SEC_WEBSOCKET_ORIGIN, (Object)websocketOriginValue(var1));
      String var5 = this.expectedSubprotocol();
      if (var5 != null && !var5.isEmpty()) {
         var6.add((CharSequence)HttpHeaderNames.SEC_WEBSOCKET_PROTOCOL, (Object)var5);
      }

      var6.add((CharSequence)HttpHeaderNames.SEC_WEBSOCKET_VERSION, (Object)"7");
      if (this.customHeaders != null) {
         var6.add(this.customHeaders);
      }

      return var8;
   }

   protected WebSocketFrameEncoder newWebSocketEncoder() {
      return new WebSocket07FrameEncoder(this.performMasking);
   }

   protected WebSocketFrameDecoder newWebsocketDecoder() {
      return new WebSocket07FrameDecoder(false, this.allowExtensions, this.maxFramePayloadLength(), this.allowMaskMismatch);
   }

   protected void verify(FullHttpResponse var1) {
      HttpResponseStatus var3 = HttpResponseStatus.SWITCHING_PROTOCOLS;
      HttpHeaders var2 = var1.headers();
      StringBuilder var6;
      if (var1.status().equals(var3)) {
         String var4 = var2.get((CharSequence)HttpHeaderNames.UPGRADE);
         if (HttpHeaderValues.WEBSOCKET.contentEqualsIgnoreCase(var4)) {
            if (var2.containsValue(HttpHeaderNames.CONNECTION, HttpHeaderValues.UPGRADE, true)) {
               var4 = var2.get((CharSequence)HttpHeaderNames.SEC_WEBSOCKET_ACCEPT);
               if (var4 == null || !var4.equals(this.expectedChallengeResponseString)) {
                  throw new WebSocketHandshakeException(String.format("Invalid challenge. Actual: %s. Expected: %s", var4, this.expectedChallengeResponseString));
               }
            } else {
               StringBuilder var5 = new StringBuilder();
               var5.append("Invalid handshake response connection: ");
               var5.append(var2.get((CharSequence)HttpHeaderNames.CONNECTION));
               throw new WebSocketHandshakeException(var5.toString());
            }
         } else {
            var6 = new StringBuilder();
            var6.append("Invalid handshake response upgrade: ");
            var6.append(var4);
            throw new WebSocketHandshakeException(var6.toString());
         }
      } else {
         var6 = new StringBuilder();
         var6.append("Invalid handshake response getStatus: ");
         var6.append(var1.status());
         throw new WebSocketHandshakeException(var6.toString());
      }
   }
}
