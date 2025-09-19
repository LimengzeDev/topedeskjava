package io.netty.channel;

import io.netty.util.concurrent.EventExecutor;
import java.util.Objects;

final class DefaultChannelHandlerContext extends AbstractChannelHandlerContext {
   private final ChannelHandler handler;

   DefaultChannelHandlerContext(DefaultChannelPipeline var1, EventExecutor var2, String var3, ChannelHandler var4) {
      super(var1, var2, var3, isInbound(var4), isOutbound(var4));
      Objects.requireNonNull(var4, "handler");
      this.handler = var4;
   }

   private static boolean isInbound(ChannelHandler var0) {
      return var0 instanceof ChannelInboundHandler;
   }

   private static boolean isOutbound(ChannelHandler var0) {
      return var0 instanceof ChannelOutboundHandler;
   }

   public ChannelHandler handler() {
      return this.handler;
   }
}
