package androidx.work.impl.model;

import android.database.Cursor;
import android.os.CancellationSignal;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.SharedSQLiteStatement;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;

public final class SystemIdInfoDao_Impl implements SystemIdInfoDao {
   private final RoomDatabase __db;
   private final EntityInsertionAdapter<SystemIdInfo> __insertionAdapterOfSystemIdInfo;
   private final SharedSQLiteStatement __preparedStmtOfRemoveSystemIdInfo;

   public SystemIdInfoDao_Impl(RoomDatabase var1) {
      this.__db = var1;
      this.__insertionAdapterOfSystemIdInfo = new EntityInsertionAdapter<SystemIdInfo>(this, var1) {
         final SystemIdInfoDao_Impl this$0;

         {
            this.this$0 = var1;
         }

         public void bind(SupportSQLiteStatement var1, SystemIdInfo var2) {
            if (var2.workSpecId == null) {
               var1.bindNull(1);
            } else {
               var1.bindString(1, var2.workSpecId);
            }

            var1.bindLong(2, (long)var2.systemId);
         }

         public String createQuery() {
            return "INSERT OR REPLACE INTO `SystemIdInfo` (`work_spec_id`,`system_id`) VALUES (?,?)";
         }
      };
      this.__preparedStmtOfRemoveSystemIdInfo = new SharedSQLiteStatement(this, var1) {
         final SystemIdInfoDao_Impl this$0;

         {
            this.this$0 = var1;
         }

         public String createQuery() {
            return "DELETE FROM SystemIdInfo where work_spec_id=?";
         }
      };
   }

   public SystemIdInfo getSystemIdInfo(String var1) {
      RoomSQLiteQuery var4 = RoomSQLiteQuery.acquire("SELECT `SystemIdInfo`.`work_spec_id` AS `work_spec_id`, `SystemIdInfo`.`system_id` AS `system_id` FROM SystemIdInfo WHERE work_spec_id=?", 1);
      if (var1 == null) {
         var4.bindNull(1);
      } else {
         var4.bindString(1, var1);
      }

      this.__db.assertNotSuspendingTransaction();
      RoomDatabase var5 = this.__db;
      SystemIdInfo var8 = null;
      Cursor var9 = DBUtil.query(var5, var4, false, (CancellationSignal)null);

      try {
         int var3 = CursorUtil.getColumnIndexOrThrow(var9, "work_spec_id");
         int var2 = CursorUtil.getColumnIndexOrThrow(var9, "system_id");
         if (var9.moveToFirst()) {
            var8 = new SystemIdInfo(var9.getString(var3), var9.getInt(var2));
         }
      } finally {
         var9.close();
         var4.release();
      }

      return var8;
   }

   public void insertSystemIdInfo(SystemIdInfo var1) {
      this.__db.assertNotSuspendingTransaction();
      this.__db.beginTransaction();

      try {
         this.__insertionAdapterOfSystemIdInfo.insert((Object)var1);
         this.__db.setTransactionSuccessful();
      } finally {
         this.__db.endTransaction();
      }

   }

   public void removeSystemIdInfo(String var1) {
      this.__db.assertNotSuspendingTransaction();
      SupportSQLiteStatement var2 = this.__preparedStmtOfRemoveSystemIdInfo.acquire();
      if (var1 == null) {
         var2.bindNull(1);
      } else {
         var2.bindString(1, var1);
      }

      this.__db.beginTransaction();

      try {
         var2.executeUpdateDelete();
         this.__db.setTransactionSuccessful();
      } finally {
         this.__db.endTransaction();
         this.__preparedStmtOfRemoveSystemIdInfo.release(var2);
      }

   }
}
