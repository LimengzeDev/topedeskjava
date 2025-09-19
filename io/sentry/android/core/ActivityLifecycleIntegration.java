package io.sentry.android.core;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import io.sentry.Breadcrumb;
import io.sentry.Hint;
import io.sentry.IHub;
import io.sentry.ISpan;
import io.sentry.ITransaction;
import io.sentry.Integration;
import io.sentry.Scope;
import io.sentry.SentryLevel;
import io.sentry.SentryOptions;
import io.sentry.SpanStatus;
import io.sentry.TransactionContext;
import io.sentry.TransactionOptions;
import io.sentry.protocol.TransactionNameSource;
import io.sentry.util.Objects;
import java.io.Closeable;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.Date;
import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

public final class ActivityLifecycleIntegration implements Integration, Closeable, Application.ActivityLifecycleCallbacks {
   static final String APP_START_COLD = "app.start.cold";
   static final String APP_START_WARM = "app.start.warm";
   static final String UI_LOAD_OP = "ui.load";
   private final WeakHashMap<Activity, ITransaction> activitiesWithOngoingTransactions = new WeakHashMap();
   private final ActivityFramesTracker activityFramesTracker;
   private ISpan appStartSpan;
   private final Application application;
   private boolean firstActivityCreated = false;
   private boolean firstActivityResumed = false;
   private boolean foregroundImportance = false;
   private IHub hub;
   private boolean isAllActivityCallbacksAvailable;
   private SentryAndroidOptions options;
   private boolean performanceEnabled = false;

   public ActivityLifecycleIntegration(Application var1, BuildInfoProvider var2, ActivityFramesTracker var3) {
      var1 = (Application)Objects.requireNonNull(var1, "Application is required");
      this.application = var1;
      Objects.requireNonNull(var2, "BuildInfoProvider is required");
      this.activityFramesTracker = (ActivityFramesTracker)Objects.requireNonNull(var3, "ActivityFramesTracker is required");
      if (var2.getSdkInfoVersion() >= 29) {
         this.isAllActivityCallbacksAvailable = true;
      }

      this.foregroundImportance = this.isForegroundImportance(var1);
   }

   private void addBreadcrumb(Activity var1, String var2) {
      SentryAndroidOptions var3 = this.options;
      if (var3 != null && this.hub != null && var3.isEnableActivityLifecycleBreadcrumbs()) {
         Breadcrumb var5 = new Breadcrumb();
         var5.setType("navigation");
         var5.setData("state", var2);
         var5.setData("screen", this.getActivityName(var1));
         var5.setCategory("ui.lifecycle");
         var5.setLevel(SentryLevel.INFO);
         Hint var4 = new Hint();
         var4.set("android:activity", var1);
         this.hub.addBreadcrumb(var5, var4);
      }

   }

   private void finishTransaction(ITransaction var1) {
      if (var1 != null) {
         if (var1.isFinished()) {
            return;
         }

         SpanStatus var3 = var1.getStatus();
         SpanStatus var2 = var3;
         if (var3 == null) {
            var2 = SpanStatus.OK;
         }

         var1.finish(var2);
         IHub var4 = this.hub;
         if (var4 != null) {
            var4.configureScope(new ActivityLifecycleIntegration$$ExternalSyntheticLambda2(this, var1));
         }
      }

   }

   private String getActivityName(Activity var1) {
      return var1.getClass().getSimpleName();
   }

   private String getAppStartDesc(boolean var1) {
      return var1 ? "Cold Start" : "Warm Start";
   }

   private String getAppStartOp(boolean var1) {
      return var1 ? "app.start.cold" : "app.start.warm";
   }

   private boolean isForegroundImportance(Context param1) {
      // $FF: Couldn't be decompiled
   }

