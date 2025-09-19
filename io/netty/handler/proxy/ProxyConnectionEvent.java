package io.netty.handler.proxy;

import io.netty.util.internal.StringUtil;
import java.net.SocketAddress;
import java.util.Objects;

public final class ProxyConnectionEvent {
   private final String authScheme;
   private final SocketAddress destinationAddress;
   private final String protocol;
   private final SocketAddress proxyAddress;
   private String strVal;

   public ProxyConnectionEvent(String var1, String var2, SocketAddress var3, SocketAddress var4) {
      Objects.requireNonNull(var1, "protocol");
      Objects.requireNonNull(var2, "authScheme");
      Objects.requireNonNull(var3, "proxyAddress");
      Objects.requireNonNull(var4, "destinationAddress");
      this.protocol = var1;
      this.authScheme = var2;
      this.proxyAddress = var3;
      this.destinationAddress = var4;
   }

   public String authScheme() {
      return this.authScheme;
   }

   public <T extends SocketAddress> T destinationAddress() {
      return this.destinationAddress;
   }

   public String protocol() {
      return this.protocol;
   }

   public <T extends SocketAddress> T proxyAddress() {
      return this.proxyAddress;
   }

   public String toString() {
      String var1 = this.strVal;
      if (var1 != null) {
         return var1;
      } else {
         StringBuilder var2 = new StringBuilder(128);
         var2.append(StringUtil.simpleClassName((Object)this));
         var2.append('(');
         var2.append(this.protocol);
         var2.append(", ");
         var2.append(this.authScheme);
         var2.append(", ");
         var2.append(this.proxyAddress);
         var2.append(" => ");
         var2.append(this.destinationAddress);
         var2.append(')');
         var1 = var2.toString();
         this.strVal = var1;
         return var1;
      }
   }
}
