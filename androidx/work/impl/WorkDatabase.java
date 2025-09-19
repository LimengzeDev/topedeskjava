package androidx.work.impl;

import android.content.Context;
import androidx.room.Room;
import androidx.room.RoomDatabase;
import androidx.sqlite.db.SupportSQLiteDatabase;
import androidx.sqlite.db.SupportSQLiteOpenHelper;
import androidx.sqlite.db.framework.FrameworkSQLiteOpenHelperFactory;
import androidx.work.impl.model.DependencyDao;
import androidx.work.impl.model.PreferenceDao;
import androidx.work.impl.model.SystemIdInfoDao;
import androidx.work.impl.model.WorkNameDao;
import androidx.work.impl.model.WorkProgressDao;
import androidx.work.impl.model.WorkSpecDao;
import androidx.work.impl.model.WorkTagDao;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;

public abstract class WorkDatabase extends RoomDatabase {
   private static final String PRUNE_SQL_FORMAT_PREFIX = "DELETE FROM workspec WHERE state IN (2, 3, 5) AND (period_start_time + minimum_retention_duration) < ";
   private static final String PRUNE_SQL_FORMAT_SUFFIX = " AND (SELECT COUNT(*)=0 FROM dependency WHERE     prerequisite_id=id AND     work_spec_id NOT IN         (SELECT id FROM workspec WHERE state IN (2, 3, 5)))";
   private static final long PRUNE_THRESHOLD_MILLIS;

   static {
      PRUNE_THRESHOLD_MILLIS = TimeUnit.DAYS.toMillis(7L);
   }

   public static WorkDatabase create(Context var0, Executor var1, boolean var2) {
      Class var3 = WorkDatabase.class;
      RoomDatabase.Builder var4;
      if (var2) {
         var4 = Room.inMemoryDatabaseBuilder(var0, var3).allowMainThreadQueries();
      } else {
         var4 = Room.databaseBuilder(var0, var3, WorkDatabasePathHelper.getWorkDatabaseName());
         var4.openHelperFactory(new SupportSQLiteOpenHelper.Factory(var0) {
            final Context val$context;

            {
               this.val$context = var1;
            }

            public SupportSQLiteOpenHelper create(SupportSQLiteOpenHelper.Configuration var1) {
               SupportSQLiteOpenHelper.Configuration.Builder var2 = SupportSQLiteOpenHelper.Configuration.builder(this.val$context);
               var2.name(var1.name).callback(var1.callback).noBackupDirectory(true);
               return (new FrameworkSQLiteOpenHelperFactory()).create(var2.build());
            }
         });
      }

      return (WorkDatabase)var4.setQueryExecutor(var1).addCallback(generateCleanupCallback()).addMigrations(WorkDatabaseMigrations.MIGRATION_1_2).addMigrations(new WorkDatabaseMigrations.RescheduleMigration(var0, 2, 3)).addMigrations(WorkDatabaseMigrations.MIGRATION_3_4).addMigrations(WorkDatabaseMigrations.MIGRATION_4_5).addMigrations(new WorkDatabaseMigrations.RescheduleMigration(var0, 5, 6)).addMigrations(WorkDatabaseMigrations.MIGRATION_6_7).addMigrations(WorkDatabaseMigrations.MIGRATION_7_8).addMigrations(WorkDatabaseMigrations.MIGRATION_8_9).addMigrations(new WorkDatabaseMigrations.WorkMigration9To10(var0)).addMigrations(new WorkDatabaseMigrations.RescheduleMigration(var0, 10, 11)).fallbackToDestructiveMigration().build();
   }

   static RoomDatabase.Callback generateCleanupCallback() {
      return new RoomDatabase.Callback() {
         public void onOpen(SupportSQLiteDatabase var1) {
            super.onOpen(var1);
            var1.beginTransaction();

            try {
               var1.execSQL(WorkDatabase.getPruneSQL());
               var1.setTransactionSuccessful();
            } finally {
               var1.endTransaction();
            }

         }
      };
   }

   static long getPruneDate() {
      return System.currentTimeMillis() - PRUNE_THRESHOLD_MILLIS;
   }

   static String getPruneSQL() {
      StringBuilder var0 = new StringBuilder();
      var0.append("DELETE FROM workspec WHERE state IN (2, 3, 5) AND (period_start_time + minimum_retention_duration) < ");
      var0.append(getPruneDate());
      var0.append(" AND (SELECT COUNT(*)=0 FROM dependency WHERE     prerequisite_id=id AND     work_spec_id NOT IN         (SELECT id FROM workspec WHERE state IN (2, 3, 5)))");
      return var0.toString();
   }

   public abstract DependencyDao dependencyDao();

   public abstract PreferenceDao preferenceDao();

   public abstract SystemIdInfoDao systemIdInfoDao();

   public abstract WorkNameDao workNameDao();

   public abstract WorkProgressDao workProgressDao();

   public abstract WorkSpecDao workSpecDao();

   public abstract WorkTagDao workTagDao();
}
