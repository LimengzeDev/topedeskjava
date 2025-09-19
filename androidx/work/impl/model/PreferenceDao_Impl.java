package androidx.work.impl.model;

import android.database.Cursor;
import android.os.CancellationSignal;
import androidx.lifecycle.LiveData;
import androidx.room.EntityInsertionAdapter;
import androidx.room.InvalidationTracker;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import java.util.concurrent.Callable;

public final class PreferenceDao_Impl implements PreferenceDao {
   private final RoomDatabase __db;
   private final EntityInsertionAdapter<Preference> __insertionAdapterOfPreference;

   public PreferenceDao_Impl(RoomDatabase var1) {
      this.__db = var1;
      this.__insertionAdapterOfPreference = new EntityInsertionAdapter<Preference>(this, var1) {
         final PreferenceDao_Impl this$0;

         {
            this.this$0 = var1;
         }

         public void bind(SupportSQLiteStatement var1, Preference var2) {
            if (var2.mKey == null) {
               var1.bindNull(1);
            } else {
               var1.bindString(1, var2.mKey);
            }

            if (var2.mValue == null) {
               var1.bindNull(2);
            } else {
               var1.bindLong(2, var2.mValue);
            }

         }

         public String createQuery() {
            return "INSERT OR REPLACE INTO `Preference` (`key`,`long_value`) VALUES (?,?)";
         }
      };
   }

   public Long getLongValue(String var1) {
      RoomSQLiteQuery var3 = RoomSQLiteQuery.acquire("SELECT long_value FROM Preference where `key`=?", 1);
      if (var1 == null) {
         var3.bindNull(1);
      } else {
         var3.bindString(1, var1);
      }

      this.__db.assertNotSuspendingTransaction();
      RoomDatabase var8 = this.__db;
      Object var2 = null;
      Cursor var4 = DBUtil.query(var8, var3, false, (CancellationSignal)null);
      Long var9 = (Long)var2;
      boolean var6 = false;

      label55: {
         try {
            var6 = true;
            if (!var4.moveToFirst()) {
               var6 = false;
               break label55;
            }

            if (!var4.isNull(0)) {
               var9 = var4.getLong(0);
               var6 = false;
               break label55;
            }

            var6 = false;
         } finally {
            if (var6) {
               var4.close();
               var3.release();
            }
         }

         var9 = (Long)var2;
      }

      var4.close();
      var3.release();
      return var9;
   }

   public LiveData<Long> getObservableLongValue(String var1) {
      RoomSQLiteQuery var2 = RoomSQLiteQuery.acquire("SELECT long_value FROM Preference where `key`=?", 1);
      if (var1 == null) {
         var2.bindNull(1);
      } else {
         var2.bindString(1, var1);
      }

      InvalidationTracker var3 = this.__db.getInvalidationTracker();
      Callable var4 = new Callable<Long>(this, var2) {
         final PreferenceDao_Impl this$0;
         final RoomSQLiteQuery val$_statement;

         {
            this.this$0 = var1;
            this.val$_statement = var2;
         }

         public Long call() throws Exception {
            RoomDatabase var3 = this.this$0.__db;
            RoomSQLiteQuery var1 = this.val$_statement;
            Object var2 = null;
            Cursor var8 = DBUtil.query(var3, var1, false, (CancellationSignal)null);
            Long var7 = (Long)var2;
            boolean var5 = false;

            label45: {
               try {
                  var5 = true;
                  if (!var8.moveToFirst()) {
                     var5 = false;
                     break label45;
                  }

                  if (!var8.isNull(0)) {
                     var7 = var8.getLong(0);
                     var5 = false;
                     break label45;
                  }

                  var5 = false;
               } finally {
                  if (var5) {
                     var8.close();
                  }
               }

               var7 = (Long)var2;
            }

            var8.close();
            return var7;
         }

         protected void finalize() {
            this.val$_statement.release();
         }
      };
      return var3.createLiveData(new String[]{"Preference"}, false, var4);
   }

   public void insertPreference(Preference var1) {
      this.__db.assertNotSuspendingTransaction();
      this.__db.beginTransaction();

      try {
         this.__insertionAdapterOfPreference.insert((Object)var1);
         this.__db.setTransactionSuccessful();
      } finally {
         this.__db.endTransaction();
      }

   }
}
