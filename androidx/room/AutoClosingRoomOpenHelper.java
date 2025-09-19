package androidx.room;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.database.CharArrayBuffer;
import android.database.ContentObserver;
import android.database.Cursor;
import android.database.DataSetObserver;
import android.database.SQLException;
import android.database.sqlite.SQLiteTransactionListener;
import android.net.Uri;
import android.os.Bundle;
import android.os.CancellationSignal;
import android.os.Build.VERSION;
import android.util.Pair;
import androidx.arch.core.util.Function;
import androidx.room.util.SneakyThrow;
import androidx.sqlite.db.SupportSQLiteCompat;
import androidx.sqlite.db.SupportSQLiteDatabase;
import androidx.sqlite.db.SupportSQLiteDatabase$-CC;
import androidx.sqlite.db.SupportSQLiteOpenHelper;
import androidx.sqlite.db.SupportSQLiteQuery;
import androidx.sqlite.db.SupportSQLiteStatement;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

final class AutoClosingRoomOpenHelper implements SupportSQLiteOpenHelper, DelegatingOpenHelper {
   private final AutoCloser mAutoCloser;
   private final AutoClosingSupportSQLiteDatabase mAutoClosingDb;
   private final SupportSQLiteOpenHelper mDelegateOpenHelper;

   AutoClosingRoomOpenHelper(SupportSQLiteOpenHelper var1, AutoCloser var2) {
      this.mDelegateOpenHelper = var1;
      this.mAutoCloser = var2;
      var2.init(var1);
      this.mAutoClosingDb = new AutoClosingSupportSQLiteDatabase(var2);
   }

   public void close() {
      try {
         this.mAutoClosingDb.close();
      } catch (IOException var2) {
         SneakyThrow.reThrow(var2);
      }

   }

   AutoCloser getAutoCloser() {
      return this.mAutoCloser;
   }

   SupportSQLiteDatabase getAutoClosingDb() {
      return this.mAutoClosingDb;
   }

   public String getDatabaseName() {
      return this.mDelegateOpenHelper.getDatabaseName();
   }

   public SupportSQLiteOpenHelper getDelegate() {
      return this.mDelegateOpenHelper;
   }

   public SupportSQLiteDatabase getReadableDatabase() {
      this.mAutoClosingDb.pokeOpen();
      return this.mAutoClosingDb;
   }

   public SupportSQLiteDatabase getWritableDatabase() {
      this.mAutoClosingDb.pokeOpen();
      return this.mAutoClosingDb;
   }

   public void setWriteAheadLoggingEnabled(boolean var1) {
      this.mDelegateOpenHelper.setWriteAheadLoggingEnabled(var1);
   }

   static final class AutoClosingSupportSQLiteDatabase implements SupportSQLiteDatabase {
      private final AutoCloser mAutoCloser;

      AutoClosingSupportSQLiteDatabase(AutoCloser var1) {
         this.mAutoCloser = var1;
      }

      // $FF: synthetic method
      static Integer lambda$delete$5(String var0, String var1, Object[] var2, SupportSQLiteDatabase var3) {
         return var3.delete(var0, var1, var2);
      }

      // $FF: synthetic method
      static Object lambda$execSQL$7(String var0, SupportSQLiteDatabase var1) {
         var1.execSQL(var0);
         return null;
      }

      // $FF: synthetic method
      static Object lambda$execSQL$8(String var0, Object[] var1, SupportSQLiteDatabase var2) {
         var2.execSQL(var0, var1);
         return null;
      }

      // $FF: synthetic method
      static Long lambda$insert$4(String var0, int var1, ContentValues var2, SupportSQLiteDatabase var3) {
         return var3.insert(var0, var1, var2);
      }

      // $FF: synthetic method
      static Boolean lambda$isWriteAheadLoggingEnabled$13(SupportSQLiteDatabase var0) {
         return VERSION.SDK_INT >= 16 ? var0.isWriteAheadLoggingEnabled() : false;
      }

      // $FF: synthetic method
      static Boolean lambda$needUpgrade$9(int var0, SupportSQLiteDatabase var1) {
         return var1.needUpgrade(var0);
      }

      // $FF: synthetic method
      static Object lambda$pokeOpen$0(SupportSQLiteDatabase var0) {
         return null;
      }

