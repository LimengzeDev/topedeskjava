package me.jessyan.autosize;

import android.app.Application;
import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import me.jessyan.autosize.utils.AutoSizeUtils;

public class InitProvider extends ContentProvider {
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
      Context var2 = this.getContext().getApplicationContext();
      Object var1 = var2;
      if (var2 == null) {
         var1 = AutoSizeUtils.getApplicationByReflect();
      }

      AutoSizeConfig.getInstance().setLog(true).init((Application)var1).setUseDeviceSize(false);
      return true;
   }

   public Cursor query(Uri var1, String[] var2, String var3, String[] var4, String var5) {
      return null;
   }

   public int update(Uri var1, ContentValues var2, String var3, String[] var4) {
      return 0;
   }
}
