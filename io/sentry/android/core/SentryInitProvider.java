package io.sentry.android.core;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.Context;
import android.content.pm.ProviderInfo;
import android.database.Cursor;
import android.net.Uri;
import io.sentry.ILogger;
import io.sentry.Sentry;
import io.sentry.SentryLevel;

public final class SentryInitProvider extends ContentProvider {
   public void attachInfo(Context var1, ProviderInfo var2) {
      if (!SentryInitProvider.class.getName().equals(var2.authority)) {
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

   public boolean onCreate() {
      AndroidLogger var1 = new AndroidLogger();
      Context var2 = this.getContext();
      if (var2 == null) {
         var1.log(SentryLevel.FATAL, "App. Context from ContentProvider is null");
         return false;
      } else {
         if (ManifestMetadataReader.isAutoInit(var2, var1)) {
            SentryAndroid.init(var2, (ILogger)var1);
         }

         return true;
      }
   }

   public Cursor query(Uri var1, String[] var2, String var3, String[] var4, String var5) {
      return null;
   }

   public void shutdown() {
      Sentry.close();
   }

   public int update(Uri var1, ContentValues var2, String var3, String[] var4) {
      return 0;
   }
}
