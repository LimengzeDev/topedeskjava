package com.alibaba.android.arouter.thread;

import com.alibaba.android.arouter.facade.template.ILogger;
import com.alibaba.android.arouter.launcher.ARouter;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

public class DefaultThreadFactory implements ThreadFactory {
   private static final AtomicInteger poolNumber = new AtomicInteger(1);
   private final ThreadGroup group;
   private final String namePrefix;
   private final AtomicInteger threadNumber = new AtomicInteger(1);

   public DefaultThreadFactory() {
      SecurityManager var1 = System.getSecurityManager();
      ThreadGroup var2;
      if (var1 != null) {
         var2 = var1.getThreadGroup();
      } else {
         var2 = Thread.currentThread().getThreadGroup();
      }

      this.group = var2;
      StringBuilder var3 = new StringBuilder();
      var3.append("ARouter task pool No.");
      var3.append(poolNumber.getAndIncrement());
      var3.append(", thread No.");
      this.namePrefix = var3.toString();
   }

   public Thread newThread(Runnable var1) {
      StringBuilder var2 = new StringBuilder();
      var2.append(this.namePrefix);
      var2.append(this.threadNumber.getAndIncrement());
      String var3 = var2.toString();
      ILogger var4 = ARouter.logger;
      var2 = new StringBuilder();
      var2.append("Thread production, name is [");
      var2.append(var3);
      var2.append("]");
      var4.info("ARouter::", var2.toString());
      Thread var5 = new Thread(this.group, var1, var3, 0L);
      if (var5.isDaemon()) {
         var5.setDaemon(false);
      }

      if (var5.getPriority() != 5) {
         var5.setPriority(5);
      }

      var5.setUncaughtExceptionHandler(new Thread.UncaughtExceptionHandler(this) {
         final DefaultThreadFactory this$0;

         {
            this.this$0 = var1;
         }

         public void uncaughtException(Thread var1, Throwable var2) {
            ILogger var3 = ARouter.logger;
            StringBuilder var4 = new StringBuilder();
            var4.append("Running task appeared exception! Thread [");
            var4.append(var1.getName());
            var4.append("], because [");
            var4.append(var2.getMessage());
            var4.append("]");
            var3.info("ARouter::", var4.toString());
         }
      });
      return var5;
   }
}
