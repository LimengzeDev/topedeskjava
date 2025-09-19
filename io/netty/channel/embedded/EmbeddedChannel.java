package io.netty.channel.embedded;

import io.netty.channel.AbstractChannel;
import io.netty.channel.Channel;
import io.netty.channel.ChannelConfig;
import io.netty.channel.ChannelFuture;
import io.netty.channel.ChannelFutureListener;
import io.netty.channel.ChannelHandler;
import io.netty.channel.ChannelId;
import io.netty.channel.ChannelInitializer;
import io.netty.channel.ChannelMetadata;
import io.netty.channel.ChannelOutboundBuffer;
import io.netty.channel.ChannelPipeline;
import io.netty.channel.ChannelPromise;
import io.netty.channel.DefaultChannelConfig;
import io.netty.channel.DefaultChannelPipeline;
import io.netty.channel.EventLoop;
import io.netty.channel.RecvByteBufAllocator;
import io.netty.util.ReferenceCountUtil;
import io.netty.util.internal.ObjectUtil;
import io.netty.util.internal.PlatformDependent;
import io.netty.util.internal.RecyclableArrayList;
import io.netty.util.internal.logging.InternalLogger;
import io.netty.util.internal.logging.InternalLoggerFactory;
import java.net.SocketAddress;
import java.nio.channels.ClosedChannelException;
import java.util.ArrayDeque;
import java.util.Queue;

public class EmbeddedChannel extends AbstractChannel {
   static final boolean $assertionsDisabled = false;
   private static final ChannelHandler[] EMPTY_HANDLERS = new ChannelHandler[0];
   private static final SocketAddress LOCAL_ADDRESS = new EmbeddedSocketAddress();
   private static final ChannelMetadata METADATA_DISCONNECT = new ChannelMetadata(true);
   private static final ChannelMetadata METADATA_NO_DISCONNECT = new ChannelMetadata(false);
   private static final SocketAddress REMOTE_ADDRESS = new EmbeddedSocketAddress();
   private static final InternalLogger logger = InternalLoggerFactory.getInstance(EmbeddedChannel.class);
   private final ChannelConfig config;
   private Queue<Object> inboundMessages;
   private Throwable lastException;
   private final EmbeddedEventLoop loop;
   private final ChannelMetadata metadata;
   private Queue<Object> outboundMessages;
   private final ChannelFutureListener recordExceptionListener;
   private State state;

   public EmbeddedChannel() {
      this(EMPTY_HANDLERS);
   }

   public EmbeddedChannel(ChannelId var1) {
      this(var1, EMPTY_HANDLERS);
   }

   public EmbeddedChannel(ChannelId var1, boolean var2, ChannelConfig var3, ChannelHandler... var4) {
      super((Channel)null, var1);
      this.loop = new EmbeddedEventLoop();
      this.recordExceptionListener = new ChannelFutureListener(this) {
         final EmbeddedChannel this$0;

         {
            this.this$0 = var1;
         }

         public void operationComplete(ChannelFuture var1) throws Exception {
            this.this$0.recordException(var1);
         }
      };
      this.metadata = metadata(var2);
      this.config = (ChannelConfig)ObjectUtil.checkNotNull(var3, "config");
      this.setup(true, var4);
   }

   public EmbeddedChannel(ChannelId var1, boolean var2, boolean var3, ChannelHandler... var4) {
      super((Channel)null, var1);
      this.loop = new EmbeddedEventLoop();
      this.recordExceptionListener = new ChannelFutureListener(this) {
         final EmbeddedChannel this$0;

         {
            this.this$0 = var1;
         }

         public void operationComplete(ChannelFuture var1) throws Exception {
            this.this$0.recordException(var1);
         }
      };
      this.metadata = metadata(var3);
      this.config = new DefaultChannelConfig(this);
      this.setup(var2, var4);
   }

   public EmbeddedChannel(ChannelId var1, boolean var2, ChannelHandler... var3) {
      this(var1, true, var2, var3);
   }

   public EmbeddedChannel(ChannelId var1, ChannelHandler... var2) {
      this(var1, false, var2);
   }

