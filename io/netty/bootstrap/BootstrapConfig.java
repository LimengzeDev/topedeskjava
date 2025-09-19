package io.netty.bootstrap;

import io.netty.channel.Channel;
import io.netty.resolver.AddressResolverGroup;
import java.net.SocketAddress;

public final class BootstrapConfig extends AbstractBootstrapConfig<Bootstrap, Channel> {
   BootstrapConfig(Bootstrap var1) {
      super(var1);
   }

   public SocketAddress remoteAddress() {
      return ((Bootstrap)this.bootstrap).remoteAddress();
   }

   public AddressResolverGroup<?> resolver() {
      return ((Bootstrap)this.bootstrap).resolver();
   }

   public String toString() {
      StringBuilder var2 = new StringBuilder(super.toString());
      var2.setLength(var2.length() - 1);
      var2.append(", resolver: ");
      var2.append(this.resolver());
      SocketAddress var1 = this.remoteAddress();
      if (var1 != null) {
         var2.append(", remoteAddress: ");
         var2.append(var1);
      }

      var2.append(')');
      return var2.toString();
   }
}
