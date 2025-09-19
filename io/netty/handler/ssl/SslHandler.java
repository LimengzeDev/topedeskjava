package io.netty.handler.ssl;

import io.netty.buffer.ByteBuf;
import io.netty.buffer.ByteBufAllocator;
import io.netty.buffer.ByteBufUtil;
import io.netty.buffer.CompositeByteBuf;
import io.netty.buffer.Unpooled;
import io.netty.channel.AbstractCoalescingBufferQueue;
import io.netty.channel.Channel;
import io.netty.channel.ChannelException;
import io.netty.channel.ChannelFuture;
import io.netty.channel.ChannelFutureListener;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelOutboundHandler;
import io.netty.channel.ChannelPromise;
import io.netty.channel.ChannelPromiseNotifier;
import io.netty.handler.codec.ByteToMessageDecoder;
import io.netty.handler.codec.UnsupportedMessageTypeException;
import io.netty.util.ReferenceCountUtil;
import io.netty.util.ReferenceCounted;
import io.netty.util.concurrent.DefaultPromise;
import io.netty.util.concurrent.EventExecutor;
import io.netty.util.concurrent.Future;
import io.netty.util.concurrent.FutureListener;
import io.netty.util.concurrent.ImmediateExecutor;
import io.netty.util.concurrent.Promise;
import io.netty.util.internal.PlatformDependent;
import io.netty.util.internal.ThrowableUtil;
import io.netty.util.internal.logging.InternalLogger;
import io.netty.util.internal.logging.InternalLoggerFactory;
import java.io.IOException;
import java.net.SocketAddress;
import java.nio.ByteBuffer;
import java.nio.channels.ClosedChannelException;
import java.nio.channels.DatagramChannel;
import java.nio.channels.SocketChannel;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;
import javax.net.ssl.SSLEngine;
import javax.net.ssl.SSLEngineResult;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLEngineResult.HandshakeStatus;
import javax.net.ssl.SSLEngineResult.Status;

public class SslHandler extends ByteToMessageDecoder implements ChannelOutboundHandler {
   static final boolean $assertionsDisabled = false;
   private static final ClosedChannelException CHANNEL_CLOSED;
   private static final SSLException HANDSHAKE_TIMED_OUT;
   private static final Pattern IGNORABLE_CLASS_IN_STACK;
   private static final Pattern IGNORABLE_ERROR_MESSAGE;
   private static final int MAX_PLAINTEXT_LENGTH = 16384;
   private static final SSLException SSLENGINE_CLOSED;
   private static final InternalLogger logger;
   private boolean closeNotify;
   private volatile long closeNotifyFlushTimeoutMillis;
   private volatile long closeNotifyReadTimeoutMillis;
   private volatile ChannelHandlerContext ctx;
   private final Executor delegatedTaskExecutor;
   private final SSLEngine engine;
   private final SslEngineType engineType;
   private boolean firedChannelRead;
   private boolean flushedBeforeHandshake;
   private Promise<Channel> handshakePromise;
   private boolean handshakeStarted;
   private volatile long handshakeTimeoutMillis;
   private final boolean jdkCompatibilityMode;
   private boolean needsFlush;
   private boolean outboundClosed;
   private int packetLength;
   private SslHandlerCoalescingBufferQueue pendingUnencryptedWrites;
   private boolean readDuringHandshake;
   private boolean sentFirstMessage;
   private final ByteBuffer[] singleBuffer;
   private final LazyChannelPromise sslClosePromise;
   private final boolean startTls;
   volatile int wrapDataSize;

   static {
      Class var0 = SslHandler.class;
      logger = InternalLoggerFactory.getInstance(var0);
      IGNORABLE_CLASS_IN_STACK = Pattern.compile("^.*(?:Socket|Datagram|Sctp|Udt)Channel.*$");
      IGNORABLE_ERROR_MESSAGE = Pattern.compile("^.*(?:connection.*(?:reset|closed|abort|broken)|broken.*pipe).*$", 2);
      SSLENGINE_CLOSED = (SSLException)ThrowableUtil.unknownStackTrace(new SSLException("SSLEngine closed already"), var0, "wrap(...)");
      HANDSHAKE_TIMED_OUT = (SSLException)ThrowableUtil.unknownStackTrace(new SSLException("handshake timed out"), var0, "handshake(...)");
      CHANNEL_CLOSED = (ClosedChannelException)ThrowableUtil.unknownStackTrace(new ClosedChannelException(), var0, "channelInactive(...)");
   }

   public SslHandler(SSLEngine var1) {
      this(var1, false);
   }

   @Deprecated
   public SslHandler(SSLEngine var1, Executor var2) {
      this(var1, false, var2);
   }

   public SslHandler(SSLEngine var1, boolean var2) {
      this(var1, var2, ImmediateExecutor.INSTANCE);
   }

   @Deprecated
   public SslHandler(SSLEngine var1, boolean var2, Executor var3) {
      this.singleBuffer = new ByteBuffer[1];
      this.handshakePromise = new LazyChannelPromise(this);
      this.sslClosePromise = new LazyChannelPromise(this);
      this.handshakeTimeoutMillis = 10000L;
      this.closeNotifyFlushTimeoutMillis = 3000L;
      this.wrapDataSize = 16384;
      Objects.requireNonNull(var1, "engine");
      Objects.requireNonNull(var3, "delegatedTaskExecutor");
      this.engine = var1;
      SslEngineType var4 = SslHandler.SslEngineType.forEngine(var1);
      this.engineType = var4;
      this.delegatedTaskExecutor = var3;
      this.startTls = var2;
      this.jdkCompatibilityMode = var4.jdkCompatibilityMode(var1);
      this.setCumulator(var4.cumulator);
   }

   private static void addCloseListener(ChannelFuture var0, ChannelPromise var1) {
      var0.addListener(new ChannelPromiseNotifier(false, new ChannelPromise[]{var1}));
   }

   private ByteBuf allocate(ChannelHandlerContext var1, int var2) {
      ByteBufAllocator var3 = var1.alloc();
      return this.engineType.wantsDirectBuffer ? var3.directBuffer(var2) : var3.buffer(var2);
   }

   private ByteBuf allocateOutNetBuf(ChannelHandlerContext var1, int var2, int var3) {
      return this.allocate(var1, this.engineType.calculateWrapBufferCapacity(this, var2, var3));
   }

   private void applyHandshakeTimeout(Promise<Channel> var1) {
      Promise var4 = var1;
      if (var1 == null) {
         var4 = this.handshakePromise;
      }

      long var2 = this.handshakeTimeoutMillis;
      if (var2 > 0L && !var4.isDone()) {
         var4.addListener(new FutureListener<Channel>(this, this.ctx.executor().schedule(new Runnable(this, var4) {
            final SslHandler this$0;
            final Promise val$promise;

            {
               this.this$0 = var1;
               this.val$promise = var2;
            }

            public void run() {
               if (!this.val$promise.isDone()) {
                  try {
                     if (this.this$0.handshakePromise.tryFailure(SslHandler.HANDSHAKE_TIMED_OUT)) {
                        SslUtils.handleHandshakeFailure(this.this$0.ctx, SslHandler.HANDSHAKE_TIMED_OUT, true);
                     }
                  } finally {
                     this.this$0.releaseAndFailAll(SslHandler.HANDSHAKE_TIMED_OUT);
                  }

               }
            }
         }, var2, TimeUnit.MILLISECONDS)) {
            final SslHandler this$0;
            final ScheduledFuture val$timeoutFuture;

            {
               this.this$0 = var1;
               this.val$timeoutFuture = var2;
            }

            public void operationComplete(Future<Channel> var1) throws Exception {
               this.val$timeoutFuture.cancel(false);
            }
         });
      }

   }

