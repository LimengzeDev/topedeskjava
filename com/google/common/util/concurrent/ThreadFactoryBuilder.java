package com.google.common.util.concurrent;

import com.google.common.base.Preconditions;
import com.google.errorprone.annotations.CheckReturnValue;
import java.util.Locale;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicLong;

public final class ThreadFactoryBuilder {
   private ThreadFactory backingThreadFactory = null;
   private Boolean daemon = null;
   private String nameFormat = null;
   private Integer priority = null;
   private Thread.UncaughtExceptionHandler uncaughtExceptionHandler = null;

   private static ThreadFactory doBuild(ThreadFactoryBuilder var0) {
      String var4 = var0.nameFormat;
      Boolean var2 = var0.daemon;
      Integer var3 = var0.priority;
      Thread.UncaughtExceptionHandler var5 = var0.uncaughtExceptionHandler;
      ThreadFactory var6 = var0.backingThreadFactory;
      if (var6 == null) {
         var6 = Executors.defaultThreadFactory();
      }

      AtomicLong var1;
      if (var4 != null) {
         var1 = new AtomicLong(0L);
      } else {
         var1 = null;
      }

      return new ThreadFactory(var6, var4, var1, var2, var3, var5) {
         final ThreadFactory val$backingThreadFactory;
         final AtomicLong val$count;
         final Boolean val$daemon;
         final String val$nameFormat;
         final Integer val$priority;
         final Thread.UncaughtExceptionHandler val$uncaughtExceptionHandler;

         {
            this.val$backingThreadFactory = var1;
            this.val$nameFormat = var2;
            this.val$count = var3;
            this.val$daemon = var4;
            this.val$priority = var5;
            this.val$uncaughtExceptionHandler = var6;
         }

         public Thread newThread(Runnable var1) {
            Thread var3 = this.val$backingThreadFactory.newThread(var1);
            String var2 = this.val$nameFormat;
            if (var2 != null) {
               var3.setName(ThreadFactoryBuilder.format(var2, this.val$count.getAndIncrement()));
            }

            Boolean var4 = this.val$daemon;
            if (var4 != null) {
               var3.setDaemon(var4);
            }

            Integer var5 = this.val$priority;
            if (var5 != null) {
               var3.setPriority(var5);
            }

            Thread.UncaughtExceptionHandler var6 = this.val$uncaughtExceptionHandler;
            if (var6 != null) {
               var3.setUncaughtExceptionHandler(var6);
            }

            return var3;
         }
      };
   }

   private static String format(String var0, Object... var1) {
      return String.format(Locale.ROOT, var0, var1);
   }

   @CheckReturnValue
   public ThreadFactory build() {
      return doBuild(this);
   }

   public ThreadFactoryBuilder setDaemon(boolean var1) {
      this.daemon = var1;
      return this;
   }

   public ThreadFactoryBuilder setNameFormat(String var1) {
      format(var1, 0);
      this.nameFormat = var1;
      return this;
   }

   public ThreadFactoryBuilder setPriority(int var1) {
      boolean var3 = false;
      boolean var2;
      if (var1 >= 1) {
         var2 = true;
      } else {
         var2 = false;
      }

      Preconditions.checkArgument(var2, "Thread priority (%s) must be >= %s", var1, 1);
      var2 = var3;
      if (var1 <= 10) {
         var2 = true;
      }

      Preconditions.checkArgument(var2, "Thread priority (%s) must be <= %s", var1, 10);
      this.priority = var1;
      return this;
   }

   public ThreadFactoryBuilder setThreadFactory(ThreadFactory var1) {
      this.backingThreadFactory = (ThreadFactory)Preconditions.checkNotNull(var1);
      return this;
   }

   public ThreadFactoryBuilder setUncaughtExceptionHandler(Thread.UncaughtExceptionHandler var1) {
      this.uncaughtExceptionHandler = (Thread.UncaughtExceptionHandler)Preconditions.checkNotNull(var1);
      return this;
   }
}
