package io.netty.channel.local;

import androidx.concurrent.futures.AbstractResolvableFuture.SafeAtomicHelper..ExternalSyntheticBackportWithForwarding0;
import io.netty.channel.AbstractChannel;
import io.netty.channel.Channel;
import io.netty.channel.ChannelConfig;
import io.netty.channel.ChannelMetadata;
import io.netty.channel.ChannelOutboundBuffer;
import io.netty.channel.ChannelPipeline;
import io.netty.channel.ChannelPromise;
import io.netty.channel.DefaultChannelConfig;
import io.netty.channel.EventLoop;
import io.netty.channel.PreferHeapByteBufAllocator;
import io.netty.channel.SingleThreadEventLoop;
import io.netty.util.ReferenceCountUtil;
import io.netty.util.concurrent.Future;
import io.netty.util.concurrent.SingleThreadEventExecutor;
import io.netty.util.internal.InternalThreadLocalMap;
import io.netty.util.internal.PlatformDependent;
import io.netty.util.internal.ThrowableUtil;
import io.netty.util.internal.logging.InternalLogger;
import io.netty.util.internal.logging.InternalLoggerFactory;
import java.net.ConnectException;
import java.net.SocketAddress;
import java.nio.channels.AlreadyConnectedException;
import java.nio.channels.ClosedChannelException;
import java.nio.channels.ConnectionPendingException;
import java.nio.channels.NotYetConnectedException;
import java.util.Queue;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

public class LocalChannel extends AbstractChannel {
   static final boolean $assertionsDisabled = false;
   private static final ClosedChannelException DO_CLOSE_CLOSED_CHANNEL_EXCEPTION;
   private static final ClosedChannelException DO_WRITE_CLOSED_CHANNEL_EXCEPTION;
   private static final AtomicReferenceFieldUpdater<LocalChannel, Future> FINISH_READ_FUTURE_UPDATER;
   private static final int MAX_READER_STACK_DEPTH = 8;
   private static final ChannelMetadata METADATA;
   private static final InternalLogger logger;
   private final ChannelConfig config;
   private volatile ChannelPromise connectPromise;
   private volatile Future<?> finishReadFuture;
   final Queue<Object> inboundBuffer;
   private volatile LocalAddress localAddress;
   private volatile LocalChannel peer;
   private volatile boolean readInProgress;
   private final Runnable readTask;
   private volatile LocalAddress remoteAddress;
   private final Runnable shutdownHook;
   private volatile State state;
   private volatile boolean writeInProgress;

   static {
      Class var0 = LocalChannel.class;
      logger = InternalLoggerFactory.getInstance(var0);
      FINISH_READ_FUTURE_UPDATER = AtomicReferenceFieldUpdater.newUpdater(var0, Future.class, "finishReadFuture");
      METADATA = new ChannelMetadata(false);
      DO_WRITE_CLOSED_CHANNEL_EXCEPTION = (ClosedChannelException)ThrowableUtil.unknownStackTrace(new ClosedChannelException(), var0, "doWrite(...)");
      DO_CLOSE_CLOSED_CHANNEL_EXCEPTION = (ClosedChannelException)ThrowableUtil.unknownStackTrace(new ClosedChannelException(), var0, "doClose()");
   }

   public LocalChannel() {
      super((Channel)null);
      DefaultChannelConfig var1 = new DefaultChannelConfig(this);
      this.config = var1;
      this.inboundBuffer = PlatformDependent.newSpscQueue();
      this.readTask = new Runnable(this) {
         final LocalChannel this$0;

         {
            this.this$0 = var1;
         }

         public void run() {
            ChannelPipeline var2 = this.this$0.pipeline();

            while(true) {
               Object var1 = this.this$0.inboundBuffer.poll();
               if (var1 == null) {
                  var2.fireChannelReadComplete();
                  return;
               }

               var2.fireChannelRead(var1);
            }
         }
      };
      this.shutdownHook = new Runnable(this) {
         final LocalChannel this$0;

         {
            this.this$0 = var1;
         }

         public void run() {
            this.this$0.unsafe().close(this.this$0.unsafe().voidPromise());
         }
      };
      this.config().setAllocator(new PreferHeapByteBufAllocator(var1.getAllocator()));
   }