      // $FF: synthetic method
      static Object lambda$setForeignKeyConstraintsEnabled$12(boolean var0, SupportSQLiteDatabase var1) {
         if (VERSION.SDK_INT >= 16) {
            var1.setForeignKeyConstraintsEnabled(var0);
         }

         return null;
      }

      // $FF: synthetic method
      static Object lambda$setLocale$10(Locale var0, SupportSQLiteDatabase var1) {
         var1.setLocale(var0);
         return null;
      }

      // $FF: synthetic method
      static Object lambda$setMaxSqlCacheSize$11(int var0, SupportSQLiteDatabase var1) {
         var1.setMaxSqlCacheSize(var0);
         return null;
      }

      // $FF: synthetic method
      static Long lambda$setMaximumSize$2(long var0, SupportSQLiteDatabase var2) {
         return var2.setMaximumSize(var0);
      }

      // $FF: synthetic method
      static Object lambda$setPageSize$3(long var0, SupportSQLiteDatabase var2) {
         var2.setPageSize(var0);
         return null;
      }

      // $FF: synthetic method
      static Object lambda$setVersion$1(int var0, SupportSQLiteDatabase var1) {
         var1.setVersion(var0);
         return null;
      }

      // $FF: synthetic method
      static Integer lambda$update$6(String var0, int var1, ContentValues var2, String var3, Object[] var4, SupportSQLiteDatabase var5) {
         return var5.update(var0, var1, var2, var3, var4);
      }

      public void beginTransaction() {
         SupportSQLiteDatabase var1 = this.mAutoCloser.incrementCountAndEnsureDbIsOpen();

         try {
            var1.beginTransaction();
         } finally {
            this.mAutoCloser.decrementCountAndScheduleClose();
         }
      }

      public void beginTransactionNonExclusive() {
         SupportSQLiteDatabase var1 = this.mAutoCloser.incrementCountAndEnsureDbIsOpen();

         try {
            var1.beginTransactionNonExclusive();
         } finally {
            this.mAutoCloser.decrementCountAndScheduleClose();
         }
      }

      public void beginTransactionWithListener(SQLiteTransactionListener var1) {
         SupportSQLiteDatabase var2 = this.mAutoCloser.incrementCountAndEnsureDbIsOpen();

         try {
            var2.beginTransactionWithListener(var1);
         } finally {
            this.mAutoCloser.decrementCountAndScheduleClose();
         }
      }

      public void beginTransactionWithListenerNonExclusive(SQLiteTransactionListener var1) {
         SupportSQLiteDatabase var2 = this.mAutoCloser.incrementCountAndEnsureDbIsOpen();

         try {
            var2.beginTransactionWithListenerNonExclusive(var1);
         } finally {
            this.mAutoCloser.decrementCountAndScheduleClose();
         }
      }

      public void close() throws IOException {
         this.mAutoCloser.closeDatabaseIfOpen();
      }

      public SupportSQLiteStatement compileStatement(String var1) {
         return new AutoClosingSupportSqliteStatement(var1, this.mAutoCloser);
      }

      public int delete(String var1, String var2, Object[] var3) {
         return (Integer)this.mAutoCloser.executeRefCountingFunction(new AutoClosingRoomOpenHelper$AutoClosingSupportSQLiteDatabase$$ExternalSyntheticLambda22(var1, var2, var3));
      }

      public void disableWriteAheadLogging() {
         throw new UnsupportedOperationException("Enable/disable write ahead logging on the OpenHelper instead of on the database directly.");
      }

      public boolean enableWriteAheadLogging() {
         throw new UnsupportedOperationException("Enable/disable write ahead logging on the OpenHelper instead of on the database directly.");
      }

      public void endTransaction() {
         if (this.mAutoCloser.getDelegateDatabase() != null) {
            try {
               this.mAutoCloser.getDelegateDatabase().endTransaction();
            } finally {
               this.mAutoCloser.decrementCountAndScheduleClose();
            }

         } else {
            throw new IllegalStateException("End transaction called but delegateDb is null");
         }
      }

      // $FF: synthetic method
      public void execPerConnectionSQL(String var1, Object[] var2) {
         SupportSQLiteDatabase$-CC.$default$execPerConnectionSQL(this, var1, var2);
      }

      public void execSQL(String var1) throws SQLException {
         this.mAutoCloser.executeRefCountingFunction(new AutoClosingRoomOpenHelper$AutoClosingSupportSQLiteDatabase$$ExternalSyntheticLambda19(var1));
      }

