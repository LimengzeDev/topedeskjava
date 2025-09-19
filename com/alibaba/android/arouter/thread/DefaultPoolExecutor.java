package com.alibaba.android.arouter.thread;

import com.alibaba.android.arouter.facade.template.ILogger;
import com.alibaba.android.arouter.launcher.ARouter;
import com.alibaba.android.arouter.utils.TextUtils;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

public class DefaultPoolExecutor extends ThreadPoolExecutor {
   private static final int CPU_COUNT;
   private static final int INIT_THREAD_COUNT;
   private static final int MAX_THREAD_COUNT;
   private static final long SURPLUS_THREAD_LIFE = 30L;
   private static volatile DefaultPoolExecutor instance;

   static {
      int var0 = Runtime.getRuntime().availableProcessors();
      CPU_COUNT = var0++;
      INIT_THREAD_COUNT = var0;
      MAX_THREAD_COUNT = var0;
   }

   private DefaultPoolExecutor(int var1, int var2, long var3, TimeUnit var5, BlockingQueue<Runnable> var6, ThreadFactory var7) {
      super(var1, var2, var3, var5, var6, var7, new RejectedExecutionHandler() {
         public void rejectedExecution(Runnable var1, ThreadPoolExecutor var2) {
            ARouter.logger.error("ARouter::", "Task rejected, too many task!");
         }
      });
   }

   public static DefaultPoolExecutor getInstance() {
      if (instance == null) {
         Class var2 = DefaultPoolExecutor.class;
         synchronized(var2){}

         Throwable var10000;
         boolean var10001;
         label144: {
            try {
               if (instance == null) {
                  int var0 = INIT_THREAD_COUNT;
                  int var1 = MAX_THREAD_COUNT;
                  TimeUnit var3 = TimeUnit.SECONDS;
                  ArrayBlockingQueue var6 = new ArrayBlockingQueue(64);
                  DefaultThreadFactory var4 = new DefaultThreadFactory();
                  DefaultPoolExecutor var5 = new DefaultPoolExecutor(var0, var1, 30L, var3, var6, var4);
                  instance = var5;
               }
            } catch (Throwable var18) {
               var10000 = var18;
               var10001 = false;
               break label144;
            }

            label141:
            try {
               return instance;
            } catch (Throwable var17) {
               var10000 = var17;
               var10001 = false;
               break label141;
            }
         }

         while(true) {
            Throwable var19 = var10000;

            try {
               throw var19;
            } catch (Throwable var16) {
               var10000 = var16;
               var10001 = false;
               continue;
            }
         }
      } else {
         return instance;
      }
   }

   protected void afterExecute(Runnable var1, Throwable var2) {
      super.afterExecute(var1, var2);
      Object var3 = var2;
      if (var2 == null) {
         var3 = var2;
         if (var1 instanceof Future) {
            label22: {
               try {
                  ((Future)var1).get();
               } catch (CancellationException var4) {
                  var3 = var4;
                  break label22;
               } catch (ExecutionException var5) {
                  var3 = var5.getCause();
                  break label22;
               } catch (InterruptedException var6) {
                  Thread.currentThread().interrupt();
                  var3 = var2;
                  break label22;
               }

               var3 = var2;
            }
         }
      }

      if (var3 != null) {
         ILogger var8 = ARouter.logger;
         StringBuilder var7 = new StringBuilder();
         var7.append("Running task appeared exception! Thread [");
         var7.append(Thread.currentThread().getName());
         var7.append("], because [");
         var7.append(((Throwable)var3).getMessage());
         var7.append("]\n");
         var7.append(TextUtils.formatStackTrace(((Throwable)var3).getStackTrace()));
         var8.warning("ARouter::", var7.toString());
      }

   }
}
