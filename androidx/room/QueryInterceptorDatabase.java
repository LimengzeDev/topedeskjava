package androidx.room;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteTransactionListener;
import android.os.CancellationSignal;
import android.util.Pair;
import androidx.sqlite.db.SupportSQLiteDatabase;
import androidx.sqlite.db.SupportSQLiteDatabase$-CC;
import androidx.sqlite.db.SupportSQLiteQuery;
import androidx.sqlite.db.SupportSQLiteStatement;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.Executor;

final class QueryInterceptorDatabase implements SupportSQLiteDatabase {
   private final SupportSQLiteDatabase mDelegate;
   private final RoomDatabase.QueryCallback mQueryCallback;
   private final Executor mQueryCallbackExecutor;

   QueryInterceptorDatabase(SupportSQLiteDatabase var1, RoomDatabase.QueryCallback var2, Executor var3) {
      this.mDelegate = var1;
      this.mQueryCallback = var2;
      this.mQueryCallbackExecutor = var3;
   }

   public void beginTransaction() {
      this.mQueryCallbackExecutor.execute(new QueryInterceptorDatabase$$ExternalSyntheticLambda0(this));
      this.mDelegate.beginTransaction();
   }

   public void beginTransactionNonExclusive() {
      this.mQueryCallbackExecutor.execute(new QueryInterceptorDatabase$$ExternalSyntheticLambda3(this));
      this.mDelegate.beginTransactionNonExclusive();
   }

   public void beginTransactionWithListener(SQLiteTransactionListener var1) {
      this.mQueryCallbackExecutor.execute(new QueryInterceptorDatabase$$ExternalSyntheticLambda4(this));
      this.mDelegate.beginTransactionWithListener(var1);
   }

   public void beginTransactionWithListenerNonExclusive(SQLiteTransactionListener var1) {
      this.mQueryCallbackExecutor.execute(new QueryInterceptorDatabase$$ExternalSyntheticLambda5(this));
      this.mDelegate.beginTransactionWithListenerNonExclusive(var1);
   }

   public void close() throws IOException {
      this.mDelegate.close();
   }

   public SupportSQLiteStatement compileStatement(String var1) {
      return new QueryInterceptorStatement(this.mDelegate.compileStatement(var1), this.mQueryCallback, var1, this.mQueryCallbackExecutor);
   }

   public int delete(String var1, String var2, Object[] var3) {
      return this.mDelegate.delete(var1, var2, var3);
   }

   public void disableWriteAheadLogging() {
      this.mDelegate.disableWriteAheadLogging();
   }

   public boolean enableWriteAheadLogging() {
      return this.mDelegate.enableWriteAheadLogging();
   }

   public void endTransaction() {
      this.mQueryCallbackExecutor.execute(new QueryInterceptorDatabase$$ExternalSyntheticLambda6(this));
      this.mDelegate.endTransaction();
   }

   // $FF: synthetic method
   public void execPerConnectionSQL(String var1, Object[] var2) {
      SupportSQLiteDatabase$-CC.$default$execPerConnectionSQL(this, var1, var2);
   }

   public void execSQL(String var1) throws SQLException {
      this.mQueryCallbackExecutor.execute(new QueryInterceptorDatabase$$ExternalSyntheticLambda10(this, var1));
      this.mDelegate.execSQL(var1);
   }

   public void execSQL(String var1, Object[] var2) throws SQLException {
      ArrayList var3 = new ArrayList();
      var3.addAll(Arrays.asList(var2));
      this.mQueryCallbackExecutor.execute(new QueryInterceptorDatabase$$ExternalSyntheticLambda1(this, var1, var3));
      this.mDelegate.execSQL(var1, var3.toArray());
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
      return this.mDelegate.insert(var1, var2, var3);
   }

   public boolean isDatabaseIntegrityOk() {
      return this.mDelegate.isDatabaseIntegrityOk();
   }

   public boolean isDbLockedByCurrentThread() {
      return this.mDelegate.isDbLockedByCurrentThread();
   }

   // $FF: synthetic method
   public boolean isExecPerConnectionSQLSupported() {
      return SupportSQLiteDatabase$-CC.$default$isExecPerConnectionSQLSupported(this);
   }

   public boolean isOpen() {
      return this.mDelegate.isOpen();
   }

   public boolean isReadOnly() {
      return this.mDelegate.isReadOnly();
   }

   public boolean isWriteAheadLoggingEnabled() {
      return this.mDelegate.isWriteAheadLoggingEnabled();
   }

   // $FF: synthetic method
   public void lambda$beginTransaction$0$androidx_room_QueryInterceptorDatabase/* $FF was: lambda$beginTransaction$0$androidx-room-QueryInterceptorDatabase*/() {
      this.mQueryCallback.onQuery("BEGIN EXCLUSIVE TRANSACTION", Collections.emptyList());
   }

   // $FF: synthetic method
   public void lambda$beginTransactionNonExclusive$1$androidx_room_QueryInterceptorDatabase/* $FF was: lambda$beginTransactionNonExclusive$1$androidx-room-QueryInterceptorDatabase*/() {
      this.mQueryCallback.onQuery("BEGIN DEFERRED TRANSACTION", Collections.emptyList());
   }

   // $FF: synthetic method
   public void lambda$beginTransactionWithListener$2$androidx_room_QueryInterceptorDatabase/* $FF was: lambda$beginTransactionWithListener$2$androidx-room-QueryInterceptorDatabase*/() {
      this.mQueryCallback.onQuery("BEGIN EXCLUSIVE TRANSACTION", Collections.emptyList());
   }

