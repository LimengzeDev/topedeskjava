package android.wintech.sql.db;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class DBHelper {
   public static final String[] COLUMN_ARRAY = new String[]{"keyid", "keyvalue"};
   public static final String KEYID = "keyid";
   public static final String KEYVALUE = "keyvalue";
   public static final String TABLE_NAME_WINTECH_DATA = "wintech_data";
   private static DBHelper dbhelper = null;
   private DatabaseHelper databasehelper = null;

   public DBHelper(Context var1) {
      this.databasehelper = new DatabaseHelper(this, var1);
   }

   public static DBHelper getInstance(Context var0) {
      Class var1 = DBHelper.class;
      synchronized(var1){}

      DBHelper var5;
      try {
         if (dbhelper == null) {
            DBHelper var2 = new DBHelper(var0);
            dbhelper = var2;
         }

         var5 = dbhelper;
      } finally {
         ;
      }

      return var5;
   }

   public void closeDB() {
      this.databasehelper.close();
   }

   public void deleteTable(SQLiteDatabase var1) {
      var1.execSQL("delete from wintech_data");
   }

   public void dropTable(SQLiteDatabase var1) {
      var1.execSQL("drop table wintech_data");
   }

   public SQLiteDatabase getReadableDB() {
      return this.databasehelper.getReadableDatabase();
   }

   public SQLiteDatabase getWritableDB() {
      return this.databasehelper.getWritableDatabase();
   }

   private class DatabaseHelper extends SQLiteOpenHelper {
      private static final String DATABASE_NAME = "wintech.db";
      private static final int DB_VERSION = 1000;
      private static final String SQL_CREATE_TABLE_WINTECH_DATA = "CREATE TABLE IF NOT EXISTS wintech_data (id INTEGER PRIMARY KEY AUTOINCREMENT,keyid TEXT ,keyvalue TEXT );";
      final DBHelper this$0;

      public DatabaseHelper(DBHelper var1, Context var2) {
         this(var1, var2, "wintech.db", (SQLiteDatabase.CursorFactory)null, 1000);
      }

      public DatabaseHelper(DBHelper var1, Context var2, String var3, SQLiteDatabase.CursorFactory var4, int var5) {
         super(var2, var3, var4, var5);
         this.this$0 = var1;
      }

      public void onCreate(SQLiteDatabase var1) {
         var1.execSQL("CREATE TABLE IF NOT EXISTS wintech_data (id INTEGER PRIMARY KEY AUTOINCREMENT,keyid TEXT ,keyvalue TEXT );");
      }

      public void onUpgrade(SQLiteDatabase var1, int var2, int var3) {
      }
   }
}
