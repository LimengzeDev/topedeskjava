package io.netty.handler.codec.http2;

import io.netty.buffer.ByteBufAllocator;
import io.netty.channel.Channel;
import io.netty.channel.ChannelConfig;
import io.netty.channel.ChannelFuture;
import io.netty.channel.ChannelFutureListener;
import io.netty.channel.ChannelHandler;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelId;
import io.netty.channel.ChannelMetadata;
import io.netty.channel.ChannelOutboundBuffer;
import io.netty.channel.ChannelPipeline;
import io.netty.channel.ChannelProgressivePromise;
import io.netty.channel.ChannelPromise;
import io.netty.channel.DefaultChannelConfig;
import io.netty.channel.DefaultChannelPipeline;
import io.netty.channel.DefaultMaxMessagesRecvByteBufAllocator;
import io.netty.channel.EventLoop;
import io.netty.channel.MessageSizeEstimator;
import io.netty.channel.RecvByteBufAllocator;
import io.netty.channel.VoidChannelPromise;
import io.netty.channel.WriteBufferWaterMark;
import io.netty.util.DefaultAttributeMap;
import io.netty.util.ReferenceCountUtil;
import io.netty.util.internal.StringUtil;
import io.netty.util.internal.ThrowableUtil;
import java.net.SocketAddress;
import java.nio.channels.ClosedChannelException;
import java.util.ArrayDeque;
import java.util.Queue;

public class Http2MultiplexCodec extends Http2FrameCodec {
   static final boolean $assertionsDisabled = false;
   private static final ChannelFutureListener CHILD_CHANNEL_REGISTRATION_LISTENER = new ChannelFutureListener() {
      public void operationComplete(ChannelFuture var1) throws Exception {
         Http2MultiplexCodec.registerDone(var1);
      }
   };
   private static final ClosedChannelException CLOSED_CHANNEL_EXCEPTION = (ClosedChannelException)ThrowableUtil.unknownStackTrace(new ClosedChannelException(), DefaultHttp2StreamChannel.Http2ChannelUnsafe.class, "write(...)");
   private static final ChannelMetadata METADATA = new ChannelMetadata(false, 16);
   private static final int MIN_HTTP2_FRAME_SIZE = 9;
   volatile ChannelHandlerContext ctx;
   private DefaultHttp2StreamChannel head;
   private int idCount;
   private final ChannelHandler inboundStreamHandler;
   private int initialOutboundStreamWindow = 65535;
   private boolean parentReadInProgress;
   private DefaultHttp2StreamChannel tail;

   Http2MultiplexCodec(Http2ConnectionEncoder var1, Http2ConnectionDecoder var2, Http2Settings var3, ChannelHandler var4) {
      super(var1, var2, var3);
      this.inboundStreamHandler = var4;
   }

   // $FF: synthetic method
   static int access$304(Http2MultiplexCodec var0) {
      int var1 = var0.idCount + 1;
      var0.idCount = var1;
      return var1;
   }

   private boolean initialWritability(Http2FrameCodec.DefaultHttp2FrameStream var1) {
      boolean var2;
      if (Http2CodecUtil.isStreamIdValid(var1.id()) && !this.isWritable(var1)) {
         var2 = false;
      } else {
         var2 = true;
      }

      return var2;
   }

   private void onHttp2GoAwayFrame(ChannelHandlerContext var1, Http2GoAwayFrame var2) {
      try {
         Http2FrameStreamVisitor var3 = new Http2FrameStreamVisitor(this, var2) {
            final Http2MultiplexCodec this$0;
            final Http2GoAwayFrame val$goAwayFrame;

            {
               this.this$0 = var1;
               this.val$goAwayFrame = var2;
            }

            public boolean visit(Http2FrameStream var1) {
               int var2 = var1.id();
               DefaultHttp2StreamChannel var3 = ((Http2MultiplexCodecStream)var1).channel;
               if (var2 > this.val$goAwayFrame.lastStreamId() && this.this$0.connection().local().isValidStreamId(var2)) {
                  var3.pipeline().fireUserEventTriggered(this.val$goAwayFrame.retainedDuplicate());
               }

               return true;
            }
         };
         this.forEachActiveStream(var3);
      } catch (Http2Exception var6) {
         var1.fireExceptionCaught(var6);
         var1.close();
      } finally {
         var2.release();
      }

   }

