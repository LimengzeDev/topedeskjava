package io.sentry.android.core;

import android.app.ActivityManager;
import android.content.Context;
import android.os.Debug;
import io.sentry.ILogger;
import io.sentry.SentryLevel;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;

final class ANRWatchDog extends Thread {
   private final ANRListener anrListener;
   private final Context context;
   private final ILogger logger;
   private final boolean reportInDebug;
   private final AtomicBoolean reported;
   private final AtomicLong tick;
   private final Runnable ticker;
   private final long timeoutIntervalMillis;
   private final MainLooperHandler uiHandler;

   ANRWatchDog(long var1, boolean var3, ANRListener var4, ILogger var5, Context var6) {
      this(var1, var3, var4, var5, new MainLooperHandler(), var6);
   }

   ANRWatchDog(long var1, boolean var3, ANRListener var4, ILogger var5, MainLooperHandler var6, Context var7) {
      this.tick = new AtomicLong(0L);
      this.reported = new AtomicBoolean(false);
      this.ticker = new ANRWatchDog$$ExternalSyntheticLambda0(this);
      this.reportInDebug = var3;
      this.anrListener = var4;
      this.timeoutIntervalMillis = var1;
      this.logger = var5;
      this.uiHandler = var6;
      this.context = var7;
   }

   // $FF: synthetic method
   public void lambda$new$0$io_sentry_android_core_ANRWatchDog/* $FF was: lambda$new$0$io-sentry-android-core-ANRWatchDog*/() {
      this.tick.set(0L);
      this.reported.set(false);
   }

   public void run() {
      this.setName("|ANR-WatchDog|");
      long var2 = this.timeoutIntervalMillis;

      while(!this.isInterrupted()) {
         boolean var1;
         if (this.tick.get() == 0L) {
            var1 = true;
         } else {
            var1 = false;
         }

         this.tick.addAndGet(var2);
         if (var1) {
            this.uiHandler.post(this.ticker);
         }

         try {
            Thread.sleep(var2);
         } catch (InterruptedException var10) {
            try {
               Thread.currentThread().interrupt();
            } catch (SecurityException var9) {
               this.logger.log(SentryLevel.WARNING, "Failed to interrupt due to SecurityException: %s", var10.getMessage());
               break;
            }

            this.logger.log(SentryLevel.WARNING, "Interrupted: %s", var10.getMessage());
            return;
         }

         if (this.tick.get() != 0L && !this.reported.get()) {
            if (!this.reportInDebug && (Debug.isDebuggerConnected() || Debug.waitingForDebugger())) {
               this.logger.log(SentryLevel.DEBUG, "An ANR was detected but ignored because the debugger is connected.");
               this.reported.set(true);
            } else {
               ActivityManager var5 = (ActivityManager)this.context.getSystemService("activity");
               if (var5 != null) {
                  List var4 = null;

                  label150: {
                     List var14;
                     try {
                        var14 = var5.getProcessesInErrorState();
                     } catch (Throwable var11) {
                        this.logger.log(SentryLevel.ERROR, "Error getting ActivityManager#getProcessesInErrorState.", var11);
                        break label150;
                     }

                     var4 = var14;
                  }

                  if (var4 == null) {
                     continue;
                  }

                  Iterator var12 = var4.iterator();

                  while(true) {
                     if (!var12.hasNext()) {
                        var1 = false;
                        break;
                     }

                     if (((ActivityManager.ProcessErrorStateInfo)var12.next()).condition == 2) {
                        var1 = true;
                        break;
                     }
                  }

                  if (!var1) {
                     continue;
                  }
               }

               this.logger.log(SentryLevel.INFO, "Raising ANR");
               StringBuilder var13 = new StringBuilder();
               var13.append("Application Not Responding for at least ");
               var13.append(this.timeoutIntervalMillis);
               var13.append(" ms.");
               ApplicationNotResponding var15 = new ApplicationNotResponding(var13.toString(), this.uiHandler.getThread());
               this.anrListener.onAppNotResponding(var15);
               var2 = this.timeoutIntervalMillis;
               this.reported.set(true);
            }
         }
      }

   }

   public interface ANRListener {
      void onAppNotResponding(ApplicationNotResponding var1);
   }
}
