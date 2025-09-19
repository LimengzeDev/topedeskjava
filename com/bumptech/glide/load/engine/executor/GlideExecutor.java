package com.bumptech.glide.load.engine.executor;

import android.os.Process;
import android.os.StrictMode;
import android.text.TextUtils;
import android.util.Log;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicInteger;

public final class GlideExecutor implements ExecutorService {
   static final String DEFAULT_ANIMATION_EXECUTOR_NAME = "animation";
   static final String DEFAULT_DISK_CACHE_EXECUTOR_NAME = "disk-cache";
   static final int DEFAULT_DISK_CACHE_EXECUTOR_THREADS = 1;
   static final String DEFAULT_SOURCE_EXECUTOR_NAME = "source";
   private static final String DEFAULT_SOURCE_UNLIMITED_EXECUTOR_NAME = "source-unlimited";
   private static final long KEEP_ALIVE_TIME_MS;
   private static final int MAXIMUM_AUTOMATIC_THREAD_COUNT = 4;
   private static final String TAG = "GlideExecutor";
   private static volatile int bestThreadCount;
   private final ExecutorService delegate;

   static {
      KEEP_ALIVE_TIME_MS = TimeUnit.SECONDS.toMillis(10L);
   }

   GlideExecutor(ExecutorService var1) {
      this.delegate = var1;
   }

   static int calculateAnimationExecutorThreadCount() {
      byte var0;
      if (calculateBestThreadCount() >= 4) {
         var0 = 2;
      } else {
         var0 = 1;
      }

      return var0;
   }

   public static int calculateBestThreadCount() {
      if (bestThreadCount == 0) {
         bestThreadCount = Math.min(4, RuntimeCompat.availableProcessors());
      }

      return bestThreadCount;
   }

   public static Builder newAnimationBuilder() {
      int var0 = calculateAnimationExecutorThreadCount();
      return (new Builder(true)).setThreadCount(var0).setName("animation");
   }

   public static GlideExecutor newAnimationExecutor() {
      return newAnimationBuilder().build();
   }

   @Deprecated
   public static GlideExecutor newAnimationExecutor(int var0, UncaughtThrowableStrategy var1) {
      return newAnimationBuilder().setThreadCount(var0).setUncaughtThrowableStrategy(var1).build();
   }

   public static Builder newDiskCacheBuilder() {
      return (new Builder(true)).setThreadCount(1).setName("disk-cache");
   }

   public static GlideExecutor newDiskCacheExecutor() {
      return newDiskCacheBuilder().build();
   }

   @Deprecated
   public static GlideExecutor newDiskCacheExecutor(int var0, String var1, UncaughtThrowableStrategy var2) {
      return newDiskCacheBuilder().setThreadCount(var0).setName(var1).setUncaughtThrowableStrategy(var2).build();
   }

   @Deprecated
   public static GlideExecutor newDiskCacheExecutor(UncaughtThrowableStrategy var0) {
      return newDiskCacheBuilder().setUncaughtThrowableStrategy(var0).build();
   }

   public static Builder newSourceBuilder() {
      return (new Builder(false)).setThreadCount(calculateBestThreadCount()).setName("source");
   }

   public static GlideExecutor newSourceExecutor() {
      return newSourceBuilder().build();
   }

   @Deprecated
   public static GlideExecutor newSourceExecutor(int var0, String var1, UncaughtThrowableStrategy var2) {
      return newSourceBuilder().setThreadCount(var0).setName(var1).setUncaughtThrowableStrategy(var2).build();
   }

   @Deprecated
   public static GlideExecutor newSourceExecutor(UncaughtThrowableStrategy var0) {
      return newSourceBuilder().setUncaughtThrowableStrategy(var0).build();
   }

   public static GlideExecutor newUnlimitedSourceExecutor() {
      return new GlideExecutor(new ThreadPoolExecutor(0, Integer.MAX_VALUE, KEEP_ALIVE_TIME_MS, TimeUnit.MILLISECONDS, new SynchronousQueue(), new DefaultThreadFactory(new DefaultPriorityThreadFactory(), "source-unlimited", GlideExecutor.UncaughtThrowableStrategy.DEFAULT, false)));
   }

   public boolean awaitTermination(long var1, TimeUnit var3) throws InterruptedException {
      return this.delegate.awaitTermination(var1, var3);
   }

   public void execute(Runnable var1) {
      this.delegate.execute(var1);
   }

   public <T> List<Future<T>> invokeAll(Collection<? extends Callable<T>> var1) throws InterruptedException {
      return this.delegate.invokeAll(var1);
   }

   public <T> List<Future<T>> invokeAll(Collection<? extends Callable<T>> var1, long var2, TimeUnit var4) throws InterruptedException {
      return this.delegate.invokeAll(var1, var2, var4);
   }

   public <T> T invokeAny(Collection<? extends Callable<T>> var1) throws InterruptedException, ExecutionException {
      return this.delegate.invokeAny(var1);
   }

   public <T> T invokeAny(Collection<? extends Callable<T>> var1, long var2, TimeUnit var4) throws InterruptedException, ExecutionException, TimeoutException {
      return this.delegate.invokeAny(var1, var2, var4);
   }

   public boolean isShutdown() {
      return this.delegate.isShutdown();
   }

   public boolean isTerminated() {
      return this.delegate.isTerminated();
   }

   public void shutdown() {
      this.delegate.shutdown();
   }

   public List<Runnable> shutdownNow() {
      return this.delegate.shutdownNow();
   }

