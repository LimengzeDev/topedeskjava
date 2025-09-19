package io.netty.handler.proxy;

import io.netty.channel.ChannelHandler;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelPipeline;
import io.netty.handler.codec.socksx.v4.DefaultSocks4CommandRequest;
import io.netty.handler.codec.socksx.v4.Socks4ClientDecoder;
import io.netty.handler.codec.socksx.v4.Socks4ClientEncoder;
import io.netty.handler.codec.socksx.v4.Socks4CommandResponse;
import io.netty.handler.codec.socksx.v4.Socks4CommandStatus;
import io.netty.handler.codec.socksx.v4.Socks4CommandType;
import java.net.InetSocketAddress;
import java.net.SocketAddress;

public final class Socks4ProxyHandler extends ProxyHandler {
   private static final String AUTH_USERNAME = "username";
   private static final String PROTOCOL = "socks4";
   private String decoderName;
   private String encoderName;
   private final String username;

   public Socks4ProxyHandler(SocketAddress var1) {
      this(var1, (String)null);
   }

   public Socks4ProxyHandler(SocketAddress var1, String var2) {
      super(var1);
      String var3 = var2;
      if (var2 != null) {
         var3 = var2;
         if (var2.isEmpty()) {
            var3 = null;
         }
      }

      this.username = var3;
   }

   protected void addCodec(ChannelHandlerContext var1) throws Exception {
      ChannelPipeline var2 = var1.pipeline();
      String var4 = var1.name();
      Socks4ClientDecoder var3 = new Socks4ClientDecoder();
      var2.addBefore(var4, (String)null, var3);
      this.decoderName = var2.context((ChannelHandler)var3).name();
      StringBuilder var5 = new StringBuilder();
      var5.append(this.decoderName);
      var5.append(".encoder");
      String var6 = var5.toString();
      this.encoderName = var6;
      var2.addBefore(var4, var6, Socks4ClientEncoder.INSTANCE);
   }

   public String authScheme() {
      String var1;
      if (this.username != null) {
         var1 = "username";
      } else {
         var1 = "none";
      }

      return var1;
   }

   protected boolean handleResponse(ChannelHandlerContext var1, Object var2) throws Exception {
      Socks4CommandStatus var4 = ((Socks4CommandResponse)var2).status();
      if (var4 == Socks4CommandStatus.SUCCESS) {
         return true;
      } else {
         StringBuilder var3 = new StringBuilder();
         var3.append("status: ");
         var3.append(var4);
         throw new ProxyConnectException(this.exceptionMessage(var3.toString()));
      }
   }

   protected Object newInitialMessage(ChannelHandlerContext var1) throws Exception {
      InetSocketAddress var3 = (InetSocketAddress)this.destinationAddress();
      String var5;
      if (var3.isUnresolved()) {
         var5 = var3.getHostString();
      } else {
         var5 = var3.getAddress().getHostAddress();
      }

      Socks4CommandType var4 = Socks4CommandType.CONNECT;
      int var2 = var3.getPort();
      String var6 = this.username;
      if (var6 == null) {
         var6 = "";
      }

      return new DefaultSocks4CommandRequest(var4, var5, var2, var6);
   }

   public String protocol() {
      return "socks4";
   }

   protected void removeDecoder(ChannelHandlerContext var1) throws Exception {
      var1.pipeline().remove(this.decoderName);
   }

   protected void removeEncoder(ChannelHandlerContext var1) throws Exception {
      var1.pipeline().remove(this.encoderName);
   }

   public String username() {
      return this.username;
   }
}
