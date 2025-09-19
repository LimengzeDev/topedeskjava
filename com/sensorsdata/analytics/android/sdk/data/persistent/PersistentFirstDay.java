package com.sensorsdata.analytics.android.sdk.data.persistent;

import android.content.SharedPreferences;
import java.util.concurrent.Future;

public class PersistentFirstDay extends PersistentIdentity<String> {
   public PersistentFirstDay(Future<SharedPreferences> var1) {
      super(var1, "first_day", new PersistentIdentity.PersistentSerializer<String>() {
         public String create() {
            return null;
         }

         public String load(String var1) {
            return var1;
         }

         public String save(String var1) {
            return var1;
         }
      });
   }
}