   protected LocalChannel(LocalServerChannel var1, LocalChannel var2) {
      super(var1);
      DefaultChannelConfig var3 = new DefaultChannelConfig(this);
      this.config = var3;
      this.inboundBuffer = PlatformDependent.newSpscQueue();
      this.readTask = new Runnable(this) {
         final LocalChannel this$0;

         {
            this.this$0 = var1;
         }

         public void run() {
            ChannelPipeline var2 = this.this$0.pipeline();

            while(true) {
               Object var1 = this.this$0.inboundBuffer.poll();
               if (var1 == null) {
                  var2.fireChannelReadComplete();
                  return;
               }

               var2.fireChannelRead(var1);
            }
         }
      };
      this.shutdownHook = new Runnable(this) {
         final LocalChannel this$0;

         {
            this.this$0 = var1;
         }

         public void run() {
            this.this$0.unsafe().close(this.this$0.unsafe().voidPromise());
         }
      };
      this.config().setAllocator(new PreferHeapByteBufAllocator(var3.getAllocator()));
      this.peer = var2;
      this.localAddress = var1.localAddress();
      this.remoteAddress = var2.localAddress();
   }

   private void finishPeerRead(LocalChannel var1) {
      if (var1.eventLoop() == this.eventLoop() && !var1.writeInProgress) {
         this.finishPeerRead0(var1);
      } else {
         this.runFinishPeerReadTask(var1);
      }

   }

   private void finishPeerRead0(LocalChannel var1) {
      Future var2 = var1.finishReadFuture;
      if (var2 != null) {
         if (!var2.isDone()) {
            this.runFinishPeerReadTask(var1);
            return;
         }

         ExternalSyntheticBackportWithForwarding0.m(FINISH_READ_FUTURE_UPDATER, var1, var2, (Object)null);
      }

      ChannelPipeline var4 = var1.pipeline();
      if (var1.readInProgress) {
         var1.readInProgress = false;

         while(true) {
            Object var3 = var1.inboundBuffer.poll();
            if (var3 == null) {
               var4.fireChannelReadComplete();
               break;
            }

            var4.fireChannelRead(var3);
         }
      }

   }

   private void releaseInboundBuffers() {
      this.readInProgress = false;
      Queue var2 = this.inboundBuffer;

      while(true) {
         Object var1 = var2.poll();
         if (var1 == null) {
            return;
         }

         ReferenceCountUtil.release(var1);
      }
   }

   private void runFinishPeerReadTask(LocalChannel var1) {
      Runnable var2 = new Runnable(this, var1) {
         final LocalChannel this$0;
         final LocalChannel val$peer;

         {
            this.this$0 = var1;
            this.val$peer = var2;
         }

         public void run() {
            this.this$0.finishPeerRead0(this.val$peer);
         }
      };

      try {
         if (var1.writeInProgress) {
            var1.finishReadFuture = var1.eventLoop().submit(var2);
         } else {
            var1.eventLoop().execute(var2);
         }
      } catch (Throwable var4) {
         logger.warn("Closing Local channels {}-{} because exception occurred!", this, var1, var4);
         this.close();
         var1.close();
         PlatformDependent.throwException(var4);
         return;
      }

   }

   private void tryClose(boolean var1) {
      if (var1) {
         this.unsafe().close(this.unsafe().voidPromise());
      } else {
         this.releaseInboundBuffers();
      }

   }

   public ChannelConfig config() {
      return this.config;
   }

