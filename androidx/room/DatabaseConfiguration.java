package androidx.room;

import android.content.Context;
import android.content.Intent;
import androidx.room.migration.AutoMigrationSpec;
import androidx.sqlite.db.SupportSQLiteOpenHelper;
import java.io.File;
import java.io.InputStream;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;

public class DatabaseConfiguration {
   public final boolean allowDestructiveMigrationOnDowngrade;
   public final boolean allowMainThreadQueries;
   public final List<AutoMigrationSpec> autoMigrationSpecs;
   public final List<RoomDatabase.Callback> callbacks;
   public final Context context;
   public final String copyFromAssetPath;
   public final File copyFromFile;
   public final Callable<InputStream> copyFromInputStream;
   public final RoomDatabase.JournalMode journalMode;
   private final Set<Integer> mMigrationNotRequiredFrom;
   public final RoomDatabase.MigrationContainer migrationContainer;
   public final boolean multiInstanceInvalidation;
   public final Intent multiInstanceInvalidationServiceIntent;
   public final String name;
   public final RoomDatabase.PrepackagedDatabaseCallback prepackagedDatabaseCallback;
   public final Executor queryExecutor;
   public final boolean requireMigration;
   public final SupportSQLiteOpenHelper.Factory sqliteOpenHelperFactory;
   public final Executor transactionExecutor;
   public final List<Object> typeConverters;

   public DatabaseConfiguration(Context var1, String var2, SupportSQLiteOpenHelper.Factory var3, RoomDatabase.MigrationContainer var4, List<RoomDatabase.Callback> var5, boolean var6, RoomDatabase.JournalMode var7, Executor var8, Executor var9, Intent var10, boolean var11, boolean var12, Set<Integer> var13, String var14, File var15, Callable<InputStream> var16, RoomDatabase.PrepackagedDatabaseCallback var17, List<Object> var18, List<AutoMigrationSpec> var19) {
      this.sqliteOpenHelperFactory = var3;
      this.context = var1;
      this.name = var2;
      this.migrationContainer = var4;
      this.callbacks = var5;
      this.allowMainThreadQueries = var6;
      this.journalMode = var7;
      this.queryExecutor = var8;
      this.transactionExecutor = var9;
      this.multiInstanceInvalidationServiceIntent = var10;
      if (var10 != null) {
         var6 = true;
      } else {
         var6 = false;
      }

      this.multiInstanceInvalidation = var6;
      this.requireMigration = var11;
      this.allowDestructiveMigrationOnDowngrade = var12;
      this.mMigrationNotRequiredFrom = var13;
      this.copyFromAssetPath = var14;
      this.copyFromFile = var15;
      this.copyFromInputStream = var16;
      this.prepackagedDatabaseCallback = var17;
      if (var18 == null) {
         var18 = Collections.emptyList();
      }

      this.typeConverters = var18;
      List var20;
      if (var19 == null) {
         var20 = Collections.emptyList();
      } else {
         var20 = var19;
      }

      this.autoMigrationSpecs = var20;
   }

   @Deprecated
   public DatabaseConfiguration(Context var1, String var2, SupportSQLiteOpenHelper.Factory var3, RoomDatabase.MigrationContainer var4, List<RoomDatabase.Callback> var5, boolean var6, RoomDatabase.JournalMode var7, Executor var8, Executor var9, boolean var10, boolean var11, boolean var12, Set<Integer> var13) {
      this(var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11, var12, var13, (String)null, (File)null, (Callable)null, (RoomDatabase.PrepackagedDatabaseCallback)null, (List)null, (List)null);
   }

   @Deprecated
   public DatabaseConfiguration(Context var1, String var2, SupportSQLiteOpenHelper.Factory var3, RoomDatabase.MigrationContainer var4, List<RoomDatabase.Callback> var5, boolean var6, RoomDatabase.JournalMode var7, Executor var8, Executor var9, boolean var10, boolean var11, boolean var12, Set<Integer> var13, String var14, File var15) {
      this(var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11, var12, var13, var14, var15, (Callable)null, (RoomDatabase.PrepackagedDatabaseCallback)null, (List)null, (List)null);
   }

