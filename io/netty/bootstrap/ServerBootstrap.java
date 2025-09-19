package io.netty.bootstrap;

import io.netty.channel.Channel;
import io.netty.channel.ChannelConfig;
import io.netty.channel.ChannelFuture;
import io.netty.channel.ChannelFutureListener;
import io.netty.channel.ChannelHandler;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelInboundHandlerAdapter;
import io.netty.channel.ChannelOption;
import io.netty.channel.ChannelPipeline;
import io.netty.channel.EventLoopGroup;
import io.netty.channel.ServerChannel;
import io.netty.util.AttributeKey;
import io.netty.util.internal.logging.InternalLogger;
import io.netty.util.internal.logging.InternalLoggerFactory;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.TimeUnit;

public class ServerBootstrap extends AbstractBootstrap<ServerBootstrap, ServerChannel> {
   private static final InternalLogger logger = InternalLoggerFactory.getInstance(ServerBootstrap.class);
   private final Map<AttributeKey<?>, Object> childAttrs = new LinkedHashMap();
   private volatile EventLoopGroup childGroup;
   private volatile ChannelHandler childHandler;
   private final Map<ChannelOption<?>, Object> childOptions = new LinkedHashMap();
   private final ServerBootstrapConfig config = new ServerBootstrapConfig(this);

   public ServerBootstrap() {
   }

   private ServerBootstrap(ServerBootstrap param1) {
      // $FF: Couldn't be decompiled
   }

   private static Map.Entry<AttributeKey<?>, Object>[] newAttrArray(int var0) {
      return new Map.Entry[var0];
   }

   private static Map.Entry<ChannelOption<?>, Object>[] newOptionArray(int var0) {
      return new Map.Entry[var0];
   }

   public <T> ServerBootstrap childAttr(AttributeKey<T> var1, T var2) {
      Objects.requireNonNull(var1, "childKey");
      if (var2 == null) {
         this.childAttrs.remove(var1);
      } else {
         this.childAttrs.put(var1, var2);
      }

      return this;
   }

   final Map<AttributeKey<?>, Object> childAttrs() {
      return copiedMap(this.childAttrs);
   }

   @Deprecated
   public EventLoopGroup childGroup() {
      return this.childGroup;
   }

   public ServerBootstrap childHandler(ChannelHandler var1) {
      Objects.requireNonNull(var1, "childHandler");
      this.childHandler = var1;
      return this;
   }

   final ChannelHandler childHandler() {
      return this.childHandler;
   }

   public <T> ServerBootstrap childOption(ChannelOption<T> param1, T param2) {
      // $FF: Couldn't be decompiled
   }

   final Map<ChannelOption<?>, Object> childOptions() {
      return copiedMap(this.childOptions);
   }

   public ServerBootstrap clone() {
      return new ServerBootstrap(this);
   }

   public final ServerBootstrapConfig config() {
      return this.config;
   }

   public ServerBootstrap group(EventLoopGroup var1) {
      return this.group(var1, var1);
   }

   public ServerBootstrap group(EventLoopGroup var1, EventLoopGroup var2) {
      super.group(var1);
      Objects.requireNonNull(var2, "childGroup");
      if (this.childGroup == null) {
         this.childGroup = var2;
         return this;
      } else {
         throw new IllegalStateException("childGroup set already");
      }
   }

   void init(Channel param1) throws Exception {
      // $FF: Couldn't be decompiled
   }

   public ServerBootstrap validate() {
      super.validate();
      if (this.childHandler != null) {
         if (this.childGroup == null) {
            logger.warn("childGroup is not set. Using parentGroup instead.");
            this.childGroup = this.config.group();
         }

         return this;
      } else {
         throw new IllegalStateException("childHandler not set");
      }
   }

   private static class ServerBootstrapAcceptor extends ChannelInboundHandlerAdapter {
      private final Map.Entry<AttributeKey<?>, Object>[] childAttrs;
      private final EventLoopGroup childGroup;
      private final ChannelHandler childHandler;
      private final Map.Entry<ChannelOption<?>, Object>[] childOptions;
      private final Runnable enableAutoReadTask;

      ServerBootstrapAcceptor(Channel var1, EventLoopGroup var2, ChannelHandler var3, Map.Entry<ChannelOption<?>, Object>[] var4, Map.Entry<AttributeKey<?>, Object>[] var5) {
         this.childGroup = var2;
         this.childHandler = var3;
         this.childOptions = var4;
         this.childAttrs = var5;
         this.enableAutoReadTask = new Runnable(this, var1) {
            final ServerBootstrapAcceptor this$0;
            final Channel val$channel;

            {
               this.this$0 = var1;
               this.val$channel = var2;
            }

            public void run() {
               this.val$channel.config().setAutoRead(true);
            }
         };
      }

      private static void forceClose(Channel var0, Throwable var1) {
         var0.unsafe().closeForcibly();
         ServerBootstrap.logger.warn("Failed to register an accepted channel: {}", var0, var1);
      }

      public void channelRead(ChannelHandlerContext var1, Object var2) {
         Channel var8 = (Channel)var2;
         ChannelPipeline var9 = var8.pipeline();
         ChannelHandler var5 = this.childHandler;
         int var3 = 0;
         var9.addLast(var5);
         AbstractBootstrap.setChannelOptions(var8, this.childOptions, ServerBootstrap.logger);
         Map.Entry[] var12 = this.childAttrs;

         for(int var4 = var12.length; var3 < var4; ++var3) {
            Map.Entry var10 = var12[var3];
            var8.attr((AttributeKey)var10.getKey()).set(var10.getValue());
         }

         try {
            ChannelFuture var11 = this.childGroup.register(var8);
            ChannelFutureListener var13 = new ChannelFutureListener(this, var8) {
               final ServerBootstrapAcceptor this$0;
               final Channel val$child;

               {
                  this.this$0 = var1;
                  this.val$child = var2;
               }

               public void operationComplete(ChannelFuture var1) throws Exception {
                  if (!var1.isSuccess()) {
                     ServerBootstrap.ServerBootstrapAcceptor.forceClose(this.val$child, var1.cause());
                  }

               }
            };
            var11.addListener(var13);
         } catch (Throwable var7) {
            forceClose(var8, var7);
            return;
         }

      }

      public void exceptionCaught(ChannelHandlerContext var1, Throwable var2) throws Exception {
         ChannelConfig var3 = var1.channel().config();
         if (var3.isAutoRead()) {
            var3.setAutoRead(false);
            var1.channel().eventLoop().schedule(this.enableAutoReadTask, 1L, TimeUnit.SECONDS);
         }

         var1.fireExceptionCaught(var2);
      }
   }
}
