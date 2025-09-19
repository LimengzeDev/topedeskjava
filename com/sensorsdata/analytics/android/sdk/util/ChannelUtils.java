package com.sensorsdata.analytics.android.sdk.util;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.text.TextUtils;
import com.sensorsdata.analytics.android.sdk.SALog;
import com.sensorsdata.analytics.android.sdk.data.DbAdapter;
import com.sensorsdata.analytics.android.sdk.exceptions.InvalidDataException;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import org.json.JSONException;
import org.json.JSONObject;

public class ChannelUtils {
   private static final Map<String, String> LATEST_UTM_MAP = new HashMap<String, String>() {
      {
         this.put("SENSORS_ANALYTICS_UTM_SOURCE", "$latest_utm_source");
         this.put("SENSORS_ANALYTICS_UTM_MEDIUM", "$latest_utm_medium");
         this.put("SENSORS_ANALYTICS_UTM_TERM", "$latest_utm_term");
         this.put("SENSORS_ANALYTICS_UTM_CONTENT", "$latest_utm_content");
         this.put("SENSORS_ANALYTICS_UTM_CAMPAIGN", "$latest_utm_campaign");
      }
   };
   private static final String SHARED_PREF_CORRECT_TRACK_INSTALLATION = "sensorsdata.correct.track.installation";
   private static final String SHARED_PREF_UTM_FILE = "sensorsdata.utm";
   private static final String UTM_CAMPAIGN_KEY = "SENSORS_ANALYTICS_UTM_CAMPAIGN";
   private static final String UTM_CONTENT_KEY = "SENSORS_ANALYTICS_UTM_CONTENT";
   private static final HashMap<String, String> UTM_LINK_MAP = new HashMap<String, String>() {
      {
         this.put("SENSORS_ANALYTICS_UTM_SOURCE", "utm_source");
         this.put("SENSORS_ANALYTICS_UTM_MEDIUM", "utm_medium");
         this.put("SENSORS_ANALYTICS_UTM_TERM", "utm_term");
         this.put("SENSORS_ANALYTICS_UTM_CONTENT", "utm_content");
         this.put("SENSORS_ANALYTICS_UTM_CAMPAIGN", "utm_campaign");
      }
   };
   private static final HashMap<String, String> UTM_MAP = new HashMap<String, String>() {
      {
         this.put("SENSORS_ANALYTICS_UTM_SOURCE", "$utm_source");
         this.put("SENSORS_ANALYTICS_UTM_MEDIUM", "$utm_medium");
         this.put("SENSORS_ANALYTICS_UTM_TERM", "$utm_term");
         this.put("SENSORS_ANALYTICS_UTM_CONTENT", "$utm_content");
         this.put("SENSORS_ANALYTICS_UTM_CAMPAIGN", "$utm_campaign");
      }
   };
   private static final String UTM_MEDIUM_KEY = "SENSORS_ANALYTICS_UTM_MEDIUM";
   private static final String UTM_SOURCE_KEY = "SENSORS_ANALYTICS_UTM_SOURCE";
   private static final String UTM_TERM_KEY = "SENSORS_ANALYTICS_UTM_TERM";
   private static HashSet<String> sChannelSourceKeySet = new HashSet();
   private static Map<String, String> sLatestUtmProperties = new HashMap();
   private static Map<String, String> sUtmProperties = new HashMap();

   public static boolean checkDeviceInfo(Context var0, String var1) {
      boolean var5 = false;
      boolean var4 = var5;
      if (var0 != null) {
         if (TextUtils.isEmpty(var1)) {
            var4 = var5;
         } else {
            String[] var7 = var1.split("##");
            HashMap var8 = new HashMap();
            if (var7.length == 0) {
               return false;
            }

            int var3 = var7.length;

            for(int var2 = 0; var2 < var3; ++var2) {
               String[] var6 = var7[var2].trim().split("=");
               if (var6.length == 2) {
                  var8.put(var6[0], var6[1]);
               }
            }

            if (var8.isEmpty()) {
               return false;
            }

            if ((!var8.containsKey("oaid") || !TextUtils.equals((CharSequence)var8.get("oaid"), OaidHelper.getOAID(var0))) && (!var8.containsKey("imei") || !TextUtils.equals((CharSequence)var8.get("imei"), SensorsDataUtils.getIMEI(var0))) && (!var8.containsKey("imei_old") || !TextUtils.equals((CharSequence)var8.get("imei_old"), SensorsDataUtils.getIMEIOld(var0))) && (!var8.containsKey("imei_slot1") || !TextUtils.equals((CharSequence)var8.get("imei_slot1"), SensorsDataUtils.getSlot(var0, 0))) && (!var8.containsKey("imei_slot2") || !TextUtils.equals((CharSequence)var8.get("imei_slot2"), SensorsDataUtils.getSlot(var0, 1))) && (!var8.containsKey("imei_meid") || !TextUtils.equals((CharSequence)var8.get("imei_meid"), SensorsDataUtils.getMEID(var0))) && (!var8.containsKey("android_id") || !TextUtils.equals((CharSequence)var8.get("android_id"), SensorsDataUtils.getAndroidID(var0)))) {
               var4 = var5;
               if (!var8.containsKey("mac")) {
                  return var4;
               }

               var4 = var5;
               if (!TextUtils.equals((CharSequence)var8.get("mac"), SensorsDataUtils.getMacAddress(var0))) {
                  return var4;
               }
            }

            var4 = true;
         }
      }

      return var4;
   }

