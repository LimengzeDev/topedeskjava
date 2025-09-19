package io.netty.channel.socket.nio;

import io.netty.buffer.ByteBuf;
import io.netty.channel.AbstractChannel;
import io.netty.channel.Channel;
import io.netty.channel.ChannelException;
import io.netty.channel.ChannelFuture;
import io.netty.channel.ChannelFutureListener;
import io.netty.channel.ChannelOutboundBuffer;
import io.netty.channel.ChannelPromise;
import io.netty.channel.FileRegion;
import io.netty.channel.RecvByteBufAllocator;
import io.netty.channel.nio.AbstractNioByteChannel;
import io.netty.channel.nio.AbstractNioChannel;
import io.netty.channel.nio.NioEventLoop;
import io.netty.channel.socket.DefaultSocketChannelConfig;
import io.netty.channel.socket.ServerSocketChannel;
import io.netty.channel.socket.SocketChannel;
import io.netty.channel.socket.SocketChannelConfig;
import io.netty.util.concurrent.GlobalEventExecutor;
import io.netty.util.internal.PlatformDependent;
import io.netty.util.internal.SocketUtils;
import io.netty.util.internal.logging.InternalLogger;
import io.netty.util.internal.logging.InternalLoggerFactory;
import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.net.SocketAddress;
import java.nio.ByteBuffer;
import java.nio.channels.GatheringByteChannel;
import java.nio.channels.ScatteringByteChannel;
import java.nio.channels.spi.SelectorProvider;
import java.util.concurrent.Executor;

public class NioSocketChannel extends AbstractNioByteChannel implements SocketChannel {
   private static final SelectorProvider DEFAULT_SELECTOR_PROVIDER = SelectorProvider.provider();
   private static final InternalLogger logger = InternalLoggerFactory.getInstance(NioSocketChannel.class);
   private final SocketChannelConfig config;

   public NioSocketChannel() {
      this(DEFAULT_SELECTOR_PROVIDER);
   }

   public NioSocketChannel(Channel var1, java.nio.channels.SocketChannel var2) {
      super(var1, var2);
      this.config = new NioSocketChannelConfig(this, this, var2.socket());
   }

   public NioSocketChannel(java.nio.channels.SocketChannel var1) {
      this((Channel)null, var1);
   }

   public NioSocketChannel(SelectorProvider var1) {
      this(newSocket(var1));
   }

   private void adjustMaxBytesPerGatheringWrite(int var1, int var2, int var3) {
      if (var1 == var2) {
         var1 <<= 1;
         if (var1 > var3) {
            ((NioSocketChannelConfig)this.config).setMaxBytesPerGatheringWrite(var1);
         }
      } else if (var1 > 4096) {
         var1 >>>= 1;
         if (var2 < var1) {
            ((NioSocketChannelConfig)this.config).setMaxBytesPerGatheringWrite(var1);
         }
      }

   }

   private void doBind0(SocketAddress var1) throws Exception {
      if (PlatformDependent.javaVersion() >= 7) {
         SocketUtils.bind(this.javaChannel(), var1);
      } else {
         SocketUtils.bind(this.javaChannel().socket(), var1);
      }

   }

