package io.reactivex.android.schedulers;

import android.os.Handler;
import android.os.Message;
import io.reactivex.Scheduler;
import io.reactivex.disposables.Disposable;
import io.reactivex.disposables.Disposables;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.Objects;
import java.util.concurrent.TimeUnit;

final class HandlerScheduler extends Scheduler {
   private final boolean async;
   private final Handler handler;

   HandlerScheduler(Handler var1, boolean var2) {
      this.handler = var1;
      this.async = var2;
   }

   public Scheduler.Worker createWorker() {
      return new HandlerWorker(this.handler, this.async);
   }

   public Disposable scheduleDirect(Runnable var1, long var2, TimeUnit var4) {
      Objects.requireNonNull(var1, "run == null");
      Objects.requireNonNull(var4, "unit == null");
      var1 = RxJavaPlugins.onSchedule(var1);
      ScheduledRunnable var5 = new ScheduledRunnable(this.handler, var1);
      Message var6 = Message.obtain(this.handler, var5);
      if (this.async) {
         var6.setAsynchronous(true);
      }

      this.handler.sendMessageDelayed(var6, var4.toMillis(var2));
      return var5;
   }

   private static final class HandlerWorker extends Scheduler.Worker {
      private final boolean async;
      private volatile boolean disposed;
      private final Handler handler;

      HandlerWorker(Handler var1, boolean var2) {
         this.handler = var1;
         this.async = var2;
      }

      public void dispose() {
         this.disposed = true;
         this.handler.removeCallbacksAndMessages(this);
      }

      public boolean isDisposed() {
         return this.disposed;
      }

      public Disposable schedule(Runnable var1, long var2, TimeUnit var4) {
         Objects.requireNonNull(var1, "run == null");
         Objects.requireNonNull(var4, "unit == null");
         if (this.disposed) {
            return Disposables.disposed();
         } else {
            var1 = RxJavaPlugins.onSchedule(var1);
            ScheduledRunnable var6 = new ScheduledRunnable(this.handler, var1);
            Message var5 = Message.obtain(this.handler, var6);
            var5.obj = this;
            if (this.async) {
               var5.setAsynchronous(true);
            }

            this.handler.sendMessageDelayed(var5, var4.toMillis(var2));
            if (this.disposed) {
               this.handler.removeCallbacks(var6);
               return Disposables.disposed();
            } else {
               return var6;
            }
         }
      }
   }

   private static final class ScheduledRunnable implements Runnable, Disposable {
      private final Runnable delegate;
      private volatile boolean disposed;
      private final Handler handler;

      ScheduledRunnable(Handler var1, Runnable var2) {
         this.handler = var1;
         this.delegate = var2;
      }

      public void dispose() {
         this.handler.removeCallbacks(this);
         this.disposed = true;
      }

      public boolean isDisposed() {
         return this.disposed;
      }

      public void run() {
         try {
            this.delegate.run();
         } catch (Throwable var3) {
            RxJavaPlugins.onError(var3);
            return;
         }

      }
   }
}
