package androidx.work.impl.model;

import android.database.Cursor;
import android.os.CancellationSignal;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import java.util.ArrayList;
import java.util.List;

public final class DependencyDao_Impl implements DependencyDao {
   private final RoomDatabase __db;
   private final EntityInsertionAdapter<Dependency> __insertionAdapterOfDependency;

   public DependencyDao_Impl(RoomDatabase var1) {
      this.__db = var1;
      this.__insertionAdapterOfDependency = new EntityInsertionAdapter<Dependency>(this, var1) {
         final DependencyDao_Impl this$0;

         {
            this.this$0 = var1;
         }

         public void bind(SupportSQLiteStatement var1, Dependency var2) {
            if (var2.workSpecId == null) {
               var1.bindNull(1);
            } else {
               var1.bindString(1, var2.workSpecId);
            }

            if (var2.prerequisiteId == null) {
               var1.bindNull(2);
            } else {
               var1.bindString(2, var2.prerequisiteId);
            }

         }

         public String createQuery() {
            return "INSERT OR IGNORE INTO `Dependency` (`work_spec_id`,`prerequisite_id`) VALUES (?,?)";
         }
      };
   }

   public List<String> getDependentWorkIds(String var1) {
      RoomSQLiteQuery var2 = RoomSQLiteQuery.acquire("SELECT work_spec_id FROM dependency WHERE prerequisite_id=?", 1);
      if (var1 == null) {
         var2.bindNull(1);
      } else {
         var2.bindString(1, var1);
      }

      this.__db.assertNotSuspendingTransaction();
      Cursor var10 = DBUtil.query(this.__db, var2, false, (CancellationSignal)null);

      ArrayList var3;
      label93: {
         Throwable var10000;
         label92: {
            boolean var10001;
            try {
               var3 = new ArrayList(var10.getCount());
            } catch (Throwable var9) {
               var10000 = var9;
               var10001 = false;
               break label92;
            }

            while(true) {
               try {
                  if (!var10.moveToNext()) {
                     break label93;
                  }

                  var3.add(var10.getString(0));
               } catch (Throwable var8) {
                  var10000 = var8;
                  var10001 = false;
                  break;
               }
            }
         }

         Throwable var11 = var10000;
         var10.close();
         var2.release();
         throw var11;
      }

      var10.close();
      var2.release();
      return var3;
   }

   public List<String> getPrerequisites(String var1) {
      RoomSQLiteQuery var2 = RoomSQLiteQuery.acquire("SELECT prerequisite_id FROM dependency WHERE work_spec_id=?", 1);
      if (var1 == null) {
         var2.bindNull(1);
      } else {
         var2.bindString(1, var1);
      }

      this.__db.assertNotSuspendingTransaction();
      Cursor var10 = DBUtil.query(this.__db, var2, false, (CancellationSignal)null);

      ArrayList var3;
      label93: {
         Throwable var10000;
         label92: {
            boolean var10001;
            try {
               var3 = new ArrayList(var10.getCount());
            } catch (Throwable var9) {
               var10000 = var9;
               var10001 = false;
               break label92;
            }

            while(true) {
               try {
                  if (!var10.moveToNext()) {
                     break label93;
                  }

                  var3.add(var10.getString(0));
               } catch (Throwable var8) {
                  var10000 = var8;
                  var10001 = false;
                  break;
               }
            }
         }

         Throwable var11 = var10000;
         var10.close();
         var2.release();
         throw var11;
      }

      var10.close();
      var2.release();
      return var3;
   }

   public boolean hasCompletedAllPrerequisites(String var1) {
      boolean var4 = true;
      RoomSQLiteQuery var5 = RoomSQLiteQuery.acquire("SELECT COUNT(*)=0 FROM dependency WHERE work_spec_id=? AND prerequisite_id IN (SELECT id FROM workspec WHERE state!=2)", 1);
      if (var1 == null) {
         var5.bindNull(1);
      } else {
         var5.bindString(1, var1);
      }

      this.__db.assertNotSuspendingTransaction();
      RoomDatabase var10 = this.__db;
      boolean var3 = false;
      Cursor var6 = DBUtil.query(var10, var5, false, (CancellationSignal)null);
      boolean var8 = false;

      label52: {
         int var2;
         try {
            var8 = true;
            if (!var6.moveToFirst()) {
               var8 = false;
               break label52;
            }

            var2 = var6.getInt(0);
            var8 = false;
         } finally {
            if (var8) {
               var6.close();
               var5.release();
            }
         }

         if (var2 != 0) {
            var3 = var4;
         } else {
            var3 = false;
         }
      }

      var6.close();
      var5.release();
      return var3;
   }

   public boolean hasDependents(String var1) {
      boolean var4 = true;
      RoomSQLiteQuery var5 = RoomSQLiteQuery.acquire("SELECT COUNT(*)>0 FROM dependency WHERE prerequisite_id=?", 1);
      if (var1 == null) {
         var5.bindNull(1);
      } else {
         var5.bindString(1, var1);
      }

      this.__db.assertNotSuspendingTransaction();
      RoomDatabase var10 = this.__db;
      boolean var3 = false;
      Cursor var6 = DBUtil.query(var10, var5, false, (CancellationSignal)null);
      boolean var8 = false;

      label52: {
         int var2;
         try {
            var8 = true;
            if (!var6.moveToFirst()) {
               var8 = false;
               break label52;
            }

            var2 = var6.getInt(0);
            var8 = false;
         } finally {
            if (var8) {
               var6.close();
               var5.release();
            }
         }

         if (var2 != 0) {
            var3 = var4;
         } else {
            var3 = false;
         }
      }

      var6.close();
      var5.release();
      return var3;
   }

   public void insertDependency(Dependency var1) {
      this.__db.assertNotSuspendingTransaction();
      this.__db.beginTransaction();

      try {
         this.__insertionAdapterOfDependency.insert((Object)var1);
         this.__db.setTransactionSuccessful();
      } finally {
         this.__db.endTransaction();
      }

   }
}
