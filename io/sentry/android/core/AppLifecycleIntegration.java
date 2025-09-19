package io.sentry.android.core;

import androidx.lifecycle.ProcessLifecycleOwner;
import io.sentry.IHub;
import io.sentry.Integration;
import io.sentry.SentryLevel;
import io.sentry.SentryOptions;
import io.sentry.android.core.internal.util.MainThreadChecker;
import io.sentry.util.Objects;
import java.io.Closeable;
import java.io.IOException;

public final class AppLifecycleIntegration implements Integration, Closeable {
   private final MainLooperHandler handler;
   private SentryAndroidOptions options;
   LifecycleWatcher watcher;

   public AppLifecycleIntegration() {
      this(new MainLooperHandler());
   }

   AppLifecycleIntegration(MainLooperHandler var1) {
      this.handler = var1;
   }

   private void addObserver(IHub var1) {
      SentryAndroidOptions var2 = this.options;
      if (var2 != null) {
         this.watcher = new LifecycleWatcher(var1, var2.getSessionTrackingIntervalMillis(), this.options.isEnableAutoSessionTracking(), this.options.isEnableAppLifecycleBreadcrumbs());

         try {
            ProcessLifecycleOwner.get().getLifecycle().addObserver(this.watcher);
            this.options.getLogger().log(SentryLevel.DEBUG, "AppLifecycleIntegration installed.");
         } catch (Throwable var4) {
            this.watcher = null;
            this.options.getLogger().log(SentryLevel.ERROR, "AppLifecycleIntegration failed to get Lifecycle and could not be installed.", var4);
            return;
         }

      }
   }

   private void removeObserver() {
      ProcessLifecycleOwner.get().getLifecycle().removeObserver(this.watcher);
   }

   public void close() throws IOException {
      if (this.watcher != null) {
         if (MainThreadChecker.isMainThread()) {
            this.removeObserver();
         } else {
            this.handler.post(new AppLifecycleIntegration$$ExternalSyntheticLambda0(this));
         }

         this.watcher = null;
         SentryAndroidOptions var1 = this.options;
         if (var1 != null) {
            var1.getLogger().log(SentryLevel.DEBUG, "AppLifecycleIntegration removed.");
         }
      }

   }

   // $FF: synthetic method
   public void lambda$close$1$io_sentry_android_core_AppLifecycleIntegration/* $FF was: lambda$close$1$io-sentry-android-core-AppLifecycleIntegration*/() {
      this.removeObserver();
   }

   // $FF: synthetic method
   public void lambda$register$0$io_sentry_android_core_AppLifecycleIntegration/* $FF was: lambda$register$0$io-sentry-android-core-AppLifecycleIntegration*/(IHub var1) {
      this.addObserver(var1);
   }

   public void register(IHub var1, SentryOptions var2) {
      Objects.requireNonNull(var1, "Hub is required");
      SentryAndroidOptions var3;
      if (var2 instanceof SentryAndroidOptions) {
         var3 = (SentryAndroidOptions)var2;
      } else {
         var3 = null;
      }

      var3 = (SentryAndroidOptions)Objects.requireNonNull(var3, "SentryAndroidOptions is required");
      this.options = var3;
      var3.getLogger().log(SentryLevel.DEBUG, "enableSessionTracking enabled: %s", this.options.isEnableAutoSessionTracking());
      this.options.getLogger().log(SentryLevel.DEBUG, "enableAppLifecycleBreadcrumbs enabled: %s", this.options.isEnableAppLifecycleBreadcrumbs());
      if (this.options.isEnableAutoSessionTracking() || this.options.isEnableAppLifecycleBreadcrumbs()) {
         try {
            Class.forName("androidx.lifecycle.DefaultLifecycleObserver");
            Class.forName("androidx.lifecycle.ProcessLifecycleOwner");
            if (MainThreadChecker.isMainThread()) {
               this.addObserver(var1);
            } else {
               MainLooperHandler var7 = this.handler;
               AppLifecycleIntegration$$ExternalSyntheticLambda1 var4 = new AppLifecycleIntegration$$ExternalSyntheticLambda1(this, var1);
               var7.post(var4);
            }
         } catch (ClassNotFoundException var5) {
            var2.getLogger().log(SentryLevel.INFO, "androidx.lifecycle is not available, AppLifecycleIntegration won't be installed", (Throwable)var5);
         } catch (IllegalStateException var6) {
            var2.getLogger().log(SentryLevel.ERROR, "AppLifecycleIntegration could not be installed", (Throwable)var6);
         }
      }

   }
}
