package androidx.sqlite.db;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteTransactionListener;
import android.os.CancellationSignal;
import android.util.Pair;
import java.io.Closeable;
import java.util.List;
import java.util.Locale;

public interface SupportSQLiteDatabase extends Closeable {
   void beginTransaction();

   void beginTransactionNonExclusive();

   void beginTransactionWithListener(SQLiteTransactionListener var1);

   void beginTransactionWithListenerNonExclusive(SQLiteTransactionListener var1);

   SupportSQLiteStatement compileStatement(String var1);

   int delete(String var1, String var2, Object[] var3);

   void disableWriteAheadLogging();

   boolean enableWriteAheadLogging();

   void endTransaction();

   void execPerConnectionSQL(String var1, Object[] var2);

   void execSQL(String var1) throws SQLException;

   void execSQL(String var1, Object[] var2) throws SQLException;

   List<Pair<String, String>> getAttachedDbs();

   long getMaximumSize();

   long getPageSize();

   String getPath();

   int getVersion();

   boolean inTransaction();

   long insert(String var1, int var2, ContentValues var3) throws SQLException;

   boolean isDatabaseIntegrityOk();

   boolean isDbLockedByCurrentThread();

   boolean isExecPerConnectionSQLSupported();

   boolean isOpen();

   boolean isReadOnly();

   boolean isWriteAheadLoggingEnabled();

   boolean needUpgrade(int var1);

   Cursor query(SupportSQLiteQuery var1);

   Cursor query(SupportSQLiteQuery var1, CancellationSignal var2);

   Cursor query(String var1);

   Cursor query(String var1, Object[] var2);

   void setForeignKeyConstraintsEnabled(boolean var1);

   void setLocale(Locale var1);

   void setMaxSqlCacheSize(int var1);

   long setMaximumSize(long var1);

   void setPageSize(long var1);

   void setTransactionSuccessful();

   void setVersion(int var1);

   int update(String var1, int var2, ContentValues var3, String var4, Object[] var5);

   boolean yieldIfContendedSafely();

   boolean yieldIfContendedSafely(long var1);
}
