package io.netty.channel;

import io.netty.util.concurrent.AbstractEventExecutorGroup;
import io.netty.util.concurrent.DefaultPromise;
import io.netty.util.concurrent.EventExecutor;
import io.netty.util.concurrent.Future;
import io.netty.util.concurrent.FutureListener;
import io.netty.util.concurrent.GlobalEventExecutor;
import io.netty.util.concurrent.Promise;
import io.netty.util.concurrent.ThreadPerTaskExecutor;
import io.netty.util.internal.EmptyArrays;
import io.netty.util.internal.PlatformDependent;
import io.netty.util.internal.ReadOnlyIterator;
import io.netty.util.internal.ThrowableUtil;
import java.util.Collections;
import java.util.Iterator;
import java.util.Objects;
import java.util.Queue;
import java.util.Set;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;

public class ThreadPerChannelEventLoopGroup extends AbstractEventExecutorGroup implements EventLoopGroup {
   final Set<EventLoop> activeChildren;
   private final Object[] childArgs;
   private final FutureListener<Object> childTerminationListener;
   final Executor executor;
   final Queue<EventLoop> idleChildren;
   private final int maxChannels;
   private volatile boolean shuttingDown;
   private final Promise<?> terminationFuture;
   private final ChannelException tooManyChannels;

   protected ThreadPerChannelEventLoopGroup() {
      this(0);
   }

   protected ThreadPerChannelEventLoopGroup(int var1) {
      this(var1, Executors.defaultThreadFactory());
   }

   protected ThreadPerChannelEventLoopGroup(int var1, Executor var2, Object... var3) {
      this.activeChildren = Collections.newSetFromMap(PlatformDependent.newConcurrentHashMap());
      this.idleChildren = new ConcurrentLinkedQueue();
      this.terminationFuture = new DefaultPromise(GlobalEventExecutor.INSTANCE);
      this.childTerminationListener = new FutureListener<Object>(this) {
         final ThreadPerChannelEventLoopGroup this$0;

         {
            this.this$0 = var1;
         }

         public void operationComplete(Future<Object> var1) throws Exception {
            if (this.this$0.isTerminated()) {
               this.this$0.terminationFuture.trySuccess((Object)null);
            }

         }
      };
      if (var1 >= 0) {
         Objects.requireNonNull(var2, "executor");
         if (var3 == null) {
            this.childArgs = EmptyArrays.EMPTY_OBJECTS;
         } else {
            this.childArgs = (Object[])var3.clone();
         }

         this.maxChannels = var1;
         this.executor = var2;
         StringBuilder var4 = new StringBuilder();
         var4.append("too many channels (max: ");
         var4.append(var1);
         var4.append(')');
         this.tooManyChannels = (ChannelException)ThrowableUtil.unknownStackTrace(new ChannelException(var4.toString()), ThreadPerChannelEventLoopGroup.class, "nextChild()");
      } else {
         throw new IllegalArgumentException(String.format("maxChannels: %d (expected: >= 0)", var1));
      }
   }

   protected ThreadPerChannelEventLoopGroup(int var1, ThreadFactory var2, Object... var3) {
      this(var1, (Executor)(new ThreadPerTaskExecutor(var2)), var3);
   }

   private EventLoop nextChild() throws Exception {
      if (!this.shuttingDown) {
         EventLoop var2 = (EventLoop)this.idleChildren.poll();
         EventLoop var1 = var2;
         if (var2 == null) {
            if (this.maxChannels > 0 && this.activeChildren.size() >= this.maxChannels) {
               throw this.tooManyChannels;
            }

            var1 = this.newChild(this.childArgs);
            var1.terminationFuture().addListener(this.childTerminationListener);
         }

         this.activeChildren.add(var1);
         return var1;
      } else {
         throw new RejectedExecutionException("shutting down");
      }
   }

