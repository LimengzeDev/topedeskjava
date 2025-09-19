package io.sentry.android.core;

import io.sentry.SentryOptions;
import io.sentry.protocol.SdkVersion;

public final class SentryAndroidOptions extends SentryOptions {
   private boolean anrEnabled = true;
   private boolean anrReportInDebug = false;
   private long anrTimeoutIntervalMillis = 5000L;
   private boolean attachScreenshot;
   private boolean collectAdditionalContext = true;
   private IDebugImagesLoader debugImagesLoader = NoOpDebugImagesLoader.getInstance();
   private boolean enableActivityLifecycleBreadcrumbs = true;
   private boolean enableActivityLifecycleTracingAutoFinish = true;
   private boolean enableAppComponentBreadcrumbs = true;
   private boolean enableAppLifecycleBreadcrumbs = true;
   private boolean enableAutoActivityLifecycleTracing = true;
   private boolean enableFramesTracking = true;
   private boolean enableSystemEventBreadcrumbs = true;
   private boolean enableUserInteractionBreadcrumbs = true;
   private boolean enableUserInteractionTracing = false;
   private int profilingTracesHz = 101;
   private final long startupCrashDurationThresholdMillis = 2000L;
   private long startupCrashFlushTimeoutMillis = 5000L;

   public SentryAndroidOptions() {
      this.setSentryClientName("sentry.java.android/6.6.0");
      this.setSdkVersion(this.createSdkVersion());
      this.setAttachServerName(false);
      this.setEnableScopeSync(true);
   }

   private SdkVersion createSdkVersion() {
      SdkVersion var1 = SdkVersion.updateSdkVersion(this.getSdkVersion(), "sentry.java.android", "6.6.0");
      var1.addPackage("maven:io.sentry:sentry-android-core", "6.6.0");
      return var1;
   }

   public void enableAllAutoBreadcrumbs(boolean var1) {
      this.enableActivityLifecycleBreadcrumbs = var1;
      this.enableAppComponentBreadcrumbs = var1;
      this.enableSystemEventBreadcrumbs = var1;
      this.enableAppLifecycleBreadcrumbs = var1;
      this.enableUserInteractionBreadcrumbs = var1;
   }

   public long getAnrTimeoutIntervalMillis() {
      return this.anrTimeoutIntervalMillis;
   }

   public IDebugImagesLoader getDebugImagesLoader() {
      return this.debugImagesLoader;
   }

   public int getProfilingTracesHz() {
      return this.profilingTracesHz;
   }

   @Deprecated
   public int getProfilingTracesIntervalMillis() {
      return 0;
   }

   public long getStartupCrashDurationThresholdMillis() {
      return 2000L;
   }

   long getStartupCrashFlushTimeoutMillis() {
      return this.startupCrashFlushTimeoutMillis;
   }

   public boolean isAnrEnabled() {
      return this.anrEnabled;
   }

   public boolean isAnrReportInDebug() {
      return this.anrReportInDebug;
   }

   public boolean isAttachScreenshot() {
      return this.attachScreenshot;
   }

   public boolean isCollectAdditionalContext() {
      return this.collectAdditionalContext;
   }

   public boolean isEnableActivityLifecycleBreadcrumbs() {
      return this.enableActivityLifecycleBreadcrumbs;
   }

   public boolean isEnableActivityLifecycleTracingAutoFinish() {
      return this.enableActivityLifecycleTracingAutoFinish;
   }

   public boolean isEnableAppComponentBreadcrumbs() {
      return this.enableAppComponentBreadcrumbs;
   }

   public boolean isEnableAppLifecycleBreadcrumbs() {
      return this.enableAppLifecycleBreadcrumbs;
   }

   public boolean isEnableAutoActivityLifecycleTracing() {
      return this.enableAutoActivityLifecycleTracing;
   }

   public boolean isEnableFramesTracking() {
      return this.enableFramesTracking;
   }

   public boolean isEnableSystemEventBreadcrumbs() {
      return this.enableSystemEventBreadcrumbs;
   }

   public boolean isEnableUserInteractionBreadcrumbs() {
      return this.enableUserInteractionBreadcrumbs;
   }

   public boolean isEnableUserInteractionTracing() {
      return this.enableUserInteractionTracing;
   }

   public void setAnrEnabled(boolean var1) {
      this.anrEnabled = var1;
   }

   public void setAnrReportInDebug(boolean var1) {
      this.anrReportInDebug = var1;
   }

   public void setAnrTimeoutIntervalMillis(long var1) {
      this.anrTimeoutIntervalMillis = var1;
   }

   public void setAttachScreenshot(boolean var1) {
      this.attachScreenshot = var1;
   }

   public void setCollectAdditionalContext(boolean var1) {
      this.collectAdditionalContext = var1;
   }

   public void setDebugImagesLoader(IDebugImagesLoader var1) {
      if (var1 == null) {
         var1 = NoOpDebugImagesLoader.getInstance();
      }

      this.debugImagesLoader = (IDebugImagesLoader)var1;
   }

   public void setEnableActivityLifecycleBreadcrumbs(boolean var1) {
      this.enableActivityLifecycleBreadcrumbs = var1;
   }

   public void setEnableActivityLifecycleTracingAutoFinish(boolean var1) {
      this.enableActivityLifecycleTracingAutoFinish = var1;
   }

   public void setEnableAppComponentBreadcrumbs(boolean var1) {
      this.enableAppComponentBreadcrumbs = var1;
   }

   public void setEnableAppLifecycleBreadcrumbs(boolean var1) {
      this.enableAppLifecycleBreadcrumbs = var1;
   }

   public void setEnableAutoActivityLifecycleTracing(boolean var1) {
      this.enableAutoActivityLifecycleTracing = var1;
   }

   public void setEnableFramesTracking(boolean var1) {
      this.enableFramesTracking = var1;
   }

   public void setEnableSystemEventBreadcrumbs(boolean var1) {
      this.enableSystemEventBreadcrumbs = var1;
   }

   public void setEnableUserInteractionBreadcrumbs(boolean var1) {
      this.enableUserInteractionBreadcrumbs = var1;
   }

   public void setEnableUserInteractionTracing(boolean var1) {
      this.enableUserInteractionTracing = var1;
   }

   public void setProfilingTracesHz(int var1) {
      this.profilingTracesHz = var1;
   }

   @Deprecated
   public void setProfilingTracesIntervalMillis(int var1) {
   }

   void setStartupCrashFlushTimeoutMillis(long var1) {
      this.startupCrashFlushTimeoutMillis = var1;
   }
}