   private void onHttp2StreamFrame(DefaultHttp2StreamChannel var1, Http2StreamFrame var2) {
      int var3 = null.$SwitchMap$io$netty$handler$codec$http2$Http2MultiplexCodec$ReadState[var1.fireChildRead(var2).ordinal()];
      if (var3 != 1) {
         if (var3 != 2) {
            if (var3 != 3 && var3 != 4) {
               throw new Error();
            }
         } else {
            this.addChildChannelToReadPendingQueue(var1);
         }
      } else {
         var1.fireChildReadComplete();
      }

   }

   private static void registerDone(ChannelFuture var0) {
      if (!var0.isSuccess()) {
         Channel var1 = var0.channel();
         if (var1.isRegistered()) {
            var1.close();
         } else {
            var1.unsafe().closeForcibly();
         }
      }

   }

   final void addChildChannelToReadPendingQueue(DefaultHttp2StreamChannel var1) {
      if (!var1.fireChannelReadPending) {
         DefaultHttp2StreamChannel var2 = this.tail;
         if (var2 == null) {
            this.head = var1;
            this.tail = var1;
         } else {
            var2.next = var1;
            this.tail = var1;
         }

         var1.fireChannelReadPending = true;
      }

   }

   public final void channelRead(ChannelHandlerContext var1, Object var2) throws Exception {
      this.parentReadInProgress = true;
      super.channelRead(var1, var2);
   }

   public final void channelReadComplete(ChannelHandlerContext var1) throws Exception {
      this.parentReadInProgress = false;
      this.onChannelReadComplete(var1);
      this.channelReadComplete0(var1);
   }

   void flush0(ChannelHandlerContext var1) {
      this.flush(var1);
   }

   public final void handlerAdded0(ChannelHandlerContext var1) throws Exception {
      if (var1.executor() == var1.channel().eventLoop()) {
         this.ctx = var1;
      } else {
         throw new IllegalStateException("EventExecutor must be EventLoop of Channel");
      }
   }

   public final void handlerRemoved0(ChannelHandlerContext var1) throws Exception {
      super.handlerRemoved0(var1);

      DefaultHttp2StreamChannel var2;
      for(DefaultHttp2StreamChannel var3 = this.head; var3 != null; var3 = var2) {
         var2 = var3.next;
         var3.next = null;
      }

      this.tail = null;
      this.head = null;
   }

   final Http2StreamChannel newOutboundStream() {
      return new DefaultHttp2StreamChannel(this, this.newStream(), true);
   }

   Http2MultiplexCodecStream newStream() {
      return new Http2MultiplexCodecStream();
   }

   boolean onBytesConsumed(ChannelHandlerContext var1, Http2FrameStream var2, int var3) throws Http2Exception {
      return this.consumeBytes(var2.id(), var3);
   }

   final void onChannelReadComplete(ChannelHandlerContext param1) {
      // $FF: Couldn't be decompiled
   }

   final void onHttp2Frame(ChannelHandlerContext var1, Http2Frame var2) {
      if (var2 instanceof Http2StreamFrame) {
         Http2StreamFrame var4 = (Http2StreamFrame)var2;
         this.onHttp2StreamFrame(((Http2MultiplexCodecStream)var4.stream()).channel, var4);
      } else if (var2 instanceof Http2GoAwayFrame) {
         this.onHttp2GoAwayFrame(var1, (Http2GoAwayFrame)var2);
         var1.fireChannelRead(var2);
      } else if (var2 instanceof Http2SettingsFrame) {
         Http2Settings var3 = ((Http2SettingsFrame)var2).settings();
         if (var3.initialWindowSize() != null) {
            this.initialOutboundStreamWindow = var3.initialWindowSize();
         }

         var1.fireChannelRead(var2);
      } else {
         var1.fireChannelRead(var2);
      }

   }

   final void onHttp2FrameStreamException(ChannelHandlerContext var1, Http2FrameStreamException var2) {
      DefaultHttp2StreamChannel var5 = ((Http2MultiplexCodecStream)var2.stream()).channel;

      try {
         var5.pipeline().fireExceptionCaught(var2.getCause());
      } finally {
         var5.unsafe().closeForcibly();
      }

   }

