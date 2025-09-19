package com.sensorsdata.analytics.android.sdk.data;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.sensorsdata.analytics.android.sdk.SALog;
import com.sensorsdata.analytics.android.sdk.SensorsDataAPI;
import java.io.File;
import org.json.JSONObject;

abstract class DataOperation {
   String TAG = "EventDataOperation";
   ContentResolver contentResolver;
   private Context mContext;
   private final File mDatabaseFile;

   DataOperation(Context var1) {
      this.mContext = var1;
      this.contentResolver = var1.getContentResolver();
      this.mDatabaseFile = var1.getDatabasePath("sensorsdata");
   }

   private boolean belowMemThreshold() {
      boolean var3 = this.mDatabaseFile.exists();
      boolean var2 = false;
      boolean var1 = var2;
      if (var3) {
         var1 = var2;
         if (this.mDatabaseFile.length() >= this.getMaxCacheSize(this.mContext)) {
            var1 = true;
         }
      }

      return var1;
   }

   private long getMaxCacheSize(Context var1) {
      try {
         long var2 = SensorsDataAPI.sharedInstance(var1).getMaxCacheSize();
         return var2;
      } catch (Exception var4) {
         SALog.printStackTrace(var4);
         return 33554432L;
      }
   }

   void deleteData(Uri var1, String var2) {
      try {
         if ("DB_DELETE_ALL".equals(var2)) {
            this.contentResolver.delete(var1, (String)null, (String[])null);
         } else {
            this.contentResolver.delete(var1, "_id <= ?", new String[]{var2});
         }
      } catch (Exception var3) {
         SALog.printStackTrace(var3);
      }

   }

   int deleteDataLowMemory(Uri var1) {
      if (this.belowMemThreshold()) {
         SALog.i(this.TAG, "There is not enough space left on the device to store events, so will delete 100 oldest events");
         String[] var2 = this.queryData(var1, 100);
         if (var2 == null) {
            return -2;
         }

         this.deleteData(var1, var2[0]);
         if (this.queryDataCount(var1) <= 0) {
            return -2;
         }
      }

      return 0;
   }

   abstract int insertData(Uri var1, ContentValues var2);

   abstract int insertData(Uri var1, JSONObject var2);

   String parseData(String var1) {
      String var4 = var1;

      boolean var3;
      label100: {
         Exception var10000;
         label85: {
            boolean var10001;
            try {
               var3 = TextUtils.isEmpty(var1);
            } catch (Exception var12) {
               var10000 = var12;
               var10001 = false;
               break label85;
            }

            if (var3) {
               return "";
            }

            var4 = var1;

            int var2;
            try {
               var2 = var1.lastIndexOf("\t");
            } catch (Exception var11) {
               var10000 = var11;
               var10001 = false;
               break label85;
            }

            var4 = var1;
            if (var2 <= -1) {
               return var4;
            }

            var4 = var1;

            String var5;
            try {
               var5 = var1.substring(var2).replaceFirst("\t", "");
            } catch (Exception var10) {
               var10000 = var10;
               var10001 = false;
               break label85;
            }

            var4 = var1;

            try {
               var1 = var1.substring(0, var2);
            } catch (Exception var9) {
               var10000 = var9;
               var10001 = false;
               break label85;
            }

            var4 = var1;

            try {
               if (TextUtils.isEmpty(var1)) {
                  return "";
               }
            } catch (Exception var8) {
               var10000 = var8;
               var10001 = false;
               break label85;
            }

            var4 = var1;

            try {
               if (TextUtils.isEmpty(var5)) {
                  return "";
               }
            } catch (Exception var7) {
               var10000 = var7;
               var10001 = false;
               break label85;
            }

            var4 = var1;

            try {
               var3 = var5.equals(String.valueOf(var1.hashCode()));
               break label100;
            } catch (Exception var6) {
               var10000 = var6;
               var10001 = false;
            }
         }

         Exception var13 = var10000;
         SALog.printStackTrace(var13);
         return var4;
      }

      var4 = var1;
      if (!var3) {
         return "";
      } else {
         return var4;
      }
   }

   abstract String[] queryData(Uri var1, int var2);

   int queryDataCount(Uri var1) {
      return this.queryDataCount(var1, (String[])null, (String)null, (String[])null, (String)null);
   }

   int queryDataCount(Uri param1, String[] param2, String param3, String[] param4, String param5) {
      // $FF: Couldn't be decompiled
   }
}
