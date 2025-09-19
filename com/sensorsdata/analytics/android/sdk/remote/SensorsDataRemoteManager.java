package com.sensorsdata.analytics.android.sdk.remote;

import android.content.SharedPreferences;
import android.os.CountDownTimer;
import android.os.SystemClock;
import android.text.TextUtils;
import com.sensorsdata.analytics.android.sdk.SALog;
import com.sensorsdata.analytics.android.sdk.SensorsDataAPI;
import com.sensorsdata.analytics.android.sdk.data.PersistentLoader;
import com.sensorsdata.analytics.android.sdk.data.persistent.PersistentRemoteSDKConfig;
import com.sensorsdata.analytics.android.sdk.network.HttpCallback;
import com.sensorsdata.analytics.android.sdk.util.SensorsDataUtils;
import java.util.Random;
import org.json.JSONObject;

public class SensorsDataRemoteManager extends BaseSensorsDataSDKRemoteManager {
   private static final String SHARED_PREF_REQUEST_TIME = "sensorsdata.request.time";
   private static final String SHARED_PREF_REQUEST_TIME_RANDOM = "sensorsdata.request.time.random";
   private static final String TAG = "SA.SensorsDataRemoteManager";
   private PersistentRemoteSDKConfig mPersistentRemoteSDKConfig = (PersistentRemoteSDKConfig)PersistentLoader.loadPersistent("sensorsdata_sdk_configuration");
   private CountDownTimer mPullSDKConfigCountDownTimer;
   private SharedPreferences mSharedPreferences;

   public SensorsDataRemoteManager(SensorsDataAPI var1) {
      super(var1);
      this.mSharedPreferences = SensorsDataUtils.getSharedPreferences(this.mContext);
      SALog.i("SA.SensorsDataRemoteManager", "Construct a SensorsDataRemoteManager");
   }

   private void cleanRemoteRequestRandomTime() {
      this.mSharedPreferences.edit().putLong("sensorsdata.request.time", 0L).putInt("sensorsdata.request.time.random", 0).apply();
   }

   private boolean isRequestValid() {
      boolean var4 = true;

      int var2;
      boolean var3;
      long var5;
      long var7;
      label46: {
         Exception var10000;
         label37: {
            boolean var10001;
            try {
               var5 = this.mSharedPreferences.getLong("sensorsdata.request.time", 0L);
               var2 = this.mSharedPreferences.getInt("sensorsdata.request.time.random", 0);
            } catch (Exception var11) {
               var10000 = var11;
               var10001 = false;
               break label37;
            }

            var3 = var4;
            if (var5 == 0L) {
               return var3;
            }

            var3 = var4;
            if (var2 == 0) {
               return var3;
            }

            try {
               var7 = SystemClock.elapsedRealtime();
               break label46;
            } catch (Exception var10) {
               var10000 = var10;
               var10001 = false;
            }
         }

         Exception var9 = var10000;
         SALog.printStackTrace(var9);
         var3 = var4;
         return var3;
      }

      float var1 = (float)(var7 - var5);
      var3 = var4;
      if (var1 > 0.0F) {
         var3 = var4;
         if (var1 / 1000.0F < (float)(var2 * 3600)) {
            var3 = false;
         }
      }

      return var3;
   }

   private void writeRemoteRequestRandomTime() {
      if (this.mSAConfigOptions != null) {
         int var2 = this.mSAConfigOptions.mMinRequestInterval;
         long var3 = SystemClock.elapsedRealtime();
         int var1 = var2;
         if (this.mSAConfigOptions.mMaxRequestInterval > this.mSAConfigOptions.mMinRequestInterval) {
            var1 = var2 + (new Random()).nextInt(this.mSAConfigOptions.mMaxRequestInterval - this.mSAConfigOptions.mMinRequestInterval + 1);
         }

         this.mSharedPreferences.edit().putLong("sensorsdata.request.time", var3).putInt("sensorsdata.request.time.random", var1).apply();
      }
   }

   public void applySDKConfigFromCache() {
      Exception var10000;
      label45: {
         SensorsDataSDKRemoteConfig var2;
         boolean var10001;
         label48: {
            try {
               var2 = this.toSDKRemoteConfig((String)this.mPersistentRemoteSDKConfig.get());
               StringBuilder var3 = new StringBuilder();
               var3.append("Cache remote config is ");
               var3.append(var2.toString());
               SALog.i("SA.SensorsDataRemoteManager", var3.toString());
               if (this.mSensorsDataAPI == null) {
                  break label48;
               }

               if (var2.isDisableDebugMode()) {
                  this.mSensorsDataAPI.setDebugMode(SensorsDataAPI.DebugMode.DEBUG_OFF);
                  SALog.i("SA.SensorsDataRemoteManager", "Set DebugOff Mode");
               }
            } catch (Exception var8) {
               var10000 = var8;
               var10001 = false;
               break label45;
            }

            boolean var1;
            try {
               var1 = var2.isDisableSDK();
            } catch (Exception var7) {
               var10000 = var7;
               var10001 = false;
               break label45;
            }

            if (var1) {
               try {
                  this.mSensorsDataAPI.flush();
                  SALog.i("SA.SensorsDataRemoteManager", "DisableSDK is true");
               } catch (Exception var6) {
                  Exception var10 = var6;

                  try {
                     SALog.printStackTrace(var10);
                  } catch (Exception var5) {
                     var10000 = var5;
                     var10001 = false;
                     break label45;
                  }
               }
            }
         }

         try {
            mSDKRemoteConfig = var2;
            return;
         } catch (Exception var4) {
            var10000 = var4;
            var10001 = false;
         }
      }

      Exception var9 = var10000;
      SALog.printStackTrace(var9);
   }