   public EmbeddedChannel(boolean var1, boolean var2, ChannelHandler... var3) {
      this(EmbeddedChannelId.INSTANCE, var1, var2, var3);
   }

   public EmbeddedChannel(boolean var1, ChannelHandler... var2) {
      this(EmbeddedChannelId.INSTANCE, var1, var2);
   }

   public EmbeddedChannel(ChannelHandler... var1) {
      this(EmbeddedChannelId.INSTANCE, var1);
   }

   private ChannelFuture checkException(ChannelPromise var1) {
      Throwable var2 = this.lastException;
      if (var2 != null) {
         this.lastException = null;
         if (var1.isVoid()) {
            PlatformDependent.throwException(var2);
         }

         return var1.setFailure(var2);
      } else {
         return var1.setSuccess();
      }
   }

   private boolean checkOpen(boolean var1) {
      if (!this.isOpen()) {
         if (var1) {
            this.recordException((Throwable)(new ClosedChannelException()));
         }

         return false;
      } else {
         return true;
      }
   }

   private boolean finish(boolean var1) {
      this.close();
      boolean var5 = false;

      boolean var2;
      label67: {
         label66: {
            try {
               var5 = true;
               this.checkException();
               if (isNotEmpty(this.inboundMessages)) {
                  var5 = false;
                  break label66;
               }

               var2 = isNotEmpty(this.outboundMessages);
               var5 = false;
            } finally {
               if (var5) {
                  if (var1) {
                     releaseAll(this.inboundMessages);
                     releaseAll(this.outboundMessages);
                  }

               }
            }

            if (!var2) {
               var2 = false;
               break label67;
            }
         }

         var2 = true;
      }

      if (var1) {
         releaseAll(this.inboundMessages);
         releaseAll(this.outboundMessages);
      }

      return var2;
   }

   private void finishPendingTasks(boolean var1) {
      this.runPendingTasks();
      if (var1) {
         this.loop.cancelScheduledTasks();
      }

   }

   private ChannelFuture flushInbound(boolean var1, ChannelPromise var2) {
      if (this.checkOpen(var1)) {
         this.pipeline().fireChannelReadComplete();
         this.runPendingTasks();
      }

      return this.checkException(var2);
   }

   private void flushOutbound0() {
      this.runPendingTasks();
      this.flush();
   }

