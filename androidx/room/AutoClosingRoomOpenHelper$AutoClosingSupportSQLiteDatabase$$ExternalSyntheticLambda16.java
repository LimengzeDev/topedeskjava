package androidx.room;

import androidx.arch.core.util.Function;
import androidx.sqlite.db.SupportSQLiteDatabase;

// $FF: synthetic class
public final class AutoClosingRoomOpenHelper$AutoClosingSupportSQLiteDatabase$$ExternalSyntheticLambda16 implements Function {
   public final int f$0;

   // $FF: synthetic method
   public AutoClosingRoomOpenHelper$AutoClosingSupportSQLiteDatabase$$ExternalSyntheticLambda16(int var1) {
      this.f$0 = var1;
   }

   public final Object apply(Object var1) {
      return AutoClosingRoomOpenHelper.AutoClosingSupportSQLiteDatabase.lambda$setVersion$1(this.f$0, (SupportSQLiteDatabase)var1);
   }
}