   private boolean isPerformanceEnabled(SentryAndroidOptions var1) {
      boolean var2;
      if (var1.isTracingEnabled() && var1.isEnableAutoActivityLifecycleTracing()) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   private boolean isRunningTransaction(Activity var1) {
      return this.activitiesWithOngoingTransactions.containsKey(var1);
   }

   // $FF: synthetic method
   static void lambda$clearScope$3(ITransaction var0, Scope var1, ITransaction var2) {
      if (var2 == var0) {
         var1.clearTransaction();
      }

   }

   private void setColdStart(Bundle var1) {
      if (!this.firstActivityCreated) {
         AppStartState var3 = AppStartState.getInstance();
         boolean var2;
         if (var1 == null) {
            var2 = true;
         } else {
            var2 = false;
         }

         var3.setColdStart(var2);
      }

   }

   private void startTracing(Activity var1) {
      WeakReference var4 = new WeakReference(var1);
      if (this.performanceEnabled && !this.isRunningTransaction(var1) && this.hub != null) {
         this.stopPreviousTransactions();
         String var3 = this.getActivityName(var1);
         Date var2;
         if (this.foregroundImportance) {
            var2 = AppStartState.getInstance().getAppStartTime();
         } else {
            var2 = null;
         }

         Boolean var5 = AppStartState.getInstance().isColdStart();
         TransactionOptions var6 = new TransactionOptions();
         var6.setWaitForChildren(true);
         var6.setTransactionFinishedCallback(new ActivityLifecycleIntegration$$ExternalSyntheticLambda4(this, var4, var3));
         if (!this.firstActivityCreated && var2 != null && var5 != null) {
            var6.setStartTimestamp(var2);
         }

         ITransaction var7 = this.hub.startTransaction(new TransactionContext(var3, TransactionNameSource.COMPONENT, "ui.load"), var6);
         if (!this.firstActivityCreated && var2 != null && var5 != null) {
            this.appStartSpan = var7.startChild(this.getAppStartOp(var5), this.getAppStartDesc(var5), var2);
         }

         this.hub.configureScope(new ActivityLifecycleIntegration$$ExternalSyntheticLambda3(this, var7));
         this.activitiesWithOngoingTransactions.put(var1, var7);
      }

   }

   private void stopPreviousTransactions() {
      Iterator var1 = this.activitiesWithOngoingTransactions.entrySet().iterator();

      while(var1.hasNext()) {
         this.finishTransaction((ITransaction)((Map.Entry)var1.next()).getValue());
      }

   }

   private void stopTracing(Activity var1, boolean var2) {
      if (this.performanceEnabled && var2) {
         this.finishTransaction((ITransaction)this.activitiesWithOngoingTransactions.get(var1));
      }

   }

   void applyScope(Scope var1, ITransaction var2) {
      var1.withTransaction(new ActivityLifecycleIntegration$$ExternalSyntheticLambda1(this, var1, var2));
   }

   void clearScope(Scope var1, ITransaction var2) {
      var1.withTransaction(new ActivityLifecycleIntegration$$ExternalSyntheticLambda0(var2, var1));
   }

   public void close() throws IOException {
      this.application.unregisterActivityLifecycleCallbacks(this);
      SentryAndroidOptions var1 = this.options;
      if (var1 != null) {
         var1.getLogger().log(SentryLevel.DEBUG, "ActivityLifecycleIntegration removed.");
      }

      this.activityFramesTracker.stop();
   }

   WeakHashMap<Activity, ITransaction> getActivitiesWithOngoingTransactions() {
      return this.activitiesWithOngoingTransactions;
   }

   ActivityFramesTracker getActivityFramesTracker() {
      return this.activityFramesTracker;
   }

   ISpan getAppStartSpan() {
      return this.appStartSpan;
   }

   // $FF: synthetic method
   public void lambda$applyScope$2$io_sentry_android_core_ActivityLifecycleIntegration/* $FF was: lambda$applyScope$2$io-sentry-android-core-ActivityLifecycleIntegration*/(Scope var1, ITransaction var2, ITransaction var3) {
      if (var3 == null) {
         var1.setTransaction(var2);
      } else {
         SentryAndroidOptions var4 = this.options;
         if (var4 != null) {
            var4.getLogger().log(SentryLevel.DEBUG, "Transaction '%s' won't be bound to the Scope since there's one already in there.", var2.getName());
         }
      }

   }

   // $FF: synthetic method
   public void lambda$finishTransaction$4$io_sentry_android_core_ActivityLifecycleIntegration/* $FF was: lambda$finishTransaction$4$io-sentry-android-core-ActivityLifecycleIntegration*/(ITransaction var1, Scope var2) {
      this.clearScope(var2, var1);
   }

   // $FF: synthetic method
   public void lambda$startTracing$0$io_sentry_android_core_ActivityLifecycleIntegration/* $FF was: lambda$startTracing$0$io-sentry-android-core-ActivityLifecycleIntegration*/(WeakReference var1, String var2, ITransaction var3) {
      Activity var4 = (Activity)var1.get();
      if (var4 != null) {
         this.activityFramesTracker.setMetrics(var4, var3.getEventId());
      } else {
         SentryAndroidOptions var5 = this.options;
         if (var5 != null) {
            var5.getLogger().log(SentryLevel.WARNING, "Unable to track activity frames as the Activity %s has been destroyed.", var2);
         }
      }

   }

   // $FF: synthetic method
   public void lambda$startTracing$1$io_sentry_android_core_ActivityLifecycleIntegration/* $FF was: lambda$startTracing$1$io-sentry-android-core-ActivityLifecycleIntegration*/(ITransaction var1, Scope var2) {
      this.applyScope(var2, var1);
   }

   public void onActivityCreated(Activity var1, Bundle var2) {
      synchronized(this){}

      try {
         this.setColdStart(var2);
         this.addBreadcrumb(var1, "created");
         this.startTracing(var1);
         this.firstActivityCreated = true;
      } finally {
         ;
      }

   }

   public void onActivityDestroyed(Activity var1) {
      synchronized(this){}

      Throwable var10000;
      label140: {
         boolean var10001;
         ISpan var2;
         try {
            this.addBreadcrumb(var1, "destroyed");
            var2 = this.appStartSpan;
         } catch (Throwable var14) {
            var10000 = var14;
            var10001 = false;
            break label140;
         }

         if (var2 != null) {
            try {
               if (!var2.isFinished()) {
                  this.appStartSpan.finish(SpanStatus.CANCELLED);
               }
            } catch (Throwable var13) {
               var10000 = var13;
               var10001 = false;
               break label140;
            }
         }

         label128:
         try {
            this.stopTracing(var1, true);
            this.appStartSpan = null;
            if (this.performanceEnabled) {
               this.activitiesWithOngoingTransactions.remove(var1);
            }

            return;
         } catch (Throwable var12) {
            var10000 = var12;
            var10001 = false;
            break label128;
         }
      }

      Throwable var15 = var10000;
      throw var15;
   }

   public void onActivityPaused(Activity var1) {
      synchronized(this){}

      try {
         this.addBreadcrumb(var1, "paused");
      } finally {
         ;
      }

   }

   public void onActivityPostResumed(Activity var1) {
      synchronized(this){}

      Throwable var10000;
      label84: {
         boolean var10001;
         SentryAndroidOptions var2;
         try {
            if (!this.isAllActivityCallbacksAvailable) {
               return;
            }

            var2 = this.options;
         } catch (Throwable var8) {
            var10000 = var8;
            var10001 = false;
            break label84;
         }

         if (var2 == null) {
            return;
         }

         label75:
         try {
            this.stopTracing(var1, var2.isEnableActivityLifecycleTracingAutoFinish());
            return;
         } catch (Throwable var7) {
            var10000 = var7;
            var10001 = false;
            break label75;
         }
      }

      Throwable var9 = var10000;
      throw var9;
   }

   public void onActivityResumed(Activity var1) {
      synchronized(this){}

      Throwable var10000;
      label687: {
         SentryAndroidOptions var2;
         boolean var10001;
         label691: {
            label689: {
               try {
                  if (this.firstActivityResumed) {
                     break label691;
                  }

                  if (this.foregroundImportance) {
                     AppStartState.getInstance().setAppStartEnd();
                     break label689;
                  }
               } catch (Throwable var74) {
                  var10000 = var74;
                  var10001 = false;
                  break label687;
               }

               try {
                  var2 = this.options;
               } catch (Throwable var72) {
                  var10000 = var72;
                  var10001 = false;
                  break label687;
               }

               if (var2 != null) {
                  try {
                     var2.getLogger().log(SentryLevel.DEBUG, "App Start won't be reported because Process wasn't of foregroundImportance.");
                  } catch (Throwable var71) {
                     var10000 = var71;
                     var10001 = false;
                     break label687;
                  }
               }
            }

            label670: {
               ISpan var76;
               try {
                  if (!this.performanceEnabled) {
                     break label670;
                  }

                  var76 = this.appStartSpan;
               } catch (Throwable var73) {
                  var10000 = var73;
                  var10001 = false;
                  break label687;
               }

               if (var76 != null) {
                  try {
                     var76.finish();
                  } catch (Throwable var70) {
                     var10000 = var70;
                     var10001 = false;
                     break label687;
                  }
               }
            }

            try {
               this.firstActivityResumed = true;
            } catch (Throwable var69) {
               var10000 = var69;
               var10001 = false;
               break label687;
            }
         }

         try {
            this.addBreadcrumb(var1, "resumed");
            if (this.isAllActivityCallbacksAvailable) {
               return;
            }

            var2 = this.options;
         } catch (Throwable var68) {
            var10000 = var68;
            var10001 = false;
            break label687;
         }

         if (var2 == null) {
            return;
         }

         label650:
         try {
            this.stopTracing(var1, var2.isEnableActivityLifecycleTracingAutoFinish());
            return;
         } catch (Throwable var67) {
            var10000 = var67;
            var10001 = false;
            break label650;
         }
      }

      Throwable var75 = var10000;
      throw var75;
   }

   public void onActivitySaveInstanceState(Activity var1, Bundle var2) {
      synchronized(this){}

      try {
         this.addBreadcrumb(var1, "saveInstanceState");
      } finally {
         ;
      }

   }

   public void onActivityStarted(Activity var1) {
      synchronized(this){}

      try {
         this.activityFramesTracker.addActivity(var1);
         this.addBreadcrumb(var1, "started");
      } finally {
         ;
      }

   }

   public void onActivityStopped(Activity var1) {
      synchronized(this){}

      try {
         this.addBreadcrumb(var1, "stopped");
      } finally {
         ;
      }

   }

   public void register(IHub var1, SentryOptions var2) {
      SentryAndroidOptions var3;
      if (var2 instanceof SentryAndroidOptions) {
         var3 = (SentryAndroidOptions)var2;
      } else {
         var3 = null;
      }

      this.options = (SentryAndroidOptions)Objects.requireNonNull(var3, "SentryAndroidOptions is required");
      this.hub = (IHub)Objects.requireNonNull(var1, "Hub is required");
      this.options.getLogger().log(SentryLevel.DEBUG, "ActivityLifecycleIntegration enabled: %s", this.options.isEnableActivityLifecycleBreadcrumbs());
      this.performanceEnabled = this.isPerformanceEnabled(this.options);
      if (this.options.isEnableActivityLifecycleBreadcrumbs() || this.performanceEnabled) {
         this.application.registerActivityLifecycleCallbacks(this);
         this.options.getLogger().log(SentryLevel.DEBUG, "ActivityLifecycleIntegration installed.");
      }

   }
}
