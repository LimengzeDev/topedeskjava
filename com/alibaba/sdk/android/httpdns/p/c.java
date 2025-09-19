package com.alibaba.sdk.android.httpdns.p;

import com.alibaba.sdk.android.httpdns.log.HttpDnsLog;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

public class c {
   private static int a;

   // $FF: synthetic method
   static int a() {
      int var0 = a++;
      return var0;
   }

   public static ExecutorService a() {
      return new g(new ThreadPoolExecutor(0, 1, 30L, TimeUnit.SECONDS, new LinkedBlockingQueue(4), new ThreadFactory() {
         public Thread newThread(Runnable var1) {
            StringBuilder var2 = new StringBuilder();
            var2.append("httpdns_db");
            var2.append(c.a());
            Thread var3 = new Thread(var1, var2.toString());
            var3.setPriority(4);
            var3.setUncaughtExceptionHandler(new com.alibaba.sdk.android.httpdns.e.a());
            return var3;
         }
      }, new ThreadPoolExecutor.AbortPolicy()));
   }

   public static ExecutorService a(String var0) {
      return new g(new ThreadPoolExecutor(0, 1, 30L, TimeUnit.SECONDS, new LinkedBlockingQueue(4), new ThreadFactory(var0) {
         final String a;

         {
            this.a = var1;
         }

         public Thread newThread(Runnable var1) {
            StringBuilder var2 = new StringBuilder();
            var2.append(this.a);
            var2.append(c.a());
            Thread var3 = new Thread(var1, var2.toString());
            var3.setPriority(4);
            var3.setUncaughtExceptionHandler(new com.alibaba.sdk.android.httpdns.e.a());
            return var3;
         }
      }, new ThreadPoolExecutor.AbortPolicy()));
   }

   public static ExecutorService b() {
      return new g(new ThreadPoolExecutor(0, 10, 30L, TimeUnit.SECONDS, new SynchronousQueue(), new ThreadFactory() {
         public Thread newThread(Runnable var1) {
            StringBuilder var2 = new StringBuilder();
            var2.append("httpdns_worker");
            var2.append(c.a());
            Thread var3 = new Thread(var1, var2.toString());
            var3.setPriority(4);
            var3.setUncaughtExceptionHandler(new com.alibaba.sdk.android.httpdns.e.a());
            return var3;
         }
      }, new ThreadPoolExecutor.AbortPolicy()));
   }

   public static ExecutorService c() {
      ThreadPoolExecutor var0 = new ThreadPoolExecutor(2, 3, 30L, TimeUnit.SECONDS, new LinkedBlockingQueue(20), new ThreadFactory() {
         public Thread newThread(Runnable var1) {
            StringBuilder var2 = new StringBuilder();
            var2.append("httpdns_observable");
            var2.append(c.a());
            Thread var3 = new Thread(var1, var2.toString());
            var3.setPriority(4);
            var3.setUncaughtExceptionHandler(new com.alibaba.sdk.android.httpdns.e.a());
            return var3;
         }
      }, new ThreadPoolExecutor.AbortPolicy());
      var0.allowCoreThreadTimeOut(true);
      return new g(var0);
   }

   public static ExecutorService d() {
      ThreadPoolExecutor var0 = new ThreadPoolExecutor(0, 1, 30L, TimeUnit.SECONDS, new SynchronousQueue(), new ThreadFactory() {
         public Thread newThread(Runnable var1) {
            StringBuilder var2 = new StringBuilder();
            var2.append("httpdns_observable_report");
            var2.append(c.a());
            Thread var3 = new Thread(var1, var2.toString());
            var3.setPriority(4);
            var3.setUncaughtExceptionHandler(new com.alibaba.sdk.android.httpdns.e.a());
            return var3;
         }
      }, new ThreadPoolExecutor.AbortPolicy());
      var0.allowCoreThreadTimeOut(true);
      return new g(var0);
   }

