package io.sentry.android.core;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.res.Configuration;
import io.sentry.Breadcrumb;
import io.sentry.Hint;
import io.sentry.IHub;
import io.sentry.Integration;
import io.sentry.SentryLevel;
import io.sentry.SentryOptions;
import io.sentry.android.core.internal.util.DeviceOrientations;
import io.sentry.protocol.Device;
import io.sentry.util.Objects;
import java.io.Closeable;
import java.io.IOException;
import java.util.Locale;

public final class AppComponentsBreadcrumbsIntegration implements Integration, Closeable, ComponentCallbacks2 {
   private final Context context;
   private IHub hub;
   private SentryAndroidOptions options;

   public AppComponentsBreadcrumbsIntegration(Context var1) {
      this.context = (Context)Objects.requireNonNull(var1, "Context is required");
   }

   private void createLowMemoryBreadcrumb(Integer var1) {
      if (this.hub != null) {
         Breadcrumb var2 = new Breadcrumb();
         if (var1 != null) {
            if (var1 < 40) {
               return;
            }

            var2.setData("level", var1);
         }

         var2.setType("system");
         var2.setCategory("device.event");
         var2.setMessage("Low memory");
         var2.setData("action", "LOW_MEMORY");
         var2.setLevel(SentryLevel.WARNING);
         this.hub.addBreadcrumb(var2);
      }

   }

   public void close() throws IOException {
      SentryAndroidOptions var1;
      label37:
      try {
         this.context.unregisterComponentCallbacks(this);
      } catch (Throwable var4) {
         var1 = this.options;
         if (var1 != null) {
            var1.getLogger().log(SentryLevel.DEBUG, var4, "It was not possible to unregisterComponentCallbacks");
         }
         break label37;
      }

      var1 = this.options;
      if (var1 != null) {
         var1.getLogger().log(SentryLevel.DEBUG, "AppComponentsBreadcrumbsIntegration removed.");
      }

   }

   public void onConfigurationChanged(Configuration var1) {
      if (this.hub != null) {
         Device.DeviceOrientation var2 = DeviceOrientations.getOrientation(this.context.getResources().getConfiguration().orientation);
         String var4;
         if (var2 != null) {
            var4 = var2.name().toLowerCase(Locale.ROOT);
         } else {
            var4 = "undefined";
         }

         Breadcrumb var3 = new Breadcrumb();
         var3.setType("navigation");
         var3.setCategory("device.orientation");
         var3.setData("position", var4);
         var3.setLevel(SentryLevel.INFO);
         Hint var5 = new Hint();
         var5.set("android:configuration", var1);
         this.hub.addBreadcrumb(var3, var5);
      }

   }

   public void onLowMemory() {
      this.createLowMemoryBreadcrumb((Integer)null);
   }

   public void onTrimMemory(int var1) {
      this.createLowMemoryBreadcrumb(var1);
   }

   public void register(IHub var1, SentryOptions var2) {
      this.hub = (IHub)Objects.requireNonNull(var1, "Hub is required");
      SentryAndroidOptions var5;
      if (var2 instanceof SentryAndroidOptions) {
         var5 = (SentryAndroidOptions)var2;
      } else {
         var5 = null;
      }

      var5 = (SentryAndroidOptions)Objects.requireNonNull(var5, "SentryAndroidOptions is required");
      this.options = var5;
      var5.getLogger().log(SentryLevel.DEBUG, "AppComponentsBreadcrumbsIntegration enabled: %s", this.options.isEnableAppComponentBreadcrumbs());
      if (this.options.isEnableAppComponentBreadcrumbs()) {
         try {
            this.context.registerComponentCallbacks(this);
            var2.getLogger().log(SentryLevel.DEBUG, "AppComponentsBreadcrumbsIntegration installed.");
         } catch (Throwable var4) {
            this.options.setEnableAppComponentBreadcrumbs(false);
            var2.getLogger().log(SentryLevel.INFO, var4, "ComponentCallbacks2 is not available.");
            return;
         }
      }

   }
}
