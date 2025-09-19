package com.sensorsdata.analytics.android.sdk.data;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import org.json.JSONArray;

public class OldBDatabaseHelper extends SQLiteOpenHelper {
   OldBDatabaseHelper(Context var1, String var2) {
      super(var1, var2, (SQLiteDatabase.CursorFactory)null, 4);
   }

   JSONArray getAllEvents() {
      // $FF: Couldn't be decompiled
   }

   public void onCreate(SQLiteDatabase var1) {
   }

   public void onUpgrade(SQLiteDatabase var1, int var2, int var3) {
   }
}
