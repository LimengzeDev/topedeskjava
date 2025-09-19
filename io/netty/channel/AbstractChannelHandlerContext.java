package io.netty.channel;

import io.netty.buffer.ByteBufAllocator;
import io.netty.util.Attribute;
import io.netty.util.AttributeKey;
import io.netty.util.DefaultAttributeMap;
import io.netty.util.Recycler;
import io.netty.util.ReferenceCountUtil;
import io.netty.util.ResourceLeakHint;
import io.netty.util.concurrent.EventExecutor;
import io.netty.util.concurrent.OrderedEventExecutor;
import io.netty.util.internal.ObjectUtil;
import io.netty.util.internal.PromiseNotificationUtil;
import io.netty.util.internal.StringUtil;
import io.netty.util.internal.SystemPropertyUtil;
import io.netty.util.internal.ThrowableUtil;
import io.netty.util.internal.logging.InternalLogger;
import io.netty.util.internal.logging.InternalLoggerFactory;
import java.net.SocketAddress;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

abstract class AbstractChannelHandlerContext extends DefaultAttributeMap implements ChannelHandlerContext, ResourceLeakHint {
   static final boolean $assertionsDisabled = false;
   private static final int ADD_COMPLETE = 2;
   private static final int ADD_PENDING = 1;
   private static final AtomicIntegerFieldUpdater<AbstractChannelHandlerContext> HANDLER_STATE_UPDATER;
   private static final int INIT = 0;
   private static final int REMOVE_COMPLETE = 3;
   private static final InternalLogger logger;
   final EventExecutor executor;
   private volatile int handlerState;
   private final boolean inbound;
   private Runnable invokeChannelReadCompleteTask;
   private Runnable invokeChannelWritableStateChangedTask;
   private Runnable invokeFlushTask;
   private Runnable invokeReadTask;
   private final String name;
   volatile AbstractChannelHandlerContext next;
   private final boolean ordered;
   private final boolean outbound;
   private final DefaultChannelPipeline pipeline;
   volatile AbstractChannelHandlerContext prev;
   private ChannelFuture succeededFuture;

   static {
      Class var0 = AbstractChannelHandlerContext.class;
      logger = InternalLoggerFactory.getInstance(var0);
      HANDLER_STATE_UPDATER = AtomicIntegerFieldUpdater.newUpdater(var0, "handlerState");
   }

   AbstractChannelHandlerContext(DefaultChannelPipeline var1, EventExecutor var2, String var3, boolean var4, boolean var5) {
      label11: {
         super();
         boolean var6 = false;
         this.handlerState = 0;
         this.name = (String)ObjectUtil.checkNotNull(var3, "name");
         this.pipeline = var1;
         this.executor = var2;
         this.inbound = var4;
         this.outbound = var5;
         if (var2 != null) {
            var4 = var6;
            if (!(var2 instanceof OrderedEventExecutor)) {
               break label11;
            }
         }

         var4 = true;
      }

      this.ordered = var4;
   }

   private AbstractChannelHandlerContext findContextInbound() {
      AbstractChannelHandlerContext var1 = this;

      AbstractChannelHandlerContext var2;
      do {
         var2 = var1.next;
         var1 = var2;
      } while(!var2.inbound);

      return var2;
   }

   private AbstractChannelHandlerContext findContextOutbound() {
      AbstractChannelHandlerContext var1 = this;

      AbstractChannelHandlerContext var2;
      do {
         var2 = var1.prev;
         var1 = var2;
      } while(!var2.outbound);

      return var2;
   }

   private static boolean inExceptionCaught(Throwable var0) {
      Throwable var5;
      do {
         StackTraceElement[] var4 = var0.getStackTrace();
         if (var4 != null) {
            int var2 = var4.length;

            for(int var1 = 0; var1 < var2; ++var1) {
               StackTraceElement var3 = var4[var1];
               if (var3 == null) {
                  break;
               }

               if ("exceptionCaught".equals(var3.getMethodName())) {
                  return true;
               }
            }
         }

         var5 = var0.getCause();
         var0 = var5;
      } while(var5 != null);

      return false;
   }

   private void invokeBind(SocketAddress var1, ChannelPromise var2) {
      if (this.invokeHandler()) {
         try {
            ((ChannelOutboundHandler)this.handler()).bind(this, var1, var2);
         } catch (Throwable var4) {
            notifyOutboundHandlerException(var4, var2);
            return;
         }
      } else {
         this.bind(var1, var2);
      }

   }

