package androidx.room;

import androidx.sqlite.db.SupportSQLiteOpenHelper;
import java.io.File;
import java.io.InputStream;
import java.util.concurrent.Callable;

class SQLiteCopyOpenHelperFactory implements SupportSQLiteOpenHelper.Factory {
   private final String mCopyFromAssetPath;
   private final File mCopyFromFile;
   private final Callable<InputStream> mCopyFromInputStream;
   private final SupportSQLiteOpenHelper.Factory mDelegate;

   SQLiteCopyOpenHelperFactory(String var1, File var2, Callable<InputStream> var3, SupportSQLiteOpenHelper.Factory var4) {
      this.mCopyFromAssetPath = var1;
      this.mCopyFromFile = var2;
      this.mCopyFromInputStream = var3;
      this.mDelegate = var4;
   }

   public SupportSQLiteOpenHelper create(SupportSQLiteOpenHelper.Configuration var1) {
      return new SQLiteCopyOpenHelper(var1.context, this.mCopyFromAssetPath, this.mCopyFromFile, this.mCopyFromInputStream, var1.callback.version, this.mDelegate.create(var1));
   }
}
