package io.netty.channel.socket.oio;

import io.netty.buffer.ByteBuf;
import io.netty.channel.Channel;
import io.netty.channel.ChannelException;
import io.netty.channel.ChannelFuture;
import io.netty.channel.ChannelFutureListener;
import io.netty.channel.ChannelPromise;
import io.netty.channel.ConnectTimeoutException;
import io.netty.channel.EventLoop;
import io.netty.channel.oio.OioByteStreamChannel;
import io.netty.channel.socket.ServerSocketChannel;
import io.netty.channel.socket.SocketChannel;
import io.netty.util.internal.SocketUtils;
import io.netty.util.internal.logging.InternalLogger;
import io.netty.util.internal.logging.InternalLoggerFactory;
import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.net.SocketAddress;
import java.net.SocketTimeoutException;

public class OioSocketChannel extends OioByteStreamChannel implements SocketChannel {
   private static final InternalLogger logger = InternalLoggerFactory.getInstance(OioSocketChannel.class);
   private final OioSocketChannelConfig config;
   private final Socket socket;

   public OioSocketChannel() {
      this(new Socket());
   }

   public OioSocketChannel(Channel var1, Socket var2) {
      super(var1);
      this.socket = var2;
      this.config = new DefaultOioSocketChannelConfig(this, var2);

      try {
         if (var2.isConnected()) {
            this.activate(var2.getInputStream(), var2.getOutputStream());
         }

         var2.setSoTimeout(1000);
      } catch (Exception var8) {
         ChannelException var10 = new ChannelException("failed to initialize a socket", var8);
         throw var10;
      } finally {
         try {
            var2.close();
         } catch (IOException var7) {
            logger.warn("Failed to close a socket.", (Throwable)var7);
         }

      }
   }

   public OioSocketChannel(Socket var1) {
      this((Channel)null, var1);
   }

   private static void shutdownDone(ChannelFuture var0, ChannelFuture var1, ChannelPromise var2) {
      Throwable var3 = var0.cause();
      Throwable var4 = var1.cause();
      if (var3 != null) {
         if (var4 != null) {
            logger.debug("Exception suppressed because a previous exception occurred.", var4);
         }

         var2.setFailure(var3);
      } else if (var4 != null) {
         var2.setFailure(var4);
      } else {
         var2.setSuccess();
      }

   }

   private void shutdownInput0(ChannelPromise var1) {
      try {
         this.socket.shutdownInput();
         var1.setSuccess();
      } catch (Throwable var4) {
         var1.setFailure(var4);
         return;
      }

   }

   private void shutdownOutput0() throws IOException {
      this.socket.shutdownOutput();
   }

   private void shutdownOutput0(ChannelPromise var1) {
      try {
         this.shutdownOutput0();
         var1.setSuccess();
      } catch (Throwable var4) {
         var1.setFailure(var4);
         return;
      }

   }

   private void shutdownOutputDone(ChannelFuture var1, ChannelPromise var2) {
      ChannelFuture var3 = this.shutdownInput();
      if (var3.isDone()) {
         shutdownDone(var1, var3, var2);
      } else {
         var3.addListener(new ChannelFutureListener(this, var1, var2) {
            final OioSocketChannel this$0;
            final ChannelPromise val$promise;
            final ChannelFuture val$shutdownOutputFuture;

            {
               this.this$0 = var1;
               this.val$shutdownOutputFuture = var2;
               this.val$promise = var3;
            }

            public void operationComplete(ChannelFuture var1) throws Exception {
               OioSocketChannel.shutdownDone(this.val$shutdownOutputFuture, var1, this.val$promise);
            }
         });
      }

   }

   protected boolean checkInputShutdown() {
      if (this.isInputShutdown()) {
         try {
            Thread.sleep((long)this.config().getSoTimeout());
         } finally {
            return true;
         }

         return true;
      } else {
         return false;
      }
   }

   final void clearReadPending0() {
      this.clearReadPending();
   }

   public OioSocketChannelConfig config() {
      return this.config;
   }

   protected void doBind(SocketAddress var1) throws Exception {
      SocketUtils.bind(this.socket, var1);
   }

   protected void doClose() throws Exception {
      this.socket.close();
   }