      public void execSQL(String var1, Object[] var2) throws SQLException {
         this.mAutoCloser.executeRefCountingFunction(new AutoClosingRoomOpenHelper$AutoClosingSupportSQLiteDatabase$$ExternalSyntheticLambda23(var1, var2));
      }

      public List<Pair<String, String>> getAttachedDbs() {
         return (List)this.mAutoCloser.executeRefCountingFunction(AutoClosingRoomOpenHelper$AutoClosingSupportSQLiteDatabase$$ExternalSyntheticLambda5.INSTANCE);
      }

      public long getMaximumSize() {
         return (Long)this.mAutoCloser.executeRefCountingFunction(AutoClosingRoomOpenHelper$AutoClosingSupportSQLiteDatabase$$ExternalSyntheticLambda14.INSTANCE);
      }

      public long getPageSize() {
         return (Long)this.mAutoCloser.executeRefCountingFunction(AutoClosingRoomOpenHelper$AutoClosingSupportSQLiteDatabase$$ExternalSyntheticLambda15.INSTANCE);
      }

      public String getPath() {
         return (String)this.mAutoCloser.executeRefCountingFunction(AutoClosingRoomOpenHelper$AutoClosingSupportSQLiteDatabase$$ExternalSyntheticLambda6.INSTANCE);
      }

      public int getVersion() {
         return (Integer)this.mAutoCloser.executeRefCountingFunction(AutoClosingRoomOpenHelper$AutoClosingSupportSQLiteDatabase$$ExternalSyntheticLambda7.INSTANCE);
      }

      public boolean inTransaction() {
         return this.mAutoCloser.getDelegateDatabase() == null ? false : (Boolean)this.mAutoCloser.executeRefCountingFunction(AutoClosingRoomOpenHelper$AutoClosingSupportSQLiteDatabase$$ExternalSyntheticLambda8.INSTANCE);
      }

      public long insert(String var1, int var2, ContentValues var3) throws SQLException {
         return (Long)this.mAutoCloser.executeRefCountingFunction(new AutoClosingRoomOpenHelper$AutoClosingSupportSQLiteDatabase$$ExternalSyntheticLambda20(var1, var2, var3));
      }

      public boolean isDatabaseIntegrityOk() {
         return (Boolean)this.mAutoCloser.executeRefCountingFunction(AutoClosingRoomOpenHelper$AutoClosingSupportSQLiteDatabase$$ExternalSyntheticLambda9.INSTANCE);
      }

      public boolean isDbLockedByCurrentThread() {
         return this.mAutoCloser.getDelegateDatabase() == null ? false : (Boolean)this.mAutoCloser.executeRefCountingFunction(AutoClosingRoomOpenHelper$AutoClosingSupportSQLiteDatabase$$ExternalSyntheticLambda10.INSTANCE);
      }

      // $FF: synthetic method
      public boolean isExecPerConnectionSQLSupported() {
         return SupportSQLiteDatabase$-CC.$default$isExecPerConnectionSQLSupported(this);
      }

      public boolean isOpen() {
         SupportSQLiteDatabase var1 = this.mAutoCloser.getDelegateDatabase();
         return var1 == null ? false : var1.isOpen();
      }

      public boolean isReadOnly() {
         return (Boolean)this.mAutoCloser.executeRefCountingFunction(AutoClosingRoomOpenHelper$AutoClosingSupportSQLiteDatabase$$ExternalSyntheticLambda12.INSTANCE);
      }

      public boolean isWriteAheadLoggingEnabled() {
         return (Boolean)this.mAutoCloser.executeRefCountingFunction(AutoClosingRoomOpenHelper$AutoClosingSupportSQLiteDatabase$$ExternalSyntheticLambda3.INSTANCE);
      }

      public boolean needUpgrade(int var1) {
         return (Boolean)this.mAutoCloser.executeRefCountingFunction(new AutoClosingRoomOpenHelper$AutoClosingSupportSQLiteDatabase$$ExternalSyntheticLambda0(var1));
      }

      void pokeOpen() {
         this.mAutoCloser.executeRefCountingFunction(AutoClosingRoomOpenHelper$AutoClosingSupportSQLiteDatabase$$ExternalSyntheticLambda4.INSTANCE);
      }

      public Cursor query(SupportSQLiteQuery var1) {
         boolean var3 = false;

         Cursor var5;
         try {
            var3 = true;
            var5 = this.mAutoCloser.incrementCountAndEnsureDbIsOpen().query(var1);
            var3 = false;
         } finally {
            if (var3) {
               this.mAutoCloser.decrementCountAndScheduleClose();
            }
         }

         return new KeepAliveCursor(var5, this.mAutoCloser);
      }