   public static ExecutorService e() {
      return new g(new ThreadPoolExecutor(0, 20, 30L, TimeUnit.SECONDS, new SynchronousQueue(), new ThreadFactory() {
         public Thread newThread(Runnable var1) {
            StringBuilder var2 = new StringBuilder();
            var2.append("httpdns");
            var2.append(c.a());
            Thread var3 = new Thread(var1, var2.toString());
            var3.setPriority(4);
            var3.setUncaughtExceptionHandler(new com.alibaba.sdk.android.httpdns.e.a());
            return var3;
         }
      }, new ThreadPoolExecutor.AbortPolicy()));
   }

   private static class g implements ExecutorService {
      private final ThreadPoolExecutor a;

      public g(ThreadPoolExecutor var1) {
         this.a = var1;
      }

      public boolean awaitTermination(long var1, TimeUnit var3) {
         return this.a.awaitTermination(var1, var3);
      }

      public void execute(Runnable var1) {
         try {
            this.a.execute(var1);
         } catch (Exception var2) {
            if (HttpDnsLog.a()) {
               HttpDnsLog.a("too many request ?", var2);
            }

            throw var2;
         }
      }

      public <T> List<Future<T>> invokeAll(Collection<? extends Callable<T>> var1) {
         try {
            List var3 = this.a.invokeAll(var1);
            return var3;
         } catch (RejectedExecutionException var2) {
            if (HttpDnsLog.a()) {
               HttpDnsLog.a("too many request ?", var2);
            }

            throw var2;
         }
      }

      public <T> List<Future<T>> invokeAll(Collection<? extends Callable<T>> var1, long var2, TimeUnit var4) {
         try {
            List var6 = this.a.invokeAll(var1, var2, var4);
            return var6;
         } catch (RejectedExecutionException var5) {
            if (HttpDnsLog.a()) {
               HttpDnsLog.a("too many request ?", var5);
            }

            throw var5;
         }
      }

      public <T> T invokeAny(Collection<? extends Callable<T>> var1) {
         try {
            Object var3 = this.a.invokeAny(var1);
            return var3;
         } catch (RejectedExecutionException var2) {
            if (HttpDnsLog.a()) {
               HttpDnsLog.a("too many request ?", var2);
            }

            throw var2;
         }
      }

      public <T> T invokeAny(Collection<? extends Callable<T>> var1, long var2, TimeUnit var4) {
         try {
            Object var6 = this.a.invokeAny(var1, var2, var4);
            return var6;
         } catch (RejectedExecutionException var5) {
            if (HttpDnsLog.a()) {
               HttpDnsLog.a("too many request ?", var5);
            }

            throw var5;
         }
      }

      public boolean isShutdown() {
         return this.a.isShutdown();
      }

      public boolean isTerminated() {
         return this.a.isTerminated();
      }

      public void shutdown() {
         this.a.shutdown();
      }

      public List<Runnable> shutdownNow() {
         return this.a.shutdownNow();
      }

      public Future<?> submit(Runnable var1) {
         try {
            Future var3 = this.a.submit(var1);
            return var3;
         } catch (RejectedExecutionException var2) {
            if (HttpDnsLog.a()) {
               HttpDnsLog.a("too many request ?", var2);
            }

            throw var2;
         }
      }

      public <T> Future<T> submit(Runnable var1, T var2) {
         try {
            Future var4 = this.a.submit(var1, var2);
            return var4;
         } catch (RejectedExecutionException var3) {
            if (HttpDnsLog.a()) {
               HttpDnsLog.a("too many request ?", var3);
            }

            throw var3;
         }
      }

      public <T> Future<T> submit(Callable<T> var1) {
         try {
            Future var3 = this.a.submit(var1);
            return var3;
         } catch (RejectedExecutionException var2) {
            if (HttpDnsLog.a()) {
               HttpDnsLog.a("too many request ?", var2);
            }

            throw var2;
         }
      }
   }
}
