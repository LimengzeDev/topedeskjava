package com.sensorsdata.analytics.android.sdk.data;

import android.net.Uri;

public class DbParams {
   static final String DATABASE_NAME = "sensorsdata";
   static final int DATABASE_VERSION = 5;
   static final String DB_DELETE_ALL = "DB_DELETE_ALL";
   public static final int DB_OUT_OF_MEMORY_ERROR = -2;
   static final int DB_UPDATE_ERROR = -1;
   public static final String GZIP_DATA_ENCRYPT = "9";
   public static final String GZIP_DATA_EVENT = "1";
   public static final String KEY_CHANNEL_EVENT_NAME = "event_name";
   public static final String KEY_CHANNEL_RESULT = "result";
   static final String KEY_CREATED_AT = "created_at";
   static final String KEY_DATA = "data";
   static final String TABLE_ACTIVITY_START_COUNT = "activity_started_count";
   static final String TABLE_APP_END_DATA = "app_end_data";
   static final String TABLE_APP_END_TIME = "app_end_time";
   static final String TABLE_APP_START_TIME = "app_start_time";
   public static final String TABLE_CHANNEL_PERSISTENT = "t_channel";
   static final String TABLE_DATA_COLLECT = "data_collect";
   public static final String TABLE_EVENTS = "events";
   public static final String TABLE_FIRST_PROCESS_START = "first_process_start";
   static final String TABLE_LOGIN_ID = "events_login_id";
   static final String TABLE_SESSION_INTERVAL_TIME = "session_interval_time";
   public static final String TABLE_SUB_PROCESS_FLUSH_DATA = "sub_process_flush_data";
   static final String VALUE = "value";
   private static DbParams instance;
   private final Uri mActivityStartCountUri;
   private final Uri mAppEndDataUri;
   private final Uri mAppEndUri;
   private final Uri mAppStartTimeUri;
   private final Uri mChannelPersistentUri;
   private final Uri mDataCollectUri;
   private final Uri mFirstProcessUri;
   private final Uri mLoginIdUri;
   private final Uri mSessionTimeUri;
   private final Uri mSubProcessUri;
   private final Uri mUri;

   private DbParams(String var1) {
      StringBuilder var2 = new StringBuilder();
      var2.append("content://");
      var2.append(var1);
      var2.append(".SensorsDataContentProvider/");
      var2.append("events");
      this.mUri = Uri.parse(var2.toString());
      var2 = new StringBuilder();
      var2.append("content://");
      var2.append(var1);
      var2.append(".SensorsDataContentProvider/");
      var2.append("activity_started_count");
      this.mActivityStartCountUri = Uri.parse(var2.toString());
      var2 = new StringBuilder();
      var2.append("content://");
      var2.append(var1);
      var2.append(".SensorsDataContentProvider/");
      var2.append("app_start_time");
      this.mAppStartTimeUri = Uri.parse(var2.toString());
      var2 = new StringBuilder();
      var2.append("content://");
      var2.append(var1);
      var2.append(".SensorsDataContentProvider/");
      var2.append("app_end_data");
      this.mAppEndDataUri = Uri.parse(var2.toString());
      var2 = new StringBuilder();
      var2.append("content://");
      var2.append(var1);
      var2.append(".SensorsDataContentProvider/");
      var2.append("app_end_time");
      this.mAppEndUri = Uri.parse(var2.toString());
      var2 = new StringBuilder();
      var2.append("content://");
      var2.append(var1);
      var2.append(".SensorsDataContentProvider/");
      var2.append("session_interval_time");
      this.mSessionTimeUri = Uri.parse(var2.toString());
      var2 = new StringBuilder();
      var2.append("content://");
      var2.append(var1);
      var2.append(".SensorsDataContentProvider/");
      var2.append("events_login_id");
      this.mLoginIdUri = Uri.parse(var2.toString());
      var2 = new StringBuilder();
      var2.append("content://");
      var2.append(var1);
      var2.append(".SensorsDataContentProvider/");
      var2.append("t_channel");
      this.mChannelPersistentUri = Uri.parse(var2.toString());
      var2 = new StringBuilder();
      var2.append("content://");
      var2.append(var1);
      var2.append(".SensorsDataContentProvider/");
      var2.append("sub_process_flush_data");
      this.mSubProcessUri = Uri.parse(var2.toString());
      var2 = new StringBuilder();
      var2.append("content://");
      var2.append(var1);
      var2.append(".SensorsDataContentProvider/");
      var2.append("first_process_start");
      this.mFirstProcessUri = Uri.parse(var2.toString());
      var2 = new StringBuilder();
      var2.append("content://");
      var2.append(var1);
      var2.append(".SensorsDataContentProvider/");
      var2.append("data_collect");
      this.mDataCollectUri = Uri.parse(var2.toString());
   }

   public static DbParams getInstance() {
      DbParams var0 = instance;
      if (var0 != null) {
         return var0;
      } else {
         throw new IllegalStateException("The static method getInstance(String packageName) should be called before calling getInstance()");
      }
   }

   public static DbParams getInstance(String var0) {
      if (instance == null) {
         instance = new DbParams(var0);
      }

      return instance;
   }

   public Uri getActivityStartCountUri() {
      return this.mActivityStartCountUri;
   }

   Uri getAppEndDataUri() {
      return this.mAppEndDataUri;
   }

   Uri getAppPausedUri() {
      return this.mAppEndUri;
   }

   Uri getAppStartTimeUri() {
      return this.mAppStartTimeUri;
   }

   public Uri getChannelPersistentUri() {
      return this.mChannelPersistentUri;
   }

   public Uri getDataCollectUri() {
      return this.mDataCollectUri;
   }

   Uri getEventUri() {
      return this.mUri;
   }

   public Uri getFirstProcessUri() {
      return this.mFirstProcessUri;
   }

   Uri getLoginIdUri() {
      return this.mLoginIdUri;
   }

   public Uri getSessionTimeUri() {
      return this.mSessionTimeUri;
   }

   Uri getSubProcessUri() {
      return this.mSubProcessUri;
   }
}