   public static JSONObject checkOrSetChannelCallbackEvent(boolean var0, String var1, JSONObject var2, Context var3) {
      JSONObject var4 = var2;
      if (var0) {
         var4 = var2;
         if (var2 == null) {
            var4 = new JSONObject();
         }

         JSONException var10000;
         label39: {
            boolean var10001;
            try {
               var4.put("$is_channel_callback_event", isFirstChannelEvent(var1));
            } catch (JSONException var7) {
               var10000 = var7;
               var10001 = false;
               break label39;
            }

            if (var3 != null) {
               try {
                  if (!hasUtmProperties(var4)) {
                     mergeUtmByMetaData(var3, var4);
                  }
               } catch (JSONException var6) {
                  var10000 = var6;
                  var10001 = false;
                  break label39;
               }
            }

            try {
               var4.put("$channel_device_info", "1");
               return var4;
            } catch (JSONException var5) {
               var10000 = var5;
               var10001 = false;
            }
         }

         JSONException var8 = var10000;
         SALog.printStackTrace(var8);
      }

      return var4;
   }

   public static void clearLocalUtm(Context var0) {
      try {
         SensorsDataUtils.getSharedPreferences(var0).edit().putString("sensorsdata.utm", "").apply();
      } catch (Exception var1) {
         SALog.printStackTrace(var1);
      }

   }

   public static void clearMemoryUtm() {
      sUtmProperties.clear();
      sLatestUtmProperties.clear();
   }

   public static void clearUtm(Context var0) {
      clearMemoryUtm();
      clearLocalUtm(var0);
   }

   private static String getApplicationMetaData(Context var0, String var1) {
      boolean var10001;
      ApplicationInfo var3;
      String var7;
      try {
         var3 = var0.getApplicationContext().getPackageManager().getApplicationInfo(var0.getApplicationContext().getPackageName(), 128);
         var7 = var3.metaData.getString(var1);
      } catch (Exception var6) {
         var10001 = false;
         return "";
      }

      int var2;
      if (var7 == null) {
         try {
            var2 = var3.metaData.getInt(var1, -1);
         } catch (Exception var5) {
            var10001 = false;
            return "";
         }
      } else {
         var2 = -1;
      }

      if (var2 == -1) {
         return var7;
      } else {
         try {
            var7 = String.valueOf(var2);
            return var7;
         } catch (Exception var4) {
            var10001 = false;
            return "";
         }
      }
   }

   public static String getDeviceInfo(Context var0, String var1, String var2) {
      return String.format("android_id=%s##imei=%s##imei_old=%s##imei_slot1=%s##imei_slot2=%s##imei_meid=%s##mac=%s##oaid=%s", var1, SensorsDataUtils.getIMEI(var0), SensorsDataUtils.getIMEIOld(var0), SensorsDataUtils.getSlot(var0, 0), SensorsDataUtils.getSlot(var0, 1), SensorsDataUtils.getMEID(var0), SensorsDataUtils.getMacAddress(var0), var2);
   }

   public static JSONObject getLatestUtmProperties() {
      return sLatestUtmProperties.size() > 0 ? new JSONObject(sLatestUtmProperties) : new JSONObject();
   }

   public static JSONObject getUtmProperties() {
      return sUtmProperties.size() > 0 ? new JSONObject(sUtmProperties) : new JSONObject();
   }

   public static boolean hasLinkUtmProperties(Set<String> var0) {
      if (var0 != null && !var0.isEmpty()) {
         Iterator var2 = UTM_LINK_MAP.entrySet().iterator();

         while(var2.hasNext()) {
            Map.Entry var1 = (Map.Entry)var2.next();
            if (var1 != null && var0.contains(var1.getValue())) {
               return true;
            }
         }

         Iterator var4 = sChannelSourceKeySet.iterator();

         while(var4.hasNext()) {
            String var3 = (String)var4.next();
            if (!TextUtils.isEmpty(var3) && sChannelSourceKeySet.contains(var3)) {
               return true;
            }
         }
      }

      return false;
   }

