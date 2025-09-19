package com.tpln.netty.socket;

import com.tpln.netty.TpNetty;
import com.tpln.netty.util.NetUti;
import io.netty.bootstrap.Bootstrap;
import io.netty.channel.Channel;
import io.netty.channel.ChannelFuture;
import io.netty.channel.ChannelHandler;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelInboundHandlerAdapter;
import io.netty.channel.ChannelInitializer;
import io.netty.channel.ChannelPipeline;
import io.netty.channel.ChannelHandler.Sharable;
import io.netty.channel.socket.SocketChannel;
import io.netty.util.Timeout;
import io.netty.util.Timer;
import io.netty.util.TimerTask;
import io.netty.util.concurrent.Future;
import java.util.Arrays;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Sharable
@Metadata(
   d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b'\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004B7\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\u0006\u0010\u000f\u001a\u00020\n¢\u0006\u0002\u0010\u0010J\u0012\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0016J\u0012\u0010\u0016\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0016J\u001c\u0010\u0017\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u00152\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019H\u0016J\u0012\u0010\u001a\u001a\u00020\u00132\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cH\u0016R\u000e\u0010\u0011\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001d"},
   d2 = {"Lcom/tpln/netty/socket/ConnectionWatchdog;", "Lio/netty/channel/ChannelInboundHandlerAdapter;", "Lio/netty/util/TimerTask;", "Lcom/tpln/netty/socket/ChannelHandlerHolder;", "Lcom/tpln/netty/socket/ReconnectSuccessHolder;", "bootstrap", "Lio/netty/bootstrap/Bootstrap;", "timer", "Lio/netty/util/Timer;", "port", "", "host", "", "reconnect", "", "messageSource", "(Lio/netty/bootstrap/Bootstrap;Lio/netty/util/Timer;ILjava/lang/String;ZI)V", "attempts", "channelActive", "", "ctx", "Lio/netty/channel/ChannelHandlerContext;", "channelInactive", "exceptionCaught", "cause", "", "run", "p0", "Lio/netty/util/Timeout;", "netty_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public abstract class ConnectionWatchdog extends ChannelInboundHandlerAdapter implements TimerTask, ChannelHandlerHolder, ReconnectSuccessHolder {
   private int attempts;
   private final Bootstrap bootstrap;
   private final String host;
   private final int messageSource;
   private final int port;
   private final boolean reconnect;
   private final Timer timer;

   // $FF: synthetic method
   public static void $r8$lambda$QIhWWIRpBak5P7Qrmia6P26csEA(ChannelFuture var0, ConnectionWatchdog var1, Future var2) {
      run$lambda-1(var0, var1, var2);
   }

   public ConnectionWatchdog(Bootstrap var1, Timer var2, int var3, String var4, boolean var5, int var6) {
      Intrinsics.checkNotNullParameter(var1, "bootstrap");
      Intrinsics.checkNotNullParameter(var4, "host");
      super();
      this.bootstrap = var1;
      this.timer = var2;
      this.port = var3;
      this.host = var4;
      this.reconnect = var5;
      this.messageSource = var6;
   }

   private static final void run$lambda_1/* $FF was: run$lambda-1*/(ChannelFuture var0, ConnectionWatchdog var1, Future var2) {
      Intrinsics.checkNotNullParameter(var0, "$future");
      Intrinsics.checkNotNullParameter(var1, "this$0");
      if (!var2.isSuccess()) {
         NetUti.INSTANCE.nettLog("reconnect fail");
         Objects.requireNonNull(var2, "null cannot be cast to non-null type io.netty.channel.ChannelFuture");
         ((ChannelFuture)var2).channel().pipeline().fireChannelInactive();
      } else {
         Channel var3 = var0.channel();
         Objects.requireNonNull(var3, "null cannot be cast to non-null type io.netty.channel.socket.SocketChannel");
         var1.reconnectSuccess((SocketChannel)var3);
         NetUti.INSTANCE.nettLog("reconnect success");
      }

   }

   public void channelActive(ChannelHandlerContext var1) {
      super.channelActive(var1);
      NettyClient var3 = TpNetty.INSTANCE.getNettyClient(this.messageSource);
      boolean var2 = true;
      if (var3 == null || !var3.getUserIsOnline()) {
         var2 = false;
      }

      if (var2) {
         this.attempts = 0;
         if (var1 != null) {
            var1.fireChannelActive();
         }
      }

   }

   public void channelInactive(ChannelHandlerContext var1) {
      super.channelInactive(var1);
      NettyClient var3 = TpNetty.INSTANCE.getNettyClient(this.messageSource);
      boolean var2 = true;
      if (var3 == null || !var3.getUserIsOnline()) {
         var2 = false;
      }

      if (var2) {
         if (this.reconnect) {
            NetUti.INSTANCE.nettLog("channelInactive，will reconnect");
            Timer var4 = this.timer;
            if (var4 != null) {
               var4.newTimeout((TimerTask)this, 10L, TimeUnit.SECONDS);
            }
         }

         if (var1 != null) {
            var1.fireChannelInactive();
         }
      }

   }

   public void exceptionCaught(ChannelHandlerContext var1, Throwable var2) {
      Channel var3;
      if (var1 != null) {
         var3 = var1.channel();
      } else {
         var3 = null;
      }

      if (var3 != null && var3.isActive()) {
         var1.close();
      }

   }

   public void run(Timeout var1) {
      NettyClient var7 = TpNetty.INSTANCE.getNettyClient(this.messageSource);
      boolean var2 = true;
      if (var7 == null || !var7.getUserIsOnline()) {
         var2 = false;
      }

      if (var2) {
         Bootstrap var8 = this.bootstrap;
         synchronized(var8){}

         ChannelFuture var9;
         try {
            Bootstrap var4 = this.bootstrap;
            ChannelInitializer var3 = new ChannelInitializer<Channel>(this) {
               final ConnectionWatchdog this$0;

               {
                  this.this$0 = var1;
               }

               protected void initChannel(Channel var1) {
                  Intrinsics.checkNotNullParameter(var1, "ch");
                  ChannelPipeline var3 = var1.pipeline();
                  ChannelHandler[] var2 = this.this$0.handlers();
                  var3.addLast((ChannelHandler[])Arrays.copyOf(var2, var2.length));
               }
            };
            var4.handler((ChannelHandler)var3);
            var9 = this.bootstrap.connect(this.host, this.port);
         } finally {
            ;
         }

         Intrinsics.checkNotNullExpressionValue(var9, "synchronized(bootstrap) …host, port)\n            }");
         var9.addListener(new ConnectionWatchdog$$ExternalSyntheticLambda0(var9, this));
      }

   }
}
