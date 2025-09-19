package io.sentry.android.core;

import android.app.Activity;
import android.app.Application;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Bitmap.CompressFormat;
import android.graphics.Bitmap.Config;
import android.os.Bundle;
import android.view.View;
import io.sentry.Attachment;
import io.sentry.EventProcessor;
import io.sentry.EventProcessor$-CC;
import io.sentry.Hint;
import io.sentry.SentryEvent;
import io.sentry.SentryLevel;
import io.sentry.protocol.SentryTransaction;
import io.sentry.util.Objects;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.IOException;
import java.lang.ref.WeakReference;

public final class ScreenshotEventProcessor implements EventProcessor, Application.ActivityLifecycleCallbacks, Closeable {
   private final Application application;
   private final BuildInfoProvider buildInfoProvider;
   private WeakReference<Activity> currentActivity;
   private boolean lifecycleCallbackInstalled = true;
   private final SentryAndroidOptions options;

   public ScreenshotEventProcessor(Application var1, SentryAndroidOptions var2, BuildInfoProvider var3) {
      this.application = (Application)Objects.requireNonNull(var1, "Application is required");
      this.options = (SentryAndroidOptions)Objects.requireNonNull(var2, "SentryAndroidOptions is required");
      this.buildInfoProvider = (BuildInfoProvider)Objects.requireNonNull(var3, "BuildInfoProvider is required");
      var1.registerActivityLifecycleCallbacks(this);
   }

   private void cleanCurrentActivity(Activity var1) {
      WeakReference var2 = this.currentActivity;
      if (var2 != null && var2.get() == var1) {
         this.currentActivity = null;
      }

   }

   private boolean isActivityValid(Activity var1) {
      boolean var3 = false;
      if (var1 == null) {
         return false;
      } else if (this.buildInfoProvider.getSdkInfoVersion() >= 17) {
         boolean var2 = var3;
         if (!var1.isFinishing()) {
            var2 = var3;
            if (!var1.isDestroyed()) {
               var2 = true;
            }
         }

         return var2;
      } else {
         return var1.isFinishing() ^ true;
      }
   }

   private void setCurrentActivity(Activity var1) {
      WeakReference var2 = this.currentActivity;
      if (var2 == null || var2.get() != var1) {
         this.currentActivity = new WeakReference(var1);
      }
   }

   public void close() throws IOException {
      if (this.options.isAttachScreenshot()) {
         this.application.unregisterActivityLifecycleCallbacks(this);
         this.currentActivity = null;
      }

   }

   public void onActivityCreated(Activity var1, Bundle var2) {
      this.setCurrentActivity(var1);
   }

   public void onActivityDestroyed(Activity var1) {
      this.cleanCurrentActivity(var1);
   }

   public void onActivityPaused(Activity var1) {
      this.cleanCurrentActivity(var1);
   }

   public void onActivityResumed(Activity var1) {
      this.setCurrentActivity(var1);
   }

   public void onActivitySaveInstanceState(Activity var1, Bundle var2) {
   }

   public void onActivityStarted(Activity var1) {
      this.setCurrentActivity(var1);
   }

   public void onActivityStopped(Activity var1) {
      this.cleanCurrentActivity(var1);
   }

   public SentryEvent process(SentryEvent var1, Hint var2) {
      if (!this.lifecycleCallbackInstalled) {
         return var1;
      } else if (!this.options.isAttachScreenshot()) {
         this.application.unregisterActivityLifecycleCallbacks(this);
         this.lifecycleCallbackInstalled = false;
         this.options.getLogger().log(SentryLevel.DEBUG, "attachScreenshot is disabled, ScreenshotEventProcessor isn't installed.");
         return var1;
      } else {
         if (var1.isErrored()) {
            WeakReference var3 = this.currentActivity;
            if (var3 != null) {
               Activity var9 = (Activity)var3.get();
               if (this.isActivityValid(var9) && var9.getWindow() != null && var9.getWindow().getDecorView() != null && var9.getWindow().getDecorView().getRootView() != null) {
                  View var6 = var9.getWindow().getDecorView().getRootView();
                  if (var6.getWidth() > 0 && var6.getHeight() > 0) {
                     try {
                        Bitmap var4 = Bitmap.createBitmap(var6.getWidth(), var6.getHeight(), Config.ARGB_8888);
                        Canvas var5 = new Canvas(var4);
                        var6.draw(var5);
                        ByteArrayOutputStream var10 = new ByteArrayOutputStream();
                        var4.compress(CompressFormat.PNG, 0, var10);
                        if (var10.size() > 0) {
                           var2.setScreenshot(Attachment.fromScreenshot(var10.toByteArray()));
                           var2.set("android:activity", var9);
                        } else {
                           this.options.getLogger().log(SentryLevel.DEBUG, "Screenshot is 0 bytes, not attaching the image.");
                        }
                     } catch (Throwable var8) {
                        this.options.getLogger().log(SentryLevel.ERROR, "Taking screenshot failed.", var8);
                        return var1;
                     }
                  } else {
                     this.options.getLogger().log(SentryLevel.DEBUG, "View's width and height is zeroed, not taking screenshot.");
                  }
               } else {
                  this.options.getLogger().log(SentryLevel.DEBUG, "Activity isn't valid, not taking screenshot.");
               }
            }
         }

         return var1;
      }
   }

   // $FF: synthetic method
   public SentryTransaction process(SentryTransaction var1, Hint var2) {
      return EventProcessor$-CC.$default$process(this, (SentryTransaction)var1, var2);
   }
}