   public void pullSDKConfigFromServer() {
      if (this.mSAConfigOptions != null) {
         if (!this.mSAConfigOptions.mDisableRandomTimeRequestRemoteConfig && this.mSAConfigOptions.mMinRequestInterval <= this.mSAConfigOptions.mMaxRequestInterval) {
            if (this.mSensorsDataEncrypt != null && this.mSensorsDataEncrypt.isPublicSecretKeyNull()) {
               this.requestRemoteConfig(BaseSensorsDataSDKRemoteManager.RandomTimeType.RandomTimeTypeWrite, false);
               SALog.i("SA.SensorsDataRemoteManager", "remote config: Request remote config because encrypt key is null");
            } else {
               if (this.isRequestValid()) {
                  this.requestRemoteConfig(BaseSensorsDataSDKRemoteManager.RandomTimeType.RandomTimeTypeWrite, true);
                  SALog.i("SA.SensorsDataRemoteManager", "remote config: Request remote config because satisfy the random request condition");
               }

            }
         } else {
            this.requestRemoteConfig(BaseSensorsDataSDKRemoteManager.RandomTimeType.RandomTimeTypeClean, true);
            SALog.i("SA.SensorsDataRemoteManager", "remote config: Request remote config because disableRandomTimeRequestRemoteConfig or minHourInterval greater than maxHourInterval");
         }
      }
   }

   public void requestRemoteConfig(BaseSensorsDataSDKRemoteManager.RandomTimeType var1, boolean var2) {
      if (this.mSensorsDataAPI != null && !this.mSensorsDataAPI.isNetworkRequestEnable()) {
         SALog.i("SA.SensorsDataRemoteManager", "Close network request");
      } else if (this.mDisableDefaultRemoteConfig) {
         SALog.i("SA.SensorsDataRemoteManager", "disableDefaultRemoteConfig is true");
      } else {
         int var3 = null.$SwitchMap$com$sensorsdata$analytics$android$sdk$remote$BaseSensorsDataSDKRemoteManager$RandomTimeType[var1.ordinal()];
         if (var3 != 1) {
            if (var3 == 2) {
               this.cleanRemoteRequestRandomTime();
            }
         } else {
            this.writeRemoteRequestRandomTime();
         }

         CountDownTimer var4 = this.mPullSDKConfigCountDownTimer;
         if (var4 != null) {
            var4.cancel();
            this.mPullSDKConfigCountDownTimer = null;
         }

         var4 = new CountDownTimer(this, 90000L, 30000L, var2) {
            final SensorsDataRemoteManager this$0;
            final boolean val$enableConfigV;

            {
               this.this$0 = var1;
               this.val$enableConfigV = var6;
            }

            public void onFinish() {
            }

            public void onTick(long var1) {
               this.this$0.requestRemoteConfig(this.val$enableConfigV, new HttpCallback.StringCallback(this) {
                  final <undefinedtype> this$1;

                  {
                     this.this$1 = var1;
                  }

                  public void onAfter() {
                  }

                  public void onFailure(int var1, String var2) {
                     if (var1 == 304 || var1 == 404) {
                        this.this$1.this$0.resetPullSDKConfigTimer();
                     }

                     StringBuilder var3 = new StringBuilder();
                     var3.append("Remote request failed,responseCode is ");
                     var3.append(var1);
                     var3.append(",errorMessage is ");
                     var3.append(var2);
                     SALog.i("SA.SensorsDataRemoteManager", var3.toString());
                  }

                  public void onResponse(String var1) {
                     this.this$1.this$0.resetPullSDKConfigTimer();
                     if (!TextUtils.isEmpty(var1)) {
                        SensorsDataSDKRemoteConfig var2 = this.this$1.this$0.toSDKRemoteConfig(var1);

                        try {
                           if (this.this$1.this$0.mSensorsDataEncrypt != null && var2.getPublicKey() != null) {
                              this.this$1.this$0.mSensorsDataEncrypt.saveSecretKey(var2.getPublicKey(), var2.getPkv());
                           }
                        } catch (Exception var4) {
                           SALog.printStackTrace(var4);
                        }

                        this.this$1.this$0.setSDKRemoteConfig(var2);
                     }

                     StringBuilder var5 = new StringBuilder();
                     var5.append("Remote request was successful,response data is ");
                     var5.append(var1);
                     SALog.i("SA.SensorsDataRemoteManager", var5.toString());
                  }
               });
            }
         };
         this.mPullSDKConfigCountDownTimer = var4;
         var4.start();
      }
   }

   public void resetPullSDKConfigTimer() {
      // $FF: Couldn't be decompiled
   }

   protected void setSDKRemoteConfig(SensorsDataSDKRemoteConfig var1) {
      try {
         JSONObject var3 = new JSONObject();
         String var2 = var1.toJson().toString();
         var3.put("$app_remote_config", var2);
         SensorsDataAPI.sharedInstance().trackInternal("$AppRemoteConfigChanged", var3);
         SensorsDataAPI.sharedInstance().flushSync();
         this.mPersistentRemoteSDKConfig.commit(var2);
         SALog.i("SA.SensorsDataRemoteManager", "Save remote data");
         if (1 == var1.getEffectMode()) {
            this.applySDKConfigFromCache();
            SALog.i("SA.SensorsDataRemoteManager", "The remote configuration takes effect immediately");
         }
      } catch (Exception var4) {
         SALog.printStackTrace(var4);
      }

   }
}
