package androidx.sqlite.db.framework;

import android.content.Context;
import android.database.DatabaseErrorHandler;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.os.Build.VERSION;
import androidx.sqlite.db.SupportSQLiteCompat;
import androidx.sqlite.db.SupportSQLiteDatabase;
import androidx.sqlite.db.SupportSQLiteOpenHelper;
import java.io.File;

class FrameworkSQLiteOpenHelper implements SupportSQLiteOpenHelper {
   private final SupportSQLiteOpenHelper.Callback mCallback;
   private final Context mContext;
   private OpenHelper mDelegate;
   private final Object mLock;
   private final String mName;
   private final boolean mUseNoBackupDirectory;
   private boolean mWriteAheadLoggingEnabled;

   FrameworkSQLiteOpenHelper(Context var1, String var2, SupportSQLiteOpenHelper.Callback var3) {
      this(var1, var2, var3, false);
   }

   FrameworkSQLiteOpenHelper(Context var1, String var2, SupportSQLiteOpenHelper.Callback var3, boolean var4) {
      this.mContext = var1;
      this.mName = var2;
      this.mCallback = var3;
      this.mUseNoBackupDirectory = var4;
      this.mLock = new Object();
   }

   private OpenHelper getDelegate() {
      Object var1 = this.mLock;
      synchronized(var1){}

      Throwable var10000;
      boolean var10001;
      label323: {
         label322: {
            label328: {
               FrameworkSQLiteDatabase[] var2;
               OpenHelper var3;
               try {
                  if (this.mDelegate != null) {
                     break label322;
                  }

                  var2 = new FrameworkSQLiteDatabase[1];
                  if (VERSION.SDK_INT >= 23 && this.mName != null && this.mUseNoBackupDirectory) {
                     File var4 = new File(SupportSQLiteCompat.Api21Impl.getNoBackupFilesDir(this.mContext), this.mName);
                     var3 = new OpenHelper(this.mContext, var4.getAbsolutePath(), var2, this.mCallback);
                     this.mDelegate = var3;
                     break label328;
                  }
               } catch (Throwable var34) {
                  var10000 = var34;
                  var10001 = false;
                  break label323;
               }

               try {
                  var3 = new OpenHelper(this.mContext, this.mName, var2, this.mCallback);
                  this.mDelegate = var3;
               } catch (Throwable var33) {
                  var10000 = var33;
                  var10001 = false;
                  break label323;
               }
            }

            try {
               if (VERSION.SDK_INT >= 16) {
                  SupportSQLiteCompat.Api16Impl.setWriteAheadLoggingEnabled(this.mDelegate, this.mWriteAheadLoggingEnabled);
               }
            } catch (Throwable var32) {
               var10000 = var32;
               var10001 = false;
               break label323;
            }
         }

         label304:
         try {
            OpenHelper var36 = this.mDelegate;
            return var36;
         } catch (Throwable var31) {
            var10000 = var31;
            var10001 = false;
            break label304;
         }
      }

      while(true) {
         Throwable var35 = var10000;

         try {
            throw var35;
         } catch (Throwable var30) {
            var10000 = var30;
            var10001 = false;
            continue;
         }
      }
   }

   public void close() {
      this.getDelegate().close();
   }

   public String getDatabaseName() {
      return this.mName;
   }

   public SupportSQLiteDatabase getReadableDatabase() {
      return this.getDelegate().getReadableSupportDatabase();
   }

   public SupportSQLiteDatabase getWritableDatabase() {
      return this.getDelegate().getWritableSupportDatabase();
   }

   public void setWriteAheadLoggingEnabled(boolean var1) {
      Object var2 = this.mLock;
      synchronized(var2){}

      Throwable var10000;
      boolean var10001;
      label176: {
         OpenHelper var3;
         try {
            var3 = this.mDelegate;
         } catch (Throwable var23) {
            var10000 = var23;
            var10001 = false;
            break label176;
         }

         if (var3 != null) {
            try {
               SupportSQLiteCompat.Api16Impl.setWriteAheadLoggingEnabled(var3, var1);
            } catch (Throwable var22) {
               var10000 = var22;
               var10001 = false;
               break label176;
            }
         }

         label165:
         try {
            this.mWriteAheadLoggingEnabled = var1;
            return;
         } catch (Throwable var21) {
            var10000 = var21;
            var10001 = false;
            break label165;
         }
      }

      while(true) {
         Throwable var24 = var10000;

         try {
            throw var24;
         } catch (Throwable var20) {
            var10000 = var20;
            var10001 = false;
            continue;
         }
      }
   }

