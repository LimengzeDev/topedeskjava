package io.netty.channel.epoll;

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
import io.netty.channel.RecvByteBufAllocator;
import io.netty.channel.socket.DuplexChannel;
import io.netty.channel.unix.FileDescriptor;
import io.netty.channel.unix.IovArray;
import io.netty.channel.unix.SocketWritableByteChannel;
import io.netty.channel.unix.UnixChannelUtil;
import io.netty.util.internal.ObjectUtil;
import io.netty.util.internal.PlatformDependent;
import io.netty.util.internal.StringUtil;
import io.netty.util.internal.ThrowableUtil;
import io.netty.util.internal.logging.InternalLogger;
import io.netty.util.internal.logging.InternalLoggerFactory;
import java.io.IOException;
import java.net.SocketAddress;
import java.nio.ByteBuffer;
import java.nio.channels.ClosedChannelException;
import java.nio.channels.WritableByteChannel;
import java.util.Queue;
import java.util.concurrent.Executor;

public abstract class AbstractEpollStreamChannel extends AbstractEpollChannel implements DuplexChannel {
   static final boolean $assertionsDisabled = false;
   private static final ClosedChannelException CLEAR_SPLICE_QUEUE_CLOSED_CHANNEL_EXCEPTION;
   private static final String EXPECTED_TYPES;
   private static final ClosedChannelException FAIL_SPLICE_IF_CLOSED_CLOSED_CHANNEL_EXCEPTION;
   private static final ChannelMetadata METADATA;
   private static final ClosedChannelException SPLICE_TO_CLOSED_CHANNEL_EXCEPTION;
   private static final InternalLogger logger;
   private WritableByteChannel byteChannel;
   private final Runnable flushTask;
   private FileDescriptor pipeIn;
   private FileDescriptor pipeOut;
   private Queue<SpliceInTask> spliceQueue;

   static {
      Class var0 = AbstractEpollStreamChannel.class;
      METADATA = new ChannelMetadata(false, 16);
      StringBuilder var1 = new StringBuilder();
      var1.append(" (expected: ");
      var1.append(StringUtil.simpleClassName(ByteBuf.class));
      var1.append(", ");
      var1.append(StringUtil.simpleClassName(DefaultFileRegion.class));
      var1.append(')');
      EXPECTED_TYPES = var1.toString();
      logger = InternalLoggerFactory.getInstance(var0);
      CLEAR_SPLICE_QUEUE_CLOSED_CHANNEL_EXCEPTION = (ClosedChannelException)ThrowableUtil.unknownStackTrace(new ClosedChannelException(), var0, "clearSpliceQueue()");
      SPLICE_TO_CLOSED_CHANNEL_EXCEPTION = (ClosedChannelException)ThrowableUtil.unknownStackTrace(new ClosedChannelException(), var0, "spliceTo(...)");
      FAIL_SPLICE_IF_CLOSED_CLOSED_CHANNEL_EXCEPTION = (ClosedChannelException)ThrowableUtil.unknownStackTrace(new ClosedChannelException(), var0, "failSpliceIfClosed(...)");
   }

   protected AbstractEpollStreamChannel(int var1) {
      this(new LinuxSocket(var1));
   }

   protected AbstractEpollStreamChannel(Channel var1, int var2) {
      this(var1, new LinuxSocket(var2));
   }

   AbstractEpollStreamChannel(Channel var1, LinuxSocket var2) {
      super(var1, var2, Native.EPOLLIN, true);
      this.flushTask = new Runnable(this) {
         final AbstractEpollStreamChannel this$0;

         {
            this.this$0 = var1;
         }

         public void run() {
            ((AbstractEpollChannel.AbstractEpollUnsafe)this.this$0.unsafe()).flush0();
         }
      };
      this.flags |= Native.EPOLLRDHUP;
   }

