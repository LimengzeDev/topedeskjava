package io.netty.handler.codec.socksx.v5;

import io.netty.handler.codec.DecoderResult;
import io.netty.util.NetUtil;
import io.netty.util.internal.StringUtil;
import java.net.IDN;
import java.util.Objects;

public final class DefaultSocks5CommandResponse extends AbstractSocks5Message implements Socks5CommandResponse {
   private final String bndAddr;
   private final Socks5AddressType bndAddrType;
   private final int bndPort;
   private final Socks5CommandStatus status;

   public DefaultSocks5CommandResponse(Socks5CommandStatus var1, Socks5AddressType var2) {
      this(var1, var2, (String)null, 0);
   }

   public DefaultSocks5CommandResponse(Socks5CommandStatus var1, Socks5AddressType var2, String var3, int var4) {
      Objects.requireNonNull(var1, "status");
      Objects.requireNonNull(var2, "bndAddrType");
      String var5 = var3;
      StringBuilder var6;
      if (var3 != null) {
         if (var2 == Socks5AddressType.IPv4) {
            if (!NetUtil.isValidIpV4Address(var3)) {
               var6 = new StringBuilder();
               var6.append("bndAddr: ");
               var6.append(var3);
               var6.append(" (expected: a valid IPv4 address)");
               throw new IllegalArgumentException(var6.toString());
            }

            var5 = var3;
         } else if (var2 == Socks5AddressType.DOMAIN) {
            var5 = IDN.toASCII(var3);
            if (var5.length() > 255) {
               var6 = new StringBuilder();
               var6.append("bndAddr: ");
               var6.append(var5);
               var6.append(" (expected: less than 256 chars)");
               throw new IllegalArgumentException(var6.toString());
            }
         } else {
            var5 = var3;
            if (var2 == Socks5AddressType.IPv6) {
               if (!NetUtil.isValidIpV6Address(var3)) {
                  var6 = new StringBuilder();
                  var6.append("bndAddr: ");
                  var6.append(var3);
                  var6.append(" (expected: a valid IPv6 address)");
                  throw new IllegalArgumentException(var6.toString());
               }

               var5 = var3;
            }
         }
      }

      if (var4 >= 0 && var4 <= 65535) {
         this.status = var1;
         this.bndAddrType = var2;
         this.bndAddr = var5;
         this.bndPort = var4;
      } else {
         var6 = new StringBuilder();
         var6.append("bndPort: ");
         var6.append(var4);
         var6.append(" (expected: 0~65535)");
         throw new IllegalArgumentException(var6.toString());
      }
   }

   public String bndAddr() {
      return this.bndAddr;
   }

   public Socks5AddressType bndAddrType() {
      return this.bndAddrType;
   }

   public int bndPort() {
      return this.bndPort;
   }

   public Socks5CommandStatus status() {
      return this.status;
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder(128);
      var1.append(StringUtil.simpleClassName((Object)this));
      DecoderResult var2 = this.decoderResult();
      if (!var2.isSuccess()) {
         var1.append("(decoderResult: ");
         var1.append(var2);
         var1.append(", status: ");
      } else {
         var1.append("(status: ");
      }

      var1.append(this.status());
      var1.append(", bndAddrType: ");
      var1.append(this.bndAddrType());
      var1.append(", bndAddr: ");
      var1.append(this.bndAddr());
      var1.append(", bndPort: ");
      var1.append(this.bndPort());
      var1.append(')');
      return var1.toString();
   }
}