   private static boolean attemptCopyToCumulation(ByteBuf var0, ByteBuf var1, int var2) {
      int var3 = var1.readableBytes();
      int var4 = var0.capacity();
      if (var2 - var0.readableBytes() < var3 || (!var0.isWritable(var3) || var4 < var2) && (var4 >= var2 || !ByteBufUtil.ensureWritableSuccess(var0.ensureWritable(var3, false)))) {
         return false;
      } else {
         var0.writeBytes(var1);
         var1.release();
         return true;
      }
   }

   private void closeOutboundAndChannel(ChannelHandlerContext var1, ChannelPromise var2, boolean var3) throws Exception {
      this.outboundClosed = true;
      this.engine.closeOutbound();
      if (!var1.channel().isActive()) {
         if (var3) {
            var1.disconnect(var2);
         } else {
            var1.close(var2);
         }

      } else {
         ChannelPromise var4 = var1.newPromise();

         try {
            this.flush(var1, var4);
         } finally {
            if (!this.closeNotify) {
               this.closeNotify = true;
               this.safeClose(var1, var4, var1.newPromise().addListener(new ChannelPromiseNotifier(false, new ChannelPromise[]{var2})));
            } else {
               this.sslClosePromise.addListener(new FutureListener<Channel>(this, var2) {
                  final SslHandler this$0;
                  final ChannelPromise val$promise;

                  {
                     this.this$0 = var1;
                     this.val$promise = var2;
                  }

                  public void operationComplete(Future<Channel> var1) {
                     this.val$promise.setSuccess();
                  }
               });
            }

         }

      }
   }

   private void decodeJdkCompatible(ChannelHandlerContext var1, ByteBuf var2) throws NotSslRecordException {
      int var4 = this.packetLength;
      int var3;
      if (var4 > 0) {
         var3 = var4;
         if (var2.readableBytes() < var4) {
            return;
         }
      } else {
         var4 = var2.readableBytes();
         if (var4 < 5) {
            return;
         }

         var3 = SslUtils.getEncryptedPacketLength(var2, var2.readerIndex());
         if (var3 == -2) {
            StringBuilder var5 = new StringBuilder();
            var5.append("not an SSL/TLS record: ");
            var5.append(ByteBufUtil.hexDump(var2));
            NotSslRecordException var8 = new NotSslRecordException(var5.toString());
            var2.skipBytes(var2.readableBytes());
            this.setHandshakeFailure(var1, var8);
            throw var8;
         }

         if (var3 > var4) {
            this.packetLength = var3;
            return;
         }
      }

      this.packetLength = 0;

      try {
         var2.skipBytes(this.unwrap(var1, var2, var2.readerIndex(), var3));
      } catch (Throwable var7) {
         this.handleUnwrapThrowable(var1, var7);
         return;
      }

   }

   private void decodeNonJdkCompatible(ChannelHandlerContext var1, ByteBuf var2) {
      try {
         var2.skipBytes(this.unwrap(var1, var2, var2.readerIndex(), var2.readableBytes()));
      } catch (Throwable var4) {
         this.handleUnwrapThrowable(var1, var4);
         return;
      }

   }

   private void finishWrap(ChannelHandlerContext var1, ByteBuf var2, ChannelPromise var3, boolean var4, boolean var5) {
      ByteBuf var6;
      if (var2 == null) {
         var6 = Unpooled.EMPTY_BUFFER;
      } else {
         var6 = var2;
         if (!var2.isReadable()) {
            var2.release();
            var6 = Unpooled.EMPTY_BUFFER;
         }
      }

      if (var3 != null) {
         var1.write(var6, var3);
      } else {
         var1.write(var6);
      }

      if (var4) {
         this.needsFlush = true;
      }

      if (var5) {
         this.readIfNeeded(var1);
      }

   }

   private void flush(ChannelHandlerContext var1, ChannelPromise var2) throws Exception {
      SslHandlerCoalescingBufferQueue var3 = this.pendingUnencryptedWrites;
      if (var3 != null) {
         var3.add(Unpooled.EMPTY_BUFFER, var2);
      } else {
         var2.setFailure(newPendingWritesNullException());
      }

      this.flush(var1);
   }

   private void flushIfNeeded(ChannelHandlerContext var1) {
      if (this.needsFlush) {
         this.forceFlush(var1);
      }

   }

   private void forceFlush(ChannelHandlerContext var1) {
      this.needsFlush = false;
      var1.flush();
   }

   private void handleUnwrapThrowable(ChannelHandlerContext var1, Throwable var2) {
      try {
         if (this.handshakePromise.tryFailure(var2)) {
            SslHandshakeCompletionEvent var3 = new SslHandshakeCompletionEvent(var2);
            var1.fireUserEventTriggered(var3);
         }

         this.wrapAndFlush(var1);
      } catch (SSLException var6) {
         logger.debug("SSLException during trying to call SSLEngine.wrap(...) because of an previous SSLException, ignoring...", (Throwable)var6);
      } finally {
         this.setHandshakeFailure(var1, var2, true, false, true);
      }

      PlatformDependent.throwException(var2);
   }

   private void handshake(Promise<Channel> var1) {
      if (var1 != null) {
         Promise var2 = this.handshakePromise;
         if (!var2.isDone()) {
            var2.addListener(new FutureListener<Channel>(this, var1) {
               final SslHandler this$0;
               final Promise val$newHandshakePromise;

               {
                  this.this$0 = var1;
                  this.val$newHandshakePromise = var2;
               }

               public void operationComplete(Future<Channel> var1) throws Exception {
                  if (var1.isSuccess()) {
                     this.val$newHandshakePromise.setSuccess(var1.getNow());
                  } else {
                     this.val$newHandshakePromise.setFailure(var1.cause());
                  }

               }
            });
            return;
         }

         this.handshakePromise = var1;
      } else {
         if (this.engine.getHandshakeStatus() != HandshakeStatus.NOT_HANDSHAKING) {
            return;
         }

         var1 = this.handshakePromise;
      }

      ChannelHandlerContext var10 = this.ctx;

      try {
         this.engine.beginHandshake();
         this.wrapNonAppData(var10, false);
      } catch (Throwable var9) {
         Throwable var3 = var9;

         label79:
         try {
            this.setHandshakeFailure(var10, var3);
            break label79;
         } finally {
            this.forceFlush(var10);
         }
      }

      this.applyHandshakeTimeout(var1);
   }

   private boolean ignoreException(Throwable var1) {
      if (!(var1 instanceof SSLException) && var1 instanceof IOException && this.sslClosePromise.isDone()) {
         String var5 = var1.getMessage();
         if (var5 != null && IGNORABLE_ERROR_MESSAGE.matcher(var5).matches()) {
            return true;
         }

         StackTraceElement[] var9 = var1.getStackTrace();
         int var3 = var9.length;

         for(int var2 = 0; var2 < var3; ++var2) {
            StackTraceElement var6 = var9[var2];
            var5 = var6.getClassName();
            String var10 = var6.getMethodName();
            if (!var5.startsWith("io.netty.") && "read".equals(var10)) {
               if (IGNORABLE_CLASS_IN_STACK.matcher(var5).matches()) {
                  return true;
               }

               boolean var4;
               try {
                  Class var11 = PlatformDependent.getClassLoader(this.getClass()).loadClass(var5);
                  if (SocketChannel.class.isAssignableFrom(var11) || DatagramChannel.class.isAssignableFrom(var11)) {
                     return true;
                  }

                  if (PlatformDependent.javaVersion() < 7) {
                     continue;
                  }

                  var4 = "com.sun.nio.sctp.SctpChannel".equals(var11.getSuperclass().getName());
               } catch (Throwable var8) {
                  logger.debug("Unexpected exception while loading class {} classname {}", this.getClass(), var5, var8);
                  continue;
               }

               if (var4) {
                  return true;
               }
            }
         }
      }

      return false;
   }