   public Future<?> submit(Runnable var1) {
      return this.delegate.submit(var1);
   }

   public <T> Future<T> submit(Runnable var1, T var2) {
      return this.delegate.submit(var1, var2);
   }

   public <T> Future<T> submit(Callable<T> var1) {
      return this.delegate.submit(var1);
   }

   public String toString() {
      return this.delegate.toString();
   }

   public static final class Builder {
      public static final long NO_THREAD_TIMEOUT = 0L;
      private int corePoolSize;
      private int maximumPoolSize;
      private String name;
      private final boolean preventNetworkOperations;
      private ThreadFactory threadFactory = new DefaultPriorityThreadFactory();
      private long threadTimeoutMillis;
      private UncaughtThrowableStrategy uncaughtThrowableStrategy;

      Builder(boolean var1) {
         this.uncaughtThrowableStrategy = GlideExecutor.UncaughtThrowableStrategy.DEFAULT;
         this.preventNetworkOperations = var1;
      }

      public GlideExecutor build() {
         if (!TextUtils.isEmpty(this.name)) {
            ThreadPoolExecutor var2 = new ThreadPoolExecutor(this.corePoolSize, this.maximumPoolSize, this.threadTimeoutMillis, TimeUnit.MILLISECONDS, new PriorityBlockingQueue(), new DefaultThreadFactory(this.threadFactory, this.name, this.uncaughtThrowableStrategy, this.preventNetworkOperations));
            if (this.threadTimeoutMillis != 0L) {
               var2.allowCoreThreadTimeOut(true);
            }

            return new GlideExecutor(var2);
         } else {
            StringBuilder var1 = new StringBuilder();
            var1.append("Name must be non-null and non-empty, but given: ");
            var1.append(this.name);
            throw new IllegalArgumentException(var1.toString());
         }
      }

      public Builder setName(String var1) {
         this.name = var1;
         return this;
      }

      public Builder setThreadCount(int var1) {
         this.corePoolSize = var1;
         this.maximumPoolSize = var1;
         return this;
      }

      @Deprecated
      public Builder setThreadFactory(ThreadFactory var1) {
         this.threadFactory = var1;
         return this;
      }

      public Builder setThreadTimeoutMillis(long var1) {
         this.threadTimeoutMillis = var1;
         return this;
      }

      public Builder setUncaughtThrowableStrategy(UncaughtThrowableStrategy var1) {
         this.uncaughtThrowableStrategy = var1;
         return this;
      }
   }

   private static final class DefaultPriorityThreadFactory implements ThreadFactory {
      private static final int DEFAULT_PRIORITY = 9;

      private DefaultPriorityThreadFactory() {
      }

      // $FF: synthetic method
      DefaultPriorityThreadFactory(Object var1) {
         this();
      }

      public Thread newThread(Runnable var1) {
         return new Thread(this, var1) {
            final DefaultPriorityThreadFactory this$0;

            {
               this.this$0 = var1;
            }

            public void run() {
               Process.setThreadPriority(9);
               super.run();
            }
         };
      }
   }

   private static final class DefaultThreadFactory implements ThreadFactory {
      private final ThreadFactory delegate;
      private final String name;
      final boolean preventNetworkOperations;
      private final AtomicInteger threadNum = new AtomicInteger();
      final UncaughtThrowableStrategy uncaughtThrowableStrategy;

      DefaultThreadFactory(ThreadFactory var1, String var2, UncaughtThrowableStrategy var3, boolean var4) {
         this.delegate = var1;
         this.name = var2;
         this.uncaughtThrowableStrategy = var3;
         this.preventNetworkOperations = var4;
      }

      public Thread newThread(Runnable var1) {
         Thread var2 = this.delegate.newThread(new Runnable(this, var1) {
            final DefaultThreadFactory this$0;
            final Runnable val$runnable;

            {
               this.this$0 = var1;
               this.val$runnable = var2;
            }

            public void run() {
               if (this.this$0.preventNetworkOperations) {
                  StrictMode.setThreadPolicy((new StrictMode.ThreadPolicy.Builder()).detectNetwork().penaltyDeath().build());
               }

               try {
                  this.val$runnable.run();
               } catch (Throwable var3) {
                  this.this$0.uncaughtThrowableStrategy.handle(var3);
                  return;
               }

            }
         });
         StringBuilder var3 = new StringBuilder();
         var3.append("glide-");
         var3.append(this.name);
         var3.append("-thread-");
         var3.append(this.threadNum.getAndIncrement());
         var2.setName(var3.toString());
         return var2;
      }
   }

   public interface UncaughtThrowableStrategy {
      UncaughtThrowableStrategy DEFAULT;
      UncaughtThrowableStrategy IGNORE = new UncaughtThrowableStrategy() {
         public void handle(Throwable var1) {
         }
      };
      UncaughtThrowableStrategy LOG;
      UncaughtThrowableStrategy THROW;

      static {
         UncaughtThrowableStrategy var0 = new UncaughtThrowableStrategy() {
            public void handle(Throwable var1) {
               if (var1 != null && Log.isLoggable("GlideExecutor", 6)) {
                  Log.e("GlideExecutor", "Request threw uncaught throwable", var1);
               }

            }
         };
         LOG = var0;
         THROW = new UncaughtThrowableStrategy() {
            public void handle(Throwable var1) {
               if (var1 != null) {
                  throw new RuntimeException("Request threw uncaught throwable", var1);
               }
            }
         };
         DEFAULT = var0;
      }

      void handle(Throwable var1);
   }
}
