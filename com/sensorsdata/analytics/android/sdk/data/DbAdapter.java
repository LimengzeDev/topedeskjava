package com.sensorsdata.analytics.android.sdk.data;

import android.content.ContentValues;
import android.content.Context;
import android.net.Uri;
import com.sensorsdata.analytics.android.sdk.SALog;
import com.sensorsdata.analytics.android.sdk.encrypt.SensorsDataEncrypt;
import org.json.JSONException;
import org.json.JSONObject;

public class DbAdapter {
   private static DbAdapter instance;
   private final DbParams mDbParams;
   private DataOperation mPersistentOperation;
   private DataOperation mTrackEventOperation;

   private DbAdapter(Context var1, String var2, SensorsDataEncrypt var3) {
      this.mDbParams = DbParams.getInstance(var2);
      if (var3 != null) {
         this.mTrackEventOperation = new EncryptDataOperation(var1.getApplicationContext(), var3);
      } else {
         this.mTrackEventOperation = new EventDataOperation(var1.getApplicationContext());
      }

      this.mPersistentOperation = new PersistentDataOperation(var1.getApplicationContext());
   }

   public static DbAdapter getInstance() {
      DbAdapter var0 = instance;
      if (var0 != null) {
         return var0;
      } else {
         throw new IllegalStateException("The static method getInstance(Context context, String packageName) should be called before calling getInstance()");
      }
   }

   public static DbAdapter getInstance(Context var0, String var1, SensorsDataEncrypt var2) {
      if (instance == null) {
         instance = new DbAdapter(var0, var1, var2);
      }

      return instance;
   }

   public void addChannelEvent(String var1) {
      ContentValues var2 = new ContentValues();
      var2.put("event_name", var1);
      var2.put("result", true);
      this.mTrackEventOperation.insertData(this.mDbParams.getChannelPersistentUri(), var2);
   }

   public int addJSON(JSONObject var1) {
      int var3 = this.mTrackEventOperation.insertData(this.mDbParams.getEventUri(), var1);
      int var2 = var3;
      if (var3 == 0) {
         var2 = this.mTrackEventOperation.queryDataCount(this.mDbParams.getEventUri());
      }

      return var2;
   }

   public int cleanupEvents(String var1) {
      this.mTrackEventOperation.deleteData(this.mDbParams.getEventUri(), var1);
      return this.mTrackEventOperation.queryDataCount(this.mDbParams.getEventUri());
   }

   public void commitActivityCount(int var1) {
      try {
         DataOperation var2 = this.mPersistentOperation;
         Uri var3 = this.mDbParams.getActivityStartCountUri();
         JSONObject var4 = new JSONObject();
         var2.insertData(var3, var4.put("value", var1));
      } catch (JSONException var5) {
         SALog.printStackTrace(var5);
      }

   }

   public void commitAppEndData(String var1) {
      try {
         DataOperation var3 = this.mPersistentOperation;
         Uri var2 = this.mDbParams.getAppEndDataUri();
         JSONObject var4 = new JSONObject();
         var3.insertData(var2, var4.put("value", var1));
      } catch (JSONException var5) {
         SALog.printStackTrace(var5);
      }

   }

   public void commitAppEndTime(long var1) {
      try {
         DataOperation var5 = this.mPersistentOperation;
         Uri var3 = this.mDbParams.getAppPausedUri();
         JSONObject var4 = new JSONObject();
         var5.insertData(var3, var4.put("value", var1));
      } catch (JSONException var6) {
         SALog.printStackTrace(var6);
      }

   }

   public void commitAppStartTime(long var1) {
      try {
         DataOperation var4 = this.mPersistentOperation;
         Uri var3 = this.mDbParams.getAppStartTimeUri();
         JSONObject var5 = new JSONObject();
         var4.insertData(var3, var5.put("value", var1));
      } catch (JSONException var6) {
         SALog.printStackTrace(var6);
      }

   }

   public void commitFirstProcessState(boolean var1) {
      try {
         DataOperation var3 = this.mPersistentOperation;
         Uri var2 = this.mDbParams.getFirstProcessUri();
         JSONObject var4 = new JSONObject();
         var3.insertData(var2, var4.put("value", var1));
      } catch (JSONException var5) {
         SALog.printStackTrace(var5);
      }

   }

