package com.sensorsdata.analytics.android.sdk.data.persistent;

import android.content.SharedPreferences;
import com.sensorsdata.analytics.android.sdk.SALog;
import java.util.concurrent.Future;
import org.json.JSONException;
import org.json.JSONObject;

public class PersistentSuperProperties extends PersistentIdentity<JSONObject> {
   public PersistentSuperProperties(Future<SharedPreferences> var1) {
      super(var1, "super_properties", new PersistentIdentity.PersistentSerializer<JSONObject>() {
         public JSONObject create() {
            return new JSONObject();
         }

         public JSONObject load(String var1) {
            try {
               JSONObject var3 = new JSONObject(var1);
               return var3;
            } catch (JSONException var2) {
               SALog.d("Persistent", "failed to load SuperProperties from SharedPreferences.", var2);
               return new JSONObject();
            }
         }

         public String save(JSONObject var1) {
            JSONObject var2 = var1;
            if (var1 == null) {
               var2 = this.create();
            }

            return var2.toString();
         }
      });
   }
}
