package io.netty.channel.kqueue;

import io.netty.buffer.ByteBuf;
import io.netty.buffer.ByteBufAllocator;
import io.netty.buffer.ByteBufUtil;
import io.netty.buffer.Unpooled;
import io.netty.channel.AbstractChannel;
import io.netty.channel.Channel;
import io.netty.channel.ChannelConfig;
import io.netty.channel.ChannelException;
import io.netty.channel.ChannelFuture;
import io.netty.channel.ChannelFutureListener;
import io.netty.channel.ChannelMetadata;
import io.netty.channel.ChannelOutboundBuffer;
import io.netty.channel.ChannelPromise;
import io.netty.channel.ConnectTimeoutException;
import io.netty.channel.EventLoop;
import io.netty.channel.RecvByteBufAllocator;
import io.netty.channel.socket.ChannelInputShutdownEvent;
import io.netty.channel.socket.ChannelInputShutdownReadComplete;
import io.netty.channel.socket.SocketChannelConfig;
import io.netty.channel.unix.FileDescriptor;
import io.netty.channel.unix.UnixChannel;
import io.netty.channel.unix.UnixChannelUtil;
import io.netty.util.ReferenceCountUtil;
import io.netty.util.internal.ObjectUtil;
import java.io.IOException;
import java.net.ConnectException;
import java.net.InetSocketAddress;
import java.net.SocketAddress;
import java.nio.ByteBuffer;
import java.nio.channels.AlreadyConnectedException;
import java.nio.channels.ConnectionPendingException;
import java.nio.channels.NotYetConnectedException;
import java.nio.channels.UnresolvedAddressException;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

abstract class AbstractKQueueChannel extends AbstractChannel implements UnixChannel {
   private static final ChannelMetadata METADATA = new ChannelMetadata(false);
   protected volatile boolean active;
   private ChannelPromise connectPromise;
   private ScheduledFuture<?> connectTimeoutFuture;
   boolean inputClosedSeenErrorOnRead;
   long jniSelfPtr;
   private volatile SocketAddress local;
   private boolean readFilterEnabled = true;
   boolean readReadyRunnablePending;
   private volatile SocketAddress remote;
   private SocketAddress requestedRemoteAddress;
   final BsdSocket socket;
   private boolean writeFilterEnabled;

   AbstractKQueueChannel(Channel var1, BsdSocket var2, SocketAddress var3) {
      super(var1);
      this.socket = (BsdSocket)ObjectUtil.checkNotNull(var2, "fd");
      this.active = true;
      this.remote = var3;
      this.local = var2.localAddress();
   }

   AbstractKQueueChannel(Channel var1, BsdSocket var2, boolean var3) {
      super(var1);
      this.socket = (BsdSocket)ObjectUtil.checkNotNull(var2, "fd");
      this.active = var3;
      if (var3) {
         this.local = var2.localAddress();
         this.remote = var2.remoteAddress();
      }

   }

   protected static void checkResolvable(InetSocketAddress var0) {
      if (var0.isUnresolved()) {
         throw new UnresolvedAddressException();
      }
   }

   private boolean doConnect0(SocketAddress param1) throws Exception {
      // $FF: Couldn't be decompiled
   }

   private void evSet(short var1, short var2) {
      if (this.isOpen() && this.isRegistered()) {
         this.evSet0(var1, var2);
      }

   }

   private void evSet0(short var1, short var2) {
      this.evSet0(var1, var2, 0);
   }

   private void evSet0(short var1, short var2, int var3) {
      ((KQueueEventLoop)this.eventLoop()).evSet(this, var1, var2, var3);
   }