   final void onHttp2StreamStateChanged(ChannelHandlerContext var1, Http2FrameStream var2) {
      Http2MultiplexCodecStream var4 = (Http2MultiplexCodecStream)var2;
      int var3 = null.$SwitchMap$io$netty$handler$codec$http2$Http2Stream$State[var2.state().ordinal()];
      if (var3 != 1 && var3 != 2) {
         if (var3 == 3) {
            DefaultHttp2StreamChannel var6 = var4.channel;
            if (var6 != null) {
               var6.streamClosed();
            }
         }
      } else if (var4.channel == null) {
         ChannelFuture var5 = var1.channel().eventLoop().register(new DefaultHttp2StreamChannel(this, var4, false));
         if (var5.isDone()) {
            registerDone(var5);
         } else {
            var5.addListener(CHILD_CHANNEL_REGISTRATION_LISTENER);
         }
      }

   }

   final void onHttp2StreamWritabilityChanged(ChannelHandlerContext var1, Http2FrameStream var2, boolean var3) {
      ((Http2MultiplexCodecStream)var2).channel.writabilityChanged(var3);
   }

   private final class DefaultHttp2StreamChannel extends DefaultAttributeMap implements Http2StreamChannel {
      static final boolean $assertionsDisabled = false;
      private final ChannelId channelId;
      private boolean closePending;
      private final ChannelPromise closePromise;
      private final Http2StreamChannelConfig config;
      boolean fireChannelReadPending;
      private boolean firstFrameWritten;
      private boolean inFireChannelReadComplete;
      private Queue<Object> inboundBuffer;
      DefaultHttp2StreamChannel next;
      private final boolean outbound;
      private boolean outboundClosed;
      private final ChannelPipeline pipeline;
      private boolean readInProgress;
      private volatile boolean registered;
      private final Http2FrameCodec.DefaultHttp2FrameStream stream;
      private boolean streamClosedWithoutError;
      final Http2MultiplexCodec this$0;
      private final Http2ChannelUnsafe unsafe;
      private volatile boolean writable;

      DefaultHttp2StreamChannel(Http2MultiplexCodec var1, Http2FrameCodec.DefaultHttp2FrameStream var2, boolean var3) {
         this.this$0 = var1;
         this.config = new Http2StreamChannelConfig(this, this);
         this.unsafe = new Http2ChannelUnsafe(this);
         this.stream = var2;
         this.outbound = var3;
         this.writable = var1.initialWritability(var2);
         ((Http2MultiplexCodecStream)var2).channel = this;
         DefaultChannelPipeline var4 = new DefaultChannelPipeline(this, this, var1) {
            final DefaultHttp2StreamChannel this$1;
            final Http2MultiplexCodec val$this$0;

            {
               this.this$1 = var1;
               this.val$this$0 = var3;
            }

            protected void decrementPendingOutboundBytes(long var1) {
            }

            protected void incrementPendingOutboundBytes(long var1) {
            }
         };
         this.pipeline = var4;
         this.closePromise = var4.newPromise();
         this.channelId = new Http2StreamChannelId(this.parent().id(), Http2MultiplexCodec.access$304(var1));
      }

      public ByteBufAllocator alloc() {
         return this.config().getAllocator();
      }

      public ChannelFuture bind(SocketAddress var1) {
         return this.pipeline().bind(var1);
      }

      public ChannelFuture bind(SocketAddress var1, ChannelPromise var2) {
         return this.pipeline().bind(var1, var2);
      }

      public long bytesBeforeUnwritable() {
         return (long)this.config().getWriteBufferHighWaterMark();
      }

      public long bytesBeforeWritable() {
         return 0L;
      }

      public ChannelFuture close() {
         return this.pipeline().close();
      }

      public ChannelFuture close(ChannelPromise var1) {
         return this.pipeline().close(var1);
      }

      public ChannelFuture closeFuture() {
         return this.closePromise;
      }

      public int compareTo(Channel var1) {
         return this == var1 ? 0 : this.id().compareTo(var1.id());
      }

      public ChannelConfig config() {
         return this.config;
      }

      public ChannelFuture connect(SocketAddress var1) {
         return this.pipeline().connect(var1);
      }

      public ChannelFuture connect(SocketAddress var1, ChannelPromise var2) {
         return this.pipeline().connect(var1, var2);
      }

      public ChannelFuture connect(SocketAddress var1, SocketAddress var2) {
         return this.pipeline().connect(var1, var2);
      }

      public ChannelFuture connect(SocketAddress var1, SocketAddress var2, ChannelPromise var3) {
         return this.pipeline().connect(var1, var2, var3);
      }

      public ChannelFuture deregister() {
         return this.pipeline().deregister();
      }

      public ChannelFuture deregister(ChannelPromise var1) {
         return this.pipeline().deregister(var1);
      }