   public static boolean isEncrypted(ByteBuf var0) {
      if (var0.readableBytes() >= 5) {
         boolean var1;
         if (SslUtils.getEncryptedPacketLength(var0, var0.readerIndex()) != -2) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      } else {
         throw new IllegalArgumentException("buffer must have at least 5 readable bytes");
      }
   }

   private static IllegalStateException newPendingWritesNullException() {
      return new IllegalStateException("pendingUnencryptedWrites is null, handlerRemoved0 called?");
   }

   private void notifyClosePromise(Throwable var1) {
      if (var1 == null) {
         if (this.sslClosePromise.trySuccess(this.ctx.channel())) {
            this.ctx.fireUserEventTriggered(SslCloseCompletionEvent.SUCCESS);
         }
      } else if (this.sslClosePromise.tryFailure(var1)) {
         this.ctx.fireUserEventTriggered(new SslCloseCompletionEvent(var1));
      }

   }

   private void readIfNeeded(ChannelHandlerContext var1) {
      if (!var1.channel().config().isAutoRead() && (!this.firedChannelRead || !this.handshakePromise.isDone())) {
         var1.read();
      }

   }

   private void releaseAndFailAll(Throwable var1) {
      SslHandlerCoalescingBufferQueue var2 = this.pendingUnencryptedWrites;
      if (var2 != null) {
         var2.releaseAndFailAll(this.ctx, var1);
      }

   }

   private void runDelegatedTasks() {
      if (this.delegatedTaskExecutor == ImmediateExecutor.INSTANCE) {
         while(true) {
            Runnable var5 = this.engine.getDelegatedTask();
            if (var5 == null) {
               break;
            }

            var5.run();
         }
      } else {
         ArrayList var2 = new ArrayList(2);

         while(true) {
            Runnable var3 = this.engine.getDelegatedTask();
            if (var3 == null) {
               if (var2.isEmpty()) {
                  return;
               }

               CountDownLatch var6 = new CountDownLatch(1);
               this.delegatedTaskExecutor.execute(new Runnable(this, var2, var6) {
                  final SslHandler this$0;
                  final CountDownLatch val$latch;
                  final List val$tasks;

                  {
                     this.this$0 = var1;
                     this.val$tasks = var2;
                     this.val$latch = var3;
                  }

                  public void run() {
                     // $FF: Couldn't be decompiled
                  }
               });
               boolean var1 = false;

               while(var6.getCount() != 0L) {
                  try {
                     var6.await();
                  } catch (InterruptedException var4) {
                     var1 = true;
                  }
               }

               if (var1) {
                  Thread.currentThread().interrupt();
               }
               break;
            }

            var2.add(var3);
         }
      }

   }

   private void safeClose(ChannelHandlerContext var1, ChannelFuture var2, ChannelPromise var3) {
      if (!var1.channel().isActive()) {
         var1.close(var3);
      } else {
         boolean var6 = var2.isDone();
         Object var8 = null;
         io.netty.util.concurrent.ScheduledFuture var7 = (io.netty.util.concurrent.ScheduledFuture)var8;
         if (!var6) {
            long var4 = this.closeNotifyFlushTimeoutMillis;
            var7 = (io.netty.util.concurrent.ScheduledFuture)var8;
            if (var4 > 0L) {
               var7 = var1.executor().schedule(new Runnable(this, var2, var1, var3) {
                  final SslHandler this$0;
                  final ChannelHandlerContext val$ctx;
                  final ChannelFuture val$flushFuture;
                  final ChannelPromise val$promise;

                  {
                     this.this$0 = var1;
                     this.val$flushFuture = var2;
                     this.val$ctx = var3;
                     this.val$promise = var4;
                  }

                  public void run() {
                     if (!this.val$flushFuture.isDone()) {
                        SslHandler.logger.warn("{} Last write attempt timed out; force-closing the connection.", (Object)this.val$ctx.channel());
                        ChannelHandlerContext var1 = this.val$ctx;
                        SslHandler.addCloseListener(var1.close(var1.newPromise()), this.val$promise);
                     }

                  }
               }, var4, TimeUnit.MILLISECONDS);
            }
         }

         var2.addListener(new ChannelFutureListener(this, var7, var1, var3) {
            final SslHandler this$0;
            final ChannelHandlerContext val$ctx;
            final ChannelPromise val$promise;
            final ScheduledFuture val$timeoutFuture;

            {
               this.this$0 = var1;
               this.val$timeoutFuture = var2;
               this.val$ctx = var3;
               this.val$promise = var4;
            }

            public void operationComplete(ChannelFuture var1) throws Exception {
               ScheduledFuture var4 = this.val$timeoutFuture;
               if (var4 != null) {
                  var4.cancel(false);
               }

               long var2 = this.this$0.closeNotifyReadTimeoutMillis;
               if (var2 <= 0L) {
                  ChannelHandlerContext var5 = this.val$ctx;
                  SslHandler.addCloseListener(var5.close(var5.newPromise()), this.val$promise);
               } else {
                  io.netty.util.concurrent.ScheduledFuture var6;
                  if (!this.this$0.sslClosePromise.isDone()) {
                     var6 = this.val$ctx.executor().schedule(new Runnable(this, var2) {
                        final <undefinedtype> this$1;
                        final long val$closeNotifyReadTimeout;

                        {
                           this.this$1 = var1;
                           this.val$closeNotifyReadTimeout = var2;
                        }

                        public void run() {
                           if (!this.this$1.this$0.sslClosePromise.isDone()) {
                              SslHandler.logger.debug("{} did not receive close_notify in {}ms; force-closing the connection.", this.this$1.val$ctx.channel(), this.val$closeNotifyReadTimeout);
                              SslHandler.addCloseListener(this.this$1.val$ctx.close(this.this$1.val$ctx.newPromise()), this.this$1.val$promise);
                           }

                        }
                     }, var2, TimeUnit.MILLISECONDS);
                  } else {
                     var6 = null;
                  }

                  this.this$0.sslClosePromise.addListener(new FutureListener<Channel>(this, var6) {
                     final <undefinedtype> this$1;
                     final ScheduledFuture val$closeNotifyReadTimeoutFuture;

                     {
                        this.this$1 = var1;
                        this.val$closeNotifyReadTimeoutFuture = var2;
                     }

                     public void operationComplete(Future<Channel> var1) throws Exception {
                        ScheduledFuture var2 = this.val$closeNotifyReadTimeoutFuture;
                        if (var2 != null) {
                           var2.cancel(false);
                        }

                        SslHandler.addCloseListener(this.this$1.val$ctx.close(this.this$1.val$ctx.newPromise()), this.this$1.val$promise);
                     }
                  });
               }

            }
         });
      }
   }

   private void setHandshakeFailure(ChannelHandlerContext var1, Throwable var2) {
      this.setHandshakeFailure(var1, var2, true, true, false);
   }

   private void setHandshakeFailure(ChannelHandlerContext param1, Throwable param2, boolean param3, boolean param4, boolean param5) {
      // $FF: Couldn't be decompiled
   }

   private void setHandshakeSuccess() {
      this.handshakePromise.trySuccess(this.ctx.channel());
      InternalLogger var1 = logger;
      if (var1.isDebugEnabled()) {
         var1.debug("{} HANDSHAKEN: {}", this.ctx.channel(), this.engine.getSession().getCipherSuite());
      }

      this.ctx.fireUserEventTriggered(SslHandshakeCompletionEvent.SUCCESS);
      if (this.readDuringHandshake && !this.ctx.channel().config().isAutoRead()) {
         this.readDuringHandshake = false;
         this.ctx.read();
      }

   }

