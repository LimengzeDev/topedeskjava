package io.netty.channel;

import io.netty.util.internal.PlatformDependent;
import io.netty.util.internal.logging.InternalLogger;
import io.netty.util.internal.logging.InternalLoggerFactory;
import java.util.concurrent.ConcurrentMap;

@ChannelHandler.Sharable
public abstract class ChannelInitializer<C extends Channel> extends ChannelInboundHandlerAdapter {
   private static final InternalLogger logger = InternalLoggerFactory.getInstance(ChannelInitializer.class);
   private final ConcurrentMap<ChannelHandlerContext, Boolean> initMap = PlatformDependent.newConcurrentHashMap();

   private boolean initChannel(ChannelHandlerContext var1) throws Exception {
      if (this.initMap.putIfAbsent(var1, Boolean.TRUE) == null) {
         try {
            this.initChannel(var1.channel());
         } catch (Throwable var8) {
            Throwable var2 = var8;

            try {
               this.exceptionCaught(var1, var2);
               return true;
            } finally {
               this.remove(var1);
            }
         }

         return true;
      } else {
         return false;
      }
   }

   private void remove(ChannelHandlerContext var1) {
      try {
         ChannelPipeline var2 = var1.pipeline();
         if (var2.context((ChannelHandler)this) != null) {
            var2.remove((ChannelHandler)this);
         }
      } finally {
         this.initMap.remove(var1);
      }

   }

   public final void channelRegistered(ChannelHandlerContext var1) throws Exception {
      if (this.initChannel(var1)) {
         var1.pipeline().fireChannelRegistered();
      } else {
         var1.fireChannelRegistered();
      }

   }

   public void exceptionCaught(ChannelHandlerContext var1, Throwable var2) throws Exception {
      InternalLogger var3 = logger;
      StringBuilder var4 = new StringBuilder();
      var4.append("Failed to initialize a channel. Closing: ");
      var4.append(var1.channel());
      var3.warn(var4.toString(), var2);
      var1.close();
   }

   public void handlerAdded(ChannelHandlerContext var1) throws Exception {
      if (var1.channel().isRegistered()) {
         this.initChannel(var1);
      }

   }

   protected abstract void initChannel(C var1) throws Exception;
}
