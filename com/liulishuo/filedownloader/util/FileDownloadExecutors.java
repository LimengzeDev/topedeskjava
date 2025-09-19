package com.liulishuo.filedownloader.util;

import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

public class FileDownloadExecutors {
   private static final int DEFAULT_IDLE_SECOND = 15;

   public static ThreadPoolExecutor newDefaultThreadPool(int var0, String var1) {
      return newDefaultThreadPool(var0, new LinkedBlockingQueue(), var1);
   }

   public static ThreadPoolExecutor newDefaultThreadPool(int var0, LinkedBlockingQueue<Runnable> var1, String var2) {
      ThreadPoolExecutor var3 = new ThreadPoolExecutor(var0, var0, 15L, TimeUnit.SECONDS, var1, new FileDownloadThreadFactory(var2));
      var3.allowCoreThreadTimeOut(true);
      return var3;
   }

   public static ThreadPoolExecutor newFixedThreadPool(String var0) {
      return new ThreadPoolExecutor(0, Integer.MAX_VALUE, 15L, TimeUnit.SECONDS, new SynchronousQueue(), new FileDownloadThreadFactory(var0));
   }

   static class FileDownloadThreadFactory implements ThreadFactory {
      private static final AtomicInteger POOL_NUMBER = new AtomicInteger(1);
      private final ThreadGroup group = Thread.currentThread().getThreadGroup();
      private final String namePrefix;
      private final AtomicInteger threadNumber = new AtomicInteger(1);

      FileDownloadThreadFactory(String var1) {
         this.namePrefix = FileDownloadUtils.getThreadPoolName(var1);
      }

      public Thread newThread(Runnable var1) {
         ThreadGroup var3 = this.group;
         StringBuilder var2 = new StringBuilder();
         var2.append(this.namePrefix);
         var2.append(this.threadNumber.getAndIncrement());
         Thread var4 = new Thread(var3, var1, var2.toString(), 0L);
         if (var4.isDaemon()) {
            var4.setDaemon(false);
         }

         if (var4.getPriority() != 5) {
            var4.setPriority(5);
         }

         return var4;
      }
   }
}
