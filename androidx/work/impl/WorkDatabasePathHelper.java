package androidx.work.impl;

import android.content.Context;
import android.os.Build.VERSION;
import androidx.work.Logger;
import java.io.File;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

public class WorkDatabasePathHelper {
   private static final String[] DATABASE_EXTRA_FILES = new String[]{"-journal", "-shm", "-wal"};
   private static final String TAG = Logger.tagWithPrefix("WrkDbPathHelper");
   private static final String WORK_DATABASE_NAME = "androidx.work.workdb";

   private WorkDatabasePathHelper() {
   }

   public static File getDatabasePath(Context var0) {
      return VERSION.SDK_INT < 23 ? getDefaultDatabasePath(var0) : getNoBackupPath(var0, "androidx.work.workdb");
   }

   public static File getDefaultDatabasePath(Context var0) {
      return var0.getDatabasePath("androidx.work.workdb");
   }

   private static File getNoBackupPath(Context var0, String var1) {
      return new File(var0.getNoBackupFilesDir(), var1);
   }

   public static String getWorkDatabaseName() {
      return "androidx.work.workdb";
   }

   public static void migrateDatabase(Context var0) {
      File var1 = getDefaultDatabasePath(var0);
      if (VERSION.SDK_INT >= 23 && var1.exists()) {
         Logger.get().debug(TAG, "Migrating WorkDatabase to the no-backup directory");
         Map var2 = migrationPaths(var0);
         Iterator var7 = var2.keySet().iterator();

         while(var7.hasNext()) {
            File var4 = (File)var7.next();
            File var5 = (File)var2.get(var4);
            if (var4.exists() && var5 != null) {
               if (var5.exists()) {
                  String var3 = String.format("Over-writing contents of %s", var5);
                  Logger.get().warning(TAG, var3);
               }

               String var6;
               if (var4.renameTo(var5)) {
                  var6 = String.format("Migrated %s to %s", var4, var5);
               } else {
                  var6 = String.format("Renaming %s to %s failed", var4, var5);
               }

               Logger.get().debug(TAG, var6);
            }
         }
      }

   }

   public static Map<File, File> migrationPaths(Context var0) {
      HashMap var4 = new HashMap();
      if (VERSION.SDK_INT >= 23) {
         File var3 = getDefaultDatabasePath(var0);
         File var9 = getDatabasePath(var0);
         var4.put(var3, var9);
         String[] var5 = DATABASE_EXTRA_FILES;
         int var2 = var5.length;

         for(int var1 = 0; var1 < var2; ++var1) {
            String var6 = var5[var1];
            StringBuilder var7 = new StringBuilder();
            var7.append(var3.getPath());
            var7.append(var6);
            File var8 = new File(var7.toString());
            var7 = new StringBuilder();
            var7.append(var9.getPath());
            var7.append(var6);
            var4.put(var8, new File(var7.toString()));
         }
      }

      return var4;
   }
}
