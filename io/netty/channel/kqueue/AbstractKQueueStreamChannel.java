package io.netty.channel.kqueue;

import io.netty.buffer.ByteBuf;
import io.netty.buffer.ByteBufAllocator;
import io.netty.channel.AbstractChannel;
import io.netty.channel.Channel;
import io.netty.channel.ChannelFuture;
import io.netty.channel.ChannelFutureListener;
import io.netty.channel.ChannelMetadata;
import io.netty.channel.ChannelOutboundBuffer;
import io.netty.channel.ChannelPipeline;
import io.netty.channel.ChannelPromise;
import io.netty.channel.DefaultFileRegion;
import io.netty.channel.EventLoop;
import io.netty.channel.FileRegion;
import io.netty.channel.socket.DuplexChannel;
import io.netty.channel.unix.IovArray;
import io.netty.channel.unix.SocketWritableByteChannel;
import io.netty.channel.unix.UnixChannelUtil;
import io.netty.util.internal.PlatformDependent;
import io.netty.util.internal.StringUtil;
import io.netty.util.internal.logging.InternalLogger;
import io.netty.util.internal.logging.InternalLoggerFactory;
import java.io.IOException;
import java.net.SocketAddress;
import java.nio.ByteBuffer;
import java.nio.channels.WritableByteChannel;
import java.util.concurrent.Executor;

public abstract class AbstractKQueueStreamChannel extends AbstractKQueueChannel implements DuplexChannel {
   static final boolean $assertionsDisabled = false;
   private static final String EXPECTED_TYPES;
   private static final ChannelMetadata METADATA = new ChannelMetadata(false, 16);
   private static final InternalLogger logger = InternalLoggerFactory.getInstance(AbstractKQueueStreamChannel.class);
   private WritableByteChannel byteChannel;
   private final Runnable flushTask;

   static {
      StringBuilder var0 = new StringBuilder();
      var0.append(" (expected: ");
      var0.append(StringUtil.simpleClassName(ByteBuf.class));
      var0.append(", ");
      var0.append(StringUtil.simpleClassName(DefaultFileRegion.class));
      var0.append(')');
      EXPECTED_TYPES = var0.toString();
   }

   AbstractKQueueStreamChannel(Channel var1, BsdSocket var2, SocketAddress var3) {
      super(var1, var2, var3);
      this.flushTask = new Runnable(this) {
         final AbstractKQueueStreamChannel this$0;

         {
            this.this$0 = var1;
         }

         public void run() {
            ((AbstractKQueueChannel.AbstractKQueueUnsafe)this.this$0.unsafe()).flush0();
         }
      };
   }

   AbstractKQueueStreamChannel(Channel var1, BsdSocket var2, boolean var3) {
      super(var1, var2, var3);
      this.flushTask = new Runnable(this) {
         final AbstractKQueueStreamChannel this$0;

         {
            this.this$0 = var1;
         }

         public void run() {
            ((AbstractKQueueChannel.AbstractKQueueUnsafe)this.this$0.unsafe()).flush0();
         }
      };
   }

   AbstractKQueueStreamChannel(BsdSocket var1) {
      this((Channel)null, var1, isSoErrorZero(var1));
   }

   private void adjustMaxBytesPerGatheringWrite(long var1, long var3, long var5) {
      if (var1 == var3) {
         var1 <<= 1;
         if (var1 > var5) {
            this.config().setMaxBytesPerGatheringWrite(var1);
         }
      } else if (var1 > 4096L) {
         var1 >>>= 1;
         if (var3 < var1) {
            this.config().setMaxBytesPerGatheringWrite(var1);
         }
      }

   }