      public ChannelFuture disconnect() {
         return this.pipeline().disconnect();
      }

      public ChannelFuture disconnect(ChannelPromise var1) {
         return this.pipeline().disconnect(var1);
      }

      public boolean equals(Object var1) {
         boolean var2;
         if (this == var1) {
            var2 = true;
         } else {
            var2 = false;
         }

         return var2;
      }

      public EventLoop eventLoop() {
         return this.parent().eventLoop();
      }

      ReadState fireChildRead(Http2Frame var1) {
         if (!this.isActive()) {
            ReferenceCountUtil.release(var1);
            return Http2MultiplexCodec.ReadState.READ_IGNORED_CHANNEL_INACTIVE;
         } else {
            if (this.readInProgress) {
               Queue var2 = this.inboundBuffer;
               if (var2 == null || var2.isEmpty()) {
                  RecvByteBufAllocator.ExtendedHandle var4 = this.unsafe.recvBufAllocHandle();
                  this.unsafe.doRead0(var1, var4);
                  ReadState var3;
                  if (var4.continueReading()) {
                     var3 = Http2MultiplexCodec.ReadState.READ_PROCESSED_OK_TO_PROCESS_MORE;
                  } else {
                     var3 = Http2MultiplexCodec.ReadState.READ_PROCESSED_BUT_STOP_READING;
                  }

                  return var3;
               }
            }

            if (this.inboundBuffer == null) {
               this.inboundBuffer = new ArrayDeque(4);
            }

            this.inboundBuffer.add(var1);
            return Http2MultiplexCodec.ReadState.READ_QUEUED;
         }
      }

      void fireChildReadComplete() {
         try {
            if (this.readInProgress) {
               this.inFireChannelReadComplete = true;
               this.readInProgress = false;
               this.unsafe().recvBufAllocHandle().readComplete();
               this.pipeline().fireChannelReadComplete();
            }
         } finally {
            this.inFireChannelReadComplete = false;
         }

      }

      public Channel flush() {
         this.pipeline().flush();
         return this;
      }

      public int hashCode() {
         return this.id().hashCode();
      }

      public ChannelId id() {
         return this.channelId;
      }

      public boolean isActive() {
         return this.isOpen();
      }

      public boolean isOpen() {
         return this.closePromise.isDone() ^ true;
      }

      public boolean isRegistered() {
         return this.registered;
      }

      public boolean isWritable() {
         return this.writable;
      }

      public SocketAddress localAddress() {
         return this.parent().localAddress();
      }

      public ChannelMetadata metadata() {
         return Http2MultiplexCodec.METADATA;
      }

      public ChannelFuture newFailedFuture(Throwable var1) {
         return this.pipeline().newFailedFuture(var1);
      }

      public ChannelProgressivePromise newProgressivePromise() {
         return this.pipeline().newProgressivePromise();
      }

      public ChannelPromise newPromise() {
         return this.pipeline().newPromise();
      }

      public ChannelFuture newSucceededFuture() {
         return this.pipeline().newSucceededFuture();
      }

      public Channel parent() {
         return this.this$0.ctx.channel();
      }

      public ChannelPipeline pipeline() {
         return this.pipeline;
      }

      public Channel read() {
         this.pipeline().read();
         return this;
      }

      public SocketAddress remoteAddress() {
         return this.parent().remoteAddress();
      }

      public Http2FrameStream stream() {
         return this.stream;
      }

      void streamClosed() {
         this.streamClosedWithoutError = true;
         if (this.readInProgress) {
            this.unsafe().closeForcibly();
         } else {
            this.closePending = true;
         }

      }

      public String toString() {
         StringBuilder var1 = new StringBuilder();
         var1.append(this.parent().toString());
         var1.append("(H2 - ");
         var1.append(this.stream);
         var1.append(')');
         return var1.toString();
      }

      public Channel.Unsafe unsafe() {
         return this.unsafe;
      }

      public ChannelPromise voidPromise() {
         return this.pipeline().voidPromise();
      }

      void writabilityChanged(boolean var1) {
         if (var1 != this.writable && this.isActive()) {
            this.writable = var1;
            this.pipeline().fireChannelWritabilityChanged();
         }

      }

      public ChannelFuture write(Object var1) {
         return this.pipeline().write(var1);
      }

      public ChannelFuture write(Object var1, ChannelPromise var2) {
         return this.pipeline().write(var1, var2);
      }