   protected void doConnect(SocketAddress var1, SocketAddress var2) throws Exception {
      if (var2 != null) {
         SocketUtils.bind(this.socket, var2);
      }

      try {
         SocketUtils.connect(this.socket, var1, this.config().getConnectTimeoutMillis());
         this.activate(this.socket.getInputStream(), this.socket.getOutputStream());
      } catch (SocketTimeoutException var7) {
         StringBuilder var3 = new StringBuilder();
         var3.append("connection timed out: ");
         var3.append(var1);
         ConnectTimeoutException var9 = new ConnectTimeoutException(var3.toString());
         var9.setStackTrace(var7.getStackTrace());
         throw var9;
      } finally {
         this.doClose();
      }
   }

   protected void doDisconnect() throws Exception {
      this.doClose();
   }

   protected int doReadBytes(ByteBuf var1) throws Exception {
      if (this.socket.isClosed()) {
         return -1;
      } else {
         try {
            int var2 = super.doReadBytes(var1);
            return var2;
         } catch (SocketTimeoutException var3) {
            return 0;
         }
      }
   }

   protected final void doShutdownOutput() throws Exception {
      this.shutdownOutput0();
   }

   public boolean isActive() {
      boolean var1;
      if (!this.socket.isClosed() && this.socket.isConnected()) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public boolean isInputShutdown() {
      boolean var1;
      if (!this.socket.isInputShutdown() && this.isActive()) {
         var1 = false;
      } else {
         var1 = true;
      }

      return var1;
   }

   public boolean isOpen() {
      return this.socket.isClosed() ^ true;
   }

   public boolean isOutputShutdown() {
      boolean var1;
      if (!this.socket.isOutputShutdown() && this.isActive()) {
         var1 = false;
      } else {
         var1 = true;
      }

      return var1;
   }

   public boolean isShutdown() {
      boolean var1;
      if ((!this.socket.isInputShutdown() || !this.socket.isOutputShutdown()) && this.isActive()) {
         var1 = false;
      } else {
         var1 = true;
      }

      return var1;
   }

   public InetSocketAddress localAddress() {
      return (InetSocketAddress)super.localAddress();
   }

   protected SocketAddress localAddress0() {
      return this.socket.getLocalSocketAddress();
   }

   public ServerSocketChannel parent() {
      return (ServerSocketChannel)super.parent();
   }

   public InetSocketAddress remoteAddress() {
      return (InetSocketAddress)super.remoteAddress();
   }

   protected SocketAddress remoteAddress0() {
      return this.socket.getRemoteSocketAddress();
   }

   @Deprecated
   protected void setReadPending(boolean var1) {
      super.setReadPending(var1);
   }

   public ChannelFuture shutdown() {
      return this.shutdown(this.newPromise());
   }

   public ChannelFuture shutdown(ChannelPromise var1) {
      ChannelFuture var2 = this.shutdownOutput();
      if (var2.isDone()) {
         this.shutdownOutputDone(var2, var1);
      } else {
         var2.addListener(new ChannelFutureListener(this, var1) {
            final OioSocketChannel this$0;
            final ChannelPromise val$promise;

            {
               this.this$0 = var1;
               this.val$promise = var2;
            }

            public void operationComplete(ChannelFuture var1) throws Exception {
               this.this$0.shutdownOutputDone(var1, this.val$promise);
            }
         });
      }

      return var1;
   }

   public ChannelFuture shutdownInput() {
      return this.shutdownInput(this.newPromise());
   }

   public ChannelFuture shutdownInput(ChannelPromise var1) {
      EventLoop var2 = this.eventLoop();
      if (var2.inEventLoop()) {
         this.shutdownInput0(var1);
      } else {
         var2.execute(new Runnable(this, var1) {
            final OioSocketChannel this$0;
            final ChannelPromise val$promise;

            {
               this.this$0 = var1;
               this.val$promise = var2;
            }

            public void run() {
               this.this$0.shutdownInput0(this.val$promise);
            }
         });
      }

      return var1;
   }

   public ChannelFuture shutdownOutput() {
      return this.shutdownOutput(this.newPromise());
   }

   public ChannelFuture shutdownOutput(ChannelPromise var1) {
      EventLoop var2 = this.eventLoop();
      if (var2.inEventLoop()) {
         this.shutdownOutput0(var1);
      } else {
         var2.execute(new Runnable(this, var1) {
            final OioSocketChannel this$0;
            final ChannelPromise val$promise;

            {
               this.this$0 = var1;
               this.val$promise = var2;
            }

            public void run() {
               this.this$0.shutdownOutput0(this.val$promise);
            }
         });
      }

      return var1;
   }
}
