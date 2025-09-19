package com.noober.background;

import android.app.Application;
import android.content.ContentProvider;
import android.content.ContentValues;
import android.database.Cursor;
import android.net.Uri;

public class BackgroundContentProvider extends ContentProvider {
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
      if (this.getContext() != null && this.getContext() instanceof Application && BLAutoInjectController.isEnableAutoInject()) {
         BackgroundLibrary.inject(this.getContext());
         ((Application)this.getContext()).registerActivityLifecycleCallbacks(new BLActivityLifecycleRegister());
      }

      return true;
   }

   public Cursor query(Uri var1, String[] var2, String var3, String[] var4, String var5) {
      return null;
   }

   public int update(Uri var1, ContentValues var2, String var3, String[] var4) {
      return 0;
   }
}