   private boolean setHandshakeSuccessIfStillHandshaking() {
      if (!this.handshakePromise.isDone()) {
         this.setHandshakeSuccess();
         return true;
      } else {
         return false;
      }
   }

   private void startHandshakeProcessing() {
      this.handshakeStarted = true;
      if (this.engine.getUseClientMode()) {
         this.handshake((Promise)null);
      } else {
         this.applyHandshakeTimeout((Promise)null);
      }

   }

   private static ByteBuffer toByteBuffer(ByteBuf var0, int var1, int var2) {
      ByteBuffer var3;
      if (var0.nioBufferCount() == 1) {
         var3 = var0.internalNioBuffer(var1, var2);
      } else {
         var3 = var0.nioBuffer(var1, var2);
      }

      return var3;
   }

   private int unwrap(ChannelHandlerContext var1, ByteBuf var2, int var3, int var4) throws SSLException {
      ByteBuf var12 = this.allocate(var1, var4);
      int var9 = var3;
      int var8 = var4;
      int var5 = -1;
      boolean var398 = false;
      boolean var7 = false;

      Throwable var397;
      label4204:
      while(true) {
         while(true) {
            label4200: {
               Throwable var10000;
               label4208: {
                  boolean var400;
                  boolean var10001;
                  label4198: {
                     while(true) {
                        int var10;
                        int var11;
                        SSLEngineResult.HandshakeStatus var13;
                        SSLEngineResult.Status var14;
                        try {
                           if (var1.isRemoved()) {
                              break;
                           }

                           SSLEngineResult var15 = this.engineType.unwrap(this, var2, var9, var8, var12);
                           var14 = var15.getStatus();
                           var13 = var15.getHandshakeStatus();
                           var10 = var15.bytesProduced();
                           var11 = var15.bytesConsumed();
                        } catch (Throwable var395) {
                           var10000 = var395;
                           var10001 = false;
                           break label4208;
                        }

                        var9 += var11;
                        var8 -= var11;

                        int var6;
                        try {
                           var6 = null.$SwitchMap$javax$net$ssl$SSLEngineResult$Status[var14.ordinal()];
                        } catch (Throwable var390) {
                           var10000 = var390;
                           var10001 = false;
                           break label4208;
                        }

                        StringBuilder var396;
                        if (var6 == 1) {
                           try {
                              var10 = var12.readableBytes();
                              var11 = this.engine.getSession().getApplicationBufferSize() - var10;
                           } catch (Throwable var385) {
                              var10000 = var385;
                              var10001 = false;
                              break label4208;
                           }

                           label4211: {
                              if (var10 > 0) {
                                 try {
                                    this.firedChannelRead = true;
                                    var1.fireChannelRead(var12);
                                 } catch (Throwable var383) {
                                    var10000 = var383;
                                    var10001 = false;
                                    break label4208;
                                 }

                                 var6 = var11;
                                 if (var11 <= 0) {
                                    try {
                                       var6 = this.engine.getSession().getApplicationBufferSize();
                                    } catch (Throwable var384) {
                                       var10000 = var384;
                                       var10001 = false;
                                       break label4211;
                                    }
                                 }
                              } else {
                                 try {
                                    var12.release();
                                 } catch (Throwable var382) {
                                    var10000 = var382;
                                    var10001 = false;
                                    break label4208;
                                 }

                                 var6 = var11;
                              }

                              if (var10 == 0 && var5 == 0) {
                                 label4106:
                                 try {
                                    var396 = new StringBuilder();
                                    var396.append("Two consecutive overflows but no content was consumed. ");
                                    var396.append("SSLSession");
                                    var396.append(" getApplicationBufferSize: ");
                                    var396.append(this.engine.getSession().getApplicationBufferSize());
                                    var396.append(" maybe too small.");
                                    IllegalStateException var401 = new IllegalStateException(var396.toString());
                                    throw var401;
                                 } catch (Throwable var378) {
                                    var10000 = var378;
                                    var10001 = false;
                                    break label4106;
                                 }
                              } else {
                                 label4215: {
                                    try {
                                       var12 = this.allocate(var1, this.engineType.calculatePendingData(this, var6));
                                    } catch (Throwable var379) {
                                       var10000 = var379;
                                       var10001 = false;
                                       break label4215;
                                    }

                                    var5 = var10;
                                    continue;
                                 }
                              }
                           }

                           var397 = var10000;
                           var12 = null;
                           break label4204;
                        } else {
                           if (var6 == 2) {
                              var7 = true;
                           }

                           try {
                              var5 = null.$SwitchMap$javax$net$ssl$SSLEngineResult$HandshakeStatus[var13.ordinal()];
                           } catch (Throwable var389) {
                              var10000 = var389;
                              var10001 = false;
                              break label4208;
                           }

                           boolean var399;
                           if (var5 != 1) {
                              if (var5 != 2) {
                                 if (var5 != 3) {
                                    if (var5 != 4) {
                                       if (var5 != 5) {
                                          try {
                                             var396 = new StringBuilder();
                                             var396.append("unknown handshake status: ");
                                             var396.append(var13);
                                             IllegalStateException var402 = new IllegalStateException(var396.toString());
                                             throw var402;
                                          } catch (Throwable var377) {
                                             var10000 = var377;
                                             var10001 = false;
                                             break label4208;
                                          }
                                       }

                                       var399 = var398;
                                    } else {
                                       label4212: {
                                          var399 = var398;

                                          try {
                                             if (!this.wrapNonAppData(var1, true)) {
                                                break label4212;
                                             }
                                          } catch (Throwable var394) {
                                             var10000 = var394;
                                             var10001 = false;
                                             break label4208;
                                          }

                                          var399 = var398;
                                          if (var8 == 0) {
                                             var5 = var8;
                                             var400 = var7;
                                             break label4198;
                                          }
                                       }
                                    }
                                 } else {
                                    try {
                                       if (this.setHandshakeSuccessIfStillHandshaking()) {
                                          break label4200;
                                       }
                                    } catch (Throwable var388) {
                                       var10000 = var388;
                                       var10001 = false;
                                       break label4208;
                                    }

                                    label4174: {
                                       try {
                                          if (!this.flushedBeforeHandshake) {
                                             break label4174;
                                          }

                                          this.flushedBeforeHandshake = false;
                                       } catch (Throwable var393) {
                                          var10000 = var393;
                                          var10001 = false;
                                          break label4208;
                                       }

                                       var398 = true;
                                    }

                                    var399 = var398;
                                    if (var8 == 0) {
                                       var5 = var8;
                                       var400 = var7;
                                       break label4198;
                                    }
                                 }
                              } else {
                                 try {
                                    this.setHandshakeSuccess();
                                 } catch (Throwable var387) {
                                    var10000 = var387;
                                    var10001 = false;
                                    break label4208;
                                 }

                                 var399 = true;
                              }
                           } else {
                              try {
                                 this.runDelegatedTasks();
                              } catch (Throwable var386) {
                                 var10000 = var386;
                                 var10001 = false;
                                 break label4208;
                              }

                              var399 = var398;
                           }

                           label4214: {
                              try {
                                 if (var14 == Status.BUFFER_UNDERFLOW) {
                                    break label4214;
                                 }
                              } catch (Throwable var392) {
                                 var10000 = var392;
                                 var10001 = false;
                                 break label4208;
                              }

                              if (var11 != 0 || var10 != 0) {
                                 var5 = -1;
                                 var398 = var399;
                                 continue;
                              }
                           }

                           var5 = var8;
                           var398 = var399;
                           var400 = var7;

                           try {
                              if (var13 != HandshakeStatus.NEED_UNWRAP) {
                                 break label4198;
                              }

                              this.readIfNeeded(var1);
                           } catch (Throwable var391) {
                              var10000 = var391;
                              var10001 = false;
                              break label4208;
                           }

                           var5 = var8;
                           var398 = var399;
                           var400 = var7;
                           break label4198;
                        }
                     }

                     var400 = var7;
                     var5 = var8;
                  }

                  if (var398) {
                     try {
                        this.wrap(var1, true);
                     } catch (Throwable var381) {
                        var10000 = var381;
                        var10001 = false;
                        break label4208;
                     }
                  }

                  if (var400) {
                     try {
                        this.notifyClosePromise((Throwable)null);
                     } catch (Throwable var380) {
                        var10000 = var380;
                        var10001 = false;
                        break label4208;
                     }
                  }

                  if (var12 != null) {
                     if (var12.isReadable()) {
                        this.firedChannelRead = true;
                        var1.fireChannelRead(var12);
                     } else {
                        var12.release();
                     }
                  }

                  return var4 - var5;
               }

               var397 = var10000;
               break label4204;
            }

            var5 = -1;
            var398 = true;
         }
      }

      if (var12 != null) {
         if (var12.isReadable()) {
            this.firedChannelRead = true;
            var1.fireChannelRead(var12);
         } else {
            var12.release();
         }
      }

      throw var397;
   }

