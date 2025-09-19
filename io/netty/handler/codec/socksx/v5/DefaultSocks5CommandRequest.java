package io.netty.handler.codec.socksx.v5;

import io.netty.handler.codec.DecoderResult;
import io.netty.util.NetUtil;
import io.netty.util.internal.StringUtil;
import java.net.IDN;
import java.util.Objects;

public final class DefaultSocks5CommandRequest extends AbstractSocks5Message implements Socks5CommandRequest {
   private final String dstAddr;
   private final Socks5AddressType dstAddrType;
   private final int dstPort;
   private final Socks5CommandType type;

   public DefaultSocks5CommandRequest(Socks5CommandType var1, Socks5AddressType var2, String var3, int var4) {
      Objects.requireNonNull(var1, "type");
      Objects.requireNonNull(var2, "dstAddrType");
      Objects.requireNonNull(var3, "dstAddr");
      String var5;
      StringBuilder var6;
      if (var2 == Socks5AddressType.IPv4) {
         if (!NetUtil.isValidIpV4Address(var3)) {
            var6 = new StringBuilder();
            var6.append("dstAddr: ");
            var6.append(var3);
            var6.append(" (expected: a valid IPv4 address)");
            throw new IllegalArgumentException(var6.toString());
         }

         var5 = var3;
      } else if (var2 == Socks5AddressType.DOMAIN) {
         var5 = IDN.toASCII(var3);
         if (var5.length() > 255) {
            var6 = new StringBuilder();
            var6.append("dstAddr: ");
            var6.append(var5);
            var6.append(" (expected: less than 256 chars)");
            throw new IllegalArgumentException(var6.toString());
         }
      } else {
         var5 = var3;
         if (var2 == Socks5AddressType.IPv6) {
            if (!NetUtil.isValidIpV6Address(var3)) {
               var6 = new StringBuilder();
               var6.append("dstAddr: ");
               var6.append(var3);
               var6.append(" (expected: a valid IPv6 address");
               throw new IllegalArgumentException(var6.toString());
            }

            var5 = var3;
         }
      }

      if (var4 >= 0 && var4 <= 65535) {
         this.type = var1;
         this.dstAddrType = var2;
         this.dstAddr = var5;
         this.dstPort = var4;
      } else {
         var6 = new StringBuilder();
         var6.append("dstPort: ");
         var6.append(var4);
         var6.append(" (expected: 0~65535)");
         throw new IllegalArgumentException(var6.toString());
      }
   }

   public String dstAddr() {
      return this.dstAddr;
   }

   public Socks5AddressType dstAddrType() {
      return this.dstAddrType;
   }

   public int dstPort() {
      return this.dstPort;
   }

   public String toString() {
      StringBuilder var2 = new StringBuilder(128);
      var2.append(StringUtil.simpleClassName((Object)this));
      DecoderResult var1 = this.decoderResult();
      if (!var1.isSuccess()) {
         var2.append("(decoderResult: ");
         var2.append(var1);
         var2.append(", type: ");
      } else {
         var2.append("(type: ");
      }

      var2.append(this.type());
      var2.append(", dstAddrType: ");
      var2.append(this.dstAddrType());
      var2.append(", dstAddr: ");
      var2.append(this.dstAddr());
      var2.append(", dstPort: ");
      var2.append(this.dstPort());
      var2.append(')');
      return var2.toString();
   }

   public Socks5CommandType type() {
      return this.type;
   }
}