   public static boolean hasUtmByMetaData(Context var0) {
      if (var0 == null) {
         return false;
      } else {
         Iterator var2 = UTM_MAP.entrySet().iterator();

         Map.Entry var1;
         do {
            if (!var2.hasNext()) {
               return false;
            }

            var1 = (Map.Entry)var2.next();
         } while(var1 == null || TextUtils.isEmpty(getApplicationMetaData(var0, (String)var1.getKey())));

         return true;
      }
   }

   public static boolean hasUtmProperties(JSONObject var0) {
      if (var0 == null) {
         return false;
      } else {
         Iterator var1 = UTM_MAP.entrySet().iterator();

         Map.Entry var2;
         do {
            if (!var1.hasNext()) {
               return false;
            }

            var2 = (Map.Entry)var1.next();
         } while(var2 == null || !var0.has((String)var2.getValue()));

         return true;
      }
   }

   public static boolean isCorrectTrackInstallation(Context var0) {
      try {
         boolean var1 = SensorsDataUtils.getSharedPreferences(var0).getBoolean("sensorsdata.correct.track.installation", false);
         return var1;
      } catch (Exception var2) {
         SALog.printStackTrace(var2);
         return false;
      }
   }

   public static boolean isFirstChannelEvent(String var0) {
      boolean var1 = DbAdapter.getInstance().isFirstChannelEvent(var0);
      if (var1) {
         DbAdapter.getInstance().addChannelEvent(var0);
      }

      return var1;
   }

   public static boolean isGetDeviceInfo(Context var0, String var1, String var2) {
      boolean var3 = false;

      label34: {
         boolean var4;
         try {
            if (!TextUtils.isEmpty(var1) || !TextUtils.isEmpty(var2) || !TextUtils.isEmpty(SensorsDataUtils.getIMEI(var0)) || !TextUtils.isEmpty(SensorsDataUtils.getIMEIOld(var0)) || !TextUtils.isEmpty(SensorsDataUtils.getSlot(var0, 0)) || !TextUtils.isEmpty(SensorsDataUtils.getSlot(var0, 1))) {
               break label34;
            }

            var4 = TextUtils.isEmpty(SensorsDataUtils.getMEID(var0));
         } catch (Exception var5) {
            SALog.printStackTrace(var5);
            return false;
         }

         if (var4) {
            return var3;
         }
      }

      var3 = true;
      return var3;
   }

   public static boolean isTrackInstallation(Context var0) {
      try {
         boolean var1 = SensorsDataUtils.getSharedPreferences(var0).contains("sensorsdata.correct.track.installation");
         return var1;
      } catch (Exception var2) {
         SALog.printStackTrace(var2);
         return false;
      }
   }

   public static void loadUtmByLocal(Context var0) {
      Exception var10000;
      label56: {
         String var1;
         Iterator var2;
         JSONObject var9;
         boolean var10001;
         try {
            SharedPreferences var8 = SensorsDataUtils.getSharedPreferences(var0);
            sLatestUtmProperties.clear();
            var1 = var8.getString("sensorsdata.utm", "");
            if (TextUtils.isEmpty(var1)) {
               return;
            }

            var9 = new JSONObject(var1);
            var2 = LATEST_UTM_MAP.entrySet().iterator();
         } catch (Exception var6) {
            var10000 = var6;
            var10001 = false;
            break label56;
         }

         label55:
         while(true) {
            try {
               while(var2.hasNext()) {
                  var1 = (String)((Map.Entry)var2.next()).getValue();
                  if (var9.has(var1)) {
                     sLatestUtmProperties.put(var1, var9.optString(var1));
                  }
               }
            } catch (Exception var7) {
               var10000 = var7;
               var10001 = false;
               break;
            }

            Iterator var11;
            try {
               var11 = sChannelSourceKeySet.iterator();
            } catch (Exception var5) {
               var10000 = var5;
               var10001 = false;
               break;
            }

            while(true) {
               try {
                  String var13;
                  do {
                     if (!var11.hasNext()) {
                        return;
                     }

                     String var3 = (String)var11.next();
                     StringBuilder var12 = new StringBuilder();
                     var12.append("_latest_");
                     var12.append(var3);
                     var13 = var12.toString();
                  } while(!var9.has(var13));

                  sLatestUtmProperties.put(var13, var9.optString(var13));
               } catch (Exception var4) {
                  var10000 = var4;
                  var10001 = false;
                  break label55;
               }
            }
         }
      }

      Exception var10 = var10000;
      SALog.printStackTrace(var10);
   }

