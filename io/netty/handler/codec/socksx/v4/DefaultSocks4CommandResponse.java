package io.netty.handler.codec.socksx.v4;

import io.netty.handler.codec.DecoderResult;
import io.netty.util.NetUtil;
import io.netty.util.internal.StringUtil;
import java.util.Objects;

public class DefaultSocks4CommandResponse extends AbstractSocks4Message implements Socks4CommandResponse {
   private final String dstAddr;
   private final int dstPort;
   private final Socks4CommandStatus status;

   public DefaultSocks4CommandResponse(Socks4CommandStatus var1) {
      this(var1, (String)null, 0);
   }

   public DefaultSocks4CommandResponse(Socks4CommandStatus var1, String var2, int var3) {
      Objects.requireNonNull(var1, "cmdStatus");
      StringBuilder var4;
      if (var2 != null && !NetUtil.isValidIpV4Address(var2)) {
         var4 = new StringBuilder();
         var4.append("dstAddr: ");
         var4.append(var2);
         var4.append(" (expected: a valid IPv4 address)");
         throw new IllegalArgumentException(var4.toString());
      } else if (var3 >= 0 && var3 <= 65535) {
         this.status = var1;
         this.dstAddr = var2;
         this.dstPort = var3;
      } else {
         var4 = new StringBuilder();
         var4.append("dstPort: ");
         var4.append(var3);
         var4.append(" (expected: 0~65535)");
         throw new IllegalArgumentException(var4.toString());
      }
   }

   public String dstAddr() {
      return this.dstAddr;
   }

   public int dstPort() {
      return this.dstPort;
   }

   public Socks4CommandStatus status() {
      return this.status;
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder(96);
      var1.append(StringUtil.simpleClassName((Object)this));
      DecoderResult var2 = this.decoderResult();
      if (!var2.isSuccess()) {
         var1.append("(decoderResult: ");
         var1.append(var2);
         var1.append(", dstAddr: ");
      } else {
         var1.append("(dstAddr: ");
      }

      var1.append(this.dstAddr());
      var1.append(", dstPort: ");
      var1.append(this.dstPort());
      var1.append(')');
      return var1.toString();
   }
}
