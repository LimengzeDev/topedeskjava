package androidx.room;

import android.content.ContentValues;
import androidx.arch.core.util.Function;
import androidx.sqlite.db.SupportSQLiteDatabase;

// $FF: synthetic class
public final class AutoClosingRoomOpenHelper$AutoClosingSupportSQLiteDatabase$$ExternalSyntheticLambda21 implements Function {
   public final String f$0;
   public final int f$1;
   public final ContentValues f$2;
   public final String f$3;
   public final Object[] f$4;

   // $FF: synthetic method
   public AutoClosingRoomOpenHelper$AutoClosingSupportSQLiteDatabase$$ExternalSyntheticLambda21(String var1, int var2, ContentValues var3, String var4, Object[] var5) {
      this.f$0 = var1;
      this.f$1 = var2;
      this.f$2 = var3;
      this.f$3 = var4;
      this.f$4 = var5;
   }

   public final Object apply(Object var1) {
      return AutoClosingRoomOpenHelper.AutoClosingSupportSQLiteDatabase.lambda$update$6(this.f$0, this.f$1, this.f$2, this.f$3, this.f$4, (SupportSQLiteDatabase)var1);
   }
}
