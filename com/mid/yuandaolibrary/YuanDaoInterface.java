package com.mid.yuandaolibrary;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.net.Uri;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class YuanDaoInterface {
   static final boolean $assertionsDisabled = false;
   public static final String CUSTOM_ACTION = "mid.action.custom.addurl";
   private static final String URL_URI = "content://com.android.provider.whitelist.WhitelistProvider/url";
   private final String SILIENT_INSTALL = "com.roco.silientinstall";
   private final String SILIENT_UNINSTALL = "com.roco.silientuninstall";
   private ContentResolver cr;
   private Context mContext;

   public YuanDaoInterface(Context var1) {
      this.mContext = var1;
      this.cr = var1.getContentResolver();
   }

   public boolean addURLWhiteList(String[] var1) {
      Uri var5 = Uri.parse("content://com.android.provider.whitelist.WhitelistProvider/url");
      ContentValues var4 = new ContentValues();
      int var2 = 0;

      boolean var3;
      for(var3 = true; var2 < var1.length; ++var2) {
         var4.put("url", var1[var2]);
         if (this.cr.insert(var5, var4) == null) {
            var3 = false;
         }
      }

      if (var3) {
         Intent var6 = new Intent("mid.action.custom.addurl");
         this.mContext.sendBroadcast(var6);
         return true;
      } else {
         return false;
      }
   }

   public int delURLWhiteList(String[] var1) {
      Uri var4 = Uri.parse("content://com.android.provider.whitelist.WhitelistProvider/url");
      int var3 = -1;

      for(int var2 = 0; var2 < var1.length; ++var2) {
         var3 = this.cr.delete(var4, "url=?", new String[]{var1[var2]});
      }

      if (var3 > 0) {
         Intent var5 = new Intent("mid.action.custom.addurl");
         this.mContext.sendBroadcast(var5);
         return 0;
      } else {
         return 1;
      }
   }

   public List<String> getURLWhiteList() {
      ArrayList var1 = new ArrayList();
      Uri var2 = Uri.parse("content://com.android.provider.whitelist.WhitelistProvider/url");
      Cursor var3 = this.cr.query(var2, new String[]{"url"}, (String)null, (String[])null, (String)null);
      if (var3.getCount() > 0) {
         while(var3.moveToNext()) {
            var1.add(var3.getString(var3.getColumnIndex("url")));
         }
      }

      var3.close();
      return var1;
   }

   public void lockScreen() throws RuntimeException {
      Intent var1 = new Intent("mid.lockscreen.action");
      this.mContext.sendBroadcast(var1);
   }

   public void setDate(Date var1) throws RuntimeException {
      int var2 = var1.getHours();
      int var5 = var1.getMinutes();
      int var3 = var1.getYear();
      int var4 = var1.getMonth();
      int var6 = var1.getDate();
      Intent var7 = new Intent("com.mid.settings.updateTimeWay.setDate.action");
      var7.putExtra("actionType", "setDate");
      var7.putExtra("date", new int[]{var2, var5, var3, var4, var6});
      this.mContext.sendBroadcast(var7);
   }

   public void setUpDateTimeWay(int var1) throws RuntimeException {
      Intent var2 = new Intent("com.mid.settings.updateTimeWay.setDate.action");
      var2.putExtra("updatetimeway", var1);
      var2.putExtra("actionType", "setUpDateTimeWay");
      this.mContext.sendBroadcast(var2);
   }

   public void unlockScreen() throws RuntimeException {
      Intent var1 = new Intent("mid.unlockscreen.action");
      this.mContext.sendBroadcast(var1);
   }

   public void writeSimulateColorSpace(Object var1) {
      int var2 = Integer.parseInt(var1.toString());
      Intent var3 = new Intent("display.daltonizer.action.enabled");
      var3.putExtra("colorMode", var2);
      this.mContext.sendBroadcast(var3);
   }
}
