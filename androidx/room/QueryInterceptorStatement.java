package androidx.room;

import androidx.sqlite.db.SupportSQLiteStatement;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;

final class QueryInterceptorStatement implements SupportSQLiteStatement {
   private final List<Object> mBindArgsCache = new ArrayList();
   private final SupportSQLiteStatement mDelegate;
   private final RoomDatabase.QueryCallback mQueryCallback;
   private final Executor mQueryCallbackExecutor;
   private final String mSqlStatement;

   QueryInterceptorStatement(SupportSQLiteStatement var1, RoomDatabase.QueryCallback var2, String var3, Executor var4) {
      this.mDelegate = var1;
      this.mQueryCallback = var2;
      this.mSqlStatement = var3;
      this.mQueryCallbackExecutor = var4;
   }

   private void saveArgsToCache(int var1, Object var2) {
      int var3 = var1 - 1;
      if (var3 >= this.mBindArgsCache.size()) {
         for(var1 = this.mBindArgsCache.size(); var1 <= var3; ++var1) {
            this.mBindArgsCache.add((Object)null);
         }
      }

      this.mBindArgsCache.set(var3, var2);
   }

   public void bindBlob(int var1, byte[] var2) {
      this.saveArgsToCache(var1, var2);
      this.mDelegate.bindBlob(var1, var2);
   }

   public void bindDouble(int var1, double var2) {
      this.saveArgsToCache(var1, var2);
      this.mDelegate.bindDouble(var1, var2);
   }

   public void bindLong(int var1, long var2) {
      this.saveArgsToCache(var1, var2);
      this.mDelegate.bindLong(var1, var2);
   }

   public void bindNull(int var1) {
      this.saveArgsToCache(var1, this.mBindArgsCache.toArray());
      this.mDelegate.bindNull(var1);
   }

   public void bindString(int var1, String var2) {
      this.saveArgsToCache(var1, var2);
      this.mDelegate.bindString(var1, var2);
   }

   public void clearBindings() {
      this.mBindArgsCache.clear();
      this.mDelegate.clearBindings();
   }

   public void close() throws IOException {
      this.mDelegate.close();
   }

   public void execute() {
      this.mQueryCallbackExecutor.execute(new QueryInterceptorStatement$$ExternalSyntheticLambda0(this));
      this.mDelegate.execute();
   }

   public long executeInsert() {
      this.mQueryCallbackExecutor.execute(new QueryInterceptorStatement$$ExternalSyntheticLambda1(this));
      return this.mDelegate.executeInsert();
   }

   public int executeUpdateDelete() {
      this.mQueryCallbackExecutor.execute(new QueryInterceptorStatement$$ExternalSyntheticLambda2(this));
      return this.mDelegate.executeUpdateDelete();
   }

   // $FF: synthetic method
   public void lambda$execute$0$androidx_room_QueryInterceptorStatement/* $FF was: lambda$execute$0$androidx-room-QueryInterceptorStatement*/() {
      this.mQueryCallback.onQuery(this.mSqlStatement, this.mBindArgsCache);
   }

   // $FF: synthetic method
   public void lambda$executeInsert$2$androidx_room_QueryInterceptorStatement/* $FF was: lambda$executeInsert$2$androidx-room-QueryInterceptorStatement*/() {
      this.mQueryCallback.onQuery(this.mSqlStatement, this.mBindArgsCache);
   }

   // $FF: synthetic method
   public void lambda$executeUpdateDelete$1$androidx_room_QueryInterceptorStatement/* $FF was: lambda$executeUpdateDelete$1$androidx-room-QueryInterceptorStatement*/() {
      this.mQueryCallback.onQuery(this.mSqlStatement, this.mBindArgsCache);
   }

   // $FF: synthetic method
   public void lambda$simpleQueryForLong$3$androidx_room_QueryInterceptorStatement/* $FF was: lambda$simpleQueryForLong$3$androidx-room-QueryInterceptorStatement*/() {
      this.mQueryCallback.onQuery(this.mSqlStatement, this.mBindArgsCache);
   }

   // $FF: synthetic method
   public void lambda$simpleQueryForString$4$androidx_room_QueryInterceptorStatement/* $FF was: lambda$simpleQueryForString$4$androidx-room-QueryInterceptorStatement*/() {
      this.mQueryCallback.onQuery(this.mSqlStatement, this.mBindArgsCache);
   }

   public long simpleQueryForLong() {
      this.mQueryCallbackExecutor.execute(new QueryInterceptorStatement$$ExternalSyntheticLambda3(this));
      return this.mDelegate.simpleQueryForLong();
   }

   public String simpleQueryForString() {
      this.mQueryCallbackExecutor.execute(new QueryInterceptorStatement$$ExternalSyntheticLambda4(this));
      return this.mDelegate.simpleQueryForString();
   }
}
