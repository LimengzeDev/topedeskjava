package io.netty.util.concurrent;

import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

public abstract class MultithreadEventExecutorGroup extends AbstractEventExecutorGroup {
   private final EventExecutor[] children;
   private final EventExecutorChooserFactory.EventExecutorChooser chooser;
   private final Set<EventExecutor> readonlyChildren;
   private final AtomicInteger terminatedChildren;
   private final Promise<?> terminationFuture;

   protected MultithreadEventExecutorGroup(int var1, Executor var2, EventExecutorChooserFactory var3, Object... var4) {
      this.terminatedChildren = new AtomicInteger();
      this.terminationFuture = new DefaultPromise(GlobalEventExecutor.INSTANCE);
      int var6 = 0;
      byte var7 = 0;
      if (var1 <= 0) {
         throw new IllegalArgumentException(String.format("nThreads: %d (expected: > 0)", var1));
      } else {
         Object var8 = var2;
         if (var2 == null) {
            var8 = new ThreadPerTaskExecutor(this.newDefaultThreadFactory());
         }

         this.children = new EventExecutor[var1];

         int var5;
         for(var5 = 0; var5 < var1; ++var5) {
            boolean var12 = false;

            try {
               var12 = true;
               this.children[var5] = this.newChild((Executor)var8, var4);
               var12 = false;
            } catch (Exception var13) {
               IllegalStateException var18 = new IllegalStateException("failed to create a child event loop", var13);
               throw var18;
            } finally {
               if (var12) {
                  var6 = 0;

                  while(true) {
                     var1 = var7;
                     if (var6 >= var5) {
                        label124:
                        for(; var1 < var5; ++var1) {
                           EventExecutor var19 = this.children[var1];

                           while(true) {
                              try {
                                 if (var19.isTerminated()) {
                                    break;
                                 }

                                 var19.awaitTermination(2147483647L, TimeUnit.SECONDS);
                              } catch (InterruptedException var14) {
                                 Thread.currentThread().interrupt();
                                 break label124;
                              }
                           }
                        }

                     }

                     this.children[var6].shutdownGracefully();
                     ++var6;
                  }
               }
            }
         }

         this.chooser = var3.newChooser(this.children);
         FutureListener var16 = new FutureListener<Object>(this) {
            final MultithreadEventExecutorGroup this$0;

            {
               this.this$0 = var1;
            }

            public void operationComplete(Future<Object> var1) throws Exception {
               if (this.this$0.terminatedChildren.incrementAndGet() == this.this$0.children.length) {
                  this.this$0.terminationFuture.setSuccess((Object)null);
               }

            }
         };
         EventExecutor[] var20 = this.children;
         var5 = var20.length;

         for(var1 = var6; var1 < var5; ++var1) {
            var20[var1].terminationFuture().addListener(var16);
         }

         LinkedHashSet var17 = new LinkedHashSet(this.children.length);
         Collections.addAll(var17, this.children);
         this.readonlyChildren = Collections.unmodifiableSet(var17);
      }
   }

   protected MultithreadEventExecutorGroup(int var1, Executor var2, Object... var3) {
      this(var1, var2, DefaultEventExecutorChooserFactory.INSTANCE, var3);
   }

   protected MultithreadEventExecutorGroup(int var1, ThreadFactory var2, Object... var3) {
      ThreadPerTaskExecutor var4;
      if (var2 == null) {
         var4 = null;
      } else {
         var4 = new ThreadPerTaskExecutor(var2);
      }

      this(var1, (Executor)var4, var3);
   }

   public boolean awaitTermination(long var1, TimeUnit var3) throws InterruptedException {
      long var6 = System.nanoTime();
      long var8 = var3.toNanos(var1);
      EventExecutor[] var10 = this.children;
      int var5 = var10.length;

      for(int var4 = 0; var4 < var5; ++var4) {
         EventExecutor var11 = var10[var4];

         do {
            var1 = var6 + var8 - System.nanoTime();
            if (var1 <= 0L) {
               return this.isTerminated();
            }
         } while(!var11.awaitTermination(var1, TimeUnit.NANOSECONDS));
      }

      return this.isTerminated();
   }

   public final int executorCount() {
      return this.children.length;
   }

   public boolean isShutdown() {
      EventExecutor[] var3 = this.children;
      int var2 = var3.length;

      for(int var1 = 0; var1 < var2; ++var1) {
         if (!var3[var1].isShutdown()) {
            return false;
         }
      }

      return true;
   }

   public boolean isShuttingDown() {
      EventExecutor[] var3 = this.children;
      int var2 = var3.length;

      for(int var1 = 0; var1 < var2; ++var1) {
         if (!var3[var1].isShuttingDown()) {
            return false;
         }
      }

      return true;
   }

   public boolean isTerminated() {
      EventExecutor[] var3 = this.children;
      int var2 = var3.length;

      for(int var1 = 0; var1 < var2; ++var1) {
         if (!var3[var1].isTerminated()) {
            return false;
         }
      }

      return true;
   }

   public Iterator<EventExecutor> iterator() {
      return this.readonlyChildren.iterator();
   }

   protected abstract EventExecutor newChild(Executor var1, Object... var2) throws Exception;

   protected ThreadFactory newDefaultThreadFactory() {
      return new DefaultThreadFactory(this.getClass());
   }

   public EventExecutor next() {
      return this.chooser.next();
   }

   @Deprecated
   public void shutdown() {
      EventExecutor[] var3 = this.children;
      int var2 = var3.length;

      for(int var1 = 0; var1 < var2; ++var1) {
         var3[var1].shutdown();
      }

   }

   public Future<?> shutdownGracefully(long var1, long var3, TimeUnit var5) {
      EventExecutor[] var8 = this.children;
      int var7 = var8.length;

      for(int var6 = 0; var6 < var7; ++var6) {
         var8[var6].shutdownGracefully(var1, var3, var5);
      }

      return this.terminationFuture();
   }

   public Future<?> terminationFuture() {
      return this.terminationFuture;
   }
}
