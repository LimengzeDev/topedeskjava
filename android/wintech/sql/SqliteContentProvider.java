package android.wintech.sql;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.database.ContentObserver;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.net.Uri;
import android.wintech.sql.db.DBHelper;

public class SqliteContentProvider extends ContentProvider {
   private static final String TAG = "SqliteContentProvider";
   private DBHelper dbHelper;

   protected void beginTransaction() {
      this.openW().beginTransaction();
   }

   protected void close(Cursor var1) {
      if (var1 != null) {
         var1.close();
      }

   }

   public int delete(Uri var1, String var2, String[] var3) {
      return this.dbHelper.getReadableDB().delete("wintech_data", var2, var3);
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

   public String getType(Uri var1) {
      return null;
   }

   public Uri insert(Uri var1, ContentValues var2) {
      long var3 = this.dbHelper.getWritableDB().replace("wintech_data", (String)null, var2);
      this.getContext().getContentResolver().notifyChange(var1, (ContentObserver)null);
      StringBuilder var5 = new StringBuilder();
      var5.append("");
      var5.append(var3);
      return Uri.parse(var5.toString());
   }

   public boolean onCreate() {
      this.dbHelper = DBHelper.getInstance(this.getContext());
      return true;
   }

   protected SQLiteDatabase openR() {
      return this.dbHelper.getReadableDB();
   }

   protected SQLiteDatabase openW() {
      return this.dbHelper.getWritableDB();
   }

   public Cursor query(Uri var1, String[] var2, String var3, String[] var4, String var5) {
      return this.dbHelper.getReadableDB().query("wintech_data", var2, var3, var4, (String)null, (String)null, var5);
   }

   protected void setTransactionSuccessful() {
      this.openW().setTransactionSuccessful();
   }

   public int update(Uri var1, ContentValues var2, String var3, String[] var4) {
      return this.dbHelper.getReadableDB().update("wintech_data", var2, var3, var4);
   }
}
