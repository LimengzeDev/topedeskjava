package androidx.room;

import androidx.sqlite.db.SupportSQLiteOpenHelper;

final class AutoClosingRoomOpenHelperFactory implements SupportSQLiteOpenHelper.Factory {
   private final AutoCloser mAutoCloser;
   private final SupportSQLiteOpenHelper.Factory mDelegate;

   AutoClosingRoomOpenHelperFactory(SupportSQLiteOpenHelper.Factory var1, AutoCloser var2) {
      this.mDelegate = var1;
      this.mAutoCloser = var2;
   }

   public AutoClosingRoomOpenHelper create(SupportSQLiteOpenHelper.Configuration var1) {
      return new AutoClosingRoomOpenHelper(this.mDelegate.create(var1), this.mAutoCloser);
   }
}
