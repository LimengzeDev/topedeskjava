package androidx.sqlite.db.framework;

import android.database.sqlite.SQLiteProgram;
import androidx.sqlite.db.SupportSQLiteProgram;

class FrameworkSQLiteProgram implements SupportSQLiteProgram {
   private final SQLiteProgram mDelegate;

   FrameworkSQLiteProgram(SQLiteProgram var1) {
      this.mDelegate = var1;
   }

   public void bindBlob(int var1, byte[] var2) {
      this.mDelegate.bindBlob(var1, var2);
   }

   public void bindDouble(int var1, double var2) {
      this.mDelegate.bindDouble(var1, var2);
   }

   public void bindLong(int var1, long var2) {
      this.mDelegate.bindLong(var1, var2);
   }

   public void bindNull(int var1) {
      this.mDelegate.bindNull(var1);
   }

   public void bindString(int var1, String var2) {
      this.mDelegate.bindString(var1, var2);
   }

   public void clearBindings() {
      this.mDelegate.clearBindings();
   }

   public void close() {
      this.mDelegate.close();
   }
}
