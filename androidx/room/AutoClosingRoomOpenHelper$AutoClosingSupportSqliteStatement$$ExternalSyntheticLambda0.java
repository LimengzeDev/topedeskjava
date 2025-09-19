package androidx.room;

import androidx.arch.core.util.Function;
import androidx.sqlite.db.SupportSQLiteDatabase;

// $FF: synthetic class
public final class AutoClosingRoomOpenHelper$AutoClosingSupportSqliteStatement$$ExternalSyntheticLambda0 implements Function {
   public final AutoClosingRoomOpenHelper.AutoClosingSupportSqliteStatement f$0;
   public final Function f$1;

   // $FF: synthetic method
   public AutoClosingRoomOpenHelper$AutoClosingSupportSqliteStatement$$ExternalSyntheticLambda0(AutoClosingRoomOpenHelper.AutoClosingSupportSqliteStatement var1, Function var2) {
      this.f$0 = var1;
      this.f$1 = var2;
   }

   public final Object apply(Object var1) {
      return this.f$0.lambda$executeSqliteStatementWithRefCount$0$androidx-room-AutoClosingRoomOpenHelper$AutoClosingSupportSqliteStatement(this.f$1, (SupportSQLiteDatabase)var1);
   }
}
