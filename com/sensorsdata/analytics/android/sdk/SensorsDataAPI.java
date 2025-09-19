package com.sensorsdata.analytics.android.sdk;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.SharedPreferences;
import android.database.ContentObserver;
import android.net.Uri;
import android.os.SystemClock;
import android.os.Build.VERSION;
import android.text.TextUtils;
import android.view.View;
import android.view.Window;
import android.webkit.WebView;
import com.sensorsdata.analytics.android.sdk.data.DbAdapter;
import com.sensorsdata.analytics.android.sdk.data.DbParams;
import com.sensorsdata.analytics.android.sdk.data.persistent.PersistentDistinctId;
import com.sensorsdata.analytics.android.sdk.data.persistent.PersistentSuperProperties;
import com.sensorsdata.analytics.android.sdk.deeplink.SensorsDataDeepLinkCallback;
import com.sensorsdata.analytics.android.sdk.remote.BaseSensorsDataSDKRemoteManager;
import com.sensorsdata.analytics.android.sdk.util.AopUtil;
import com.sensorsdata.analytics.android.sdk.util.ChannelUtils;
import com.sensorsdata.analytics.android.sdk.util.JSONUtils;
import com.sensorsdata.analytics.android.sdk.util.NetworkUtils;
import com.sensorsdata.analytics.android.sdk.util.OaidHelper;
import com.sensorsdata.analytics.android.sdk.util.SADataHelper;
import com.sensorsdata.analytics.android.sdk.util.SensorsDataUtils;
import com.sensorsdata.analytics.android.sdk.util.TimeUtils;
import java.lang.reflect.Method;
import java.net.URLDecoder;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public class SensorsDataAPI extends AbstractSensorsDataAPI {
   static String ANDROID_PLUGIN_VERSION;
   static final String MIN_PLUGIN_VERSION = "3.0.0";
   static final String VERSION = "5.1.0";
   public static final int VTRACK_SUPPORTED_MIN_API = 16;

   SensorsDataAPI() {
   }

   SensorsDataAPI(Context var1, String var2, DebugMode var3) {
      super(var1, var2, var3);
   }

   private static SensorsDataAPI getInstance(Context var0, String var1, DebugMode var2) {
      if (var0 == null) {
         return new SensorsDataAPIEmptyImplementation();
      } else {
         Map var4 = sInstanceMap;
         synchronized(var4){}

         Throwable var10000;
         boolean var10001;
         label196: {
            SensorsDataAPI var3;
            Context var5;
            try {
               var5 = var0.getApplicationContext();
               var3 = (SensorsDataAPI)sInstanceMap.get(var5);
            } catch (Throwable var25) {
               var10000 = var25;
               var10001 = false;
               break label196;
            }

            SensorsDataAPI var26 = var3;
            if (var3 == null) {
               try {
                  var26 = new SensorsDataAPI(var5, var1, var2);
                  sInstanceMap.put(var5, var26);
               } catch (Throwable var24) {
                  var10000 = var24;
                  var10001 = false;
                  break label196;
               }
            }

            label183:
            try {
               return var26;
            } catch (Throwable var23) {
               var10000 = var23;
               var10001 = false;
               break label183;
            }
         }

         while(true) {
            Throwable var27 = var10000;

            try {
               throw var27;
            } catch (Throwable var22) {
               var10000 = var22;
               var10001 = false;
               continue;
            }
         }
      }
   }

   public static SensorsDataAPI sharedInstance() {
      if (isSDKDisabled()) {
         return new SensorsDataAPIEmptyImplementation();
      } else {
         Map var0 = sInstanceMap;
         synchronized(var0){}

         Throwable var10000;
         boolean var10001;
         label145: {
            try {
               if (sInstanceMap.size() > 0) {
                  Iterator var1 = sInstanceMap.values().iterator();
                  if (var1.hasNext()) {
                     SensorsDataAPI var16 = (SensorsDataAPI)var1.next();
                     return var16;
                  }
               }
            } catch (Throwable var13) {
               var10000 = var13;
               var10001 = false;
               break label145;
            }

            label142:
            try {
               SensorsDataAPIEmptyImplementation var15 = new SensorsDataAPIEmptyImplementation();
               return var15;
            } catch (Throwable var12) {
               var10000 = var12;
               var10001 = false;
               break label142;
            }
         }

         while(true) {
            Throwable var14 = var10000;

            try {
               throw var14;
            } catch (Throwable var11) {
               var10000 = var11;
               var10001 = false;
               continue;
            }
         }
      }
   }

   public static SensorsDataAPI sharedInstance(Context var0) {
      if (isSDKDisabled()) {
         return new SensorsDataAPIEmptyImplementation();
      } else if (var0 == null) {
         return new SensorsDataAPIEmptyImplementation();
      } else {
         Map var1 = sInstanceMap;
         synchronized(var1){}

         Throwable var10000;
         boolean var10001;
         label201: {
            SensorsDataAPI var22;
            try {
               var0 = var0.getApplicationContext();
               var22 = (SensorsDataAPI)sInstanceMap.get(var0);
            } catch (Throwable var21) {
               var10000 = var21;
               var10001 = false;
               break label201;
            }

            if (var22 == null) {
               label195:
               try {
                  SALog.i("SA.SensorsDataAPI", "The static method sharedInstance(context, serverURL, debugMode) should be called before calling sharedInstance()");
                  SensorsDataAPIEmptyImplementation var23 = new SensorsDataAPIEmptyImplementation();
                  return var23;
               } catch (Throwable var19) {
                  var10000 = var19;
                  var10001 = false;
                  break label195;
               }
            } else {
               label197:
               try {
                  return var22;
               } catch (Throwable var20) {
                  var10000 = var20;
                  var10001 = false;
                  break label197;
               }
            }
         }

         while(true) {
            Throwable var24 = var10000;

            try {
               throw var24;
            } catch (Throwable var18) {
               var10000 = var18;
               var10001 = false;
               continue;
            }
         }
      }
   }

   @Deprecated
   public static SensorsDataAPI sharedInstance(Context var0, SAConfigOptions var1) {
      mSAConfigOptions = var1;
      SensorsDataAPI var2 = getInstance(var0, var1.mServerUrl, SensorsDataAPI.DebugMode.DEBUG_OFF);
      if (!var2.mSDKConfigInit) {
         var2.applySAConfigOptions();
      }

      return var2;
   }

   @Deprecated
   public static SensorsDataAPI sharedInstance(Context var0, String var1) {
      return getInstance(var0, var1, SensorsDataAPI.DebugMode.DEBUG_OFF);
   }

   @Deprecated
   public static SensorsDataAPI sharedInstance(Context var0, String var1, DebugMode var2) {
      return getInstance(var0, var1, var2);
   }

   public static void startWithConfigOptions(Context var0, SAConfigOptions var1) {
      if (var0 != null && var1 != null) {
         mSAConfigOptions = var1;
         SensorsDataAPI var2 = getInstance(var0, var1.mServerUrl, SensorsDataAPI.DebugMode.DEBUG_OFF);
         if (!var2.mSDKConfigInit) {
            var2.applySAConfigOptions();
         }

      } else {
         throw new NullPointerException("Context、SAConfigOptions 不可以为 null");
      }
   }

   public void addHeatMapActivities(List<Class<?>> var1) {
      if (var1 != null) {
         Exception var10000;
         label48: {
            boolean var10001;
            try {
               if (var1.size() == 0) {
                  return;
               }
            } catch (Exception var7) {
               var10000 = var7;
               var10001 = false;
               break label48;
            }

            Iterator var8;
            try {
               var8 = var1.iterator();
            } catch (Exception var6) {
               var10000 = var6;
               var10001 = false;
               break label48;
            }

            while(true) {
               Class var3;
               try {
                  if (!var8.hasNext()) {
                     return;
                  }

                  var3 = (Class)var8.next();
               } catch (Exception var5) {
                  var10000 = var5;
                  var10001 = false;
                  break;
               }

               if (var3 != null) {
                  try {
                     int var2 = var3.hashCode();
                     if (!this.mHeatMapActivities.contains(var2)) {
                        this.mHeatMapActivities.add(var2);
                     }
                  } catch (Exception var4) {
                     var10000 = var4;
                     var10001 = false;
                     break;
                  }
               }
            }
         }

         Exception var9 = var10000;
         SALog.printStackTrace(var9);
      }

   }

   public void addHeatMapActivity(Class<?> var1) {
      if (var1 != null) {
         try {
            this.mHeatMapActivities.add(var1.hashCode());
         } catch (Exception var2) {
            SALog.printStackTrace(var2);
         }

      }
   }

   public void addVisualizedAutoTrackActivities(List<Class<?>> var1) {
      if (var1 != null) {
         Exception var10000;
         label48: {
            boolean var10001;
            try {
               if (var1.size() == 0) {
                  return;
               }
            } catch (Exception var7) {
               var10000 = var7;
               var10001 = false;
               break label48;
            }

            Iterator var8;
            try {
               var8 = var1.iterator();
            } catch (Exception var6) {
               var10000 = var6;
               var10001 = false;
               break label48;
            }

            while(true) {
               Class var3;
               try {
                  if (!var8.hasNext()) {
                     return;
                  }

                  var3 = (Class)var8.next();
               } catch (Exception var5) {
                  var10000 = var5;
                  var10001 = false;
                  break;
               }

               if (var3 != null) {
                  try {
                     int var2 = var3.hashCode();
                     if (!this.mVisualizedAutoTrackActivities.contains(var2)) {
                        this.mVisualizedAutoTrackActivities.add(var2);
                     }
                  } catch (Exception var4) {
                     var10000 = var4;
                     var10001 = false;
                     break;
                  }
               }
            }
         }

         Exception var9 = var10000;
         SALog.printStackTrace(var9);
      }

   }

   public void addVisualizedAutoTrackActivity(Class<?> var1) {
      if (var1 != null) {
         try {
            this.mVisualizedAutoTrackActivities.add(var1.hashCode());
         } catch (Exception var2) {
            SALog.printStackTrace(var2);
         }

      }
   }

   public void clearGPSLocation() {
      mGPSLocation = null;
   }

   public void clearLastScreenUrl() {
      if (this.mClearReferrerWhenAppEnd) {
         this.mLastScreenUrl = null;
      }

   }

   public void clearReferrerWhenAppEnd() {
      this.mClearReferrerWhenAppEnd = true;
   }

   public void clearSuperProperties() {
      this.mTrackTaskManager.addTrackEventTask(new Runnable(this) {
         final SensorsDataAPI this$0;

         {
            this.this$0 = var1;
         }

         public void run() {
            // $FF: Couldn't be decompiled
         }
      });
   }

   public void clearTrackTimer() {
      this.mTrackTaskManager.addTrackEventTask(new Runnable(this) {
         final SensorsDataAPI this$0;

         {
            this.this$0 = var1;
         }

         public void run() {
            // $FF: Couldn't be decompiled
         }
      });
   }

   public void deleteAll() {
      this.mTrackTaskManager.addTrackEventTask(new Runnable(this) {
         final SensorsDataAPI this$0;

         {
            this.this$0 = var1;
         }

         public void run() {
            this.this$0.mMessages.deleteAll();
         }
      });
   }

   public void disableAutoTrack(AutoTrackEventType var1) {
      this.ignoreAutoTrackEventType(var1);
   }

   public void disableAutoTrack(List<AutoTrackEventType> var1) {
      this.ignoreAutoTrackEventType(var1);
   }

   public void enableAppHeatMapConfirmDialog(boolean var1) {
      mSAConfigOptions.enableHeatMapConfirmDialog(var1);
   }

   @Deprecated
   public void enableAutoTrack() {
      ArrayList var1 = new ArrayList();
      var1.add(SensorsDataAPI.AutoTrackEventType.APP_START);
      var1.add(SensorsDataAPI.AutoTrackEventType.APP_END);
      var1.add(SensorsDataAPI.AutoTrackEventType.APP_VIEW_SCREEN);
      this.enableAutoTrack(var1);
   }

   public void enableAutoTrack(List<AutoTrackEventType> var1) {
      if (var1 != null) {
         Exception var10000;
         label37: {
            boolean var10001;
            try {
               if (var1.isEmpty()) {
                  return;
               }
            } catch (Exception var7) {
               var10000 = var7;
               var10001 = false;
               break label37;
            }

            Iterator var4;
            try {
               this.mAutoTrack = true;
               var4 = var1.iterator();
            } catch (Exception var6) {
               var10000 = var6;
               var10001 = false;
               break label37;
            }

            while(true) {
               try {
                  if (!var4.hasNext()) {
                     return;
                  }

                  AutoTrackEventType var9 = (AutoTrackEventType)var4.next();
                  SAConfigOptions var3 = mSAConfigOptions;
                  int var2 = mSAConfigOptions.mAutoTrackEventType;
                  var3.setAutoTrackEventType(var9.eventValue | var2);
               } catch (Exception var5) {
                  var10000 = var5;
                  var10001 = false;
                  break;
               }
            }
         }

         Exception var8 = var10000;
         SALog.printStackTrace(var8);
      }

   }

   public void enableAutoTrackFragment(Class<?> var1) {
      this.mFragmentAPI.enableAutoTrackFragment(var1);
   }

   public void enableAutoTrackFragments(List<Class<?>> var1) {
      this.mFragmentAPI.enableAutoTrackFragments(var1);
   }

   public void enableDataCollect() {
      try {
         if (!mSAConfigOptions.isDataCollectEnable) {
            this.mContext.getContentResolver().notifyChange(DbParams.getInstance().getDataCollectUri(), (ContentObserver)null);
         }

         mSAConfigOptions.isDataCollectEnable = true;
         this.mAndroidId = SensorsDataUtils.getAndroidID(this.mContext);
         this.mDeviceInfo = this.setupDeviceInfo();
         this.mTrackTaskManager.setDataCollectEnable(true);
         if (this.mFirstDay.get() == null) {
            this.mFirstDay.commit(TimeUtils.formatTime(System.currentTimeMillis(), "yyyy-MM-dd"));
         }
      } catch (Exception var2) {
         SALog.printStackTrace(var2);
      }

   }

   public void enableHeatMap() {
      mSAConfigOptions.enableHeatMap(true);
   }

   public void enableLog(boolean var1) {
      SALog.setEnableLog(var1);
   }

   public void enableNetworkRequest(boolean var1) {
      this.mEnableNetworkRequest = var1;
   }

   public void enableReactNativeAutoTrack() {
      mSAConfigOptions.enableReactNativeAutoTrack(true);
   }

   public void enableTrackScreenOrientation(boolean var1) {
      Exception var10000;
      boolean var10001;
      if (var1) {
         label30: {
            try {
               if (this.mOrientationDetector == null) {
                  SensorsDataScreenOrientationDetector var2 = new SensorsDataScreenOrientationDetector(this.mContext, 3);
                  this.mOrientationDetector = var2;
               }
            } catch (Exception var4) {
               var10000 = var4;
               var10001 = false;
               break label30;
            }

            try {
               this.mOrientationDetector.enable();
               return;
            } catch (Exception var3) {
               var10000 = var3;
               var10001 = false;
            }
         }
      } else {
         try {
            if (this.mOrientationDetector != null) {
               this.mOrientationDetector.disable();
               this.mOrientationDetector = null;
            }

            return;
         } catch (Exception var5) {
            var10000 = var5;
            var10001 = false;
         }
      }

      Exception var6 = var10000;
      SALog.printStackTrace(var6);
   }

   public void enableVisualizedAutoTrack() {
      mSAConfigOptions.enableVisualizedAutoTrack(true);
   }

   public void enableVisualizedAutoTrackConfirmDialog(boolean var1) {
      mSAConfigOptions.enableVisualizedAutoTrackConfirmDialog(var1);
   }

   public void flush() {
      this.mMessages.flush();
   }

   public void flushSync() {
      this.mTrackTaskManager.addTrackEventTask(new Runnable(this) {
         final SensorsDataAPI this$0;

         {
            this.this$0 = var1;
         }

         public void run() {
            this.this$0.mMessages.flush();
         }
      });
   }

   public String getAnonymousId() {
      PersistentDistinctId var1 = this.mDistinctId;
      synchronized(var1){}

      Throwable var10000;
      boolean var10001;
      label123: {
         try {
            if (!mSAConfigOptions.isDataCollectEnable) {
               return "";
            }
         } catch (Throwable var14) {
            var10000 = var14;
            var10001 = false;
            break label123;
         }

         label117:
         try {
            String var15 = (String)this.mDistinctId.get();
            return var15;
         } catch (Throwable var13) {
            var10000 = var13;
            var10001 = false;
            break label117;
         }
      }

      while(true) {
         Throwable var2 = var10000;

         try {
            throw var2;
         } catch (Throwable var12) {
            var10000 = var12;
            var10001 = false;
            continue;
         }
      }
   }

   public String getCookie(boolean var1) {
      Exception var10000;
      boolean var10001;
      if (var1) {
         try {
            return URLDecoder.decode(this.mCookie, "UTF-8");
         } catch (Exception var3) {
            var10000 = var3;
            var10001 = false;
         }
      } else {
         try {
            String var5 = this.mCookie;
            return var5;
         } catch (Exception var4) {
            var10000 = var4;
            var10001 = false;
         }
      }

      Exception var2 = var10000;
      SALog.printStackTrace(var2);
      return null;
   }

   public String getDistinctId() {
      String var2 = this.getLoginId();
      String var1 = var2;
      if (TextUtils.isEmpty(var2)) {
         var1 = this.mLoginId;
      }

      return !TextUtils.isEmpty(var1) ? var1 : this.getAnonymousId();
   }

   public int getFlushBulkSize() {
      return mSAConfigOptions.mFlushBulkSize;
   }

   public int getFlushInterval() {
      return mSAConfigOptions.mFlushInterval;
   }

   int getFlushNetworkPolicy() {
      return mSAConfigOptions.mNetworkTypePolicy;
   }

   public List<Class> getIgnoredViewTypeList() {
      if (this.mIgnoredViewTypeList == null) {
         this.mIgnoredViewTypeList = new ArrayList();
      }

      return this.mIgnoredViewTypeList;
   }

   public JSONObject getLastScreenTrackProperties() {
      return this.mLastScreenTrackProperties;
   }

   public String getLastScreenUrl() {
      return this.mLastScreenUrl;
   }

   public String getLoginId() {
      return DbAdapter.getInstance().getLoginId();
   }

   @Deprecated
   public String getMainProcessName() {
      return this.mMainProcessName;
   }

   public long getMaxCacheSize() {
      return mSAConfigOptions.mMaxCacheSize;
   }

   public JSONObject getPresetProperties() {
      JSONObject var1 = new JSONObject();

      try {
         var1.put("$app_version", this.mDeviceInfo.get("$app_version"));
         var1.put("$lib", "Android");
         var1.put("$lib_version", "5.1.0");
         var1.put("$manufacturer", this.mDeviceInfo.get("$manufacturer"));
         var1.put("$model", this.mDeviceInfo.get("$model"));
         var1.put("$os", "Android");
         var1.put("$os_version", this.mDeviceInfo.get("$os_version"));
         var1.put("$screen_height", this.mDeviceInfo.get("$screen_height"));
         var1.put("$screen_width", this.mDeviceInfo.get("$screen_width"));
         String var2 = NetworkUtils.networkType(this.mContext);
         var1.put("$wifi", "WIFI".equals(var2));
         var1.put("$network_type", var2);
         var1.put("$carrier", this.mDeviceInfo.get("$carrier"));
         var1.put("$is_first_day", this.isFirstDay(System.currentTimeMillis()));
         var1.put("$app_id", this.mDeviceInfo.get("$app_id"));
         var1.put("$timezone_offset", this.mDeviceInfo.get("$timezone_offset"));
         if (this.mDeviceInfo.containsKey("$device_id")) {
            var1.put("$device_id", this.mDeviceInfo.get("$device_id"));
         }

         var1.put("$app_name", this.mDeviceInfo.get("$app_name"));
      } catch (Exception var3) {
         SALog.printStackTrace(var3);
      }

      return var1;
   }

   public String getSDKVersion() {
      return "5.1.0";
   }

   public String getScreenOrientation() {
      try {
         if (this.mOrientationDetector != null) {
            String var1 = this.mOrientationDetector.getOrientation();
            return var1;
         }
      } catch (Exception var2) {
         SALog.printStackTrace(var2);
      }

      return null;
   }

   public String getServerUrl() {
      return this.mServerUrl;
   }

   public int getSessionIntervalTime() {
      return this.mSessionTime;
   }

   public JSONObject getSuperProperties() {
      PersistentSuperProperties var1 = this.mSuperProperties;
      synchronized(var1){}

      Throwable var10000;
      boolean var10001;
      label180: {
         JSONObject var28;
         label179: {
            JSONException var2;
            try {
               try {
                  var28 = new JSONObject(((JSONObject)this.mSuperProperties.get()).toString());
                  break label179;
               } catch (JSONException var26) {
                  var2 = var26;
               }
            } catch (Throwable var27) {
               var10000 = var27;
               var10001 = false;
               break label180;
            }

            try {
               SALog.printStackTrace(var2);
               var28 = new JSONObject();
               return var28;
            } catch (Throwable var24) {
               var10000 = var24;
               var10001 = false;
               break label180;
            }
         }

         label173:
         try {
            return var28;
         } catch (Throwable var25) {
            var10000 = var25;
            var10001 = false;
            break label173;
         }
      }

      while(true) {
         Throwable var29 = var10000;

         try {
            throw var29;
         } catch (Throwable var23) {
            var10000 = var23;
            var10001 = false;
            continue;
         }
      }
   }

   public void identify(String var1) {
      try {
         SADataHelper.assertValue(var1);
      } catch (Exception var5) {
         SALog.printStackTrace(var5);
         return;
      }

      try {
         TrackTaskManager var3 = this.mTrackTaskManager;
         Runnable var2 = new Runnable(this, var1) {
            final SensorsDataAPI this$0;
            final String val$distinctId;

            {
               this.this$0 = var1;
               this.val$distinctId = var2;
            }

            public void run() {
               // $FF: Couldn't be decompiled
            }
         };
         var3.addTrackEventTask(var2);
      } catch (Exception var4) {
         SALog.printStackTrace(var4);
      }

   }

   public void ignoreAutoTrackActivities(List<Class<?>> var1) {
      if (var1 != null && var1.size() != 0) {
         if (this.mAutoTrackIgnoredActivities == null) {
            this.mAutoTrackIgnoredActivities = new ArrayList();
         }

         Iterator var3 = var1.iterator();

         while(var3.hasNext()) {
            Class var4 = (Class)var3.next();
            if (var4 != null) {
               int var2 = var4.hashCode();
               if (!this.mAutoTrackIgnoredActivities.contains(var2)) {
                  this.mAutoTrackIgnoredActivities.add(var2);
               }
            }
         }
      }

   }

   public void ignoreAutoTrackActivity(Class<?> var1) {
      if (var1 != null) {
         if (this.mAutoTrackIgnoredActivities == null) {
            this.mAutoTrackIgnoredActivities = new ArrayList();
         }

         try {
            int var2 = var1.hashCode();
            if (!this.mAutoTrackIgnoredActivities.contains(var2)) {
               this.mAutoTrackIgnoredActivities.add(var2);
            }
         } catch (Exception var3) {
            SALog.printStackTrace(var3);
         }

      }
   }

   @Deprecated
   public void ignoreAutoTrackEventType(AutoTrackEventType var1) {
      if (var1 != null) {
         if (mSAConfigOptions.mAutoTrackEventType != 0) {
            int var2 = mSAConfigOptions.mAutoTrackEventType | var1.eventValue;
            if (var2 == var1.eventValue) {
               mSAConfigOptions.setAutoTrackEventType(0);
            } else {
               mSAConfigOptions.setAutoTrackEventType(var1.eventValue ^ var2);
            }

            if (mSAConfigOptions.mAutoTrackEventType == 0) {
               this.mAutoTrack = false;
            }

         }
      }
   }

   @Deprecated
   public void ignoreAutoTrackEventType(List<AutoTrackEventType> var1) {
      if (var1 != null) {
         if (mSAConfigOptions.mAutoTrackEventType != 0) {
            Iterator var4 = var1.iterator();

            while(var4.hasNext()) {
               AutoTrackEventType var5 = (AutoTrackEventType)var4.next();
               if ((mSAConfigOptions.mAutoTrackEventType | var5.eventValue) == mSAConfigOptions.mAutoTrackEventType) {
                  SAConfigOptions var3 = mSAConfigOptions;
                  int var2 = mSAConfigOptions.mAutoTrackEventType;
                  var3.setAutoTrackEventType(var5.eventValue ^ var2);
               }
            }

            if (mSAConfigOptions.mAutoTrackEventType == 0) {
               this.mAutoTrack = false;
            }

         }
      }
   }

   public void ignoreAutoTrackFragment(Class<?> var1) {
      this.mFragmentAPI.ignoreAutoTrackFragment(var1);
   }

   public void ignoreAutoTrackFragments(List<Class<?>> var1) {
      this.mFragmentAPI.ignoreAutoTrackFragments(var1);
   }

   public void ignoreView(View var1) {
      if (var1 != null) {
         var1.setTag(R.id.sensors_analytics_tag_view_ignored, "1");
      }

   }

   public void ignoreView(View var1, boolean var2) {
      if (var1 != null) {
         int var3 = R.id.sensors_analytics_tag_view_ignored;
         String var4;
         if (var2) {
            var4 = "1";
         } else {
            var4 = "0";
         }

         var1.setTag(var3, var4);
      }

   }

   public void ignoreViewType(Class var1) {
      if (var1 != null) {
         if (this.mIgnoredViewTypeList == null) {
            this.mIgnoredViewTypeList = new ArrayList();
         }

         if (!this.mIgnoredViewTypeList.contains(var1)) {
            this.mIgnoredViewTypeList.add(var1);
         }

      }
   }

   public boolean isActivityAutoTrackAppClickIgnored(Class<?> var1) {
      boolean var2 = false;
      if (var1 == null) {
         return false;
      } else if (this.mAutoTrackIgnoredActivities != null && this.mAutoTrackIgnoredActivities.contains(var1.hashCode())) {
         return true;
      } else if (var1.getAnnotation(SensorsDataIgnoreTrackAppViewScreenAndAppClick.class) != null) {
         return true;
      } else {
         if (var1.getAnnotation(SensorsDataIgnoreTrackAppClick.class) != null) {
            var2 = true;
         }

         return var2;
      }
   }

   public boolean isActivityAutoTrackAppViewScreenIgnored(Class<?> var1) {
      boolean var2 = false;
      if (var1 == null) {
         return false;
      } else if (this.mAutoTrackIgnoredActivities != null && this.mAutoTrackIgnoredActivities.contains(var1.hashCode())) {
         return true;
      } else if (var1.getAnnotation(SensorsDataIgnoreTrackAppViewScreenAndAppClick.class) != null) {
         return true;
      } else {
         if (var1.getAnnotation(SensorsDataIgnoreTrackAppViewScreen.class) != null) {
            var2 = true;
         }

         return var2;
      }
   }

   public boolean isAutoTrackEnabled() {
      if (isSDKDisabled()) {
         return false;
      } else {
         if (this.mRemoteManager != null) {
            Boolean var1 = this.mRemoteManager.isAutoTrackEnabled();
            if (var1 != null) {
               return var1;
            }
         }

         return this.mAutoTrack;
      }
   }

   public boolean isAutoTrackEventTypeIgnored(int var1) {
      if (this.mRemoteManager != null) {
         Boolean var3 = this.mRemoteManager.isAutoTrackEventTypeIgnored(var1);
         if (var3 != null) {
            if (var3) {
               StringBuilder var4 = new StringBuilder();
               var4.append("remote config: ");
               var4.append(SensorsDataAPI.AutoTrackEventType.autoTrackEventName(var1));
               var4.append(" is ignored by remote config");
               SALog.i("SA.SensorsDataAPI", var4.toString());
            }

            return var3;
         }
      }

      boolean var2;
      if ((var1 | mSAConfigOptions.mAutoTrackEventType) != mSAConfigOptions.mAutoTrackEventType) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   public boolean isAutoTrackEventTypeIgnored(AutoTrackEventType var1) {
      return var1 == null ? false : this.isAutoTrackEventTypeIgnored(var1.eventValue);
   }

   public boolean isDebugMode() {
      return this.mDebugMode.isDebugMode();
   }

   public boolean isFragmentAutoTrackAppViewScreen(Class<?> var1) {
      return this.mFragmentAPI.isFragmentAutoTrackAppViewScreen(var1);
   }

   public boolean isHeatMapActivity(Class<?> var1) {
      if (var1 == null) {
         return false;
      } else {
         boolean var2;
         try {
            if (this.mHeatMapActivities.size() == 0) {
               return true;
            }

            var2 = this.mHeatMapActivities.contains(var1.hashCode());
         } catch (Exception var3) {
            SALog.printStackTrace(var3);
            return false;
         }

         if (var2) {
            return true;
         } else {
            return false;
         }
      }
   }

   public boolean isHeatMapEnabled() {
      return mSAConfigOptions.mHeatMapEnabled;
   }

   public boolean isNetworkRequestEnable() {
      return this.mEnableNetworkRequest;
   }

   public boolean isReactNativeAutoTrackEnabled() {
      return mSAConfigOptions.mRNAutoTrackEnabled;
   }

   public boolean isTrackFragmentAppViewScreenEnabled() {
      return this.mFragmentAPI.isTrackFragmentAppViewScreenEnabled();
   }

   public boolean isVisualizedAutoTrackActivity(Class<?> var1) {
      if (var1 == null) {
         return false;
      } else {
         boolean var2;
         try {
            if (this.mVisualizedAutoTrackActivities.size() == 0) {
               return true;
            }

            var2 = this.mVisualizedAutoTrackActivities.contains(var1.hashCode());
         } catch (Exception var3) {
            SALog.printStackTrace(var3);
            return false;
         }

         if (var2) {
            return true;
         } else {
            return false;
         }
      }
   }

   public boolean isVisualizedAutoTrackEnabled() {
      return mSAConfigOptions.mVisualizedEnabled;
   }

   public void itemDelete(String var1, String var2) {
      this.mTrackTaskManager.addTrackEventTask(new Runnable(this, var1, var2) {
         final SensorsDataAPI this$0;
         final String val$itemId;
         final String val$itemType;

         {
            this.this$0 = var1;
            this.val$itemType = var2;
            this.val$itemId = var3;
         }

         public void run() {
            this.this$0.trackItemEvent(this.val$itemType, this.val$itemId, EventType.ITEM_DELETE.getEventType(), System.currentTimeMillis(), (JSONObject)null);
         }
      });
   }

   public void itemSet(String var1, String var2, JSONObject var3) {
      this.mTrackTaskManager.addTrackEventTask(new Runnable(this, var1, var2, var3) {
         final SensorsDataAPI this$0;
         final String val$itemId;
         final String val$itemType;
         final JSONObject val$properties;

         {
            this.this$0 = var1;
            this.val$itemType = var2;
            this.val$itemId = var3;
            this.val$properties = var4;
         }

         public void run() {
            this.this$0.trackItemEvent(this.val$itemType, this.val$itemId, EventType.ITEM_SET.getEventType(), System.currentTimeMillis(), this.val$properties);
         }
      });
   }

   public void login(String var1) {
      this.login(var1, (JSONObject)null);
   }

   public void login(String var1, JSONObject var2) {
      try {
         SADataHelper.assertValue(var1);
      } catch (Exception var6) {
         SALog.printStackTrace(var6);
         return;
      }

      try {
         TrackTaskManager var3 = this.mTrackTaskManager;
         Runnable var4 = new Runnable(this, var1, var2) {
            final SensorsDataAPI this$0;
            final String val$loginId;
            final JSONObject val$properties;

            {
               this.this$0 = var1;
               this.val$loginId = var2;
               this.val$properties = var3;
            }

            public void run() {
               // $FF: Couldn't be decompiled
            }
         };
         var3.addTrackEventTask(var4);
      } catch (Exception var5) {
         SALog.printStackTrace(var5);
      }

   }

   public void logout() {
      try {
         TrackTaskManager var1 = this.mTrackTaskManager;
         Runnable var2 = new Runnable(this) {
            final SensorsDataAPI this$0;

            {
               this.this$0 = var1;
            }

            public void run() {
               // $FF: Couldn't be decompiled
            }
         };
         var1.addTrackEventTask(var2);
      } catch (Exception var3) {
         SALog.printStackTrace(var3);
      }

   }

   public void profileAppend(String var1, String var2) {
      this.mTrackTaskManager.addTrackEventTask(new Runnable(this, var2, var1) {
         final SensorsDataAPI this$0;
         final String val$property;
         final String val$value;

         {
            this.this$0 = var1;
            this.val$value = var2;
            this.val$property = var3;
         }

         public void run() {
            try {
               JSONArray var2 = new JSONArray();
               var2.put(this.val$value);
               JSONObject var1 = new JSONObject();
               var1.put(this.val$property, var2);
               this.this$0.trackEvent(EventType.PROFILE_APPEND, (String)null, var1, (String)null);
            } catch (Exception var3) {
               SALog.printStackTrace(var3);
            }

         }
      });
   }

   public void profileAppend(String var1, Set<String> var2) {
      this.mTrackTaskManager.addTrackEventTask(new Runnable(this, var2, var1) {
         final SensorsDataAPI this$0;
         final String val$property;
         final Set val$values;

         {
            this.this$0 = var1;
            this.val$values = var2;
            this.val$property = var3;
         }

         public void run() {
            // $FF: Couldn't be decompiled
         }
      });
   }

   public void profileDelete() {
      this.mTrackTaskManager.addTrackEventTask(new Runnable(this) {
         final SensorsDataAPI this$0;

         {
            this.this$0 = var1;
         }

         public void run() {
            try {
               this.this$0.trackEvent(EventType.PROFILE_DELETE, (String)null, (JSONObject)null, (String)null);
            } catch (Exception var2) {
               SALog.printStackTrace(var2);
            }

         }
      });
   }

   public void profileIncrement(String var1, Number var2) {
      this.mTrackTaskManager.addTrackEventTask(new Runnable(this, var1, var2) {
         final SensorsDataAPI this$0;
         final String val$property;
         final Number val$value;

         {
            this.this$0 = var1;
            this.val$property = var2;
            this.val$value = var3;
         }

         public void run() {
            try {
               SensorsDataAPI var3 = this.this$0;
               EventType var2 = EventType.PROFILE_INCREMENT;
               JSONObject var1 = new JSONObject();
               var3.trackEvent(var2, (String)null, var1.put(this.val$property, this.val$value), (String)null);
            } catch (Exception var4) {
               SALog.printStackTrace(var4);
            }

         }
      });
   }

   public void profileIncrement(Map<String, ? extends Number> var1) {
      this.mTrackTaskManager.addTrackEventTask(new Runnable(this, var1) {
         final SensorsDataAPI this$0;
         final Map val$properties;

         {
            this.this$0 = var1;
            this.val$properties = var2;
         }

         public void run() {
            try {
               SensorsDataAPI var2 = this.this$0;
               EventType var3 = EventType.PROFILE_INCREMENT;
               JSONObject var1 = new JSONObject(this.val$properties);
               var2.trackEvent(var3, (String)null, var1, (String)null);
            } catch (Exception var4) {
               SALog.printStackTrace(var4);
            }

         }
      });
   }

   public void profilePushId(String var1, String var2) {
      this.mTrackTaskManager.addTrackEventTask(new Runnable(this, var1, var2) {
         final SensorsDataAPI this$0;
         final String val$pushId;
         final String val$pushTypeKey;

         {
            this.this$0 = var1;
            this.val$pushTypeKey = var2;
            this.val$pushId = var3;
         }

         public void run() {
            try {
               SADataHelper.assertKey(this.val$pushTypeKey);
               if (TextUtils.isEmpty(this.val$pushId)) {
                  SALog.d("SA.SensorsDataAPI", "pushId is empty");
                  return;
               }

               String var2 = this.this$0.getDistinctId();
               StringBuilder var1 = new StringBuilder();
               var1.append(var2);
               var1.append(this.val$pushId);
               String var5 = var1.toString();
               SharedPreferences var6 = SensorsDataUtils.getSharedPreferences(this.this$0.mContext);
               StringBuilder var3 = new StringBuilder();
               var3.append("distinctId_");
               var3.append(this.val$pushTypeKey);
               if (!var6.getString(var3.toString(), "").equals(var5)) {
                  this.this$0.profileSet(this.val$pushTypeKey, this.val$pushId);
                  SharedPreferences.Editor var8 = var6.edit();
                  StringBuilder var7 = new StringBuilder();
                  var7.append("distinctId_");
                  var7.append(this.val$pushTypeKey);
                  var8.putString(var7.toString(), var5).apply();
               }
            } catch (Exception var4) {
               SALog.printStackTrace(var4);
            }

         }
      });
   }

   public void profileSet(String var1, Object var2) {
      this.mTrackTaskManager.addTrackEventTask(new Runnable(this, var1, var2) {
         final SensorsDataAPI this$0;
         final String val$property;
         final Object val$value;

         {
            this.this$0 = var1;
            this.val$property = var2;
            this.val$value = var3;
         }

         public void run() {
            try {
               SensorsDataAPI var1 = this.this$0;
               EventType var2 = EventType.PROFILE_SET;
               JSONObject var3 = new JSONObject();
               var1.trackEvent(var2, (String)null, var3.put(this.val$property, this.val$value), (String)null);
            } catch (Exception var4) {
               SALog.printStackTrace(var4);
            }

         }
      });
   }

   public void profileSet(JSONObject var1) {
      this.mTrackTaskManager.addTrackEventTask(new Runnable(this, var1) {
         final SensorsDataAPI this$0;
         final JSONObject val$properties;

         {
            this.this$0 = var1;
            this.val$properties = var2;
         }

         public void run() {
            try {
               this.this$0.trackEvent(EventType.PROFILE_SET, (String)null, this.val$properties, (String)null);
            } catch (Exception var2) {
               SALog.printStackTrace(var2);
            }

         }
      });
   }

   public void profileSetOnce(String var1, Object var2) {
      this.mTrackTaskManager.addTrackEventTask(new Runnable(this, var1, var2) {
         final SensorsDataAPI this$0;
         final String val$property;
         final Object val$value;

         {
            this.this$0 = var1;
            this.val$property = var2;
            this.val$value = var3;
         }

         public void run() {
            try {
               SensorsDataAPI var2 = this.this$0;
               EventType var1 = EventType.PROFILE_SET_ONCE;
               JSONObject var3 = new JSONObject();
               var2.trackEvent(var1, (String)null, var3.put(this.val$property, this.val$value), (String)null);
            } catch (Exception var4) {
               SALog.printStackTrace(var4);
            }

         }
      });
   }

   public void profileSetOnce(JSONObject var1) {
      this.mTrackTaskManager.addTrackEventTask(new Runnable(this, var1) {
         final SensorsDataAPI this$0;
         final JSONObject val$properties;

         {
            this.this$0 = var1;
            this.val$properties = var2;
         }

         public void run() {
            try {
               this.this$0.trackEvent(EventType.PROFILE_SET_ONCE, (String)null, this.val$properties, (String)null);
            } catch (Exception var2) {
               SALog.printStackTrace(var2);
            }

         }
      });
   }

   public void profileUnset(String var1) {
      this.mTrackTaskManager.addTrackEventTask(new Runnable(this, var1) {
         final SensorsDataAPI this$0;
         final String val$property;

         {
            this.this$0 = var1;
            this.val$property = var2;
         }

         public void run() {
            try {
               SensorsDataAPI var1 = this.this$0;
               EventType var2 = EventType.PROFILE_UNSET;
               JSONObject var3 = new JSONObject();
               var1.trackEvent(var2, (String)null, var3.put(this.val$property, true), (String)null);
            } catch (Exception var4) {
               SALog.printStackTrace(var4);
            }

         }
      });
   }

   public void profileUnsetPushId(String var1) {
      this.mTrackTaskManager.addTrackEventTask(new Runnable(this, var1) {
         final SensorsDataAPI this$0;
         final String val$pushTypeKey;

         {
            this.this$0 = var1;
            this.val$pushTypeKey = var2;
         }

         public void run() {
            try {
               SADataHelper.assertKey(this.val$pushTypeKey);
               String var1 = this.this$0.getDistinctId();
               SharedPreferences var2 = SensorsDataUtils.getSharedPreferences(this.this$0.mContext);
               StringBuilder var3 = new StringBuilder();
               var3.append("distinctId_");
               var3.append(this.val$pushTypeKey);
               String var5 = var3.toString();
               if (var2.getString(var5, "").startsWith(var1)) {
                  this.this$0.profileUnset(this.val$pushTypeKey);
                  var2.edit().remove(var5).apply();
               }
            } catch (Exception var4) {
               SALog.printStackTrace(var4);
            }

         }
      });
   }

   public void registerDynamicSuperProperties(SensorsDataDynamicSuperProperties var1) {
      this.mDynamicSuperPropertiesCallBack = var1;
   }

   public void registerSuperProperties(JSONObject var1) {
      this.mTrackTaskManager.addTrackEventTask(new Runnable(this, var1) {
         final SensorsDataAPI this$0;
         final JSONObject val$superProperties;

         {
            this.this$0 = var1;
            this.val$superProperties = var2;
         }

         public void run() {
            // $FF: Couldn't be decompiled
         }
      });
   }

   public void removeTimer(String var1) {
      this.mTrackTaskManager.addTrackEventTask(new Runnable(this, var1) {
         final SensorsDataAPI this$0;
         final String val$eventName;

         {
            this.this$0 = var1;
            this.val$eventName = var2;
         }

         public void run() {
            // $FF: Couldn't be decompiled
         }
      });
   }

   public void resetAnonymousId() {
      // $FF: Couldn't be decompiled
   }

   public void resumeAutoTrackActivities(List<Class<?>> var1) {
      if (var1 != null && var1.size() != 0) {
         if (this.mAutoTrackIgnoredActivities == null) {
            this.mAutoTrackIgnoredActivities = new ArrayList();
         }

         Exception var10000;
         label40: {
            boolean var10001;
            Iterator var7;
            try {
               var7 = var1.iterator();
            } catch (Exception var6) {
               var10000 = var6;
               var10001 = false;
               break label40;
            }

            while(true) {
               Class var3;
               try {
                  if (!var7.hasNext()) {
                     return;
                  }

                  var3 = (Class)var7.next();
               } catch (Exception var5) {
                  var10000 = var5;
                  var10001 = false;
                  break;
               }

               if (var3 != null) {
                  try {
                     int var2 = var3.hashCode();
                     if (this.mAutoTrackIgnoredActivities.contains(var2)) {
                        this.mAutoTrackIgnoredActivities.remove(var2);
                     }
                  } catch (Exception var4) {
                     var10000 = var4;
                     var10001 = false;
                     break;
                  }
               }
            }
         }

         Exception var8 = var10000;
         SALog.printStackTrace(var8);
      }

   }

   public void resumeAutoTrackActivity(Class<?> var1) {
      if (var1 != null) {
         if (this.mAutoTrackIgnoredActivities == null) {
            this.mAutoTrackIgnoredActivities = new ArrayList();
         }

         try {
            int var2 = var1.hashCode();
            if (this.mAutoTrackIgnoredActivities.contains(var2)) {
               this.mAutoTrackIgnoredActivities.remove(var2);
            }
         } catch (Exception var3) {
            SALog.printStackTrace(var3);
         }

      }
   }

   public void resumeIgnoredAutoTrackFragment(Class<?> var1) {
      this.mFragmentAPI.resumeIgnoredAutoTrackFragment(var1);
   }

   public void resumeIgnoredAutoTrackFragments(List<Class<?>> var1) {
      this.mFragmentAPI.resumeIgnoredAutoTrackFragments(var1);
   }

   public void resumeTrackScreenOrientation() {
      try {
         if (this.mOrientationDetector != null) {
            this.mOrientationDetector.enable();
         }
      } catch (Exception var2) {
         SALog.printStackTrace(var2);
      }

   }

   public void setCookie(String var1, boolean var2) {
      Exception var10000;
      boolean var10001;
      if (var2) {
         try {
            this.mCookie = URLEncoder.encode(var1, "UTF-8");
            return;
         } catch (Exception var3) {
            var10000 = var3;
            var10001 = false;
         }
      } else {
         try {
            this.mCookie = var1;
            return;
         } catch (Exception var4) {
            var10000 = var4;
            var10001 = false;
         }
      }

      Exception var5 = var10000;
      SALog.printStackTrace(var5);
   }

   public void setDeepLinkCallback(SensorsDataDeepLinkCallback var1) {
      this.mDeepLinkCallback = var1;
   }

   public void setFlushBulkSize(int var1) {
      if (var1 < 0) {
         SALog.i("SA.SensorsDataAPI", "The value of flushBulkSize is invalid");
      }

      mSAConfigOptions.setFlushBulkSize(var1);
   }

   public void setFlushInterval(int var1) {
      mSAConfigOptions.setFlushInterval(var1);
   }

   public void setFlushNetworkPolicy(int var1) {
      mSAConfigOptions.setNetworkTypePolicy(var1);
   }

   public void setGPSLocation(double var1, double var3) {
      try {
         if (mGPSLocation == null) {
            SensorsDataGPSLocation var5 = new SensorsDataGPSLocation();
            mGPSLocation = var5;
         }

         mGPSLocation.setLatitude((long)(var1 * Math.pow(10.0, 6.0)));
         mGPSLocation.setLongitude((long)(var3 * Math.pow(10.0, 6.0)));
      } catch (Exception var6) {
         SALog.printStackTrace(var6);
      }

   }

   public void setMaxCacheSize(long var1) {
      mSAConfigOptions.setMaxCacheSize(var1);
   }

   public void setServerUrl(String var1) {
      this.setServerUrl(var1, false);
   }

   public void setServerUrl(String var1, boolean var2) {
      Exception var10000;
      label91: {
         boolean var10001;
         if (var2) {
            BaseSensorsDataSDKRemoteManager var4;
            try {
               var4 = this.mRemoteManager;
            } catch (Exception var15) {
               var10000 = var15;
               var10001 = false;
               break label91;
            }

            if (var4 != null) {
               try {
                  this.mRemoteManager.requestRemoteConfig(BaseSensorsDataSDKRemoteManager.RandomTimeType.RandomTimeTypeWrite, false);
               } catch (Exception var14) {
                  Exception var17 = var14;

                  try {
                     SALog.printStackTrace(var17);
                  } catch (Exception var13) {
                     var10000 = var13;
                     var10001 = false;
                     break label91;
                  }
               }
            }
         }

         try {
            this.mOriginServerUrl = var1;
            var2 = TextUtils.isEmpty(var1);
         } catch (Exception var12) {
            var10000 = var12;
            var10001 = false;
            break label91;
         }

         if (var2) {
            try {
               this.mServerUrl = var1;
               SALog.i("SA.SensorsDataAPI", "Server url is null or empty.");
               return;
            } catch (Exception var6) {
               var10000 = var6;
               var10001 = false;
            }
         } else {
            label92: {
               Uri var18;
               StringBuilder var19;
               try {
                  var18 = Uri.parse(var1);
                  String var5 = var18.getHost();
                  if (!TextUtils.isEmpty(var5) && var5.contains("_")) {
                     var19 = new StringBuilder();
                     var19.append("Server url ");
                     var19.append(var1);
                     var19.append(" contains '_' is not recommend，see details: https://en.wikipedia.org/wiki/Hostname");
                     SALog.i("SA.SensorsDataAPI", var19.toString());
                  }
               } catch (Exception var11) {
                  var10000 = var11;
                  var10001 = false;
                  break label92;
               }

               label93: {
                  try {
                     if (this.mDebugMode == SensorsDataAPI.DebugMode.DEBUG_OFF) {
                        break label93;
                     }

                     var1 = var18.getPath();
                     if (TextUtils.isEmpty(var1)) {
                        return;
                     }
                  } catch (Exception var10) {
                     var10000 = var10;
                     var10001 = false;
                     break label92;
                  }

                  int var3;
                  try {
                     var3 = var1.lastIndexOf(47);
                  } catch (Exception var8) {
                     var10000 = var8;
                     var10001 = false;
                     break label92;
                  }

                  if (var3 == -1) {
                     return;
                  }

                  try {
                     var19 = new StringBuilder();
                     var19.append(var1.substring(0, var3));
                     var19.append("/debug");
                     var1 = var19.toString();
                     this.mServerUrl = var18.buildUpon().path(var1).build().toString();
                     return;
                  } catch (Exception var7) {
                     var10000 = var7;
                     var10001 = false;
                     break label92;
                  }
               }

               try {
                  this.mServerUrl = var1;
                  return;
               } catch (Exception var9) {
                  var10000 = var9;
                  var10001 = false;
               }
            }
         }
      }

      Exception var16 = var10000;
      SALog.printStackTrace(var16);
   }

   public void setSessionIntervalTime(int var1) {
      if (DbAdapter.getInstance() == null) {
         SALog.i("SA.SensorsDataAPI", "The static method sharedInstance(context, serverURL, debugMode) should be called before calling sharedInstance()");
      } else if (var1 >= 10000 && var1 <= 300000) {
         if (var1 != this.mSessionTime) {
            this.mSessionTime = var1;
            DbAdapter.getInstance().commitSessionIntervalTime(var1);
         }

      } else {
         StringBuilder var2 = new StringBuilder();
         var2.append("SessionIntervalTime:");
         var2.append(var1);
         var2.append(" is invalid, session interval time is between 10s and 300s.");
         SALog.i("SA.SensorsDataAPI", var2.toString());
      }
   }

   public void setTrackEventCallBack(SensorsDataTrackEventCallBack var1) {
      this.mTrackEventCallBack = var1;
   }

   public void setViewActivity(View var1, Activity var2) {
      if (var1 != null && var2 != null) {
         try {
            var1.setTag(R.id.sensors_analytics_tag_view_activity, var2);
         } catch (Exception var3) {
            SALog.printStackTrace(var3);
         }
      }

   }

   public void setViewFragmentName(View var1, String var2) {
      if (var1 != null) {
         try {
            if (!TextUtils.isEmpty(var2)) {
               var1.setTag(R.id.sensors_analytics_tag_view_fragment_name2, var2);
            }
         } catch (Exception var3) {
            SALog.printStackTrace(var3);
         }
      }

   }

   public void setViewID(Dialog var1, String var2) {
      if (var1 != null) {
         try {
            if (!TextUtils.isEmpty(var2) && var1.getWindow() != null) {
               var1.getWindow().getDecorView().setTag(R.id.sensors_analytics_tag_view_id, var2);
            }
         } catch (Exception var3) {
            SALog.printStackTrace(var3);
         }
      }

   }

   public void setViewID(View var1, String var2) {
      if (var1 != null && !TextUtils.isEmpty(var2)) {
         var1.setTag(R.id.sensors_analytics_tag_view_id, var2);
      }

   }

   public void setViewID(Object var1, String var2) {
      if (var1 != null) {
         Class var4 = null;

         Class var3;
         try {
            var3 = Class.forName("androidx.appcompat.app.AlertDialog");
         } catch (Exception var6) {
            var3 = null;
         }

         label73: {
            Class var5;
            try {
               var5 = Class.forName("androidx.appcompat.app.AlertDialog");
            } catch (Exception var11) {
               break label73;
            }

            var4 = var5;
         }

         if (var3 == null) {
            var3 = var4;
         }

         if (var3 != null) {
            Exception var10000;
            label79: {
               boolean var10001;
               try {
                  if (!var3.isInstance(var1)) {
                     return;
                  }
               } catch (Exception var10) {
                  var10000 = var10;
                  var10001 = false;
                  break label79;
               }

               Method var14;
               try {
                  if (TextUtils.isEmpty(var2)) {
                     return;
                  }

                  var14 = var1.getClass().getMethod("getWindow");
               } catch (Exception var9) {
                  var10000 = var9;
                  var10001 = false;
                  break label79;
               }

               if (var14 == null) {
                  return;
               }

               Window var12;
               try {
                  var12 = (Window)var14.invoke(var1);
               } catch (Exception var8) {
                  var10000 = var8;
                  var10001 = false;
                  break label79;
               }

               if (var12 == null) {
                  return;
               }

               try {
                  var12.getDecorView().setTag(R.id.sensors_analytics_tag_view_id, var2);
                  return;
               } catch (Exception var7) {
                  var10000 = var7;
                  var10001 = false;
               }
            }

            Exception var13 = var10000;
            SALog.printStackTrace(var13);
         }
      }
   }

   public void setViewProperties(View var1, JSONObject var2) {
      if (var1 != null && var2 != null) {
         var1.setTag(R.id.sensors_analytics_tag_view_properties, var2);
      }

   }

   @Deprecated
   public void showUpWebView(WebView var1, JSONObject var2, boolean var3, boolean var4) {
      if (android.os.Build.VERSION.SDK_INT < 17 && !var3) {
         SALog.d("SA.SensorsDataAPI", "For applications targeted to API level JELLY_BEAN or below, this feature NOT SUPPORTED");
      } else {
         if (var1 != null) {
            var1.getSettings().setJavaScriptEnabled(true);
            var1.addJavascriptInterface(new AppWebViewInterface(this.mContext, var2, var4), "SensorsData_APP_JS_Bridge");
            SensorsDataAutoTrackHelper.addWebViewVisualInterface(var1);
         }

      }
   }

   public void showUpWebView(WebView var1, boolean var2) {
      this.showUpWebView(var1, var2, (JSONObject)null);
   }

   @Deprecated
   public void showUpWebView(WebView var1, boolean var2, JSONObject var3) {
      this.showUpWebView(var1, var3, var2, false);
   }

   public void showUpWebView(WebView var1, boolean var2, boolean var3) {
      this.showUpWebView(var1, (JSONObject)null, var2, var3);
   }

   public void showUpX5WebView(Object var1) {
      this.showUpX5WebView(var1, false);
   }

   @Deprecated
   public void showUpX5WebView(Object var1, JSONObject var2, boolean var3, boolean var4) {
      Exception var10000;
      label51: {
         boolean var10001;
         label45: {
            try {
               if (android.os.Build.VERSION.SDK_INT >= 17) {
                  break label45;
               }
            } catch (Exception var10) {
               var10000 = var10;
               var10001 = false;
               break label51;
            }

            if (!var3) {
               try {
                  SALog.d("SA.SensorsDataAPI", "For applications targeted to API level JELLY_BEAN or below, this feature NOT SUPPORTED");
                  return;
               } catch (Exception var7) {
                  var10000 = var7;
                  var10001 = false;
                  break label51;
               }
            }
         }

         if (var1 == null) {
            return;
         }

         Method var5;
         try {
            var5 = var1.getClass().getMethod("addJavascriptInterface", Object.class, String.class);
         } catch (Exception var9) {
            var10000 = var9;
            var10001 = false;
            break label51;
         }

         if (var5 == null) {
            return;
         }

         try {
            AppWebViewInterface var6 = new AppWebViewInterface(this.mContext, var2, var4);
            var5.invoke(var1, var6, "SensorsData_APP_JS_Bridge");
            SensorsDataAutoTrackHelper.addWebViewVisualInterface((View)var1);
            return;
         } catch (Exception var8) {
            var10000 = var8;
            var10001 = false;
         }
      }

      Exception var11 = var10000;
      SALog.printStackTrace(var11);
   }

   public void showUpX5WebView(Object var1, boolean var2) {
      if (var1 != null) {
         Exception var10000;
         label34: {
            boolean var10001;
            Method var3;
            try {
               var3 = var1.getClass().getMethod("addJavascriptInterface", Object.class, String.class);
            } catch (Exception var6) {
               var10000 = var6;
               var10001 = false;
               break label34;
            }

            if (var3 == null) {
               return;
            }

            try {
               AppWebViewInterface var4 = new AppWebViewInterface(this.mContext, (JSONObject)null, var2);
               var3.invoke(var1, var4, "SensorsData_APP_JS_Bridge");
               SensorsDataAutoTrackHelper.addWebViewVisualInterface((View)var1);
               return;
            } catch (Exception var5) {
               var10000 = var5;
               var10001 = false;
            }
         }

         Exception var7 = var10000;
         SALog.printStackTrace(var7);
      }
   }

   public void startTrackThread() {
      if (this.mTrackTaskManagerThread == null || this.mTrackTaskManagerThread.isStopped()) {
         this.mTrackTaskManagerThread = new TrackTaskManagerThread();
         (new Thread(this.mTrackTaskManagerThread)).start();
         SALog.i("SA.SensorsDataAPI", "Data collection thread has been started");
      }

   }

   public void stopTrackScreenOrientation() {
      try {
         if (this.mOrientationDetector != null) {
            this.mOrientationDetector.disable();
         }
      } catch (Exception var2) {
         SALog.printStackTrace(var2);
      }

   }

   public void stopTrackThread() {
      if (this.mTrackTaskManagerThread != null && !this.mTrackTaskManagerThread.isStopped()) {
         this.mTrackTaskManagerThread.stop();
         SALog.i("SA.SensorsDataAPI", "Data collection thread has been stopped");
      }

   }

   public void track(String var1) {
      this.track(var1, (JSONObject)null);
   }

   public void track(String var1, JSONObject var2) {
      try {
         JSONObject var4 = this.getDynamicProperty();
         TrackTaskManager var3 = this.mTrackTaskManager;
         Runnable var5 = new Runnable(this, var1, var2, var4) {
            final SensorsDataAPI this$0;
            final JSONObject val$dynamicProperty;
            final String val$eventName;
            final JSONObject val$properties;

            {
               this.this$0 = var1;
               this.val$eventName = var2;
               this.val$properties = var3;
               this.val$dynamicProperty = var4;
            }

            public void run() {
               JSONObject var1 = ChannelUtils.checkOrSetChannelCallbackEvent(AbstractSensorsDataAPI.getConfigOptions().isAutoAddChannelCallbackEvent, this.val$eventName, this.val$properties, this.this$0.mContext);
               this.this$0.trackEvent(EventType.TRACK, this.val$eventName, var1, this.val$dynamicProperty, (String)null);
            }
         };
         var3.addTrackEventTask(var5);
      } catch (Exception var6) {
         SALog.printStackTrace(var6);
      }

   }

   public void trackAppCrash() {
      SensorsDataExceptionHandler.enableAppCrash();
   }

   public void trackAppInstall() {
      this.trackAppInstall((JSONObject)null, false);
   }

   public void trackAppInstall(JSONObject var1) {
      this.trackAppInstall(var1, false);
   }

   public void trackAppInstall(JSONObject var1, boolean var2) {
      this.trackInstallation("$AppInstall", var1, var2);
   }

   void trackChannelDebugInstallation() {
      this.mTrackTaskManager.addTrackEventTask(new Runnable(this) {
         final SensorsDataAPI this$0;

         {
            this.this$0 = var1;
         }

         public void run() {
            // $FF: Couldn't be decompiled
         }
      });
   }

   public void trackChannelEvent(String var1) {
      this.trackChannelEvent(var1, (JSONObject)null);
   }

   public void trackChannelEvent(String var1, JSONObject var2) {
      if (getConfigOptions().isAutoAddChannelCallbackEvent) {
         this.track(var1, var2);
      } else {
         var2 = JSONUtils.makeNewObject(var2);
         this.addTimeProperty(var2);
         this.transformInstallationTaskQueue(new Runnable(this, var2, var1) {
            final SensorsDataAPI this$0;
            final JSONObject val$_properties;
            final String val$eventName;

            {
               this.this$0 = var1;
               this.val$_properties = var2;
               this.val$eventName = var3;
            }

            public void run() {
               Exception var12;
               Exception var10000;
               label68: {
                  boolean var10001;
                  label71: {
                     label72: {
                        try {
                           this.val$_properties.put("$is_channel_callback_event", ChannelUtils.isFirstChannelEvent(this.val$eventName));
                           if (!ChannelUtils.hasUtmProperties(this.val$_properties)) {
                              ChannelUtils.mergeUtmByMetaData(this.this$0.mContext, this.val$_properties);
                           }
                        } catch (Exception var11) {
                           var10000 = var11;
                           var10001 = false;
                           break label72;
                        }

                        boolean var1;
                        try {
                           var1 = ChannelUtils.hasUtmProperties(this.val$_properties);
                        } catch (Exception var10) {
                           var10000 = var10;
                           var10001 = false;
                           break label72;
                        }

                        if (!var1) {
                           try {
                              var1 = this.val$_properties.has("$oaid");
                           } catch (Exception var9) {
                              var10000 = var9;
                              var10001 = false;
                              break label72;
                           }

                           if (var1) {
                              try {
                                 String var3 = this.val$_properties.optString("$oaid");
                                 this.val$_properties.put("$channel_device_info", ChannelUtils.getDeviceInfo(this.this$0.mContext, this.this$0.mAndroidId, var3));
                                 StringBuilder var2 = new StringBuilder();
                                 var2.append("properties has oaid ");
                                 var2.append(var3);
                                 SALog.i("SA.SensorsDataAPI", var2.toString());
                              } catch (Exception var8) {
                                 var10000 = var8;
                                 var10001 = false;
                                 break label72;
                              }
                           } else {
                              try {
                                 this.val$_properties.put("$channel_device_info", ChannelUtils.getDeviceInfo(this.this$0.mContext, this.this$0.mAndroidId, OaidHelper.getOAID(this.this$0.mContext)));
                              } catch (Exception var7) {
                                 var10000 = var7;
                                 var10001 = false;
                                 break label72;
                              }
                           }
                        }

                        try {
                           if (this.val$_properties.has("$oaid")) {
                              this.val$_properties.remove("$oaid");
                           }
                           break label71;
                        } catch (Exception var6) {
                           var10000 = var6;
                           var10001 = false;
                        }
                     }

                     var12 = var10000;

                     try {
                        SALog.printStackTrace(var12);
                     } catch (Exception var5) {
                        var10000 = var5;
                        var10001 = false;
                        break label68;
                     }
                  }

                  try {
                     this.this$0.trackEvent(EventType.TRACK, this.val$eventName, this.val$_properties, (String)null);
                     return;
                  } catch (Exception var4) {
                     var10000 = var4;
                     var10001 = false;
                  }
               }

               var12 = var10000;
               SALog.printStackTrace(var12);
            }
         });
      }
   }

   public void trackEventFromH5(String var1) {
      this.trackEventH5(var1);
   }

   public void trackEventFromH5(String var1, boolean var2) {
      Exception var10000;
      label47: {
         boolean var10001;
         try {
            if (TextUtils.isEmpty(var1)) {
               return;
            }
         } catch (Exception var7) {
            var10000 = var7;
            var10001 = false;
            break label47;
         }

         JSONObject var3;
         try {
            var3 = new JSONObject(var1);
         } catch (Exception var6) {
            var10000 = var6;
            var10001 = false;
            break label47;
         }

         if (var2) {
            try {
               label38: {
                  String var4 = var3.optString("server_url");
                  if (!TextUtils.isEmpty(var4)) {
                     ServerUrl var10 = new ServerUrl(var4);
                     ServerUrl var11 = new ServerUrl(this.mServerUrl);
                     if (var10.check(var11)) {
                        break label38;
                     }
                  }

                  return;
               }
            } catch (Exception var8) {
               var10000 = var8;
               var10001 = false;
               break label47;
            }
         }

         try {
            this.trackEventFromH5(var1);
            return;
         } catch (Exception var5) {
            var10000 = var5;
            var10001 = false;
         }
      }

      Exception var9 = var10000;
      SALog.printStackTrace(var9);
   }

   public void trackFragmentAppViewScreen() {
      this.mFragmentAPI.trackFragmentAppViewScreen();
   }

   public void trackInstallation(String var1) {
      this.trackInstallation(var1, (JSONObject)null, false);
   }

   public void trackInstallation(String var1, JSONObject var2) {
      this.trackInstallation(var1, var2, false);
   }

   public void trackInstallation(String var1, JSONObject var2, boolean var3) {
      var2 = JSONUtils.makeNewObject(var2);
      this.addTimeProperty(var2);
      this.transformInstallationTaskQueue(new Runnable(this, var3, var2, var1) {
         final SensorsDataAPI this$0;
         final JSONObject val$_properties;
         final boolean val$disableCallback;
         final String val$eventName;

         {
            this.this$0 = var1;
            this.val$disableCallback = var2;
            this.val$_properties = var3;
            this.val$eventName = var4;
         }

         public void run() {
            if (AbstractSensorsDataAPI.mIsMainProcess) {
               Exception var10000;
               Exception var29;
               label214: {
                  boolean var1;
                  boolean var10001;
                  label208: {
                     try {
                        if (this.val$disableCallback) {
                           var1 = (Boolean)this.this$0.mFirstTrackInstallationWithCallback.get();
                           break label208;
                        }
                     } catch (Exception var28) {
                        var10000 = var28;
                        var10001 = false;
                        break label214;
                     }

                     try {
                        var1 = (Boolean)this.this$0.mFirstTrackInstallation.get();
                     } catch (Exception var27) {
                        var10000 = var27;
                        var10001 = false;
                        break label214;
                     }
                  }

                  if (var1) {
                     boolean var2;
                     label197: {
                        label216: {
                           label195: {
                              label217: {
                                 label193: {
                                    label218: {
                                       try {
                                          if (!ChannelUtils.hasUtmProperties(this.val$_properties)) {
                                             ChannelUtils.mergeUtmByMetaData(this.this$0.mContext, this.val$_properties);
                                          }
                                       } catch (Exception var26) {
                                          var10000 = var26;
                                          var10001 = false;
                                          break label218;
                                       }

                                       try {
                                          var1 = ChannelUtils.hasUtmProperties(this.val$_properties);
                                       } catch (Exception var25) {
                                          var10000 = var25;
                                          var10001 = false;
                                          break label218;
                                       }

                                       if (var1) {
                                          var1 = false;
                                          break label193;
                                       }

                                       String var4;
                                       String var5;
                                       label184: {
                                          try {
                                             if (this.val$_properties.has("$oaid")) {
                                                var5 = this.val$_properties.optString("$oaid");
                                                var4 = ChannelUtils.getDeviceInfo(this.this$0.mContext, this.this$0.mAndroidId, var5);
                                                StringBuilder var6 = new StringBuilder();
                                                var6.append("properties has oaid ");
                                                var6.append(var5);
                                                SALog.i("SA.SensorsDataAPI", var6.toString());
                                                break label184;
                                             }
                                          } catch (Exception var24) {
                                             var10000 = var24;
                                             var10001 = false;
                                             break label218;
                                          }

                                          try {
                                             var5 = OaidHelper.getOAID(this.this$0.mContext);
                                             var4 = ChannelUtils.getDeviceInfo(this.this$0.mContext, this.this$0.mAndroidId, var5);
                                          } catch (Exception var23) {
                                             var10000 = var23;
                                             var10001 = false;
                                             break label218;
                                          }
                                       }

                                       String var32 = var4;

                                       try {
                                          if (this.val$_properties.has("$gaid")) {
                                             var32 = String.format("%s##gaid=%s", var4, this.val$_properties.optString("$gaid"));
                                          }
                                       } catch (Exception var22) {
                                          var10000 = var22;
                                          var10001 = false;
                                          break label218;
                                       }

                                       try {
                                          var1 = ChannelUtils.isGetDeviceInfo(this.this$0.mContext, this.this$0.mAndroidId, var5);
                                       } catch (Exception var21) {
                                          var10000 = var21;
                                          var10001 = false;
                                          break label218;
                                       }

                                       var2 = var1;

                                       try {
                                          this.val$_properties.put("$ios_install_source", var32);
                                          break label193;
                                       } catch (Exception var18) {
                                          var10000 = var18;
                                          var10001 = false;
                                          break label217;
                                       }
                                    }

                                    var29 = var10000;
                                    var1 = false;
                                    break label195;
                                 }

                                 var2 = var1;

                                 label219: {
                                    try {
                                       if (!this.val$_properties.has("$oaid")) {
                                          break label219;
                                       }
                                    } catch (Exception var20) {
                                       var10000 = var20;
                                       var10001 = false;
                                       break label217;
                                    }

                                    var2 = var1;

                                    try {
                                       this.val$_properties.remove("$oaid");
                                    } catch (Exception var17) {
                                       var10000 = var17;
                                       var10001 = false;
                                       break label217;
                                    }
                                 }

                                 var2 = var1;

                                 label220: {
                                    try {
                                       if (!this.val$_properties.has("$gaid")) {
                                          break label220;
                                       }
                                    } catch (Exception var19) {
                                       var10000 = var19;
                                       var10001 = false;
                                       break label217;
                                    }

                                    var2 = var1;

                                    try {
                                       this.val$_properties.remove("$gaid");
                                    } catch (Exception var16) {
                                       var10000 = var16;
                                       var10001 = false;
                                       break label217;
                                    }
                                 }

                                 var2 = var1;

                                 boolean var3;
                                 try {
                                    var3 = this.val$disableCallback;
                                 } catch (Exception var15) {
                                    var10000 = var15;
                                    var10001 = false;
                                    break label217;
                                 }

                                 var2 = var1;
                                 if (!var3) {
                                    break label197;
                                 }

                                 var2 = var1;

                                 try {
                                    this.val$_properties.put("$ios_install_disable_callback", var3);
                                    break label216;
                                 } catch (Exception var14) {
                                    var10000 = var14;
                                    var10001 = false;
                                 }
                              }

                              var29 = var10000;
                              var1 = var2;
                           }

                           try {
                              SALog.printStackTrace(var29);
                           } catch (Exception var11) {
                              var10000 = var11;
                              var10001 = false;
                              break label214;
                           }

                           var2 = var1;
                           break label197;
                        }

                        var2 = var1;
                     }

                     label128: {
                        JSONObject var30;
                        try {
                           this.this$0.trackEvent(EventType.TRACK, this.val$eventName, this.val$_properties, (String)null);
                           var30 = new JSONObject();
                           this.val$_properties.remove("$ios_install_disable_callback");
                           SensorsDataUtils.mergeJSONObject(this.val$_properties, var30);
                           Date var31 = new Date();
                           var30.put("$first_visit_time", var31);
                           if (AbstractSensorsDataAPI.mSAConfigOptions.mEnableMultipleChannelMatch) {
                              this.this$0.trackEvent(EventType.PROFILE_SET, (String)null, var30, (String)null);
                              break label128;
                           }
                        } catch (Exception var13) {
                           var10000 = var13;
                           var10001 = false;
                           break label214;
                        }

                        try {
                           this.this$0.trackEvent(EventType.PROFILE_SET_ONCE, (String)null, var30, (String)null);
                        } catch (Exception var10) {
                           var10000 = var10;
                           var10001 = false;
                           break label214;
                        }
                     }

                     label119: {
                        try {
                           if (this.val$disableCallback) {
                              this.this$0.mFirstTrackInstallationWithCallback.commit(false);
                              break label119;
                           }
                        } catch (Exception var12) {
                           var10000 = var12;
                           var10001 = false;
                           break label214;
                        }

                        try {
                           this.this$0.mFirstTrackInstallation.commit(false);
                        } catch (Exception var9) {
                           var10000 = var9;
                           var10001 = false;
                           break label214;
                        }
                     }

                     try {
                        ChannelUtils.saveCorrectTrackInstallation(this.this$0.mContext, var2);
                     } catch (Exception var8) {
                        var10000 = var8;
                        var10001 = false;
                        break label214;
                     }
                  }

                  try {
                     this.this$0.flushSync();
                     return;
                  } catch (Exception var7) {
                     var10000 = var7;
                     var10001 = false;
                  }
               }

               var29 = var10000;
               SALog.printStackTrace(var29);
            }
         }
      });
   }

   @Deprecated
   public void trackSignUp(String var1) {
      try {
         TrackTaskManager var2 = this.mTrackTaskManager;
         Runnable var3 = new Runnable(this, var1) {
            final SensorsDataAPI this$0;
            final String val$newDistinctId;

            {
               this.this$0 = var1;
               this.val$newDistinctId = var2;
            }

            public void run() {
               // $FF: Couldn't be decompiled
            }
         };
         var2.addTrackEventTask(var3);
      } catch (Exception var4) {
         SALog.printStackTrace(var4);
      }

   }

   @Deprecated
   public void trackSignUp(String var1, JSONObject var2) {
      try {
         TrackTaskManager var4 = this.mTrackTaskManager;
         Runnable var3 = new Runnable(this, var1, var2) {
            final SensorsDataAPI this$0;
            final String val$newDistinctId;
            final JSONObject val$properties;

            {
               this.this$0 = var1;
               this.val$newDistinctId = var2;
               this.val$properties = var3;
            }

            public void run() {
               // $FF: Couldn't be decompiled
            }
         };
         var4.addTrackEventTask(var3);
      } catch (Exception var5) {
         SALog.printStackTrace(var5);
      }

   }

   @Deprecated
   public void trackTimer(String var1) {
      this.trackTimer(var1, TimeUnit.MILLISECONDS);
   }

   @Deprecated
   public void trackTimer(String var1, TimeUnit var2) {
      long var3 = SystemClock.elapsedRealtime();
      this.mTrackTaskManager.addTrackEventTask(new Runnable(this, var1, var2, var3) {
         final SensorsDataAPI this$0;
         final String val$eventName;
         final long val$startTime;
         final TimeUnit val$timeUnit;

         {
            this.this$0 = var1;
            this.val$eventName = var2;
            this.val$timeUnit = var3;
            this.val$startTime = var4;
         }

         public void run() {
            // $FF: Couldn't be decompiled
         }
      });
   }

   @Deprecated
   public void trackTimerBegin(String var1) {
      this.trackTimer(var1);
   }

   @Deprecated
   public void trackTimerBegin(String var1, TimeUnit var2) {
      this.trackTimer(var1, var2);
   }

   public void trackTimerEnd(String var1) {
      this.trackTimerEnd(var1, (JSONObject)null);
   }

   public void trackTimerEnd(String var1, JSONObject var2) {
      long var3 = SystemClock.elapsedRealtime();
      this.mTrackTaskManager.addTrackEventTask(new Runnable(this, var1, var3, var2) {
         final SensorsDataAPI this$0;
         final long val$endTime;
         final String val$eventName;
         final JSONObject val$properties;

         {
            this.this$0 = var1;
            this.val$eventName = var2;
            this.val$endTime = var3;
            this.val$properties = var5;
         }

         public void run() {
            if (this.val$eventName != null) {
               label234: {
                  Map var1 = this.this$0.mTrackTimer;
                  synchronized(var1){}

                  Throwable var10000;
                  boolean var10001;
                  label233: {
                     EventTimer var2;
                     try {
                        var2 = (EventTimer)this.this$0.mTrackTimer.get(this.val$eventName);
                     } catch (Throwable var27) {
                        var10000 = var27;
                        var10001 = false;
                        break label233;
                     }

                     if (var2 != null) {
                        try {
                           var2.setEndTime(this.val$endTime);
                        } catch (Throwable var26) {
                           var10000 = var26;
                           var10001 = false;
                           break label233;
                        }
                     }

                     label219:
                     try {
                        break label234;
                     } catch (Throwable var25) {
                        var10000 = var25;
                        var10001 = false;
                        break label219;
                     }
                  }

                  while(true) {
                     Throwable var29 = var10000;

                     try {
                        throw var29;
                     } catch (Throwable var24) {
                        var10000 = var24;
                        var10001 = false;
                        continue;
                     }
                  }
               }
            }

            try {
               JSONObject var28 = ChannelUtils.checkOrSetChannelCallbackEvent(AbstractSensorsDataAPI.getConfigOptions().isAutoAddChannelCallbackEvent, this.val$eventName, this.val$properties, this.this$0.mContext);
               this.this$0.trackEvent(EventType.TRACK, this.val$eventName, var28, (String)null);
            } catch (Exception var23) {
               SALog.printStackTrace(var23);
            }

         }
      });
   }

   public void trackTimerPause(String var1) {
      this.trackTimerState(var1, true);
   }

   public void trackTimerResume(String var1) {
      this.trackTimerState(var1, false);
   }

   public String trackTimerStart(String var1) {
      try {
         String var2 = String.format("%s_%s_%s", var1, UUID.randomUUID().toString().replace("-", "_"), "SATimer");
         this.trackTimerBegin(var2, TimeUnit.SECONDS);
         this.trackTimerBegin(var1, TimeUnit.SECONDS);
         return var2;
      } catch (Exception var3) {
         SALog.printStackTrace(var3);
         return "";
      }
   }

   public void trackViewAppClick(View var1) {
      this.trackViewAppClick(var1, (JSONObject)null);
   }

   public void trackViewAppClick(View var1, JSONObject var2) {
      if (var1 != null) {
         JSONObject var3 = var2;
         if (var2 == null) {
            var3 = new JSONObject();
         }

         if (AopUtil.injectClickInfo(var1, var3, true)) {
            this.trackInternal("$AppClick", var3);
         }

      }
   }

   public void trackViewScreen(Activity var1) {
      this.mTrackTaskManager.addTrackEventTask(new Runnable(this, var1) {
         final SensorsDataAPI this$0;
         final Activity val$activity;

         {
            this.this$0 = var1;
            this.val$activity = var2;
         }

         public void run() {
            // $FF: Couldn't be decompiled
         }
      });
   }

   public void trackViewScreen(Object var1) {
      if (var1 != null) {
         Class var4 = null;

         Class var2;
         try {
            var2 = Class.forName("androidx.fragment.app.Fragment");
         } catch (Exception var7) {
            var2 = null;
         }

         Class var3;
         try {
            var3 = Class.forName("android.app.Fragment");
         } catch (Exception var6) {
            var3 = null;
         }

         label49: {
            Class var5;
            try {
               var5 = Class.forName("androidx.fragment.app.Fragment");
            } catch (Exception var8) {
               break label49;
            }

            var4 = var5;
         }

         if (var2 != null && var2.isInstance(var1) || var3 != null && var3.isInstance(var1) || var4 != null && var4.isInstance(var1)) {
            this.mTrackTaskManager.addTrackEventTask(new Runnable(this, var1) {
               final SensorsDataAPI this$0;
               final Object val$fragment;

               {
                  this.this$0 = var1;
                  this.val$fragment = var2;
               }

               public void run() {
                  Exception var10000;
                  label113: {
                     boolean var2;
                     String var7;
                     JSONObject var9;
                     boolean var10001;
                     try {
                        var9 = new JSONObject();
                        var7 = this.val$fragment.getClass().getCanonicalName();
                        var2 = this.val$fragment.getClass().isAnnotationPresent(SensorsDataFragmentTitle.class);
                     } catch (Exception var21) {
                        var10000 = var21;
                        var10001 = false;
                        break label113;
                     }

                     Object var8;
                     String var22;
                     label106: {
                        var8 = null;
                        if (var2) {
                           SensorsDataFragmentTitle var3;
                           try {
                              var3 = (SensorsDataFragmentTitle)this.val$fragment.getClass().getAnnotation(SensorsDataFragmentTitle.class);
                           } catch (Exception var20) {
                              var10000 = var20;
                              var10001 = false;
                              break label113;
                           }

                           if (var3 != null) {
                              try {
                                 var22 = var3.title();
                                 break label106;
                              } catch (Exception var19) {
                                 var10000 = var19;
                                 var10001 = false;
                                 break label113;
                              }
                           }
                        }

                        var22 = null;
                     }

                     int var1;
                     try {
                        var1 = android.os.Build.VERSION.SDK_INT;
                     } catch (Exception var18) {
                        var10000 = var18;
                        var10001 = false;
                        break label113;
                     }

                     String var6 = var7;
                     String var4 = var22;
                     if (var1 >= 11) {
                        Activity var5;
                        label91: {
                           label114: {
                              Method var23;
                              try {
                                 var23 = this.val$fragment.getClass().getMethod("getActivity");
                              } catch (Exception var17) {
                                 var10001 = false;
                                 break label114;
                              }

                              var5 = (Activity)var8;
                              if (var23 == null) {
                                 break label91;
                              }

                              try {
                                 var5 = (Activity)var23.invoke(this.val$fragment);
                                 break label91;
                              } catch (Exception var16) {
                                 var10001 = false;
                              }
                           }

                           var5 = (Activity)var8;
                        }

                        var6 = var7;
                        var4 = var22;
                        if (var5 != null) {
                           var4 = var22;

                           try {
                              if (TextUtils.isEmpty(var22)) {
                                 var4 = SensorsDataUtils.getActivityTitle(var5);
                              }
                           } catch (Exception var15) {
                              var10000 = var15;
                              var10001 = false;
                              break label113;
                           }

                           try {
                              var6 = String.format(Locale.CHINA, "%s|%s", var5.getClass().getCanonicalName(), var7);
                           } catch (Exception var14) {
                              var10000 = var14;
                              var10001 = false;
                              break label113;
                           }
                        }
                     }

                     try {
                        if (!TextUtils.isEmpty(var4)) {
                           var9.put("$title", var4);
                        }
                     } catch (Exception var13) {
                        var10000 = var13;
                        var10001 = false;
                        break label113;
                     }

                     label69: {
                        JSONObject var25;
                        try {
                           var9.put("$screen_name", var6);
                           Object var24 = this.val$fragment;
                           if (!(var24 instanceof ScreenAutoTracker)) {
                              break label69;
                           }

                           var25 = ((ScreenAutoTracker)var24).getTrackProperties();
                        } catch (Exception var12) {
                           var10000 = var12;
                           var10001 = false;
                           break label113;
                        }

                        if (var25 != null) {
                           try {
                              SensorsDataUtils.mergeJSONObject(var25, var9);
                           } catch (Exception var11) {
                              var10000 = var11;
                              var10001 = false;
                              break label113;
                           }
                        }
                     }

                     try {
                        this.this$0.trackViewScreen(SensorsDataUtils.getScreenUrl(this.val$fragment), var9);
                        return;
                     } catch (Exception var10) {
                        var10000 = var10;
                        var10001 = false;
                     }
                  }

                  Exception var26 = var10000;
                  SALog.printStackTrace(var26);
               }
            });
         }

      }
   }

   @Deprecated
   public void trackViewScreen(String var1, JSONObject var2) {
      this.mTrackTaskManager.addTrackEventTask(new Runnable(this, var1, var2) {
         final SensorsDataAPI this$0;
         final JSONObject val$properties;
         final String val$url;

         {
            this.this$0 = var1;
            this.val$url = var2;
            this.val$properties = var3;
         }

         public void run() {
            Exception var10000;
            label85: {
               boolean var10001;
               try {
                  if (TextUtils.isEmpty(this.val$url) && this.val$properties == null) {
                     return;
                  }
               } catch (Exception var13) {
                  var10000 = var13;
                  var10001 = false;
                  break label85;
               }

               String var2;
               JSONObject var3;
               try {
                  var2 = this.val$url;
                  var3 = new JSONObject();
                  this.this$0.mLastScreenTrackProperties = this.val$properties;
                  if (this.this$0.mLastScreenUrl != null) {
                     var3.put("$referrer", this.this$0.mLastScreenUrl);
                  }
               } catch (Exception var12) {
                  var10000 = var12;
                  var10001 = false;
                  break label85;
               }

               JSONObject var4;
               try {
                  SensorsDataAPI var1 = this.this$0;
                  var1.mReferrerScreenTitle = var1.mCurrentScreenTitle;
                  var4 = this.val$properties;
               } catch (Exception var11) {
                  var10000 = var11;
                  var10001 = false;
                  break label85;
               }

               String var14 = var2;
               if (var4 != null) {
                  label70: {
                     try {
                        if (var4.has("$title")) {
                           this.this$0.mCurrentScreenTitle = this.val$properties.getString("$title");
                           break label70;
                        }
                     } catch (Exception var10) {
                        var10000 = var10;
                        var10001 = false;
                        break label85;
                     }

                     try {
                        this.this$0.mCurrentScreenTitle = null;
                     } catch (Exception var9) {
                        var10000 = var9;
                        var10001 = false;
                        break label85;
                     }
                  }

                  var14 = var2;

                  try {
                     if (this.val$properties.has("$url")) {
                        var14 = this.val$properties.optString("$url");
                     }
                  } catch (Exception var8) {
                     var10000 = var8;
                     var10001 = false;
                     break label85;
                  }
               }

               JSONObject var15;
               try {
                  var3.put("$url", var14);
                  this.this$0.mLastScreenUrl = var14;
                  var15 = this.val$properties;
               } catch (Exception var7) {
                  var10000 = var7;
                  var10001 = false;
                  break label85;
               }

               if (var15 != null) {
                  try {
                     SensorsDataUtils.mergeJSONObject(var15, var3);
                  } catch (Exception var6) {
                     var10000 = var6;
                     var10001 = false;
                     break label85;
                  }
               }

               try {
                  this.this$0.trackEvent(EventType.TRACK, "$AppViewScreen", var3, (String)null);
                  return;
               } catch (Exception var5) {
                  var10000 = var5;
                  var10001 = false;
               }
            }

            Exception var16 = var10000;
            SALog.printStackTrace(var16);
         }
      });
   }

   public void unregisterSuperProperty(String var1) {
      this.mTrackTaskManager.addTrackEventTask(new Runnable(this, var1) {
         final SensorsDataAPI this$0;
         final String val$superPropertyName;

         {
            this.this$0 = var1;
            this.val$superPropertyName = var2;
         }

         public void run() {
            // $FF: Couldn't be decompiled
         }
      });
   }

   public static enum AutoTrackEventType {
      private static final AutoTrackEventType[] $VALUES;
      APP_CLICK,
      APP_END,
      APP_START,
      APP_VIEW_SCREEN;

      private final int eventValue;

      static {
         AutoTrackEventType var1 = new AutoTrackEventType("APP_START", 0, 1);
         APP_START = var1;
         AutoTrackEventType var0 = new AutoTrackEventType("APP_END", 1, 2);
         APP_END = var0;
         AutoTrackEventType var2 = new AutoTrackEventType("APP_CLICK", 2, 4);
         APP_CLICK = var2;
         AutoTrackEventType var3 = new AutoTrackEventType("APP_VIEW_SCREEN", 3, 8);
         APP_VIEW_SCREEN = var3;
         $VALUES = new AutoTrackEventType[]{var1, var0, var2, var3};
      }

      private AutoTrackEventType(int var3) {
         this.eventValue = var3;
      }

      static String autoTrackEventName(int var0) {
         if (var0 != 1) {
            if (var0 != 2) {
               if (var0 != 4) {
                  return var0 != 8 ? "" : "$AppViewScreen";
               } else {
                  return "$AppClick";
               }
            } else {
               return "$AppEnd";
            }
         } else {
            return "$AppStart";
         }
      }

      static AutoTrackEventType autoTrackEventTypeFromEventName(String var0) {
         if (TextUtils.isEmpty(var0)) {
            return null;
         } else {
            var0.hashCode();
            switch (var0) {
               case "$AppViewScreen":
                  return APP_VIEW_SCREEN;
               case "$AppEnd":
                  return APP_END;
               case "$AppClick":
                  return APP_CLICK;
               case "$AppStart":
                  return APP_START;
               default:
                  return null;
            }
         }
      }

      static boolean isAutoTrackType(String var0) {
         if (!TextUtils.isEmpty(var0)) {
            var0.hashCode();
            switch (var0) {
               case "$AppViewScreen":
               case "$AppEnd":
               case "$AppClick":
               case "$AppStart":
                  return true;
            }
         }

         return false;
      }

      int getEventValue() {
         return this.eventValue;
      }
   }

   public static enum DebugMode {
      private static final DebugMode[] $VALUES;
      DEBUG_AND_TRACK,
      DEBUG_OFF,
      DEBUG_ONLY;

      private final boolean debugMode;
      private final boolean debugWriteData;

      static {
         DebugMode var1 = new DebugMode("DEBUG_OFF", 0, false, false);
         DEBUG_OFF = var1;
         DebugMode var2 = new DebugMode("DEBUG_ONLY", 1, true, false);
         DEBUG_ONLY = var2;
         DebugMode var0 = new DebugMode("DEBUG_AND_TRACK", 2, true, true);
         DEBUG_AND_TRACK = var0;
         $VALUES = new DebugMode[]{var1, var2, var0};
      }

      private DebugMode(boolean var3, boolean var4) {
         this.debugMode = var3;
         this.debugWriteData = var4;
      }

      boolean isDebugMode() {
         return this.debugMode;
      }

      boolean isDebugWriteData() {
         return this.debugWriteData;
      }
   }

   public final class NetworkType {
      public static final int TYPE_2G = 1;
      public static final int TYPE_3G = 2;
      public static final int TYPE_4G = 4;
      public static final int TYPE_5G = 16;
      public static final int TYPE_ALL = 255;
      public static final int TYPE_NONE = 0;
      public static final int TYPE_WIFI = 8;
      final SensorsDataAPI this$0;

      public NetworkType(SensorsDataAPI var1) {
         this.this$0 = var1;
      }
   }
}