   private void invokeChannelActive() {
      if (this.invokeHandler()) {
         try {
            ((ChannelInboundHandler)this.handler()).channelActive(this);
         } catch (Throwable var3) {
            this.notifyHandlerException(var3);
            return;
         }
      } else {
         this.fireChannelActive();
      }

   }

   static void invokeChannelActive(AbstractChannelHandlerContext var0) {
      EventExecutor var1 = var0.executor();
      if (var1.inEventLoop()) {
         var0.invokeChannelActive();
      } else {
         var1.execute(new Runnable(var0) {
            final AbstractChannelHandlerContext val$next;

            {
               this.val$next = var1;
            }

            public void run() {
               this.val$next.invokeChannelActive();
            }
         });
      }

   }

   private void invokeChannelInactive() {
      if (this.invokeHandler()) {
         try {
            ((ChannelInboundHandler)this.handler()).channelInactive(this);
         } catch (Throwable var3) {
            this.notifyHandlerException(var3);
            return;
         }
      } else {
         this.fireChannelInactive();
      }

   }

   static void invokeChannelInactive(AbstractChannelHandlerContext var0) {
      EventExecutor var1 = var0.executor();
      if (var1.inEventLoop()) {
         var0.invokeChannelInactive();
      } else {
         var1.execute(new Runnable(var0) {
            final AbstractChannelHandlerContext val$next;

            {
               this.val$next = var1;
            }

            public void run() {
               this.val$next.invokeChannelInactive();
            }
         });
      }

   }

   static void invokeChannelRead(AbstractChannelHandlerContext var0, Object var1) {
      var1 = var0.pipeline.touch(ObjectUtil.checkNotNull(var1, "msg"), var0);
      EventExecutor var2 = var0.executor();
      if (var2.inEventLoop()) {
         var0.invokeChannelRead(var1);
      } else {
         var2.execute(new Runnable(var0, var1) {
            final Object val$m;
            final AbstractChannelHandlerContext val$next;

            {
               this.val$next = var1;
               this.val$m = var2;
            }

            public void run() {
               this.val$next.invokeChannelRead(this.val$m);
            }
         });
      }

   }

   private void invokeChannelRead(Object var1) {
      if (this.invokeHandler()) {
         try {
            ((ChannelInboundHandler)this.handler()).channelRead(this, var1);
         } catch (Throwable var3) {
            this.notifyHandlerException(var3);
            return;
         }
      } else {
         this.fireChannelRead(var1);
      }

   }

   private void invokeChannelReadComplete() {
      if (this.invokeHandler()) {
         try {
            ((ChannelInboundHandler)this.handler()).channelReadComplete(this);
         } catch (Throwable var3) {
            this.notifyHandlerException(var3);
            return;
         }
      } else {
         this.fireChannelReadComplete();
      }

   }

   static void invokeChannelReadComplete(AbstractChannelHandlerContext var0) {
      EventExecutor var3 = var0.executor();
      if (var3.inEventLoop()) {
         var0.invokeChannelReadComplete();
      } else {
         Runnable var2 = var0.invokeChannelReadCompleteTask;
         Runnable var1 = var2;
         if (var2 == null) {
            var1 = new Runnable(var0) {
               final AbstractChannelHandlerContext val$next;

               {
                  this.val$next = var1;
               }

               public void run() {
                  this.val$next.invokeChannelReadComplete();
               }
            };
            var0.invokeChannelReadCompleteTask = var1;
         }

         var3.execute(var1);
      }

   }

   private void invokeChannelRegistered() {
      if (this.invokeHandler()) {
         try {
            ((ChannelInboundHandler)this.handler()).channelRegistered(this);
         } catch (Throwable var3) {
            this.notifyHandlerException(var3);
            return;
         }
      } else {
         this.fireChannelRegistered();
      }

   }

   static void invokeChannelRegistered(AbstractChannelHandlerContext var0) {
      EventExecutor var1 = var0.executor();
      if (var1.inEventLoop()) {
         var0.invokeChannelRegistered();
      } else {
         var1.execute(new Runnable(var0) {
            final AbstractChannelHandlerContext val$next;

            {
               this.val$next = var1;
            }

            public void run() {
               this.val$next.invokeChannelRegistered();
            }
         });
      }

   }

