package com.sensorsdata.analytics.android.sdk.network;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

class HttpTaskManager {
   private static final int POOL_SIZE = 2;
   private static volatile ExecutorService executor;

   private HttpTaskManager() {
   }

   static void execute(Runnable var0) {
      getInstance().execute(var0);
   }

   private static ExecutorService getInstance() {
      if (executor == null) {
         Class var0 = HttpTaskManager.class;
         synchronized(var0){}

         Throwable var10000;
         boolean var10001;
         label144: {
            try {
               if (executor == null) {
                  TimeUnit var3 = TimeUnit.MILLISECONDS;
                  LinkedBlockingQueue var4 = new LinkedBlockingQueue();
                  ThreadFactoryWithName var2 = new ThreadFactoryWithName("SA.DeepLinkRequest");
                  ThreadPoolExecutor var1 = new ThreadPoolExecutor(2, 2, 0L, var3, var4, var2);
                  executor = var1;
               }
            } catch (Throwable var16) {
               var10000 = var16;
               var10001 = false;
               break label144;
            }

            label141:
            try {
               return executor;
            } catch (Throwable var15) {
               var10000 = var15;
               var10001 = false;
               break label141;
            }
         }

         while(true) {
            Throwable var17 = var10000;

            try {
               throw var17;
            } catch (Throwable var14) {
               var10000 = var14;
               var10001 = false;
               continue;
            }
         }
      } else {
         return executor;
      }
   }

   static class ThreadFactoryWithName implements ThreadFactory {
      private final String name;

      ThreadFactoryWithName(String var1) {
         this.name = var1;
      }

      public Thread newThread(Runnable var1) {
         return new Thread(var1, this.name);
      }
   }
}
