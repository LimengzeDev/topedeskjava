package io.netty.handler.codec.http2;

import io.netty.channel.Channel;
import io.netty.channel.ChannelFuture;
import io.netty.channel.ChannelFutureListener;
import io.netty.channel.ChannelHandler;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelOption;
import io.netty.util.AttributeKey;
import io.netty.util.concurrent.EventExecutor;
import io.netty.util.concurrent.Future;
import io.netty.util.concurrent.Promise;
import io.netty.util.internal.ObjectUtil;
import io.netty.util.internal.StringUtil;
import io.netty.util.internal.logging.InternalLogger;
import io.netty.util.internal.logging.InternalLoggerFactory;
import java.nio.channels.ClosedChannelException;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

public final class Http2StreamChannelBootstrap {
   static final boolean $assertionsDisabled = false;
   private static final InternalLogger logger = InternalLoggerFactory.getInstance(Http2StreamChannelBootstrap.class);
   private final Map<AttributeKey<?>, Object> attrs = new LinkedHashMap();
   private final Channel channel;
   private volatile ChannelHandler handler;
   private final Map<ChannelOption<?>, Object> options = new LinkedHashMap();

   public Http2StreamChannelBootstrap(Channel var1) {
      this.channel = (Channel)ObjectUtil.checkNotNull(var1, "channel");
   }

   private void init(Channel param1) throws Exception {
      // $FF: Couldn't be decompiled
   }

   private static void setChannelOption(Channel var0, ChannelOption<?> var1, Object var2, InternalLogger var3) {
      try {
         if (!var0.config().setOption(var1, var2)) {
            var3.warn("Unknown channel option '{}' for channel '{}'", var1, var0);
         }
      } catch (Throwable var6) {
         var3.warn("Failed to set channel option '{}' with value '{}' for channel '{}'", var1, var2, var0, var6);
         return;
      }

   }

   private static void setChannelOptions(Channel var0, Map<ChannelOption<?>, Object> var1, InternalLogger var2) {
      Iterator var4 = var1.entrySet().iterator();

      while(var4.hasNext()) {
         Map.Entry var3 = (Map.Entry)var4.next();
         setChannelOption(var0, (ChannelOption)var3.getKey(), var3.getValue(), var2);
      }

   }

   public <T> Http2StreamChannelBootstrap attr(AttributeKey<T> param1, T param2) {
      // $FF: Couldn't be decompiled
   }

   public Http2StreamChannelBootstrap handler(ChannelHandler var1) {
      this.handler = (ChannelHandler)ObjectUtil.checkNotNull(var1, "handler");
      return this;
   }

   public Future<Http2StreamChannel> open() {
      return this.open(this.channel.eventLoop().newPromise());
   }

   public Future<Http2StreamChannel> open(Promise<Http2StreamChannel> var1) {
      ChannelHandlerContext var3 = this.channel.pipeline().context(Http2MultiplexCodec.class);
      if (var3 == null) {
         if (this.channel.isActive()) {
            StringBuilder var2 = new StringBuilder();
            var2.append(StringUtil.simpleClassName(Http2MultiplexCodec.class));
            var2.append(" must be in the ChannelPipeline of Channel ");
            var2.append(this.channel);
            var1.setFailure(new IllegalStateException(var2.toString()));
         } else {
            var1.setFailure(new ClosedChannelException());
         }
      } else {
         EventExecutor var4 = var3.executor();
         if (var4.inEventLoop()) {
            this.open0(var3, var1);
         } else {
            var4.execute(new Runnable(this, var3, var1) {
               final Http2StreamChannelBootstrap this$0;
               final ChannelHandlerContext val$ctx;
               final Promise val$promise;

               {
                  this.this$0 = var1;
                  this.val$ctx = var2;
                  this.val$promise = var3;
               }

               public void run() {
                  this.this$0.open0(this.val$ctx, this.val$promise);
               }
            });
         }
      }

      return var1;
   }

   public void open0(ChannelHandlerContext var1, Promise<Http2StreamChannel> var2) {
      Http2StreamChannel var3 = ((Http2MultiplexCodec)var1.handler()).newOutboundStream();

      try {
         this.init(var3);
      } catch (Exception var4) {
         var3.unsafe().closeForcibly();
         var2.setFailure(var4);
         return;
      }

      var1.channel().eventLoop().register(var3).addListener(new ChannelFutureListener(this, var2, var3) {
         final Http2StreamChannelBootstrap this$0;
         final Promise val$promise;
         final Http2StreamChannel val$streamChannel;

         {
            this.this$0 = var1;
            this.val$promise = var2;
            this.val$streamChannel = var3;
         }

         public void operationComplete(ChannelFuture var1) throws Exception {
            if (var1.isSuccess()) {
               this.val$promise.setSuccess(this.val$streamChannel);
            } else if (var1.isCancelled()) {
               this.val$promise.cancel(false);
            } else {
               if (this.val$streamChannel.isRegistered()) {
                  this.val$streamChannel.close();
               } else {
                  this.val$streamChannel.unsafe().closeForcibly();
               }

               this.val$promise.setFailure(var1.cause());
            }

         }
      });
   }

   public <T> Http2StreamChannelBootstrap option(ChannelOption<T> param1, T param2) {
      // $FF: Couldn't be decompiled
   }
}
