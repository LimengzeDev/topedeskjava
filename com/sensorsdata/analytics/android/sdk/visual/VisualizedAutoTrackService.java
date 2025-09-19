package com.sensorsdata.analytics.android.sdk.visual;

import android.app.Activity;
import android.os.Bundle;
import android.os.Build.VERSION;
import com.sensorsdata.analytics.android.sdk.SALog;

public class VisualizedAutoTrackService {
   private static VisualizedAutoTrackService instance;
   private static VisualizedAutoTrackViewCrawler mVTrack;

   private VisualizedAutoTrackService() {
   }

   public static VisualizedAutoTrackService getInstance() {
      if (instance == null) {
         instance = new VisualizedAutoTrackService();
      }

      return instance;
   }

   public boolean isServiceRunning() {
      VisualizedAutoTrackViewCrawler var1 = mVTrack;
      return var1 != null ? var1.isServiceRunning() : false;
   }

   public void resume() {
      // $FF: Couldn't be decompiled
   }

   public void start(Activity var1, String var2, String var3) {
      Exception var10000;
      label47: {
         String var4;
         Bundle var5;
         boolean var10001;
         try {
            var4 = var1.getApplicationContext().getPackageName();
            var5 = var1.getApplicationContext().getPackageManager().getApplicationInfo(var4, 128).metaData;
         } catch (Exception var10) {
            var10000 = var10;
            var10001 = false;
            break label47;
         }

         Bundle var12 = var5;
         if (var5 == null) {
            try {
               var12 = new Bundle();
            } catch (Exception var9) {
               var10000 = var9;
               var10001 = false;
               break label47;
            }
         }

         String var13;
         try {
            if (VERSION.SDK_INT < 16) {
               return;
            }

            var13 = var12.getString("com.sensorsdata.analytics.android.ResourcePackageName");
         } catch (Exception var8) {
            var10000 = var8;
            var10001 = false;
            break label47;
         }

         var4 = var13;
         if (var13 == null) {
            try {
               var4 = var1.getPackageName();
            } catch (Exception var7) {
               var10000 = var7;
               var10001 = false;
               break label47;
            }
         }

         try {
            VisualizedAutoTrackViewCrawler var14 = new VisualizedAutoTrackViewCrawler(var1, var4, var2, var3);
            mVTrack = var14;
            var14.startUpdates();
            return;
         } catch (Exception var6) {
            var10000 = var6;
            var10001 = false;
         }
      }

      Exception var11 = var10000;
      SALog.printStackTrace(var11);
   }

   public void stop() {
      // $FF: Couldn't be decompiled
   }
}