   private void unwrapNonAppData(ChannelHandlerContext var1) throws SSLException {
      this.unwrap(var1, Unpooled.EMPTY_BUFFER, 0, 0);
   }

   private SSLEngineResult wrap(ByteBufAllocator var1, SSLEngine var2, ByteBuf var3, ByteBuf var4) throws SSLException {
      Throwable var167;
      ByteBuf var168;
      label1517: {
         Throwable var10000;
         label1516: {
            int var5;
            ByteBuf var7;
            ByteBuffer[] var8;
            boolean var10001;
            label1515: {
               label1522: {
                  int var6;
                  label1525: {
                     label1511:
                     try {
                        var5 = var3.readerIndex();
                        var6 = var3.readableBytes();
                        if (!var3.isDirect() && this.engineType.wantsDirectBuffer) {
                           break label1511;
                        }
                        break label1525;
                     } catch (Throwable var165) {
                        var10000 = var165;
                        var10001 = false;
                        break label1522;
                     }

                     try {
                        var7 = var1.directBuffer(var6);
                     } catch (Throwable var162) {
                        var10000 = var162;
                        var10001 = false;
                        break label1522;
                     }

                     var168 = var7;

                     try {
                        var7.writeBytes(var3, var5, var6);
                     } catch (Throwable var161) {
                        var10000 = var161;
                        var10001 = false;
                        break label1516;
                     }

                     var168 = var7;

                     try {
                        var8 = this.singleBuffer;
                     } catch (Throwable var160) {
                        var10000 = var160;
                        var10001 = false;
                        break label1516;
                     }

                     var168 = var7;

                     try {
                        var8[0] = var7.internalNioBuffer(var7.readerIndex(), var6);
                        break label1515;
                     } catch (Throwable var159) {
                        var10000 = var159;
                        var10001 = false;
                        break label1516;
                     }
                  }

                  ByteBuffer[] var166;
                  label1503: {
                     try {
                        if (!(var3 instanceof CompositeByteBuf) && var3.nioBufferCount() == 1) {
                           var166 = this.singleBuffer;
                           var166[0] = var3.internalNioBuffer(var5, var6);
                           break label1503;
                        }
                     } catch (Throwable var164) {
                        var10000 = var164;
                        var10001 = false;
                        break label1522;
                     }

                     try {
                        var166 = var3.nioBuffers();
                     } catch (Throwable var163) {
                        var10000 = var163;
                        var10001 = false;
                        break label1522;
                     }
                  }

                  var7 = null;
                  var8 = var166;
                  break label1515;
               }

               var167 = var10000;
               var168 = null;
               break label1517;
            }

            while(true) {
               var168 = var7;

               SSLEngineResult var9;
               try {
                  var9 = var2.wrap(var8, var4.nioBuffer(var4.writerIndex(), var4.writableBytes()));
               } catch (Throwable var158) {
                  var10000 = var158;
                  var10001 = false;
                  break;
               }

               var168 = var7;

               try {
                  var3.skipBytes(var9.bytesConsumed());
               } catch (Throwable var157) {
                  var10000 = var157;
                  var10001 = false;
                  break;
               }

               var168 = var7;

               try {
                  var4.writerIndex(var4.writerIndex() + var9.bytesProduced());
               } catch (Throwable var156) {
                  var10000 = var156;
                  var10001 = false;
                  break;
               }

               var168 = var7;

               try {
                  var5 = null.$SwitchMap$javax$net$ssl$SSLEngineResult$Status[var9.getStatus().ordinal()];
               } catch (Throwable var155) {
                  var10000 = var155;
                  var10001 = false;
                  break;
               }

               if (var5 != 1) {
                  this.singleBuffer[0] = null;
                  if (var7 != null) {
                     var7.release();
                  }

                  return var9;
               }

               var168 = var7;

               try {
                  var4.ensureWritable(var2.getSession().getPacketBufferSize());
               } catch (Throwable var154) {
                  var10000 = var154;
                  var10001 = false;
                  break;
               }
            }
         }

         var167 = var10000;
      }

      this.singleBuffer[0] = null;
      if (var168 != null) {
         var168.release();
      }

      throw var167;
   }

   private void wrap(ChannelHandlerContext param1, boolean param2) throws SSLException {
      // $FF: Couldn't be decompiled
   }

   private void wrapAndFlush(ChannelHandlerContext var1) throws SSLException {
      if (this.pendingUnencryptedWrites.isEmpty()) {
         this.pendingUnencryptedWrites.add(Unpooled.EMPTY_BUFFER, var1.newPromise());
      }

      if (!this.handshakePromise.isDone()) {
         this.flushedBeforeHandshake = true;
      }

      try {
         this.wrap(var1, false);
      } finally {
         this.forceFlush(var1);
      }

   }

