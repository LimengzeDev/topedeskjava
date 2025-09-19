package io.netty.channel;

import io.netty.buffer.ByteBufAllocator;
import io.netty.channel.socket.ChannelOutputShutdownEvent;
import io.netty.channel.socket.ChannelOutputShutdownException;
import io.netty.util.DefaultAttributeMap;
import io.netty.util.ReferenceCountUtil;
import io.netty.util.internal.PlatformDependent;
import io.netty.util.internal.ThrowableUtil;
import io.netty.util.internal.logging.InternalLogger;
import io.netty.util.internal.logging.InternalLoggerFactory;
import java.io.IOException;
import java.net.ConnectException;
import java.net.InetSocketAddress;
import java.net.NoRouteToHostException;
import java.net.SocketAddress;
import java.net.SocketException;
import java.nio.channels.ClosedChannelException;
import java.nio.channels.NotYetConnectedException;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;

public abstract class AbstractChannel extends DefaultAttributeMap implements Channel {
   private static final ClosedChannelException CLOSE_CLOSED_CHANNEL_EXCEPTION = (ClosedChannelException)ThrowableUtil.unknownStackTrace(new ClosedChannelException(), AbstractUnsafe.class, "close(...)");
   private static final ClosedChannelException ENSURE_OPEN_CLOSED_CHANNEL_EXCEPTION = (ClosedChannelException)ThrowableUtil.unknownStackTrace(new ClosedChannelException(), AbstractUnsafe.class, "ensureOpen(...)");
   private static final ClosedChannelException FLUSH0_CLOSED_CHANNEL_EXCEPTION = (ClosedChannelException)ThrowableUtil.unknownStackTrace(new ClosedChannelException(), AbstractUnsafe.class, "flush0()");
   private static final NotYetConnectedException FLUSH0_NOT_YET_CONNECTED_EXCEPTION = (NotYetConnectedException)ThrowableUtil.unknownStackTrace(new NotYetConnectedException(), AbstractUnsafe.class, "flush0()");
   private static final ClosedChannelException WRITE_CLOSED_CHANNEL_EXCEPTION = (ClosedChannelException)ThrowableUtil.unknownStackTrace(new ClosedChannelException(), AbstractUnsafe.class, "write(...)");
   private static final InternalLogger logger = InternalLoggerFactory.getInstance(AbstractChannel.class);
   private final CloseFuture closeFuture = new CloseFuture(this);
   private boolean closeInitiated;
   private volatile EventLoop eventLoop;
   private final ChannelId id;
   private volatile SocketAddress localAddress;
   private final Channel parent;
   private final DefaultChannelPipeline pipeline;
   private volatile boolean registered;
   private volatile SocketAddress remoteAddress;
   private String strVal;
   private boolean strValActive;
   private final Channel.Unsafe unsafe;
   private final VoidChannelPromise unsafeVoidPromise = new VoidChannelPromise(this, false);

   protected AbstractChannel(Channel var1) {
      this.parent = var1;
      this.id = this.newId();
      this.unsafe = this.newUnsafe();
      this.pipeline = this.newChannelPipeline();
   }

   protected AbstractChannel(Channel var1, ChannelId var2) {
      this.parent = var1;
      this.id = var2;
      this.unsafe = this.newUnsafe();
      this.pipeline = this.newChannelPipeline();
   }

   // $FF: synthetic method
   static EventLoop access$100(AbstractChannel var0) {
      return var0.eventLoop;
   }

   public ByteBufAllocator alloc() {
      return this.config().getAllocator();
   }

   public ChannelFuture bind(SocketAddress var1) {
      return this.pipeline.bind(var1);
   }

   public ChannelFuture bind(SocketAddress var1, ChannelPromise var2) {
      return this.pipeline.bind(var1, var2);
   }

   public long bytesBeforeUnwritable() {
      ChannelOutboundBuffer var3 = this.unsafe.outboundBuffer();
      long var1;
      if (var3 != null) {
         var1 = var3.bytesBeforeUnwritable();
      } else {
         var1 = 0L;
      }

      return var1;
   }

   public long bytesBeforeWritable() {
      ChannelOutboundBuffer var3 = this.unsafe.outboundBuffer();
      long var1;
      if (var3 != null) {
         var1 = var3.bytesBeforeWritable();
      } else {
         var1 = Long.MAX_VALUE;
      }

      return var1;
   }

