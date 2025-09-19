package com.sensorsdata.analytics.android.sdk.data.persistent;

import android.content.SharedPreferences;
import java.util.concurrent.Future;

public class PersistentFirstTrackInstallationWithCallback extends PersistentIdentity<Boolean> {
   public PersistentFirstTrackInstallationWithCallback(Future<SharedPreferences> var1) {
      super(var1, "first_track_installation_with_callback", new PersistentIdentity.PersistentSerializer<Boolean>() {
         public Boolean create() {
            return true;
         }

         public Boolean load(String var1) {
            return false;
         }

         public String save(Boolean var1) {
            String var2;
            if (var1 == null) {
               var2 = this.create().toString();
            } else {
               var2 = String.valueOf(true);
            }

            return var2;
         }
      });
   }
}
