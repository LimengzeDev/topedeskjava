package com.liulishuo.filedownloader.database;

import android.content.ContentValues;
import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.os.Build.VERSION;

public class SqliteDatabaseOpenHelper extends SQLiteOpenHelper {
   private static final String DATABASE_NAME = "filedownloader.db";
   private static final int DATABASE_VERSION = 4;

   public SqliteDatabaseOpenHelper(Context var1) {
      super(var1, "filedownloader.db", (SQLiteDatabase.CursorFactory)null, 4);
   }

   public void onCreate(SQLiteDatabase var1) {
      var1.execSQL("CREATE TABLE IF NOT EXISTS filedownloader( _id INTEGER PRIMARY KEY, url VARCHAR, path VARCHAR, status TINYINT(7), sofar INTEGER, total INTEGER, errMsg VARCHAR, etag VARCHAR, pathAsDirectory TINYINT(1) DEFAULT 0, filename VARCHAR, connectionCount INTEGER DEFAULT 1)");
      var1.execSQL("CREATE TABLE IF NOT EXISTS filedownloaderConnection( id INTEGER, connectionIndex INTEGER, startOffset INTEGER, currentOffset INTEGER, endOffset INTEGER, PRIMARY KEY ( id, connectionIndex ))");
   }

   public void onDowngrade(SQLiteDatabase var1, int var2, int var3) {
      var1.delete("filedownloader", (String)null, (String[])null);
      var1.delete("filedownloaderConnection", (String)null, (String[])null);
   }

   public void onOpen(SQLiteDatabase var1) {
      super.onOpen(var1);
      if (VERSION.SDK_INT >= 16) {
         this.setWriteAheadLoggingEnabled(true);
      } else if (VERSION.SDK_INT >= 11) {
         var1.enableWriteAheadLogging();
      }

   }

   public void onUpgrade(SQLiteDatabase var1, int var2, int var3) {
      if (var2 < 2) {
         var1.execSQL("ALTER TABLE filedownloader ADD COLUMN pathAsDirectory TINYINT(1) DEFAULT 0");
         var1.execSQL("ALTER TABLE filedownloader ADD COLUMN filename VARCHAR");
      }

      if (var2 < 3) {
         var1.execSQL("ALTER TABLE filedownloader ADD COLUMN connectionCount INTEGER DEFAULT 1");
         var1.execSQL("CREATE TABLE IF NOT EXISTS filedownloaderConnection( id INTEGER, connectionIndex INTEGER, startOffset INTEGER, currentOffset INTEGER, endOffset INTEGER, PRIMARY KEY ( id, connectionIndex ))");
      }

      if (var2 < 4) {
         ContentValues var4 = new ContentValues();
         var4.put("endOffset", -1);
         var1.update("filedownloaderConnection", var4, "endOffset = ? AND startOffset > ?", new String[]{"0", "0"});
      }

   }
}