   protected void doBeginRead() throws Exception {
      if (!this.readInProgress) {
         ChannelPipeline var5 = this.pipeline();
         Queue var3 = this.inboundBuffer;
         if (var3.isEmpty()) {
            this.readInProgress = true;
         } else {
            InternalThreadLocalMap var1 = InternalThreadLocalMap.get();
            Integer var2 = var1.localChannelReaderStackDepth();
            if (var2 >= 8) {
               try {
                  this.eventLoop().execute(this.readTask);
               } catch (Throwable var22) {
                  logger.warn("Closing Local channels {}-{} because exception occurred!", this, this.peer, var22);
                  this.close();
                  this.peer.close();
                  PlatformDependent.throwException(var22);
                  return;
               }
            } else {
               var1.setLocalChannelReaderStackDepth(var2 + 1);

               label238: {
                  Throwable var10000;
                  while(true) {
                     Object var4;
                     boolean var10001;
                     try {
                        var4 = var3.poll();
                     } catch (Throwable var25) {
                        var10000 = var25;
                        var10001 = false;
                        break;
                     }

                     if (var4 == null) {
                        try {
                           var5.fireChannelReadComplete();
                           break label238;
                        } catch (Throwable var23) {
                           var10000 = var23;
                           var10001 = false;
                           break;
                        }
                     } else {
                        try {
                           var5.fireChannelRead(var4);
                        } catch (Throwable var24) {
                           var10000 = var24;
                           var10001 = false;
                           break;
                        }
                     }
                  }

                  Throwable var26 = var10000;
                  var1.setLocalChannelReaderStackDepth(var2);
                  throw var26;
               }

               var1.setLocalChannelReaderStackDepth(var2);
            }

         }
      }
   }

   protected void doBind(SocketAddress var1) throws Exception {
      this.localAddress = LocalChannelRegistry.register(this, this.localAddress, var1);
      this.state = LocalChannel.State.BOUND;
   }

   protected void doClose() throws Exception {
      LocalChannel var3 = this.peer;
      State var2 = this.state;

      label1276: {
         Throwable var10000;
         label1277: {
            boolean var10001;
            label1278: {
               label1269: {
                  try {
                     if (var2 == LocalChannel.State.CLOSED) {
                        break label1278;
                     }

                     if (this.localAddress == null) {
                        break label1269;
                     }

                     if (this.parent() == null) {
                        LocalChannelRegistry.unregister(this.localAddress);
                     }
                  } catch (Throwable var137) {
                     var10000 = var137;
                     var10001 = false;
                     break label1277;
                  }

                  try {
                     this.localAddress = null;
                  } catch (Throwable var135) {
                     var10000 = var135;
                     var10001 = false;
                     break label1277;
                  }
               }

               label1262: {
                  try {
                     this.state = LocalChannel.State.CLOSED;
                     if (!this.writeInProgress) {
                        break label1262;
                     }
                  } catch (Throwable var136) {
                     var10000 = var136;
                     var10001 = false;
                     break label1277;
                  }

                  if (var3 != null) {
                     try {
                        this.finishPeerRead(var3);
                     } catch (Throwable var134) {
                        var10000 = var134;
                        var10001 = false;
                        break label1277;
                     }
                  }
               }

               ChannelPromise var4;
               try {
                  var4 = this.connectPromise;
               } catch (Throwable var133) {
                  var10000 = var133;
                  var10001 = false;
                  break label1277;
               }

               if (var4 != null) {
                  try {
                     var4.tryFailure(DO_CLOSE_CLOSED_CHANNEL_EXCEPTION);
                     this.connectPromise = null;
                  } catch (Throwable var132) {
                     var10000 = var132;
                     var10001 = false;
                     break label1277;
                  }
               }
            }

            if (var3 == null) {
               break label1276;
            }

            boolean var1;
            EventLoop var139;
            try {
               this.peer = null;
               var139 = var3.eventLoop();
               var1 = var3.isActive();
            } catch (Throwable var131) {
               var10000 = var131;
               var10001 = false;
               break label1277;
            }

            try {
               Runnable var140 = new Runnable(this, var3, var1) {
                  final LocalChannel this$0;
                  final LocalChannel val$peer;
                  final boolean val$peerIsActive;

                  {
                     this.this$0 = var1;
                     this.val$peer = var2;
                     this.val$peerIsActive = var3;
                  }

                  public void run() {
                     this.val$peer.tryClose(this.val$peerIsActive);
                  }
               };
               var139.execute(var140);
               break label1276;
            } catch (Throwable var130) {
               label1280: {
                  Throwable var5 = var130;

                  label1281: {
                     try {
                        logger.warn("Releasing Inbound Queues for channels {}-{} because exception occurred!", this, var3, var5);
                        if (var139.inEventLoop()) {
                           var3.releaseInboundBuffers();
                           break label1281;
                        }
                     } catch (Throwable var129) {
                        var10000 = var129;
                        var10001 = false;
                        break label1280;
                     }

                     try {
                        var3.close();
                     } catch (Throwable var128) {
                        var10000 = var128;
                        var10001 = false;
                        break label1280;
                     }
                  }

                  label1230:
                  try {
                     PlatformDependent.throwException(var5);
                     break label1276;
                  } catch (Throwable var127) {
                     var10000 = var127;
                     var10001 = false;
                     break label1230;
                  }
               }
            }
         }

         Throwable var138 = var10000;
         if (var2 != null && var2 != LocalChannel.State.CLOSED) {
            this.releaseInboundBuffers();
         }

         throw var138;
      }

      if (var2 != null && var2 != LocalChannel.State.CLOSED) {
         this.releaseInboundBuffers();
      }

   }

