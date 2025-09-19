package io.netty.util.concurrent;

import io.netty.util.internal.ObjectUtil;
import io.netty.util.internal.PlatformDependent;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Queue;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicInteger;

public final class NonStickyEventExecutorGroup implements EventExecutorGroup {
   private final EventExecutorGroup group;
   private final int maxTaskExecutePerRun;

   public NonStickyEventExecutorGroup(EventExecutorGroup var1) {
      this(var1, 1024);
   }

   public NonStickyEventExecutorGroup(EventExecutorGroup var1, int var2) {
      this.group = verify(var1);
      this.maxTaskExecutePerRun = ObjectUtil.checkPositive(var2, "maxTaskExecutePerRun");
   }

   private NonStickyOrderedEventExecutor newExecutor(EventExecutor var1) {
      return new NonStickyOrderedEventExecutor(var1, this.maxTaskExecutePerRun);
   }

   private static EventExecutorGroup verify(EventExecutorGroup var0) {
      Iterator var2 = ((EventExecutorGroup)ObjectUtil.checkNotNull(var0, "group")).iterator();

      EventExecutor var1;
      do {
         if (!var2.hasNext()) {
            return var0;
         }

         var1 = (EventExecutor)var2.next();
      } while(!(var1 instanceof OrderedEventExecutor));

      StringBuilder var3 = new StringBuilder();
      var3.append("EventExecutorGroup ");
      var3.append(var0);
      var3.append(" contains OrderedEventExecutors: ");
      var3.append(var1);
      throw new IllegalArgumentException(var3.toString());
   }

   public boolean awaitTermination(long var1, TimeUnit var3) throws InterruptedException {
      return this.group.awaitTermination(var1, var3);
   }

   public void execute(Runnable var1) {
      this.group.execute(var1);
   }

   public <T> List<java.util.concurrent.Future<T>> invokeAll(Collection<? extends Callable<T>> var1) throws InterruptedException {
      return this.group.invokeAll(var1);
   }

   public <T> List<java.util.concurrent.Future<T>> invokeAll(Collection<? extends Callable<T>> var1, long var2, TimeUnit var4) throws InterruptedException {
      return this.group.invokeAll(var1, var2, var4);
   }

   public <T> T invokeAny(Collection<? extends Callable<T>> var1) throws InterruptedException, ExecutionException {
      return this.group.invokeAny(var1);
   }

   public <T> T invokeAny(Collection<? extends Callable<T>> var1, long var2, TimeUnit var4) throws InterruptedException, ExecutionException, TimeoutException {
      return this.group.invokeAny(var1, var2, var4);
   }

   public boolean isShutdown() {
      return this.group.isShutdown();
   }

   public boolean isShuttingDown() {
      return this.group.isShuttingDown();
   }

   public boolean isTerminated() {
      return this.group.isTerminated();
   }

   public Iterator<EventExecutor> iterator() {
      return new Iterator<EventExecutor>(this, this.group.iterator()) {
         final NonStickyEventExecutorGroup this$0;
         final Iterator val$itr;

         {
            this.this$0 = var1;
            this.val$itr = var2;
         }

         public boolean hasNext() {
            return this.val$itr.hasNext();
         }

         public EventExecutor next() {
            return this.this$0.newExecutor((EventExecutor)this.val$itr.next());
         }

         public void remove() {
            this.val$itr.remove();
         }
      };
   }

   public EventExecutor next() {
      return this.newExecutor(this.group.next());
   }

   public ScheduledFuture<?> schedule(Runnable var1, long var2, TimeUnit var4) {
      return this.group.schedule(var1, var2, var4);
   }

   public <V> ScheduledFuture<V> schedule(Callable<V> var1, long var2, TimeUnit var4) {
      return this.group.schedule(var1, var2, var4);
   }

   public ScheduledFuture<?> scheduleAtFixedRate(Runnable var1, long var2, long var4, TimeUnit var6) {
      return this.group.scheduleAtFixedRate(var1, var2, var4, var6);
   }

   public ScheduledFuture<?> scheduleWithFixedDelay(Runnable var1, long var2, long var4, TimeUnit var6) {
      return this.group.scheduleWithFixedDelay(var1, var2, var4, var6);
   }

