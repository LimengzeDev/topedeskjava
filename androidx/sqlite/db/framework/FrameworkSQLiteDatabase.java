package androidx.sqlite.db.framework;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteCursor;
import android.database.sqlite.SQLiteCursorDriver;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteQuery;
import android.database.sqlite.SQLiteTransactionListener;
import android.os.CancellationSignal;
import android.os.Build.VERSION;
import android.text.TextUtils;
import android.util.Pair;
import androidx.sqlite.db.SimpleSQLiteQuery;
import androidx.sqlite.db.SupportSQLiteCompat;
import androidx.sqlite.db.SupportSQLiteDatabase;
import androidx.sqlite.db.SupportSQLiteQuery;
import androidx.sqlite.db.SupportSQLiteStatement;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

class FrameworkSQLiteDatabase implements SupportSQLiteDatabase {
   private static final String[] CONFLICT_VALUES = new String[]{"", " OR ROLLBACK ", " OR ABORT ", " OR FAIL ", " OR IGNORE ", " OR REPLACE "};
   private static final String[] EMPTY_STRING_ARRAY = new String[0];
   private final SQLiteDatabase mDelegate;

   FrameworkSQLiteDatabase(SQLiteDatabase var1) {
      this.mDelegate = var1;
   }

   public void beginTransaction() {
      this.mDelegate.beginTransaction();
   }

   public void beginTransactionNonExclusive() {
      this.mDelegate.beginTransactionNonExclusive();
   }

   public void beginTransactionWithListener(SQLiteTransactionListener var1) {
      this.mDelegate.beginTransactionWithListener(var1);
   }

   public void beginTransactionWithListenerNonExclusive(SQLiteTransactionListener var1) {
      this.mDelegate.beginTransactionWithListenerNonExclusive(var1);
   }

   public void close() throws IOException {
      this.mDelegate.close();
   }

   public SupportSQLiteStatement compileStatement(String var1) {
      return new FrameworkSQLiteStatement(this.mDelegate.compileStatement(var1));
   }

   public int delete(String var1, String var2, Object[] var3) {
      StringBuilder var4 = new StringBuilder();
      var4.append("DELETE FROM ");
      var4.append(var1);
      if (TextUtils.isEmpty(var2)) {
         var1 = "";
      } else {
         StringBuilder var5 = new StringBuilder();
         var5.append(" WHERE ");
         var5.append(var2);
         var1 = var5.toString();
      }

      var4.append(var1);
      SupportSQLiteStatement var6 = this.compileStatement(var4.toString());
      SimpleSQLiteQuery.bind(var6, var3);
      return var6.executeUpdateDelete();
   }

   public void disableWriteAheadLogging() {
      SupportSQLiteCompat.Api16Impl.disableWriteAheadLogging(this.mDelegate);
   }

   public boolean enableWriteAheadLogging() {
      return this.mDelegate.enableWriteAheadLogging();
   }

   public void endTransaction() {
      this.mDelegate.endTransaction();
   }

   public void execPerConnectionSQL(String var1, Object[] var2) {
      if (VERSION.SDK_INT >= 30) {
         this.mDelegate.execPerConnectionSQL(var1, var2);
      } else {
         StringBuilder var3 = new StringBuilder();
         var3.append("execPerConnectionSQL is not supported on a SDK version lower than 30, current version is: ");
         var3.append(VERSION.SDK_INT);
         throw new UnsupportedOperationException(var3.toString());
      }
   }

   public void execSQL(String var1) throws SQLException {
      this.mDelegate.execSQL(var1);
   }

   public void execSQL(String var1, Object[] var2) throws SQLException {
      this.mDelegate.execSQL(var1, var2);
   }

   public List<Pair<String, String>> getAttachedDbs() {
      return this.mDelegate.getAttachedDbs();
   }

   public long getMaximumSize() {
      return this.mDelegate.getMaximumSize();
   }

   public long getPageSize() {
      return this.mDelegate.getPageSize();
   }

   public String getPath() {
      return this.mDelegate.getPath();
   }

   public int getVersion() {
      return this.mDelegate.getVersion();
   }

   public boolean inTransaction() {
      return this.mDelegate.inTransaction();
   }

   public long insert(String var1, int var2, ContentValues var3) throws SQLException {
      return this.mDelegate.insertWithOnConflict(var1, (String)null, var3, var2);
   }

   public boolean isDatabaseIntegrityOk() {
      return this.mDelegate.isDatabaseIntegrityOk();
   }

   public boolean isDbLockedByCurrentThread() {
      return this.mDelegate.isDbLockedByCurrentThread();
   }

