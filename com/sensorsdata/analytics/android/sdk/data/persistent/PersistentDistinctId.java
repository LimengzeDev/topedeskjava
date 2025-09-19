package com.sensorsdata.analytics.android.sdk.data.persistent;

import android.content.Context;
import android.content.SharedPreferences;
import com.sensorsdata.analytics.android.sdk.util.SensorsDataUtils;
import java.util.UUID;
import java.util.concurrent.Future;

public class PersistentDistinctId extends PersistentIdentity<String> {
   public PersistentDistinctId(Future<SharedPreferences> var1, Context var2) {
      super(var1, "events_distinct_id", new PersistentIdentity.PersistentSerializer<String>(var2) {
         final Context val$context;

         {
            this.val$context = var1;
         }

         public String create() {
            String var1 = SensorsDataUtils.getAndroidID(this.val$context);
            return SensorsDataUtils.isValidAndroidId(var1) ? var1 : UUID.randomUUID().toString();
         }

         public String load(String var1) {
            return var1;
         }

         public String save(String var1) {
            String var2 = var1;
            if (var1 == null) {
               var2 = this.create();
            }

            return var2;
         }
      });
   }
}
