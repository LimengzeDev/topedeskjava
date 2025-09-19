package com.alibaba.sdk.android.crashdefend.b;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

public class a {
   private final ThreadFactory a = new ThreadFactory(this) {
      final a a;

      {
         this.a = var1;
      }

      public Thread newThread(Runnable var1) {
         Thread var2 = new Thread(var1, "safe_thread");
         var2.setDaemon(false);
         return var2;
      }
   };
   private ExecutorService b;

   public ExecutorService a() {
      synchronized(this){}

      ExecutorService var6;
      try {
         if (this.b == null) {
            TimeUnit var1 = TimeUnit.SECONDS;
            SynchronousQueue var3 = new SynchronousQueue();
            ThreadPoolExecutor var2 = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 1L, var1, var3, this.a);
            this.b = var2;
         }

         var6 = this.b;
      } finally {
         ;
      }

      return var6;
   }
}
