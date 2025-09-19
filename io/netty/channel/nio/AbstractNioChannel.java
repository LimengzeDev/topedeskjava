package io.netty.channel.nio;

import io.netty.buffer.ByteBuf;
import io.netty.buffer.ByteBufAllocator;
import io.netty.buffer.ByteBufUtil;
import io.netty.buffer.Unpooled;
import io.netty.channel.AbstractChannel;
import io.netty.channel.Channel;
import io.netty.channel.ChannelException;
import io.netty.channel.ChannelFuture;
import io.netty.channel.ChannelFutureListener;
import io.netty.channel.ChannelPromise;
import io.netty.channel.ConnectTimeoutException;
import io.netty.channel.EventLoop;
import io.netty.util.ReferenceCountUtil;
import io.netty.util.ReferenceCounted;
import io.netty.util.internal.ThrowableUtil;
import io.netty.util.internal.logging.InternalLogger;
import io.netty.util.internal.logging.InternalLoggerFactory;
import java.io.IOException;
import java.net.SocketAddress;
import java.nio.channels.CancelledKeyException;
import java.nio.channels.ClosedChannelException;
import java.nio.channels.ConnectionPendingException;
import java.nio.channels.SelectableChannel;
import java.nio.channels.SelectionKey;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

public abstract class AbstractNioChannel extends AbstractChannel {
   static final boolean $assertionsDisabled = false;
   private static final ClosedChannelException DO_CLOSE_CLOSED_CHANNEL_EXCEPTION;
   private static final InternalLogger logger;
   private final SelectableChannel ch;
   private final Runnable clearReadPendingRunnable = new Runnable(this) {
      final AbstractNioChannel this$0;

      {
         this.this$0 = var1;
      }

      public void run() {
         this.this$0.clearReadPending0();
      }
   };
   private ChannelPromise connectPromise;
   private ScheduledFuture<?> connectTimeoutFuture;
   protected final int readInterestOp;
   boolean readPending;
   private SocketAddress requestedRemoteAddress;
   volatile SelectionKey selectionKey;

   static {
      Class var0 = AbstractNioChannel.class;
      logger = InternalLoggerFactory.getInstance(var0);
      DO_CLOSE_CLOSED_CHANNEL_EXCEPTION = (ClosedChannelException)ThrowableUtil.unknownStackTrace(new ClosedChannelException(), var0, "doClose()");
   }

   protected AbstractNioChannel(Channel var1, SelectableChannel var2, int var3) {
      super(var1);
      this.ch = var2;
      this.readInterestOp = var3;

      try {
         var2.configureBlocking(false);
      } catch (IOException var5) {
         try {
            var2.close();
         } catch (IOException var4) {
            if (logger.isWarnEnabled()) {
               logger.warn("Failed to close a partially initialized socket.", (Throwable)var4);
            }
         }

         throw new ChannelException("Failed to enter non-blocking mode.", var5);
      }
   }

   // $FF: synthetic method
   static SocketAddress access$300(AbstractNioChannel var0) {
      return var0.requestedRemoteAddress;
   }

   private void clearReadPending0() {
      this.readPending = false;
      ((AbstractNioUnsafe)this.unsafe()).removeReadOp();
   }

   private void setReadPending0(boolean var1) {
      this.readPending = var1;
      if (!var1) {
         ((AbstractNioUnsafe)this.unsafe()).removeReadOp();
      }

   }

   protected final void clearReadPending() {
      if (this.isRegistered()) {
         NioEventLoop var1 = this.eventLoop();
         if (var1.inEventLoop()) {
            this.clearReadPending0();
         } else {
            var1.execute(this.clearReadPendingRunnable);
         }
      } else {
         this.readPending = false;
      }

   }

   protected void doBeginRead() throws Exception {
      SelectionKey var3 = this.selectionKey;
      if (var3.isValid()) {
         this.readPending = true;
         int var1 = var3.interestOps();
         int var2 = this.readInterestOp;
         if ((var1 & var2) == 0) {
            var3.interestOps(var1 | var2);
         }

      }
   }

   protected void doClose() throws Exception {
      ChannelPromise var1 = this.connectPromise;
      if (var1 != null) {
         var1.tryFailure(DO_CLOSE_CLOSED_CHANNEL_EXCEPTION);
         this.connectPromise = null;
      }

      ScheduledFuture var2 = this.connectTimeoutFuture;
      if (var2 != null) {
         var2.cancel(false);
         this.connectTimeoutFuture = null;
      }

   }

   protected abstract boolean doConnect(SocketAddress var1, SocketAddress var2) throws Exception;

   protected void doDeregister() throws Exception {
      this.eventLoop().cancel(this.selectionKey());
   }

   protected abstract void doFinishConnect() throws Exception;

   protected void doRegister() throws Exception {
      boolean var1 = false;

      while(true) {
         try {
            this.selectionKey = this.javaChannel().register(this.eventLoop().unwrappedSelector(), 0, this);
            return;
         } catch (CancelledKeyException var3) {
            if (var1) {
               throw var3;
            }

            this.eventLoop().selectNow();
            var1 = true;
         }
      }
   }

   public NioEventLoop eventLoop() {
      return (NioEventLoop)super.eventLoop();
   }

   protected boolean isCompatible(EventLoop var1) {
      return var1 instanceof NioEventLoop;
   }

   public boolean isOpen() {
      return this.ch.isOpen();
   }

