package com.sensorsdata.analytics.android.sdk.data.persistent;

import android.content.SharedPreferences;
import java.util.concurrent.Future;

public class PersistentAppStartTime extends PersistentIdentity<Long> {
   public PersistentAppStartTime(Future<SharedPreferences> var1) {
      super(var1, "app_start_time", new PersistentIdentity.PersistentSerializer<Long>() {
         public Long create() {
            return 0L;
         }

         public Long load(String var1) {
            return Long.valueOf(var1);
         }

         public String save(Long var1) {
            String var2;
            if (var1 == null) {
               var2 = this.create().toString();
            } else {
               var2 = String.valueOf(var1);
            }

            return var2;
         }
      });
   }
}