   AbstractEpollStreamChannel(Channel var1, LinuxSocket var2, SocketAddress var3) {
      super(var1, var2, Native.EPOLLIN, var3);
      this.flushTask = new Runnable(this) {
         final AbstractEpollStreamChannel this$0;

         {
            this.this$0 = var1;
         }

         public void run() {
            ((AbstractEpollChannel.AbstractEpollUnsafe)this.this$0.unsafe()).flush0();
         }
      };
      this.flags |= Native.EPOLLRDHUP;
   }

   AbstractEpollStreamChannel(LinuxSocket var1) {
      this(var1, isSoErrorZero(var1));
   }

   protected AbstractEpollStreamChannel(LinuxSocket var1, boolean var2) {
      super((Channel)null, var1, Native.EPOLLIN, var2);
      this.flushTask = new Runnable(this) {
         final AbstractEpollStreamChannel this$0;

         {
            this.this$0 = var1;
         }

         public void run() {
            ((AbstractEpollChannel.AbstractEpollUnsafe)this.this$0.unsafe()).flush0();
         }
      };
      this.flags |= Native.EPOLLRDHUP;
   }

   // $FF: synthetic method
   static FileDescriptor access$700(AbstractEpollStreamChannel var0) {
      return var0.pipeIn;
   }

   private void addToSpliceQueue(SpliceInTask var1) {
      EventLoop var2 = this.eventLoop();
      if (var2.inEventLoop()) {
         this.addToSpliceQueue0(var1);
      } else {
         var2.execute(new Runnable(this, var1) {
            final AbstractEpollStreamChannel this$0;
            final SpliceInTask val$task;

            {
               this.this$0 = var1;
               this.val$task = var2;
            }

            public void run() {
               this.this$0.addToSpliceQueue0(this.val$task);
            }
         });
      }

   }