   // $FF: synthetic method
   public void lambda$beginTransactionWithListenerNonExclusive$3$androidx_room_QueryInterceptorDatabase/* $FF was: lambda$beginTransactionWithListenerNonExclusive$3$androidx-room-QueryInterceptorDatabase*/() {
      this.mQueryCallback.onQuery("BEGIN DEFERRED TRANSACTION", Collections.emptyList());
   }

   // $FF: synthetic method
   public void lambda$endTransaction$4$androidx_room_QueryInterceptorDatabase/* $FF was: lambda$endTransaction$4$androidx-room-QueryInterceptorDatabase*/() {
      this.mQueryCallback.onQuery("END TRANSACTION", Collections.emptyList());
   }

   // $FF: synthetic method
   public void lambda$execSQL$10$androidx_room_QueryInterceptorDatabase/* $FF was: lambda$execSQL$10$androidx-room-QueryInterceptorDatabase*/(String var1) {
      this.mQueryCallback.onQuery(var1, new ArrayList(0));
   }

   // $FF: synthetic method
   public void lambda$execSQL$11$androidx_room_QueryInterceptorDatabase/* $FF was: lambda$execSQL$11$androidx-room-QueryInterceptorDatabase*/(String var1, List var2) {
      this.mQueryCallback.onQuery(var1, var2);
   }

   // $FF: synthetic method
   public void lambda$query$6$androidx_room_QueryInterceptorDatabase/* $FF was: lambda$query$6$androidx-room-QueryInterceptorDatabase*/(String var1) {
      this.mQueryCallback.onQuery(var1, Collections.emptyList());
   }

   // $FF: synthetic method
   public void lambda$query$7$androidx_room_QueryInterceptorDatabase/* $FF was: lambda$query$7$androidx-room-QueryInterceptorDatabase*/(String var1, List var2) {
      this.mQueryCallback.onQuery(var1, var2);
   }

   // $FF: synthetic method
   public void lambda$query$8$androidx_room_QueryInterceptorDatabase/* $FF was: lambda$query$8$androidx-room-QueryInterceptorDatabase*/(SupportSQLiteQuery var1, QueryInterceptorProgram var2) {
      this.mQueryCallback.onQuery(var1.getSql(), var2.getBindArgs());
   }

   // $FF: synthetic method
   public void lambda$query$9$androidx_room_QueryInterceptorDatabase/* $FF was: lambda$query$9$androidx-room-QueryInterceptorDatabase*/(SupportSQLiteQuery var1, QueryInterceptorProgram var2) {
      this.mQueryCallback.onQuery(var1.getSql(), var2.getBindArgs());
   }

   // $FF: synthetic method
   public void lambda$setTransactionSuccessful$5$androidx_room_QueryInterceptorDatabase/* $FF was: lambda$setTransactionSuccessful$5$androidx-room-QueryInterceptorDatabase*/() {
      this.mQueryCallback.onQuery("TRANSACTION SUCCESSFUL", Collections.emptyList());
   }

   public boolean needUpgrade(int var1) {
      return this.mDelegate.needUpgrade(var1);
   }

   public Cursor query(SupportSQLiteQuery var1) {
      QueryInterceptorProgram var2 = new QueryInterceptorProgram();
      var1.bindTo(var2);
      this.mQueryCallbackExecutor.execute(new QueryInterceptorDatabase$$ExternalSyntheticLambda8(this, var1, var2));
      return this.mDelegate.query(var1);
   }

   public Cursor query(SupportSQLiteQuery var1, CancellationSignal var2) {
      QueryInterceptorProgram var3 = new QueryInterceptorProgram();
      var1.bindTo(var3);
      this.mQueryCallbackExecutor.execute(new QueryInterceptorDatabase$$ExternalSyntheticLambda9(this, var1, var3));
      return this.mDelegate.query(var1);
   }

   public Cursor query(String var1) {
      this.mQueryCallbackExecutor.execute(new QueryInterceptorDatabase$$ExternalSyntheticLambda11(this, var1));
      return this.mDelegate.query(var1);
   }

   public Cursor query(String var1, Object[] var2) {
      ArrayList var3 = new ArrayList();
      var3.addAll(Arrays.asList(var2));
      this.mQueryCallbackExecutor.execute(new QueryInterceptorDatabase$$ExternalSyntheticLambda2(this, var1, var3));
      return this.mDelegate.query(var1, var2);
   }

   public void setForeignKeyConstraintsEnabled(boolean var1) {
      this.mDelegate.setForeignKeyConstraintsEnabled(var1);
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
      this.mQueryCallbackExecutor.execute(new QueryInterceptorDatabase$$ExternalSyntheticLambda7(this));
      this.mDelegate.setTransactionSuccessful();
   }

   public void setVersion(int var1) {
      this.mDelegate.setVersion(var1);
   }

   public int update(String var1, int var2, ContentValues var3, String var4, Object[] var5) {
      return this.mDelegate.update(var1, var2, var3, var4, var5);
   }

   public boolean yieldIfContendedSafely() {
      return this.mDelegate.yieldIfContendedSafely();
   }

   public boolean yieldIfContendedSafely(long var1) {
      return this.mDelegate.yieldIfContendedSafely(var1);
   }
}
