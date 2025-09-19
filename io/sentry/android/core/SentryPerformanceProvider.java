package io.sentry.android.core;

import android.app.Activity;
import android.app.Application;
import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.Context;
import android.content.pm.ProviderInfo;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import android.os.SystemClock;
import io.sentry.DateUtils;
import java.util.Date;

public final class SentryPerformanceProvider extends ContentProvider implements Application.ActivityLifecycleCallbacks {
   private static long appStartMillis = SystemClock.uptimeMillis();
   private static Date appStartTime = DateUtils.getCurrentDateTime();
   private Application application;
   private boolean firstActivityCreated = false;

   public SentryPerformanceProvider() {
      AppStartState.getInstance().setAppStartTime(appStartMillis, appStartTime);
   }

   static void setAppStartTime(long var0, Date var2) {
      appStartMillis = var0;
      appStartTime = var2;
   }

   public void attachInfo(Context var1, ProviderInfo var2) {
      if (!SentryPerformanceProvider.class.getName().equals(var2.authority)) {
         super.attachInfo(var1, var2);
      } else {
         throw new IllegalStateException("An applicationId is required to fulfill the manifest placeholder.");
      }
   }

   public int delete(Uri var1, String var2, String[] var3) {
      return 0;
   }

   public String getType(Uri var1) {
      return null;
   }

   public Uri insert(Uri var1, ContentValues var2) {
      return null;
   }

   public void onActivityCreated(Activity var1, Bundle var2) {
      if (!this.firstActivityCreated) {
         boolean var3;
         if (var2 == null) {
            var3 = true;
         } else {
            var3 = false;
         }

         AppStartState.getInstance().setColdStart(var3);
         Application var4 = this.application;
         if (var4 != null) {
            var4.unregisterActivityLifecycleCallbacks(this);
         }

         this.firstActivityCreated = true;
      }

   }

   public void onActivityDestroyed(Activity var1) {
   }

   public void onActivityPaused(Activity var1) {
   }

   public void onActivityResumed(Activity var1) {
   }

   public void onActivitySaveInstanceState(Activity var1, Bundle var2) {
   }

   public void onActivityStarted(Activity var1) {
   }

   public void onActivityStopped(Activity var1) {
   }

   public boolean onCreate() {
      Context var2 = this.getContext();
      if (var2 == null) {
         return false;
      } else {
         Context var1 = var2;
         if (var2.getApplicationContext() != null) {
            var1 = var2.getApplicationContext();
         }

         if (var1 instanceof Application) {
            Application var3 = (Application)var1;
            this.application = var3;
            var3.registerActivityLifecycleCallbacks(this);
         }

         return true;
      }
   }

   public Cursor query(Uri var1, String[] var2, String var3, String[] var4, String var5) {
      return null;
   }

   public int update(Uri var1, ContentValues var2, String var3, String[] var4) {
      return 0;
   }
}
