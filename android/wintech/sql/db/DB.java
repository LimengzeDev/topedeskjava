package android.wintech.sql.db;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

public class DB {
   private DBHelper dbhelper;

   public DB(Context var1) {
      this.dbhelper = DBHelper.getInstance(var1);
   }

   protected void beginTransaction() {
      this.openW().beginTransaction();
   }

   protected void close(Cursor var1) {
      if (var1 != null) {
         var1.close();
      }

   }

   public void deleteTable() {
      DBHelper var1 = this.dbhelper;
      var1.deleteTable(var1.getWritableDB());
   }

   protected void endTransaction() {
      this.openW().endTransaction();
   }

   public int getCount(Cursor var1) {
      int var2;
      if (var1 != null) {
         var2 = var1.getCount();
      } else {
         var2 = 0;
      }

      return var2;
   }

   protected SQLiteDatabase openR() {
      return this.dbhelper.getReadableDB();
   }

   protected SQLiteDatabase openW() {
      return this.dbhelper.getWritableDB();
   }

   protected void setTransactionSuccessful() {
      this.openW().setTransactionSuccessful();
   }
}
