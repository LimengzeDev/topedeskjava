package io.netty.handler.codec.socks;

import io.netty.buffer.ByteBuf;
import io.netty.util.CharsetUtil;
import io.netty.util.NetUtil;
import java.net.IDN;
import java.util.Objects;

public final class SocksCmdRequest extends SocksRequest {
   private final SocksAddressType addressType;
   private final SocksCmdType cmdType;
   private final String host;
   private final int port;

   public SocksCmdRequest(SocksCmdType var1, SocksAddressType var2, String var3, int var4) {
      super(SocksRequestType.CMD);
      Objects.requireNonNull(var1, "cmdType");
      Objects.requireNonNull(var2, "addressType");
      Objects.requireNonNull(var3, "host");
      int var5 = null.$SwitchMap$io$netty$handler$codec$socks$SocksAddressType[var2.ordinal()];
      StringBuilder var7;
      if (var5 != 1) {
         if (var5 != 2) {
            if (var5 == 3 && !NetUtil.isValidIpV6Address(var3)) {
               var7 = new StringBuilder();
               var7.append(var3);
               var7.append(" is not a valid IPv6 address");
               throw new IllegalArgumentException(var7.toString());
            }
         } else {
            String var6 = IDN.toASCII(var3);
            if (var6.length() > 255) {
               var7 = new StringBuilder();
               var7.append(var3);
               var7.append(" IDN: ");
               var7.append(var6);
               var7.append(" exceeds 255 char limit");
               throw new IllegalArgumentException(var7.toString());
            }

            var3 = var6;
         }
      } else if (!NetUtil.isValidIpV4Address(var3)) {
         var7 = new StringBuilder();
         var7.append(var3);
         var7.append(" is not a valid IPv4 address");
         throw new IllegalArgumentException(var7.toString());
      }

      if (var4 > 0 && var4 < 65536) {
         this.cmdType = var1;
         this.addressType = var2;
         this.host = var3;
         this.port = var4;
      } else {
         var7 = new StringBuilder();
         var7.append(var4);
         var7.append(" is not in bounds 0 < x < 65536");
         throw new IllegalArgumentException(var7.toString());
      }
   }

   public SocksAddressType addressType() {
      return this.addressType;
   }

   public SocksCmdType cmdType() {
      return this.cmdType;
   }

   public void encodeAsByteBuf(ByteBuf var1) {
      var1.writeByte(this.protocolVersion().byteValue());
      var1.writeByte(this.cmdType.byteValue());
      var1.writeByte(0);
      var1.writeByte(this.addressType.byteValue());
      int var2 = null.$SwitchMap$io$netty$handler$codec$socks$SocksAddressType[this.addressType.ordinal()];
      if (var2 != 1) {
         if (var2 != 2) {
            if (var2 == 3) {
               var1.writeBytes(NetUtil.createByteArrayFromIpAddressString(this.host));
               var1.writeShort(this.port);
            }
         } else {
            var1.writeByte(this.host.length());
            var1.writeCharSequence(this.host, CharsetUtil.US_ASCII);
            var1.writeShort(this.port);
         }
      } else {
         var1.writeBytes(NetUtil.createByteArrayFromIpAddressString(this.host));
         var1.writeShort(this.port);
      }

   }

   public String host() {
      String var1;
      if (this.addressType == SocksAddressType.DOMAIN) {
         var1 = IDN.toUnicode(this.host);
      } else {
         var1 = this.host;
      }

      return var1;
   }

   public int port() {
      return this.port;
   }
}
