package io.netty.channel;

import io.netty.util.NettyRuntime;
import io.netty.util.concurrent.DefaultThreadFactory;
import io.netty.util.concurrent.EventExecutorChooserFactory;
import io.netty.util.concurrent.MultithreadEventExecutorGroup;
import io.netty.util.internal.SystemPropertyUtil;
import io.netty.util.internal.logging.InternalLogger;
import io.netty.util.internal.logging.InternalLoggerFactory;
import java.util.concurrent.Executor;
import java.util.concurrent.ThreadFactory;

public abstract class MultithreadEventLoopGroup extends MultithreadEventExecutorGroup implements EventLoopGroup {
   private static final int DEFAULT_EVENT_LOOP_THREADS;
   private static final InternalLogger logger;

   static {
      InternalLogger var1 = InternalLoggerFactory.getInstance(MultithreadEventLoopGroup.class);
      logger = var1;
      int var0 = Math.max(1, SystemPropertyUtil.getInt("io.netty.eventLoopThreads", NettyRuntime.availableProcessors() * 2));
      DEFAULT_EVENT_LOOP_THREADS = var0;
      if (var1.isDebugEnabled()) {
         var1.debug("-Dio.netty.eventLoopThreads: {}", (Object)var0);
      }

   }

   protected MultithreadEventLoopGroup(int var1, Executor var2, EventExecutorChooserFactory var3, Object... var4) {
      int var5 = var1;
      if (var1 == 0) {
         var5 = DEFAULT_EVENT_LOOP_THREADS;
      }

      super(var5, var2, var3, var4);
   }

   protected MultithreadEventLoopGroup(int var1, Executor var2, Object... var3) {
      int var4 = var1;
      if (var1 == 0) {
         var4 = DEFAULT_EVENT_LOOP_THREADS;
      }

      super(var4, var2, var3);
   }

   protected MultithreadEventLoopGroup(int var1, ThreadFactory var2, Object... var3) {
      int var4 = var1;
      if (var1 == 0) {
         var4 = DEFAULT_EVENT_LOOP_THREADS;
      }

      super(var4, var2, var3);
   }

   protected abstract EventLoop newChild(Executor var1, Object... var2) throws Exception;

   protected ThreadFactory newDefaultThreadFactory() {
      return new DefaultThreadFactory(this.getClass(), 10);
   }

   public EventLoop next() {
      return (EventLoop)super.next();
   }

   public ChannelFuture register(Channel var1) {
      return this.next().register(var1);
   }

   @Deprecated
   public ChannelFuture register(Channel var1, ChannelPromise var2) {
      return this.next().register(var1, var2);
   }

   public ChannelFuture register(ChannelPromise var1) {
      return this.next().register(var1);
   }
}
