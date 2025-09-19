package io.sentry.android.core;

import android.app.Activity;
import android.util.SparseIntArray;
import androidx.core.app.FrameMetricsAggregator;
import io.sentry.ILogger;
import io.sentry.SentryLevel;
import io.sentry.android.core.internal.util.MainThreadChecker;
import io.sentry.protocol.MeasurementValue;
import io.sentry.protocol.SentryId;
import java.util.HashMap;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.concurrent.ConcurrentHashMap;

public final class ActivityFramesTracker {
   private final Map<SentryId, Map<String, MeasurementValue>> activityMeasurements;
   private final Map<Activity, FrameCounts> frameCountAtStartSnapshots;
   private FrameMetricsAggregator frameMetricsAggregator;
   private final MainLooperHandler handler;
   private final SentryAndroidOptions options;

   public ActivityFramesTracker(LoadClass var1, SentryAndroidOptions var2) {
      this(var1, var2, new MainLooperHandler());
   }

   public ActivityFramesTracker(LoadClass var1, SentryAndroidOptions var2, MainLooperHandler var3) {
      this.frameMetricsAggregator = null;
      this.activityMeasurements = new ConcurrentHashMap();
      this.frameCountAtStartSnapshots = new WeakHashMap();
      if (var1.isClassAvailable("androidx.core.app.FrameMetricsAggregator", var2.getLogger())) {
         this.frameMetricsAggregator = new FrameMetricsAggregator();
      }

      this.options = var2;
      this.handler = var3;
   }

   ActivityFramesTracker(LoadClass var1, SentryAndroidOptions var2, MainLooperHandler var3, FrameMetricsAggregator var4) {
      this(var1, var2, var3);
      this.frameMetricsAggregator = var4;
   }

   private FrameCounts calculateCurrentFrameCounts() {
      if (!this.isFrameMetricsAggregatorAvailable()) {
         return null;
      } else {
         FrameMetricsAggregator var9 = this.frameMetricsAggregator;
         if (var9 == null) {
            return null;
         } else {
            SparseIntArray[] var10 = var9.getMetrics();
            int var3 = 0;
            int var4 = 0;
            int var1;
            int var2;
            if (var10 != null && var10.length > 0) {
               SparseIntArray var11 = var10[0];
               if (var11 != null) {
                  var3 = 0;
                  var2 = 0;

                  int var5;
                  for(var1 = 0; var4 < var11.size(); var1 = var5) {
                     int var8 = var11.keyAt(var4);
                     int var7 = var11.valueAt(var4);
                     var3 += var7;
                     int var6;
                     if (var8 > 700) {
                        var5 = var1 + var7;
                        var6 = var2;
                     } else {
                        var6 = var2;
                        var5 = var1;
                        if (var8 > 16) {
                           var6 = var2 + var7;
                           var5 = var1;
                        }
                     }

                     ++var4;
                     var2 = var6;
                  }

                  return new FrameCounts(var3, var2, var1);
               }
            }

            var2 = 0;
            var1 = 0;
            return new FrameCounts(var3, var2, var1);
         }
      }
   }

   private FrameCounts diffFrameCountsAtEnd(Activity var1) {
      FrameCounts var2 = (FrameCounts)this.frameCountAtStartSnapshots.remove(var1);
      if (var2 == null) {
         return null;
      } else {
         FrameCounts var3 = this.calculateCurrentFrameCounts();
         return var3 == null ? null : new FrameCounts(var3.totalFrames - var2.totalFrames, var3.slowFrames - var2.slowFrames, var3.frozenFrames - var2.frozenFrames);
      }
   }

   private void runSafelyOnUiThread(Runnable var1, String var2) {
      boolean var6 = false;

      label37:
      try {
         var6 = true;
         if (MainThreadChecker.isMainThread()) {
            var1.run();
            var6 = false;
         } else {
            MainLooperHandler var4 = this.handler;
            ActivityFramesTracker$$ExternalSyntheticLambda3 var3 = new ActivityFramesTracker$$ExternalSyntheticLambda3(this, var1, var2);
            var4.post(var3);
            var6 = false;
         }
      } finally {
         if (var6) {
            if (var2 != null) {
               ILogger var9 = this.options.getLogger();
               SentryLevel var8 = SentryLevel.WARNING;
               StringBuilder var10 = new StringBuilder();
               var10.append("Failed to execute ");
               var10.append(var2);
               var9.log(var8, var10.toString());
            }
            break label37;
         }
      }

   }

   private void snapshotFrameCountsAtStart(Activity var1) {
      FrameCounts var2 = this.calculateCurrentFrameCounts();
      if (var2 != null) {
         this.frameCountAtStartSnapshots.put(var1, var2);
      }

   }

   public void addActivity(Activity var1) {
      synchronized(this){}

      Throwable var10000;
      label78: {
         boolean var10001;
         boolean var2;
         try {
            var2 = this.isFrameMetricsAggregatorAvailable();
         } catch (Throwable var9) {
            var10000 = var9;
            var10001 = false;
            break label78;
         }

         if (!var2) {
            return;
         }

         try {
            ActivityFramesTracker$$ExternalSyntheticLambda1 var3 = new ActivityFramesTracker$$ExternalSyntheticLambda1(this, var1);
            this.runSafelyOnUiThread(var3, "FrameMetricsAggregator.add");
            this.snapshotFrameCountsAtStart(var1);
         } catch (Throwable var8) {
            var10000 = var8;
            var10001 = false;
            break label78;
         }

         return;
      }

      Throwable var10 = var10000;
      throw var10;
   }

