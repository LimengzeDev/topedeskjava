package androidx.work.impl.utils;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.arch.core.util.Function;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Transformations;
import androidx.sqlite.db.SupportSQLiteDatabase;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.model.Preference;

public class PreferenceUtils {
   public static final String KEY_LAST_CANCEL_ALL_TIME_MS = "last_cancel_all_time_ms";
   public static final String KEY_RESCHEDULE_NEEDED = "reschedule_needed";
   public static final String PREFERENCES_FILE_NAME = "androidx.work.util.preferences";
   private final WorkDatabase mWorkDatabase;

   public PreferenceUtils(WorkDatabase var1) {
      this.mWorkDatabase = var1;
   }

   public static void migrateLegacyPreferences(Context var0, SupportSQLiteDatabase var1) {
      SharedPreferences var8 = var0.getSharedPreferences("androidx.work.util.preferences", 0);
      if (var8.contains("reschedule_needed") || var8.contains("last_cancel_all_time_ms")) {
         long var2 = 0L;
         long var4 = var8.getLong("last_cancel_all_time_ms", 0L);
         if (var8.getBoolean("reschedule_needed", false)) {
            var2 = 1L;
         }

         var1.beginTransaction();

         try {
            var1.execSQL("INSERT OR REPLACE INTO `Preference` (`key`, `long_value`) VALUES (@key, @long_value)", new Object[]{"last_cancel_all_time_ms", var4});
            var1.execSQL("INSERT OR REPLACE INTO `Preference` (`key`, `long_value`) VALUES (@key, @long_value)", new Object[]{"reschedule_needed", var2});
            var8.edit().clear().apply();
            var1.setTransactionSuccessful();
         } finally {
            var1.endTransaction();
         }
      }

   }

   public long getLastCancelAllTimeMillis() {
      Long var3 = this.mWorkDatabase.preferenceDao().getLongValue("last_cancel_all_time_ms");
      long var1;
      if (var3 != null) {
         var1 = var3;
      } else {
         var1 = 0L;
      }

      return var1;
   }

   public LiveData<Long> getLastCancelAllTimeMillisLiveData() {
      return Transformations.map(this.mWorkDatabase.preferenceDao().getObservableLongValue("last_cancel_all_time_ms"), new Function<Long, Long>(this) {
         final PreferenceUtils this$0;

         {
            this.this$0 = var1;
         }

         public Long apply(Long var1) {
            long var2;
            if (var1 != null) {
               var2 = var1;
            } else {
               var2 = 0L;
            }

            return var2;
         }
      });
   }

   public boolean getNeedsReschedule() {
      Long var2 = this.mWorkDatabase.preferenceDao().getLongValue("reschedule_needed");
      boolean var1;
      if (var2 != null && var2 == 1L) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public void setLastCancelAllTimeMillis(long var1) {
      Preference var3 = new Preference("last_cancel_all_time_ms", var1);
      this.mWorkDatabase.preferenceDao().insertPreference(var3);
   }

   public void setNeedsReschedule(boolean var1) {
      Preference var2 = new Preference("reschedule_needed", var1);
      this.mWorkDatabase.preferenceDao().insertPreference(var2);
   }
}
