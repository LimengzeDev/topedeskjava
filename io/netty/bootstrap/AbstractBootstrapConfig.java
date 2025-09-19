package io.netty.bootstrap;

import io.netty.channel.Channel;
import io.netty.channel.ChannelHandler;
import io.netty.channel.ChannelOption;
import io.netty.channel.EventLoopGroup;
import io.netty.util.AttributeKey;
import io.netty.util.internal.ObjectUtil;
import io.netty.util.internal.StringUtil;
import java.net.SocketAddress;
import java.util.Map;

public abstract class AbstractBootstrapConfig<B extends AbstractBootstrap<B, C>, C extends Channel> {
   protected final B bootstrap;

   protected AbstractBootstrapConfig(B var1) {
      this.bootstrap = (AbstractBootstrap)ObjectUtil.checkNotNull(var1, "bootstrap");
   }

   public final Map<AttributeKey<?>, Object> attrs() {
      return this.bootstrap.attrs();
   }

   public final ChannelFactory<? extends C> channelFactory() {
      return this.bootstrap.channelFactory();
   }

   public final EventLoopGroup group() {
      return this.bootstrap.group();
   }

   public final ChannelHandler handler() {
      return this.bootstrap.handler();
   }

   public final SocketAddress localAddress() {
      return this.bootstrap.localAddress();
   }

   public final Map<ChannelOption<?>, Object> options() {
      return this.bootstrap.options();
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append(StringUtil.simpleClassName((Object)this));
      var1.append('(');
      EventLoopGroup var2 = this.group();
      if (var2 != null) {
         var1.append("group: ");
         var1.append(StringUtil.simpleClassName((Object)var2));
         var1.append(", ");
      }

      ChannelFactory var3 = this.channelFactory();
      if (var3 != null) {
         var1.append("channelFactory: ");
         var1.append(var3);
         var1.append(", ");
      }

      SocketAddress var4 = this.localAddress();
      if (var4 != null) {
         var1.append("localAddress: ");
         var1.append(var4);
         var1.append(", ");
      }

      Map var5 = this.options();
      if (!var5.isEmpty()) {
         var1.append("options: ");
         var1.append(var5);
         var1.append(", ");
      }

      var5 = this.attrs();
      if (!var5.isEmpty()) {
         var1.append("attrs: ");
         var1.append(var5);
         var1.append(", ");
      }

      ChannelHandler var6 = this.handler();
      if (var6 != null) {
         var1.append("handler: ");
         var1.append(var6);
         var1.append(", ");
      }

      if (var1.charAt(var1.length() - 1) == '(') {
         var1.append(')');
      } else {
         var1.setCharAt(var1.length() - 2, ')');
         var1.setLength(var1.length() - 1);
      }

      return var1.toString();
   }
}