   private void invokeChannelUnregistered() {
      if (this.invokeHandler()) {
         try {
            ((ChannelInboundHandler)this.handler()).channelUnregistered(this);
         } catch (Throwable var3) {
            this.notifyHandlerException(var3);
            return;
         }
      } else {
         this.fireChannelUnregistered();
      }

   }

   static void invokeChannelUnregistered(AbstractChannelHandlerContext var0) {
      EventExecutor var1 = var0.executor();
      if (var1.inEventLoop()) {
         var0.invokeChannelUnregistered();
      } else {
         var1.execute(new Runnable(var0) {
            final AbstractChannelHandlerContext val$next;

            {
               this.val$next = var1;
            }

            public void run() {
               this.val$next.invokeChannelUnregistered();
            }
         });
      }

   }

   private void invokeChannelWritabilityChanged() {
      if (this.invokeHandler()) {
         try {
            ((ChannelInboundHandler)this.handler()).channelWritabilityChanged(this);
         } catch (Throwable var3) {
            this.notifyHandlerException(var3);
            return;
         }
      } else {
         this.fireChannelWritabilityChanged();
      }

   }

   static void invokeChannelWritabilityChanged(AbstractChannelHandlerContext var0) {
      EventExecutor var3 = var0.executor();
      if (var3.inEventLoop()) {
         var0.invokeChannelWritabilityChanged();
      } else {
         Runnable var2 = var0.invokeChannelWritableStateChangedTask;
         Runnable var1 = var2;
         if (var2 == null) {
            var1 = new Runnable(var0) {
               final AbstractChannelHandlerContext val$next;

               {
                  this.val$next = var1;
               }

               public void run() {
                  this.val$next.invokeChannelWritabilityChanged();
               }
            };
            var0.invokeChannelWritableStateChangedTask = var1;
         }

         var3.execute(var1);
      }

   }

   private void invokeClose(ChannelPromise var1) {
      if (this.invokeHandler()) {
         try {
            ((ChannelOutboundHandler)this.handler()).close(this, var1);
         } catch (Throwable var4) {
            notifyOutboundHandlerException(var4, var1);
            return;
         }
      } else {
         this.close(var1);
      }

   }

   private void invokeConnect(SocketAddress var1, SocketAddress var2, ChannelPromise var3) {
      if (this.invokeHandler()) {
         try {
            ((ChannelOutboundHandler)this.handler()).connect(this, var1, var2, var3);
         } catch (Throwable var5) {
            notifyOutboundHandlerException(var5, var3);
            return;
         }
      } else {
         this.connect(var1, var2, var3);
      }

   }

   private void invokeDeregister(ChannelPromise var1) {
      if (this.invokeHandler()) {
         try {
            ((ChannelOutboundHandler)this.handler()).deregister(this, var1);
         } catch (Throwable var4) {
            notifyOutboundHandlerException(var4, var1);
            return;
         }
      } else {
         this.deregister(var1);
      }

   }

   private void invokeDisconnect(ChannelPromise var1) {
      if (this.invokeHandler()) {
         try {
            ((ChannelOutboundHandler)this.handler()).disconnect(this, var1);
         } catch (Throwable var4) {
            notifyOutboundHandlerException(var4, var1);
            return;
         }
      } else {
         this.disconnect(var1);
      }

   }

   static void invokeExceptionCaught(AbstractChannelHandlerContext var0, Throwable var1) {
      ObjectUtil.checkNotNull(var1, "cause");
      EventExecutor var3 = var0.executor();
      if (var3.inEventLoop()) {
         var0.invokeExceptionCaught(var1);
      } else {
         label33:
         try {
            Runnable var6 = new Runnable(var0, var1) {
               final Throwable val$cause;
               final AbstractChannelHandlerContext val$next;

               {
                  this.val$next = var1;
                  this.val$cause = var2;
               }

               public void run() {
                  this.val$next.invokeExceptionCaught(this.val$cause);
               }
            };
            var3.execute(var6);
         } catch (Throwable var5) {
            InternalLogger var2 = logger;
            if (var2.isWarnEnabled()) {
               var2.warn("Failed to submit an exceptionCaught() event.", var5);
               var2.warn("The exceptionCaught() event that was failed to submit was:", var1);
            }
            break label33;
         }
      }

   }