   boolean isDelegate(SQLiteDatabase var1) {
      boolean var2;
      if (this.mDelegate == var1) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   public boolean isExecPerConnectionSQLSupported() {
      boolean var1;
      if (VERSION.SDK_INT >= 30) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public boolean isOpen() {
      return this.mDelegate.isOpen();
   }

   public boolean isReadOnly() {
      return this.mDelegate.isReadOnly();
   }

   public boolean isWriteAheadLoggingEnabled() {
      return SupportSQLiteCompat.Api16Impl.isWriteAheadLoggingEnabled(this.mDelegate);
   }

   public boolean needUpgrade(int var1) {
      return this.mDelegate.needUpgrade(var1);
   }

   public Cursor query(SupportSQLiteQuery var1) {
      return this.mDelegate.rawQueryWithFactory(new SQLiteDatabase.CursorFactory(this, var1) {
         final FrameworkSQLiteDatabase this$0;
         final SupportSQLiteQuery val$supportQuery;

         {
            this.this$0 = var1;
            this.val$supportQuery = var2;
         }

         public Cursor newCursor(SQLiteDatabase var1, SQLiteCursorDriver var2, String var3, SQLiteQuery var4) {
            this.val$supportQuery.bindTo(new FrameworkSQLiteProgram(var4));
            return new SQLiteCursor(var2, var3, var4);
         }
      }, var1.getSql(), EMPTY_STRING_ARRAY, (String)null);
   }

   public Cursor query(SupportSQLiteQuery var1, CancellationSignal var2) {
      return SupportSQLiteCompat.Api16Impl.rawQueryWithFactory(this.mDelegate, var1.getSql(), EMPTY_STRING_ARRAY, (String)null, var2, new SQLiteDatabase.CursorFactory(this, var1) {
         final FrameworkSQLiteDatabase this$0;
         final SupportSQLiteQuery val$supportQuery;

         {
            this.this$0 = var1;
            this.val$supportQuery = var2;
         }

         public Cursor newCursor(SQLiteDatabase var1, SQLiteCursorDriver var2, String var3, SQLiteQuery var4) {
            this.val$supportQuery.bindTo(new FrameworkSQLiteProgram(var4));
            return new SQLiteCursor(var2, var3, var4);
         }
      });
   }

   public Cursor query(String var1) {
      return this.query((SupportSQLiteQuery)(new SimpleSQLiteQuery(var1)));
   }

   public Cursor query(String var1, Object[] var2) {
      return this.query((SupportSQLiteQuery)(new SimpleSQLiteQuery(var1, var2)));
   }

   public void setForeignKeyConstraintsEnabled(boolean var1) {
      SupportSQLiteCompat.Api16Impl.setForeignKeyConstraintsEnabled(this.mDelegate, var1);
   }

   public void setLocale(Locale var1) {
      this.mDelegate.setLocale(var1);
   }

   public void setMaxSqlCacheSize(int var1) {
      this.mDelegate.setMaxSqlCacheSize(var1);
   }

   public long setMaximumSize(long var1) {
      return this.mDelegate.setMaximumSize(var1);
   }

   public void setPageSize(long var1) {
      this.mDelegate.setPageSize(var1);
   }

   public void setTransactionSuccessful() {
      this.mDelegate.setTransactionSuccessful();
   }

   public void setVersion(int var1) {
      this.mDelegate.setVersion(var1);
   }

   public int update(String var1, int var2, ContentValues var3, String var4, Object[] var5) {
      if (var3 != null && var3.size() != 0) {
         StringBuilder var9 = new StringBuilder(120);
         var9.append("UPDATE ");
         var9.append(CONFLICT_VALUES[var2]);
         var9.append(var1);
         var9.append(" SET ");
         var2 = var3.size();
         int var6;
         if (var5 == null) {
            var6 = var2;
         } else {
            var6 = var5.length + var2;
         }

         Object[] var8 = new Object[var6];
         int var7 = 0;

         for(Iterator var10 = var3.keySet().iterator(); var10.hasNext(); ++var7) {
            String var11 = (String)var10.next();
            if (var7 > 0) {
               var1 = ",";
            } else {
               var1 = "";
            }

            var9.append(var1);
            var9.append(var11);
            var8[var7] = var3.get(var11);
            var9.append("=?");
         }

         if (var5 != null) {
            for(var7 = var2; var7 < var6; ++var7) {
               var8[var7] = var5[var7 - var2];
            }
         }

         if (!TextUtils.isEmpty(var4)) {
            var9.append(" WHERE ");
            var9.append(var4);
         }

         SupportSQLiteStatement var12 = this.compileStatement(var9.toString());
         SimpleSQLiteQuery.bind(var12, var8);
         return var12.executeUpdateDelete();
      } else {
         throw new IllegalArgumentException("Empty values");
      }
   }

   public boolean yieldIfContendedSafely() {
      return this.mDelegate.yieldIfContendedSafely();
   }

   public boolean yieldIfContendedSafely(long var1) {
      return this.mDelegate.yieldIfContendedSafely(var1);
   }
}