   private void addToSpliceQueue0(SpliceInTask var1) {
      if (this.spliceQueue == null) {
         this.spliceQueue = PlatformDependent.newMpscQueue();
      }

      this.spliceQueue.add(var1);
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

   private void clearSpliceQueue() {
      if (this.spliceQueue != null) {
         while(true) {
            SpliceInTask var1 = (SpliceInTask)this.spliceQueue.poll();
            if (var1 == null) {
               return;
            }

            var1.promise.tryFailure(CLEAR_SPLICE_QUEUE_CLOSED_CHANNEL_EXCEPTION);
         }
      }
   }

   private int doWriteMultiple(ChannelOutboundBuffer var1) throws Exception {
      long var3 = this.config().getMaxBytesPerGatheringWrite();
      if (PlatformDependent.hasUnsafe()) {
         IovArray var5 = ((EpollEventLoop)this.eventLoop()).cleanArray();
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

   private void failSpliceIfClosed(ChannelPromise var1) {
      if (!this.isOpen() && var1.tryFailure(FAIL_SPLICE_IF_CLOSED_CLOSED_CHANNEL_EXCEPTION)) {
         this.eventLoop().execute(new Runnable(this) {
            final AbstractEpollStreamChannel this$0;

            {
               this.this$0 = var1;
            }

            public void run() {
               this.this$0.clearSpliceQueue();
            }
         });
      }

   }

   private static void safeClosePipe(FileDescriptor var0) {
      if (var0 != null) {
         try {
            var0.close();
         } catch (IOException var1) {
            if (logger.isWarnEnabled()) {
               logger.warn("Error while closing a pipe", (Throwable)var1);
            }
         }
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

   private void shutdownInput0(ChannelPromise var1) {
      try {
         this.socket.shutdown(true, false);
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
            final AbstractEpollStreamChannel this$0;
            final ChannelPromise val$promise;
            final ChannelFuture val$shutdownOutputFuture;

            {
               this.this$0 = var1;
               this.val$shutdownOutputFuture = var2;
               this.val$promise = var3;
            }

            public void operationComplete(ChannelFuture var1) throws Exception {
               AbstractEpollStreamChannel.shutdownDone(this.val$shutdownOutputFuture, var1, this.val$promise);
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
      long var4 = var2.size();
      int var3 = var2.count();
      long var6 = this.socket.writevAddresses(var2.memoryAddress(0), var3);
      if (var6 > 0L) {
         this.adjustMaxBytesPerGatheringWrite(var4, var6, var2.maxBytes());
         var1.removeBytes(var6);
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
            this.byteChannel = new EpollSocketWritableByteChannel(this);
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

   protected void doClose() throws Exception {
      try {
         super.doClose();
      } finally {
         safeClosePipe(this.pipeIn);
         safeClosePipe(this.pipeOut);
         this.clearSpliceQueue();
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
               this.clearFlag(Native.EPOLLOUT);
               return;
            }

            var3 = this.doWriteSingle(var1);
         }

         var3 = var2 - var3;
         var2 = var3;
      } while(var3 > 0);

      if (var3 == 0) {
         this.clearFlag(Native.EPOLLOUT);
         this.eventLoop().execute(this.flushTask);
      } else {
         this.setFlag(Native.EPOLLOUT);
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
      } else if (var2 instanceof SpliceOutTask) {
         if (!((SpliceOutTask)var2).spliceOut()) {
            return Integer.MAX_VALUE;
         } else {
            var1.remove();
            return 1;
         }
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
      } else if (!(var1 instanceof FileRegion) && !(var1 instanceof SpliceOutTask)) {
         StringBuilder var2 = new StringBuilder();
         var2.append("unsupported message type: ");
         var2.append(StringUtil.simpleClassName(var1));
         var2.append(EXPECTED_TYPES);
         throw new UnsupportedOperationException(var2.toString());
      } else {
         return var1;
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

   protected AbstractEpollChannel.AbstractEpollUnsafe newUnsafe() {
      return new EpollStreamUnsafe(this);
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
            final AbstractEpollStreamChannel this$0;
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
      Executor var2 = ((EpollStreamUnsafe)this.unsafe()).prepareToClose();
      if (var2 != null) {
         var2.execute(new Runnable(this, var1) {
            final AbstractEpollStreamChannel this$0;
            final ChannelPromise val$promise;

            {
               this.this$0 = var1;
               this.val$promise = var2;
            }

            public void run() {
               this.this$0.shutdownInput0(this.val$promise);
            }
         });
      } else {
         EventLoop var3 = this.eventLoop();
         if (var3.inEventLoop()) {
            this.shutdownInput0(var1);
         } else {
            var3.execute(new Runnable(this, var1) {
               final AbstractEpollStreamChannel this$0;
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
            final AbstractEpollStreamChannel this$0;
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

   public final ChannelFuture spliceTo(AbstractEpollStreamChannel var1, int var2) {
      return this.spliceTo(var1, var2, this.newPromise());
   }

   public final ChannelFuture spliceTo(AbstractEpollStreamChannel var1, int var2, ChannelPromise var3) {
      if (var1.eventLoop() == this.eventLoop()) {
         StringBuilder var4;
         if (var2 >= 0) {
            if (var1.config().getEpollMode() == EpollMode.LEVEL_TRIGGERED && this.config().getEpollMode() == EpollMode.LEVEL_TRIGGERED) {
               ObjectUtil.checkNotNull(var3, "promise");
               if (!this.isOpen()) {
                  var3.tryFailure(SPLICE_TO_CLOSED_CHANNEL_EXCEPTION);
               } else {
                  this.addToSpliceQueue(new SpliceInChannelTask(this, var1, var2, var3));
                  this.failSpliceIfClosed(var3);
               }

               return var3;
            } else {
               var4 = new StringBuilder();
               var4.append("spliceTo() supported only when using ");
               var4.append(EpollMode.LEVEL_TRIGGERED);
               throw new IllegalStateException(var4.toString());
            }
         } else {
            var4 = new StringBuilder();
            var4.append("len: ");
            var4.append(var2);
            var4.append(" (expected: >= 0)");
            throw new IllegalArgumentException(var4.toString());
         }
      } else {
         throw new IllegalArgumentException("EventLoops are not the same.");
      }
   }

   public final ChannelFuture spliceTo(FileDescriptor var1, int var2, int var3) {
      return this.spliceTo(var1, var2, var3, this.newPromise());
   }

   public final ChannelFuture spliceTo(FileDescriptor var1, int var2, int var3, ChannelPromise var4) {
      StringBuilder var5;
      if (var3 >= 0) {
         if (var2 >= 0) {
            if (this.config().getEpollMode() == EpollMode.LEVEL_TRIGGERED) {
               ObjectUtil.checkNotNull(var4, "promise");
               if (!this.isOpen()) {
                  var4.tryFailure(SPLICE_TO_CLOSED_CHANNEL_EXCEPTION);
               } else {
                  this.addToSpliceQueue(new SpliceFdTask(this, var1, var2, var3, var4));
                  this.failSpliceIfClosed(var4);
               }

               return var4;
            } else {
               var5 = new StringBuilder();
               var5.append("spliceTo() supported only when using ");
               var5.append(EpollMode.LEVEL_TRIGGERED);
               throw new IllegalStateException(var5.toString());
            }
         } else {
            var5 = new StringBuilder();
            var5.append("offset must be >= 0 but was ");
            var5.append(var2);
            throw new IllegalArgumentException(var5.toString());
         }
      } else {
         var5 = new StringBuilder();
         var5.append("len: ");
         var5.append(var3);
         var5.append(" (expected: >= 0)");
         throw new IllegalArgumentException(var5.toString());
      }
   }

   private final class EpollSocketWritableByteChannel extends SocketWritableByteChannel {
      final AbstractEpollStreamChannel this$0;

      EpollSocketWritableByteChannel(AbstractEpollStreamChannel var1) {
         super(var1.socket);
         this.this$0 = var1;
      }

      protected ByteBufAllocator alloc() {
         return this.this$0.alloc();
      }
   }

   class EpollStreamUnsafe extends AbstractEpollChannel.AbstractEpollUnsafe {
      final AbstractEpollStreamChannel this$0;

      EpollStreamUnsafe(AbstractEpollStreamChannel var1) {
         super();
         this.this$0 = var1;
      }

      private void handleReadException(ChannelPipeline var1, ByteBuf var2, Throwable var3, boolean var4, EpollRecvByteAllocatorHandle var5) {
         if (var2 != null) {
            if (var2.isReadable()) {
               this.readPending = false;
               var1.fireChannelRead(var2);
            } else {
               var2.release();
            }
         }

         var5.readComplete();
         var1.fireChannelReadComplete();
         var1.fireExceptionCaught(var3);
         if (var4 || var3 instanceof IOException) {
            this.shutdownInput(false);
         }

      }

      void epollInReady() {
         EpollChannelConfig var7 = this.this$0.config();
         if (this.this$0.shouldBreakEpollInReady(var7)) {
            this.clearEpollIn0();
         } else {
            EpollRecvByteAllocatorHandle var9 = this.recvBufAllocHandle();
            var9.edgeTriggered(this.this$0.isFlagSet(Native.EPOLLET));
            ChannelPipeline var8 = this.this$0.pipeline();
            ByteBufAllocator var6 = var7.getAllocator();
            var9.reset(var7);
            this.epollInBefore();

            boolean var2;
            ByteBuf var220;
            Throwable var221;
            label1932: {
               boolean var4;
               Throwable var10000;
               label1937: {
                  boolean var3;
                  boolean var10001;
                  label1930: {
                     label1944: {
                        label1927: {
                           do {
                              label1940: {
                                 label1923: {
                                    SpliceInTask var5;
                                    try {
                                       if (this.this$0.spliceQueue == null) {
                                          break label1923;
                                       }

                                       var5 = (SpliceInTask)this.this$0.spliceQueue.peek();
                                    } catch (Throwable var219) {
                                       var10000 = var219;
                                       var10001 = false;
                                       break label1927;
                                    }

                                    if (var5 != null) {
                                       try {
                                          if (!var5.spliceIn(var9)) {
                                             break;
                                          }

                                          if (this.this$0.isActive()) {
                                             this.this$0.spliceQueue.remove();
                                          }
                                          break label1940;
                                       } catch (Throwable var217) {
                                          var10000 = var217;
                                          var10001 = false;
                                          break label1927;
                                       }
                                    }
                                 }

                                 try {
                                    var220 = var9.allocate(var6);
                                 } catch (Throwable var216) {
                                    var10000 = var216;
                                    var10001 = false;
                                    break label1927;
                                 }

                                 int var1;
                                 try {
                                    var9.lastBytesRead(this.this$0.doReadBytes(var220));
                                    var1 = var9.lastBytesRead();
                                 } catch (Throwable var214) {
                                    var10000 = var214;
                                    var10001 = false;
                                    break label1944;
                                 }

                                 var2 = true;
                                 if (var1 <= 0) {
                                    try {
                                       var220.release();
                                    } catch (Throwable var212) {
                                       var10000 = var212;
                                       var10001 = false;
                                       break label1944;
                                    }

                                    try {
                                       var1 = var9.lastBytesRead();
                                    } catch (Throwable var211) {
                                       var10000 = var211;
                                       var10001 = false;
                                       break label1927;
                                    }

                                    if (var1 >= 0) {
                                       var2 = false;
                                    }

                                    var3 = var2;
                                    if (var2) {
                                       var4 = var2;

                                       try {
                                          this.readPending = false;
                                       } catch (Throwable var210) {
                                          var10000 = var210;
                                          var10001 = false;
                                          break label1937;
                                       }

                                       var3 = var2;
                                    }
                                    break label1930;
                                 }

                                 try {
                                    var9.incMessagesRead(1);
                                    this.readPending = false;
                                    var8.fireChannelRead(var220);
                                 } catch (Throwable var213) {
                                    var10000 = var213;
                                    var10001 = false;
                                    break label1944;
                                 }

                                 try {
                                    if (this.this$0.shouldBreakEpollInReady(var7)) {
                                       break;
                                    }
                                 } catch (Throwable var218) {
                                    var10000 = var218;
                                    var10001 = false;
                                    break label1927;
                                 }
                              }

                              try {
                                 var2 = var9.continueReading();
                              } catch (Throwable var215) {
                                 var10000 = var215;
                                 var10001 = false;
                                 break label1927;
                              }
                           } while(var2);

                           var3 = false;
                           break label1930;
                        }

                        var221 = var10000;
                        var220 = null;
                        var2 = false;
                        break label1932;
                     }

                     var221 = var10000;
                     var2 = false;
                     break label1932;
                  }

                  var4 = var3;

                  try {
                     var9.readComplete();
                  } catch (Throwable var209) {
                     var10000 = var209;
                     var10001 = false;
                     break label1937;
                  }

                  var4 = var3;

                  try {
                     var8.fireChannelReadComplete();
                  } catch (Throwable var208) {
                     var10000 = var208;
                     var10001 = false;
                     break label1937;
                  }

                  if (!var3) {
                     return;
                  }

                  var4 = var3;

                  label1877:
                  try {
                     this.shutdownInput(false);
                     return;
                  } catch (Throwable var207) {
                     var10000 = var207;
                     var10001 = false;
                     break label1877;
                  }
               }

               var221 = var10000;
               var220 = null;
               var2 = var4;
            }

            try {
               this.handleReadException(var8, var220, var221, var2, var9);
            } finally {
               this.epollInFinally(var7);
            }

         }
      }

      EpollRecvByteAllocatorHandle newEpollHandle(RecvByteBufAllocator.ExtendedHandle var1) {
         return new EpollRecvByteAllocatorStreamingHandle(var1);
      }

      protected Executor prepareToClose() {
         return super.prepareToClose();
      }
   }

   private final class SpliceFdTask extends SpliceInTask {
      static final boolean $assertionsDisabled = false;
      private final FileDescriptor fd;
      private final int offset;
      private final ChannelPromise promise;
      final AbstractEpollStreamChannel this$0;

      SpliceFdTask(AbstractEpollStreamChannel var1, FileDescriptor var2, int var3, int var4, ChannelPromise var5) {
         super(var1, var4, var5);
         this.this$0 = var1;
         this.fd = var2;
         this.promise = var5;
         this.offset = var3;
      }

      public boolean spliceIn(RecvByteBufAllocator.Handle var1) {
         if (this.len == 0) {
            this.promise.setSuccess();
            return true;
         } else {
            Throwable var78;
            Throwable var10000;
            label675: {
               FileDescriptor[] var5;
               boolean var10001;
               try {
                  var5 = FileDescriptor.pipe();
               } catch (Throwable var77) {
                  var10000 = var77;
                  var10001 = false;
                  break label675;
               }

               FileDescriptor var4 = var5[0];
               FileDescriptor var79 = var5[1];

               label680: {
                  int var3;
                  try {
                     var3 = this.spliceIn(var79, var1);
                  } catch (Throwable var76) {
                     var10000 = var76;
                     var10001 = false;
                     break label680;
                  }

                  if (var3 > 0) {
                     int var2 = var3;

                     label659: {
                        try {
                           if (this.len == Integer.MAX_VALUE) {
                              break label659;
                           }

                           this.len -= var3;
                        } catch (Throwable var75) {
                           var10000 = var75;
                           var10001 = false;
                           break label680;
                        }

                        var2 = var3;
                     }

                     while(true) {
                        try {
                           var3 = var2 - Native.splice(var4.intValue(), -1L, this.fd.intValue(), (long)this.offset, (long)var2);
                        } catch (Throwable var73) {
                           var10000 = var73;
                           var10001 = false;
                           break label680;
                        }

                        var2 = var3;
                        if (var3 <= 0) {
                           try {
                              if (this.len != 0) {
                                 break;
                              }

                              this.promise.setSuccess();
                           } catch (Throwable var74) {
                              var10000 = var74;
                              var10001 = false;
                              break label680;
                           }

                           try {
                              AbstractEpollStreamChannel.safeClosePipe(var4);
                              AbstractEpollStreamChannel.safeClosePipe(var79);
                              return true;
                           } catch (Throwable var71) {
                              var10000 = var71;
                              var10001 = false;
                              break label675;
                           }
                        }
                     }
                  }

                  try {
                     AbstractEpollStreamChannel.safeClosePipe(var4);
                     AbstractEpollStreamChannel.safeClosePipe(var79);
                     return false;
                  } catch (Throwable var72) {
                     var10000 = var72;
                     var10001 = false;
                     break label675;
                  }
               }

               var78 = var10000;

               label636:
               try {
                  AbstractEpollStreamChannel.safeClosePipe(var4);
                  AbstractEpollStreamChannel.safeClosePipe(var79);
                  throw var78;
               } catch (Throwable var70) {
                  var10000 = var70;
                  var10001 = false;
                  break label636;
               }
            }

            var78 = var10000;
            this.promise.setFailure(var78);
            return true;
         }
      }
   }

   private final class SpliceInChannelTask extends SpliceInTask implements ChannelFutureListener {
      static final boolean $assertionsDisabled = false;
      private final AbstractEpollStreamChannel ch;
      final AbstractEpollStreamChannel this$0;

      SpliceInChannelTask(AbstractEpollStreamChannel var1, AbstractEpollStreamChannel var2, int var3, ChannelPromise var4) {
         super(var1, var3, var4);
         this.this$0 = var1;
         this.ch = var2;
      }

      public void operationComplete(ChannelFuture var1) throws Exception {
         if (!var1.isSuccess()) {
            this.promise.setFailure(var1.cause());
         }

      }

      public boolean spliceIn(RecvByteBufAllocator.Handle var1) {
         int var2 = this.len;
         boolean var3 = true;
         if (var2 == 0) {
            this.promise.setSuccess();
            return true;
         } else {
            label767: {
               Throwable var10000;
               label772: {
                  FileDescriptor var6;
                  boolean var10001;
                  try {
                     var6 = this.ch.pipeOut;
                  } catch (Throwable var96) {
                     var10000 = var96;
                     var10001 = false;
                     break label772;
                  }

                  FileDescriptor var5 = var6;
                  if (var6 == null) {
                     try {
                        FileDescriptor[] var99 = FileDescriptor.pipe();
                        this.ch.pipeIn = var99[0];
                        var5 = this.ch.pipeOut = var99[1];
                     } catch (Throwable var95) {
                        var10000 = var95;
                        var10001 = false;
                        break label772;
                     }
                  }

                  try {
                     var2 = this.spliceIn(var5, var1);
                  } catch (Throwable var94) {
                     var10000 = var94;
                     var10001 = false;
                     break label772;
                  }

                  if (var2 > 0) {
                     try {
                        if (this.len != Integer.MAX_VALUE) {
                           this.len -= var2;
                        }
                     } catch (Throwable var92) {
                        var10000 = var92;
                        var10001 = false;
                        break label772;
                     }

                     ChannelPromise var97;
                     label775: {
                        try {
                           if (this.len == 0) {
                              var97 = this.promise;
                              break label775;
                           }
                        } catch (Throwable var93) {
                           var10000 = var93;
                           var10001 = false;
                           break label772;
                        }

                        try {
                           var97 = this.ch.newPromise().addListener(this);
                        } catch (Throwable var91) {
                           var10000 = var91;
                           var10001 = false;
                           break label772;
                        }
                     }

                     boolean var4;
                     try {
                        var4 = this.this$0.config().isAutoRead();
                        Channel.Unsafe var100 = this.ch.unsafe();
                        SpliceOutTask var101 = this.this$0.new SpliceOutTask(this.this$0, this.ch, var2, var4);
                        var100.write(var101, var97);
                        this.ch.unsafe().flush();
                     } catch (Throwable var90) {
                        var10000 = var90;
                        var10001 = false;
                        break label772;
                     }

                     if (var4) {
                        try {
                           if (!var97.isDone()) {
                              this.this$0.config().setAutoRead(false);
                           }
                        } catch (Throwable var89) {
                           var10000 = var89;
                           var10001 = false;
                           break label772;
                        }
                     }
                  }

                  label738:
                  try {
                     var2 = this.len;
                     break label767;
                  } catch (Throwable var88) {
                     var10000 = var88;
                     var10001 = false;
                     break label738;
                  }
               }

               Throwable var98 = var10000;
               this.promise.setFailure(var98);
               return true;
            }

            if (var2 != 0) {
               var3 = false;
            }

            return var3;
         }
      }
   }

   protected abstract class SpliceInTask {
      int len;
      final ChannelPromise promise;
      final AbstractEpollStreamChannel this$0;

      protected SpliceInTask(AbstractEpollStreamChannel var1, int var2, ChannelPromise var3) {
         this.this$0 = var1;
         this.promise = var3;
         this.len = var2;
      }

      protected final int spliceIn(FileDescriptor var1, RecvByteBufAllocator.Handle var2) throws IOException {
         int var3 = Math.min(var2.guess(), this.len);
         int var4 = 0;

         while(true) {
            int var5 = Native.splice(this.this$0.socket.intValue(), -1L, var1.intValue(), -1L, (long)var3);
            if (var5 == 0) {
               return var4;
            }

            var4 += var5;
            var3 -= var5;
         }
      }

      abstract boolean spliceIn(RecvByteBufAllocator.Handle var1);
   }

   private final class SpliceOutTask {
      static final boolean $assertionsDisabled = false;
      private final boolean autoRead;
      private final AbstractEpollStreamChannel ch;
      private int len;
      final AbstractEpollStreamChannel this$0;

      SpliceOutTask(AbstractEpollStreamChannel var1, AbstractEpollStreamChannel var2, int var3, boolean var4) {
         this.this$0 = var1;
         this.ch = var2;
         this.len = var3;
         this.autoRead = var4;
      }

      public boolean spliceOut() throws Exception {
         // $FF: Couldn't be decompiled
      }
   }
}