   private void invokeExceptionCaught(Throwable var1) {
      if (this.invokeHandler()) {
         label39:
         try {
            this.handler().exceptionCaught(this, var1);
         } catch (Throwable var5) {
            InternalLogger var2 = logger;
            if (var2.isDebugEnabled()) {
               var2.debug("An exception {}was thrown by a user handler's exceptionCaught() method while handling the following exception:", ThrowableUtil.stackTraceToString(var5), var1);
            } else if (var2.isWarnEnabled()) {
               var2.warn("An exception '{}' [enable DEBUG level for full stacktrace] was thrown by a user handler's exceptionCaught() method while handling the following exception:", var5, var1);
            }
            break label39;
         }
      } else {
         this.fireExceptionCaught(var1);
      }

   }

   private void invokeFlush() {
      if (this.invokeHandler()) {
         this.invokeFlush0();
      } else {
         this.flush();
      }

   }

   private void invokeFlush0() {
      try {
         ((ChannelOutboundHandler)this.handler()).flush(this);
      } catch (Throwable var3) {
         this.notifyHandlerException(var3);
         return;
      }

   }

   private boolean invokeHandler() {
      int var1 = this.handlerState;
      boolean var3 = true;
      boolean var2 = var3;
      if (var1 != 2) {
         if (!this.ordered && var1 == 1) {
            var2 = var3;
         } else {
            var2 = false;
         }
      }

      return var2;
   }

   private void invokeRead() {
      if (this.invokeHandler()) {
         try {
            ((ChannelOutboundHandler)this.handler()).read(this);
         } catch (Throwable var3) {
            this.notifyHandlerException(var3);
            return;
         }
      } else {
         this.read();
      }

   }

   static void invokeUserEventTriggered(AbstractChannelHandlerContext var0, Object var1) {
      ObjectUtil.checkNotNull(var1, "event");
      EventExecutor var2 = var0.executor();
      if (var2.inEventLoop()) {
         var0.invokeUserEventTriggered(var1);
      } else {
         var2.execute(new Runnable(var0, var1) {
            final Object val$event;
            final AbstractChannelHandlerContext val$next;

            {
               this.val$next = var1;
               this.val$event = var2;
            }

            public void run() {
               this.val$next.invokeUserEventTriggered(this.val$event);
            }
         });
      }

   }

   private void invokeUserEventTriggered(Object var1) {
      if (this.invokeHandler()) {
         try {
            ((ChannelInboundHandler)this.handler()).userEventTriggered(this, var1);
         } catch (Throwable var3) {
            this.notifyHandlerException(var3);
            return;
         }
      } else {
         this.fireUserEventTriggered(var1);
      }

   }

   private void invokeWrite(Object var1, ChannelPromise var2) {
      if (this.invokeHandler()) {
         this.invokeWrite0(var1, var2);
      } else {
         this.write(var1, var2);
      }

   }

   private void invokeWrite0(Object var1, ChannelPromise var2) {
      try {
         ((ChannelOutboundHandler)this.handler()).write(this, var1, var2);
      } catch (Throwable var4) {
         notifyOutboundHandlerException(var4, var2);
         return;
      }

   }

   private void invokeWriteAndFlush(Object var1, ChannelPromise var2) {
      if (this.invokeHandler()) {
         this.invokeWrite0(var1, var2);
         this.invokeFlush0();
      } else {
         this.writeAndFlush(var1, var2);
      }

   }

   private boolean isNotValidPromise(ChannelPromise var1, boolean var2) {
      Objects.requireNonNull(var1, "promise");
      if (var1.isDone()) {
         if (var1.isCancelled()) {
            return true;
         } else {
            StringBuilder var3 = new StringBuilder();
            var3.append("promise already done: ");
            var3.append(var1);
            throw new IllegalArgumentException(var3.toString());
         }
      } else if (var1.channel() == this.channel()) {
         if (var1.getClass() == DefaultChannelPromise.class) {
            return false;
         } else {
            StringBuilder var4;
            if (!var2 && var1 instanceof VoidChannelPromise) {
               var4 = new StringBuilder();
               var4.append(StringUtil.simpleClassName(VoidChannelPromise.class));
               var4.append(" not allowed for this operation");
               throw new IllegalArgumentException(var4.toString());
            } else if (!(var1 instanceof AbstractChannel.CloseFuture)) {
               return false;
            } else {
               var4 = new StringBuilder();
               var4.append(StringUtil.simpleClassName(AbstractChannel.CloseFuture.class));
               var4.append(" not allowed in a pipeline");
               throw new IllegalArgumentException(var4.toString());
            }
         }
      } else {
         throw new IllegalArgumentException(String.format("promise.channel does not match: %s (expected: %s)", var1.channel(), this.channel()));
      }
   }

