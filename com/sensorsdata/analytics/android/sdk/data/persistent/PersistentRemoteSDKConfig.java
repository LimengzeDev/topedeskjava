package com.sensorsdata.analytics.android.sdk.data.persistent;

import android.content.SharedPreferences;
import java.util.concurrent.Future;

public class PersistentRemoteSDKConfig extends PersistentIdentity<String> {
   public PersistentRemoteSDKConfig(Future<SharedPreferences> var1) {
      super(var1, "sensorsdata_sdk_configuration", new PersistentIdentity.PersistentSerializer<String>() {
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