   private boolean wrapNonAppData(ChannelHandlerContext var1, boolean var2) throws SSLException {
      ByteBufAllocator var8 = var1.alloc();
      ByteBuf var5 = null;

      while(true) {
         ByteBuf var4 = var5;
         ByteBuf var7 = var5;

         Throwable var10000;
         label5412: {
            label5413: {
               boolean var10001;
               try {
                  if (var1.isRemoved()) {
                     break label5413;
                  }
               } catch (Throwable var561) {
                  var10000 = var561;
                  var10001 = false;
                  break label5412;
               }

               ByteBuf var6 = var5;
               if (var5 == null) {
                  var7 = var5;

                  try {
                     var6 = this.allocateOutNetBuf(var1, 2048, 1);
                  } catch (Throwable var558) {
                     var10000 = var558;
                     var10001 = false;
                     break label5412;
                  }
               }

               var7 = var6;

               SSLEngineResult var9;
               try {
                  var9 = this.wrap(var8, this.engine, Unpooled.EMPTY_BUFFER, var6);
               } catch (Throwable var557) {
                  var10000 = var557;
                  var10001 = false;
                  break label5412;
               }

               var4 = var6;
               var7 = var6;

               label5414: {
                  try {
                     if (var9.bytesProduced() <= 0) {
                        break label5414;
                     }
                  } catch (Throwable var560) {
                     var10000 = var560;
                     var10001 = false;
                     break label5412;
                  }

                  var7 = var6;

                  try {
                     var1.write(var6);
                  } catch (Throwable var556) {
                     var10000 = var556;
                     var10001 = false;
                     break label5412;
                  }

                  if (var2) {
                     var7 = var6;

                     try {
                        this.needsFlush = true;
                     } catch (Throwable var555) {
                        var10000 = var555;
                        var10001 = false;
                        break label5412;
                     }
                  }

                  var4 = null;
               }

               var7 = var4;

               int var3;
               try {
                  var3 = null.$SwitchMap$javax$net$ssl$SSLEngineResult$HandshakeStatus[var9.getHandshakeStatus().ordinal()];
               } catch (Throwable var554) {
                  var10000 = var554;
                  var10001 = false;
                  break label5412;
               }

               if (var3 != 1) {
                  if (var3 == 2) {
                     var7 = var4;

                     try {
                        this.setHandshakeSuccess();
                     } catch (Throwable var548) {
                        var10000 = var548;
                        var10001 = false;
                        break label5412;
                     }

                     if (var4 != null) {
                        var4.release();
                     }

                     return false;
                  }

                  if (var3 == 3) {
                     var7 = var4;

                     try {
                        this.setHandshakeSuccessIfStillHandshaking();
                     } catch (Throwable var547) {
                        var10000 = var547;
                        var10001 = false;
                        break label5412;
                     }

                     if (!var2) {
                        var7 = var4;

                        try {
                           this.unwrapNonAppData(var1);
                        } catch (Throwable var546) {
                           var10000 = var546;
                           var10001 = false;
                           break label5412;
                        }
                     }

                     if (var4 != null) {
                        var4.release();
                     }

                     return true;
                  }

                  if (var3 != 4) {
                     if (var3 != 5) {
                        var7 = var4;

                        IllegalStateException var564;
                        try {
                           var564 = new IllegalStateException;
                        } catch (Throwable var545) {
                           var10000 = var545;
                           var10001 = false;
                           break label5412;
                        }

                        var7 = var4;

                        StringBuilder var562;
                        try {
                           var562 = new StringBuilder;
                        } catch (Throwable var544) {
                           var10000 = var544;
                           var10001 = false;
                           break label5412;
                        }

                        var7 = var4;

                        try {
                           var562.<init>();
                        } catch (Throwable var543) {
                           var10000 = var543;
                           var10001 = false;
                           break label5412;
                        }

                        var7 = var4;

                        try {
                           var562.append("Unknown handshake status: ");
                        } catch (Throwable var542) {
                           var10000 = var542;
                           var10001 = false;
                           break label5412;
                        }

                        var7 = var4;

                        try {
                           var562.append(var9.getHandshakeStatus());
                        } catch (Throwable var541) {
                           var10000 = var541;
                           var10001 = false;
                           break label5412;
                        }

                        var7 = var4;

                        try {
                           var564.<init>(var562.toString());
                        } catch (Throwable var540) {
                           var10000 = var540;
                           var10001 = false;
                           break label5412;
                        }

                        var7 = var4;

                        try {
                           throw var564;
                        } catch (Throwable var539) {
                           var10000 = var539;
                           var10001 = false;
                           break label5412;
                        }
                     }

                     if (var2) {
                        if (var4 != null) {
                           var4.release();
                        }

                        return false;
                     }

                     var7 = var4;

                     try {
                        this.unwrapNonAppData(var1);
                     } catch (Throwable var553) {
                        var10000 = var553;
                        var10001 = false;
                        break label5412;
                     }
                  }
               } else {
                  var7 = var4;

                  try {
                     this.runDelegatedTasks();
                  } catch (Throwable var552) {
                     var10000 = var552;
                     var10001 = false;
                     break label5412;
                  }
               }

               var7 = var4;

               try {
                  if (var9.bytesProduced() == 0) {
                     break label5413;
                  }
               } catch (Throwable var559) {
                  var10000 = var559;
                  var10001 = false;
                  break label5412;
               }

               var5 = var4;
               var7 = var4;

               try {
                  if (var9.bytesConsumed() != 0) {
                     continue;
                  }
               } catch (Throwable var551) {
                  var10000 = var551;
                  var10001 = false;
                  break label5412;
               }

               var7 = var4;

               SSLEngineResult.HandshakeStatus var566;
               try {
                  var566 = var9.getHandshakeStatus();
               } catch (Throwable var550) {
                  var10000 = var550;
                  var10001 = false;
                  break label5412;
               }

               var7 = var4;

               SSLEngineResult.HandshakeStatus var565;
               try {
                  var565 = HandshakeStatus.NOT_HANDSHAKING;
               } catch (Throwable var549) {
                  var10000 = var549;
                  var10001 = false;
                  break label5412;
               }

               var5 = var4;
               if (var566 != var565) {
                  continue;
               }
            }

            if (var4 != null) {
               var4.release();
            }

            return false;
         }

         Throwable var563 = var10000;
         if (var7 != null) {
            var7.release();
         }

         throw var563;
      }
   }

   public String applicationProtocol() {
      SSLEngine var1 = this.engine();
      return !(var1 instanceof ApplicationProtocolAccessor) ? null : ((ApplicationProtocolAccessor)var1).getNegotiatedApplicationProtocol();
   }

   public void bind(ChannelHandlerContext var1, SocketAddress var2, ChannelPromise var3) throws Exception {
      var1.bind(var2, var3);
   }

   public void channelActive(ChannelHandlerContext var1) throws Exception {
      if (!this.startTls) {
         this.startHandshakeProcessing();
      }

      var1.fireChannelActive();
   }

   public void channelInactive(ChannelHandlerContext var1) throws Exception {
      ClosedChannelException var2 = CHANNEL_CLOSED;
      this.setHandshakeFailure(var1, var2, this.outboundClosed ^ true, this.handshakeStarted, false);
      this.notifyClosePromise(var2);
      super.channelInactive(var1);
   }

   public void channelReadComplete(ChannelHandlerContext var1) throws Exception {
      this.discardSomeReadBytes();
      this.flushIfNeeded(var1);
      this.readIfNeeded(var1);
      this.firedChannelRead = false;
      var1.fireChannelReadComplete();
   }

   @Deprecated
   public ChannelFuture close() {
      return this.close(this.ctx.newPromise());
   }

   @Deprecated
   public ChannelFuture close(ChannelPromise var1) {
      ChannelHandlerContext var2 = this.ctx;
      var2.executor().execute(new Runnable(this, var2, var1) {
         final SslHandler this$0;
         final ChannelHandlerContext val$ctx;
         final ChannelPromise val$promise;

         {
            this.this$0 = var1;
            this.val$ctx = var2;
            this.val$promise = var3;
         }

         public void run() {
            this.this$0.outboundClosed = true;
            this.this$0.engine.closeOutbound();

            try {
               this.this$0.flush(this.val$ctx, this.val$promise);
            } catch (Exception var2) {
               if (!this.val$promise.tryFailure(var2)) {
                  SslHandler.logger.warn("{} flush() raised a masked exception.", this.val$ctx.channel(), var2);
               }
            }

         }
      });
      return var1;
   }

   public void close(ChannelHandlerContext var1, ChannelPromise var2) throws Exception {
      this.closeOutboundAndChannel(var1, var2, false);
   }

   public void connect(ChannelHandlerContext var1, SocketAddress var2, SocketAddress var3, ChannelPromise var4) throws Exception {
      var1.connect(var2, var3, var4);
   }

   protected void decode(ChannelHandlerContext var1, ByteBuf var2, List<Object> var3) throws SSLException {
      if (this.jdkCompatibilityMode) {
         this.decodeJdkCompatible(var1, var2);
      } else {
         this.decodeNonJdkCompatible(var1, var2);
      }

   }

   public void deregister(ChannelHandlerContext var1, ChannelPromise var2) throws Exception {
      var1.deregister(var2);
   }

