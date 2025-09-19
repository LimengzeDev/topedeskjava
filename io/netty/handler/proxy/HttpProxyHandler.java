package io.netty.handler.proxy;

import io.netty.buffer.ByteBuf;
import io.netty.buffer.Unpooled;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.base64.Base64;
import io.netty.handler.codec.http.DefaultFullHttpRequest;
import io.netty.handler.codec.http.HttpClientCodec;
import io.netty.handler.codec.http.HttpHeaderNames;
import io.netty.handler.codec.http.HttpHeaders;
import io.netty.handler.codec.http.HttpMethod;
import io.netty.handler.codec.http.HttpResponse;
import io.netty.handler.codec.http.HttpResponseStatus;
import io.netty.handler.codec.http.HttpUtil;
import io.netty.handler.codec.http.HttpVersion;
import io.netty.handler.codec.http.LastHttpContent;
import io.netty.util.AsciiString;
import io.netty.util.CharsetUtil;
import java.net.InetSocketAddress;
import java.net.SocketAddress;
import java.util.Objects;

public final class HttpProxyHandler extends ProxyHandler {
   private static final String AUTH_BASIC = "basic";
   private static final String PROTOCOL = "http";
   private final CharSequence authorization;
   private final HttpClientCodec codec;
   private HttpHeaders headers;
   private final boolean ignoreDefaultPortsInConnectHostHeader;
   private final String password;
   private HttpResponseStatus status;
   private final String username;

   public HttpProxyHandler(SocketAddress var1) {
      this(var1, (HttpHeaders)null);
   }

   public HttpProxyHandler(SocketAddress var1, HttpHeaders var2) {
      this(var1, var2, false);
   }

   public HttpProxyHandler(SocketAddress var1, HttpHeaders var2, boolean var3) {
      super(var1);
      this.codec = new HttpClientCodec();
      this.username = null;
      this.password = null;
      this.authorization = null;
      this.headers = var2;
      this.ignoreDefaultPortsInConnectHostHeader = var3;
   }

   public HttpProxyHandler(SocketAddress var1, String var2, String var3) {
      this(var1, var2, var3, (HttpHeaders)null);
   }

   public HttpProxyHandler(SocketAddress var1, String var2, String var3, HttpHeaders var4) {
      this(var1, var2, var3, var4, false);
   }

   public HttpProxyHandler(SocketAddress var1, String var2, String var3, HttpHeaders var4, boolean var5) {
      super(var1);
      this.codec = new HttpClientCodec();
      Objects.requireNonNull(var2, "username");
      Objects.requireNonNull(var3, "password");
      this.username = var2;
      this.password = var3;
      StringBuilder var6 = new StringBuilder();
      var6.append(var2);
      var6.append(':');
      var6.append(var3);
      ByteBuf var8 = Unpooled.copiedBuffer((CharSequence)var6.toString(), CharsetUtil.UTF_8);
      ByteBuf var7 = Base64.encode(var8, false);
      StringBuilder var9 = new StringBuilder();
      var9.append("Basic ");
      var9.append(var7.toString(CharsetUtil.US_ASCII));
      this.authorization = new AsciiString(var9.toString());
      var8.release();
      var7.release();
      this.headers = var4;
      this.ignoreDefaultPortsInConnectHostHeader = var5;
   }

   protected void addCodec(ChannelHandlerContext var1) throws Exception {
      var1.pipeline().addBefore(var1.name(), (String)null, this.codec);
   }

   public String authScheme() {
      String var1;
      if (this.authorization != null) {
         var1 = "basic";
      } else {
         var1 = "none";
      }

      return var1;
   }

   protected boolean handleResponse(ChannelHandlerContext var1, Object var2) throws Exception {
      if (var2 instanceof HttpResponse) {
         if (this.status != null) {
            throw new ProxyConnectException(this.exceptionMessage("too many responses"));
         }

         this.status = ((HttpResponse)var2).status();
      }

      boolean var3 = var2 instanceof LastHttpContent;
      if (var3) {
         HttpResponseStatus var4 = this.status;
         if (var4 == null) {
            throw new ProxyConnectException(this.exceptionMessage("missing response"));
         }

         if (var4.code() != 200) {
            StringBuilder var5 = new StringBuilder();
            var5.append("status: ");
            var5.append(this.status);
            throw new ProxyConnectException(this.exceptionMessage(var5.toString()));
         }
      }

      return var3;
   }

   protected Object newInitialMessage(ChannelHandlerContext var1) throws Exception {
      String var4;
      String var7;
      label23: {
         InetSocketAddress var5 = (InetSocketAddress)this.destinationAddress();
         String var3 = HttpUtil.formatHostnameForHttp(var5);
         int var2 = var5.getPort();
         StringBuilder var6 = new StringBuilder();
         var6.append(var3);
         var6.append(":");
         var6.append(var2);
         var4 = var6.toString();
         if (this.ignoreDefaultPortsInConnectHostHeader) {
            var7 = var3;
            if (var2 == 80) {
               break label23;
            }

            if (var2 == 443) {
               var7 = var3;
               break label23;
            }
         }

         var7 = var4;
      }

      DefaultFullHttpRequest var8 = new DefaultFullHttpRequest(HttpVersion.HTTP_1_1, HttpMethod.CONNECT, var4, Unpooled.EMPTY_BUFFER, false);
      var8.headers().set((CharSequence)HttpHeaderNames.HOST, (Object)var7);
      if (this.authorization != null) {
         var8.headers().set((CharSequence)HttpHeaderNames.PROXY_AUTHORIZATION, (Object)this.authorization);
      }

      if (this.headers != null) {
         var8.headers().add(this.headers);
      }

      return var8;
   }

   public String password() {
      return this.password;
   }

   public String protocol() {
      return "http";
   }

   protected void removeDecoder(ChannelHandlerContext var1) throws Exception {
      this.codec.removeInboundHandler();
   }

   protected void removeEncoder(ChannelHandlerContext var1) throws Exception {
      this.codec.removeOutboundHandler();
   }

   public String username() {
      return this.username;
   }
}