   private static boolean isAllowHalfClosure(ChannelConfig var0) {
      boolean var1;
      if (var0 instanceof SocketChannelConfig && ((SocketChannelConfig)var0).isAllowHalfClosure()) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   static boolean isSoErrorZero(BsdSocket var0) {
      int var1;
      try {
         var1 = var0.getSoError();
      } catch (IOException var3) {
         throw new ChannelException(var3);
      }

      boolean var2;
      if (var1 == 0) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   private static ByteBuf newDirectBuffer0(Object var0, ByteBuf var1, ByteBufAllocator var2, int var3) {
      ByteBuf var4 = var2.directBuffer(var3);
      var4.writeBytes(var1, var1.readerIndex(), var3);
      ReferenceCountUtil.safeRelease(var0);
      return var4;
   }

   final void clearReadFilter() {
      if (this.isRegistered()) {
         EventLoop var2 = this.eventLoop();
         AbstractKQueueUnsafe var1 = (AbstractKQueueUnsafe)this.unsafe();
         if (var2.inEventLoop()) {
            var1.clearReadFilter0();
         } else {
            var2.execute(new Runnable(this, var1) {
               final AbstractKQueueChannel this$0;
               final AbstractKQueueUnsafe val$unsafe;

               {
                  this.this$0 = var1;
                  this.val$unsafe = var2;
               }

               public void run() {
                  if (!this.val$unsafe.readPending && !this.this$0.config().isAutoRead()) {
                     this.val$unsafe.clearReadFilter0();
                  }

               }
            });
         }
      } else {
         this.readFilterEnabled = false;
      }

   }

   public abstract KQueueChannelConfig config();

   protected final void doBeginRead() throws Exception {
      AbstractKQueueUnsafe var1 = (AbstractKQueueUnsafe)this.unsafe();
      var1.readPending = true;
      this.readFilter(true);
      if (var1.maybeMoreDataToRead) {
         var1.executeReadReadyRunnable(this.config());
      }

   }

   protected void doBind(SocketAddress var1) throws Exception {
      if (var1 instanceof InetSocketAddress) {
         checkResolvable((InetSocketAddress)var1);
      }

      this.socket.bind(var1);
      this.local = this.socket.localAddress();
   }

   protected void doClose() throws Exception {
      this.active = false;
      this.inputClosedSeenErrorOnRead = true;

      try {
         if (this.isRegistered()) {
            EventLoop var1 = this.eventLoop();
            if (var1.inEventLoop()) {
               this.doDeregister();
            } else {
               Runnable var2 = new Runnable(this) {
                  final AbstractKQueueChannel this$0;

                  {
                     this.this$0 = var1;
                  }

                  public void run() {
                     try {
                        this.this$0.doDeregister();
                     } catch (Throwable var3) {
                        this.this$0.pipeline().fireExceptionCaught(var3);
                        return;
                     }

                  }
               };
               var1.execute(var2);
            }
         }
      } finally {
         this.socket.close();
      }

   }

   protected boolean doConnect(SocketAddress var1, SocketAddress var2) throws Exception {
      if (var2 instanceof InetSocketAddress) {
         checkResolvable((InetSocketAddress)var2);
      }

      InetSocketAddress var4;
      if (var1 instanceof InetSocketAddress) {
         var4 = (InetSocketAddress)var1;
      } else {
         var4 = null;
      }

      if (var4 != null) {
         checkResolvable(var4);
      }

      if (this.remote == null) {
         if (var2 != null) {
            this.socket.bind(var2);
         }

         boolean var3 = this.doConnect0((SocketAddress)var1);
         if (var3) {
            if (var4 != null) {
               var1 = UnixChannelUtil.computeRemoteAddr(var4, this.socket.remoteAddress());
            }

            this.remote = (SocketAddress)var1;
         }

         this.local = this.socket.localAddress();
         return var3;
      } else {
         throw new AlreadyConnectedException();
      }
   }

   protected void doDeregister() throws Exception {
      this.readFilter(false);
      this.writeFilter(false);
      this.evSet0(Native.EVFILT_SOCK, Native.EV_DELETE, 0);
      ((KQueueEventLoop)this.eventLoop()).remove(this);
      this.readFilterEnabled = true;
   }

   protected void doDisconnect() throws Exception {
      this.doClose();
   }

   protected final int doReadBytes(ByteBuf var1) throws Exception {
      int var3 = var1.writerIndex();
      this.unsafe().recvBufAllocHandle().attemptedBytesRead(var1.writableBytes());
      int var2;
      if (var1.hasMemoryAddress()) {
         var2 = this.socket.readAddress(var1.memoryAddress(), var3, var1.capacity());
      } else {
         ByteBuffer var4 = var1.internalNioBuffer(var3, var1.writableBytes());
         var2 = this.socket.read(var4, var4.position(), var4.limit());
      }

      if (var2 > 0) {
         var1.writerIndex(var3 + var2);
      }

      return var2;
   }

   protected void doRegister() throws Exception {
      this.readReadyRunnablePending = false;
      if (this.writeFilterEnabled) {
         this.evSet0(Native.EVFILT_WRITE, Native.EV_ADD_CLEAR_ENABLE);
      }

      if (this.readFilterEnabled) {
         this.evSet0(Native.EVFILT_READ, Native.EV_ADD_CLEAR_ENABLE);
      }

      this.evSet0(Native.EVFILT_SOCK, Native.EV_ADD, Native.NOTE_RDHUP);
   }

   protected final int doWriteBytes(ChannelOutboundBuffer var1, ByteBuf var2) throws Exception {
      int var3;
      if (var2.hasMemoryAddress()) {
         var3 = this.socket.writeAddress(var2.memoryAddress(), var2.readerIndex(), var2.writerIndex());
         if (var3 > 0) {
            var1.removeBytes((long)var3);
            return 1;
         }
      } else {
         ByteBuffer var4;
         if (var2.nioBufferCount() == 1) {
            var4 = var2.internalNioBuffer(var2.readerIndex(), var2.readableBytes());
         } else {
            var4 = var2.nioBuffer();
         }

         var3 = this.socket.write(var4, var4.position(), var4.limit());
         if (var3 > 0) {
            var4.position(var4.position() + var3);
            var1.removeBytes((long)var3);
            return 1;
         }
      }

      return Integer.MAX_VALUE;
   }

   public final FileDescriptor fd() {
      return this.socket;
   }

   public boolean isActive() {
      return this.active;
   }

   protected boolean isCompatible(EventLoop var1) {
      return var1 instanceof KQueueEventLoop;
   }

   public boolean isOpen() {
      return this.socket.isOpen();
   }

   protected SocketAddress localAddress0() {
      return this.local;
   }

   public ChannelMetadata metadata() {
      return METADATA;
   }

   protected final ByteBuf newDirectBuffer(ByteBuf var1) {
      return this.newDirectBuffer(var1, var1);
   }

   protected final ByteBuf newDirectBuffer(Object var1, ByteBuf var2) {
      int var3 = var2.readableBytes();
      if (var3 == 0) {
         ReferenceCountUtil.release(var1);
         return Unpooled.EMPTY_BUFFER;
      } else {
         ByteBufAllocator var4 = this.alloc();
         if (var4.isDirectBufferPooled()) {
            return newDirectBuffer0(var1, var2, var4, var3);
         } else {
            ByteBuf var5 = ByteBufUtil.threadLocalDirectBuffer();
            if (var5 == null) {
               return newDirectBuffer0(var1, var2, var4, var3);
            } else {
               var5.writeBytes(var2, var2.readerIndex(), var3);
               ReferenceCountUtil.safeRelease(var1);
               return var5;
            }
         }
      }
   }

   protected abstract AbstractKQueueUnsafe newUnsafe();

   void readFilter(boolean var1) throws IOException {
      if (this.readFilterEnabled != var1) {
         this.readFilterEnabled = var1;
         short var3 = Native.EVFILT_READ;
         short var2;
         if (var1) {
            var2 = Native.EV_ADD_CLEAR_ENABLE;
         } else {
            var2 = Native.EV_DELETE_DISABLE;
         }

         this.evSet(var3, var2);
      }

   }

   protected SocketAddress remoteAddress0() {
      return this.remote;
   }

   final boolean shouldBreakReadReady(ChannelConfig var1) {
      boolean var2;
      if (!this.socket.isInputShutdown() || !this.inputClosedSeenErrorOnRead && isAllowHalfClosure(var1)) {
         var2 = false;
      } else {
         var2 = true;
      }

      return var2;
   }

   void writeFilter(boolean var1) throws IOException {
      if (this.writeFilterEnabled != var1) {
         this.writeFilterEnabled = var1;
         short var3 = Native.EVFILT_WRITE;
         short var2;
         if (var1) {
            var2 = Native.EV_ADD_CLEAR_ENABLE;
         } else {
            var2 = Native.EV_DELETE_DISABLE;
         }

         this.evSet(var3, var2);
      }

   }

   abstract class AbstractKQueueUnsafe extends AbstractChannel.AbstractUnsafe {
      static final boolean $assertionsDisabled = false;
      private KQueueRecvByteAllocatorHandle allocHandle;
      boolean maybeMoreDataToRead;
      boolean readPending;
      private final Runnable readReadyRunnable;
      final AbstractKQueueChannel this$0;

      AbstractKQueueUnsafe(AbstractKQueueChannel var1) {
         super();
         this.this$0 = var1;
         this.readReadyRunnable = new Runnable(this) {
            final AbstractKQueueUnsafe this$1;

            {
               this.this$1 = var1;
            }

            public void run() {
               this.this$1.this$0.readReadyRunnablePending = false;
               AbstractKQueueUnsafe var1 = this.this$1;
               var1.readReady(var1.recvBufAllocHandle());
            }
         };
      }

      private boolean doFinishConnect() throws Exception {
         if (this.this$0.socket.finishConnect()) {
            this.this$0.writeFilter(false);
            if (this.this$0.requestedRemoteAddress instanceof InetSocketAddress) {
               AbstractKQueueChannel var1 = this.this$0;
               var1.remote = UnixChannelUtil.computeRemoteAddr((InetSocketAddress)var1.requestedRemoteAddress, this.this$0.socket.remoteAddress());
            }

            this.this$0.requestedRemoteAddress = null;
            return true;
         } else {
            this.this$0.writeFilter(true);
            return false;
         }
      }

      private void finishConnect() {
         // $FF: Couldn't be decompiled
      }

      private void fireEventAndClose(Object var1) {
         this.this$0.pipeline().fireUserEventTriggered(var1);
         this.close(this.voidPromise());
      }

      private void fulfillConnectPromise(ChannelPromise var1, Throwable var2) {
         if (var1 != null) {
            var1.tryFailure(var2);
            this.closeIfClosed();
         }
      }

      private void fulfillConnectPromise(ChannelPromise var1, boolean var2) {
         if (var1 != null) {
            this.this$0.active = true;
            boolean var3 = this.this$0.isActive();
            boolean var4 = var1.trySuccess();
            if (!var2 && var3) {
               this.this$0.pipeline().fireChannelActive();
            }

            if (!var4) {
               this.close(this.voidPromise());
            }

         }
      }

      protected final void clearReadFilter0() {
         try {
            this.readPending = false;
            this.this$0.readFilter(false);
         } catch (IOException var2) {
            this.this$0.pipeline().fireExceptionCaught(var2);
            this.this$0.unsafe().close(this.this$0.unsafe().voidPromise());
         }

      }

      public void connect(SocketAddress var1, SocketAddress var2, ChannelPromise var3) {
         if (var3.setUncancellable() && this.ensureOpen(var3)) {
            Throwable var10000;
            label292: {
               boolean var10001;
               label297: {
                  try {
                     if (this.this$0.connectPromise != null) {
                        break label297;
                     }

                     boolean var5 = this.this$0.isActive();
                     if (this.this$0.doConnect(var1, var2)) {
                        this.fulfillConnectPromise(var3, var5);
                        return;
                     }
                  } catch (Throwable var37) {
                     var10000 = var37;
                     var10001 = false;
                     break label292;
                  }

                  int var4;
                  try {
                     this.this$0.connectPromise = var3;
                     this.this$0.requestedRemoteAddress = var1;
                     var4 = this.this$0.config().getConnectTimeoutMillis();
                  } catch (Throwable var36) {
                     var10000 = var36;
                     var10001 = false;
                     break label292;
                  }

                  if (var4 > 0) {
                     try {
                        AbstractKQueueChannel var38 = this.this$0;
                        EventLoop var6 = var38.eventLoop();
                        Runnable var7 = new Runnable(this, var1) {
                           final AbstractKQueueUnsafe this$1;
                           final SocketAddress val$remoteAddress;

                           {
                              this.this$1 = var1;
                              this.val$remoteAddress = var2;
                           }

                           public void run() {
                              ChannelPromise var1 = this.this$1.this$0.connectPromise;
                              StringBuilder var2 = new StringBuilder();
                              var2.append("connection timed out: ");
                              var2.append(this.val$remoteAddress);
                              ConnectTimeoutException var4 = new ConnectTimeoutException(var2.toString());
                              if (var1 != null && var1.tryFailure(var4)) {
                                 AbstractKQueueUnsafe var3 = this.this$1;
                                 var3.close(var3.voidPromise());
                              }

                           }
                        };
                        var38.connectTimeoutFuture = var6.schedule(var7, (long)var4, TimeUnit.MILLISECONDS);
                     } catch (Throwable var35) {
                        var10000 = var35;
                        var10001 = false;
                        break label292;
                     }
                  }

                  try {
                     ChannelFutureListener var39 = new ChannelFutureListener(this) {
                        final AbstractKQueueUnsafe this$1;

                        {
                           this.this$1 = var1;
                        }

                        public void operationComplete(ChannelFuture var1) throws Exception {
                           if (var1.isCancelled()) {
                              if (this.this$1.this$0.connectTimeoutFuture != null) {
                                 this.this$1.this$0.connectTimeoutFuture.cancel(false);
                              }

                              this.this$1.this$0.connectPromise = null;
                              AbstractKQueueUnsafe var2 = this.this$1;
                              var2.close(var2.voidPromise());
                           }

                        }
                     };
                     var3.addListener(var39);
                     return;
                  } catch (Throwable var34) {
                     var10000 = var34;
                     var10001 = false;
                     break label292;
                  }
               }

               label272:
               try {
                  ConnectionPendingException var41 = new ConnectionPendingException();
                  throw var41;
               } catch (Throwable var33) {
                  var10000 = var33;
                  var10001 = false;
                  break label272;
               }
            }

            Throwable var40 = var10000;
            this.closeIfClosed();
            var3.tryFailure(this.annotateConnectException(var40, var1));
         }

      }

      final void executeReadReadyRunnable(ChannelConfig var1) {
         if (!this.this$0.readReadyRunnablePending && this.this$0.isActive() && !this.this$0.shouldBreakReadReady(var1)) {
            this.this$0.readReadyRunnablePending = true;
            this.this$0.eventLoop().execute(this.readReadyRunnable);
         }

      }

      final boolean failConnectPromise(Throwable var1) {
         if (this.this$0.connectPromise != null) {
            ChannelPromise var2 = this.this$0.connectPromise;
            this.this$0.connectPromise = null;
            if (!(var1 instanceof ConnectException)) {
               var1 = (new ConnectException("failed to connect")).initCause(var1);
            }

            if (var2.tryFailure(var1)) {
               this.closeIfClosed();
               return true;
            }
         }

         return false;
      }

      protected final void flush0() {
         if (!this.this$0.writeFilterEnabled) {
            super.flush0();
         }

      }

      final void readEOF() {
         KQueueRecvByteAllocatorHandle var1 = this.recvBufAllocHandle();
         var1.readEOF();
         if (this.this$0.isActive()) {
            this.readReady(var1);
         } else {
            this.shutdownInput(true);
         }

      }

      final void readReady(long var1) {
         KQueueRecvByteAllocatorHandle var3 = this.recvBufAllocHandle();
         var3.numberBytesPending(var1);
         this.readReady(var3);
      }

      abstract void readReady(KQueueRecvByteAllocatorHandle var1);

      final void readReadyBefore() {
         this.maybeMoreDataToRead = false;
      }

      final void readReadyFinally(ChannelConfig var1) {
         this.maybeMoreDataToRead = this.allocHandle.maybeMoreDataToRead();
         if (!this.readPending && !var1.isAutoRead()) {
            this.clearReadFilter0();
         } else if (this.readPending && this.maybeMoreDataToRead) {
            this.executeReadReadyRunnable(var1);
         }

      }

      public KQueueRecvByteAllocatorHandle recvBufAllocHandle() {
         if (this.allocHandle == null) {
            this.allocHandle = new KQueueRecvByteAllocatorHandle((RecvByteBufAllocator.ExtendedHandle)super.recvBufAllocHandle());
         }

         return this.allocHandle;
      }

      void shutdownInput(boolean var1) {
         if (var1 && this.this$0.connectPromise != null) {
            this.finishConnect();
         }

         if (!this.this$0.socket.isInputShutdown()) {
            if (AbstractKQueueChannel.isAllowHalfClosure(this.this$0.config())) {
               try {
                  this.this$0.socket.shutdown(true, false);
               } catch (IOException var3) {
                  this.fireEventAndClose(ChannelInputShutdownEvent.INSTANCE);
                  return;
               } catch (NotYetConnectedException var4) {
               }

               this.this$0.pipeline().fireUserEventTriggered(ChannelInputShutdownEvent.INSTANCE);
            } else {
               this.close(this.voidPromise());
            }
         } else if (!var1) {
            this.this$0.inputClosedSeenErrorOnRead = true;
            this.this$0.pipeline().fireUserEventTriggered(ChannelInputShutdownReadComplete.INSTANCE);
         }

      }

      final void writeReady() {
         if (this.this$0.connectPromise != null) {
            this.finishConnect();
         } else if (!this.this$0.socket.isOutputShutdown()) {
            super.flush0();
         }

      }
   }
}
