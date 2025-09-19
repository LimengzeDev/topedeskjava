package com.alibaba.sdk.android.oss.common;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class OSSSQLiteHelper extends SQLiteOpenHelper {
   private static final String CREATE_TABLE_PART_INFO = "create table if not exists part_info(id INTEGER primary key,upload_id VARCHAR(255),num INTEGER,crc64 INTEGER,size INTEGER,etag VARCHAR(255))";
   public static final String TABLE_NAME_PART_INFO = "part_info";

   public OSSSQLiteHelper(Context var1) {
      this(var1, "oss_android_sdk.db", (SQLiteDatabase.CursorFactory)null, 1);
   }

   public OSSSQLiteHelper(Context var1, String var2, SQLiteDatabase.CursorFactory var3, int var4) {
      super(var1, var2, var3, var4);
   }

   public void onCreate(SQLiteDatabase var1) {
      var1.execSQL("create table if not exists part_info(id INTEGER primary key,upload_id VARCHAR(255),num INTEGER,crc64 INTEGER,size INTEGER,etag VARCHAR(255))");
   }

   public void onUpgrade(SQLiteDatabase var1, int var2, int var3) {
   }
}