   @Deprecated
   public DatabaseConfiguration(Context var1, String var2, SupportSQLiteOpenHelper.Factory var3, RoomDatabase.MigrationContainer var4, List<RoomDatabase.Callback> var5, boolean var6, RoomDatabase.JournalMode var7, Executor var8, Executor var9, boolean var10, boolean var11, boolean var12, Set<Integer> var13, String var14, File var15, Callable<InputStream> var16) {
      this(var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11, var12, var13, var14, var15, var16, (RoomDatabase.PrepackagedDatabaseCallback)null, (List)null, (List)null);
   }

   @Deprecated
   public DatabaseConfiguration(Context var1, String var2, SupportSQLiteOpenHelper.Factory var3, RoomDatabase.MigrationContainer var4, List<RoomDatabase.Callback> var5, boolean var6, RoomDatabase.JournalMode var7, Executor var8, Executor var9, boolean var10, boolean var11, boolean var12, Set<Integer> var13, String var14, File var15, Callable<InputStream> var16, RoomDatabase.PrepackagedDatabaseCallback var17) {
      this(var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11, var12, var13, var14, var15, var16, var17, (List)null, (List)null);
   }

   @Deprecated
   public DatabaseConfiguration(Context var1, String var2, SupportSQLiteOpenHelper.Factory var3, RoomDatabase.MigrationContainer var4, List<RoomDatabase.Callback> var5, boolean var6, RoomDatabase.JournalMode var7, Executor var8, Executor var9, boolean var10, boolean var11, boolean var12, Set<Integer> var13, String var14, File var15, Callable<InputStream> var16, RoomDatabase.PrepackagedDatabaseCallback var17, List<Object> var18) {
      this(var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11, var12, var13, var14, var15, var16, var17, var18, (List)null);
   }

   @Deprecated
   public DatabaseConfiguration(Context var1, String var2, SupportSQLiteOpenHelper.Factory var3, RoomDatabase.MigrationContainer var4, List<RoomDatabase.Callback> var5, boolean var6, RoomDatabase.JournalMode var7, Executor var8, Executor var9, boolean var10, boolean var11, boolean var12, Set<Integer> var13, String var14, File var15, Callable<InputStream> var16, RoomDatabase.PrepackagedDatabaseCallback var17, List<Object> var18, List<AutoMigrationSpec> var19) {
      Intent var20;
      if (var10) {
         var20 = new Intent(var1, MultiInstanceInvalidationService.class);
      } else {
         var20 = null;
      }

      this(var1, var2, var3, var4, var5, var6, var7, var8, var9, var20, var11, var12, var13, var14, var15, var16, var17, var18, var19);
   }

   @Deprecated
   public DatabaseConfiguration(Context var1, String var2, SupportSQLiteOpenHelper.Factory var3, RoomDatabase.MigrationContainer var4, List<RoomDatabase.Callback> var5, boolean var6, RoomDatabase.JournalMode var7, Executor var8, boolean var9, Set<Integer> var10) {
      this(var1, var2, var3, var4, var5, var6, var7, var8, var8, false, var9, false, var10, (String)null, (File)null, (Callable)null, (RoomDatabase.PrepackagedDatabaseCallback)null, (List)null, (List)null);
   }

   public boolean isMigrationRequired(int var1, int var2) {
      boolean var4 = true;
      boolean var6;
      if (var1 > var2) {
         var6 = true;
      } else {
         var6 = false;
      }

      if (var6 && this.allowDestructiveMigrationOnDowngrade) {
         return false;
      } else {
         boolean var3;
         if (this.requireMigration) {
            Set var5 = this.mMigrationNotRequiredFrom;
            var3 = var4;
            if (var5 == null) {
               return var3;
            }

            if (!var5.contains(var1)) {
               var3 = var4;
               return var3;
            }
         }

         var3 = false;
         return var3;
      }
   }

   @Deprecated
   public boolean isMigrationRequiredFrom(int var1) {
      return this.isMigrationRequired(var1, var1 + 1);
   }
}
