package androidx.work.impl.model;

import android.database.Cursor;
import android.os.CancellationSignal;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.SharedSQLiteStatement;
import androidx.room.util.DBUtil;
import androidx.room.util.StringUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import androidx.work.Data;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public final class WorkProgressDao_Impl implements WorkProgressDao {
   private final RoomDatabase __db;
   private final EntityInsertionAdapter<WorkProgress> __insertionAdapterOfWorkProgress;
   private final SharedSQLiteStatement __preparedStmtOfDelete;
   private final SharedSQLiteStatement __preparedStmtOfDeleteAll;

   public WorkProgressDao_Impl(RoomDatabase var1) {
      this.__db = var1;
      this.__insertionAdapterOfWorkProgress = new EntityInsertionAdapter<WorkProgress>(this, var1) {
         final WorkProgressDao_Impl this$0;

         {
            this.this$0 = var1;
         }

         public void bind(SupportSQLiteStatement var1, WorkProgress var2) {
            if (var2.mWorkSpecId == null) {
               var1.bindNull(1);
            } else {
               var1.bindString(1, var2.mWorkSpecId);
            }

            byte[] var3 = Data.toByteArray(var2.mProgress);
            if (var3 == null) {
               var1.bindNull(2);
            } else {
               var1.bindBlob(2, var3);
            }

         }

         public String createQuery() {
            return "INSERT OR REPLACE INTO `WorkProgress` (`work_spec_id`,`progress`) VALUES (?,?)";
         }
      };
      this.__preparedStmtOfDelete = new SharedSQLiteStatement(this, var1) {
         final WorkProgressDao_Impl this$0;

         {
            this.this$0 = var1;
         }

         public String createQuery() {
            return "DELETE from WorkProgress where work_spec_id=?";
         }
      };
      this.__preparedStmtOfDeleteAll = new SharedSQLiteStatement(this, var1) {
         final WorkProgressDao_Impl this$0;

         {
            this.this$0 = var1;
         }

         public String createQuery() {
            return "DELETE FROM WorkProgress";
         }
      };
   }

   public void delete(String var1) {
      this.__db.assertNotSuspendingTransaction();
      SupportSQLiteStatement var2 = this.__preparedStmtOfDelete.acquire();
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
         this.__preparedStmtOfDelete.release(var2);
      }

   }

   public void deleteAll() {
      this.__db.assertNotSuspendingTransaction();
      SupportSQLiteStatement var1 = this.__preparedStmtOfDeleteAll.acquire();
      this.__db.beginTransaction();

      try {
         var1.executeUpdateDelete();
         this.__db.setTransactionSuccessful();
      } finally {
         this.__db.endTransaction();
         this.__preparedStmtOfDeleteAll.release(var1);
      }

   }

   public Data getProgressForWorkSpecId(String var1) {
      RoomSQLiteQuery var2 = RoomSQLiteQuery.acquire("SELECT progress FROM WorkProgress WHERE work_spec_id=?", 1);
      if (var1 == null) {
         var2.bindNull(1);
      } else {
         var2.bindString(1, var1);
      }

      this.__db.assertNotSuspendingTransaction();
      RoomDatabase var3 = this.__db;
      Data var6 = null;
      Cursor var7 = DBUtil.query(var3, var2, false, (CancellationSignal)null);

      try {
         if (var7.moveToFirst()) {
            var6 = Data.fromByteArray(var7.getBlob(0));
         }
      } finally {
         var7.close();
         var2.release();
      }

      return var6;
   }

   public List<Data> getProgressForWorkSpecIds(List<String> var1) {
      StringBuilder var3 = StringUtil.newStringBuilder();
      var3.append("SELECT progress FROM WorkProgress WHERE work_spec_id IN (");
      int var2 = var1.size();
      StringUtil.appendPlaceholders(var3, var2);
      var3.append(")");
      RoomSQLiteQuery var13 = RoomSQLiteQuery.acquire(var3.toString(), var2 + 0);
      Iterator var4 = var1.iterator();

      for(var2 = 1; var4.hasNext(); ++var2) {
         String var11 = (String)var4.next();
         if (var11 == null) {
            var13.bindNull(var2);
         } else {
            var13.bindString(var2, var11);
         }
      }

      this.__db.assertNotSuspendingTransaction();
      Cursor var12 = DBUtil.query(this.__db, var13, false, (CancellationSignal)null);

      ArrayList var14;
      label116: {
         Throwable var10000;
         label115: {
            boolean var10001;
            try {
               var14 = new ArrayList(var12.getCount());
            } catch (Throwable var10) {
               var10000 = var10;
               var10001 = false;
               break label115;
            }

            while(true) {
               try {
                  if (!var12.moveToNext()) {
                     break label116;
                  }

                  var14.add(Data.fromByteArray(var12.getBlob(0)));
               } catch (Throwable var9) {
                  var10000 = var9;
                  var10001 = false;
                  break;
               }
            }
         }

         Throwable var15 = var10000;
         var12.close();
         var13.release();
         throw var15;
      }

      var12.close();
      var13.release();
      return var14;
   }

   public void insert(WorkProgress var1) {
      this.__db.assertNotSuspendingTransaction();
      this.__db.beginTransaction();

      try {
         this.__insertionAdapterOfWorkProgress.insert((Object)var1);
         this.__db.setTransactionSuccessful();
      } finally {
         this.__db.endTransaction();
      }

   }
}
