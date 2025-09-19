package com.sensorsdata.analytics.android.sdk.data.persistent;

import android.content.SharedPreferences;
import java.util.concurrent.Future;

public class PersistentAppEndData extends PersistentIdentity<String> {
   public PersistentAppEndData(Future<SharedPreferences> var1) {
      super(var1, "app_end_data", new PersistentIdentity.PersistentSerializer<String>() {
         public String create() {
            return "";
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
