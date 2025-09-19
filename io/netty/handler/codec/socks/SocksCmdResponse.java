package io.netty.handler.codec.socks;

import io.netty.buffer.ByteBuf;
import io.netty.util.CharsetUtil;
import io.netty.util.NetUtil;
import java.net.IDN;
import java.util.Objects;

public final class SocksCmdResponse extends SocksResponse {
   private static final byte[] DOMAIN_ZEROED = new byte[]{0};
   private static final byte[] IPv4_HOSTNAME_ZEROED = new byte[]{0, 0, 0, 0};
   private static final byte[] IPv6_HOSTNAME_ZEROED = new byte[]{0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0};
   private final SocksAddressType addressType;
   private final SocksCmdStatus cmdStatus;
   private final String host;
   private final int port;

   public SocksCmdResponse(SocksCmdStatus var1, SocksAddressType var2) {
      this(var1, var2, (String)null, 0);
   }

   public SocksCmdResponse(SocksCmdStatus var1, SocksAddressType var2, String var3, int var4) {
      super(SocksResponseType.CMD);
      Objects.requireNonNull(var1, "cmdStatus");
      Objects.requireNonNull(var2, "addressType");
      String var6 = var3;
      StringBuilder var7;
      if (var3 != null) {
         int var5 = null.$SwitchMap$io$netty$handler$codec$socks$SocksAddressType[var2.ordinal()];
         if (var5 != 1) {
            if (var5 != 2) {
               if (var5 != 3) {
                  var6 = var3;
               } else {
                  if (!NetUtil.isValidIpV6Address(var3)) {
                     var7 = new StringBuilder();
                     var7.append(var3);
                     var7.append(" is not a valid IPv6 address");
                     throw new IllegalArgumentException(var7.toString());
                  }

                  var6 = var3;
               }
            } else {
               var6 = IDN.toASCII(var3);
               if (var6.length() > 255) {
                  var7 = new StringBuilder();
                  var7.append(var3);
                  var7.append(" IDN: ");
                  var7.append(var6);
                  var7.append(" exceeds 255 char limit");
                  throw new IllegalArgumentException(var7.toString());
               }
            }
         } else {
            if (!NetUtil.isValidIpV4Address(var3)) {
               var7 = new StringBuilder();
               var7.append(var3);
               var7.append(" is not a valid IPv4 address");
               throw new IllegalArgumentException(var7.toString());
            }

            var6 = var3;
         }
      }

      if (var4 >= 0 && var4 <= 65535) {
         this.cmdStatus = var1;
         this.addressType = var2;
         this.host = var6;
         this.port = var4;
      } else {
         var7 = new StringBuilder();
         var7.append(var4);
         var7.append(" is not in bounds 0 <= x <= 65535");
         throw new IllegalArgumentException(var7.toString());
      }
   }

   public SocksAddressType addressType() {
      return this.addressType;
   }

   public SocksCmdStatus cmdStatus() {
      return this.cmdStatus;
   }

   public void encodeAsByteBuf(ByteBuf var1) {
      var1.writeByte(this.protocolVersion().byteValue());
      var1.writeByte(this.cmdStatus.byteValue());
      var1.writeByte(0);
      var1.writeByte(this.addressType.byteValue());
      int var2 = null.$SwitchMap$io$netty$handler$codec$socks$SocksAddressType[this.addressType.ordinal()];
      String var3;
      byte[] var4;
      if (var2 != 1) {
         if (var2 != 2) {
            if (var2 == 3) {
               var3 = this.host;
               if (var3 == null) {
                  var4 = IPv6_HOSTNAME_ZEROED;
               } else {
                  var4 = NetUtil.createByteArrayFromIpAddressString(var3);
               }

               var1.writeBytes(var4);
               var1.writeShort(this.port);
            }
         } else {
            var3 = this.host;
            if (var3 != null) {
               var1.writeByte(var3.length());
               var1.writeCharSequence(this.host, CharsetUtil.US_ASCII);
            } else {
               var4 = DOMAIN_ZEROED;
               var1.writeByte(var4.length);
               var1.writeBytes(var4);
            }

            var1.writeShort(this.port);
         }
      } else {
         var3 = this.host;
         if (var3 == null) {
            var4 = IPv4_HOSTNAME_ZEROED;
         } else {
            var4 = NetUtil.createByteArrayFromIpAddressString(var3);
         }

         var1.writeBytes(var4);
         var1.writeShort(this.port);
      }

   }

   public String host() {
      String var1;
      if (this.host != null && this.addressType == SocksAddressType.DOMAIN) {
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