      public ChannelFuture writeAndFlush(Object var1) {
         return this.pipeline().writeAndFlush(var1);
      }

      public ChannelFuture writeAndFlush(Object var1, ChannelPromise var2) {
         return this.pipeline().writeAndFlush(var1, var2);
      }

      private final class Http2ChannelUnsafe implements Channel.Unsafe {
         private boolean closeInitiated;
         private RecvByteBufAllocator.ExtendedHandle recvHandle;
         final DefaultHttp2StreamChannel this$1;
         private final VoidChannelPromise unsafeVoidPromise;
         private boolean writeDoneAndNoFlush;

         private Http2ChannelUnsafe(DefaultHttp2StreamChannel var1) {
            this.this$1 = var1;
            this.unsafeVoidPromise = new VoidChannelPromise(var1, false);
         }

         // $FF: synthetic method
         Http2ChannelUnsafe(DefaultHttp2StreamChannel var1, Object var2) {
            this(var1);
         }

         private void firstWriteComplete(ChannelFuture var1, ChannelPromise var2) {
            Throwable var3 = var1.cause();
            if (var3 == null) {
               DefaultHttp2StreamChannel var4 = this.this$1;
               var4.writabilityChanged(var4.this$0.isWritable(this.this$1.stream));
               var2.setSuccess();
            } else {
               var2.setFailure(this.wrapStreamClosedError(var3));
               this.closeForcibly();
            }

         }

         private Http2StreamFrame validateStreamFrame(Http2StreamFrame var1) {
            if (var1.stream() != null && var1.stream() != this.this$1.stream) {
               String var2 = var1.toString();
               ReferenceCountUtil.release(var1);
               StringBuilder var3 = new StringBuilder();
               var3.append("Stream ");
               var3.append(var1.stream());
               var3.append(" must not be set on the frame: ");
               var3.append(var2);
               throw new IllegalArgumentException(var3.toString());
            } else {
               return var1;
            }
         }

         private Throwable wrapStreamClosedError(Throwable var1) {
            Throwable var2 = var1;
            if (var1 instanceof Http2Exception) {
               var2 = var1;
               if (((Http2Exception)var1).error() == Http2Error.STREAM_CLOSED) {
                  var2 = (new ClosedChannelException()).initCause(var1);
               }
            }

            return var2;
         }

         private ChannelFuture write0(Object var1) {
            ChannelPromise var2 = this.this$1.this$0.ctx.newPromise();
            this.this$1.this$0.write(this.this$1.this$0.ctx, var1, var2);
            return var2;
         }

         private void writeComplete(ChannelFuture var1, ChannelPromise var2) {
            Throwable var3 = var1.cause();
            if (var3 == null) {
               var2.setSuccess();
            } else {
               var3 = this.wrapStreamClosedError(var3);
               var2.setFailure(var3);
               if (var3 instanceof ClosedChannelException) {
                  if (this.this$1.config.isAutoClose()) {
                     this.closeForcibly();
                  } else {
                     this.this$1.outboundClosed = true;
                  }
               }
            }

         }

         public void beginRead() {
            if (!this.this$1.readInProgress && this.this$1.isActive()) {
               this.this$1.readInProgress = true;
               RecvByteBufAllocator.Handle var2 = this.this$1.unsafe().recvBufAllocHandle();
               var2.reset(this.this$1.config());
               if (this.this$1.inboundBuffer != null && !this.this$1.inboundBuffer.isEmpty()) {
                  boolean var1;
                  do {
                     Object var3 = this.this$1.inboundBuffer.poll();
                     if (var3 == null) {
                        var1 = false;
                        break;
                     }

                     this.doRead0((Http2Frame)var3, var2);
                     var1 = var2.continueReading();
                  } while(var1);

                  if (var1 && this.this$1.this$0.parentReadInProgress) {
                     this.this$1.this$0.addChildChannelToReadPendingQueue(this.this$1);
                  } else {
                     this.this$1.readInProgress = false;
                     var2.readComplete();
                     this.this$1.pipeline().fireChannelReadComplete();
                     this.flush();
                     if (this.this$1.closePending) {
                        this.this$1.unsafe.closeForcibly();
                     }
                  }

                  return;
               }

               if (this.this$1.closePending) {
                  this.this$1.unsafe.closeForcibly();
               }
            }

         }

         public void bind(SocketAddress var1, ChannelPromise var2) {
            if (var2.setUncancellable()) {
               var2.setFailure(new UnsupportedOperationException());
            }
         }