      public Cursor query(SupportSQLiteQuery var1, CancellationSignal var2) {
         boolean var4 = false;

         Cursor var6;
         try {
            var4 = true;
            var6 = this.mAutoCloser.incrementCountAndEnsureDbIsOpen().query(var1, var2);
            var4 = false;
         } finally {
            if (var4) {
               this.mAutoCloser.decrementCountAndScheduleClose();
            }
         }

         return new KeepAliveCursor(var6, this.mAutoCloser);
      }

      public Cursor query(String var1) {
         boolean var3 = false;

         Cursor var5;
         try {
            var3 = true;
            var5 = this.mAutoCloser.incrementCountAndEnsureDbIsOpen().query(var1);
            var3 = false;
         } finally {
            if (var3) {
               this.mAutoCloser.decrementCountAndScheduleClose();
            }
         }

         return new KeepAliveCursor(var5, this.mAutoCloser);
      }

      public Cursor query(String var1, Object[] var2) {
         boolean var4 = false;

         Cursor var6;
         try {
            var4 = true;
            var6 = this.mAutoCloser.incrementCountAndEnsureDbIsOpen().query(var1, var2);
            var4 = false;
         } finally {
            if (var4) {
               this.mAutoCloser.decrementCountAndScheduleClose();
            }
         }

         return new KeepAliveCursor(var6, this.mAutoCloser);
      }

      public void setForeignKeyConstraintsEnabled(boolean var1) {
         this.mAutoCloser.executeRefCountingFunction(new AutoClosingRoomOpenHelper$AutoClosingSupportSQLiteDatabase$$ExternalSyntheticLambda2(var1));
      }

      public void setLocale(Locale var1) {
         this.mAutoCloser.executeRefCountingFunction(new AutoClosingRoomOpenHelper$AutoClosingSupportSQLiteDatabase$$ExternalSyntheticLambda1(var1));
      }

      public void setMaxSqlCacheSize(int var1) {
         this.mAutoCloser.executeRefCountingFunction(new AutoClosingRoomOpenHelper$AutoClosingSupportSQLiteDatabase$$ExternalSyntheticLambda11(var1));
      }

      public long setMaximumSize(long var1) {
         return (Long)this.mAutoCloser.executeRefCountingFunction(new AutoClosingRoomOpenHelper$AutoClosingSupportSQLiteDatabase$$ExternalSyntheticLambda17(var1));
      }

      public void setPageSize(long var1) {
         this.mAutoCloser.executeRefCountingFunction(new AutoClosingRoomOpenHelper$AutoClosingSupportSQLiteDatabase$$ExternalSyntheticLambda18(var1));
      }

      public void setTransactionSuccessful() {
         SupportSQLiteDatabase var1 = this.mAutoCloser.getDelegateDatabase();
         if (var1 != null) {
            var1.setTransactionSuccessful();
         } else {
            throw new IllegalStateException("setTransactionSuccessful called but delegateDb is null");
         }
      }

      public void setVersion(int var1) {
         this.mAutoCloser.executeRefCountingFunction(new AutoClosingRoomOpenHelper$AutoClosingSupportSQLiteDatabase$$ExternalSyntheticLambda16(var1));
      }

      public int update(String var1, int var2, ContentValues var3, String var4, Object[] var5) {
         return (Integer)this.mAutoCloser.executeRefCountingFunction(new AutoClosingRoomOpenHelper$AutoClosingSupportSQLiteDatabase$$ExternalSyntheticLambda21(var1, var2, var3, var4, var5));
      }

      public boolean yieldIfContendedSafely() {
         return (Boolean)this.mAutoCloser.executeRefCountingFunction(AutoClosingRoomOpenHelper$AutoClosingSupportSQLiteDatabase$$ExternalSyntheticLambda13.INSTANCE);
      }

      public boolean yieldIfContendedSafely(long var1) {
         return (Boolean)this.mAutoCloser.executeRefCountingFunction(AutoClosingRoomOpenHelper$AutoClosingSupportSQLiteDatabase$$ExternalSyntheticLambda13.INSTANCE);
      }
   }

   private static class AutoClosingSupportSqliteStatement implements SupportSQLiteStatement {
      private final AutoCloser mAutoCloser;
      private final ArrayList<Object> mBinds = new ArrayList();
      private final String mSql;

