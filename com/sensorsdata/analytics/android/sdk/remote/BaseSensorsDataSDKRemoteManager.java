package com.sensorsdata.analytics.android.sdk.remote;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Patterns;
import com.sensorsdata.analytics.android.sdk.SAConfigOptions;
import com.sensorsdata.analytics.android.sdk.SALog;
import com.sensorsdata.analytics.android.sdk.SensorsDataAPI;
import com.sensorsdata.analytics.android.sdk.encrypt.SensorsDataEncrypt;
import com.sensorsdata.analytics.android.sdk.network.HttpCallback;
import com.sensorsdata.analytics.android.sdk.network.HttpMethod;
import com.sensorsdata.analytics.android.sdk.network.RequestHelper;
import com.sensorsdata.analytics.android.sdk.util.AppInfoUtils;
import com.sensorsdata.analytics.android.sdk.util.SensorsDataUtils;
import java.util.Locale;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public abstract class BaseSensorsDataSDKRemoteManager {
   protected static final String TAG = "SA.SensorsDataSDKRemoteConfigBase";
   protected static SensorsDataSDKRemoteConfig mSDKRemoteConfig;
   protected Context mContext;
   protected boolean mDisableDefaultRemoteConfig;
   protected SAConfigOptions mSAConfigOptions;
   protected SensorsDataAPI mSensorsDataAPI;
   protected SensorsDataEncrypt mSensorsDataEncrypt;

   protected BaseSensorsDataSDKRemoteManager(SensorsDataAPI var1) {
      this.mSensorsDataAPI = var1;
      this.mContext = var1.getContext();
      this.mSAConfigOptions = SensorsDataAPI.getConfigOptions();
      this.mSensorsDataEncrypt = var1.getSensorsDataEncrypt();
      this.mDisableDefaultRemoteConfig = var1.isDisableDefaultRemoteConfig();
   }

   public static boolean isSDKDisabledByRemote() {
      SensorsDataSDKRemoteConfig var0 = mSDKRemoteConfig;
      return var0 == null ? false : var0.isDisableSDK();
   }

   public abstract void applySDKConfigFromCache();

   protected String buildRemoteUrl(boolean var1) {
      String var7 = this.mSensorsDataAPI.getServerUrl();
      SAConfigOptions var4 = this.mSAConfigOptions;
      String var5 = null;
      String var11;
      if (var4 != null) {
         var11 = var4.mRemoteConfigUrl;
      } else {
         var11 = null;
      }

      String var6;
      StringBuilder var13;
      if (!TextUtils.isEmpty(var11) && Patterns.WEB_URL.matcher(var11).matches()) {
         var13 = new StringBuilder();
         var13.append("SAConfigOptions remote url is ");
         var13.append(var11);
         SALog.i("SA.SensorsDataSDKRemoteConfigBase", var13.toString());
      } else {
         if (TextUtils.isEmpty(var7) || !Patterns.WEB_URL.matcher(var7).matches()) {
            SALog.i("SA.SensorsDataSDKRemoteConfigBase", String.format(Locale.CHINA, "ServerUlr: %s, SAConfigOptions remote url: %s", var7, var11));
            SALog.i("SA.SensorsDataSDKRemoteConfigBase", "Remote config url verification failed");
            return null;
         }

         int var2 = var7.lastIndexOf("/");
         if (var2 != -1) {
            var6 = var7.substring(0, var2);
            StringBuilder var12 = new StringBuilder();
            var12.append(var6);
            var12.append("/config/Android.conf");
            var11 = var12.toString();
         } else {
            var11 = null;
         }

         var13 = new StringBuilder();
         var13.append("SensorsDataAPI remote url is ");
         var13.append(var11);
         SALog.i("SA.SensorsDataSDKRemoteConfigBase", var13.toString());
      }

      boolean var3 = var1;
      if (var1) {
         label64: {
            if (!SensorsDataUtils.checkVersionIsNew(this.mContext, this.mSensorsDataAPI.getSDKVersion())) {
               SensorsDataEncrypt var15 = this.mSensorsDataEncrypt;
               var3 = var1;
               if (var15 == null) {
                  break label64;
               }

               var3 = var1;
               if (!var15.isPublicSecretKeyNull()) {
                  break label64;
               }
            }

            var3 = false;
         }
      }

      Uri var8 = Uri.parse(var11);
      Uri.Builder var9 = var8.buildUpon();
      if (!TextUtils.isEmpty(var11) && var3) {
         SensorsDataSDKRemoteConfig var16 = mSDKRemoteConfig;
         if (var16 != null) {
            var11 = var16.getOldVersion();
            var5 = var16.getNewVersion();
            StringBuilder var10 = new StringBuilder();
            var10.append("The current config: ");
            var10.append(var16.toString());
            SALog.i("SA.SensorsDataSDKRemoteConfigBase", var10.toString());
         } else {
            var6 = null;
            var11 = var5;
            var5 = var6;
         }

         if (!TextUtils.isEmpty(var11) && TextUtils.isEmpty(var8.getQueryParameter("v"))) {
            var9.appendQueryParameter("v", var11);
         }

         if (!TextUtils.isEmpty(var5) && TextUtils.isEmpty(var8.getQueryParameter("nv"))) {
            var9.appendQueryParameter("nv", var5);
         }
      }

      if (!TextUtils.isEmpty(var7) && TextUtils.isEmpty(var8.getQueryParameter("project"))) {
         var11 = Uri.parse(var7).getQueryParameter("project");
         if (!TextUtils.isEmpty(var11)) {
            var9.appendQueryParameter("project", var11);
         }
      }

      if (TextUtils.isEmpty(var8.getQueryParameter("app_id"))) {
         var9.appendQueryParameter("app_id", AppInfoUtils.getProcessName(this.mContext));
      }

      var9.build();
      var11 = var9.toString();
      StringBuilder var14 = new StringBuilder();
      var14.append("Android remote config url is ");
      var14.append(var11);
      SALog.i("SA.SensorsDataSDKRemoteConfigBase", var14.toString());
      return var11;
   }

   public boolean ignoreEvent(String var1) {
      SensorsDataSDKRemoteConfig var4 = mSDKRemoteConfig;
      if (var4 != null && var4.getEventBlacklist() != null) {
         JSONException var10000;
         label43: {
            boolean var10001;
            int var3;
            try {
               var3 = mSDKRemoteConfig.getEventBlacklist().length();
            } catch (JSONException var6) {
               var10000 = var6;
               var10001 = false;
               break label43;
            }

            int var2 = 0;

            while(true) {
               if (var2 >= var3) {
                  return false;
               }

               try {
                  if (var1.equals(mSDKRemoteConfig.getEventBlacklist().get(var2))) {
                     StringBuilder var8 = new StringBuilder();
                     var8.append("remote config: ");
                     var8.append(var1);
                     var8.append(" is ignored by remote config");
                     SALog.i("SA.SensorsDataSDKRemoteConfigBase", var8.toString());
                     return true;
                  }
               } catch (JSONException var5) {
                  var10000 = var5;
                  var10001 = false;
                  break;
               }

               ++var2;
            }
         }

         JSONException var7 = var10000;
         SALog.printStackTrace(var7);
      }

      return false;
   }

   public Boolean isAutoTrackEnabled() {
      SensorsDataSDKRemoteConfig var1 = mSDKRemoteConfig;
      if (var1 != null) {
         if (var1.getAutoTrackMode() == 0) {
            SALog.i("SA.SensorsDataSDKRemoteConfigBase", "remote config: AutoTrackMode is closing by remote config");
            return false;
         }

         if (mSDKRemoteConfig.getAutoTrackMode() > 0) {
            return true;
         }
      }

      return null;
   }

   public Boolean isAutoTrackEventTypeIgnored(int var1) {
      SensorsDataSDKRemoteConfig var2 = mSDKRemoteConfig;
      if (var2 != null && var2.getAutoTrackMode() != -1) {
         return mSDKRemoteConfig.getAutoTrackMode() == 0 ? true : mSDKRemoteConfig.isAutoTrackEventTypeIgnored(var1);
      } else {
         return null;
      }
   }

   public abstract void pullSDKConfigFromServer();

   public abstract void requestRemoteConfig(RandomTimeType var1, boolean var2);

   protected void requestRemoteConfig(boolean var1, HttpCallback.StringCallback var2) {
      try {
         String var3 = this.buildRemoteUrl(var1);
         if (TextUtils.isEmpty(var3)) {
            return;
         }

         RequestHelper.Builder var4 = new RequestHelper.Builder(HttpMethod.GET, var3);
         var4.callback(var2).execute();
      } catch (Exception var5) {
         SALog.printStackTrace(var5);
      }

   }

   public abstract void resetPullSDKConfigTimer();

   protected abstract void setSDKRemoteConfig(SensorsDataSDKRemoteConfig var1);

   protected SensorsDataSDKRemoteConfig toSDKRemoteConfig(String var1) {
      SensorsDataSDKRemoteConfig var5 = new SensorsDataSDKRemoteConfig();

      Exception var10000;
      label88: {
         boolean var2;
         JSONObject var3;
         String var17;
         boolean var10001;
         try {
            if (TextUtils.isEmpty(var1)) {
               return var5;
            }

            var3 = new JSONObject(var1);
            var5.setOldVersion(var3.optString("v"));
            var17 = var3.optString("configs");
            var2 = TextUtils.isEmpty(var17);
         } catch (Exception var14) {
            var10000 = var14;
            var10001 = false;
            break label88;
         }

         if (!var2) {
            JSONObject var15;
            try {
               var15 = new JSONObject(var17);
               var5.setDisableDebugMode(var15.optBoolean("disableDebugMode", false));
               var5.setDisableSDK(var15.optBoolean("disableSDK", false));
               var5.setAutoTrackMode(var15.optInt("autoTrackMode", -1));
               var5.setEventBlacklist(var15.optJSONArray("event_blacklist"));
               var5.setNewVersion(var15.optString("nv", ""));
               var5.setEffectMode(var15.optInt("effect_mode", 0));
               var3 = var15.optJSONObject("key");
            } catch (Exception var10) {
               var10000 = var10;
               var10001 = false;
               break label88;
            }

            if (var3 != null) {
               var15 = var3;

               String var4;
               label90: {
                  try {
                     if (!var3.has("key_ec")) {
                        break label90;
                     }
                  } catch (Exception var13) {
                     var10000 = var13;
                     var10001 = false;
                     break label88;
                  }

                  var15 = var3;

                  try {
                     if (!SensorsDataEncrypt.isECEncrypt()) {
                        break label90;
                     }

                     var4 = var3.optString("key_ec");
                  } catch (Exception var12) {
                     var10000 = var12;
                     var10001 = false;
                     break label88;
                  }

                  var15 = var3;

                  try {
                     if (!TextUtils.isEmpty(var4)) {
                        var15 = new JSONObject(var4);
                     }
                  } catch (Exception var9) {
                     var10000 = var9;
                     var10001 = false;
                     break label88;
                  }
               }

               try {
                  var4 = var15.optString("public_key");
               } catch (Exception var8) {
                  var10000 = var8;
                  var10001 = false;
                  break label88;
               }

               var17 = var4;

               try {
                  if (var15.has("type")) {
                     StringBuilder var19 = new StringBuilder();
                     var19.append(var15.optString("type"));
                     var19.append(":");
                     var19.append(var4);
                     var17 = var19.toString();
                  }
               } catch (Exception var11) {
                  var10000 = var11;
                  var10001 = false;
                  break label88;
               }

               try {
                  var5.setPublicKey(var17);
                  var5.setPkv(var15.optInt("pkv"));
               } catch (Exception var7) {
                  var10000 = var7;
                  var10001 = false;
                  break label88;
               }
            }
         } else {
            try {
               var5.setDisableDebugMode(false);
               var5.setDisableSDK(false);
               var5.setAutoTrackMode(-1);
               var5.setPublicKey("");
               var5.setPkv(-1);
               JSONArray var18 = new JSONArray();
               var5.setEventBlacklist(var18);
               var5.setNewVersion("");
               var5.setEffectMode(0);
            } catch (Exception var6) {
               var10000 = var6;
               var10001 = false;
               break label88;
            }
         }

         return var5;
      }

      Exception var16 = var10000;
      SALog.printStackTrace(var16);
      return var5;
   }

   public static enum RandomTimeType {
      private static final RandomTimeType[] $VALUES;
      RandomTimeTypeClean,
      RandomTimeTypeNone,
      RandomTimeTypeWrite;

      static {
         RandomTimeType var2 = new RandomTimeType("RandomTimeTypeWrite", 0);
         RandomTimeTypeWrite = var2;
         RandomTimeType var0 = new RandomTimeType("RandomTimeTypeClean", 1);
         RandomTimeTypeClean = var0;
         RandomTimeType var1 = new RandomTimeType("RandomTimeTypeNone", 2);
         RandomTimeTypeNone = var1;
         $VALUES = new RandomTimeType[]{var2, var0, var1};
      }
   }
}
