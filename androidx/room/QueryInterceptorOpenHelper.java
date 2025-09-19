package androidx.room;

import androidx.sqlite.db.SupportSQLiteDatabase;
import androidx.sqlite.db.SupportSQLiteOpenHelper;
import java.util.concurrent.Executor;

final class QueryInterceptorOpenHelper implements SupportSQLiteOpenHelper, DelegatingOpenHelper {
   private final SupportSQLiteOpenHelper mDelegate;
   private final RoomDatabase.QueryCallback mQueryCallback;
   private final Executor mQueryCallbackExecutor;

   QueryInterceptorOpenHelper(SupportSQLiteOpenHelper var1, RoomDatabase.QueryCallback var2, Executor var3) {
      this.mDelegate = var1;
      this.mQueryCallback = var2;
      this.mQueryCallbackExecutor = var3;
   }

   public void close() {
      this.mDelegate.close();
   }

   public String getDatabaseName() {
      return this.mDelegate.getDatabaseName();
   }

   public SupportSQLiteOpenHelper getDelegate() {
      return this.mDelegate;
   }

   public SupportSQLiteDatabase getReadableDatabase() {
      return new QueryInterceptorDatabase(this.mDelegate.getReadableDatabase(), this.mQueryCallback, this.mQueryCallbackExecutor);
   }

   public SupportSQLiteDatabase getWritableDatabase() {
      return new QueryInterceptorDatabase(this.mDelegate.getWritableDatabase(), this.mQueryCallback, this.mQueryCallbackExecutor);
   }

   public void setWriteAheadLoggingEnabled(boolean var1) {
      this.mDelegate.setWriteAheadLoggingEnabled(var1);
   }
}