      AutoClosingSupportSqliteStatement(String var1, AutoCloser var2) {
         this.mSql = var1;
         this.mAutoCloser = var2;
      }

      private void doBinds(SupportSQLiteStatement var1) {
         int var3;
         for(int var2 = 0; var2 < this.mBinds.size(); var2 = var3) {
            var3 = var2 + 1;
            Object var4 = this.mBinds.get(var2);
            if (var4 == null) {
               var1.bindNull(var3);
            } else if (var4 instanceof Long) {
               var1.bindLong(var3, (Long)var4);
            } else if (var4 instanceof Double) {
               var1.bindDouble(var3, (Double)var4);
            } else if (var4 instanceof String) {
               var1.bindString(var3, (String)var4);
            } else if (var4 instanceof byte[]) {
               var1.bindBlob(var3, (byte[])var4);
            }
         }

      }

      private <T> T executeSqliteStatementWithRefCount(Function<SupportSQLiteStatement, T> var1) {
         return this.mAutoCloser.executeRefCountingFunction(new AutoClosingRoomOpenHelper$AutoClosingSupportSqliteStatement$$ExternalSyntheticLambda0(this, var1));
      }

      // $FF: synthetic method
      static Object lambda$execute$1(SupportSQLiteStatement var0) {
         var0.execute();
         return null;
      }

      private void saveBinds(int var1, Object var2) {
         int var3 = var1 - 1;
         if (var3 >= this.mBinds.size()) {
            for(var1 = this.mBinds.size(); var1 <= var3; ++var1) {
               this.mBinds.add((Object)null);
            }
         }

         this.mBinds.set(var3, var2);
      }

      public void bindBlob(int var1, byte[] var2) {
         this.saveBinds(var1, var2);
      }

      public void bindDouble(int var1, double var2) {
         this.saveBinds(var1, var2);
      }

      public void bindLong(int var1, long var2) {
         this.saveBinds(var1, var2);
      }

      public void bindNull(int var1) {
         this.saveBinds(var1, (Object)null);
      }

      public void bindString(int var1, String var2) {
         this.saveBinds(var1, var2);
      }

      public void clearBindings() {
         this.mBinds.clear();
      }

      public void close() throws IOException {
      }

      public void execute() {
         this.executeSqliteStatementWithRefCount(AutoClosingRoomOpenHelper$AutoClosingSupportSqliteStatement$$ExternalSyntheticLambda1.INSTANCE);
      }

      public long executeInsert() {
         return (Long)this.executeSqliteStatementWithRefCount(AutoClosingRoomOpenHelper$AutoClosingSupportSqliteStatement$$ExternalSyntheticLambda4.INSTANCE);
      }

      public int executeUpdateDelete() {
         return (Integer)this.executeSqliteStatementWithRefCount(AutoClosingRoomOpenHelper$AutoClosingSupportSqliteStatement$$ExternalSyntheticLambda2.INSTANCE);
      }

      // $FF: synthetic method
      public Object lambda$executeSqliteStatementWithRefCount$0$androidx_room_AutoClosingRoomOpenHelper$AutoClosingSupportSqliteStatement/* $FF was: lambda$executeSqliteStatementWithRefCount$0$androidx-room-AutoClosingRoomOpenHelper$AutoClosingSupportSqliteStatement*/(Function var1, SupportSQLiteDatabase var2) {
         SupportSQLiteStatement var3 = var2.compileStatement(this.mSql);
         this.doBinds(var3);
         return var1.apply(var3);
      }

      public long simpleQueryForLong() {
         return (Long)this.executeSqliteStatementWithRefCount(AutoClosingRoomOpenHelper$AutoClosingSupportSqliteStatement$$ExternalSyntheticLambda5.INSTANCE);
      }

      public String simpleQueryForString() {
         return (String)this.executeSqliteStatementWithRefCount(AutoClosingRoomOpenHelper$AutoClosingSupportSqliteStatement$$ExternalSyntheticLambda3.INSTANCE);
      }
   }

   private static final class KeepAliveCursor implements Cursor {
      private final AutoCloser mAutoCloser;
      private final Cursor mDelegate;

      KeepAliveCursor(Cursor var1, AutoCloser var2) {
         this.mDelegate = var1;
         this.mAutoCloser = var2;
      }