   private void notifyHandlerException(Throwable var1) {
      if (inExceptionCaught(var1)) {
         InternalLogger var2 = logger;
         if (var2.isWarnEnabled()) {
            var2.warn("An exception was thrown by a user handler while handling an exceptionCaught event", var1);
         }

      } else {
         this.invokeExceptionCaught(var1);
      }
   }

   private static void notifyOutboundHandlerException(Throwable var0, ChannelPromise var1) {
      InternalLogger var2;
      if (var1 instanceof VoidChannelPromise) {
         var2 = null;
      } else {
         var2 = logger;
      }

      PromiseNotificationUtil.tryFailure(var1, var0, var2);
   }

   private static void safeExecute(EventExecutor var0, Runnable var1, ChannelPromise var2, Object var3) {
      try {
         var0.execute(var1);
      } catch (Throwable var9) {
         Throwable var10 = var9;

         try {
            var2.setFailure(var10);
            return;
         } finally {
            if (var3 != null) {
               ReferenceCountUtil.release(var3);
            }

         }
      }

   }

   private void write(Object var1, boolean var2, ChannelPromise var3) {
      AbstractChannelHandlerContext var6 = this.findContextOutbound();
      Object var4 = this.pipeline.touch(var1, var6);
      EventExecutor var5 = var6.executor();
      if (var5.inEventLoop()) {
         if (var2) {
            var6.invokeWriteAndFlush(var4, var3);
         } else {
            var6.invokeWrite(var4, var3);
         }
      } else {
         if (var2) {
            var1 = AbstractChannelHandlerContext.WriteAndFlushTask.newInstance(var6, var4, var3);
         } else {
            var1 = AbstractChannelHandlerContext.WriteTask.newInstance(var6, var4, var3);
         }

         safeExecute(var5, (Runnable)var1, var3, var4);
      }

   }

   public ByteBufAllocator alloc() {
      return this.channel().config().getAllocator();
   }

   public <T> Attribute<T> attr(AttributeKey<T> var1) {
      return this.channel().attr(var1);
   }

   public ChannelFuture bind(SocketAddress var1) {
      return this.bind(var1, this.newPromise());
   }

   public ChannelFuture bind(SocketAddress var1, ChannelPromise var2) {
      Objects.requireNonNull(var1, "localAddress");
      if (this.isNotValidPromise(var2, false)) {
         return var2;
      } else {
         AbstractChannelHandlerContext var3 = this.findContextOutbound();
         EventExecutor var4 = var3.executor();
         if (var4.inEventLoop()) {
            var3.invokeBind(var1, var2);
         } else {
            safeExecute(var4, new Runnable(this, var3, var1, var2) {
               final AbstractChannelHandlerContext this$0;
               final SocketAddress val$localAddress;
               final AbstractChannelHandlerContext val$next;
               final ChannelPromise val$promise;

               {
                  this.this$0 = var1;
                  this.val$next = var2;
                  this.val$localAddress = var3;
                  this.val$promise = var4;
               }

               public void run() {
                  this.val$next.invokeBind(this.val$localAddress, this.val$promise);
               }
            }, var2, (Object)null);
         }

         return var2;
      }
   }

   public Channel channel() {
      return this.pipeline.channel();
   }

   public ChannelFuture close() {
      return this.close(this.newPromise());
   }

   public ChannelFuture close(ChannelPromise var1) {
      if (this.isNotValidPromise(var1, false)) {
         return var1;
      } else {
         AbstractChannelHandlerContext var2 = this.findContextOutbound();
         EventExecutor var3 = var2.executor();
         if (var3.inEventLoop()) {
            var2.invokeClose(var1);
         } else {
            safeExecute(var3, new Runnable(this, var2, var1) {
               final AbstractChannelHandlerContext this$0;
               final AbstractChannelHandlerContext val$next;
               final ChannelPromise val$promise;

               {
                  this.this$0 = var1;
                  this.val$next = var2;
                  this.val$promise = var3;
               }

               public void run() {
                  this.val$next.invokeClose(this.val$promise);
               }
            }, var1, (Object)null);
         }

         return var1;
      }
   }

   public ChannelFuture connect(SocketAddress var1) {
      return this.connect(var1, this.newPromise());
   }

   public ChannelFuture connect(SocketAddress var1, ChannelPromise var2) {
      return this.connect(var1, (SocketAddress)null, var2);
   }