   static class OpenHelper extends SQLiteOpenHelper {
      final SupportSQLiteOpenHelper.Callback mCallback;
      final FrameworkSQLiteDatabase[] mDbRef;
      private boolean mMigrated;

      OpenHelper(Context var1, String var2, FrameworkSQLiteDatabase[] var3, SupportSQLiteOpenHelper.Callback var4) {
         super(var1, var2, (SQLiteDatabase.CursorFactory)null, var4.version, new DatabaseErrorHandler(var4, var3) {
            final SupportSQLiteOpenHelper.Callback val$callback;
            final FrameworkSQLiteDatabase[] val$dbRef;

            {
               this.val$callback = var1;
               this.val$dbRef = var2;
            }

            public void onCorruption(SQLiteDatabase var1) {
               this.val$callback.onCorruption(FrameworkSQLiteOpenHelper.OpenHelper.getWrappedDb(this.val$dbRef, var1));
            }
         });
         this.mCallback = var4;
         this.mDbRef = var3;
      }

      static FrameworkSQLiteDatabase getWrappedDb(FrameworkSQLiteDatabase[] var0, SQLiteDatabase var1) {
         FrameworkSQLiteDatabase var2 = var0[0];
         if (var2 == null || !var2.isDelegate(var1)) {
            var0[0] = new FrameworkSQLiteDatabase(var1);
         }

         return var0[0];
      }

      public void close() {
         synchronized(this){}

         try {
            super.close();
            this.mDbRef[0] = null;
         } finally {
            ;
         }

      }

      SupportSQLiteDatabase getReadableSupportDatabase() {
         synchronized(this){}

         FrameworkSQLiteDatabase var4;
         try {
            this.mMigrated = false;
            SQLiteDatabase var1 = super.getReadableDatabase();
            if (this.mMigrated) {
               this.close();
               SupportSQLiteDatabase var5 = this.getReadableSupportDatabase();
               return var5;
            }

            var4 = this.getWrappedDb(var1);
         } finally {
            ;
         }

         return var4;
      }

      FrameworkSQLiteDatabase getWrappedDb(SQLiteDatabase var1) {
         return getWrappedDb(this.mDbRef, var1);
      }

      SupportSQLiteDatabase getWritableSupportDatabase() {
         synchronized(this){}

         FrameworkSQLiteDatabase var4;
         try {
            this.mMigrated = false;
            SQLiteDatabase var1 = super.getWritableDatabase();
            if (this.mMigrated) {
               this.close();
               SupportSQLiteDatabase var5 = this.getWritableSupportDatabase();
               return var5;
            }

            var4 = this.getWrappedDb(var1);
         } finally {
            ;
         }

         return var4;
      }

      public void onConfigure(SQLiteDatabase var1) {
         this.mCallback.onConfigure(this.getWrappedDb(var1));
      }

      public void onCreate(SQLiteDatabase var1) {
         this.mCallback.onCreate(this.getWrappedDb(var1));
      }

      public void onDowngrade(SQLiteDatabase var1, int var2, int var3) {
         this.mMigrated = true;
         this.mCallback.onDowngrade(this.getWrappedDb(var1), var2, var3);
      }

      public void onOpen(SQLiteDatabase var1) {
         if (!this.mMigrated) {
            this.mCallback.onOpen(this.getWrappedDb(var1));
         }

      }

      public void onUpgrade(SQLiteDatabase var1, int var2, int var3) {
         this.mMigrated = true;
         this.mCallback.onUpgrade(this.getWrappedDb(var1), var2, var3);
      }
   }
}
