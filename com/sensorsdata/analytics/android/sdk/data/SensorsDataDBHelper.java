package com.sensorsdata.analytics.android.sdk.data;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import com.sensorsdata.analytics.android.sdk.SALog;

class SensorsDataDBHelper extends SQLiteOpenHelper {
   private static final String CHANNEL_EVENT_PERSISTENT_TABLE = String.format("CREATE TABLE %s (%s TEXT PRIMARY KEY, %s INTEGER)", "t_channel", "event_name", "result");
   private static final String CREATE_EVENTS_TABLE = String.format("CREATE TABLE %s (_id INTEGER PRIMARY KEY AUTOINCREMENT, %s TEXT NOT NULL, %s INTEGER NOT NULL);", "events", "data", "created_at");
   private static final String EVENTS_TIME_INDEX = String.format("CREATE INDEX IF NOT EXISTS time_idx ON %s (%s);", "events", "created_at");
   private static final String TAG = "SA.SQLiteOpenHelper";

   SensorsDataDBHelper(Context var1) {
      super(var1, "sensorsdata", (SQLiteDatabase.CursorFactory)null, 5);
   }

   public void onCreate(SQLiteDatabase var1) {
      SALog.i("SA.SQLiteOpenHelper", "Creating a new Sensors Analytics DB");
      var1.execSQL(CREATE_EVENTS_TABLE);
      var1.execSQL(EVENTS_TIME_INDEX);
      var1.execSQL(CHANNEL_EVENT_PERSISTENT_TABLE);
   }

   public void onUpgrade(SQLiteDatabase var1, int var2, int var3) {
      SALog.i("SA.SQLiteOpenHelper", "Upgrading app, replacing Sensors Analytics DB");
      var1.execSQL(String.format("DROP TABLE IF EXISTS %s", "events"));
      var1.execSQL(CREATE_EVENTS_TABLE);
      var1.execSQL(EVENTS_TIME_INDEX);
      var1.execSQL(CHANNEL_EVENT_PERSISTENT_TABLE);
   }
}
