package io.netty.handler.codec.http.websocketx;

import io.netty.buffer.ByteBuf;
import io.netty.buffer.Unpooled;
import io.netty.handler.codec.http.DefaultFullHttpRequest;
import io.netty.handler.codec.http.FullHttpRequest;
import io.netty.handler.codec.http.FullHttpResponse;
import io.netty.handler.codec.http.HttpHeaderNames;
import io.netty.handler.codec.http.HttpHeaderValues;
import io.netty.handler.codec.http.HttpHeaders;
import io.netty.handler.codec.http.HttpMethod;
import io.netty.handler.codec.http.HttpResponseStatus;
import io.netty.handler.codec.http.HttpVersion;
import io.netty.util.AsciiString;
import java.net.URI;
import java.nio.ByteBuffer;

public class WebSocketClientHandshaker00 extends WebSocketClientHandshaker {
   private static final AsciiString WEBSOCKET = AsciiString.cached("WebSocket");
   private ByteBuf expectedChallengeResponseBytes;

   public WebSocketClientHandshaker00(URI var1, WebSocketVersion var2, String var3, HttpHeaders var4, int var5) {
      super(var1, var2, var3, var4, var5);
   }

   private static String insertRandomCharacters(String var0) {
      int var2 = WebSocketUtil.randomNumber(1, 12);
      char[] var4 = new char[var2];
      int var1 = 0;

      while(true) {
         int var3;
         do {
            if (var1 >= var2) {
               for(var1 = 0; var1 < var2; ++var1) {
                  var3 = WebSocketUtil.randomNumber(0, var0.length());
                  String var5 = var0.substring(0, var3);
                  String var6 = var0.substring(var3);
                  StringBuilder var7 = new StringBuilder();
                  var7.append(var5);
                  var7.append(var4[var1]);
                  var7.append(var6);
                  var0 = var7.toString();
               }

               return var0;
            }

            var3 = (int)(Math.random() * 126.0 + 33.0);
         } while((33 >= var3 || var3 >= 47) && (58 >= var3 || var3 >= 126));

         var4[var1] = (char)var3;
         ++var1;
      }
   }

   private static String insertSpaces(String var0, int var1) {
      for(int var2 = 0; var2 < var1; ++var2) {
         int var3 = WebSocketUtil.randomNumber(1, var0.length() - 1);
         String var4 = var0.substring(0, var3);
         String var5 = var0.substring(var3);
         StringBuilder var6 = new StringBuilder();
         var6.append(var4);
         var6.append(' ');
         var6.append(var5);
         var0 = var6.toString();
      }

      return var0;
   }

   protected FullHttpRequest newHandshakeRequest() {
      int var1 = WebSocketUtil.randomNumber(1, 12);
      int var2 = WebSocketUtil.randomNumber(1, 12);
      int var4 = Integer.MAX_VALUE / var1;
      int var3 = Integer.MAX_VALUE / var2;
      var4 = WebSocketUtil.randomNumber(0, var4);
      var3 = WebSocketUtil.randomNumber(0, var3);
      String var5 = Integer.toString(var4 * var1);
      String var6 = Integer.toString(var3 * var2);
      var5 = insertRandomCharacters(var5);
      var6 = insertRandomCharacters(var6);
      var5 = insertSpaces(var5, var1);
      String var7 = insertSpaces(var6, var2);
      byte[] var11 = WebSocketUtil.randomBytes(8);
      ByteBuffer var8 = ByteBuffer.allocate(4);
      var8.putInt(var4);
      byte[] var12 = var8.array();
      ByteBuffer var9 = ByteBuffer.allocate(4);
      var9.putInt(var3);
      byte[] var14 = var9.array();
      byte[] var10 = new byte[16];
      System.arraycopy(var12, 0, var10, 0, 4);
      System.arraycopy(var14, 0, var10, 4, 4);
      System.arraycopy(var11, 0, var10, 8, 8);
      this.expectedChallengeResponseBytes = Unpooled.wrappedBuffer(WebSocketUtil.md5(var10));
      URI var13 = this.uri();
      String var15 = rawPath(var13);
      DefaultFullHttpRequest var17 = new DefaultFullHttpRequest(HttpVersion.HTTP_1_1, HttpMethod.GET, var15);
      HttpHeaders var16 = var17.headers();
      var16.add((CharSequence)HttpHeaderNames.UPGRADE, (Object)WEBSOCKET).add((CharSequence)HttpHeaderNames.CONNECTION, (Object)HttpHeaderValues.UPGRADE).add((CharSequence)HttpHeaderNames.HOST, (Object)websocketHostValue(var13)).add((CharSequence)HttpHeaderNames.ORIGIN, (Object)websocketOriginValue(var13)).add((CharSequence)HttpHeaderNames.SEC_WEBSOCKET_KEY1, (Object)var5).add((CharSequence)HttpHeaderNames.SEC_WEBSOCKET_KEY2, (Object)var7);
      var5 = this.expectedSubprotocol();
      if (var5 != null && !var5.isEmpty()) {
         var16.add((CharSequence)HttpHeaderNames.SEC_WEBSOCKET_PROTOCOL, (Object)var5);
      }

      if (this.customHeaders != null) {
         var16.add(this.customHeaders);
      }

      var16.set((CharSequence)HttpHeaderNames.CONTENT_LENGTH, (Object)var11.length);
      var17.content().writeBytes(var11);
      return var17;
   }

   protected WebSocketFrameEncoder newWebSocketEncoder() {
      return new WebSocket00FrameEncoder();
   }

   protected WebSocketFrameDecoder newWebsocketDecoder() {
      return new WebSocket00FrameDecoder(this.maxFramePayloadLength());
   }

   protected void verify(FullHttpResponse var1) {
      if (var1.status().equals(HttpResponseStatus.SWITCHING_PROTOCOLS)) {
         HttpHeaders var5 = var1.headers();
         String var3 = var5.get((CharSequence)HttpHeaderNames.UPGRADE);
         StringBuilder var4;
         if (WEBSOCKET.contentEqualsIgnoreCase(var3)) {
            if (var5.containsValue(HttpHeaderNames.CONNECTION, HttpHeaderValues.UPGRADE, true)) {
               if (!var1.content().equals(this.expectedChallengeResponseBytes)) {
                  throw new WebSocketHandshakeException("Invalid challenge");
               }
            } else {
               var4 = new StringBuilder();
               var4.append("Invalid handshake response connection: ");
               var4.append(var5.get((CharSequence)HttpHeaderNames.CONNECTION));
               throw new WebSocketHandshakeException(var4.toString());
            }
         } else {
            var4 = new StringBuilder();
            var4.append("Invalid handshake response upgrade: ");
            var4.append(var3);
            throw new WebSocketHandshakeException(var4.toString());
         }
      } else {
         StringBuilder var2 = new StringBuilder();
         var2.append("Invalid handshake response getStatus: ");
         var2.append(var1.status());
         throw new WebSocketHandshakeException(var2.toString());
      }
   }
}