         public void close(ChannelPromise var1) {
            if (var1.setUncancellable()) {
               if (this.closeInitiated) {
                  if (this.this$1.closePromise.isDone()) {
                     var1.setSuccess();
                  } else if (!(var1 instanceof VoidChannelPromise)) {
                     this.this$1.closePromise.addListener(new ChannelFutureListener(this, var1) {
                        final Http2ChannelUnsafe this$2;
                        final ChannelPromise val$promise;

                        {
                           this.this$2 = var1;
                           this.val$promise = var2;
                        }

                        public void operationComplete(ChannelFuture var1) throws Exception {
                           this.val$promise.setSuccess();
                        }
                     });
                  }

               } else {
                  this.closeInitiated = true;
                  this.this$1.closePending = false;
                  this.this$1.fireChannelReadPending = false;
                  if (this.this$1.parent().isActive() && !this.this$1.streamClosedWithoutError && Http2CodecUtil.isStreamIdValid(this.this$1.stream().id())) {
                     this.write((new DefaultHttp2ResetFrame(Http2Error.CANCEL)).stream(this.this$1.stream()), this.this$1.unsafe().voidPromise());
                     this.flush();
                  }

                  if (this.this$1.inboundBuffer != null) {
                     while(true) {
                        Object var2 = this.this$1.inboundBuffer.poll();
                        if (var2 == null) {
                           break;
                        }

                        ReferenceCountUtil.release(var2);
                     }
                  }

                  this.this$1.outboundClosed = true;
                  this.this$1.closePromise.setSuccess();
                  var1.setSuccess();
                  this.this$1.pipeline().fireChannelInactive();
                  if (this.this$1.isRegistered()) {
                     this.deregister(this.this$1.unsafe().voidPromise());
                  }

               }
            }
         }

         public void closeForcibly() {
            this.close(this.this$1.unsafe().voidPromise());
         }

         public void connect(SocketAddress var1, SocketAddress var2, ChannelPromise var3) {
            if (var3.setUncancellable()) {
               var3.setFailure(new UnsupportedOperationException());
            }
         }

         public void deregister(ChannelPromise var1) {
            if (var1.setUncancellable()) {
               if (this.this$1.registered) {
                  this.this$1.registered = true;
                  var1.setSuccess();
                  this.this$1.pipeline().fireChannelUnregistered();
               } else {
                  var1.setFailure(new IllegalStateException("Not registered"));
               }

            }
         }

         public void disconnect(ChannelPromise var1) {
            this.close(var1);
         }

         void doRead0(Http2Frame var1, RecvByteBufAllocator.Handle var2) {
            int var3;
            if (var1 instanceof Http2DataFrame) {
               var3 = ((Http2DataFrame)var1).initialFlowControlledBytes();
               var2.lastBytesRead(var3);
            } else {
               var2.lastBytesRead(9);
               var3 = 0;
            }

            var2.incMessagesRead(1);
            this.this$1.pipeline().fireChannelRead(var1);
            if (var3 != 0) {
               try {
                  this.writeDoneAndNoFlush |= this.this$1.this$0.onBytesConsumed(this.this$1.this$0.ctx, this.this$1.stream, var3);
               } catch (Http2Exception var4) {
                  this.this$1.pipeline().fireExceptionCaught(var4);
               }
            }

         }

         public void flush() {
            if (this.writeDoneAndNoFlush) {
               try {
                  if (!this.this$1.inFireChannelReadComplete) {
                     this.this$1.this$0.flush0(this.this$1.this$0.ctx);
                  }
               } finally {
                  this.writeDoneAndNoFlush = false;
               }

            }
         }

         public SocketAddress localAddress() {
            return this.this$1.parent().unsafe().localAddress();
         }

         public ChannelOutboundBuffer outboundBuffer() {
            return null;
         }

         public RecvByteBufAllocator.ExtendedHandle recvBufAllocHandle() {
            if (this.recvHandle == null) {
               this.recvHandle = (RecvByteBufAllocator.ExtendedHandle)this.this$1.config().getRecvByteBufAllocator().newHandle();
            }

            return this.recvHandle;
         }

         public void register(EventLoop var1, ChannelPromise var2) {
            if (var2.setUncancellable()) {
               if (!this.this$1.registered) {
                  this.this$1.registered = true;
                  if (!this.this$1.outbound) {
                     this.this$1.pipeline().addLast(this.this$1.this$0.inboundStreamHandler);
                  }

                  var2.setSuccess();
                  this.this$1.pipeline().fireChannelRegistered();
                  if (this.this$1.isActive()) {
                     this.this$1.pipeline().fireChannelActive();
                  }

               } else {
                  throw new UnsupportedOperationException("Re-register is not supported");
               }
            }
         }

