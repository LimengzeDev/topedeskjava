package io.netty.handler.ipfilter;

import io.netty.channel.ChannelHandler;
import io.netty.channel.ChannelHandlerContext;
import java.net.InetSocketAddress;
import java.util.Objects;

@ChannelHandler.Sharable
public class RuleBasedIpFilter extends AbstractRemoteAddressFilter<InetSocketAddress> {
   private final IpFilterRule[] rules;

   public RuleBasedIpFilter(IpFilterRule... var1) {
      Objects.requireNonNull(var1, "rules");
      this.rules = var1;
   }

   protected boolean accept(ChannelHandlerContext var1, InetSocketAddress var2) throws Exception {
      IpFilterRule[] var6 = this.rules;
      int var4 = var6.length;
      boolean var5 = false;

      for(int var3 = 0; var3 < var4; ++var3) {
         IpFilterRule var7 = var6[var3];
         if (var7 == null) {
            break;
         }

         if (var7.matches(var2)) {
            if (var7.ruleType() == IpFilterRuleType.ACCEPT) {
               var5 = true;
            }

            return var5;
         }
      }

      return true;
   }
}
