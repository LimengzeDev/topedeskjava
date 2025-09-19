package io.netty.handler.codec.socksx.v5;

import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandler;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.EncoderException;
import io.netty.handler.codec.MessageToByteEncoder;
import io.netty.util.internal.StringUtil;
import java.util.Objects;

@ChannelHandler.Sharable
public class Socks5ServerEncoder extends MessageToByteEncoder<Socks5Message> {
   public static final Socks5ServerEncoder DEFAULT;
   private final Socks5AddressEncoder addressEncoder;

   static {
      DEFAULT = new Socks5ServerEncoder(Socks5AddressEncoder.DEFAULT);
   }

   protected Socks5ServerEncoder() {
      this(Socks5AddressEncoder.DEFAULT);
   }

   public Socks5ServerEncoder(Socks5AddressEncoder var1) {
      Objects.requireNonNull(var1, "addressEncoder");
      this.addressEncoder = var1;
   }

   private static void encodeAuthMethodResponse(Socks5InitialResponse var0, ByteBuf var1) {
      var1.writeByte(var0.version().byteValue());
      var1.writeByte(var0.authMethod().byteValue());
   }

   private void encodeCommandResponse(Socks5CommandResponse var1, ByteBuf var2) throws Exception {
      var2.writeByte(var1.version().byteValue());
      var2.writeByte(var1.status().byteValue());
      var2.writeByte(0);
      Socks5AddressType var3 = var1.bndAddrType();
      var2.writeByte(var3.byteValue());
      this.addressEncoder.encodeAddress(var3, var1.bndAddr(), var2);
      var2.writeShort(var1.bndPort());
   }

   private static void encodePasswordAuthResponse(Socks5PasswordAuthResponse var0, ByteBuf var1) {
      var1.writeByte(1);
      var1.writeByte(var0.status().byteValue());
   }

   protected final Socks5AddressEncoder addressEncoder() {
      return this.addressEncoder;
   }

   protected void encode(ChannelHandlerContext var1, Socks5Message var2, ByteBuf var3) throws Exception {
      if (var2 instanceof Socks5InitialResponse) {
         encodeAuthMethodResponse((Socks5InitialResponse)var2, var3);
      } else if (var2 instanceof Socks5PasswordAuthResponse) {
         encodePasswordAuthResponse((Socks5PasswordAuthResponse)var2, var3);
      } else {
         if (!(var2 instanceof Socks5CommandResponse)) {
            StringBuilder var4 = new StringBuilder();
            var4.append("unsupported message type: ");
            var4.append(StringUtil.simpleClassName((Object)var2));
            throw new EncoderException(var4.toString());
         }

         this.encodeCommandResponse((Socks5CommandResponse)var2, var3);
      }

   }
}
