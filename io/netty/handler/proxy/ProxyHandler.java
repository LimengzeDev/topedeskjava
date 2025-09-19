package io.netty.handler.proxy;

import io.netty.channel.Channel;
import io.netty.channel.ChannelDuplexHandler;
import io.netty.channel.ChannelFuture;
import io.netty.channel.ChannelFutureListener;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelPromise;
import io.netty.channel.PendingWriteQueue;
import io.netty.util.ReferenceCountUtil;
import io.netty.util.concurrent.DefaultPromise;
import io.netty.util.concurrent.EventExecutor;
import io.netty.util.concurrent.Future;
import io.netty.util.concurrent.ScheduledFuture;
import io.netty.util.internal.logging.InternalLogger;
import io.netty.util.internal.logging.InternalLoggerFactory;
import java.net.SocketAddress;
import java.nio.channels.ConnectionPendingException;
import java.util.Objects;
import java.util.concurrent.TimeUnit;

public abstract class ProxyHandler extends ChannelDuplexHandler {
   static final String AUTH_NONE = "none";
   private static final long DEFAULT_CONNECT_TIMEOUT_MILLIS = 10000L;
   private static final InternalLogger logger = InternalLoggerFactory.getInstance(ProxyHandler.class);
   private final LazyChannelPromise connectPromise = new LazyChannelPromise(this);
   private ScheduledFuture<?> connectTimeoutFuture;
   private volatile long connectTimeoutMillis = 10000L;
   private volatile ChannelHandlerContext ctx;
   private volatile SocketAddress destinationAddress;
   private boolean finished;
   private boolean flushedPrematurely;
   private PendingWriteQueue pendingWrites;
   private final SocketAddress proxyAddress;
   private boolean suppressChannelReadComplete;
   private final ChannelFutureListener writeListener = new ChannelFutureListener(this) {
      final ProxyHandler this$0;

      {
         this.this$0 = var1;
      }

      public void operationComplete(ChannelFuture var1) throws Exception {
         if (!var1.isSuccess()) {
            this.this$0.setConnectFailure(var1.cause());
         }

      }
   };

   protected ProxyHandler(SocketAddress var1) {
      Objects.requireNonNull(var1, "proxyAddress");
      this.proxyAddress = var1;
   }

   private void addPendingWrite(ChannelHandlerContext var1, Object var2, ChannelPromise var3) {
      PendingWriteQueue var5 = this.pendingWrites;
      PendingWriteQueue var4 = var5;
      if (var5 == null) {
         var4 = new PendingWriteQueue(var1);
         this.pendingWrites = var4;
      }

      var4.add(var2, var3);
   }

   private void cancelConnectTimeoutFuture() {
      ScheduledFuture var1 = this.connectTimeoutFuture;
      if (var1 != null) {
         var1.cancel(false);
         this.connectTimeoutFuture = null;
      }

   }

   private void failPendingWrites(Throwable var1) {
      PendingWriteQueue var2 = this.pendingWrites;
      if (var2 != null) {
         var2.removeAndFailAll(var1);
         this.pendingWrites = null;
      }

   }

   private void failPendingWritesAndClose(Throwable var1) {
      this.failPendingWrites(var1);
      this.connectPromise.tryFailure(var1);
      this.ctx.fireExceptionCaught(var1);
      this.ctx.close();
   }

   private static void readIfNeeded(ChannelHandlerContext var0) {
      if (!var0.channel().config().isAutoRead()) {
         var0.read();
      }

   }

   private boolean safeRemoveDecoder() {
      try {
         this.removeDecoder(this.ctx);
         return true;
      } catch (Exception var2) {
         logger.warn("Failed to remove proxy decoders:", (Throwable)var2);
         return false;
      }
   }

   private boolean safeRemoveEncoder() {
      try {
         this.removeEncoder(this.ctx);
         return true;
      } catch (Exception var2) {
         logger.warn("Failed to remove proxy encoders:", (Throwable)var2);
         return false;
      }
   }

   private void sendInitialMessage(ChannelHandlerContext var1) throws Exception {
      long var2 = this.connectTimeoutMillis;
      if (var2 > 0L) {
         this.connectTimeoutFuture = var1.executor().schedule(new Runnable(this) {
            final ProxyHandler this$0;

            {
               this.this$0 = var1;
            }

            public void run() {
               if (!this.this$0.connectPromise.isDone()) {
                  this.this$0.setConnectFailure(new ProxyConnectException(this.this$0.exceptionMessage("timeout")));
               }

            }
         }, var2, TimeUnit.MILLISECONDS);
      }

      Object var4 = this.newInitialMessage(var1);
      if (var4 != null) {
         this.sendToProxyServer(var4);
      }

      readIfNeeded(var1);
   }

   private void setConnectFailure(Throwable var1) {
      this.finished = true;
      this.cancelConnectTimeoutFuture();
      if (!this.connectPromise.isDone()) {
         Object var2 = var1;
         if (!(var1 instanceof ProxyConnectException)) {
            var2 = new ProxyConnectException(this.exceptionMessage(var1.toString()), var1);
         }

         this.safeRemoveDecoder();
         this.safeRemoveEncoder();
         this.failPendingWritesAndClose((Throwable)var2);
      }

   }

