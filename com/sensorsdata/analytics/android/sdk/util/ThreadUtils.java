package com.sensorsdata.analytics.android.sdk.util;

import com.sensorsdata.analytics.android.sdk.SALog;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

public class ThreadUtils {
   private static final String TAG = "SA.ThreadUtils";
   private static final Map<Integer, Map<Integer, ExecutorService>> TYPE_PRIORITY_POOLS = new HashMap();
   private static final byte TYPE_SINGLE = -1;

   private static ExecutorService getPoolByTypeAndPriority(int var0) {
      return getPoolByTypeAndPriority(var0, 5);
   }

   private static ExecutorService getPoolByTypeAndPriority(int var0, int var1) {
      Map var4 = TYPE_PRIORITY_POOLS;
      synchronized(var4){}

      Throwable var10000;
      boolean var10001;
      label323: {
         Map var5;
         try {
            var5 = (Map)var4.get(var0);
         } catch (Throwable var47) {
            var10000 = var47;
            var10001 = false;
            break label323;
         }

         ExecutorService var2;
         if (var5 == null) {
            try {
               ConcurrentHashMap var3 = new ConcurrentHashMap();
               var2 = ThreadUtils.ThreadPoolExecutorUtil.createPool(var0, var1);
               var3.put(var1, var2);
               var4.put(var0, var3);
            } catch (Throwable var46) {
               var10000 = var46;
               var10001 = false;
               break label323;
            }
         } else {
            ExecutorService var49;
            try {
               var49 = (ExecutorService)var5.get(var1);
            } catch (Throwable var45) {
               var10000 = var45;
               var10001 = false;
               break label323;
            }

            var2 = var49;
            if (var49 == null) {
               try {
                  var2 = ThreadUtils.ThreadPoolExecutorUtil.createPool(var0, var1);
                  var5.put(var1, var2);
               } catch (Throwable var44) {
                  var10000 = var44;
                  var10001 = false;
                  break label323;
               }
            }
         }

         label307:
         try {
            return var2;
         } catch (Throwable var43) {
            var10000 = var43;
            var10001 = false;
            break label307;
         }
      }

      while(true) {
         Throwable var48 = var10000;

         try {
            throw var48;
         } catch (Throwable var42) {
            var10000 = var42;
            var10001 = false;
            continue;
         }
      }
   }

   public static ExecutorService getSinglePool() {
      return getPoolByTypeAndPriority(-1);
   }

   public static ExecutorService getSinglePool(int var0) {
      return getPoolByTypeAndPriority(-1, var0);
   }

   private static final class LinkedBlockingQueueUtil extends LinkedBlockingQueue<Runnable> {
      private int mCapacity = Integer.MAX_VALUE;
      private volatile ThreadPoolExecutorUtil mPool;

      LinkedBlockingQueueUtil() {
      }

      LinkedBlockingQueueUtil(int var1) {
         this.mCapacity = var1;
      }

      LinkedBlockingQueueUtil(boolean var1) {
         if (var1) {
            this.mCapacity = 0;
         }

      }

      public boolean offer(Runnable var1) {
         return this.mCapacity <= this.size() && this.mPool != null && this.mPool.getPoolSize() < this.mPool.getMaximumPoolSize() ? false : super.offer(var1);
      }
   }

   static final class ThreadPoolExecutorUtil extends ThreadPoolExecutor {
      private final AtomicInteger mSubmittedCount = new AtomicInteger();
      private LinkedBlockingQueueUtil mWorkQueue;

      ThreadPoolExecutorUtil(int var1, int var2, long var3, TimeUnit var5, LinkedBlockingQueueUtil var6, ThreadFactory var7) {
         super(var1, var2, var3, var5, var6, var7);
         var6.mPool = this;
         this.mWorkQueue = var6;
      }

      private static ExecutorService createPool(int var0, int var1) {
         if (var0 != -1) {
            TimeUnit var2 = TimeUnit.MILLISECONDS;
            LinkedBlockingQueueUtil var4 = new LinkedBlockingQueueUtil();
            StringBuilder var3 = new StringBuilder();
            var3.append("fixed(");
            var3.append(var0);
            var3.append(")");
            return new ThreadPoolExecutorUtil(var0, var0, 0L, var2, var4, new UtilsThreadFactory(var3.toString(), var1));
         } else {
            return new ThreadPoolExecutorUtil(1, 1, 0L, TimeUnit.MILLISECONDS, new LinkedBlockingQueueUtil(), new UtilsThreadFactory("single", var1));
         }
      }

      private int getSubmittedCount() {
         return this.mSubmittedCount.get();
      }

      protected void afterExecute(Runnable var1, Throwable var2) {
         this.mSubmittedCount.decrementAndGet();
         super.afterExecute(var1, var2);
      }

      public void execute(Runnable var1) {
         if (!this.isShutdown()) {
            this.mSubmittedCount.incrementAndGet();
            boolean var5 = false;

            try {
               var5 = true;
               super.execute(var1);
               var5 = false;
               return;
            } catch (RejectedExecutionException var6) {
               var5 = false;
            } finally {
               if (var5) {
                  this.mSubmittedCount.decrementAndGet();
                  return;
               }
            }

         }
      }
   }

   static final class UtilsThreadFactory extends AtomicLong implements ThreadFactory {
      private static final AtomicInteger POOL_NUMBER = new AtomicInteger(1);
      private final boolean isDaemon;
      private final String namePrefix;
      private final int priority;

      UtilsThreadFactory(String var1, int var2) {
         this(var1, var2, false);
      }

      UtilsThreadFactory(String var1, int var2, boolean var3) {
         StringBuilder var4 = new StringBuilder();
         var4.append(var1);
         var4.append("-pool-");
         var4.append(POOL_NUMBER.getAndIncrement());
         var4.append("-thread-");
         this.namePrefix = var4.toString();
         this.priority = var2;
         this.isDaemon = var3;
      }

      public Thread newThread(Runnable var1) {
         StringBuilder var2 = new StringBuilder();
         var2.append(this.namePrefix);
         var2.append(this.getAndIncrement());
         Thread var3 = new Thread(this, var1, var2.toString()) {
            final UtilsThreadFactory this$0;

            {
               this.this$0 = var1;
            }

            public void run() {
               boolean var3 = false;

               try {
                  var3 = true;
                  super.run();
                  var3 = false;
               } finally {
                  if (var3) {
                     SALog.i("ThreadUtils", "Request threw uncaught throwable");
                     return;
                  }
               }

            }
         };
         var3.setDaemon(this.isDaemon);
         var3.setPriority(this.priority);
         return var3;
      }
   }
}