   protected void doDeregister() throws Exception {
      ((SingleThreadEventExecutor)this.eventLoop()).removeShutdownHook(this.shutdownHook);
   }

   protected void doDisconnect() throws Exception {
      this.doClose();
   }

   protected void doRegister() throws Exception {
      if (this.peer != null && this.parent() != null) {
         LocalChannel var2 = this.peer;
         this.state = LocalChannel.State.CONNECTED;
         LocalAddress var1;
         if (this.parent() == null) {
            var1 = null;
         } else {
            var1 = this.parent().localAddress();
         }

         var2.remoteAddress = var1;
         var2.state = LocalChannel.State.CONNECTED;
         var2.eventLoop().execute(new Runnable(this, var2) {
            final LocalChannel this$0;
            final LocalChannel val$peer;

            {
               this.this$0 = var1;
               this.val$peer = var2;
            }

            public void run() {
               ChannelPromise var1 = this.val$peer.connectPromise;
               if (var1 != null && var1.trySuccess()) {
                  this.val$peer.pipeline().fireChannelActive();
               }

            }
         });
      }

      ((SingleThreadEventExecutor)this.eventLoop()).addShutdownHook(this.shutdownHook);
   }

   protected void doWrite(ChannelOutboundBuffer var1) throws Exception {
      int var2 = null.$SwitchMap$io$netty$channel$local$LocalChannel$State[this.state.ordinal()];
      if (var2 != 1 && var2 != 2) {
         if (var2 == 3) {
            throw DO_WRITE_CLOSED_CHANNEL_EXCEPTION;
         } else {
            LocalChannel var3 = this.peer;
            this.writeInProgress = true;

            Throwable var10000;
            while(true) {
               Object var4;
               boolean var10001;
               try {
                  var4 = var1.current();
               } catch (Throwable var23) {
                  var10000 = var23;
                  var10001 = false;
                  break;
               }

               if (var4 == null) {
                  this.writeInProgress = false;
                  this.finishPeerRead(var3);
                  return;
               }

               label262: {
                  try {
                     if (var3.state == LocalChannel.State.CONNECTED) {
                        var3.inboundBuffer.add(ReferenceCountUtil.retain(var4));
                        var1.remove();
                        continue;
                     }
                  } catch (Throwable var24) {
                     var10000 = var24;
                     var10001 = false;
                     break label262;
                  }

                  label252:
                  try {
                     var1.remove(DO_WRITE_CLOSED_CHANNEL_EXCEPTION);
                     continue;
                  } catch (Throwable var22) {
                     var10000 = var22;
                     var10001 = false;
                     break label252;
                  }
               }

               Throwable var26 = var10000;

               try {
                  var1.remove(var26);
               } catch (Throwable var21) {
                  var10000 = var21;
                  var10001 = false;
                  break;
               }
            }

            Throwable var25 = var10000;
            this.writeInProgress = false;
            throw var25;
         }
      } else {
         throw new NotYetConnectedException();
      }
   }

