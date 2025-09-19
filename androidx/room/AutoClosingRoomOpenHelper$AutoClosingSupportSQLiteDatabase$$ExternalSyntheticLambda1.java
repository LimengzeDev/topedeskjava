package androidx.room;

import androidx.arch.core.util.Function;
import androidx.sqlite.db.SupportSQLiteDatabase;
import java.util.Locale;

// $FF: synthetic class
public final class AutoClosingRoomOpenHelper$AutoClosingSupportSQLiteDatabase$$ExternalSyntheticLambda1 implements Function {
   public final Locale f$0;

   // $FF: synthetic method
   public AutoClosingRoomOpenHelper$AutoClosingSupportSQLiteDatabase$$ExternalSyntheticLambda1(Locale var1) {
      this.f$0 = var1;
   }

   public final Object apply(Object var1) {
      return AutoClosingRoomOpenHelper.AutoClosingSupportSQLiteDatabase.lambda$setLocale$10(this.f$0, (SupportSQLiteDatabase)var1);
   }
}
