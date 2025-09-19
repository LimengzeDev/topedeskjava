package com.sensorsdata.analytics.android.sdk.data;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.sensorsdata.analytics.android.sdk.data.persistent.PersistentAppEndData;
import com.sensorsdata.analytics.android.sdk.data.persistent.PersistentAppPaused;
import com.sensorsdata.analytics.android.sdk.data.persistent.PersistentAppStartTime;
import com.sensorsdata.analytics.android.sdk.data.persistent.PersistentDistinctId;
import com.sensorsdata.analytics.android.sdk.data.persistent.PersistentFirstDay;
import com.sensorsdata.analytics.android.sdk.data.persistent.PersistentFirstStart;
import com.sensorsdata.analytics.android.sdk.data.persistent.PersistentFirstTrackInstallation;
import com.sensorsdata.analytics.android.sdk.data.persistent.PersistentFirstTrackInstallationWithCallback;
import com.sensorsdata.analytics.android.sdk.data.persistent.PersistentFlushDataState;
import com.sensorsdata.analytics.android.sdk.data.persistent.PersistentIdentity;
import com.sensorsdata.analytics.android.sdk.data.persistent.PersistentLoginId;
import com.sensorsdata.analytics.android.sdk.data.persistent.PersistentRemoteSDKConfig;
import com.sensorsdata.analytics.android.sdk.data.persistent.PersistentSuperProperties;
import java.util.concurrent.Future;

public class PersistentLoader {
   private static Context context;
   private static volatile PersistentLoader instance;
   private static Future<SharedPreferences> storedPreferences;

   private PersistentLoader(Context var1) {
      context = var1.getApplicationContext();
      storedPreferences = (new SharedPreferencesLoader()).loadPreferences(var1, "com.sensorsdata.analytics.android.sdk.SensorsDataAPI");
   }

   public static PersistentLoader initLoader(Context var0) {
      if (instance == null) {
         instance = new PersistentLoader(var0);
      }

      return instance;
   }

   public static PersistentIdentity loadPersistent(String var0) {
      if (instance != null) {
         if (TextUtils.isEmpty(var0)) {
            return null;
         } else {
            var0.hashCode();
            switch (var0) {
               case "events_login_id":
                  return new PersistentLoginId(storedPreferences);
               case "super_properties":
                  return new PersistentSuperProperties(storedPreferences);
               case "first_track_installation_with_callback":
                  return new PersistentFirstTrackInstallationWithCallback(storedPreferences);
               case "first_start":
                  return new PersistentFirstStart(storedPreferences);
               case "first_day":
                  return new PersistentFirstDay(storedPreferences);
               case "events_distinct_id":
                  return new PersistentDistinctId(storedPreferences, context);
               case "app_start_time":
                  return new PersistentAppStartTime(storedPreferences);
               case "sensorsdata_sdk_configuration":
                  return new PersistentRemoteSDKConfig(storedPreferences);
               case "first_track_installation":
                  return new PersistentFirstTrackInstallation(storedPreferences);
               case "app_end_data":
                  return new PersistentAppEndData(storedPreferences);
               case "app_end_time":
                  return new PersistentAppPaused(storedPreferences);
               case "sub_process_flush_data":
                  return new PersistentFlushDataState(storedPreferences);
               default:
                  return null;
            }
         }
      } else {
         throw new RuntimeException("you should call 'PersistentLoader.initLoader(Context)' first");
      }
   }

   public interface PersistentName {
      String APP_END_DATA = "app_end_data";
      String APP_PAUSED_TIME = "app_end_time";
      String APP_START_TIME = "app_start_time";
      String DISTINCT_ID = "events_distinct_id";
      String FIRST_DAY = "first_day";
      String FIRST_INSTALL = "first_track_installation";
      String FIRST_INSTALL_CALLBACK = "first_track_installation_with_callback";
      String FIRST_START = "first_start";
      String LOGIN_ID = "events_login_id";
      String REMOTE_CONFIG = "sensorsdata_sdk_configuration";
      String SUB_PROCESS_FLUSH_DATA = "sub_process_flush_data";
      String SUPER_PROPERTIES = "super_properties";
   }
}