   public void disconnect(ChannelHandlerContext var1, ChannelPromise var2) throws Exception {
      this.closeOutboundAndChannel(var1, var2, true);
   }

   public SSLEngine engine() {
      return this.engine;
   }

   public void exceptionCaught(ChannelHandlerContext var1, Throwable var2) throws Exception {
      if (this.ignoreException(var2)) {
         InternalLogger var3 = logger;
         if (var3.isDebugEnabled()) {
            var3.debug("{} Swallowing a harmless 'connection reset by peer / broken pipe' error that occurred while writing close_notify in response to the peer's close_notify", var1.channel(), var2);
         }

         if (var1.channel().isActive()) {
            var1.close();
         }
      } else {
         var1.fireExceptionCaught(var2);
      }

   }

   public void flush(ChannelHandlerContext var1) throws Exception {
      if (this.startTls && !this.sentFirstMessage) {
         this.sentFirstMessage = true;
         this.pendingUnencryptedWrites.writeAndRemoveAll(var1);
         this.forceFlush(var1);
      } else {
         try {
            this.wrapAndFlush(var1);
         } catch (Throwable var4) {
            this.setHandshakeFailure(var1, var4);
            PlatformDependent.throwException(var4);
            return;
         }

      }
   }

   public final long getCloseNotifyFlushTimeoutMillis() {
      return this.closeNotifyFlushTimeoutMillis;
   }

   public final long getCloseNotifyReadTimeoutMillis() {
      return this.closeNotifyReadTimeoutMillis;
   }

   @Deprecated
   public long getCloseNotifyTimeoutMillis() {
      return this.getCloseNotifyFlushTimeoutMillis();
   }

   public long getHandshakeTimeoutMillis() {
      return this.handshakeTimeoutMillis;
   }

   public void handlerAdded(ChannelHandlerContext var1) throws Exception {
      this.ctx = var1;
      this.pendingUnencryptedWrites = new SslHandlerCoalescingBufferQueue(this, var1.channel(), 16);
      if (var1.channel().isActive()) {
         this.startHandshakeProcessing();
      }

   }

   public void handlerRemoved0(ChannelHandlerContext var1) throws Exception {
      if (!this.pendingUnencryptedWrites.isEmpty()) {
         this.pendingUnencryptedWrites.releaseAndFailAll(var1, new ChannelException("Pending write on removal of SslHandler"));
      }

      this.pendingUnencryptedWrites = null;
      SSLEngine var2 = this.engine;
      if (var2 instanceof ReferenceCounted) {
         ((ReferenceCounted)var2).release();
      }

   }

   public Future<Channel> handshakeFuture() {
      return this.handshakePromise;
   }

   public void read(ChannelHandlerContext var1) throws Exception {
      if (!this.handshakePromise.isDone()) {
         this.readDuringHandshake = true;
      }

      var1.read();
   }

   public Future<Channel> renegotiate() {
      ChannelHandlerContext var1 = this.ctx;
      if (var1 != null) {
         return this.renegotiate(var1.executor().newPromise());
      } else {
         throw new IllegalStateException();
      }
   }

   public Future<Channel> renegotiate(Promise<Channel> var1) {
      Objects.requireNonNull(var1, "promise");
      ChannelHandlerContext var2 = this.ctx;
      if (var2 != null) {
         EventExecutor var3 = var2.executor();
         if (!var3.inEventLoop()) {
            var3.execute(new Runnable(this, var1) {
               final SslHandler this$0;
               final Promise val$promise;

               {
                  this.this$0 = var1;
                  this.val$promise = var2;
               }

               public void run() {
                  this.this$0.handshake(this.val$promise);
               }
            });
            return var1;
         } else {
            this.handshake(var1);
            return var1;
         }
      } else {
         throw new IllegalStateException();
      }
   }

   public final void setCloseNotifyFlushTimeout(long var1, TimeUnit var3) {
      this.setCloseNotifyFlushTimeoutMillis(var3.toMillis(var1));
   }

   public final void setCloseNotifyFlushTimeoutMillis(long var1) {
      if (var1 >= 0L) {
         this.closeNotifyFlushTimeoutMillis = var1;
      } else {
         StringBuilder var3 = new StringBuilder();
         var3.append("closeNotifyFlushTimeoutMillis: ");
         var3.append(var1);
         var3.append(" (expected: >= 0)");
         throw new IllegalArgumentException(var3.toString());
      }
   }

   public final void setCloseNotifyReadTimeout(long var1, TimeUnit var3) {
      this.setCloseNotifyReadTimeoutMillis(var3.toMillis(var1));
   }

   public final void setCloseNotifyReadTimeoutMillis(long var1) {
      if (var1 >= 0L) {
         this.closeNotifyReadTimeoutMillis = var1;
      } else {
         StringBuilder var3 = new StringBuilder();
         var3.append("closeNotifyReadTimeoutMillis: ");
         var3.append(var1);
         var3.append(" (expected: >= 0)");
         throw new IllegalArgumentException(var3.toString());
      }
   }

   @Deprecated
   public void setCloseNotifyTimeout(long var1, TimeUnit var3) {
      this.setCloseNotifyFlushTimeout(var1, var3);
   }

   @Deprecated
   public void setCloseNotifyTimeoutMillis(long var1) {
      this.setCloseNotifyFlushTimeoutMillis(var1);
   }

   public void setHandshakeTimeout(long var1, TimeUnit var3) {
      Objects.requireNonNull(var3, "unit");
      this.setHandshakeTimeoutMillis(var3.toMillis(var1));
   }

   public void setHandshakeTimeoutMillis(long var1) {
      if (var1 >= 0L) {
         this.handshakeTimeoutMillis = var1;
      } else {
         StringBuilder var3 = new StringBuilder();
         var3.append("handshakeTimeoutMillis: ");
         var3.append(var1);
         var3.append(" (expected: >= 0)");
         throw new IllegalArgumentException(var3.toString());
      }
   }

   public final void setWrapDataSize(int var1) {
      this.wrapDataSize = var1;
   }

   public Future<Channel> sslCloseFuture() {
      return this.sslClosePromise;
   }

   public void write(ChannelHandlerContext var1, Object var2, ChannelPromise var3) throws Exception {
      if (!(var2 instanceof ByteBuf)) {
         UnsupportedMessageTypeException var4 = new UnsupportedMessageTypeException(var2, new Class[]{ByteBuf.class});
         ReferenceCountUtil.safeRelease(var2);
         var3.setFailure(var4);
      } else {
         SslHandlerCoalescingBufferQueue var5 = this.pendingUnencryptedWrites;
         if (var5 == null) {
            ReferenceCountUtil.safeRelease(var2);
            var3.setFailure(newPendingWritesNullException());
         } else {
            var5.add((ByteBuf)var2, var3);
         }
      }

   }

   private final class LazyChannelPromise extends DefaultPromise<Channel> {
      final SslHandler this$0;

      private LazyChannelPromise(SslHandler var1) {
         this.this$0 = var1;
      }

      // $FF: synthetic method
      LazyChannelPromise(SslHandler var1, Object var2) {
         this(var1);
      }

      protected void checkDeadLock() {
         if (this.this$0.ctx != null) {
            super.checkDeadLock();
         }
      }

      protected EventExecutor executor() {
         if (this.this$0.ctx != null) {
            return this.this$0.ctx.executor();
         } else {
            throw new IllegalStateException();
         }
      }
   }

   private static enum SslEngineType {
      private static final SslEngineType[] $VALUES;
      CONSCRYPT,
      JDK,
      TCNATIVE;

      final ByteToMessageDecoder.Cumulator cumulator;
      final boolean wantsDirectBuffer;