   public void commitLoginId(String var1) {
      try {
         DataOperation var2 = this.mPersistentOperation;
         Uri var3 = this.mDbParams.getLoginIdUri();
         JSONObject var4 = new JSONObject();
         var2.insertData(var3, var4.put("value", var1));
      } catch (JSONException var5) {
         SALog.printStackTrace(var5);
      }

   }

   public void commitSessionIntervalTime(int var1) {
      try {
         DataOperation var3 = this.mPersistentOperation;
         Uri var4 = this.mDbParams.getSessionTimeUri();
         JSONObject var2 = new JSONObject();
         var3.insertData(var4, var2.put("value", var1));
      } catch (JSONException var5) {
         SALog.printStackTrace(var5);
      }

   }

   public void commitSubProcessFlushState(boolean var1) {
      try {
         DataOperation var2 = this.mPersistentOperation;
         Uri var3 = this.mDbParams.getSubProcessUri();
         JSONObject var4 = new JSONObject();
         var2.insertData(var3, var4.put("value", var1));
      } catch (JSONException var5) {
         SALog.printStackTrace(var5);
      }

   }

   public void deleteAllEvents() {
      this.mTrackEventOperation.deleteData(this.mDbParams.getEventUri(), "DB_DELETE_ALL");
   }

   public String[] generateDataString(String var1, int var2) {
      return this.mTrackEventOperation.queryData(this.mDbParams.getEventUri(), var2);
   }

   public int getActivityCount() {
      String[] var1 = this.mPersistentOperation.queryData(this.mDbParams.getActivityStartCountUri(), 1);
      return var1 != null && var1.length > 0 ? Integer.parseInt(var1[0]) : 0;
   }

   public String getAppEndData() {
      String[] var1 = this.mPersistentOperation.queryData(this.mDbParams.getAppEndDataUri(), 1);
      return var1 != null && var1.length > 0 ? var1[0] : "";
   }

   public long getAppEndTime() {
      // $FF: Couldn't be decompiled
   }

   public long getAppStartTime() {
      // $FF: Couldn't be decompiled
   }

   public String getLoginId() {
      String[] var1 = this.mPersistentOperation.queryData(this.mDbParams.getLoginIdUri(), 1);
      return var1 != null && var1.length > 0 ? var1[0] : "";
   }

   public int getSessionIntervalTime() {
      // $FF: Couldn't be decompiled
   }

   public boolean isFirstChannelEvent(String var1) {
      DataOperation var3 = this.mTrackEventOperation;
      Uri var4 = this.mDbParams.getChannelPersistentUri();
      boolean var2 = true;
      if (var3.queryDataCount(var4, (String[])null, "event_name = ? ", new String[]{var1}, (String)null) > 0) {
         var2 = false;
      }

      return var2;
   }

   public boolean isFirstProcess() {
      boolean var2 = true;

      int var1;
      label44: {
         Exception var10000;
         label38: {
            boolean var10001;
            String[] var3;
            try {
               var3 = this.mPersistentOperation.queryData(this.mDbParams.getFirstProcessUri(), 1);
            } catch (Exception var5) {
               var10000 = var5;
               var10001 = false;
               break label38;
            }

            if (var3 == null) {
               return true;
            }

            try {
               if (var3.length > 0) {
                  var1 = Integer.parseInt(var3[0]);
                  break label44;
               }

               return true;
            } catch (Exception var4) {
               var10000 = var4;
               var10001 = false;
            }
         }

         Exception var6 = var10000;
         SALog.printStackTrace(var6);
         return true;
      }

      if (var1 != 1) {
         var2 = false;
      }

      return var2;
   }

   public boolean isSubProcessFlushing() {
      boolean var2 = true;

      int var1;
      label44: {
         Exception var10000;
         label38: {
            boolean var10001;
            String[] var3;
            try {
               var3 = this.mPersistentOperation.queryData(this.mDbParams.getSubProcessUri(), 1);
            } catch (Exception var5) {
               var10000 = var5;
               var10001 = false;
               break label38;
            }

            if (var3 == null) {
               return true;
            }

            try {
               if (var3.length > 0) {
                  var1 = Integer.parseInt(var3[0]);
                  break label44;
               }

               return true;
            } catch (Exception var4) {
               var10000 = var4;
               var10001 = false;
            }
         }

         Exception var6 = var10000;
         SALog.printStackTrace(var6);
         return true;
      }

      if (var1 != 1) {
         var2 = false;
      }

      return var2;
   }
}