   private void setConnectSuccess() {
      this.finished = true;
      this.cancelConnectTimeoutFuture();
      if (!this.connectPromise.isDone()) {
         boolean var1 = this.safeRemoveEncoder();
         this.ctx.fireUserEventTriggered(new ProxyConnectionEvent(this.protocol(), this.authScheme(), this.proxyAddress, this.destinationAddress));
         if (true & var1 & this.safeRemoveDecoder()) {
            this.writePendingWrites();
            if (this.flushedPrematurely) {
               this.ctx.flush();
            }

            this.connectPromise.trySuccess(this.ctx.channel());
         } else {
            this.failPendingWritesAndClose(new ProxyConnectException("failed to remove all codec handlers added by the proxy handler; bug?"));
         }
      }

   }

   private void writePendingWrites() {
      PendingWriteQueue var1 = this.pendingWrites;
      if (var1 != null) {
         var1.removeAndWriteAll();
         this.pendingWrites = null;
      }

   }

   protected abstract void addCodec(ChannelHandlerContext var1) throws Exception;

   public abstract String authScheme();

   public final void channelActive(ChannelHandlerContext var1) throws Exception {
      this.sendInitialMessage(var1);
      var1.fireChannelActive();
   }

   public final void channelInactive(ChannelHandlerContext var1) throws Exception {
      if (this.finished) {
         var1.fireChannelInactive();
      } else {
         this.setConnectFailure(new ProxyConnectException(this.exceptionMessage("disconnected")));
      }

   }

   public final void channelRead(ChannelHandlerContext var1, Object var2) throws Exception {
      if (this.finished) {
         this.suppressChannelReadComplete = false;
         var1.fireChannelRead(var2);
      } else {
         this.suppressChannelReadComplete = true;

         try {
            if (this.handleResponse(var1, var2)) {
               this.setConnectSuccess();
            }
         } catch (Throwable var4) {
            ReferenceCountUtil.release(var2);
            this.setConnectFailure(var4);
            return;
         }

         ReferenceCountUtil.release(var2);
      }

   }

   public final void channelReadComplete(ChannelHandlerContext var1) throws Exception {
      if (this.suppressChannelReadComplete) {
         this.suppressChannelReadComplete = false;
         readIfNeeded(var1);
      } else {
         var1.fireChannelReadComplete();
      }

   }

   public final void connect(ChannelHandlerContext var1, SocketAddress var2, SocketAddress var3, ChannelPromise var4) throws Exception {
      if (this.destinationAddress != null) {
         var4.setFailure(new ConnectionPendingException());
      } else {
         this.destinationAddress = var2;
         var1.connect(this.proxyAddress, var3, var4);
      }
   }

   public final Future<Channel> connectFuture() {
      return this.connectPromise;
   }

   public final long connectTimeoutMillis() {
      return this.connectTimeoutMillis;
   }

   public final <T extends SocketAddress> T destinationAddress() {
      return this.destinationAddress;
   }

   public final void exceptionCaught(ChannelHandlerContext var1, Throwable var2) throws Exception {
      if (this.finished) {
         var1.fireExceptionCaught(var2);
      } else {
         this.setConnectFailure(var2);
      }

   }

   protected final String exceptionMessage(String var1) {
      String var2 = var1;
      if (var1 == null) {
         var2 = "";
      }

      StringBuilder var3 = new StringBuilder(var2.length() + 128);
      var3.append(this.protocol());
      var3.append(", ");
      var3.append(this.authScheme());
      var3.append(", ");
      var3.append(this.proxyAddress);
      var3.append(" => ");
      var3.append(this.destinationAddress);
      if (!var2.isEmpty()) {
         var3.append(", ");
         var3.append(var2);
      }

      return var3.toString();
   }

   public final void flush(ChannelHandlerContext var1) throws Exception {
      if (this.finished) {
         this.writePendingWrites();
         var1.flush();
      } else {
         this.flushedPrematurely = true;
      }

   }

   protected abstract boolean handleResponse(ChannelHandlerContext var1, Object var2) throws Exception;

   public final void handlerAdded(ChannelHandlerContext var1) throws Exception {
      this.ctx = var1;
      this.addCodec(var1);
      if (var1.channel().isActive()) {
         this.sendInitialMessage(var1);
      }

   }

   public final boolean isConnected() {
      return this.connectPromise.isSuccess();
   }

   protected abstract Object newInitialMessage(ChannelHandlerContext var1) throws Exception;

   public abstract String protocol();

   public final <T extends SocketAddress> T proxyAddress() {
      return this.proxyAddress;
   }

   protected abstract void removeDecoder(ChannelHandlerContext var1) throws Exception;

   protected abstract void removeEncoder(ChannelHandlerContext var1) throws Exception;

   protected final void sendToProxyServer(Object var1) {
      this.ctx.writeAndFlush(var1).addListener(this.writeListener);
   }

   public final void setConnectTimeoutMillis(long var1) {
      long var3 = var1;
      if (var1 <= 0L) {
         var3 = 0L;
      }

      this.connectTimeoutMillis = var3;
   }

   public final void write(ChannelHandlerContext var1, Object var2, ChannelPromise var3) throws Exception {
      if (this.finished) {
         this.writePendingWrites();
         var1.write(var2, var3);
      } else {
         this.addPendingWrite(var1, var2, var3);
      }

   }

   private final class LazyChannelPromise extends DefaultPromise<Channel> {
      final ProxyHandler this$0;

      private LazyChannelPromise(ProxyHandler var1) {
         this.this$0 = var1;
      }

      // $FF: synthetic method
      LazyChannelPromise(ProxyHandler var1, Object var2) {
         this(var1);
      }

      protected EventExecutor executor() {
         if (this.this$0.ctx != null) {
            return this.this$0.ctx.executor();
         } else {
            throw new IllegalStateException();
         }
      }
   }
}