   public ChannelFuture close() {
      return this.pipeline.close();
   }

   public ChannelFuture close(ChannelPromise var1) {
      return this.pipeline.close(var1);
   }

   public ChannelFuture closeFuture() {
      return this.closeFuture;
   }

   public final int compareTo(Channel var1) {
      return this == var1 ? 0 : this.id().compareTo(var1.id());
   }

   public ChannelFuture connect(SocketAddress var1) {
      return this.pipeline.connect(var1);
   }

   public ChannelFuture connect(SocketAddress var1, ChannelPromise var2) {
      return this.pipeline.connect(var1, var2);
   }

   public ChannelFuture connect(SocketAddress var1, SocketAddress var2) {
      return this.pipeline.connect(var1, var2);
   }

   public ChannelFuture connect(SocketAddress var1, SocketAddress var2, ChannelPromise var3) {
      return this.pipeline.connect(var1, var2, var3);
   }

   public ChannelFuture deregister() {
      return this.pipeline.deregister();
   }

   public ChannelFuture deregister(ChannelPromise var1) {
      return this.pipeline.deregister(var1);
   }

   public ChannelFuture disconnect() {
      return this.pipeline.disconnect();
   }

   public ChannelFuture disconnect(ChannelPromise var1) {
      return this.pipeline.disconnect(var1);
   }

   protected abstract void doBeginRead() throws Exception;

   protected abstract void doBind(SocketAddress var1) throws Exception;

   protected abstract void doClose() throws Exception;

   protected void doDeregister() throws Exception {
   }

   protected abstract void doDisconnect() throws Exception;

   protected void doRegister() throws Exception {
   }

   protected void doShutdownOutput() throws Exception {
      this.doClose();
   }

   protected abstract void doWrite(ChannelOutboundBuffer var1) throws Exception;