   public static void mergeUtmByMetaData(Context var0, JSONObject var1) throws JSONException {
      if (var1 != null) {
         Iterator var3 = UTM_MAP.entrySet().iterator();

         while(var3.hasNext()) {
            Map.Entry var2 = (Map.Entry)var3.next();
            if (var2 != null) {
               String var4 = getApplicationMetaData(var0, (String)var2.getKey());
               if (!TextUtils.isEmpty(var4)) {
                  var1.put((String)var2.getValue(), var4);
               }
            }
         }

      }
   }

   public static void mergeUtmToEndData(JSONObject var0, JSONObject var1) {
      if (var0 != null && var1 != null) {
         Exception var10000;
         label38: {
            boolean var10001;
            Iterator var3;
            try {
               var3 = var0.keys();
            } catch (Exception var6) {
               var10000 = var6;
               var10001 = false;
               break label38;
            }

            while(true) {
               String var2;
               try {
                  do {
                     if (!var3.hasNext()) {
                        return;
                     }

                     var2 = (String)var3.next();
                  } while(!var2.startsWith("$latest") && !var2.startsWith("_latest"));
               } catch (Exception var5) {
                  var10000 = var5;
                  var10001 = false;
                  break;
               }

               try {
                  var1.put(var2, var0.getString(var2));
               } catch (Exception var4) {
                  var10000 = var4;
                  var10001 = false;
                  break;
               }
            }
         }

         Exception var7 = var10000;
         SALog.printStackTrace(var7);
      }

   }

   public static void parseParams(Map<String, String> var0) {
      if (var0 != null && var0.size() > 0) {
         Iterator var3 = UTM_LINK_MAP.entrySet().iterator();

         while(var3.hasNext()) {
            Map.Entry var2 = (Map.Entry)var3.next();
            String var1 = (String)var0.get((String)var2.getValue());
            if (!TextUtils.isEmpty(var1)) {
               sUtmProperties.put(UTM_MAP.get(var2.getKey()), var1);
               sLatestUtmProperties.put(LATEST_UTM_MAP.get(var2.getKey()), var1);
            }
         }

         Iterator var7 = sChannelSourceKeySet.iterator();

         while(var7.hasNext()) {
            String var5 = (String)var7.next();

            try {
               SADataHelper.assertKey(var5);
               String var4 = (String)var0.get(var5);
               if (!TextUtils.isEmpty(var4)) {
                  sUtmProperties.put(var5, var4);
                  Map var8 = sLatestUtmProperties;
                  StringBuilder var9 = new StringBuilder();
                  var9.append("_latest_");
                  var9.append(var5);
                  var8.put(var9.toString(), var4);
               }
            } catch (InvalidDataException var6) {
               SALog.printStackTrace(var6);
            }
         }
      }

   }

   public static void removeDeepLinkInfo(JSONObject var0) {
      if (var0 != null) {
         Exception var10000;
         label37: {
            boolean var10001;
            Iterator var5;
            try {
               var5 = var0.keys();
            } catch (Exception var4) {
               var10000 = var4;
               var10001 = false;
               break label37;
            }

            while(true) {
               String var1;
               try {
                  do {
                     if (!var5.hasNext()) {
                        return;
                     }

                     var1 = (String)var5.next();
                  } while(!var1.startsWith("$latest") && !var1.startsWith("_latest"));
               } catch (Exception var3) {
                  var10000 = var3;
                  var10001 = false;
                  break;
               }

               try {
                  var5.remove();
               } catch (Exception var2) {
                  var10000 = var2;
                  var10001 = false;
                  break;
               }
            }
         }

         Exception var6 = var10000;
         SALog.printStackTrace(var6);
      }
   }

   public static void saveCorrectTrackInstallation(Context var0, boolean var1) {
      try {
         SensorsDataUtils.getSharedPreferences(var0).edit().putBoolean("sensorsdata.correct.track.installation", var1).apply();
      } catch (Exception var2) {
         SALog.printStackTrace(var2);
      }

   }

   public static void saveDeepLinkInfo(Context var0) {
      try {
         if (sLatestUtmProperties.size() > 0) {
            SensorsDataUtils.getSharedPreferences(var0).edit().putString("sensorsdata.utm", sLatestUtmProperties.toString()).apply();
         } else {
            clearLocalUtm(var0);
         }
      } catch (Exception var1) {
         SALog.printStackTrace(var1);
      }

   }

   public static void setSourceChannelKeys(String... var0) {
      sChannelSourceKeySet.clear();
      if (var0 != null && var0.length > 0) {
         int var2 = var0.length;

         for(int var1 = 0; var1 < var2; ++var1) {
            String var3 = var0[var1];
            if (!TextUtils.isEmpty(var3)) {
               sChannelSourceKeySet.add(var3);
            }
         }
      }

   }
}
