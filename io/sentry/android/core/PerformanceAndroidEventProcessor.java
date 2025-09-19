package io.sentry.android.core;

import io.sentry.EventProcessor;
import io.sentry.Hint;
import io.sentry.MeasurementUnit;
import io.sentry.SentryEvent;
import io.sentry.SpanContext;
import io.sentry.protocol.MeasurementValue;
import io.sentry.protocol.SentryId;
import io.sentry.protocol.SentrySpan;
import io.sentry.protocol.SentryTransaction;
import io.sentry.util.Objects;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

final class PerformanceAndroidEventProcessor implements EventProcessor {
   private final ActivityFramesTracker activityFramesTracker;
   private final SentryAndroidOptions options;
   private boolean sentStartMeasurement = false;

   PerformanceAndroidEventProcessor(SentryAndroidOptions var1, ActivityFramesTracker var2) {
      this.options = (SentryAndroidOptions)Objects.requireNonNull(var1, "SentryAndroidOptions is required");
      this.activityFramesTracker = (ActivityFramesTracker)Objects.requireNonNull(var2, "ActivityFramesTracker is required");
   }

   private boolean hasAppStartSpan(List<SentrySpan> var1) {
      Iterator var3 = var1.iterator();

      SentrySpan var2;
      do {
         if (!var3.hasNext()) {
            return false;
         }

         var2 = (SentrySpan)var3.next();
      } while(!var2.getOp().contentEquals("app.start.cold") && !var2.getOp().contentEquals("app.start.warm"));

      return true;
   }

   public SentryEvent process(SentryEvent var1, Hint var2) {
      return var1;
   }

   public SentryTransaction process(SentryTransaction var1, Hint var2) {
      synchronized(this){}

      Throwable var10000;
      label623: {
         boolean var3;
         boolean var10001;
         try {
            var3 = this.options.isTracingEnabled();
         } catch (Throwable var60) {
            var10000 = var60;
            var10001 = false;
            break label623;
         }

         if (!var3) {
            return var1;
         }

         label613: {
            Long var62;
            try {
               if (this.sentStartMeasurement || !this.hasAppStartSpan(var1.getSpans())) {
                  break label613;
               }

               var62 = AppStartState.getInstance().getAppStartInterval();
            } catch (Throwable var59) {
               var10000 = var59;
               var10001 = false;
               break label623;
            }

            if (var62 != null) {
               MeasurementValue var4;
               String var63;
               label604: {
                  label603: {
                     try {
                        var4 = new MeasurementValue((float)var62, MeasurementUnit.Duration.MILLISECOND.apiName());
                        if (AppStartState.getInstance().isColdStart()) {
                           break label603;
                        }
                     } catch (Throwable var58) {
                        var10000 = var58;
                        var10001 = false;
                        break label623;
                     }

                     var63 = "app_start_warm";
                     break label604;
                  }

                  var63 = "app_start_cold";
               }

               try {
                  var1.getMeasurements().put(var63, var4);
                  this.sentStartMeasurement = true;
               } catch (Throwable var57) {
                  var10000 = var57;
                  var10001 = false;
                  break label623;
               }
            }
         }

         SpanContext var64;
         SentryId var66;
         try {
            var66 = var1.getEventId();
            var64 = var1.getContexts().getTrace();
         } catch (Throwable var56) {
            var10000 = var56;
            var10001 = false;
            break label623;
         }

         if (var66 == null || var64 == null) {
            return var1;
         }

         Map var65;
         try {
            if (!var64.getOperation().contentEquals("ui.load")) {
               return var1;
            }

            var65 = this.activityFramesTracker.takeMetrics(var66);
         } catch (Throwable var55) {
            var10000 = var55;
            var10001 = false;
            break label623;
         }

         if (var65 == null) {
            return var1;
         }

         label588:
         try {
            var1.getMeasurements().putAll(var65);
            return var1;
         } catch (Throwable var54) {
            var10000 = var54;
            var10001 = false;
            break label588;
         }
      }

      Throwable var61 = var10000;
      throw var61;
   }
}