      static {
         SslEngineType var0 = new SslEngineType("TCNATIVE", 0, true, ByteToMessageDecoder.COMPOSITE_CUMULATOR) {
            int calculatePendingData(SslHandler var1, int var2) {
               int var3 = ((ReferenceCountedOpenSslEngine)var1.engine).sslPending();
               if (var3 > 0) {
                  var2 = var3;
               }

               return var2;
            }

            int calculateWrapBufferCapacity(SslHandler var1, int var2, int var3) {
               return ((ReferenceCountedOpenSslEngine)var1.engine).calculateMaxLengthForWrap(var2, var3);
            }

            int getPacketBufferSize(SslHandler var1) {
               return ((ReferenceCountedOpenSslEngine)var1.engine).maxEncryptedPacketLength0();
            }

            boolean jdkCompatibilityMode(SSLEngine var1) {
               return ((ReferenceCountedOpenSslEngine)var1).jdkCompatibilityMode;
            }

            SSLEngineResult unwrap(SslHandler var1, ByteBuf var2, int var3, int var4, ByteBuf var5) throws SSLException {
               int var6 = var2.nioBufferCount();
               int var7 = var5.writerIndex();
               SSLEngineResult var11;
               if (var6 > 1) {
                  ReferenceCountedOpenSslEngine var8 = (ReferenceCountedOpenSslEngine)var1.engine;

                  SSLEngineResult var12;
                  try {
                     var1.singleBuffer[0] = SslHandler.toByteBuffer(var5, var7, var5.writableBytes());
                     var12 = var8.unwrap(var2.nioBuffers(var3, var4), var1.singleBuffer);
                  } finally {
                     var1.singleBuffer[0] = null;
                  }

                  var11 = var12;
               } else {
                  var11 = var1.engine.unwrap(SslHandler.toByteBuffer(var2, var3, var4), SslHandler.toByteBuffer(var5, var7, var5.writableBytes()));
               }

               var5.writerIndex(var7 + var11.bytesProduced());
               return var11;
            }
         };
         TCNATIVE = var0;
         SslEngineType var2 = new SslEngineType("CONSCRYPT", 1, true, ByteToMessageDecoder.COMPOSITE_CUMULATOR) {
            int calculatePendingData(SslHandler var1, int var2) {
               return var2;
            }

            int calculateWrapBufferCapacity(SslHandler var1, int var2, int var3) {
               return ((ConscryptAlpnSslEngine)var1.engine).calculateOutNetBufSize(var2, var3);
            }

            boolean jdkCompatibilityMode(SSLEngine var1) {
               return true;
            }

            SSLEngineResult unwrap(SslHandler var1, ByteBuf var2, int var3, int var4, ByteBuf var5) throws SSLException {
               int var7 = var2.nioBufferCount();
               int var6 = var5.writerIndex();
               SSLEngineResult var10;
               if (var7 > 1) {
                  SSLEngineResult var11;
                  try {
                     var1.singleBuffer[0] = SslHandler.toByteBuffer(var5, var6, var5.writableBytes());
                     var11 = ((ConscryptAlpnSslEngine)var1.engine).unwrap(var2.nioBuffers(var3, var4), var1.singleBuffer);
                  } finally {
                     var1.singleBuffer[0] = null;
                  }

                  var10 = var11;
               } else {
                  var10 = var1.engine.unwrap(SslHandler.toByteBuffer(var2, var3, var4), SslHandler.toByteBuffer(var5, var6, var5.writableBytes()));
               }

               var5.writerIndex(var6 + var10.bytesProduced());
               return var10;
            }
         };
         CONSCRYPT = var2;
         SslEngineType var1 = new SslEngineType("JDK", 2, false, ByteToMessageDecoder.MERGE_CUMULATOR) {
            int calculatePendingData(SslHandler var1, int var2) {
               return var2;
            }

            int calculateWrapBufferCapacity(SslHandler var1, int var2, int var3) {
               return var1.engine.getSession().getPacketBufferSize();
            }

            boolean jdkCompatibilityMode(SSLEngine var1) {
               return true;
            }

            SSLEngineResult unwrap(SslHandler var1, ByteBuf var2, int var3, int var4, ByteBuf var5) throws SSLException {
               int var6 = var5.writerIndex();
               ByteBuffer var8 = SslHandler.toByteBuffer(var2, var3, var4);
               var3 = var8.position();
               SSLEngineResult var7 = var1.engine.unwrap(var8, SslHandler.toByteBuffer(var5, var6, var5.writableBytes()));
               var5.writerIndex(var6 + var7.bytesProduced());
               if (var7.bytesConsumed() == 0) {
                  var3 = var8.position() - var3;
                  if (var3 != var7.bytesConsumed()) {
                     return new SSLEngineResult(var7.getStatus(), var7.getHandshakeStatus(), var3, var7.bytesProduced());
                  }
               }

               return var7;
            }
         };
         JDK = var1;
         $VALUES = new SslEngineType[]{var0, var2, var1};
      }

      private SslEngineType(boolean var3, ByteToMessageDecoder.Cumulator var4) {
         this.wantsDirectBuffer = var3;
         this.cumulator = var4;
      }

      // $FF: synthetic method
      SslEngineType(boolean var3, ByteToMessageDecoder.Cumulator var4, Object var5) {
         this(var3, var4);
      }

      static SslEngineType forEngine(SSLEngine var0) {
         SslEngineType var1;
         if (var0 instanceof ReferenceCountedOpenSslEngine) {
            var1 = TCNATIVE;
         } else if (var0 instanceof ConscryptAlpnSslEngine) {
            var1 = CONSCRYPT;
         } else {
            var1 = JDK;
         }

         return var1;
      }

      abstract int calculatePendingData(SslHandler var1, int var2);

      abstract int calculateWrapBufferCapacity(SslHandler var1, int var2, int var3);

      int getPacketBufferSize(SslHandler var1) {
         return var1.engine.getSession().getPacketBufferSize();
      }

      abstract boolean jdkCompatibilityMode(SSLEngine var1);

      abstract SSLEngineResult unwrap(SslHandler var1, ByteBuf var2, int var3, int var4, ByteBuf var5) throws SSLException;
   }

   private final class SslHandlerCoalescingBufferQueue extends AbstractCoalescingBufferQueue {
      final SslHandler this$0;

      SslHandlerCoalescingBufferQueue(SslHandler var1, Channel var2, int var3) {
         super(var2, var3);
         this.this$0 = var1;
      }

      protected ByteBuf compose(ByteBufAllocator var1, ByteBuf var2, ByteBuf var3) {
         int var4 = this.this$0.wrapDataSize;
         if (!(var2 instanceof CompositeByteBuf)) {
            if (!SslHandler.attemptCopyToCumulation(var2, var3, var4)) {
               var2 = this.copyAndCompose(var1, var2, var3);
            }

            return var2;
         } else {
            CompositeByteBuf var6 = (CompositeByteBuf)var2;
            int var5 = var6.numComponents();
            if (var5 == 0 || !SslHandler.attemptCopyToCumulation(var6.internalComponent(var5 - 1), var3, var4)) {
               var6.addComponent(true, var3);
            }

            return var6;
         }
      }

      protected ByteBuf composeFirst(ByteBufAllocator var1, ByteBuf var2) {
         ByteBuf var3 = var2;
         if (var2 instanceof CompositeByteBuf) {
            CompositeByteBuf var6 = (CompositeByteBuf)var2;
            var3 = var1.directBuffer(var6.readableBytes());

            label30:
            try {
               var3.writeBytes((ByteBuf)var6);
            } catch (Throwable var5) {
               var3.release();
               PlatformDependent.throwException(var5);
               break label30;
            }

            var6.release();
         }

         return var3;
      }

      protected ByteBuf removeEmptyValue() {
         return null;
      }
   }
}
