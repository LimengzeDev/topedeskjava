package io.sentry.android.core;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import io.sentry.Breadcrumb;
import io.sentry.Hint;
import io.sentry.IHub;
import io.sentry.Integration;
import io.sentry.SentryLevel;
import io.sentry.SentryOptions;
import io.sentry.util.Objects;
import java.io.Closeable;
import java.io.IOException;

public final class TempSensorBreadcrumbsIntegration implements Integration, Closeable, SensorEventListener {
   private final Context context;
   private IHub hub;
   private SentryAndroidOptions options;
   SensorManager sensorManager;

   public TempSensorBreadcrumbsIntegration(Context var1) {
      this.context = (Context)Objects.requireNonNull(var1, "Context is required");
   }

   public void close() throws IOException {
      SensorManager var1 = this.sensorManager;
      if (var1 != null) {
         var1.unregisterListener(this);
         this.sensorManager = null;
         SentryAndroidOptions var2 = this.options;
         if (var2 != null) {
            var2.getLogger().log(SentryLevel.DEBUG, "TempSensorBreadcrumbsIntegration removed.");
         }
      }

   }

   public void onAccuracyChanged(Sensor var1, int var2) {
   }

   public void onSensorChanged(SensorEvent var1) {
      float[] var2 = var1.values;
      if (var2 != null && var2.length != 0 && var2[0] != 0.0F && this.hub != null) {
         Breadcrumb var3 = new Breadcrumb();
         var3.setType("system");
         var3.setCategory("device.event");
         var3.setData("action", "TYPE_AMBIENT_TEMPERATURE");
         var3.setData("accuracy", var1.accuracy);
         var3.setData("timestamp", var1.timestamp);
         var3.setLevel(SentryLevel.INFO);
         var3.setData("degree", var1.values[0]);
         Hint var4 = new Hint();
         var4.set("android:sensorEvent", var1);
         this.hub.addBreadcrumb(var3, var4);
      }

   }

   public void register(IHub var1, SentryOptions var2) {
      this.hub = (IHub)Objects.requireNonNull(var1, "Hub is required");
      SentryAndroidOptions var33;
      if (var2 instanceof SentryAndroidOptions) {
         var33 = (SentryAndroidOptions)var2;
      } else {
         var33 = null;
      }

      var33 = (SentryAndroidOptions)Objects.requireNonNull(var33, "SentryAndroidOptions is required");
      this.options = var33;
      var33.getLogger().log(SentryLevel.DEBUG, "enableSystemEventsBreadcrumbs enabled: %s", this.options.isEnableSystemEventBreadcrumbs());
      if (this.options.isEnableSystemEventBreadcrumbs()) {
         Throwable var10000;
         label265: {
            SensorManager var34;
            boolean var10001;
            try {
               var34 = (SensorManager)this.context.getSystemService("sensor");
               this.sensorManager = var34;
            } catch (Throwable var32) {
               var10000 = var32;
               var10001 = false;
               break label265;
            }

            if (var34 != null) {
               Sensor var35;
               try {
                  var35 = var34.getDefaultSensor(13);
               } catch (Throwable var30) {
                  var10000 = var30;
                  var10001 = false;
                  break label265;
               }

               if (var35 != null) {
                  try {
                     this.sensorManager.registerListener(this, var35, 3);
                     var2.getLogger().log(SentryLevel.DEBUG, "TempSensorBreadcrumbsIntegration installed.");
                  } catch (Throwable var28) {
                     var10000 = var28;
                     var10001 = false;
                     break label265;
                  }
               } else {
                  try {
                     this.options.getLogger().log(SentryLevel.INFO, "TYPE_AMBIENT_TEMPERATURE is not available.");
                  } catch (Throwable var29) {
                     var10000 = var29;
                     var10001 = false;
                     break label265;
                  }
               }

               return;
            } else {
               try {
                  this.options.getLogger().log(SentryLevel.INFO, "SENSOR_SERVICE is not available.");
               } catch (Throwable var31) {
                  var10000 = var31;
                  var10001 = false;
                  break label265;
               }
            }

            return;
         }

         Throwable var36 = var10000;
         var2.getLogger().log(SentryLevel.ERROR, var36, "Failed to init. the SENSOR_SERVICE.");
      }

   }
}