   @Deprecated
   protected boolean isReadPending() {
      return this.readPending;
   }

   protected SelectableChannel javaChannel() {
      return this.ch;
   }

   protected final ByteBuf newDirectBuffer(ByteBuf var1) {
      int var2 = var1.readableBytes();
      if (var2 == 0) {
         ReferenceCountUtil.safeRelease(var1);
         return Unpooled.EMPTY_BUFFER;
      } else {
         ByteBufAllocator var3 = this.alloc();
         ByteBuf var4;
         if (var3.isDirectBufferPooled()) {
            var4 = var3.directBuffer(var2);
            var4.writeBytes(var1, var1.readerIndex(), var2);
            ReferenceCountUtil.safeRelease(var1);
            return var4;
         } else {
            var4 = ByteBufUtil.threadLocalDirectBuffer();
            if (var4 != null) {
               var4.writeBytes(var1, var1.readerIndex(), var2);
               ReferenceCountUtil.safeRelease(var1);
               return var4;
            } else {
               return var1;
            }
         }
      }
   }

   protected final ByteBuf newDirectBuffer(ReferenceCounted var1, ByteBuf var2) {
      int var3 = var2.readableBytes();
      if (var3 == 0) {
         ReferenceCountUtil.safeRelease(var1);
         return Unpooled.EMPTY_BUFFER;
      } else {
         ByteBufAllocator var4 = this.alloc();
         ByteBuf var5;
         if (var4.isDirectBufferPooled()) {
            var5 = var4.directBuffer(var3);
            var5.writeBytes(var2, var2.readerIndex(), var3);
            ReferenceCountUtil.safeRelease(var1);
            return var5;
         } else {
            var5 = ByteBufUtil.threadLocalDirectBuffer();
            if (var5 != null) {
               var5.writeBytes(var2, var2.readerIndex(), var3);
               ReferenceCountUtil.safeRelease(var1);
               return var5;
            } else {
               if (var1 != var2) {
                  var2.retain();
                  ReferenceCountUtil.safeRelease(var1);
               }

               return var2;
            }
         }
      }
   }

   protected SelectionKey selectionKey() {
      return this.selectionKey;
   }

   @Deprecated
   protected void setReadPending(boolean var1) {
      if (this.isRegistered()) {
         NioEventLoop var2 = this.eventLoop();
         if (var2.inEventLoop()) {
            this.setReadPending0(var1);
         } else {
            var2.execute(new Runnable(this, var1) {
               final AbstractNioChannel this$0;
               final boolean val$readPending;

               {
                  this.this$0 = var1;
                  this.val$readPending = var2;
               }

               public void run() {
                  this.this$0.setReadPending0(this.val$readPending);
               }
            });
         }
      } else {
         this.readPending = var1;
      }

   }

   public NioUnsafe unsafe() {
      return (NioUnsafe)super.unsafe();
   }

   protected abstract class AbstractNioUnsafe extends AbstractChannel.AbstractUnsafe implements NioUnsafe {
      static final boolean $assertionsDisabled = false;
      final AbstractNioChannel this$0;

      protected AbstractNioUnsafe(AbstractNioChannel var1) {
         super();
         this.this$0 = var1;
      }

      private void fulfillConnectPromise(ChannelPromise var1, Throwable var2) {
         if (var1 != null) {
            var1.tryFailure(var2);
            this.closeIfClosed();
         }
      }

      private void fulfillConnectPromise(ChannelPromise var1, boolean var2) {
         if (var1 != null) {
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

      private boolean isFlushPending() {
         SelectionKey var2 = this.this$0.selectionKey();
         boolean var1;
         if (var2.isValid() && (var2.interestOps() & 4) != 0) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      public final SelectableChannel ch() {
         return this.this$0.javaChannel();
      }

      public final void connect(SocketAddress var1, SocketAddress var2, ChannelPromise var3) {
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
                        AbstractNioChannel var38 = this.this$0;
                        NioEventLoop var6 = var38.eventLoop();
                        Runnable var7 = new Runnable(this, var1) {
                           final AbstractNioUnsafe this$1;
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
                                 AbstractNioUnsafe var3 = this.this$1;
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
                        final AbstractNioUnsafe this$1;

                        {
                           this.this$1 = var1;
                        }

                        public void operationComplete(ChannelFuture var1) throws Exception {
                           if (var1.isCancelled()) {
                              if (this.this$1.this$0.connectTimeoutFuture != null) {
                                 this.this$1.this$0.connectTimeoutFuture.cancel(false);
                              }

                              this.this$1.this$0.connectPromise = null;
                              AbstractNioUnsafe var2 = this.this$1;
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
            var3.tryFailure(this.annotateConnectException(var40, var1));
            this.closeIfClosed();
         }

      }

      public final void finishConnect() {
         // $FF: Couldn't be decompiled
      }

      protected final void flush0() {
         if (!this.isFlushPending()) {
            super.flush0();
         }

      }

      public final void forceFlush() {
         super.flush0();
      }

      protected final void removeReadOp() {
         SelectionKey var2 = this.this$0.selectionKey();
         if (var2.isValid()) {
            int var1 = var2.interestOps();
            if ((this.this$0.readInterestOp & var1) != 0) {
               var2.interestOps(var1 & ~this.this$0.readInterestOp);
            }

         }
      }
   }

   public interface NioUnsafe extends Channel.Unsafe {
      SelectableChannel ch();

      void finishConnect();

      void forceFlush();

      void read();
   }
}
