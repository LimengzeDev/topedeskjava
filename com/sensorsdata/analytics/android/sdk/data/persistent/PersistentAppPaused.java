package com.sensorsdata.analytics.android.sdk.data.persistent;

import android.content.SharedPreferences;
import java.util.concurrent.Future;

public class PersistentAppPaused extends PersistentIdentity<Long> {
   public PersistentAppPaused(Future<SharedPreferences> var1) {
      super(var1, "app_end_time", new PersistentIdentity.PersistentSerializer<Long>() {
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
