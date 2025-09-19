package io.netty.handler.proxy;

import io.netty.channel.ChannelHandler;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelPipeline;
import io.netty.handler.codec.socksx.v5.DefaultSocks5CommandRequest;
import io.netty.handler.codec.socksx.v5.DefaultSocks5InitialRequest;
import io.netty.handler.codec.socksx.v5.DefaultSocks5PasswordAuthRequest;
import io.netty.handler.codec.socksx.v5.Socks5AddressType;
import io.netty.handler.codec.socksx.v5.Socks5AuthMethod;
import io.netty.handler.codec.socksx.v5.Socks5ClientEncoder;
import io.netty.handler.codec.socksx.v5.Socks5CommandResponse;
import io.netty.handler.codec.socksx.v5.Socks5CommandResponseDecoder;
import io.netty.handler.codec.socksx.v5.Socks5CommandStatus;
import io.netty.handler.codec.socksx.v5.Socks5CommandType;
import io.netty.handler.codec.socksx.v5.Socks5InitialRequest;
import io.netty.handler.codec.socksx.v5.Socks5InitialResponse;
import io.netty.handler.codec.socksx.v5.Socks5InitialResponseDecoder;
import io.netty.handler.codec.socksx.v5.Socks5PasswordAuthResponse;
import io.netty.handler.codec.socksx.v5.Socks5PasswordAuthResponseDecoder;
import io.netty.handler.codec.socksx.v5.Socks5PasswordAuthStatus;
import io.netty.util.NetUtil;
import io.netty.util.internal.StringUtil;
import java.net.InetSocketAddress;
import java.net.SocketAddress;
import java.util.Arrays;
import java.util.Collections;

public final class Socks5ProxyHandler extends ProxyHandler {
   private static final String AUTH_PASSWORD = "password";
   private static final Socks5InitialRequest INIT_REQUEST_NO_AUTH;
   private static final Socks5InitialRequest INIT_REQUEST_PASSWORD;
   private static final String PROTOCOL = "socks5";
   private String decoderName;
   private String encoderName;
   private final String password;
   private final String username;

   static {
      INIT_REQUEST_NO_AUTH = new DefaultSocks5InitialRequest(Collections.singletonList(Socks5AuthMethod.NO_AUTH));
      INIT_REQUEST_PASSWORD = new DefaultSocks5InitialRequest(Arrays.asList(Socks5AuthMethod.NO_AUTH, Socks5AuthMethod.PASSWORD));
   }

   public Socks5ProxyHandler(SocketAddress var1) {
      this(var1, (String)null, (String)null);
   }

   public Socks5ProxyHandler(SocketAddress var1, String var2, String var3) {
      super(var1);
      String var4 = var2;
      if (var2 != null) {
         var4 = var2;
         if (var2.isEmpty()) {
            var4 = null;
         }
      }

      var2 = var3;
      if (var3 != null) {
         var2 = var3;
         if (var3.isEmpty()) {
            var2 = null;
         }
      }

      this.username = var4;
      this.password = var2;
   }

   private void sendConnectCommand(ChannelHandlerContext var1) throws Exception {
      InetSocketAddress var4 = (InetSocketAddress)this.destinationAddress();
      Socks5AddressType var2;
      String var3;
      if (var4.isUnresolved()) {
         var2 = Socks5AddressType.DOMAIN;
         var3 = var4.getHostString();
      } else {
         var3 = var4.getAddress().getHostAddress();
         if (NetUtil.isValidIpV4Address(var3)) {
            var2 = Socks5AddressType.IPv4;
         } else {
            if (!NetUtil.isValidIpV6Address(var3)) {
               StringBuilder var7 = new StringBuilder();
               var7.append("unknown address type: ");
               var7.append(StringUtil.simpleClassName((Object)var3));
               throw new ProxyConnectException(this.exceptionMessage(var7.toString()));
            }

            var2 = Socks5AddressType.IPv6;
         }
      }

      ChannelPipeline var6 = var1.pipeline();
      String var5 = this.decoderName;
      var6.replace((String)var5, var5, new Socks5CommandResponseDecoder());
      this.sendToProxyServer(new DefaultSocks5CommandRequest(Socks5CommandType.CONNECT, var2, var3, var4.getPort()));
   }