   public final boolean equals(Object var1) {
      boolean var2;
      if (this == var1) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   public EventLoop eventLoop() {
      EventLoop var1 = this.eventLoop;
      if (var1 != null) {
         return var1;
      } else {
         throw new IllegalStateException("channel not registered to an event loop");
      }
   }

   protected Object filterOutboundMessage(Object var1) throws Exception {
      return var1;
   }

   public Channel flush() {
      this.pipeline.flush();
      return this;
   }

   public final int hashCode() {
      return this.id.hashCode();
   }

   public final ChannelId id() {
      return this.id;
   }

   @Deprecated
   protected void invalidateLocalAddress() {
      this.localAddress = null;
   }

   @Deprecated
   protected void invalidateRemoteAddress() {
      this.remoteAddress = null;
   }

   protected abstract boolean isCompatible(EventLoop var1);

   public boolean isRegistered() {
      return this.registered;
   }

   public boolean isWritable() {
      ChannelOutboundBuffer var2 = this.unsafe.outboundBuffer();
      boolean var1;
      if (var2 != null && var2.isWritable()) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public SocketAddress localAddress() {
      SocketAddress var2 = this.localAddress;
      SocketAddress var1 = var2;
      if (var2 == null) {
         try {
            var1 = this.unsafe().localAddress();
            this.localAddress = var1;
         } finally {
            ;
         }
      }

      return var1;
   }

   protected abstract SocketAddress localAddress0();

   protected DefaultChannelPipeline newChannelPipeline() {
      return new DefaultChannelPipeline(this);
   }

   public ChannelFuture newFailedFuture(Throwable var1) {
      return this.pipeline.newFailedFuture(var1);
   }

   protected ChannelId newId() {
      return DefaultChannelId.newInstance();
   }

   public ChannelProgressivePromise newProgressivePromise() {
      return this.pipeline.newProgressivePromise();
   }

   public ChannelPromise newPromise() {
      return this.pipeline.newPromise();
   }

   public ChannelFuture newSucceededFuture() {
      return this.pipeline.newSucceededFuture();
   }

   protected abstract AbstractUnsafe newUnsafe();

   public Channel parent() {
      return this.parent;
   }

   public ChannelPipeline pipeline() {
      return this.pipeline;
   }

   public Channel read() {
      this.pipeline.read();
      return this;
   }

   public SocketAddress remoteAddress() {
      SocketAddress var2 = this.remoteAddress;
      SocketAddress var1 = var2;
      if (var2 == null) {
         try {
            var1 = this.unsafe().remoteAddress();
            this.remoteAddress = var1;
         } finally {
            ;
         }
      }

      return var1;
   }

   protected abstract SocketAddress remoteAddress0();

   public String toString() {
      boolean var1 = this.isActive();
      String var2;
      if (this.strValActive == var1) {
         var2 = this.strVal;
         if (var2 != null) {
            return var2;
         }
      }

      SocketAddress var3 = this.remoteAddress();
      SocketAddress var5 = this.localAddress();
      if (var3 != null) {
         StringBuilder var4 = new StringBuilder(96);
         var4.append("[id: 0x");
         var4.append(this.id.asShortText());
         var4.append(", L:");
         var4.append(var5);
         if (var1) {
            var2 = " - ";
         } else {
            var2 = " ! ";
         }

         var4.append(var2);
         var4.append("R:");
         var4.append(var3);
         var4.append(']');
         this.strVal = var4.toString();
      } else if (var5 != null) {
         StringBuilder var6 = new StringBuilder(64);
         var6.append("[id: 0x");
         var6.append(this.id.asShortText());
         var6.append(", L:");
         var6.append(var5);
         var6.append(']');
         this.strVal = var6.toString();
      } else {
         StringBuilder var7 = new StringBuilder(16);
         var7.append("[id: 0x");
         var7.append(this.id.asShortText());
         var7.append(']');
         this.strVal = var7.toString();
      }

      this.strValActive = var1;
      return this.strVal;
   }

   public Channel.Unsafe unsafe() {
      return this.unsafe;
   }

   public final ChannelPromise voidPromise() {
      return this.pipeline.voidPromise();
   }

   public ChannelFuture write(Object var1) {
      return this.pipeline.write(var1);
   }

   public ChannelFuture write(Object var1, ChannelPromise var2) {
      return this.pipeline.write(var1, var2);
   }

   public ChannelFuture writeAndFlush(Object var1) {
      return this.pipeline.writeAndFlush(var1);
   }

   public ChannelFuture writeAndFlush(Object var1, ChannelPromise var2) {
      return this.pipeline.writeAndFlush(var1, var2);
   }

   protected abstract class AbstractUnsafe implements Channel.Unsafe {
      static final boolean $assertionsDisabled = false;
      private boolean inFlush0;
      private boolean neverRegistered;
      private volatile ChannelOutboundBuffer outboundBuffer;
      private RecvByteBufAllocator.Handle recvHandle;
      final AbstractChannel this$0;

      protected AbstractUnsafe(AbstractChannel var1) {
         this.this$0 = var1;
         this.outboundBuffer = new ChannelOutboundBuffer(var1);
         this.neverRegistered = true;
      }

      private void assertEventLoop() {
      }

      private void close(ChannelPromise var1, Throwable var2, ClosedChannelException var3, boolean var4) {
         if (var1.setUncancellable()) {
            if (this.this$0.closeInitiated) {
               if (this.this$0.closeFuture.isDone()) {
                  this.safeSetSuccess(var1);
               } else if (!(var1 instanceof VoidChannelPromise)) {
                  this.this$0.closeFuture.addListener(new ChannelFutureListener(this, var1) {
                     final AbstractUnsafe this$1;
                     final ChannelPromise val$promise;

                     {
                        this.this$1 = var1;
                        this.val$promise = var2;
                     }

                     public void operationComplete(ChannelFuture var1) throws Exception {
                        this.val$promise.setSuccess();
                     }
                  });
               }

            } else {
               this.this$0.closeInitiated = true;
               boolean var5 = this.this$0.isActive();
               ChannelOutboundBuffer var6 = this.outboundBuffer;
               this.outboundBuffer = null;
               Executor var7 = this.prepareToClose();
               if (var7 != null) {
                  var7.execute(new Runnable(this, var1, var6, var2, var4, var3, var5) {
                     final AbstractUnsafe this$1;
                     final Throwable val$cause;
                     final ClosedChannelException val$closeCause;
                     final boolean val$notify;
                     final ChannelOutboundBuffer val$outboundBuffer;
                     final ChannelPromise val$promise;
                     final boolean val$wasActive;

                     {
                        this.this$1 = var1;
                        this.val$promise = var2;
                        this.val$outboundBuffer = var3;
                        this.val$cause = var4;
                        this.val$notify = var5;
                        this.val$closeCause = var6;
                        this.val$wasActive = var7;
                     }

                     public void run() {
                        try {
                           this.this$1.doClose0(this.val$promise);
                        } finally {
                           this.this$1.invokeLater(new Runnable(this) {
                              final <undefinedtype> this$2;

                              {
                                 this.this$2 = var1;
                              }

                              public void run() {
                                 if (this.this$2.val$outboundBuffer != null) {
                                    this.this$2.val$outboundBuffer.failFlushed(this.this$2.val$cause, this.this$2.val$notify);
                                    this.this$2.val$outboundBuffer.close(this.this$2.val$closeCause);
                                 }

                                 this.this$2.this$1.fireChannelInactiveAndDeregister(this.this$2.val$wasActive);
                              }
                           });
                        }

                     }
                  });
               } else {
                  try {
                     this.doClose0(var1);
                  } finally {
                     if (var6 != null) {
                        var6.failFlushed(var2, var4);
                        var6.close(var3);
                     }

                  }

                  if (this.inFlush0) {
                     this.invokeLater(new Runnable(this, var5) {
                        final AbstractUnsafe this$1;
                        final boolean val$wasActive;

                        {
                           this.this$1 = var1;
                           this.val$wasActive = var2;
                        }

                        public void run() {
                           this.this$1.fireChannelInactiveAndDeregister(this.val$wasActive);
                        }
                     });
                  } else {
                     this.fireChannelInactiveAndDeregister(var5);
                  }
               }

            }
         }
      }

      private void closeOutboundBufferForShutdown(ChannelPipeline var1, ChannelOutboundBuffer var2, Throwable var3) {
         var2.failFlushed(var3, false);
         var2.close(var3, true);
         var1.fireUserEventTriggered(ChannelOutputShutdownEvent.INSTANCE);
      }

      private void deregister(ChannelPromise var1, boolean var2) {
         if (var1.setUncancellable()) {
            if (!this.this$0.registered) {
               this.safeSetSuccess(var1);
            } else {
               this.invokeLater(new Runnable(this, var2, var1) {
                  final AbstractUnsafe this$1;
                  final boolean val$fireChannelInactive;
                  final ChannelPromise val$promise;

                  {
                     this.this$1 = var1;
                     this.val$fireChannelInactive = var2;
                     this.val$promise = var3;
                  }

                  public void run() {
                     // $FF: Couldn't be decompiled
                  }
               });
            }
         }
      }

      private void doClose0(ChannelPromise var1) {
         try {
            this.this$0.doClose();
            this.this$0.closeFuture.setClosed();
            this.safeSetSuccess(var1);
         } catch (Throwable var4) {
            this.this$0.closeFuture.setClosed();
            this.safeSetFailure(var1, var4);
            return;
         }

      }

      private void fireChannelInactiveAndDeregister(boolean var1) {
         ChannelPromise var2 = this.voidPromise();
         if (var1 && !this.this$0.isActive()) {
            var1 = true;
         } else {
            var1 = false;
         }

         this.deregister(var2, var1);
      }

      private void invokeLater(Runnable var1) {
         try {
            this.this$0.eventLoop().execute(var1);
         } catch (RejectedExecutionException var2) {
            AbstractChannel.logger.warn("Can't invoke task later as EventLoop rejected it", (Throwable)var2);
         }

      }

      private void register0(ChannelPromise var1) {
         Throwable var10000;
         label204: {
            boolean var10001;
            try {
               if (!var1.setUncancellable() || !this.ensureOpen(var1)) {
                  return;
               }
            } catch (Throwable var23) {
               var10000 = var23;
               var10001 = false;
               break label204;
            }

            boolean var2;
            try {
               var2 = this.neverRegistered;
               this.this$0.doRegister();
               this.neverRegistered = false;
               this.this$0.registered = true;
               this.this$0.pipeline.invokeHandlerAddedIfNeeded();
               this.safeSetSuccess(var1);
               this.this$0.pipeline.fireChannelRegistered();
               if (!this.this$0.isActive()) {
                  return;
               }
            } catch (Throwable var22) {
               var10000 = var22;
               var10001 = false;
               break label204;
            }

            if (var2) {
               try {
                  this.this$0.pipeline.fireChannelActive();
               } catch (Throwable var20) {
                  var10000 = var20;
                  var10001 = false;
                  break label204;
               }
            } else {
               try {
                  if (this.this$0.config().isAutoRead()) {
                     this.beginRead();
                     return;
                  }
               } catch (Throwable var21) {
                  var10000 = var21;
                  var10001 = false;
                  break label204;
               }
            }

            return;
         }

         Throwable var3 = var10000;
         this.closeForcibly();
         this.this$0.closeFuture.setClosed();
         this.safeSetFailure(var1, var3);
      }

      private void shutdownOutput(ChannelPromise var1, Throwable var2) {
         if (var1.setUncancellable()) {
            ChannelOutboundBuffer var3 = this.outboundBuffer;
            if (var3 == null) {
               var1.setFailure(AbstractChannel.CLOSE_CLOSED_CHANNEL_EXCEPTION);
            } else {
               this.outboundBuffer = null;
               ChannelOutputShutdownException var11;
               if (var2 == null) {
                  var11 = new ChannelOutputShutdownException("Channel output shutdown");
               } else {
                  var11 = new ChannelOutputShutdownException("Channel output shutdown", var2);
               }

               Executor var4 = this.prepareToClose();
               if (var4 != null) {
                  var4.execute(new Runnable(this, var1, var3, var11) {
                     final AbstractUnsafe this$1;
                     final ChannelOutboundBuffer val$outboundBuffer;
                     final ChannelPromise val$promise;
                     final Throwable val$shutdownCause;

                     {
                        this.this$1 = var1;
                        this.val$promise = var2;
                        this.val$outboundBuffer = var3;
                        this.val$shutdownCause = var4;
                     }

                     public void run() {
                        EventLoop var2;
                        Runnable var10;
                        label55: {
                           try {
                              this.this$1.this$0.doShutdownOutput();
                              this.val$promise.setSuccess();
                           } catch (Throwable var9) {
                              Throwable var1 = var9;
                              boolean var5 = false;

                              try {
                                 var5 = true;
                                 this.val$promise.setFailure(var1);
                                 var5 = false;
                              } finally {
                                 if (var5) {
                                    this.this$1.this$0.eventLoop().execute(new Runnable(this) {
                                       final <undefinedtype> this$2;

                                       {
                                          this.this$2 = var1;
                                       }

                                       public void run() {
                                          this.this$2.this$1.closeOutboundBufferForShutdown(this.this$2.this$1.this$0.pipeline, this.this$2.val$outboundBuffer, this.this$2.val$shutdownCause);
                                       }
                                    });
                                 }
                              }

                              var2 = this.this$1.this$0.eventLoop();
                              var10 = new Runnable(this) {
                                 final <undefinedtype> this$2;

                                 {
                                    this.this$2 = var1;
                                 }

                                 public void run() {
                                    this.this$2.this$1.closeOutboundBufferForShutdown(this.this$2.this$1.this$0.pipeline, this.this$2.val$outboundBuffer, this.this$2.val$shutdownCause);
                                 }
                              };
                              break label55;
                           }

                           var2 = this.this$1.this$0.eventLoop();
                           var10 = new Runnable(this) {
                              final <undefinedtype> this$2;

                              {
                                 this.this$2 = var1;
                              }

                              public void run() {
                                 this.this$2.this$1.closeOutboundBufferForShutdown(this.this$2.this$1.this$0.pipeline, this.this$2.val$outboundBuffer, this.this$2.val$shutdownCause);
                              }
                           };
                        }

                        var2.execute(var10);
                     }
                  });
               } else {
                  try {
                     this.this$0.doShutdownOutput();
                     var1.setSuccess();
                  } catch (Throwable var10) {
                     Throwable var12 = var10;

                     try {
                        var1.setFailure(var12);
                        return;
                     } finally {
                        this.closeOutboundBufferForShutdown(this.this$0.pipeline, var3, var11);
                     }
                  }
               }

            }
         }
      }

      protected final Throwable annotateConnectException(Throwable var1, SocketAddress var2) {
         if (var1 instanceof ConnectException) {
            return new AnnotatedConnectException((ConnectException)var1, var2);
         } else if (var1 instanceof NoRouteToHostException) {
            return new AnnotatedNoRouteToHostException((NoRouteToHostException)var1, var2);
         } else {
            return (Throwable)(var1 instanceof SocketException ? new AnnotatedSocketException((SocketException)var1, var2) : var1);
         }
      }

      public final void beginRead() {
         this.assertEventLoop();
         if (this.this$0.isActive()) {
            try {
               this.this$0.doBeginRead();
            } catch (Exception var2) {
               this.invokeLater(new Runnable(this, var2) {
                  final AbstractUnsafe this$1;
                  final Exception val$e;

                  {
                     this.this$1 = var1;
                     this.val$e = var2;
                  }

                  public void run() {
                     this.this$1.this$0.pipeline.fireExceptionCaught(this.val$e);
                  }
               });
               this.close(this.voidPromise());
            }

         }
      }

      public final void bind(SocketAddress var1, ChannelPromise var2) {
         this.assertEventLoop();
         if (var2.setUncancellable() && this.ensureOpen(var2)) {
            if (Boolean.TRUE.equals(this.this$0.config().getOption(ChannelOption.SO_BROADCAST)) && var1 instanceof InetSocketAddress && !((InetSocketAddress)var1).getAddress().isAnyLocalAddress() && !PlatformDependent.isWindows() && !PlatformDependent.maybeSuperUser()) {
               InternalLogger var5 = AbstractChannel.logger;
               StringBuilder var4 = new StringBuilder();
               var4.append("A non-root user can't receive a broadcast packet if the socket is not bound to a wildcard address; binding to a non-wildcard address (");
               var4.append(var1);
               var4.append(") anyway as requested.");
               var5.warn(var4.toString());
            }

            boolean var3 = this.this$0.isActive();

            try {
               this.this$0.doBind(var1);
            } catch (Throwable var7) {
               this.safeSetFailure(var2, var7);
               this.closeIfClosed();
               return;
            }

            if (!var3 && this.this$0.isActive()) {
               this.invokeLater(new Runnable(this) {
                  final AbstractUnsafe this$1;

                  {
                     this.this$1 = var1;
                  }

                  public void run() {
                     this.this$1.this$0.pipeline.fireChannelActive();
                  }
               });
            }

            this.safeSetSuccess(var2);
         }
      }

      public final void close(ChannelPromise var1) {
         this.assertEventLoop();
         this.close(var1, AbstractChannel.CLOSE_CLOSED_CHANNEL_EXCEPTION, AbstractChannel.CLOSE_CLOSED_CHANNEL_EXCEPTION, false);
      }

      public final void closeForcibly() {
         this.assertEventLoop();

         try {
            this.this$0.doClose();
         } catch (Exception var2) {
            AbstractChannel.logger.warn("Failed to close a channel.", (Throwable)var2);
         }

      }

      protected final void closeIfClosed() {
         if (!this.this$0.isOpen()) {
            this.close(this.voidPromise());
         }
      }

      public final void deregister(ChannelPromise var1) {
         this.assertEventLoop();
         this.deregister(var1, false);
      }

      public final void disconnect(ChannelPromise var1) {
         this.assertEventLoop();
         if (var1.setUncancellable()) {
            boolean var2 = this.this$0.isActive();

            try {
               this.this$0.doDisconnect();
            } catch (Throwable var5) {
               this.safeSetFailure(var1, var5);
               this.closeIfClosed();
               return;
            }

            if (var2 && !this.this$0.isActive()) {
               this.invokeLater(new Runnable(this) {
                  final AbstractUnsafe this$1;

                  {
                     this.this$1 = var1;
                  }

                  public void run() {
                     this.this$1.this$0.pipeline.fireChannelInactive();
                  }
               });
            }

            this.safeSetSuccess(var1);
            this.closeIfClosed();
         }
      }

      protected final boolean ensureOpen(ChannelPromise var1) {
         if (this.this$0.isOpen()) {
            return true;
         } else {
            this.safeSetFailure(var1, AbstractChannel.ENSURE_OPEN_CLOSED_CHANNEL_EXCEPTION);
            return false;
         }
      }

      public final void flush() {
         this.assertEventLoop();
         ChannelOutboundBuffer var1 = this.outboundBuffer;
         if (var1 != null) {
            var1.addFlush();
            this.flush0();
         }
      }

      protected void flush0() {
         if (!this.inFlush0) {
            ChannelOutboundBuffer var1 = this.outboundBuffer;
            if (var1 != null && !var1.isEmpty()) {
               this.inFlush0 = true;
               Throwable var10000;
               boolean var10001;
               Throwable var44;
               if (!this.this$0.isActive()) {
                  label454: {
                     label453: {
                        try {
                           if (this.this$0.isOpen()) {
                              var1.failFlushed(AbstractChannel.FLUSH0_NOT_YET_CONNECTED_EXCEPTION, true);
                              break label454;
                           }
                        } catch (Throwable var39) {
                           var10000 = var39;
                           var10001 = false;
                           break label453;
                        }

                        label447:
                        try {
                           var1.failFlushed(AbstractChannel.FLUSH0_CLOSED_CHANNEL_EXCEPTION, false);
                           break label454;
                        } catch (Throwable var38) {
                           var10000 = var38;
                           var10001 = false;
                           break label447;
                        }
                     }

                     var44 = var10000;
                     this.inFlush0 = false;
                     throw var44;
                  }

                  this.inFlush0 = false;
               } else {
                  try {
                     this.this$0.doWrite(var1);
                  } catch (Throwable var43) {
                     label482: {
                        var44 = var43;

                        label469: {
                           try {
                              if (var44 instanceof IOException && this.this$0.config().isAutoClose()) {
                                 this.close(this.voidPromise(), var44, AbstractChannel.FLUSH0_CLOSED_CHANNEL_EXCEPTION, false);
                                 break label482;
                              }
                           } catch (Throwable var42) {
                              var10000 = var42;
                              var10001 = false;
                              break label469;
                           }

                           try {
                              this.shutdownOutput(this.voidPromise(), var44);
                              break label482;
                           } catch (Throwable var41) {
                              var44 = var41;

                              label463:
                              try {
                                 this.close(this.voidPromise(), var44, AbstractChannel.FLUSH0_CLOSED_CHANNEL_EXCEPTION, false);
                                 break label482;
                              } catch (Throwable var40) {
                                 var10000 = var40;
                                 var10001 = false;
                                 break label463;
                              }
                           }
                        }

                        var44 = var10000;
                        this.inFlush0 = false;
                        throw var44;
                     }
                  }

                  this.inFlush0 = false;
               }
            }
         }
      }

      public final SocketAddress localAddress() {
         return this.this$0.localAddress0();
      }

      public final ChannelOutboundBuffer outboundBuffer() {
         return this.outboundBuffer;
      }

      protected Executor prepareToClose() {
         return null;
      }

      public RecvByteBufAllocator.Handle recvBufAllocHandle() {
         if (this.recvHandle == null) {
            this.recvHandle = this.this$0.config().getRecvByteBufAllocator().newHandle();
         }

         return this.recvHandle;
      }

      public final void register(EventLoop var1, ChannelPromise var2) {
         Objects.requireNonNull(var1, "eventLoop");
         if (this.this$0.isRegistered()) {
            var2.setFailure(new IllegalStateException("registered to an event loop already"));
         } else if (!this.this$0.isCompatible(var1)) {
            StringBuilder var6 = new StringBuilder();
            var6.append("incompatible event loop type: ");
            var6.append(var1.getClass().getName());
            var2.setFailure(new IllegalStateException(var6.toString()));
         } else {
            this.this$0.eventLoop = var1;
            if (var1.inEventLoop()) {
               this.register0(var2);
            } else {
               try {
                  Runnable var3 = new Runnable(this, var2) {
                     final AbstractUnsafe this$1;
                     final ChannelPromise val$promise;

                     {
                        this.this$1 = var1;
                        this.val$promise = var2;
                     }

                     public void run() {
                        this.this$1.register0(this.val$promise);
                     }
                  };
                  var1.execute(var3);
               } catch (Throwable var5) {
                  AbstractChannel.logger.warn("Force-closing a channel whose registration task was not accepted by an event loop: {}", this.this$0, var5);
                  this.closeForcibly();
                  this.this$0.closeFuture.setClosed();
                  this.safeSetFailure(var2, var5);
                  return;
               }
            }

         }
      }

      public final SocketAddress remoteAddress() {
         return this.this$0.remoteAddress0();
      }

      protected final void safeSetFailure(ChannelPromise var1, Throwable var2) {
         if (!(var1 instanceof VoidChannelPromise) && !var1.tryFailure(var2)) {
            AbstractChannel.logger.warn("Failed to mark a promise as failure because it's done already: {}", var1, var2);
         }

      }

      protected final void safeSetSuccess(ChannelPromise var1) {
         if (!(var1 instanceof VoidChannelPromise) && !var1.trySuccess()) {
            AbstractChannel.logger.warn("Failed to mark a promise as success because it is done already: {}", (Object)var1);
         }

      }

      public final void shutdownOutput(ChannelPromise var1) {
         this.assertEventLoop();
         this.shutdownOutput(var1, (Throwable)null);
      }

      public final ChannelPromise voidPromise() {
         this.assertEventLoop();
         return this.this$0.unsafeVoidPromise;
      }

      public final void write(Object var1, ChannelPromise var2) {
         this.assertEventLoop();
         ChannelOutboundBuffer var6 = this.outboundBuffer;
         if (var6 == null) {
            this.safeSetFailure(var2, AbstractChannel.WRITE_CLOSED_CHANNEL_EXCEPTION);
            ReferenceCountUtil.release(var1);
         } else {
            Object var5 = var1;

            int var4;
            label90: {
               Throwable var10000;
               label96: {
                  boolean var10001;
                  try {
                     var1 = this.this$0.filterOutboundMessage(var1);
                  } catch (Throwable var12) {
                     var10000 = var12;
                     var10001 = false;
                     break label96;
                  }

                  var5 = var1;

                  label85:
                  try {
                     var4 = this.this$0.pipeline.estimatorHandle().size(var1);
                     break label90;
                  } catch (Throwable var11) {
                     var10000 = var11;
                     var10001 = false;
                     break label85;
                  }
               }

               Throwable var13 = var10000;
               this.safeSetFailure(var2, var13);
               ReferenceCountUtil.release(var5);
               return;
            }

            int var3 = var4;
            if (var4 < 0) {
               var3 = 0;
            }

            var6.addMessage(var1, var3, var2);
         }
      }
   }

   private static final class AnnotatedConnectException extends ConnectException {
      private static final long serialVersionUID = 3901958112696433556L;

      AnnotatedConnectException(ConnectException var1, SocketAddress var2) {
         StringBuilder var3 = new StringBuilder();
         var3.append(var1.getMessage());
         var3.append(": ");
         var3.append(var2);
         super(var3.toString());
         this.initCause(var1);
         this.setStackTrace(var1.getStackTrace());
      }

      public Throwable fillInStackTrace() {
         return this;
      }
   }

   private static final class AnnotatedNoRouteToHostException extends NoRouteToHostException {
      private static final long serialVersionUID = -6801433937592080623L;

      AnnotatedNoRouteToHostException(NoRouteToHostException var1, SocketAddress var2) {
         StringBuilder var3 = new StringBuilder();
         var3.append(var1.getMessage());
         var3.append(": ");
         var3.append(var2);
         super(var3.toString());
         this.initCause(var1);
         this.setStackTrace(var1.getStackTrace());
      }

      public Throwable fillInStackTrace() {
         return this;
      }
   }

   private static final class AnnotatedSocketException extends SocketException {
      private static final long serialVersionUID = 3896743275010454039L;

      AnnotatedSocketException(SocketException var1, SocketAddress var2) {
         StringBuilder var3 = new StringBuilder();
         var3.append(var1.getMessage());
         var3.append(": ");
         var3.append(var2);
         super(var3.toString());
         this.initCause(var1);
         this.setStackTrace(var1.getStackTrace());
      }

      public Throwable fillInStackTrace() {
         return this;
      }
   }

   static final class CloseFuture extends DefaultChannelPromise {
      CloseFuture(AbstractChannel var1) {
         super(var1);
      }

      boolean setClosed() {
         return super.trySuccess();
      }

      public ChannelPromise setFailure(Throwable var1) {
         throw new IllegalStateException();
      }

      public ChannelPromise setSuccess() {
         throw new IllegalStateException();
      }

      public boolean tryFailure(Throwable var1) {
         throw new IllegalStateException();
      }

      public boolean trySuccess() {
         throw new IllegalStateException();
      }
   }
}