   public boolean isFrameMetricsAggregatorAvailable() {
      boolean var1;
      if (this.frameMetricsAggregator != null && this.options.isEnableFramesTracking()) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   // $FF: synthetic method
   public void lambda$addActivity$0$io_sentry_android_core_ActivityFramesTracker/* $FF was: lambda$addActivity$0$io-sentry-android-core-ActivityFramesTracker*/(Activity var1) {
      this.frameMetricsAggregator.add(var1);
   }

   // $FF: synthetic method
   public void lambda$runSafelyOnUiThread$3$io_sentry_android_core_ActivityFramesTracker/* $FF was: lambda$runSafelyOnUiThread$3$io-sentry-android-core-ActivityFramesTracker*/(Runnable var1, String var2) {
      boolean var6 = false;

      label29:
      try {
         var6 = true;
         var1.run();
         var6 = false;
      } finally {
         if (var6) {
            if (var2 != null) {
               ILogger var8 = this.options.getLogger();
               SentryLevel var4 = SentryLevel.WARNING;
               StringBuilder var3 = new StringBuilder();
               var3.append("Failed to execute ");
               var3.append(var2);
               var8.log(var4, var3.toString());
            }
            break label29;
         }
      }

   }

   // $FF: synthetic method
   public void lambda$setMetrics$1$io_sentry_android_core_ActivityFramesTracker/* $FF was: lambda$setMetrics$1$io-sentry-android-core-ActivityFramesTracker*/(Activity var1) {
      this.frameMetricsAggregator.remove(var1);
   }

   // $FF: synthetic method
   public void lambda$stop$2$io_sentry_android_core_ActivityFramesTracker/* $FF was: lambda$stop$2$io-sentry-android-core-ActivityFramesTracker*/() {
      this.frameMetricsAggregator.stop();
   }

   public void setMetrics(Activity var1, SentryId var2) {
      synchronized(this){}

      Throwable var10000;
      label248: {
         boolean var3;
         boolean var10001;
         try {
            var3 = this.isFrameMetricsAggregatorAvailable();
         } catch (Throwable var25) {
            var10000 = var25;
            var10001 = false;
            break label248;
         }

         if (!var3) {
            return;
         }

         FrameCounts var6;
         try {
            ActivityFramesTracker$$ExternalSyntheticLambda2 var4 = new ActivityFramesTracker$$ExternalSyntheticLambda2(this, var1);
            this.runSafelyOnUiThread(var4, (String)null);
            var6 = this.diffFrameCountsAtEnd(var1);
         } catch (Throwable var24) {
            var10000 = var24;
            var10001 = false;
            break label248;
         }

         if (var6 != null) {
            try {
               if (var6.totalFrames == 0 && var6.slowFrames == 0 && var6.frozenFrames == 0) {
                  return;
               }
            } catch (Throwable var26) {
               var10000 = var26;
               var10001 = false;
               break label248;
            }

            try {
               MeasurementValue var5 = new MeasurementValue(var6.totalFrames, "none");
               MeasurementValue var29 = new MeasurementValue(var6.slowFrames, "none");
               MeasurementValue var28 = new MeasurementValue(var6.frozenFrames, "none");
               HashMap var30 = new HashMap();
               var30.put("frames_total", var5);
               var30.put("frames_slow", var29);
               var30.put("frames_frozen", var28);
               this.activityMeasurements.put(var2, var30);
            } catch (Throwable var23) {
               var10000 = var23;
               var10001 = false;
               break label248;
            }

            return;
         }

         return;
      }

      Throwable var27 = var10000;
      throw var27;
   }

   public void stop() {
      synchronized(this){}

      try {
         if (this.isFrameMetricsAggregatorAvailable()) {
            ActivityFramesTracker$$ExternalSyntheticLambda0 var1 = new ActivityFramesTracker$$ExternalSyntheticLambda0(this);
            this.runSafelyOnUiThread(var1, "FrameMetricsAggregator.stop");
            this.frameMetricsAggregator.reset();
         }

         this.activityMeasurements.clear();
      } finally {
         ;
      }

   }

   public Map<String, MeasurementValue> takeMetrics(SentryId var1) {
      synchronized(this){}

      Throwable var10000;
      label78: {
         boolean var10001;
         boolean var2;
         try {
            var2 = this.isFrameMetricsAggregatorAvailable();
         } catch (Throwable var9) {
            var10000 = var9;
            var10001 = false;
            break label78;
         }

         if (!var2) {
            return null;
         }

         Map var3;
         try {
            var3 = (Map)this.activityMeasurements.get(var1);
            this.activityMeasurements.remove(var1);
         } catch (Throwable var8) {
            var10000 = var8;
            var10001 = false;
            break label78;
         }

         return var3;
      }

      Throwable var10 = var10000;
      throw var10;
   }

   private static final class FrameCounts {
      private final int frozenFrames;
      private final int slowFrames;
      private final int totalFrames;

      private FrameCounts(int var1, int var2, int var3) {
         this.totalFrames = var1;
         this.slowFrames = var2;
         this.frozenFrames = var3;
      }

      // $FF: synthetic method
      FrameCounts(int var1, int var2, int var3, Object var4) {
         this(var1, var2, var3);
      }
   }
}