      public void close() {
         this.mDelegate.close();
         this.mAutoCloser.decrementCountAndScheduleClose();
      }

      public void copyStringToBuffer(int var1, CharArrayBuffer var2) {
         this.mDelegate.copyStringToBuffer(var1, var2);
      }

      @Deprecated
      public void deactivate() {
         this.mDelegate.deactivate();
      }

      public byte[] getBlob(int var1) {
         return this.mDelegate.getBlob(var1);
      }

      public int getColumnCount() {
         return this.mDelegate.getColumnCount();
      }

      public int getColumnIndex(String var1) {
         return this.mDelegate.getColumnIndex(var1);
      }

      public int getColumnIndexOrThrow(String var1) throws IllegalArgumentException {
         return this.mDelegate.getColumnIndexOrThrow(var1);
      }

      public String getColumnName(int var1) {
         return this.mDelegate.getColumnName(var1);
      }

      public String[] getColumnNames() {
         return this.mDelegate.getColumnNames();
      }

      public int getCount() {
         return this.mDelegate.getCount();
      }

      public double getDouble(int var1) {
         return this.mDelegate.getDouble(var1);
      }

      public Bundle getExtras() {
         return this.mDelegate.getExtras();
      }

      public float getFloat(int var1) {
         return this.mDelegate.getFloat(var1);
      }

      public int getInt(int var1) {
         return this.mDelegate.getInt(var1);
      }

      public long getLong(int var1) {
         return this.mDelegate.getLong(var1);
      }

      public Uri getNotificationUri() {
         return SupportSQLiteCompat.Api19Impl.getNotificationUri(this.mDelegate);
      }

      public List<Uri> getNotificationUris() {
         return SupportSQLiteCompat.Api29Impl.getNotificationUris(this.mDelegate);
      }

      public int getPosition() {
         return this.mDelegate.getPosition();
      }

      public short getShort(int var1) {
         return this.mDelegate.getShort(var1);
      }

      public String getString(int var1) {
         return this.mDelegate.getString(var1);
      }

      public int getType(int var1) {
         return this.mDelegate.getType(var1);
      }

      public boolean getWantsAllOnMoveCalls() {
         return this.mDelegate.getWantsAllOnMoveCalls();
      }

      public boolean isAfterLast() {
         return this.mDelegate.isAfterLast();
      }

      public boolean isBeforeFirst() {
         return this.mDelegate.isBeforeFirst();
      }

      public boolean isClosed() {
         return this.mDelegate.isClosed();
      }

      public boolean isFirst() {
         return this.mDelegate.isFirst();
      }

      public boolean isLast() {
         return this.mDelegate.isLast();
      }

      public boolean isNull(int var1) {
         return this.mDelegate.isNull(var1);
      }

      public boolean move(int var1) {
         return this.mDelegate.move(var1);
      }

      public boolean moveToFirst() {
         return this.mDelegate.moveToFirst();
      }

      public boolean moveToLast() {
         return this.mDelegate.moveToLast();
      }

      public boolean moveToNext() {
         return this.mDelegate.moveToNext();
      }

      public boolean moveToPosition(int var1) {
         return this.mDelegate.moveToPosition(var1);
      }

      public boolean moveToPrevious() {
         return this.mDelegate.moveToPrevious();
      }

      public void registerContentObserver(ContentObserver var1) {
         this.mDelegate.registerContentObserver(var1);
      }

      public void registerDataSetObserver(DataSetObserver var1) {
         this.mDelegate.registerDataSetObserver(var1);
      }

      @Deprecated
      public boolean requery() {
         return this.mDelegate.requery();
      }

      public Bundle respond(Bundle var1) {
         return this.mDelegate.respond(var1);
      }

      public void setExtras(Bundle var1) {
         SupportSQLiteCompat.Api23Impl.setExtras(this.mDelegate, var1);
      }

      public void setNotificationUri(ContentResolver var1, Uri var2) {
         this.mDelegate.setNotificationUri(var1, var2);
      }

      public void setNotificationUris(ContentResolver var1, List<Uri> var2) {
         SupportSQLiteCompat.Api29Impl.setNotificationUris(this.mDelegate, var1, var2);
      }

      public void unregisterContentObserver(ContentObserver var1) {
         this.mDelegate.unregisterContentObserver(var1);
      }

      public void unregisterDataSetObserver(DataSetObserver var1) {
         this.mDelegate.unregisterDataSetObserver(var1);
      }
   }
}