         public SocketAddress remoteAddress() {
            return this.this$1.parent().unsafe().remoteAddress();
         }

         public ChannelPromise voidPromise() {
            return this.unsafeVoidPromise;
         }

         public void write(Object var1, ChannelPromise var2) {
            if (!var2.setUncancellable()) {
               ReferenceCountUtil.release(var1);
            } else if (!this.this$1.isActive() || this.this$1.outboundClosed && (var1 instanceof Http2HeadersFrame || var1 instanceof Http2DataFrame)) {
               ReferenceCountUtil.release(var1);
               var2.setFailure(Http2MultiplexCodec.CLOSED_CHANNEL_EXCEPTION);
            } else {
               label221: {
                  label194: {
                     try {
                        if (!(var1 instanceof Http2StreamFrame)) {
                           String var16 = var1.toString();
                           ReferenceCountUtil.release(var1);
                           StringBuilder var14 = new StringBuilder();
                           var14.append("Message must be an ");
                           var14.append(StringUtil.simpleClassName(Http2StreamFrame.class));
                           var14.append(": ");
                           var14.append(var16);
                           IllegalArgumentException var17 = new IllegalArgumentException(var14.toString());
                           var2.setFailure(var17);
                           break label194;
                        }

                        Http2StreamFrame var3 = this.validateStreamFrame((Http2StreamFrame)var1).stream(this.this$1.stream());
                        ChannelFutureListener var13;
                        ChannelFuture var15;
                        if (this.this$1.firstFrameWritten || Http2CodecUtil.isStreamIdValid(this.this$1.stream().id())) {
                           var15 = this.write0(var1);
                           if (var15.isDone()) {
                              this.writeComplete(var15, var2);
                           } else {
                              var13 = new ChannelFutureListener(this, var2) {
                                 final Http2ChannelUnsafe this$2;
                                 final ChannelPromise val$promise;

                                 {
                                    this.this$2 = var1;
                                    this.val$promise = var2;
                                 }

                                 public void operationComplete(ChannelFuture var1) throws Exception {
                                    this.this$2.writeComplete(var1, this.val$promise);
                                 }
                              };
                              var15.addListener(var13);
                           }

                           return;
                        }

                        if (var3 instanceof Http2HeadersFrame) {
                           this.this$1.firstFrameWritten = true;
                           var15 = this.write0(var3);
                           if (var15.isDone()) {
                              this.firstWriteComplete(var15, var2);
                           } else {
                              var13 = new ChannelFutureListener(this, var2) {
                                 final Http2ChannelUnsafe this$2;
                                 final ChannelPromise val$promise;

                                 {
                                    this.this$2 = var1;
                                    this.val$promise = var2;
                                 }

                                 public void operationComplete(ChannelFuture var1) throws Exception {
                                    this.this$2.firstWriteComplete(var1, this.val$promise);
                                 }
                              };
                              var15.addListener(var13);
                           }
                           break label221;
                        }

                        ReferenceCountUtil.release(var3);
                        StringBuilder var4 = new StringBuilder();
                        var4.append("The first frame must be a headers frame. Was: ");
                        var4.append(var3.name());
                        IllegalArgumentException var12 = new IllegalArgumentException(var4.toString());
                        var2.setFailure(var12);
                     } catch (Throwable var10) {
                        Throwable var11 = var10;

                        try {
                           var2.tryFailure(var11);
                           return;
                        } finally {
                           this.writeDoneAndNoFlush = true;
                        }
                     }

                     this.writeDoneAndNoFlush = true;
                     return;
                  }

                  this.writeDoneAndNoFlush = true;
                  return;
               }

               this.writeDoneAndNoFlush = true;
            }
         }
      }

      private final class Http2StreamChannelConfig extends DefaultChannelConfig {
         final DefaultHttp2StreamChannel this$1;

         Http2StreamChannelConfig(DefaultHttp2StreamChannel var1, Channel var2) {
            super(var2);
            this.this$1 = var1;
            this.setRecvByteBufAllocator(new Http2StreamChannelRecvByteBufAllocator());
         }