   private static boolean isNotEmpty(Queue<Object> var0) {
      boolean var1;
      if (var0 != null && !var0.isEmpty()) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   private static ChannelMetadata metadata(boolean var0) {
      ChannelMetadata var1;
      if (var0) {
         var1 = METADATA_DISCONNECT;
      } else {
         var1 = METADATA_NO_DISCONNECT;
      }

      return var1;
   }

   private static Object poll(Queue<Object> var0) {
      Object var1;
      if (var0 != null) {
         var1 = var0.poll();
      } else {
         var1 = null;
      }

      return var1;
   }

   private void recordException(ChannelFuture var1) {
      if (!var1.isSuccess()) {
         this.recordException(var1.cause());
      }

   }

   private void recordException(Throwable var1) {
      if (this.lastException == null) {
         this.lastException = var1;
      } else {
         logger.warn("More than one exception was raised. Will report only the first one and log others.", var1);
      }

   }

   private static boolean releaseAll(Queue<Object> var0) {
      if (!isNotEmpty(var0)) {
         return false;
      } else {
         while(true) {
            Object var1 = var0.poll();
            if (var1 == null) {
               return true;
            }

            ReferenceCountUtil.release(var1);
         }
      }
   }

   private void setup(boolean var1, ChannelHandler... var2) {
      ObjectUtil.checkNotNull(var2, "handlers");
      this.pipeline().addLast(new ChannelInitializer<Channel>(this, var2) {
         final EmbeddedChannel this$0;
         final ChannelHandler[] val$handlers;

         {
            this.this$0 = var1;
            this.val$handlers = var2;
         }

         protected void initChannel(Channel var1) throws Exception {
            ChannelPipeline var4 = var1.pipeline();
            ChannelHandler[] var6 = this.val$handlers;
            int var3 = var6.length;

            for(int var2 = 0; var2 < var3; ++var2) {
               ChannelHandler var5 = var6[var2];
               if (var5 == null) {
                  break;
               }

               var4.addLast(var5);
            }

         }
      });
      if (var1) {
         this.loop.register((Channel)this);
      }

   }

   public void checkException() {
      this.checkException(this.voidPromise());
   }

   public final ChannelFuture close() {
      return this.close(this.newPromise());
   }

   public final ChannelFuture close(ChannelPromise var1) {
      this.runPendingTasks();
      ChannelFuture var2 = super.close(var1);
      this.finishPendingTasks(true);
      return var2;
   }

   public ChannelConfig config() {
      return this.config;
   }

   public final ChannelFuture disconnect() {
      return this.disconnect(this.newPromise());
   }

   public final ChannelFuture disconnect(ChannelPromise var1) {
      ChannelFuture var2 = super.disconnect(var1);
      this.finishPendingTasks(this.metadata.hasDisconnect() ^ true);
      return var2;
   }

   protected void doBeginRead() throws Exception {
   }

   protected void doBind(SocketAddress var1) throws Exception {
   }

   protected void doClose() throws Exception {
      this.state = EmbeddedChannel.State.CLOSED;
   }

   protected void doDisconnect() throws Exception {
      if (!this.metadata.hasDisconnect()) {
         this.doClose();
      }

   }

   protected void doRegister() throws Exception {
      this.state = EmbeddedChannel.State.ACTIVE;
   }

   protected void doWrite(ChannelOutboundBuffer var1) throws Exception {
      while(true) {
         Object var2 = var1.current();
         if (var2 == null) {
            return;
         }

         ReferenceCountUtil.retain(var2);
         this.handleOutboundMessage(var2);
         var1.remove();
      }
   }

   protected final void ensureOpen() {
      if (!this.checkOpen(true)) {
         this.checkException();
      }

   }

   public boolean finish() {
      return this.finish(false);
   }

   public boolean finishAndReleaseAll() {
      return this.finish(true);
   }

   public EmbeddedChannel flushInbound() {
      this.flushInbound(true, this.voidPromise());
      return this;
   }

   public EmbeddedChannel flushOutbound() {
      if (this.checkOpen(true)) {
         this.flushOutbound0();
      }

      this.checkException(this.voidPromise());
      return this;
   }

   protected void handleInboundMessage(Object var1) {
      this.inboundMessages().add(var1);
   }

   protected void handleOutboundMessage(Object var1) {
      this.outboundMessages().add(var1);
   }

   public Queue<Object> inboundMessages() {
      if (this.inboundMessages == null) {
         this.inboundMessages = new ArrayDeque();
      }

      return this.inboundMessages;
   }

   public boolean isActive() {
      boolean var1;
      if (this.state == EmbeddedChannel.State.ACTIVE) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   protected boolean isCompatible(EventLoop var1) {
      return var1 instanceof EmbeddedEventLoop;
   }

   public boolean isOpen() {
      boolean var1;
      if (this.state != EmbeddedChannel.State.CLOSED) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   @Deprecated
   public Queue<Object> lastInboundBuffer() {
      return this.inboundMessages();
   }

   @Deprecated
   public Queue<Object> lastOutboundBuffer() {
      return this.outboundMessages();
   }

   protected SocketAddress localAddress0() {
      SocketAddress var1;
      if (this.isActive()) {
         var1 = LOCAL_ADDRESS;
      } else {
         var1 = null;
      }

      return var1;
   }

   public ChannelMetadata metadata() {
      return this.metadata;
   }

   protected final DefaultChannelPipeline newChannelPipeline() {
      return new EmbeddedChannelPipeline(this, this);
   }

   protected AbstractChannel.AbstractUnsafe newUnsafe() {
      return new EmbeddedUnsafe(this);
   }

   public Queue<Object> outboundMessages() {
      if (this.outboundMessages == null) {
         this.outboundMessages = new ArrayDeque();
      }

      return this.outboundMessages;
   }

   public <T> T readInbound() {
      Object var1 = poll(this.inboundMessages);
      if (var1 != null) {
         ReferenceCountUtil.touch(var1, "Caller of readInbound() will handle the message from this point");
      }

      return var1;
   }

   public <T> T readOutbound() {
      Object var1 = poll(this.outboundMessages);
      if (var1 != null) {
         ReferenceCountUtil.touch(var1, "Caller of readOutbound() will handle the message from this point.");
      }

      return var1;
   }

   public void register() throws Exception {
      Throwable var1 = this.loop.register((Channel)this).cause();
      if (var1 != null) {
         PlatformDependent.throwException(var1);
      }

   }

   public boolean releaseInbound() {
      return releaseAll(this.inboundMessages);
   }

   public boolean releaseOutbound() {
      return releaseAll(this.outboundMessages);
   }

   protected SocketAddress remoteAddress0() {
      SocketAddress var1;
      if (this.isActive()) {
         var1 = REMOTE_ADDRESS;
      } else {
         var1 = null;
      }

      return var1;
   }

   public void runPendingTasks() {
      try {
         this.loop.runTasks();
      } catch (Exception var3) {
         this.recordException((Throwable)var3);
      }

      try {
         this.loop.runScheduledTasks();
      } catch (Exception var2) {
         this.recordException((Throwable)var2);
      }

   }

   public long runScheduledPendingTasks() {
      try {
         long var1 = this.loop.runScheduledTasks();
         return var1;
      } catch (Exception var4) {
         this.recordException((Throwable)var4);
         return this.loop.nextScheduledTask();
      }
   }

   public Channel.Unsafe unsafe() {
      return ((EmbeddedUnsafe)super.unsafe()).wrapped;
   }

   public boolean writeInbound(Object... var1) {
      this.ensureOpen();
      if (var1.length == 0) {
         return isNotEmpty(this.inboundMessages);
      } else {
         ChannelPipeline var4 = this.pipeline();
         int var3 = var1.length;

         for(int var2 = 0; var2 < var3; ++var2) {
            var4.fireChannelRead(var1[var2]);
         }

         this.flushInbound(false, this.voidPromise());
         return isNotEmpty(this.inboundMessages);
      }
   }

   public ChannelFuture writeOneInbound(Object var1) {
      return this.writeOneInbound(var1, this.newPromise());
   }

   public ChannelFuture writeOneInbound(Object var1, ChannelPromise var2) {
      if (this.checkOpen(true)) {
         this.pipeline().fireChannelRead(var1);
      }

      return this.checkException(var2);
   }

   public ChannelFuture writeOneOutbound(Object var1) {
      return this.writeOneOutbound(var1, this.newPromise());
   }

   public ChannelFuture writeOneOutbound(Object var1, ChannelPromise var2) {
      return this.checkOpen(true) ? this.write(var1, var2) : this.checkException(var2);
   }

   public boolean writeOutbound(Object... var1) {
      this.ensureOpen();
      if (var1.length == 0) {
         return isNotEmpty(this.outboundMessages);
      } else {
         RecyclableArrayList var6 = RecyclableArrayList.newInstance(var1.length);

         boolean var5;
         label498: {
            Throwable var10000;
            label504: {
               int var4;
               boolean var10001;
               try {
                  var4 = var1.length;
               } catch (Throwable var49) {
                  var10000 = var49;
                  var10001 = false;
                  break label504;
               }

               byte var3 = 0;

               int var2;
               for(var2 = 0; var2 < var4; ++var2) {
                  Object var7 = var1[var2];
                  if (var7 == null) {
                     break;
                  }

                  try {
                     var6.add(this.write(var7));
                  } catch (Throwable var48) {
                     var10000 = var48;
                     var10001 = false;
                     break label504;
                  }
               }

               try {
                  this.flushOutbound0();
                  var4 = var6.size();
               } catch (Throwable var47) {
                  var10000 = var47;
                  var10001 = false;
                  break label504;
               }

               var2 = var3;

               while(true) {
                  if (var2 >= var4) {
                     try {
                        this.checkException();
                        var5 = isNotEmpty(this.outboundMessages);
                        break label498;
                     } catch (Throwable var44) {
                        var10000 = var44;
                        var10001 = false;
                        break;
                     }
                  }

                  label476: {
                     ChannelFuture var50;
                     try {
                        var50 = (ChannelFuture)var6.get(var2);
                        if (var50.isDone()) {
                           this.recordException(var50);
                           break label476;
                        }
                     } catch (Throwable var46) {
                        var10000 = var46;
                        var10001 = false;
                        break;
                     }

                     try {
                        var50.addListener(this.recordExceptionListener);
                     } catch (Throwable var45) {
                        var10000 = var45;
                        var10001 = false;
                        break;
                     }
                  }

                  ++var2;
               }
            }

            Throwable var51 = var10000;
            var6.recycle();
            throw var51;
         }

         var6.recycle();
         return var5;
      }
   }

   private final class EmbeddedChannelPipeline extends DefaultChannelPipeline {
      final EmbeddedChannel this$0;

      EmbeddedChannelPipeline(EmbeddedChannel var1, EmbeddedChannel var2) {
         super(var2);
         this.this$0 = var1;
      }

      protected void onUnhandledInboundException(Throwable var1) {
         this.this$0.recordException(var1);
      }

      protected void onUnhandledInboundMessage(Object var1) {
         this.this$0.handleInboundMessage(var1);
      }
   }

   private final class EmbeddedUnsafe extends AbstractChannel.AbstractUnsafe {
      final EmbeddedChannel this$0;
      final Channel.Unsafe wrapped;

      private EmbeddedUnsafe(EmbeddedChannel var1) {
         super();
         this.this$0 = var1;
         this.wrapped = new Channel.Unsafe(this) {
            final EmbeddedUnsafe this$1;

            {
               this.this$1 = var1;
            }

            public void beginRead() {
               this.this$1.beginRead();
               this.this$1.this$0.runPendingTasks();
            }

            public void bind(SocketAddress var1, ChannelPromise var2) {
               this.this$1.bind(var1, var2);
               this.this$1.this$0.runPendingTasks();
            }

            public void close(ChannelPromise var1) {
               this.this$1.close(var1);
               this.this$1.this$0.runPendingTasks();
            }

            public void closeForcibly() {
               this.this$1.closeForcibly();
               this.this$1.this$0.runPendingTasks();
            }

            public void connect(SocketAddress var1, SocketAddress var2, ChannelPromise var3) {
               this.this$1.connect(var1, var2, var3);
               this.this$1.this$0.runPendingTasks();
            }

            public void deregister(ChannelPromise var1) {
               this.this$1.deregister(var1);
               this.this$1.this$0.runPendingTasks();
            }

            public void disconnect(ChannelPromise var1) {
               this.this$1.disconnect(var1);
               this.this$1.this$0.runPendingTasks();
            }

            public void flush() {
               this.this$1.flush();
               this.this$1.this$0.runPendingTasks();
            }

            public SocketAddress localAddress() {
               return this.this$1.localAddress();
            }

            public ChannelOutboundBuffer outboundBuffer() {
               return this.this$1.outboundBuffer();
            }

            public RecvByteBufAllocator.Handle recvBufAllocHandle() {
               return this.this$1.recvBufAllocHandle();
            }

            public void register(EventLoop var1, ChannelPromise var2) {
               this.this$1.register(var1, var2);
               this.this$1.this$0.runPendingTasks();
            }

            public SocketAddress remoteAddress() {
               return this.this$1.remoteAddress();
            }

            public ChannelPromise voidPromise() {
               return this.this$1.voidPromise();
            }

            public void write(Object var1, ChannelPromise var2) {
               this.this$1.write(var1, var2);
               this.this$1.this$0.runPendingTasks();
            }
         };
      }

      // $FF: synthetic method
      EmbeddedUnsafe(EmbeddedChannel var1, Object var2) {
         this(var1);
      }

      public void connect(SocketAddress var1, SocketAddress var2, ChannelPromise var3) {
         this.safeSetSuccess(var3);
      }
   }

   private static enum State {
      private static final State[] $VALUES;
      ACTIVE,
      CLOSED,
      OPEN;

      static {
         State var2 = new State("OPEN", 0);
         OPEN = var2;
         State var1 = new State("ACTIVE", 1);
         ACTIVE = var1;
         State var0 = new State("CLOSED", 2);
         CLOSED = var0;
         $VALUES = new State[]{var2, var1, var0};
      }
   }
}
