package com.bumptech.glide.integration.sqljournaldiskcache;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

final class DiskCacheDbHelper extends SQLiteOpenHelper {
   private static final String DATABASE_NAME = "disk_cache";
   private static final int DATABASE_VERSION = 2;

   private DiskCacheDbHelper(Context var1, boolean var2) {
      this(var1, var2, 2);
   }

   DiskCacheDbHelper(Context var1, boolean var2, int var3) {
      String var4;
      if (var2) {
         var4 = null;
      } else {
         var4 = "disk_cache";
      }

      super(var1, var4, (SQLiteDatabase.CursorFactory)null, var3);
      this.setWriteAheadLoggingEnabled(true);
   }

   static DiskCacheDbHelper forProd(Context var0) {
      return new DiskCacheDbHelper(var0, false);
   }

   static DiskCacheDbHelper forTesting(Context var0) {
      return new DiskCacheDbHelper(var0, true);
   }

   public void onCreate(SQLiteDatabase var1) {
      var1.execSQL(JournalTable.getSqlCreateStatement());
      var1.execSQL(JournalTable.getIndexString());
      var1.execSQL(SizeTable.getSqlCreateStatement());
   }

   public void onOpen(SQLiteDatabase var1) {
      var1.execSQL("PRAGMA legacy_alter_table=ON");
      var1.setForeignKeyConstraintsEnabled(false);

      try {
         super.onOpen(var1);
      } finally {
         var1.setForeignKeyConstraintsEnabled(true);
      }

   }

   public void onUpgrade(SQLiteDatabase var1, int var2, int var3) {
      if (var2 < 2) {
         var1.execSQL("DROP TABLE IF EXISTS journal");
         var1.execSQL("DROP TABLE IF EXISTS size");
         var1.execSQL("CREATE TABLE journal(key STRING PRIMARY KEY, last_modified_time INTEGER NOT NULL, pending_delete INTEGER NOT NULL DEFAULT 0, size INTEGER NOT NULL)");
         var1.execSQL("CREATE INDEX journal_timestamp_key_idx ON journal (last_modified_time, key)");
         var1.execSQL("CREATE TABLE size(id INTEGER PRIMARY KEY, size INTEGER NOT NULL DEFAULT 0)");
      }

   }
}
