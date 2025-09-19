package com.sensorsdata.analytics.android.sdk.data.persistent;

import android.content.SharedPreferences;
import java.util.concurrent.Future;

public class PersistentFlushDataState extends PersistentIdentity<Boolean> {
   public PersistentFlushDataState(Future<SharedPreferences> var1) {
      super(var1, "sub_process_flush_data", new PersistentIdentity.PersistentSerializer<Boolean>() {
         public Boolean create() {
            return true;
         }

         public Boolean load(String var1) {
            return "true".equals(var1);
         }

         public String save(Boolean var1) {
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