   public boolean awaitTermination(long var1, TimeUnit var3) throws InterruptedException {
      var1 = System.nanoTime() + var3.toNanos(var1);
      Iterator var6 = this.activeChildren.iterator();

      long var4;
      EventLoop var7;
      while(var6.hasNext()) {
         var7 = (EventLoop)var6.next();

         while(true) {
            var4 = var1 - System.nanoTime();
            if (var4 <= 0L) {
               return this.isTerminated();
            }

            if (var7.awaitTermination(var4, TimeUnit.NANOSECONDS)) {
               break;
            }
         }
      }

      var6 = this.idleChildren.iterator();

      while(var6.hasNext()) {
         var7 = (EventLoop)var6.next();

         while(true) {
            var4 = var1 - System.nanoTime();
            if (var4 <= 0L) {
               return this.isTerminated();
            }

            if (var7.awaitTermination(var4, TimeUnit.NANOSECONDS)) {
               break;
            }
         }
      }

      return this.isTerminated();
   }

   public boolean isShutdown() {
      Iterator var1 = this.activeChildren.iterator();

      do {
         if (!var1.hasNext()) {
            var1 = this.idleChildren.iterator();

            do {
               if (!var1.hasNext()) {
                  return true;
               }
            } while(((EventLoop)var1.next()).isShutdown());

            return false;
         }
      } while(((EventLoop)var1.next()).isShutdown());

      return false;
   }

   public boolean isShuttingDown() {
      Iterator var1 = this.activeChildren.iterator();

      do {
         if (!var1.hasNext()) {
            var1 = this.idleChildren.iterator();

            do {
               if (!var1.hasNext()) {
                  return true;
               }
            } while(((EventLoop)var1.next()).isShuttingDown());

            return false;
         }
      } while(((EventLoop)var1.next()).isShuttingDown());

      return false;
   }

   public boolean isTerminated() {
      Iterator var1 = this.activeChildren.iterator();

      do {
         if (!var1.hasNext()) {
            var1 = this.idleChildren.iterator();

            do {
               if (!var1.hasNext()) {
                  return true;
               }
            } while(((EventLoop)var1.next()).isTerminated());

            return false;
         }
      } while(((EventLoop)var1.next()).isTerminated());

      return false;
   }

   public Iterator<EventExecutor> iterator() {
      return new ReadOnlyIterator(this.activeChildren.iterator());
   }

   protected EventLoop newChild(Object... var1) throws Exception {
      return new ThreadPerChannelEventLoop(this);
   }

   public EventLoop next() {
      throw new UnsupportedOperationException();
   }

   public ChannelFuture register(Channel var1) {
      Objects.requireNonNull(var1, "channel");

      try {
         EventLoop var3 = this.nextChild();
         DefaultChannelPromise var2 = new DefaultChannelPromise(var1, var3);
         ChannelFuture var6 = var3.register(var2);
         return var6;
      } catch (Throwable var5) {
         return new FailedChannelFuture(var1, GlobalEventExecutor.INSTANCE, var5);
      }
   }

   @Deprecated
   public ChannelFuture register(Channel var1, ChannelPromise var2) {
      Objects.requireNonNull(var1, "channel");

      try {
         ChannelFuture var5 = this.nextChild().register(var1, var2);
         return var5;
      } catch (Throwable var4) {
         var2.setFailure(var4);
         return var2;
      }
   }

   public ChannelFuture register(ChannelPromise var1) {
      try {
         ChannelFuture var2 = this.nextChild().register(var1);
         return var2;
      } catch (Throwable var4) {
         var1.setFailure(var4);
         return var1;
      }
   }

   @Deprecated
   public void shutdown() {
      this.shuttingDown = true;
      Iterator var1 = this.activeChildren.iterator();

      while(var1.hasNext()) {
         ((EventLoop)var1.next()).shutdown();
      }

      var1 = this.idleChildren.iterator();

      while(var1.hasNext()) {
         ((EventLoop)var1.next()).shutdown();
      }

      if (this.isTerminated()) {
         this.terminationFuture.trySuccess((Object)null);
      }

   }

   public Future<?> shutdownGracefully(long var1, long var3, TimeUnit var5) {
      this.shuttingDown = true;
      Iterator var6 = this.activeChildren.iterator();

      while(var6.hasNext()) {
         ((EventLoop)var6.next()).shutdownGracefully(var1, var3, var5);
      }

      var6 = this.idleChildren.iterator();

      while(var6.hasNext()) {
         ((EventLoop)var6.next()).shutdownGracefully(var1, var3, var5);
      }

      if (this.isTerminated()) {
         this.terminationFuture.trySuccess((Object)null);
      }

      return this.terminationFuture();
   }

   public Future<?> terminationFuture() {
      return this.terminationFuture;
   }
}
