package io.netty.channel.epoll;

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
import io.netty.channel.unix.Socket;
import io.netty.channel.unix.UnixChannel;
import io.netty.channel.unix.UnixChannelUtil;
import io.netty.util.ReferenceCountUtil;
import io.netty.util.internal.ObjectUtil;
import io.netty.util.internal.ThrowableUtil;
import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.SocketAddress;
import java.nio.ByteBuffer;
import java.nio.channels.AlreadyConnectedException;
import java.nio.channels.ClosedChannelException;
import java.nio.channels.ConnectionPendingException;
import java.nio.channels.NotYetConnectedException;
import java.nio.channels.UnresolvedAddressException;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

abstract class AbstractEpollChannel extends AbstractChannel implements UnixChannel {
   private static final ClosedChannelException DO_CLOSE_CLOSED_CHANNEL_EXCEPTION = (ClosedChannelException)ThrowableUtil.unknownStackTrace(new ClosedChannelException(), AbstractEpollChannel.class, "doClose()");
   private static final ChannelMetadata METADATA = new ChannelMetadata(false);
   protected volatile boolean active;
   private ChannelPromise connectPromise;
   private ScheduledFuture<?> connectTimeoutFuture;
   boolean epollInReadyRunnablePending;
   protected int flags;
   boolean inputClosedSeenErrorOnRead;
   private volatile SocketAddress local;
   private final int readFlag;
   private volatile SocketAddress remote;
   private SocketAddress requestedRemoteAddress;
   final LinuxSocket socket;

   AbstractEpollChannel(Channel var1, LinuxSocket var2, int var3, SocketAddress var4) {
      super(var1);
      this.flags = Native.EPOLLET;
      this.socket = (LinuxSocket)ObjectUtil.checkNotNull(var2, "fd");
      this.readFlag = var3;
      this.flags |= var3;
      this.active = true;
      this.remote = var4;
      this.local = var2.localAddress();
   }

   AbstractEpollChannel(Channel var1, LinuxSocket var2, int var3, boolean var4) {
      super(var1);
      this.flags = Native.EPOLLET;
      this.socket = (LinuxSocket)ObjectUtil.checkNotNull(var2, "fd");
      this.readFlag = var3;
      this.flags |= var3;
      this.active = var4;
      if (var4) {
         this.local = var2.localAddress();
         this.remote = var2.remoteAddress();
      }

   }

   AbstractEpollChannel(LinuxSocket var1, int var2) {
      this((Channel)null, var1, var2, false);
   }

   protected static void checkResolvable(InetSocketAddress var0) {
      if (var0.isUnresolved()) {
         throw new UnresolvedAddressException();
      }
   }

