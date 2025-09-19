package io.sentry.android.core;

import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.DefaultLifecycleObserver.-CC;
import io.sentry.Breadcrumb;
import io.sentry.IHub;
import io.sentry.SentryLevel;
import io.sentry.transport.CurrentDateProvider;
import io.sentry.transport.ICurrentDateProvider;
import java.util.Timer;
import java.util.TimerTask;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;

final class LifecycleWatcher implements DefaultLifecycleObserver {
   private final ICurrentDateProvider currentDateProvider;
   private final boolean enableAppLifecycleBreadcrumbs;
   private final boolean enableSessionTracking;
   private final IHub hub;
   private final AtomicLong lastUpdatedSession;
   private final AtomicBoolean runningSession;
   private final long sessionIntervalMillis;
   private final Timer timer;
   private final Object timerLock;
   private TimerTask timerTask;

   LifecycleWatcher(IHub var1, long var2, boolean var4, boolean var5) {
      this(var1, var2, var4, var5, CurrentDateProvider.getInstance());
   }

   LifecycleWatcher(IHub var1, long var2, boolean var4, boolean var5, ICurrentDateProvider var6) {
      this.lastUpdatedSession = new AtomicLong(0L);
      this.timerLock = new Object();
      this.runningSession = new AtomicBoolean();
      this.sessionIntervalMillis = var2;
      this.enableSessionTracking = var4;
      this.enableAppLifecycleBreadcrumbs = var5;
      this.hub = var1;
      this.currentDateProvider = var6;
      if (var4) {
         this.timer = new Timer(true);
      } else {
         this.timer = null;
      }

   }

   private void addAppBreadcrumb(String var1) {
      if (this.enableAppLifecycleBreadcrumbs) {
         Breadcrumb var2 = new Breadcrumb();
         var2.setType("navigation");
         var2.setData("state", var1);
         var2.setCategory("app.lifecycle");
         var2.setLevel(SentryLevel.INFO);
         this.hub.addBreadcrumb(var2);
      }

   }

   private void addSessionBreadcrumb(String var1) {
      Breadcrumb var2 = new Breadcrumb();
      var2.setType("session");
      var2.setData("state", var1);
      var2.setCategory("app.lifecycle");
      var2.setLevel(SentryLevel.INFO);
      this.hub.addBreadcrumb(var2);
   }

   private void cancelTask() {
      Object var1 = this.timerLock;
      synchronized(var1){}

      Throwable var10000;
      boolean var10001;
      label176: {
         TimerTask var2;
         try {
            var2 = this.timerTask;
         } catch (Throwable var22) {
            var10000 = var22;
            var10001 = false;
            break label176;
         }

         if (var2 != null) {
            try {
               var2.cancel();
               this.timerTask = null;
            } catch (Throwable var21) {
               var10000 = var21;
               var10001 = false;
               break label176;
            }
         }

         label165:
         try {
            return;
         } catch (Throwable var20) {
            var10000 = var20;
            var10001 = false;
            break label165;
         }
      }

      while(true) {
         Throwable var23 = var10000;

         try {
            throw var23;
         } catch (Throwable var19) {
            var10000 = var19;
            var10001 = false;
            continue;
         }
      }
   }

   private void scheduleEndSession() {
      Object var1 = this.timerLock;
      synchronized(var1){}

      Throwable var10000;
      boolean var10001;
      label122: {
         try {
            this.cancelTask();
            if (this.timer != null) {
               TimerTask var2 = new TimerTask(this) {
                  final LifecycleWatcher this$0;

                  {
                     this.this$0 = var1;
                  }

                  public void run() {
                     this.this$0.addSessionBreadcrumb("end");
                     this.this$0.hub.endSession();
                     this.this$0.runningSession.set(false);
                  }
               };
               this.timerTask = var2;
               this.timer.schedule(var2, this.sessionIntervalMillis);
            }
         } catch (Throwable var14) {
            var10000 = var14;
            var10001 = false;
            break label122;
         }

         label119:
         try {
            return;
         } catch (Throwable var13) {
            var10000 = var13;
            var10001 = false;
            break label119;
         }
      }

      while(true) {
         Throwable var15 = var10000;

         try {
            throw var15;
         } catch (Throwable var12) {
            var10000 = var12;
            var10001 = false;
            continue;
         }
      }
   }

   private void startSession() {
      if (this.enableSessionTracking) {
         this.cancelTask();
         long var3 = this.currentDateProvider.getCurrentTimeMillis();
         long var1 = this.lastUpdatedSession.get();
         if (var1 == 0L || var1 + this.sessionIntervalMillis <= var3) {
            this.addSessionBreadcrumb("start");
            this.hub.startSession();
            this.runningSession.set(true);
         }

         this.lastUpdatedSession.set(var3);
      }

   }

   Timer getTimer() {
      return this.timer;
   }

   TimerTask getTimerTask() {
      return this.timerTask;
   }

   AtomicBoolean isRunningSession() {
      return this.runningSession;
   }

   // $FF: synthetic method
   public void onCreate(LifecycleOwner var1) {
      -CC.$default$onCreate(this, var1);
   }

   // $FF: synthetic method
   public void onDestroy(LifecycleOwner var1) {
      -CC.$default$onDestroy(this, var1);
   }

   // $FF: synthetic method
   public void onPause(LifecycleOwner var1) {
      -CC.$default$onPause(this, var1);
   }

   // $FF: synthetic method
   public void onResume(LifecycleOwner var1) {
      -CC.$default$onResume(this, var1);
   }

   public void onStart(LifecycleOwner var1) {
      this.startSession();
      this.addAppBreadcrumb("foreground");
   }

   public void onStop(LifecycleOwner var1) {
      if (this.enableSessionTracking) {
         long var2 = this.currentDateProvider.getCurrentTimeMillis();
         this.lastUpdatedSession.set(var2);
         this.scheduleEndSession();
      }

      this.addAppBreadcrumb("background");
   }
}