   public ChannelFuture connect(SocketAddress var1, SocketAddress var2) {
      return this.connect(var1, var2, this.newPromise());
   }

   public ChannelFuture connect(SocketAddress var1, SocketAddress var2, ChannelPromise var3) {
      Objects.requireNonNull(var1, "remoteAddress");
      if (this.isNotValidPromise(var3, false)) {
         return var3;
      } else {
         AbstractChannelHandlerContext var5 = this.findContextOutbound();
         EventExecutor var4 = var5.executor();
         if (var4.inEventLoop()) {
            var5.invokeConnect(var1, var2, var3);
         } else {
            safeExecute(var4, new Runnable(this, var5, var1, var2, var3) {
               final AbstractChannelHandlerContext this$0;
               final SocketAddress val$localAddress;
               final AbstractChannelHandlerContext val$next;
               final ChannelPromise val$promise;
               final SocketAddress val$remoteAddress;

               {
                  this.this$0 = var1;
                  this.val$next = var2;
                  this.val$remoteAddress = var3;
                  this.val$localAddress = var4;
                  this.val$promise = var5;
               }

               public void run() {
                  this.val$next.invokeConnect(this.val$remoteAddress, this.val$localAddress, this.val$promise);
               }
            }, var3, (Object)null);
         }

         return var3;
      }
   }

   public ChannelFuture deregister() {
      return this.deregister(this.newPromise());
   }

   public ChannelFuture deregister(ChannelPromise var1) {
      if (this.isNotValidPromise(var1, false)) {
         return var1;
      } else {
         AbstractChannelHandlerContext var2 = this.findContextOutbound();
         EventExecutor var3 = var2.executor();
         if (var3.inEventLoop()) {
            var2.invokeDeregister(var1);
         } else {
            safeExecute(var3, new Runnable(this, var2, var1) {
               final AbstractChannelHandlerContext this$0;
               final AbstractChannelHandlerContext val$next;
               final ChannelPromise val$promise;

               {
                  this.this$0 = var1;
                  this.val$next = var2;
                  this.val$promise = var3;
               }

               public void run() {
                  this.val$next.invokeDeregister(this.val$promise);
               }
            }, var1, (Object)null);
         }

         return var1;
      }
   }

   public ChannelFuture disconnect() {
      return this.disconnect(this.newPromise());
   }

   public ChannelFuture disconnect(ChannelPromise var1) {
      if (this.isNotValidPromise(var1, false)) {
         return var1;
      } else {
         AbstractChannelHandlerContext var2 = this.findContextOutbound();
         EventExecutor var3 = var2.executor();
         if (var3.inEventLoop()) {
            if (!this.channel().metadata().hasDisconnect()) {
               var2.invokeClose(var1);
            } else {
               var2.invokeDisconnect(var1);
            }
         } else {
            safeExecute(var3, new Runnable(this, var2, var1) {
               final AbstractChannelHandlerContext this$0;
               final AbstractChannelHandlerContext val$next;
               final ChannelPromise val$promise;

               {
                  this.this$0 = var1;
                  this.val$next = var2;
                  this.val$promise = var3;
               }

               public void run() {
                  if (!this.this$0.channel().metadata().hasDisconnect()) {
                     this.val$next.invokeClose(this.val$promise);
                  } else {
                     this.val$next.invokeDisconnect(this.val$promise);
                  }

               }
            }, var1, (Object)null);
         }

         return var1;
      }
   }

   public EventExecutor executor() {
      EventExecutor var2 = this.executor;
      Object var1 = var2;
      if (var2 == null) {
         var1 = this.channel().eventLoop();
      }

      return (EventExecutor)var1;
   }

   public ChannelHandlerContext fireChannelActive() {
      invokeChannelActive(this.findContextInbound());
      return this;
   }

   public ChannelHandlerContext fireChannelInactive() {
      invokeChannelInactive(this.findContextInbound());
      return this;
   }

   public ChannelHandlerContext fireChannelRead(Object var1) {
      invokeChannelRead(this.findContextInbound(), var1);
      return this;
   }

   public ChannelHandlerContext fireChannelReadComplete() {
      invokeChannelReadComplete(this.findContextInbound());
      return this;
   }

   public ChannelHandlerContext fireChannelRegistered() {
      invokeChannelRegistered(this.findContextInbound());
      return this;
   }

   public ChannelHandlerContext fireChannelUnregistered() {
      invokeChannelUnregistered(this.findContextInbound());
      return this;
   }