   private boolean doConnect0(SocketAddress param1) throws Exception {
      // $FF: Couldn't be decompiled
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

   static boolean isSoErrorZero(Socket var0) {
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

   private void modifyEvents() throws IOException {
      if (this.isOpen() && this.isRegistered()) {
         ((EpollEventLoop)this.eventLoop()).modify(this);
      }

   }

   private static ByteBuf newDirectBuffer0(Object var0, ByteBuf var1, ByteBufAllocator var2, int var3) {
      ByteBuf var4 = var2.directBuffer(var3);
      var4.writeBytes(var1, var1.readerIndex(), var3);
      ReferenceCountUtil.safeRelease(var0);
      return var4;
   }

   final void clearEpollIn() {
      if (this.isRegistered()) {
         EventLoop var2 = this.eventLoop();
         AbstractEpollUnsafe var1 = (AbstractEpollUnsafe)this.unsafe();
         if (var2.inEventLoop()) {
            var1.clearEpollIn0();
         } else {
            var2.execute(new Runnable(this, var1) {
               final AbstractEpollChannel this$0;
               final AbstractEpollUnsafe val$unsafe;

               {
                  this.this$0 = var1;
                  this.val$unsafe = var2;
               }

               public void run() {
                  if (!this.val$unsafe.readPending && !this.this$0.config().isAutoRead()) {
                     this.val$unsafe.clearEpollIn0();
                  }

               }
            });
         }
      } else {
         this.flags &= ~this.readFlag;
      }

   }

   void clearFlag(int var1) throws IOException {
      if (this.isFlagSet(var1)) {
         this.flags &= ~var1;
         this.modifyEvents();
      }

   }

   public abstract EpollChannelConfig config();

   protected final void doBeginRead() throws Exception {
      AbstractEpollUnsafe var1 = (AbstractEpollUnsafe)this.unsafe();
      var1.readPending = true;
      this.setFlag(this.readFlag);
      if (var1.maybeMoreDataToRead) {
         var1.executeEpollInReadyRunnable(this.config());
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

      label356: {
         Throwable var10000;
         label360: {
            ChannelPromise var1;
            boolean var10001;
            try {
               var1 = this.connectPromise;
            } catch (Throwable var43) {
               var10000 = var43;
               var10001 = false;
               break label360;
            }

            if (var1 != null) {
               try {
                  var1.tryFailure(DO_CLOSE_CLOSED_CHANNEL_EXCEPTION);
                  this.connectPromise = null;
               } catch (Throwable var42) {
                  var10000 = var42;
                  var10001 = false;
                  break label360;
               }
            }

            ScheduledFuture var45;
            try {
               var45 = this.connectTimeoutFuture;
            } catch (Throwable var41) {
               var10000 = var41;
               var10001 = false;
               break label360;
            }

            if (var45 != null) {
               try {
                  var45.cancel(false);
                  this.connectTimeoutFuture = null;
               } catch (Throwable var40) {
                  var10000 = var40;
                  var10001 = false;
                  break label360;
               }
            }

            EventLoop var2;
            try {
               if (!this.isRegistered()) {
                  break label356;
               }

               var2 = this.eventLoop();
               if (var2.inEventLoop()) {
                  this.doDeregister();
                  break label356;
               }
            } catch (Throwable var44) {
               var10000 = var44;
               var10001 = false;
               break label360;
            }

            label337:
            try {
               Runnable var47 = new Runnable(this) {
                  final AbstractEpollChannel this$0;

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
               var2.execute(var47);
               break label356;
            } catch (Throwable var39) {
               var10000 = var39;
               var10001 = false;
               break label337;
            }
         }

         Throwable var46 = var10000;
         this.socket.close();
         throw var46;
      }

      this.socket.close();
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
      ((EpollEventLoop)this.eventLoop()).remove(this);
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
      this.epollInReadyRunnablePending = false;
      ((EpollEventLoop)this.eventLoop()).add(this);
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
      return var1 instanceof EpollEventLoop;
   }

   boolean isFlagSet(int var1) {
      boolean var2;
      if ((var1 & this.flags) != 0) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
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

   protected abstract AbstractEpollUnsafe newUnsafe();

   protected SocketAddress remoteAddress0() {
      return this.remote;
   }

   void setFlag(int var1) throws IOException {
      if (!this.isFlagSet(var1)) {
         this.flags |= var1;
         this.modifyEvents();
      }

   }

   final boolean shouldBreakEpollInReady(ChannelConfig var1) {
      boolean var2;
      if (!this.socket.isInputShutdown() || !this.inputClosedSeenErrorOnRead && isAllowHalfClosure(var1)) {
         var2 = false;
      } else {
         var2 = true;
      }

      return var2;
   }

   protected abstract class AbstractEpollUnsafe extends AbstractChannel.AbstractUnsafe {
      static final boolean $assertionsDisabled = false;
      private EpollRecvByteAllocatorHandle allocHandle;
      private final Runnable epollInReadyRunnable;
      boolean maybeMoreDataToRead;
      boolean readPending;
      final AbstractEpollChannel this$0;

      protected AbstractEpollUnsafe(AbstractEpollChannel var1) {
         super();
         this.this$0 = var1;
         this.epollInReadyRunnable = new Runnable(this) {
            final AbstractEpollUnsafe this$1;

            {
               this.this$1 = var1;
            }

            public void run() {
               this.this$1.this$0.epollInReadyRunnablePending = false;
               this.this$1.epollInReady();
            }
         };
      }

      private void clearEpollRdHup() {
         try {
            this.this$0.clearFlag(Native.EPOLLRDHUP);
         } catch (IOException var2) {
            this.this$0.pipeline().fireExceptionCaught(var2);
            this.close(this.voidPromise());
         }

      }

      private boolean doFinishConnect() throws Exception {
         if (this.this$0.socket.finishConnect()) {
            this.this$0.clearFlag(Native.EPOLLOUT);
            if (this.this$0.requestedRemoteAddress instanceof InetSocketAddress) {
               AbstractEpollChannel var1 = this.this$0;
               var1.remote = UnixChannelUtil.computeRemoteAddr((InetSocketAddress)var1.requestedRemoteAddress, this.this$0.socket.remoteAddress());
            }

            this.this$0.requestedRemoteAddress = null;
            return true;
         } else {
            this.this$0.setFlag(Native.EPOLLOUT);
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
            boolean var4 = this.this$0.isActive();
            boolean var3 = var1.trySuccess();
            if (!var2 && var4) {
               this.this$0.pipeline().fireChannelActive();
            }

            if (!var3) {
               this.close(this.voidPromise());
            }

         }
      }

      protected final void clearEpollIn0() {
         try {
            this.readPending = false;
            AbstractEpollChannel var1 = this.this$0;
            var1.clearFlag(var1.readFlag);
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
                        AbstractEpollChannel var6 = this.this$0;
                        EventLoop var7 = var6.eventLoop();
                        Runnable var38 = new Runnable(this, var1) {
                           final AbstractEpollUnsafe this$1;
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
                                 AbstractEpollUnsafe var3 = this.this$1;
                                 var3.close(var3.voidPromise());
                              }

                           }
                        };
                        var6.connectTimeoutFuture = var7.schedule(var38, (long)var4, TimeUnit.MILLISECONDS);
                     } catch (Throwable var35) {
                        var10000 = var35;
                        var10001 = false;
                        break label292;
                     }
                  }

                  try {
                     ChannelFutureListener var39 = new ChannelFutureListener(this) {
                        final AbstractEpollUnsafe this$1;

                        {
                           this.this$1 = var1;
                        }

                        public void operationComplete(ChannelFuture var1) throws Exception {
                           if (var1.isCancelled()) {
                              if (this.this$1.this$0.connectTimeoutFuture != null) {
                                 this.this$1.this$0.connectTimeoutFuture.cancel(false);
                              }

                              this.this$1.this$0.connectPromise = null;
                              AbstractEpollUnsafe var2 = this.this$1;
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

      final void epollInBefore() {
         this.maybeMoreDataToRead = false;
      }

      final void epollInFinally(ChannelConfig var1) {
         boolean var2;
         if (this.allocHandle.isEdgeTriggered() && this.allocHandle.maybeMoreDataToRead()) {
            var2 = true;
         } else {
            var2 = false;
         }

         this.maybeMoreDataToRead = var2;
         if (!this.readPending && !var1.isAutoRead()) {
            this.this$0.clearEpollIn();
         } else if (this.readPending && this.maybeMoreDataToRead) {
            this.executeEpollInReadyRunnable(var1);
         }

      }

      abstract void epollInReady();

      final void epollOutReady() {
         if (this.this$0.connectPromise != null) {
            this.finishConnect();
         } else if (!this.this$0.socket.isOutputShutdown()) {
            super.flush0();
         }

      }

      final void epollRdHupReady() {
         this.recvBufAllocHandle().receivedRdHup();
         if (this.this$0.isActive()) {
            this.epollInReady();
         } else {
            this.shutdownInput(true);
         }

         this.clearEpollRdHup();
      }

      final void executeEpollInReadyRunnable(ChannelConfig var1) {
         if (!this.this$0.epollInReadyRunnablePending && this.this$0.isActive() && !this.this$0.shouldBreakEpollInReady(var1)) {
            this.this$0.epollInReadyRunnablePending = true;
            this.this$0.eventLoop().execute(this.epollInReadyRunnable);
         }

      }

      protected final void flush0() {
         if (!this.this$0.isFlagSet(Native.EPOLLOUT)) {
            super.flush0();
         }

      }

      EpollRecvByteAllocatorHandle newEpollHandle(RecvByteBufAllocator.ExtendedHandle var1) {
         return new EpollRecvByteAllocatorHandle(var1);
      }

      public EpollRecvByteAllocatorHandle recvBufAllocHandle() {
         if (this.allocHandle == null) {
            this.allocHandle = this.newEpollHandle((RecvByteBufAllocator.ExtendedHandle)super.recvBufAllocHandle());
         }

         return this.allocHandle;
      }

      void shutdownInput(boolean var1) {
         if (!this.this$0.socket.isInputShutdown()) {
            if (AbstractEpollChannel.isAllowHalfClosure(this.this$0.config())) {
               try {
                  this.this$0.socket.shutdown(true, false);
               } catch (IOException var3) {
                  this.fireEventAndClose(ChannelInputShutdownEvent.INSTANCE);
                  return;
               } catch (NotYetConnectedException var4) {
               }

               this.this$0.clearEpollIn();
               this.this$0.pipeline().fireUserEventTriggered(ChannelInputShutdownEvent.INSTANCE);
            } else {
               this.close(this.voidPromise());
            }
         } else if (!var1) {
            this.this$0.inputClosedSeenErrorOnRead = true;
            this.this$0.pipeline().fireUserEventTriggered(ChannelInputShutdownReadComplete.INSTANCE);
         }

      }
   }
}
