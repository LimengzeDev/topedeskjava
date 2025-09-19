package androidx.room;

import androidx.sqlite.db.SupportSQLiteOpenHelper;
import java.util.concurrent.Executor;

final class QueryInterceptorOpenHelperFactory implements SupportSQLiteOpenHelper.Factory {
   private final SupportSQLiteOpenHelper.Factory mDelegate;
   private final RoomDatabase.QueryCallback mQueryCallback;
   private final Executor mQueryCallbackExecutor;

   QueryInterceptorOpenHelperFactory(SupportSQLiteOpenHelper.Factory var1, RoomDatabase.QueryCallback var2, Executor var3) {
      this.mDelegate = var1;
      this.mQueryCallback = var2;
      this.mQueryCallbackExecutor = var3;
   }

   public SupportSQLiteOpenHelper create(SupportSQLiteOpenHelper.Configuration var1) {
      return new QueryInterceptorOpenHelper(this.mDelegate.create(var1), this.mQueryCallback, this.mQueryCallbackExecutor);
   }
}