   public void shutdown() {
      this.group.shutdown();
   }

   public Future<?> shutdownGracefully() {
      return this.group.shutdownGracefully();
   }

   public Future<?> shutdownGracefully(long var1, long var3, TimeUnit var5) {
      return this.group.shutdownGracefully(var1, var3, var5);
   }

   public List<Runnable> shutdownNow() {
      return this.group.shutdownNow();
   }

   public Future<?> submit(Runnable var1) {
      return this.group.submit(var1);
   }

   public <T> Future<T> submit(Runnable var1, T var2) {
      return this.group.submit(var1, var2);
   }

   public <T> Future<T> submit(Callable<T> var1) {
      return this.group.submit(var1);
   }

   public Future<?> terminationFuture() {
      return this.group.terminationFuture();
   }

   private static final class NonStickyOrderedEventExecutor extends AbstractEventExecutor implements Runnable, OrderedEventExecutor {
      private static final int NONE = 0;
      private static final int RUNNING = 2;
      private static final int SUBMITTED = 1;
      private final EventExecutor executor;
      private final int maxTaskExecutePerRun;
      private final AtomicInteger state = new AtomicInteger();
      private final Queue<Runnable> tasks = PlatformDependent.newMpscQueue();

      NonStickyOrderedEventExecutor(EventExecutor var1, int var2) {
         super(var1);
         this.executor = var1;
         this.maxTaskExecutePerRun = var2;
      }

      public boolean awaitTermination(long var1, TimeUnit var3) throws InterruptedException {
         return this.executor.awaitTermination(var1, var3);
      }

      public void execute(Runnable var1) {
         if (!this.tasks.offer(var1)) {
            throw new RejectedExecutionException();
         } else {
            if (this.state.compareAndSet(0, 1)) {
               try {
                  this.executor.execute(this);
               } catch (Throwable var4) {
                  this.tasks.remove(var1);
                  PlatformDependent.throwException(var4);
                  return;
               }
            }

         }
      }

      public boolean inEventLoop() {
         return false;
      }

      public boolean inEventLoop(Thread var1) {
         return false;
      }

      public boolean isShutdown() {
         return this.executor.isShutdown();
      }

      public boolean isShuttingDown() {
         return this.executor.isShutdown();
      }

      public boolean isTerminated() {
         return this.executor.isTerminated();
      }

      public void run() {
         if (this.state.compareAndSet(1, 2)) {
            while(true) {
               int var1 = 0;

               label234: {
                  Throwable var10000;
                  label233: {
                     while(true) {
                        boolean var10001;
                        Runnable var2;
                        try {
                           if (var1 >= this.maxTaskExecutePerRun) {
                              break;
                           }

                           var2 = (Runnable)this.tasks.poll();
                        } catch (Throwable var23) {
                           var10000 = var23;
                           var10001 = false;
                           break label233;
                        }

                        if (var2 == null) {
                           break;
                        }

                        try {
                           safeExecute(var2);
                        } catch (Throwable var22) {
                           var10000 = var22;
                           var10001 = false;
                           break label233;
                        }

                        ++var1;
                     }

                     if (var1 == this.maxTaskExecutePerRun) {
                        try {
                           this.state.set(1);
                           this.executor.execute(this);
                           return;
                        } finally {
                           this.state.set(2);
                           continue;
                        }
                     }
                     break label234;
                  }

                  Throwable var3 = var10000;
                  if (var1 == this.maxTaskExecutePerRun) {
                     try {
                        this.state.set(1);
                        this.executor.execute(this);
                        return;
                     } finally {
                        this.state.set(2);
                        throw var3;
                     }
                  }
               }

               this.state.set(0);
               return;
            }
         }
      }

      public void shutdown() {
         this.executor.shutdown();
      }

      public Future<?> shutdownGracefully(long var1, long var3, TimeUnit var5) {
         return this.executor.shutdownGracefully(var1, var3, var5);
      }

      public Future<?> terminationFuture() {
         return this.executor.terminationFuture();
      }
   }
}