   public ChannelHandlerContext fireChannelWritabilityChanged() {
      invokeChannelWritabilityChanged(this.findContextInbound());
      return this;
   }

   public ChannelHandlerContext fireExceptionCaught(Throwable var1) {
      invokeExceptionCaught(this.next, var1);
      return this;
   }

   public ChannelHandlerContext fireUserEventTriggered(Object var1) {
      invokeUserEventTriggered(this.findContextInbound(), var1);
      return this;
   }

   public ChannelHandlerContext flush() {
      AbstractChannelHandlerContext var4 = this.findContextOutbound();
      EventExecutor var3 = var4.executor();
      if (var3.inEventLoop()) {
         var4.invokeFlush();
      } else {
         Runnable var2 = var4.invokeFlushTask;
         Runnable var1 = var2;
         if (var2 == null) {
            var1 = new Runnable(this, var4) {
               final AbstractChannelHandlerContext this$0;
               final AbstractChannelHandlerContext val$next;

               {
                  this.this$0 = var1;
                  this.val$next = var2;
               }

               public void run() {
                  this.val$next.invokeFlush();
               }
            };
            var4.invokeFlushTask = var1;
         }

         safeExecute(var3, var1, this.channel().voidPromise(), (Object)null);
      }

      return this;
   }

   public <T> boolean hasAttr(AttributeKey<T> var1) {
      return this.channel().hasAttr(var1);
   }

