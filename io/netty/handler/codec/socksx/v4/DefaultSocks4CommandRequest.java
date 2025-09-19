package io.netty.handler.codec.socksx.v4;

import io.netty.handler.codec.DecoderResult;
import io.netty.util.internal.StringUtil;
import java.net.IDN;
import java.util.Objects;

public class DefaultSocks4CommandRequest extends AbstractSocks4Message implements Socks4CommandRequest {
   private final String dstAddr;
   private final int dstPort;
   private final Socks4CommandType type;
   private final String userId;

   public DefaultSocks4CommandRequest(Socks4CommandType var1, String var2, int var3) {
      this(var1, var2, var3, "");
   }

   public DefaultSocks4CommandRequest(Socks4CommandType var1, String var2, int var3, String var4) {
      Objects.requireNonNull(var1, "type");
      Objects.requireNonNull(var2, "dstAddr");
      if (var3 > 0 && var3 < 65536) {
         Objects.requireNonNull(var4, "userId");
         this.userId = var4;
         this.type = var1;
         this.dstAddr = IDN.toASCII(var2);
         this.dstPort = var3;
      } else {
         StringBuilder var5 = new StringBuilder();
         var5.append("dstPort: ");
         var5.append(var3);
         var5.append(" (expected: 1~65535)");
         throw new IllegalArgumentException(var5.toString());
      }
   }

   public String dstAddr() {
      return this.dstAddr;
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
      var2.append(", dstAddr: ");
      var2.append(this.dstAddr());
      var2.append(", dstPort: ");
      var2.append(this.dstPort());
      var2.append(", userId: ");
      var2.append(this.userId());
      var2.append(')');
      return var2.toString();
   }

   public Socks4CommandType type() {
      return this.type;
   }

   public String userId() {
      return this.userId;
   }
}