   private int doWriteMultiple(ChannelOutboundBuffer var1) throws Exception {
      long var3 = this.config().getMaxBytesPerGatheringWrite();
      if (PlatformDependent.hasUnsafe()) {
         IovArray var5 = ((KQueueEventLoop)this.eventLoop()).cleanArray();
         var5.maxBytes(var3);
         var1.forEachFlushedMessage(var5);
         if (var5.count() >= 1) {
            return this.writeBytesMultiple(var1, var5);
         }
      } else {
         ByteBuffer[] var6 = var1.nioBuffers();
         int var2 = var1.nioBufferCount();
         if (var2 >= 1) {
            return this.writeBytesMultiple(var1, var6, var2, var1.nioBufferSize(), var3);
         }
      }

      var1.removeBytes(0L);
      return 0;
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
         this.socket.shutdown(true, false);
      } catch (Throwable var4) {
         var1.setFailure(var4);
         return;
      }

      var1.setSuccess();
   }

   private void shutdownOutputDone(ChannelFuture var1, ChannelPromise var2) {
      ChannelFuture var3 = this.shutdownInput();
      if (var3.isDone()) {
         shutdownDone(var1, var3, var2);
      } else {
         var3.addListener(new ChannelFutureListener(this, var1, var2) {
            final AbstractKQueueStreamChannel this$0;
            final ChannelPromise val$promise;
            final ChannelFuture val$shutdownOutputFuture;

            {
               this.this$0 = var1;
               this.val$shutdownOutputFuture = var2;
               this.val$promise = var3;
            }

            public void operationComplete(ChannelFuture var1) throws Exception {
               AbstractKQueueStreamChannel.shutdownDone(this.val$shutdownOutputFuture, var1, this.val$promise);
            }
         });
      }

   }

   private int writeBytes(ChannelOutboundBuffer var1, ByteBuf var2) throws Exception {
      int var3 = var2.readableBytes();
      if (var3 == 0) {
         var1.remove();
         return 0;
      } else if (!var2.hasMemoryAddress() && var2.nioBufferCount() != 1) {
         ByteBuffer[] var4 = var2.nioBuffers();
         return this.writeBytesMultiple(var1, var4, var4.length, (long)var3, this.config().getMaxBytesPerGatheringWrite());
      } else {
         return this.doWriteBytes(var1, var2);
      }
   }

   private int writeBytesMultiple(ChannelOutboundBuffer var1, IovArray var2) throws IOException {
      long var6 = var2.size();
      int var3 = var2.count();
      long var4 = this.socket.writevAddresses(var2.memoryAddress(0), var3);
      if (var4 > 0L) {
         this.adjustMaxBytesPerGatheringWrite(var6, var4, var2.maxBytes());
         var1.removeBytes(var4);
         return 1;
      } else {
         return Integer.MAX_VALUE;
      }
   }

   private int writeBytesMultiple(ChannelOutboundBuffer var1, ByteBuffer[] var2, int var3, long var4, long var6) throws IOException {
      long var8 = var4;
      if (var4 > var6) {
         var8 = var6;
      }

      var4 = this.socket.writev(var2, 0, var3, var8);
      if (var4 > 0L) {
         this.adjustMaxBytesPerGatheringWrite(var8, var4, var6);
         var1.removeBytes(var4);
         return 1;
      } else {
         return Integer.MAX_VALUE;
      }
   }

   private int writeDefaultFileRegion(ChannelOutboundBuffer var1, DefaultFileRegion var2) throws Exception {
      long var3 = var2.count();
      if (var2.transferred() >= var3) {
         var1.remove();
         return 0;
      } else {
         long var5 = var2.transferred();
         var5 = this.socket.sendFile(var2, var2.position(), var5, var3 - var5);
         if (var5 > 0L) {
            var1.progress(var5);
            if (var2.transferred() >= var3) {
               var1.remove();
            }

            return 1;
         } else {
            return Integer.MAX_VALUE;
         }
      }
   }

   private int writeFileRegion(ChannelOutboundBuffer var1, FileRegion var2) throws Exception {
      if (var2.transferred() >= var2.count()) {
         var1.remove();
         return 0;
      } else {
         if (this.byteChannel == null) {
            this.byteChannel = new KQueueSocketWritableByteChannel(this);
         }

         long var3 = var2.transferTo(this.byteChannel, var2.transferred());
         if (var3 > 0L) {
            var1.progress(var3);
            if (var2.transferred() >= var2.count()) {
               var1.remove();
            }

            return 1;
         } else {
            return Integer.MAX_VALUE;
         }
      }
   }

   protected final void doShutdownOutput() throws Exception {
      this.socket.shutdown(false, true);
   }

   protected void doWrite(ChannelOutboundBuffer var1) throws Exception {
      int var2 = this.config().getWriteSpinCount();

      int var3;
      do {
         var3 = var1.size();
         if (var3 > 1 && var1.current() instanceof ByteBuf) {
            var3 = this.doWriteMultiple(var1);
         } else {
            if (var3 == 0) {
               this.writeFilter(false);
               return;
            }

            var3 = this.doWriteSingle(var1);
         }

         var3 = var2 - var3;
         var2 = var3;
      } while(var3 > 0);

      if (var3 == 0) {
         this.writeFilter(false);
         this.eventLoop().execute(this.flushTask);
      } else {
         this.writeFilter(true);
      }

   }

   protected int doWriteSingle(ChannelOutboundBuffer var1) throws Exception {
      Object var2 = var1.current();
      if (var2 instanceof ByteBuf) {
         return this.writeBytes(var1, (ByteBuf)var2);
      } else if (var2 instanceof DefaultFileRegion) {
         return this.writeDefaultFileRegion(var1, (DefaultFileRegion)var2);
      } else if (var2 instanceof FileRegion) {
         return this.writeFileRegion(var1, (FileRegion)var2);
      } else {
         throw new Error();
      }
   }

   protected Object filterOutboundMessage(Object var1) {
      if (var1 instanceof ByteBuf) {
         ByteBuf var4 = (ByteBuf)var1;
         ByteBuf var3 = var4;
         if (UnixChannelUtil.isBufferCopyNeededForWrite(var4)) {
            var3 = this.newDirectBuffer(var4);
         }

         return var3;
      } else if (var1 instanceof FileRegion) {
         return var1;
      } else {
         StringBuilder var2 = new StringBuilder();
         var2.append("unsupported message type: ");
         var2.append(StringUtil.simpleClassName(var1));
         var2.append(EXPECTED_TYPES);
         throw new UnsupportedOperationException(var2.toString());
      }
   }

   public boolean isInputShutdown() {
      return this.socket.isInputShutdown();
   }

   public boolean isOutputShutdown() {
      return this.socket.isOutputShutdown();
   }

   public boolean isShutdown() {
      return this.socket.isShutdown();
   }

   public ChannelMetadata metadata() {
      return METADATA;
   }

   protected AbstractKQueueChannel.AbstractKQueueUnsafe newUnsafe() {
      return new KQueueStreamUnsafe(this);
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
            final AbstractKQueueStreamChannel this$0;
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
            final AbstractKQueueStreamChannel this$0;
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
         ((AbstractChannel.AbstractUnsafe)this.unsafe()).shutdownOutput(var1);
      } else {
         var2.execute(new Runnable(this, var1) {
            final AbstractKQueueStreamChannel this$0;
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

   private final class KQueueSocketWritableByteChannel extends SocketWritableByteChannel {
      final AbstractKQueueStreamChannel this$0;

      KQueueSocketWritableByteChannel(AbstractKQueueStreamChannel var1) {
         super(var1.socket);
         this.this$0 = var1;
      }

      protected ByteBufAllocator alloc() {
         return this.this$0.alloc();
      }
   }

   class KQueueStreamUnsafe extends AbstractKQueueChannel.AbstractKQueueUnsafe {
      final AbstractKQueueStreamChannel this$0;

      KQueueStreamUnsafe(AbstractKQueueStreamChannel var1) {
         super();
         this.this$0 = var1;
      }

      private void handleReadException(ChannelPipeline var1, ByteBuf var2, Throwable var3, boolean var4, KQueueRecvByteAllocatorHandle var5) {
         if (var2 != null) {
            if (var2.isReadable()) {
               this.readPending = false;
               var1.fireChannelRead(var2);
            } else {
               var2.release();
            }
         }

         if (!this.failConnectPromise(var3)) {
            var5.readComplete();
            var1.fireChannelReadComplete();
            var1.fireExceptionCaught(var3);
            if (var4 || var3 instanceof IOException) {
               this.shutdownInput(false);
            }
         }

      }

      protected Executor prepareToClose() {
         return super.prepareToClose();
      }

      void readReady(KQueueRecvByteAllocatorHandle var1) {
         KQueueChannelConfig var8 = this.this$0.config();
         if (this.this$0.shouldBreakReadReady(var8)) {
            this.clearReadFilter0();
         } else {
            ChannelPipeline var9 = this.this$0.pipeline();
            ByteBufAllocator var7 = var8.getAllocator();
            var1.reset(var8);
            this.readReadyBefore();

            boolean var3;
            ByteBuf var6;
            Throwable var166;
            label1410: {
               boolean var4;
               Throwable var10000;
               label1415: {
                  boolean var5;
                  boolean var10001;
                  label1408: {
                     label1407: {
                        while(true) {
                           try {
                              var6 = var1.allocate(var7);
                           } catch (Throwable var165) {
                              var10000 = var165;
                              var10001 = false;
                              break;
                           }

                           int var2;
                           try {
                              var1.lastBytesRead(this.this$0.doReadBytes(var6));
                              var2 = var1.lastBytesRead();
                           } catch (Throwable var164) {
                              var10000 = var164;
                              var10001 = false;
                              break label1407;
                           }

                           var3 = true;
                           if (var2 <= 0) {
                              try {
                                 var6.release();
                              } catch (Throwable var163) {
                                 var10000 = var163;
                                 var10001 = false;
                                 break label1407;
                              }

                              try {
                                 var2 = var1.lastBytesRead();
                              } catch (Throwable var159) {
                                 var10000 = var159;
                                 var10001 = false;
                                 break;
                              }

                              if (var2 >= 0) {
                                 var3 = false;
                              }

                              var5 = var3;
                              if (var3) {
                                 var4 = var3;

                                 try {
                                    this.readPending = false;
                                 } catch (Throwable var158) {
                                    var10000 = var158;
                                    var10001 = false;
                                    break label1415;
                                 }

                                 var5 = var3;
                              }
                           } else {
                              try {
                                 var1.incMessagesRead(1);
                                 this.readPending = false;
                                 var9.fireChannelRead(var6);
                              } catch (Throwable var162) {
                                 var10000 = var162;
                                 var10001 = false;
                                 break label1407;
                              }

                              label1420: {
                                 try {
                                    if (this.this$0.shouldBreakReadReady(var8)) {
                                       break label1420;
                                    }
                                 } catch (Throwable var161) {
                                    var10000 = var161;
                                    var10001 = false;
                                    break;
                                 }

                                 try {
                                    var3 = var1.continueReading();
                                 } catch (Throwable var160) {
                                    var10000 = var160;
                                    var10001 = false;
                                    break;
                                 }

                                 if (var3) {
                                    continue;
                                 }
                              }

                              var5 = false;
                           }
                           break label1408;
                        }

                        var166 = var10000;
                        var6 = null;
                        var3 = false;
                        break label1410;
                     }

                     var166 = var10000;
                     var3 = false;
                     break label1410;
                  }

                  var4 = var5;

                  try {
                     var1.readComplete();
                  } catch (Throwable var157) {
                     var10000 = var157;
                     var10001 = false;
                     break label1415;
                  }

                  var4 = var5;

                  try {
                     var9.fireChannelReadComplete();
                  } catch (Throwable var156) {
                     var10000 = var156;
                     var10001 = false;
                     break label1415;
                  }

                  if (!var5) {
                     return;
                  }

                  var4 = var5;

                  label1368:
                  try {
                     this.shutdownInput(false);
                     return;
                  } catch (Throwable var155) {
                     var10000 = var155;
                     var10001 = false;
                     break label1368;
                  }
               }

               var166 = var10000;
               var6 = null;
               var3 = var4;
            }

            try {
               this.handleReadException(var9, var6, var166, var3, var1);
            } finally {
               this.readReadyFinally(var8);
            }

         }
      }
   }
}