   private static java.nio.channels.SocketChannel newSocket(SelectorProvider var0) {
      try {
         java.nio.channels.SocketChannel var2 = var0.openSocketChannel();
         return var2;
      } catch (IOException var1) {
         throw new ChannelException("Failed to open a socket.", var1);
      }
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

   private void shutdownInput0() throws Exception {
      if (PlatformDependent.javaVersion() >= 7) {
         this.javaChannel().shutdownInput();
      } else {
         this.javaChannel().socket().shutdownInput();
      }

   }

   private void shutdownInput0(ChannelPromise var1) {
      try {
         this.shutdownInput0();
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
            final NioSocketChannel this$0;
            final ChannelPromise val$promise;
            final ChannelFuture val$shutdownOutputFuture;

            {
               this.this$0 = var1;
               this.val$shutdownOutputFuture = var2;
               this.val$promise = var3;
            }

            public void operationComplete(ChannelFuture var1) throws Exception {
               NioSocketChannel.shutdownDone(this.val$shutdownOutputFuture, var1, this.val$promise);
            }
         });
      }

   }

   public SocketChannelConfig config() {
      return this.config;
   }

   protected void doBind(SocketAddress var1) throws Exception {
      this.doBind0(var1);
   }

   protected void doClose() throws Exception {
      super.doClose();
      this.javaChannel().close();
   }

   protected boolean doConnect(SocketAddress var1, SocketAddress var2) throws Exception {
      if (var2 != null) {
         this.doBind0(var2);
      }

      Throwable var10000;
      label81: {
         boolean var10001;
         boolean var3;
         try {
            var3 = SocketUtils.connect(this.javaChannel(), var1);
         } catch (Throwable var9) {
            var10000 = var9;
            var10001 = false;
            break label81;
         }

         if (var3) {
            return var3;
         }

         label71:
         try {
            this.selectionKey().interestOps(8);
            return var3;
         } catch (Throwable var8) {
            var10000 = var8;
            var10001 = false;
            break label71;
         }
      }

      Throwable var10 = var10000;
      this.doClose();
      throw var10;
   }

   protected void doDisconnect() throws Exception {
      this.doClose();
   }

   protected void doFinishConnect() throws Exception {
      if (!this.javaChannel().finishConnect()) {
         throw new Error();
      }
   }

   protected int doReadBytes(ByteBuf var1) throws Exception {
      RecvByteBufAllocator.Handle var2 = this.unsafe().recvBufAllocHandle();
      var2.attemptedBytesRead(var1.writableBytes());
      return var1.writeBytes((ScatteringByteChannel)this.javaChannel(), var2.attemptedBytesRead());
   }

   protected final void doShutdownOutput() throws Exception {
      if (PlatformDependent.javaVersion() >= 7) {
         this.javaChannel().shutdownOutput();
      } else {
         this.javaChannel().socket().shutdownOutput();
      }

   }

   protected void doWrite(ChannelOutboundBuffer var1) throws Exception {
      java.nio.channels.SocketChannel var11 = this.javaChannel();
      int var3 = this.config().getWriteSpinCount();

      int var2;
      boolean var6;
      do {
         if (var1.isEmpty()) {
            this.clearOpWrite();
            return;
         }

         var2 = ((NioSocketChannelConfig)this.config).getMaxBytesPerGatheringWrite();
         ByteBuffer[] var12 = var1.nioBuffers(1024, (long)var2);
         int var4 = var1.nioBufferCount();
         var6 = false;
         if (var4 != 0) {
            if (var4 != 1) {
               long var9 = var1.nioBufferSize();
               long var7 = var11.write(var12, 0, var4);
               if (var7 <= 0L) {
                  this.incompleteWrite(true);
                  return;
               }

               this.adjustMaxBytesPerGatheringWrite((int)var9, (int)var7, var2);
               var1.removeBytes(var7);
            } else {
               ByteBuffer var13 = var12[0];
               int var5 = var13.remaining();
               var4 = var11.write(var13);
               if (var4 <= 0) {
                  this.incompleteWrite(true);
                  return;
               }

               this.adjustMaxBytesPerGatheringWrite(var5, var4, var2);
               var1.removeBytes((long)var4);
            }

            var2 = var3 - 1;
         } else {
            var2 = var3 - this.doWrite0(var1);
         }

         var3 = var2;
      } while(var2 > 0);

      if (var2 < 0) {
         var6 = true;
      }

      this.incompleteWrite(var6);
   }

   protected int doWriteBytes(ByteBuf var1) throws Exception {
      int var2 = var1.readableBytes();
      return var1.readBytes((GatheringByteChannel)this.javaChannel(), var2);
   }

   protected long doWriteFileRegion(FileRegion var1) throws Exception {
      long var2 = var1.transferred();
      return var1.transferTo(this.javaChannel(), var2);
   }

   public boolean isActive() {
      java.nio.channels.SocketChannel var2 = this.javaChannel();
      boolean var1;
      if (var2.isOpen() && var2.isConnected()) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public boolean isInputShutdown() {
      boolean var1;
      if (!this.javaChannel().socket().isInputShutdown() && this.isActive()) {
         var1 = false;
      } else {
         var1 = true;
      }

      return var1;
   }

   protected boolean isInputShutdown0() {
      return this.isInputShutdown();
   }

   public boolean isOutputShutdown() {
      boolean var1;
      if (!this.javaChannel().socket().isOutputShutdown() && this.isActive()) {
         var1 = false;
      } else {
         var1 = true;
      }

      return var1;
   }

   public boolean isShutdown() {
      Socket var2 = this.javaChannel().socket();
      boolean var1;
      if ((!var2.isInputShutdown() || !var2.isOutputShutdown()) && this.isActive()) {
         var1 = false;
      } else {
         var1 = true;
      }

      return var1;
   }

   protected java.nio.channels.SocketChannel javaChannel() {
      return (java.nio.channels.SocketChannel)super.javaChannel();
   }

   public InetSocketAddress localAddress() {
      return (InetSocketAddress)super.localAddress();
   }

   protected SocketAddress localAddress0() {
      return this.javaChannel().socket().getLocalSocketAddress();
   }

   protected AbstractNioChannel.AbstractNioUnsafe newUnsafe() {
      return new NioSocketChannelUnsafe(this);
   }

   public ServerSocketChannel parent() {
      return (ServerSocketChannel)super.parent();
   }

   public InetSocketAddress remoteAddress() {
      return (InetSocketAddress)super.remoteAddress();
   }

   protected SocketAddress remoteAddress0() {
      return this.javaChannel().socket().getRemoteSocketAddress();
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
            final NioSocketChannel this$0;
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
      NioEventLoop var2 = this.eventLoop();
      if (var2.inEventLoop()) {
         this.shutdownInput0(var1);
      } else {
         var2.execute(new Runnable(this, var1) {
            final NioSocketChannel this$0;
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
      NioEventLoop var2 = this.eventLoop();
      if (var2.inEventLoop()) {
         ((AbstractChannel.AbstractUnsafe)this.unsafe()).shutdownOutput(var1);
      } else {
         var2.execute(new Runnable(this, var1) {
            final NioSocketChannel this$0;
            final ChannelPromise val$promise;

            {
               this.this$0 = var1;
               this.val$promise = var2;
            }

            public void run() {
               ((AbstractChannel.AbstractUnsafe)this.this$0.unsafe()).shutdownOutput(this.val$promise);
            }
         });
      }

      return var1;
   }

   private final class NioSocketChannelConfig extends DefaultSocketChannelConfig {
      private volatile int maxBytesPerGatheringWrite;
      final NioSocketChannel this$0;

      private NioSocketChannelConfig(NioSocketChannel var1, NioSocketChannel var2, Socket var3) {
         super(var2, var3);
         this.this$0 = var1;
         this.maxBytesPerGatheringWrite = Integer.MAX_VALUE;
         this.calculateMaxBytesPerGatheringWrite();
      }

      // $FF: synthetic method
      NioSocketChannelConfig(NioSocketChannel var1, NioSocketChannel var2, Socket var3, Object var4) {
         this(var1, var2, var3);
      }

      private void calculateMaxBytesPerGatheringWrite() {
         if (this.getSendBufferSize() << 1 > 0) {
            this.setMaxBytesPerGatheringWrite(this.getSendBufferSize() << 1);
         }

      }

      protected void autoReadCleared() {
         this.this$0.clearReadPending();
      }

      int getMaxBytesPerGatheringWrite() {
         return this.maxBytesPerGatheringWrite;
      }

      void setMaxBytesPerGatheringWrite(int var1) {
         this.maxBytesPerGatheringWrite = var1;
      }

      public NioSocketChannelConfig setSendBufferSize(int var1) {
         super.setSendBufferSize(var1);
         this.calculateMaxBytesPerGatheringWrite();
         return this;
      }
   }

   private final class NioSocketChannelUnsafe extends AbstractNioByteChannel.NioByteUnsafe {
      final NioSocketChannel this$0;

      private NioSocketChannelUnsafe(NioSocketChannel var1) {
         super();
         this.this$0 = var1;
      }

      // $FF: synthetic method
      NioSocketChannelUnsafe(NioSocketChannel var1, Object var2) {
         this(var1);
      }

      protected Executor prepareToClose() {
         try {
            if (this.this$0.javaChannel().isOpen() && this.this$0.config().getSoLinger() > 0) {
               this.this$0.doDeregister();
               GlobalEventExecutor var1 = GlobalEventExecutor.INSTANCE;
               return var1;
            }
         } finally {
            return null;
         }

         return null;
      }
   }
}
