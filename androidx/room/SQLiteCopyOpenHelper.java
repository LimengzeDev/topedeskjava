package androidx.room;

import android.content.Context;
import androidx.room.util.DBUtil;
import androidx.room.util.FileUtil;
import androidx.sqlite.db.SupportSQLiteDatabase;
import androidx.sqlite.db.SupportSQLiteOpenHelper;
import androidx.sqlite.db.framework.FrameworkSQLiteOpenHelperFactory;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.channels.Channels;
import java.nio.channels.ReadableByteChannel;
import java.util.concurrent.Callable;

class SQLiteCopyOpenHelper implements SupportSQLiteOpenHelper, DelegatingOpenHelper {
   private final Context mContext;
   private final String mCopyFromAssetPath;
   private final File mCopyFromFile;
   private final Callable<InputStream> mCopyFromInputStream;
   private DatabaseConfiguration mDatabaseConfiguration;
   private final int mDatabaseVersion;
   private final SupportSQLiteOpenHelper mDelegate;
   private boolean mVerified;

   SQLiteCopyOpenHelper(Context var1, String var2, File var3, Callable<InputStream> var4, int var5, SupportSQLiteOpenHelper var6) {
      this.mContext = var1;
      this.mCopyFromAssetPath = var2;
      this.mCopyFromFile = var3;
      this.mCopyFromInputStream = var4;
      this.mDatabaseVersion = var5;
      this.mDelegate = var6;
   }

   private void copyDatabaseFile(File var1, boolean var2) throws IOException {
      Object var3;
      if (this.mCopyFromAssetPath != null) {
         var3 = Channels.newChannel(this.mContext.getAssets().open(this.mCopyFromAssetPath));
      } else if (this.mCopyFromFile != null) {
         var3 = (new FileInputStream(this.mCopyFromFile)).getChannel();
      } else {
         Callable var6 = this.mCopyFromInputStream;
         if (var6 == null) {
            throw new IllegalStateException("copyFromAssetPath, copyFromFile and copyFromInputStream are all null!");
         }

         InputStream var7;
         try {
            var7 = (InputStream)var6.call();
         } catch (Exception var5) {
            throw new IOException("inputStreamCallable exception on call", var5);
         }

         var3 = Channels.newChannel(var7);
      }

      File var4 = File.createTempFile("room-copy-helper", ".tmp", this.mContext.getCacheDir());
      var4.deleteOnExit();
      FileUtil.copy((ReadableByteChannel)var3, (new FileOutputStream(var4)).getChannel());
      File var8 = var1.getParentFile();
      StringBuilder var9;
      if (var8 != null && !var8.exists() && !var8.mkdirs()) {
         var9 = new StringBuilder();
         var9.append("Failed to create directories for ");
         var9.append(var1.getAbsolutePath());
         throw new IOException(var9.toString());
      } else {
         this.dispatchOnOpenPrepackagedDatabase(var4, var2);
         if (!var4.renameTo(var1)) {
            var9 = new StringBuilder();
            var9.append("Failed to move intermediate file (");
            var9.append(var4.getAbsolutePath());
            var9.append(") to destination (");
            var9.append(var1.getAbsolutePath());
            var9.append(").");
            throw new IOException(var9.toString());
         }
      }
   }

   private SupportSQLiteOpenHelper createFrameworkOpenHelper(File var1) {
      int var2;
      try {
         var2 = DBUtil.readVersion(var1);
      } catch (IOException var3) {
         throw new RuntimeException("Malformed database file, unable to read version.", var3);
      }

      return (new FrameworkSQLiteOpenHelperFactory()).create(SupportSQLiteOpenHelper.Configuration.builder(this.mContext).name(var1.getAbsolutePath()).callback(new SupportSQLiteOpenHelper.Callback(this, Math.max(var2, 1)) {
         final SQLiteCopyOpenHelper this$0;

         {
            this.this$0 = var1;
         }

         public void onCreate(SupportSQLiteDatabase var1) {
         }

         public void onOpen(SupportSQLiteDatabase var1) {
            if (this.version < 1) {
               var1.setVersion(this.version);
            }

         }

         public void onUpgrade(SupportSQLiteDatabase var1, int var2, int var3) {
         }
      }).build());
   }

   private void dispatchOnOpenPrepackagedDatabase(File var1, boolean var2) {
      DatabaseConfiguration var3 = this.mDatabaseConfiguration;
      if (var3 != null && var3.prepackagedDatabaseCallback != null) {
         SupportSQLiteOpenHelper var18;
         label121: {
            Throwable var10000;
            label120: {
               var18 = this.createFrameworkOpenHelper(var1);
               SupportSQLiteDatabase var16;
               boolean var10001;
               if (var2) {
                  try {
                     var16 = var18.getWritableDatabase();
                  } catch (Throwable var15) {
                     var10000 = var15;
                     var10001 = false;
                     break label120;
                  }
               } else {
                  try {
                     var16 = var18.getReadableDatabase();
                  } catch (Throwable var14) {
                     var10000 = var14;
                     var10001 = false;
                     break label120;
                  }
               }

               label114:
               try {
                  this.mDatabaseConfiguration.prepackagedDatabaseCallback.onOpenPrepackagedDatabase(var16);
                  break label121;
               } catch (Throwable var13) {
                  var10000 = var13;
                  var10001 = false;
                  break label114;
               }
            }

            Throwable var17 = var10000;
            var18.close();
            throw var17;
         }

         var18.close();
      }
   }

   private void verifyDatabaseFile(boolean param1) {
      // $FF: Couldn't be decompiled
   }

   public void close() {
      synchronized(this){}

      try {
         this.mDelegate.close();
         this.mVerified = false;
      } finally {
         ;
      }

   }

   public String getDatabaseName() {
      return this.mDelegate.getDatabaseName();
   }

   public SupportSQLiteOpenHelper getDelegate() {
      return this.mDelegate;
   }

   public SupportSQLiteDatabase getReadableDatabase() {
      synchronized(this){}

      SupportSQLiteDatabase var1;
      try {
         if (!this.mVerified) {
            this.verifyDatabaseFile(false);
            this.mVerified = true;
         }

         var1 = this.mDelegate.getReadableDatabase();
      } finally {
         ;
      }

      return var1;
   }

   public SupportSQLiteDatabase getWritableDatabase() {
      synchronized(this){}

      SupportSQLiteDatabase var1;
      try {
         if (!this.mVerified) {
            this.verifyDatabaseFile(true);
            this.mVerified = true;
         }

         var1 = this.mDelegate.getWritableDatabase();
      } finally {
         ;
      }

      return var1;
   }

   void setDatabaseConfiguration(DatabaseConfiguration var1) {
      this.mDatabaseConfiguration = var1;
   }

   public void setWriteAheadLoggingEnabled(boolean var1) {
      this.mDelegate.setWriteAheadLoggingEnabled(var1);
   }
}
