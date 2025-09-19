package com.sensorsdata.analytics.android.sdk.data.persistent;

import android.content.SharedPreferences;
import java.util.concurrent.Future;

public class PersistentLoginId extends PersistentIdentity<String> {
   public PersistentLoginId(Future<SharedPreferences> var1) {
      super(var1, "events_login_id", new PersistentIdentity.PersistentSerializer<String>() {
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