         public MessageSizeEstimator getMessageSizeEstimator() {
            return Http2MultiplexCodec.FlowControlledFrameSizeEstimator.INSTANCE;
         }

         public int getWriteBufferHighWaterMark() {
            return Math.min(this.this$1.parent().config().getWriteBufferHighWaterMark(), this.this$1.this$0.initialOutboundStreamWindow);
         }

         public int getWriteBufferLowWaterMark() {
            return Math.min(this.this$1.parent().config().getWriteBufferLowWaterMark(), this.this$1.this$0.initialOutboundStreamWindow);
         }

         public WriteBufferWaterMark getWriteBufferWaterMark() {
            int var1 = this.getWriteBufferHighWaterMark();
            return new WriteBufferWaterMark(var1, var1);
         }

         public ChannelConfig setMessageSizeEstimator(MessageSizeEstimator var1) {
            throw new UnsupportedOperationException();
         }

         public ChannelConfig setRecvByteBufAllocator(RecvByteBufAllocator var1) {
            if (var1.newHandle() instanceof RecvByteBufAllocator.ExtendedHandle) {
               super.setRecvByteBufAllocator(var1);
               return this;
            } else {
               StringBuilder var2 = new StringBuilder();
               var2.append("allocator.newHandle() must return an object of type: ");
               var2.append(RecvByteBufAllocator.ExtendedHandle.class);
               throw new IllegalArgumentException(var2.toString());
            }
         }

         @Deprecated
         public ChannelConfig setWriteBufferHighWaterMark(int var1) {
            throw new UnsupportedOperationException();
         }

         @Deprecated
         public ChannelConfig setWriteBufferLowWaterMark(int var1) {
            throw new UnsupportedOperationException();
         }

         public ChannelConfig setWriteBufferWaterMark(WriteBufferWaterMark var1) {
            throw new UnsupportedOperationException();
         }
      }
   }

   private static final class FlowControlledFrameSizeEstimator implements MessageSizeEstimator {
      static final MessageSizeEstimator.Handle HANDLE_INSTANCE = new MessageSizeEstimator.Handle() {
         public int size(Object var1) {
            int var2;
            if (var1 instanceof Http2DataFrame) {
               var2 = (int)Math.min(2147483647L, (long)((Http2DataFrame)var1).initialFlowControlledBytes() + 9L);
            } else {
               var2 = 9;
            }

            return var2;
         }
      };
      static final FlowControlledFrameSizeEstimator INSTANCE = new FlowControlledFrameSizeEstimator();

      public MessageSizeEstimator.Handle newHandle() {
         return HANDLE_INSTANCE;
      }
   }

   static class Http2MultiplexCodecStream extends Http2FrameCodec.DefaultHttp2FrameStream {
      DefaultHttp2StreamChannel channel;
   }

   private static final class Http2StreamChannelRecvByteBufAllocator extends DefaultMaxMessagesRecvByteBufAllocator {
      private Http2StreamChannelRecvByteBufAllocator() {
      }

      // $FF: synthetic method
      Http2StreamChannelRecvByteBufAllocator(Object var1) {
         this();
      }

      public DefaultMaxMessagesRecvByteBufAllocator.MaxMessageHandle newHandle() {
         return new DefaultMaxMessagesRecvByteBufAllocator.MaxMessageHandle(this) {
            final Http2StreamChannelRecvByteBufAllocator this$0;

            {
               this.this$0 = var1;
            }

            public int guess() {
               return 1024;
            }
         };
      }
   }

   private static enum ReadState {
      private static final ReadState[] $VALUES;
      READ_IGNORED_CHANNEL_INACTIVE,
      READ_PROCESSED_BUT_STOP_READING,
      READ_PROCESSED_OK_TO_PROCESS_MORE,
      READ_QUEUED;

      static {
         ReadState var0 = new ReadState("READ_QUEUED", 0);
         READ_QUEUED = var0;
         ReadState var3 = new ReadState("READ_IGNORED_CHANNEL_INACTIVE", 1);
         READ_IGNORED_CHANNEL_INACTIVE = var3;
         ReadState var1 = new ReadState("READ_PROCESSED_BUT_STOP_READING", 2);
         READ_PROCESSED_BUT_STOP_READING = var1;
         ReadState var2 = new ReadState("READ_PROCESSED_OK_TO_PROCESS_MORE", 3);
         READ_PROCESSED_OK_TO_PROCESS_MORE = var2;
         $VALUES = new ReadState[]{var0, var3, var1, var2};
      }
   }
}
