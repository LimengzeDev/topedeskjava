package io.netty.handler.codec.socksx.v5;

import io.netty.buffer.ByteBuf;
import io.netty.buffer.ByteBufUtil;
import io.netty.channel.ChannelHandler;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.EncoderException;
import io.netty.handler.codec.MessageToByteEncoder;
import io.netty.util.internal.StringUtil;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.RandomAccess;

@ChannelHandler.Sharable
public class Socks5ClientEncoder extends MessageToByteEncoder<Socks5Message> {
   public static final Socks5ClientEncoder DEFAULT = new Socks5ClientEncoder();
   private final Socks5AddressEncoder addressEncoder;

   protected Socks5ClientEncoder() {
      this(Socks5AddressEncoder.DEFAULT);
   }

   public Socks5ClientEncoder(Socks5AddressEncoder var1) {
      Objects.requireNonNull(var1, "addressEncoder");
      this.addressEncoder = var1;
   }

   private static void encodeAuthMethodRequest(Socks5InitialRequest var0, ByteBuf var1) {
      var1.writeByte(var0.version().byteValue());
      List var4 = var0.authMethods();
      int var3 = var4.size();
      var1.writeByte(var3);
      if (var4 instanceof RandomAccess) {
         for(int var2 = 0; var2 < var3; ++var2) {
            var1.writeByte(((Socks5AuthMethod)var4.get(var2)).byteValue());
         }
      } else {
         Iterator var5 = var4.iterator();

         while(var5.hasNext()) {
            var1.writeByte(((Socks5AuthMethod)var5.next()).byteValue());
         }
      }

   }

   private void encodeCommandRequest(Socks5CommandRequest var1, ByteBuf var2) throws Exception {
      var2.writeByte(var1.version().byteValue());
      var2.writeByte(var1.type().byteValue());
      var2.writeByte(0);
      Socks5AddressType var3 = var1.dstAddrType();
      var2.writeByte(var3.byteValue());
      this.addressEncoder.encodeAddress(var3, var1.dstAddr(), var2);
      var2.writeShort(var1.dstPort());
   }

   private static void encodePasswordAuthRequest(Socks5PasswordAuthRequest var0, ByteBuf var1) {
      var1.writeByte(1);
      String var2 = var0.username();
      var1.writeByte(var2.length());
      ByteBufUtil.writeAscii((ByteBuf)var1, var2);
      String var3 = var0.password();
      var1.writeByte(var3.length());
      ByteBufUtil.writeAscii((ByteBuf)var1, var3);
   }

   protected final Socks5AddressEncoder addressEncoder() {
      return this.addressEncoder;
   }

   protected void encode(ChannelHandlerContext var1, Socks5Message var2, ByteBuf var3) throws Exception {
      if (var2 instanceof Socks5InitialRequest) {
         encodeAuthMethodRequest((Socks5InitialRequest)var2, var3);
      } else if (var2 instanceof Socks5PasswordAuthRequest) {
         encodePasswordAuthRequest((Socks5PasswordAuthRequest)var2, var3);
      } else {
         if (!(var2 instanceof Socks5CommandRequest)) {
            StringBuilder var4 = new StringBuilder();
            var4.append("unsupported message type: ");
            var4.append(StringUtil.simpleClassName((Object)var2));
            throw new EncoderException(var4.toString());
         }

         this.encodeCommandRequest((Socks5CommandRequest)var2, var3);
      }

   }
}
