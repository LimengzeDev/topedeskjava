package io.netty.channel.embedded;

import io.netty.channel.Channel;
import io.netty.channel.ChannelFuture;
import io.netty.channel.ChannelPromise;
import io.netty.channel.DefaultChannelPromise;
import io.netty.channel.EventLoop;
import io.netty.channel.EventLoopGroup;
import io.netty.util.concurrent.AbstractScheduledEventExecutor;
import io.netty.util.concurrent.Future;
import io.netty.util.internal.ObjectUtil;
import java.util.ArrayDeque;
import java.util.Objects;
import java.util.Queue;
import java.util.concurrent.TimeUnit;

final class EmbeddedEventLoop extends AbstractScheduledEventExecutor implements EventLoop {
   private final Queue<Runnable> tasks = new ArrayDeque(2);

   public boolean awaitTermination(long var1, TimeUnit var3) {
      return false;
   }

   protected void cancelScheduledTasks() {
      super.cancelScheduledTasks();
   }

   public void execute(Runnable var1) {
      Objects.requireNonNull(var1, "command");
      this.tasks.add(var1);
   }

   public boolean inEventLoop() {
      return true;
   }

   public boolean inEventLoop(Thread var1) {
      return true;
   }

   public boolean isShutdown() {
      return false;
   }

   public boolean isShuttingDown() {
      return false;
   }

   public boolean isTerminated() {
      return false;
   }

   public EventLoop next() {
      return (EventLoop)super.next();
   }

   long nextScheduledTask() {
      return this.nextScheduledTaskNano();
   }

   public EventLoopGroup parent() {
      return (EventLoopGroup)super.parent();
   }

   public ChannelFuture register(Channel var1) {
      return this.register((ChannelPromise)(new DefaultChannelPromise(var1, this)));
   }

   @Deprecated
   public ChannelFuture register(Channel var1, ChannelPromise var2) {
      var1.unsafe().register(this, var2);
      return var2;
   }

   public ChannelFuture register(ChannelPromise var1) {
      ObjectUtil.checkNotNull(var1, "promise");
      var1.channel().unsafe().register(this, var1);
      return var1;
   }

   long runScheduledTasks() {
      long var1 = AbstractScheduledEventExecutor.nanoTime();

      while(true) {
         Runnable var3 = this.pollScheduledTask(var1);
         if (var3 == null) {
            return this.nextScheduledTaskNano();
         }

         var3.run();
      }
   }

   void runTasks() {
      while(true) {
         Runnable var1 = (Runnable)this.tasks.poll();
         if (var1 == null) {
            return;
         }

         var1.run();
      }
   }

   @Deprecated
   public void shutdown() {
      throw new UnsupportedOperationException();
   }

   public Future<?> shutdownGracefully(long var1, long var3, TimeUnit var5) {
      throw new UnsupportedOperationException();
   }

   public Future<?> terminationFuture() {
      throw new UnsupportedOperationException();
   }
}