   public boolean isRemoved() {
      boolean var1;
      if (this.handlerState == 3) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public String name() {
      return this.name;
   }

   public ChannelFuture newFailedFuture(Throwable var1) {
      return new FailedChannelFuture(this.channel(), this.executor(), var1);
   }

   public ChannelProgressivePromise newProgressivePromise() {
      return new DefaultChannelProgressivePromise(this.channel(), this.executor());
   }

   public ChannelPromise newPromise() {
      return new DefaultChannelPromise(this.channel(), this.executor());
   }

   public ChannelFuture newSucceededFuture() {
      ChannelFuture var2 = this.succeededFuture;
      Object var1 = var2;
      if (var2 == null) {
         var1 = new SucceededChannelFuture(this.channel(), this.executor());
         this.succeededFuture = (ChannelFuture)var1;
      }

      return (ChannelFuture)var1;
   }

   public ChannelPipeline pipeline() {
      return this.pipeline;
   }

   public ChannelHandlerContext read() {
      AbstractChannelHandlerContext var4 = this.findContextOutbound();
      EventExecutor var3 = var4.executor();
      if (var3.inEventLoop()) {
         var4.invokeRead();
      } else {
         Runnable var2 = var4.invokeReadTask;
         Runnable var1 = var2;
         if (var2 == null) {
            var1 = new Runnable(this, var4) {
               final AbstractChannelHandlerContext this$0;
               final AbstractChannelHandlerContext val$next;

               {
                  this.this$0 = var1;
                  this.val$next = var2;
               }

               public void run() {
                  this.val$next.invokeRead();
               }
            };
            var4.invokeReadTask = var1;
         }

         var3.execute(var1);
      }

      return this;
   }

   final void setAddComplete() {
      int var1;
      do {
         var1 = this.handlerState;
      } while(var1 != 3 && !HANDLER_STATE_UPDATER.compareAndSet(this, var1, 2));

   }

   final void setAddPending() {
      HANDLER_STATE_UPDATER.compareAndSet(this, 0, 1);
   }

   final void setRemoved() {
      this.handlerState = 3;
   }

   public String toHintString() {
      StringBuilder var1 = new StringBuilder();
      var1.append('\'');
      var1.append(this.name);
      var1.append("' will handle the message from this point.");
      return var1.toString();
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append(StringUtil.simpleClassName(ChannelHandlerContext.class));
      var1.append('(');
      var1.append(this.name);
      var1.append(", ");
      var1.append(this.channel());
      var1.append(')');
      return var1.toString();
   }

   public ChannelPromise voidPromise() {
      return this.channel().voidPromise();
   }

   public ChannelFuture write(Object var1) {
      return this.write(var1, this.newPromise());
   }

   public ChannelFuture write(Object var1, ChannelPromise var2) {
      Objects.requireNonNull(var1, "msg");

      try {
         if (this.isNotValidPromise(var2, true)) {
            ReferenceCountUtil.release(var1);
            return var2;
         }
      } catch (RuntimeException var3) {
         ReferenceCountUtil.release(var1);
         throw var3;
      }

      this.write(var1, false, var2);
      return var2;
   }

   public ChannelFuture writeAndFlush(Object var1) {
      return this.writeAndFlush(var1, this.newPromise());
   }

   public ChannelFuture writeAndFlush(Object var1, ChannelPromise var2) {
      Objects.requireNonNull(var1, "msg");
      if (this.isNotValidPromise(var2, true)) {
         ReferenceCountUtil.release(var1);
         return var2;
      } else {
         this.write(var1, true, var2);
         return var2;
      }
   }

   abstract static class AbstractWriteTask implements Runnable {
      private static final boolean ESTIMATE_TASK_SIZE_ON_SUBMIT = SystemPropertyUtil.getBoolean("io.netty.transport.estimateSizeOnSubmit", true);
      private static final int WRITE_TASK_OVERHEAD = SystemPropertyUtil.getInt("io.netty.transport.writeTaskSizeOverhead", 48);
      private AbstractChannelHandlerContext ctx;
      private final Recycler.Handle<AbstractWriteTask> handle;
      private Object msg;
      private ChannelPromise promise;
      private int size;

      private AbstractWriteTask(Recycler.Handle<? extends AbstractWriteTask> var1) {
         this.handle = var1;
      }

      // $FF: synthetic method
      AbstractWriteTask(Recycler.Handle var1, Object var2) {
         this(var1);
      }

      protected static void init(AbstractWriteTask var0, AbstractChannelHandlerContext var1, Object var2, ChannelPromise var3) {
         var0.ctx = var1;
         var0.msg = var2;
         var0.promise = var3;
         if (ESTIMATE_TASK_SIZE_ON_SUBMIT) {
            var0.size = var1.pipeline.estimatorHandle().size(var2) + WRITE_TASK_OVERHEAD;
            var1.pipeline.incrementPendingOutboundBytes((long)var0.size);
         } else {
            var0.size = 0;
         }

      }

      public final void run() {
         try {
            if (ESTIMATE_TASK_SIZE_ON_SUBMIT) {
               this.ctx.pipeline.decrementPendingOutboundBytes((long)this.size);
            }

            this.write(this.ctx, this.msg, this.promise);
         } finally {
            this.ctx = null;
            this.msg = null;
            this.promise = null;
            this.handle.recycle(this);
         }

      }

      protected void write(AbstractChannelHandlerContext var1, Object var2, ChannelPromise var3) {
         var1.invokeWrite(var2, var3);
      }
   }

   static final class WriteAndFlushTask extends AbstractWriteTask {
      private static final Recycler<WriteAndFlushTask> RECYCLER = new Recycler<WriteAndFlushTask>() {
         protected WriteAndFlushTask newObject(Recycler.Handle<WriteAndFlushTask> var1) {
            return new WriteAndFlushTask(var1);
         }
      };

      private WriteAndFlushTask(Recycler.Handle<WriteAndFlushTask> var1) {
         super(var1, null);
      }

      // $FF: synthetic method
      WriteAndFlushTask(Recycler.Handle var1, Object var2) {
         this(var1);
      }

      private static WriteAndFlushTask newInstance(AbstractChannelHandlerContext var0, Object var1, ChannelPromise var2) {
         WriteAndFlushTask var3 = (WriteAndFlushTask)RECYCLER.get();
         init(var3, var0, var1, var2);
         return var3;
      }

      public void write(AbstractChannelHandlerContext var1, Object var2, ChannelPromise var3) {
         super.write(var1, var2, var3);
         var1.invokeFlush();
      }
   }

   static final class WriteTask extends AbstractWriteTask implements SingleThreadEventLoop.NonWakeupRunnable {
      private static final Recycler<WriteTask> RECYCLER = new Recycler<WriteTask>() {
         protected WriteTask newObject(Recycler.Handle<WriteTask> var1) {
            return new WriteTask(var1);
         }
      };

      private WriteTask(Recycler.Handle<WriteTask> var1) {
         super(var1, null);
      }

      // $FF: synthetic method
      WriteTask(Recycler.Handle var1, Object var2) {
         this(var1);
      }

      private static WriteTask newInstance(AbstractChannelHandlerContext var0, Object var1, ChannelPromise var2) {
         WriteTask var3 = (WriteTask)RECYCLER.get();
         init(var3, var0, var1, var2);
         return var3;
      }
   }
}