   private Socks5AuthMethod socksAuthMethod() {
      Socks5AuthMethod var1;
      if (this.username == null && this.password == null) {
         var1 = Socks5AuthMethod.NO_AUTH;
      } else {
         var1 = Socks5AuthMethod.PASSWORD;
      }

      return var1;
   }

   protected void addCodec(ChannelHandlerContext var1) throws Exception {
      ChannelPipeline var2 = var1.pipeline();
      String var4 = var1.name();
      Socks5InitialResponseDecoder var3 = new Socks5InitialResponseDecoder();
      var2.addBefore(var4, (String)null, var3);
      this.decoderName = var2.context((ChannelHandler)var3).name();
      StringBuilder var5 = new StringBuilder();
      var5.append(this.decoderName);
      var5.append(".encoder");
      String var6 = var5.toString();
      this.encoderName = var6;
      var2.addBefore(var4, var6, Socks5ClientEncoder.DEFAULT);
   }

   public String authScheme() {
      String var1;
      if (this.socksAuthMethod() == Socks5AuthMethod.PASSWORD) {
         var1 = "password";
      } else {
         var1 = "none";
      }

      return var1;
   }

   protected boolean handleResponse(ChannelHandlerContext var1, Object var2) throws Exception {
      StringBuilder var5;
      if (var2 instanceof Socks5InitialResponse) {
         Socks5InitialResponse var9 = (Socks5InitialResponse)var2;
         Socks5AuthMethod var3 = this.socksAuthMethod();
         if (var9.authMethod() != Socks5AuthMethod.NO_AUTH && var9.authMethod() != var3) {
            var5 = new StringBuilder();
            var5.append("unexpected authMethod: ");
            var5.append(var9.authMethod());
            throw new ProxyConnectException(this.exceptionMessage(var5.toString()));
         } else {
            if (var3 == Socks5AuthMethod.NO_AUTH) {
               this.sendConnectCommand(var1);
            } else {
               if (var3 != Socks5AuthMethod.PASSWORD) {
                  throw new Error();
               }

               ChannelPipeline var10 = var1.pipeline();
               String var6 = this.decoderName;
               var10.replace((String)var6, var6, new Socks5PasswordAuthResponseDecoder());
               var6 = this.username;
               String var12 = "";
               if (var6 == null) {
                  var6 = "";
               }

               String var11 = this.password;
               if (var11 != null) {
                  var12 = var11;
               }

               this.sendToProxyServer(new DefaultSocks5PasswordAuthRequest(var6, var12));
            }

            return false;
         }
      } else if (var2 instanceof Socks5PasswordAuthResponse) {
         Socks5PasswordAuthResponse var8 = (Socks5PasswordAuthResponse)var2;
         if (var8.status() == Socks5PasswordAuthStatus.SUCCESS) {
            this.sendConnectCommand(var1);
            return false;
         } else {
            var5 = new StringBuilder();
            var5.append("authStatus: ");
            var5.append(var8.status());
            throw new ProxyConnectException(this.exceptionMessage(var5.toString()));
         }
      } else {
         Socks5CommandResponse var4 = (Socks5CommandResponse)var2;
         if (var4.status() == Socks5CommandStatus.SUCCESS) {
            return true;
         } else {
            StringBuilder var7 = new StringBuilder();
            var7.append("status: ");
            var7.append(var4.status());
            throw new ProxyConnectException(this.exceptionMessage(var7.toString()));
         }
      }
   }

   protected Object newInitialMessage(ChannelHandlerContext var1) throws Exception {
      Socks5InitialRequest var2;
      if (this.socksAuthMethod() == Socks5AuthMethod.PASSWORD) {
         var2 = INIT_REQUEST_PASSWORD;
      } else {
         var2 = INIT_REQUEST_NO_AUTH;
      }

      return var2;
   }

   public String password() {
      return this.password;
   }

   public String protocol() {
      return "socks5";
   }

   protected void removeDecoder(ChannelHandlerContext var1) throws Exception {
      ChannelPipeline var2 = var1.pipeline();
      if (var2.context(this.decoderName) != null) {
         var2.remove(this.decoderName);
      }

   }

   protected void removeEncoder(ChannelHandlerContext var1) throws Exception {
      var1.pipeline().remove(this.encoderName);
   }

   public String username() {
      return this.username;
   }
}