   public boolean isActive() {
      boolean var1;
      if (this.state == LocalChannel.State.CONNECTED) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   protected boolean isCompatible(EventLoop var1) {
      return var1 instanceof SingleThreadEventLoop;
   }

   public boolean isOpen() {
      boolean var1;
      if (this.state != LocalChannel.State.CLOSED) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public LocalAddress localAddress() {
      return (LocalAddress)super.localAddress();
   }

   protected SocketAddress localAddress0() {
      return this.localAddress;
   }

   public ChannelMetadata metadata() {
      return METADATA;
   }

   protected AbstractChannel.AbstractUnsafe newUnsafe() {
      return new LocalUnsafe(this);
   }

   public LocalServerChannel parent() {
      return (LocalServerChannel)super.parent();
   }

   public LocalAddress remoteAddress() {
      return (LocalAddress)super.remoteAddress();
   }

   protected SocketAddress remoteAddress0() {
      return this.remoteAddress;
   }

   private class LocalUnsafe extends AbstractChannel.AbstractUnsafe {
      final LocalChannel this$0;

      private LocalUnsafe(LocalChannel var1) {
         super();
         this.this$0 = var1;
      }

      // $FF: synthetic method
      LocalUnsafe(LocalChannel var1, Object var2) {
         this(var1);
      }

      public void connect(SocketAddress var1, SocketAddress var2, ChannelPromise var3) {
         if (var3.setUncancellable() && this.ensureOpen(var3)) {
            if (this.this$0.state == LocalChannel.State.CONNECTED) {
               AlreadyConnectedException var8 = new AlreadyConnectedException();
               this.safeSetFailure(var3, var8);
               this.this$0.pipeline().fireExceptionCaught(var8);
            } else if (this.this$0.connectPromise == null) {
               this.this$0.connectPromise = var3;
               Object var4 = var2;
               if (this.this$0.state != LocalChannel.State.BOUND) {
                  var4 = var2;
                  if (var2 == null) {
                     var4 = new LocalAddress(this.this$0);
                  }
               }

               if (var4 != null) {
                  try {
                     this.this$0.doBind((SocketAddress)var4);
                  } catch (Throwable var6) {
                     this.safeSetFailure(var3, var6);
                     this.close(this.voidPromise());
                     return;
                  }
               }

               Channel var9 = LocalChannelRegistry.get(var1);
               if (!(var9 instanceof LocalServerChannel)) {
                  StringBuilder var11 = new StringBuilder();
                  var11.append("connection refused: ");
                  var11.append(var1);
                  this.safeSetFailure(var3, new ConnectException(var11.toString()));
                  this.close(this.voidPromise());
               } else {
                  LocalServerChannel var7 = (LocalServerChannel)var9;
                  LocalChannel var10 = this.this$0;
                  var10.peer = var7.serve(var10);
               }
            } else {
               throw new ConnectionPendingException();
            }
         }
      }
   }

   private static enum State {
      private static final State[] $VALUES;
      BOUND,
      CLOSED,
      CONNECTED,
      OPEN;

      static {
         State var2 = new State("OPEN", 0);
         OPEN = var2;
         State var0 = new State("BOUND", 1);
         BOUND = var0;
         State var3 = new State("CONNECTED", 2);
         CONNECTED = var3;
         State var1 = new State("CLOSED", 3);
         CLOSED = var1;
         $VALUES = new State[]{var2, var0, var3, var1};
      }
   }
}
