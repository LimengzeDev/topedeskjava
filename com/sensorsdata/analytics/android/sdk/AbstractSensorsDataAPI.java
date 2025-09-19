package com.sensorsdata.analytics.android.sdk;

import android.app.Application;
import android.content.ContentResolver;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.os.Build.VERSION;
import android.text.TextUtils;
import android.view.View;
import android.widget.Toast;
import com.sensorsdata.analytics.android.sdk.data.DbAdapter;
import com.sensorsdata.analytics.android.sdk.data.DbParams;
import com.sensorsdata.analytics.android.sdk.data.PersistentLoader;
import com.sensorsdata.analytics.android.sdk.data.persistent.PersistentDistinctId;
import com.sensorsdata.analytics.android.sdk.data.persistent.PersistentFirstDay;
import com.sensorsdata.analytics.android.sdk.data.persistent.PersistentFirstStart;
import com.sensorsdata.analytics.android.sdk.data.persistent.PersistentFirstTrackInstallation;
import com.sensorsdata.analytics.android.sdk.data.persistent.PersistentFirstTrackInstallationWithCallback;
import com.sensorsdata.analytics.android.sdk.data.persistent.PersistentSuperProperties;
import com.sensorsdata.analytics.android.sdk.deeplink.SensorsDataDeepLinkCallback;
import com.sensorsdata.analytics.android.sdk.encrypt.SensorsDataEncrypt;
import com.sensorsdata.analytics.android.sdk.internal.api.FragmentAPI;
import com.sensorsdata.analytics.android.sdk.internal.api.IFragmentAPI;
import com.sensorsdata.analytics.android.sdk.internal.rpc.SensorsDataContentObserver;
import com.sensorsdata.analytics.android.sdk.listener.SAEventListener;
import com.sensorsdata.analytics.android.sdk.listener.SAJSListener;
import com.sensorsdata.analytics.android.sdk.remote.BaseSensorsDataSDKRemoteManager;
import com.sensorsdata.analytics.android.sdk.remote.SensorsDataRemoteManager;
import com.sensorsdata.analytics.android.sdk.util.AppInfoUtils;
import com.sensorsdata.analytics.android.sdk.util.ChannelUtils;
import com.sensorsdata.analytics.android.sdk.util.DeviceUtils;
import com.sensorsdata.analytics.android.sdk.util.JSONUtils;
import com.sensorsdata.analytics.android.sdk.util.SADataHelper;
import com.sensorsdata.analytics.android.sdk.util.SensorsDataUtils;
import com.sensorsdata.analytics.android.sdk.util.TimeUtils;
import java.lang.ref.WeakReference;
import java.security.SecureRandom;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

abstract class AbstractSensorsDataAPI implements ISensorsDataAPI {
   static boolean SHOW_DEBUG_INFO_VIEW = true;
   protected static final String TAG = "SA.SensorsDataAPI";
   static final String VERSION = "5.1.0";
   protected static SensorsDataGPSLocation mGPSLocation;
   static boolean mIsMainProcess = false;
   protected static SAConfigOptions mSAConfigOptions;
   protected static final Map<Context, SensorsDataAPI> sInstanceMap = new HashMap();
   private boolean isTrackEventWithPluginVersion;
   protected String mAndroidId = null;
   protected boolean mAutoTrack;
   protected List<Integer> mAutoTrackIgnoredActivities;
   protected boolean mClearReferrerWhenAppEnd;
   protected final Context mContext;
   protected String mCookie;
   protected String mCurrentScreenTitle;
   protected SensorsDataAPI.DebugMode mDebugMode;
   protected SensorsDataDeepLinkCallback mDeepLinkCallback;
   protected Map<String, Object> mDeviceInfo;
   protected boolean mDisableDefaultRemoteConfig;
   protected boolean mDisableTrackDeviceId;
   protected final PersistentDistinctId mDistinctId;
   protected SensorsDataDynamicSuperProperties mDynamicSuperPropertiesCallBack;
   protected boolean mEnableNetworkRequest;
   protected List<SAEventListener> mEventListenerList;
   protected final PersistentFirstDay mFirstDay;
   protected final PersistentFirstStart mFirstStart;
   protected final PersistentFirstTrackInstallation mFirstTrackInstallation;
   protected final PersistentFirstTrackInstallationWithCallback mFirstTrackInstallationWithCallback;
   protected IFragmentAPI mFragmentAPI;
   protected List<Integer> mHeatMapActivities;
   protected List<Class> mIgnoredViewTypeList = new ArrayList();
   protected SimpleDateFormat mIsFirstDayDateFormat;
   protected JSONObject mLastScreenTrackProperties;
   protected String mLastScreenUrl;
   protected String mLoginId = null;
   protected final Object mLoginIdLock = new Object();
   protected String mMainProcessName;
   protected AnalyticsMessages mMessages;
   protected SensorsDataScreenOrientationDetector mOrientationDetector;
   protected String mOriginServerUrl;
   protected String mReferrerScreenTitle;
   BaseSensorsDataSDKRemoteManager mRemoteManager;
   private CopyOnWriteArrayList<SAJSListener> mSAJSListeners;
   protected boolean mSDKConfigInit;
   SensorsDataEncrypt mSensorsDataEncrypt;
   protected String mServerUrl;
   protected int mSessionTime;
   protected final PersistentSuperProperties mSuperProperties;
   protected SensorsDataTrackEventCallBack mTrackEventCallBack;
   protected TrackTaskManager mTrackTaskManager;
   protected TrackTaskManagerThread mTrackTaskManagerThread;
   protected final Map<String, EventTimer> mTrackTimer;
   protected List<Integer> mVisualizedAutoTrackActivities;

   protected AbstractSensorsDataAPI() {
      this.mDebugMode = SensorsDataAPI.DebugMode.DEBUG_OFF;
      this.mEnableNetworkRequest = true;
      this.mClearReferrerWhenAppEnd = false;
      this.mDisableDefaultRemoteConfig = false;
      this.mDisableTrackDeviceId = false;
      this.mSessionTime = 30000;
      this.isTrackEventWithPluginVersion = false;
      this.mContext = null;
      this.mMessages = null;
      this.mDistinctId = null;
      this.mSuperProperties = null;
      this.mFirstStart = null;
      this.mFirstDay = null;
      this.mFirstTrackInstallation = null;
      this.mFirstTrackInstallationWithCallback = null;
      this.mDeviceInfo = null;
      this.mTrackTimer = null;
      this.mMainProcessName = null;
      this.mSensorsDataEncrypt = null;
   }

   public AbstractSensorsDataAPI(Context var1, String var2, SensorsDataAPI.DebugMode var3) {
      this.mDebugMode = SensorsDataAPI.DebugMode.DEBUG_OFF;
      this.mEnableNetworkRequest = true;
      this.mClearReferrerWhenAppEnd = false;
      this.mDisableDefaultRemoteConfig = false;
      this.mDisableTrackDeviceId = false;
      this.mSessionTime = 30000;
      this.isTrackEventWithPluginVersion = false;
      this.mContext = var1;
      this.setDebugMode(var3);
      String var6 = var1.getApplicationContext().getPackageName();
      this.mAutoTrackIgnoredActivities = new ArrayList();
      this.mHeatMapActivities = new ArrayList();
      this.mVisualizedAutoTrackActivities = new ArrayList();
      PersistentLoader.initLoader(var1);
      this.mDistinctId = (PersistentDistinctId)PersistentLoader.loadPersistent("events_distinct_id");
      this.mSuperProperties = (PersistentSuperProperties)PersistentLoader.loadPersistent("super_properties");
      PersistentFirstStart var4 = (PersistentFirstStart)PersistentLoader.loadPersistent("first_start");
      this.mFirstStart = var4;
      this.mFirstTrackInstallation = (PersistentFirstTrackInstallation)PersistentLoader.loadPersistent("first_track_installation");
      this.mFirstTrackInstallationWithCallback = (PersistentFirstTrackInstallationWithCallback)PersistentLoader.loadPersistent("first_track_installation_with_callback");
      PersistentFirstDay var5 = (PersistentFirstDay)PersistentLoader.loadPersistent("first_day");
      this.mFirstDay = var5;
      this.mTrackTimer = new HashMap();
      this.mFragmentAPI = new FragmentAPI();

      try {
         this.mTrackTaskManager = TrackTaskManager.getInstance();
         TrackTaskManagerThread var7 = new TrackTaskManagerThread();
         this.mTrackTaskManagerThread = var7;
         Thread var12 = new Thread(this.mTrackTaskManagerThread, "SA.TaskQueueThread");
         var12.start();
         SensorsDataExceptionHandler.init();
         this.initSAConfig(var2, var6);
         this.mMessages = AnalyticsMessages.getInstance(var1, (SensorsDataAPI)this);
         SensorsDataRemoteManager var9 = new SensorsDataRemoteManager((SensorsDataAPI)this);
         this.mRemoteManager = var9;
         var9.applySDKConfigFromCache();
         if (this.mDebugMode != SensorsDataAPI.DebugMode.DEBUG_OFF && mIsMainProcess && SHOW_DEBUG_INFO_VIEW && !isSDKDisabled()) {
            this.showDebugModeWarning();
         }

         if (android.os.Build.VERSION.SDK_INT >= 14) {
            Application var11 = (Application)var1.getApplicationContext();
            SensorsDataActivityLifecycleCallbacks var10 = new SensorsDataActivityLifecycleCallbacks((SensorsDataAPI)this, var4, var5, var1);
            var11.registerActivityLifecycleCallbacks(var10);
            var11.registerActivityLifecycleCallbacks(AppStateManager.getInstance());
         }

         this.registerObserver();
         SALog.i("SA.SensorsDataAPI", String.format(Locale.CHINA, "Initialized the instance of Sensors Analytics SDK with server url '%s', flush interval %d ms, debugMode: %s", this.mServerUrl, mSAConfigOptions.mFlushInterval, var3));
         if (mSAConfigOptions.isDataCollectEnable) {
            this.mAndroidId = SensorsDataUtils.getAndroidID(var1);
            this.mDeviceInfo = this.setupDeviceInfo();
         }
      } catch (Exception var8) {
         SALog.printStackTrace(var8);
      }

   }

   public static SAConfigOptions getConfigOptions() {
      return mSAConfigOptions;
   }

   private JSONArray getPluginVersion() {
      try {
         if (!TextUtils.isEmpty(SensorsDataAPI.ANDROID_PLUGIN_VERSION)) {
            StringBuilder var1 = new StringBuilder();
            var1.append("android plugin version: ");
            var1.append(SensorsDataAPI.ANDROID_PLUGIN_VERSION);
            SALog.i("SA.SensorsDataAPI", var1.toString());
            JSONArray var4 = new JSONArray();
            StringBuilder var2 = new StringBuilder();
            var2.append("android:");
            var2.append(SensorsDataAPI.ANDROID_PLUGIN_VERSION);
            var4.put(var2.toString());
            return var4;
         }
      } catch (Exception var3) {
         SALog.printStackTrace(var3);
      }

      return null;
   }

   private boolean isEnterDb(String var1, JSONObject var2) {
      SensorsDataTrackEventCallBack var5 = this.mTrackEventCallBack;
      boolean var3 = true;
      if (var5 != null) {
         SALog.d("SA.SensorsDataAPI", "SDK have set trackEvent callBack");

         try {
            var3 = this.mTrackEventCallBack.onTrackEvent(var1, var2);
         } catch (Exception var8) {
            SALog.printStackTrace(var8);
            var3 = true;
         }

         if (var3) {
            Exception var10000;
            Exception var24;
            label152: {
               Iterator var7;
               boolean var10001;
               try {
                  var7 = var2.keys();
               } catch (Exception var18) {
                  var10000 = var18;
                  var10001 = false;
                  break label152;
               }

               while(true) {
                  String var6;
                  try {
                     if (!var7.hasNext()) {
                        return var3;
                     }

                     var6 = (String)var7.next();
                  } catch (Exception var14) {
                     var10000 = var14;
                     var10001 = false;
                     break;
                  }

                  try {
                     SADataHelper.assertKey(var6);
                  } catch (Exception var13) {
                     var24 = var13;

                     try {
                        SALog.printStackTrace(var24);
                        return false;
                     } catch (Exception var9) {
                        var10000 = var9;
                        var10001 = false;
                        break;
                     }
                  }

                  Object var28;
                  label164: {
                     try {
                        var28 = var2.opt(var6);
                        if (!(var28 instanceof CharSequence) && !(var28 instanceof Number) && !(var28 instanceof JSONArray) && !(var28 instanceof Boolean) && !(var28 instanceof Date)) {
                           break label164;
                        }
                     } catch (Exception var23) {
                        var10000 = var23;
                        var10001 = false;
                        break;
                     }

                     boolean var4;
                     try {
                        var4 = "app_crashed_reason".equals(var6);
                     } catch (Exception var17) {
                        var10000 = var17;
                        var10001 = false;
                        break;
                     }

                     Object var25;
                     StringBuilder var27;
                     if (var4) {
                        label161: {
                           var25 = var28;

                           try {
                              if (!(var28 instanceof String)) {
                                 break label161;
                              }
                           } catch (Exception var22) {
                              var10000 = var22;
                              var10001 = false;
                              break;
                           }

                           var25 = var28;

                           try {
                              if (((String)var28).length() > 16382) {
                                 var27 = new StringBuilder();
                                 var27.append("The property value is too long. [key='");
                                 var27.append(var6);
                                 var27.append("', value='");
                                 var27.append(var28.toString());
                                 var27.append("']");
                                 SALog.d("SA.SensorsDataAPI", var27.toString());
                                 var27 = new StringBuilder();
                                 var27.append(((String)var28).substring(0, 16382));
                                 var27.append("$");
                                 var25 = var27.toString();
                              }
                           } catch (Exception var21) {
                              var10000 = var21;
                              var10001 = false;
                              break;
                           }
                        }
                     } else {
                        label162: {
                           var25 = var28;

                           try {
                              if (!(var28 instanceof String)) {
                                 break label162;
                              }
                           } catch (Exception var20) {
                              var10000 = var20;
                              var10001 = false;
                              break;
                           }

                           var25 = var28;

                           try {
                              if (((String)var28).length() > 8191) {
                                 var27 = new StringBuilder();
                                 var27.append("The property value is too long. [key='");
                                 var27.append(var6);
                                 var27.append("', value='");
                                 var27.append(var28.toString());
                                 var27.append("']");
                                 SALog.d("SA.SensorsDataAPI", var27.toString());
                                 var27 = new StringBuilder();
                                 var27.append(((String)var28).substring(0, 8191));
                                 var27.append("$");
                                 var25 = var27.toString();
                              }
                           } catch (Exception var16) {
                              var10000 = var16;
                              var10001 = false;
                              break;
                           }
                        }
                     }

                     try {
                        if (var25 instanceof Date) {
                           var2.put(var6, TimeUtils.formatDate((Date)var25, Locale.CHINA));
                           continue;
                        }
                     } catch (Exception var19) {
                        var10000 = var19;
                        var10001 = false;
                        break;
                     }

                     try {
                        var2.put(var6, var25);
                        continue;
                     } catch (Exception var15) {
                        var10000 = var15;
                        var10001 = false;
                        break;
                     }
                  }

                  String var26 = "";
                  if (var28 == null) {
                     var1 = "";
                  } else {
                     try {
                        var1 = var28.toString();
                     } catch (Exception var12) {
                        var10000 = var12;
                        var10001 = false;
                        break;
                     }
                  }

                  if (var28 != null) {
                     try {
                        var26 = var28.getClass().getCanonicalName();
                     } catch (Exception var11) {
                        var10000 = var11;
                        var10001 = false;
                        break;
                     }
                  }

                  try {
                     SALog.d("SA.SensorsDataAPI", String.format("The property value must be an instance of CharSequence/Number/Boolean/JSONArray/Date. [key='%s', value='%s', class='%s']", var6, var1, var26));
                     return false;
                  } catch (Exception var10) {
                     var10000 = var10;
                     var10001 = false;
                     break;
                  }
               }
            }

            var24 = var10000;
            SALog.printStackTrace(var24);
         }
      }

      return var3;
   }

   public static boolean isSDKDisabled() {
      boolean var0 = SensorsDataRemoteManager.isSDKDisabledByRemote();
      if (var0) {
         SALog.i("SA.SensorsDataAPI", "remote config: SDK is disabled");
      }

      return var0;
   }

   private void mergerDynamicAndSuperProperties(JSONObject var1, JSONObject var2) {
      JSONObject var4 = this.getSuperProperties();
      JSONObject var3 = var2;
      if (var2 == null) {
         var3 = this.getDynamicProperty();
      }

      SensorsDataUtils.mergeJSONObject(SensorsDataUtils.mergeSuperJSONObject(var3, var4), var1);
   }

   private void registerObserver() {
      SensorsDataContentObserver var2 = new SensorsDataContentObserver();
      ContentResolver var1 = this.mContext.getContentResolver();
      var1.registerContentObserver(DbParams.getInstance().getDataCollectUri(), false, var2);
      var1.registerContentObserver(DbParams.getInstance().getSessionTimeUri(), false, var2);
   }

   private void showDebugModeWarning() {
      try {
         if (this.mDebugMode == SensorsDataAPI.DebugMode.DEBUG_OFF) {
            return;
         }

         if (TextUtils.isEmpty(this.mServerUrl)) {
            return;
         }

         Handler var1 = new Handler(Looper.getMainLooper());
         Runnable var2 = new Runnable(this) {
            final AbstractSensorsDataAPI this$0;

            {
               this.this$0 = var1;
            }

            public void run() {
               String var1;
               if (this.this$0.mDebugMode == SensorsDataAPI.DebugMode.DEBUG_ONLY) {
                  var1 = "现在您打开了 SensorsData SDK 的 'DEBUG_ONLY' 模式，此模式下只校验数据但不导入数据，数据出错时会以 Toast 的方式提示开发者，请上线前一定使用 DEBUG_OFF 模式。";
               } else if (this.this$0.mDebugMode == SensorsDataAPI.DebugMode.DEBUG_AND_TRACK) {
                  var1 = "现在您打开了神策 SensorsData SDK 的 'DEBUG_AND_TRACK' 模式，此模式下校验数据并且导入数据，数据出错时会以 Toast 的方式提示开发者，请上线前一定使用 DEBUG_OFF 模式。";
               } else {
                  var1 = null;
               }

               CharSequence var3 = AppInfoUtils.getAppName(this.this$0.mContext);
               String var2 = var1;
               if (!TextUtils.isEmpty(var3)) {
                  var2 = String.format(Locale.CHINA, "%s：%s", var3, var1);
               }

               Toast.makeText(this.this$0.mContext, var2, 1).show();
            }
         };
         var1.post(var2);
      } catch (Exception var3) {
         SALog.printStackTrace(var3);
      }

   }

   private void trackEventInternal(EventType var1, String var2, JSONObject var3, JSONObject var4, String var5, String var6, String var7, EventTimer var8) throws JSONException {
      String var18;
      if (this.mDeviceInfo.containsKey("$app_version")) {
         var18 = (String)this.mDeviceInfo.get("$app_version");
      } else {
         var18 = "";
      }

      long var11 = System.currentTimeMillis();
      JSONObject var25 = new JSONObject();
      String var20 = null;
      Exception var23 = null;
      String var22 = null;
      String var19 = "5.1.0";
      long var13;
      Exception var10000;
      boolean var10001;
      boolean var17;
      String var21;
      if (var3 != null) {
         var21 = var22;

         label353: {
            label361: {
               try {
                  if (!var3.has("$lib_detail")) {
                     break label353;
                  }
               } catch (Exception var52) {
                  var10000 = var52;
                  var10001 = false;
                  break label361;
               }

               var21 = var22;

               try {
                  var20 = var3.getString("$lib_detail");
               } catch (Exception var51) {
                  var10000 = var51;
                  var10001 = false;
                  break label361;
               }

               var21 = var20;

               try {
                  var3.remove("$lib_detail");
                  break label353;
               } catch (Exception var50) {
                  var10000 = var50;
                  var10001 = false;
               }
            }

            Exception var64 = var10000;
            SALog.printStackTrace(var64);
            var20 = var21;
         }

         label339: {
            long var15;
            String var24;
            String var68;
            label338: {
               label371: {
                  try {
                     var17 = "$AppEnd".equals(var2);
                  } catch (Exception var49) {
                     var23 = var49;
                     break label371;
                  }

                  if (var17) {
                     label364: {
                        var22 = var18;
                        var13 = var11;
                        var21 = var19;

                        try {
                           var15 = var3.optLong("event_time");
                        } catch (Exception var44) {
                           var10000 = var44;
                           var10001 = false;
                           break label364;
                        }

                        if (var15 > 2000L) {
                           var11 = var15;
                        }

                        var22 = var18;
                        var13 = var11;
                        var21 = var19;

                        try {
                           var24 = var3.optString("$lib_version");
                        } catch (Exception var43) {
                           var10000 = var43;
                           var10001 = false;
                           break label364;
                        }

                        var22 = var18;
                        var13 = var11;
                        var21 = var19;

                        try {
                           var68 = var3.optString("$app_version");
                        } catch (Exception var42) {
                           var10000 = var42;
                           var10001 = false;
                           break label364;
                        }

                        var22 = var18;
                        var13 = var11;
                        var21 = var19;

                        label326: {
                           label365: {
                              try {
                                 if (!TextUtils.isEmpty(var24)) {
                                    break label365;
                                 }
                              } catch (Exception var48) {
                                 var10000 = var48;
                                 var10001 = false;
                                 break label364;
                              }

                              var22 = var18;
                              var13 = var11;
                              var21 = var19;

                              try {
                                 var3.remove("$lib_version");
                                 break label326;
                              } catch (Exception var41) {
                                 var10000 = var41;
                                 var10001 = false;
                                 break label364;
                              }
                           }

                           var19 = var24;
                        }

                        var22 = var18;
                        var13 = var11;
                        var21 = var19;

                        label366: {
                           label317: {
                              try {
                                 if (TextUtils.isEmpty(var68)) {
                                    break label317;
                                 }
                              } catch (Exception var47) {
                                 var10000 = var47;
                                 var10001 = false;
                                 break label364;
                              }

                              var18 = var68;
                              break label366;
                           }

                           var22 = var18;
                           var13 = var11;
                           var21 = var19;

                           try {
                              var3.remove("$app_version");
                           } catch (Exception var40) {
                              var10000 = var40;
                              var10001 = false;
                              break label364;
                           }
                        }

                        var22 = var18;
                        var13 = var11;
                        var21 = var19;

                        try {
                           var3.remove("event_time");
                        } catch (Exception var38) {
                           var10000 = var38;
                           var10001 = false;
                           break label364;
                        }

                        var24 = var18;
                        var15 = var11;
                        var68 = var19;
                        break label338;
                     }
                  } else {
                     label370: {
                        var24 = var18;
                        var15 = var11;
                        var68 = var19;
                        var22 = var18;
                        var13 = var11;
                        var21 = var19;

                        try {
                           if (!"$AppStart".equals(var2)) {
                              break label338;
                           }
                        } catch (Exception var46) {
                           var10000 = var46;
                           var10001 = false;
                           break label370;
                        }

                        var22 = var18;
                        var13 = var11;
                        var21 = var19;

                        try {
                           var15 = var3.optLong("event_time");
                        } catch (Exception var45) {
                           var10000 = var45;
                           var10001 = false;
                           break label370;
                        }

                        if (var15 > 0L) {
                           var11 = var15;
                        }

                        var22 = var18;
                        var13 = var11;
                        var21 = var19;

                        try {
                           var3.remove("event_time");
                        } catch (Exception var39) {
                           var10000 = var39;
                           var10001 = false;
                           break label370;
                        }

                        var68 = var19;
                        var15 = var11;
                        var24 = var18;
                        break label338;
                     }
                  }

                  var23 = var10000;
                  var18 = var22;
                  var11 = var13;
                  var19 = var21;
               }

               SALog.printStackTrace(var23);
               break label339;
            }

            var18 = var24;
            var11 = var15;
            var19 = var68;
         }

         SensorsDataUtils.mergeJSONObject(var3, var4);
         if (var1.isTrack()) {
            var21 = var3.optString("$lib_method");
            if ("autoTrack".equals(var21)) {
               var25.put("$lib_method", "autoTrack");
               var21 = var18;
               var13 = var11;
               var22 = var19;
            } else {
               var25.put("$lib_method", "code");
               var4.put("$lib_method", "code");
               var21 = var18;
               var13 = var11;
               var22 = var19;
            }
         } else {
            var25.put("$lib_method", "code");
            var21 = var18;
            var13 = var11;
            var22 = var19;
         }
      } else {
         var25.put("$lib_method", "code");
         var21 = var18;
         var13 = var11;
         var20 = var23;
         var22 = var19;
         if (var1.isTrack()) {
            var4.put("$lib_method", "code");
            var22 = var19;
            var20 = var23;
            var13 = var11;
            var21 = var18;
         }
      }

      if (var8 != null) {
         label278: {
            label367: {
               double var9;
               try {
                  var9 = Double.parseDouble(var8.duration());
               } catch (Exception var37) {
                  var10000 = var37;
                  var10001 = false;
                  break label367;
               }

               if (!(var9 > 0.0)) {
                  break label278;
               }

               try {
                  var4.put("event_duration", var9);
                  break label278;
               } catch (Exception var36) {
                  var10000 = var36;
                  var10001 = false;
               }
            }

            Exception var62 = var10000;
            SALog.printStackTrace(var62);
         }
      }

      var25.put("$lib", "Android");
      var25.put("$lib_version", var22);
      var25.put("$app_version", var21);
      JSONObject var63 = (JSONObject)this.mSuperProperties.get();
      if (var63 != null && var63.has("$app_version")) {
         var25.put("$app_version", var63.get("$app_version"));
      }

      var63 = new JSONObject();

      try {
         SecureRandom var65 = new SecureRandom();
         var63.put("_track_id", var65.nextInt());
      } catch (Exception var27) {
      }

      var63.put("time", var13);
      var63.put("type", var1.getEventType());

      label265: {
         Exception var66;
         label368: {
            try {
               if (var4.has("$project")) {
                  var63.put("project", var4.optString("$project"));
                  var4.remove("$project");
               }
            } catch (Exception var35) {
               var10000 = var35;
               var10001 = false;
               break label368;
            }

            try {
               if (var4.has("$token")) {
                  var63.put("token", var4.optString("$token"));
                  var4.remove("$token");
               }
            } catch (Exception var34) {
               var10000 = var34;
               var10001 = false;
               break label368;
            }

            try {
               var17 = var4.has("$time");
            } catch (Exception var33) {
               var10000 = var33;
               var10001 = false;
               break label368;
            }

            if (!var17) {
               break label265;
            }

            try {
               Object var67 = var4.opt("$time");
               if (var67 instanceof Date && TimeUtils.isDateValid((Date)var67)) {
                  var63.put("time", ((Date)var67).getTime());
               }
            } catch (Exception var32) {
               var66 = var32;

               try {
                  SALog.printStackTrace(var66);
               } catch (Exception var31) {
                  var10000 = var31;
                  var10001 = false;
                  break label368;
               }
            }

            try {
               var4.remove("$time");
               break label265;
            } catch (Exception var30) {
               var10000 = var30;
               var10001 = false;
            }
         }

         var66 = var10000;
         SALog.printStackTrace(var66);
      }

      if (TextUtils.isEmpty(var6)) {
         var63.put("distinct_id", this.getAnonymousId());
      } else {
         var63.put("distinct_id", var6);
      }

      if (!TextUtils.isEmpty(var7)) {
         var63.put("login_id", var7);
      }

      var63.put("anonymous_id", this.getAnonymousId());
      var63.put("lib", var25);
      if (var1 == EventType.TRACK) {
         var63.put("event", var2);
         var4.put("$is_first_day", this.isFirstDay(var13));
      } else if (var1 == EventType.TRACK_SIGNUP) {
         var63.put("event", var2);
         var63.put("original_id", var5);
      }

      var5 = var20;
      String var57;
      if (this.mAutoTrack) {
         var5 = var20;
         if (var3 != null) {
            var5 = var20;
            if (SensorsDataAPI.AutoTrackEventType.isAutoTrackType(var2)) {
               SensorsDataAPI.AutoTrackEventType var60 = SensorsDataAPI.AutoTrackEventType.autoTrackEventTypeFromEventName(var2);
               var5 = var20;
               if (var60 != null) {
                  var5 = var20;
                  if (!this.isAutoTrackEventTypeIgnored(var60)) {
                     var5 = var20;
                     if (var3.has("$screen_name")) {
                        var57 = var3.getString("$screen_name");
                        var5 = var20;
                        if (!TextUtils.isEmpty(var57)) {
                           String[] var58 = var57.split("\\|");
                           var5 = var20;
                           if (var58.length > 0) {
                              var5 = String.format("%s##%s##%s##%s", var58[0], "", "", "");
                           }
                        }
                     }
                  }
               }
            }
         }
      }

      var57 = var5;
      if (TextUtils.isEmpty(var5)) {
         StackTraceElement[] var61 = (new Exception()).getStackTrace();
         var57 = var5;
         if (var61.length > 1) {
            StackTraceElement var59 = var61[0];
            var57 = String.format("%s##%s##%s##%s", var59.getClassName(), var59.getMethodName(), var59.getFileName(), var59.getLineNumber());
         }
      }

      var25.put("$lib_detail", var57);
      if (var4.has("$device_id") && this.mDeviceInfo.containsKey("$device_id")) {
         var4.put("$device_id", this.mDeviceInfo.get("$device_id"));
      }

      StringBuilder var53;
      if (var1.isTrack()) {
         if (!this.isEnterDb(var2, var4)) {
            var53 = new StringBuilder();
            var53.append(var2);
            var53.append(" event can not enter database");
            SALog.d("SA.SensorsDataAPI", var53.toString());
            return;
         }

         if (!this.isTrackEventWithPluginVersion && !var4.has("$lib_plugin_version")) {
            JSONArray var54 = this.getPluginVersion();
            if (var54 == null) {
               this.isTrackEventWithPluginVersion = true;
            } else {
               try {
                  var4.put("$lib_plugin_version", var54);
                  this.isTrackEventWithPluginVersion = true;
               } catch (Exception var26) {
                  SALog.printStackTrace(var26);
               }
            }
         }
      }

      var63.put("properties", var4);

      label231: {
         label230: {
            Iterator var55;
            try {
               if (this.mEventListenerList == null || !var1.isTrack()) {
                  break label231;
               }

               var55 = this.mEventListenerList.iterator();
            } catch (Exception var29) {
               var10000 = var29;
               var10001 = false;
               break label230;
            }

            while(true) {
               try {
                  if (!var55.hasNext()) {
                     break label231;
                  }

                  ((SAEventListener)var55.next()).trackEvent(var63);
               } catch (Exception var28) {
                  var10000 = var28;
                  var10001 = false;
                  break;
               }
            }
         }

         Exception var56 = var10000;
         SALog.printStackTrace(var56);
      }

      this.mMessages.enqueueEventMessage(var1.getEventType(), var63);
      if (SALog.isLogEnabled()) {
         var53 = new StringBuilder();
         var53.append("track event:\n");
         var53.append(JSONUtils.formatJson(var63.toString()));
         SALog.i("SA.SensorsDataAPI", var53.toString());
      }

   }

   private void transformEventTaskQueue(EventType var1, String var2, JSONObject var3, JSONObject var4, String var5, String var6, String var7, EventTimer var8) {
      try {
         if (!var4.has("$time") && !"$AppStart".equals(var2) && !"$AppEnd".equals(var2)) {
            Date var9 = new Date(System.currentTimeMillis());
            var4.put("$time", var9);
         }
      } catch (JSONException var10) {
         SALog.printStackTrace(var10);
      }

      this.mTrackTaskManager.transformTaskQueue(new Runnable(this, var1, var4, var2, var3, var6, var7, var8, var5) {
         final AbstractSensorsDataAPI this$0;
         final String val$distinctId;
         final String val$eventName;
         final EventTimer val$eventTimer;
         final EventType val$eventType;
         final String val$loginId;
         final String val$originalDistinctId;
         final JSONObject val$properties;
         final JSONObject val$sendProperties;

         {
            this.this$0 = var1;
            this.val$eventType = var2;
            this.val$sendProperties = var3;
            this.val$eventName = var4;
            this.val$properties = var5;
            this.val$distinctId = var6;
            this.val$loginId = var7;
            this.val$eventTimer = var8;
            this.val$originalDistinctId = var9;
         }

         public void run() {
            try {
               if (this.val$eventType.isTrack()) {
                  JSONObject var1 = new JSONObject(this.this$0.mDeviceInfo);
                  JSONUtils.mergeDistinctProperty(var1, this.val$sendProperties);
               }

               if ("$SignUp".equals(this.val$eventName)) {
                  AbstractSensorsDataAPI var3 = this.this$0;
                  var3.trackEventInternal(this.val$eventType, this.val$eventName, this.val$properties, this.val$sendProperties, var3.getAnonymousId(), this.val$distinctId, this.val$loginId, this.val$eventTimer);
               } else {
                  this.this$0.trackEventInternal(this.val$eventType, this.val$eventName, this.val$properties, this.val$sendProperties, this.val$originalDistinctId, this.val$distinctId, this.val$loginId, this.val$eventTimer);
               }
            } catch (Exception var2) {
               SALog.printStackTrace(var2);
            }

         }
      });
   }

   private void transformH5TaskQueue(String var1) {
      Exception var10000;
      label42: {
         JSONObject var2;
         JSONObject var3;
         boolean var10001;
         try {
            var2 = new JSONObject(var1);
            var3 = var2.optJSONObject("properties");
         } catch (Exception var7) {
            var10000 = var7;
            var10001 = false;
            break label42;
         }

         if (var3 != null) {
            try {
               if (!var3.has("$time")) {
                  var3.put("$time", System.currentTimeMillis());
               }
            } catch (Exception var6) {
               var10000 = var6;
               var10001 = false;
               break label42;
            }
         }

         try {
            if (SALog.isLogEnabled()) {
               StringBuilder var10 = new StringBuilder();
               var10.append("track H5, isDataCollectEnable = false, eventInfo = ");
               var10.append(JSONUtils.formatJson(var1));
               SALog.i("SA.SensorsDataAPI", var10.toString());
            }
         } catch (Exception var5) {
            var10000 = var5;
            var10001 = false;
            break label42;
         }

         try {
            TrackTaskManager var9 = this.mTrackTaskManager;
            Runnable var11 = new Runnable(this, var2) {
               final AbstractSensorsDataAPI this$0;
               final JSONObject val$eventObject;

               {
                  this.this$0 = var1;
                  this.val$eventObject = var2;
               }

               public void run() {
                  try {
                     this.this$0.trackEventH5(this.val$eventObject.toString());
                  } catch (Exception var2) {
                     SALog.printStackTrace(var2);
                  }

               }
            };
            var9.transformTaskQueue(var11);
            return;
         } catch (Exception var4) {
            var10000 = var4;
            var10001 = false;
         }
      }

      Exception var8 = var10000;
      SALog.printStackTrace(var8);
   }

   private void transformItemTaskQueue(String var1, String var2, String var3, long var4, JSONObject var6) {
      if (SALog.isLogEnabled()) {
         StringBuilder var7 = new StringBuilder();
         var7.append("track item, isDataCollectEnable = false, itemType = ");
         var7.append(var1);
         var7.append(",itemId = ");
         var7.append(var2);
         SALog.i("SA.SensorsDataAPI", var7.toString());
      }

      this.mTrackTaskManager.transformTaskQueue(new Runnable(this, var1, var2, var3, var4, var6) {
         final AbstractSensorsDataAPI this$0;
         final String val$eventType;
         final String val$itemId;
         final String val$itemType;
         final JSONObject val$properties;
         final long val$time;

         {
            this.this$0 = var1;
            this.val$itemType = var2;
            this.val$itemId = var3;
            this.val$eventType = var4;
            this.val$time = var5;
            this.val$properties = var7;
         }

         public void run() {
            try {
               this.this$0.trackItemEvent(this.val$itemType, this.val$itemId, this.val$eventType, this.val$time, this.val$properties);
            } catch (Exception var2) {
               SALog.printStackTrace(var2);
            }

         }
      });
   }

   boolean _trackEventFromH5(String var1) {
      try {
         if (TextUtils.isEmpty(var1)) {
            return false;
         }

         JSONObject var2 = new JSONObject(var1);
         String var3 = var2.optString("server_url");
         if (!TextUtils.isEmpty(var3)) {
            ServerUrl var5 = new ServerUrl(var3);
            ServerUrl var6 = new ServerUrl(this.mServerUrl);
            if (!var5.check(var6)) {
               return false;
            }

            this.trackEventFromH5(var1);
            return true;
         }
      } catch (Exception var4) {
         SALog.printStackTrace(var4);
      }

      return false;
   }

   public void addEventListener(SAEventListener var1) {
      try {
         if (this.mEventListenerList == null) {
            ArrayList var2 = new ArrayList();
            this.mEventListenerList = var2;
         }

         this.mEventListenerList.add(var1);
      } catch (Exception var3) {
         SALog.printStackTrace(var3);
      }

   }

   public void addSAJSListener(SAJSListener var1) {
      try {
         if (this.mSAJSListeners == null) {
            CopyOnWriteArrayList var2 = new CopyOnWriteArrayList();
            this.mSAJSListeners = var2;
         }

         if (!this.mSAJSListeners.contains(var1)) {
            this.mSAJSListeners.add(var1);
         }
      } catch (Exception var3) {
         SALog.printStackTrace(var3);
      }

   }

   protected void addTimeProperty(JSONObject var1) {
      if (!var1.has("$time")) {
         try {
            Date var2 = new Date(System.currentTimeMillis());
            var1.put("$time", var2);
         } catch (JSONException var3) {
            SALog.printStackTrace(var3);
         }
      }

   }

   void appBecomeActive() {
      // $FF: Couldn't be decompiled
   }

   void appEnterBackground() {
      // $FF: Couldn't be decompiled
   }

   protected void applySAConfigOptions() {
      if (mSAConfigOptions.mEnableTrackAppCrash) {
         SensorsDataExceptionHandler.enableAppCrash();
      }

      if (mSAConfigOptions.mAutoTrackEventType != 0) {
         this.mAutoTrack = true;
      }

      if (mSAConfigOptions.mInvokeLog) {
         this.enableLog(mSAConfigOptions.mLogEnabled);
      }

      this.enableTrackScreenOrientation(mSAConfigOptions.mTrackScreenOrientationEnabled);
      if (!TextUtils.isEmpty(mSAConfigOptions.mAnonymousId)) {
         this.identify(mSAConfigOptions.mAnonymousId);
      }

   }

   void enableAutoTrack(int var1) {
      if (var1 > 0 && var1 <= 15) {
         try {
            this.mAutoTrack = true;
            SAConfigOptions var2 = mSAConfigOptions;
            var2.setAutoTrackEventType(var1 | var2.mAutoTrackEventType);
         } catch (Exception var3) {
            SALog.printStackTrace(var3);
         }
      }

   }

   public Context getContext() {
      return this.mContext;
   }

   public SensorsDataAPI.DebugMode getDebugMode() {
      return this.mDebugMode;
   }

   SensorsDataDeepLinkCallback getDeepLinkCallback() {
      return this.mDeepLinkCallback;
   }

   protected JSONObject getDynamicProperty() {
      Object var3 = null;
      JSONObject var2 = null;
      JSONObject var1 = var2;

      label47: {
         Exception var10000;
         label40: {
            boolean var10001;
            SensorsDataDynamicSuperProperties var4;
            try {
               var4 = this.mDynamicSuperPropertiesCallBack;
            } catch (Exception var7) {
               var10000 = var7;
               var10001 = false;
               break label40;
            }

            var1 = (JSONObject)var3;
            if (var4 == null) {
               return var1;
            }

            var1 = var2;

            try {
               var2 = var4.getDynamicSuperProperties();
            } catch (Exception var6) {
               var10000 = var6;
               var10001 = false;
               break label40;
            }

            var1 = var2;

            try {
               SADataHelper.assertPropertyTypes(var2);
               break label47;
            } catch (Exception var5) {
               var10000 = var5;
               var10001 = false;
            }
         }

         Exception var8 = var10000;
         SALog.printStackTrace(var8);
         return var1;
      }

      var1 = var2;
      return var1;
   }

   public BaseSensorsDataSDKRemoteManager getRemoteManager() {
      return this.mRemoteManager;
   }

   public SensorsDataEncrypt getSensorsDataEncrypt() {
      return this.mSensorsDataEncrypt;
   }

   void handleJsMessage(WeakReference<View> var1, String var2) {
      CopyOnWriteArrayList var3 = this.mSAJSListeners;
      if (var3 != null && var3.size() > 0) {
         Iterator var6 = this.mSAJSListeners.iterator();

         while(var6.hasNext()) {
            SAJSListener var4 = (SAJSListener)var6.next();
            if (var4 != null) {
               try {
                  var4.onReceiveJSMessage(var1, var2);
               } catch (Exception var5) {
                  SALog.printStackTrace(var5);
               }
            }
         }
      }

   }

   protected void initSAConfig(String var1, String var2) {
      Bundle var4;
      try {
         var4 = this.mContext.getApplicationContext().getPackageManager().getApplicationInfo(var2, 128).metaData;
      } catch (PackageManager.NameNotFoundException var6) {
         SALog.printStackTrace(var6);
         var4 = null;
      }

      Bundle var5 = var4;
      if (var4 == null) {
         var5 = new Bundle();
      }

      if (mSAConfigOptions == null) {
         this.mSDKConfigInit = false;
         mSAConfigOptions = new SAConfigOptions(var1);
      } else {
         this.mSDKConfigInit = true;
      }

      if (mSAConfigOptions.mEnableEncrypt) {
         this.mSensorsDataEncrypt = new SensorsDataEncrypt(this.mContext, mSAConfigOptions.mPersistentSecretKey);
      }

      DbAdapter.getInstance(this.mContext, var2, this.mSensorsDataEncrypt);
      this.mTrackTaskManager.setDataCollectEnable(mSAConfigOptions.isDataCollectEnable);
      if (mSAConfigOptions.mInvokeLog) {
         this.enableLog(mSAConfigOptions.mLogEnabled);
      } else {
         boolean var3;
         if (this.mDebugMode != SensorsDataAPI.DebugMode.DEBUG_OFF) {
            var3 = true;
         } else {
            var3 = false;
         }

         this.enableLog(var5.getBoolean("com.sensorsdata.analytics.android.EnableLogging", var3));
      }

      this.setServerUrl(var1);
      if (mSAConfigOptions.mEnableTrackAppCrash) {
         SensorsDataExceptionHandler.enableAppCrash();
      }

      if (mSAConfigOptions.mFlushInterval == 0) {
         mSAConfigOptions.setFlushInterval(var5.getInt("com.sensorsdata.analytics.android.FlushInterval", 15000));
      }

      if (mSAConfigOptions.mFlushBulkSize == 0) {
         mSAConfigOptions.setFlushBulkSize(var5.getInt("com.sensorsdata.analytics.android.FlushBulkSize", 100));
      }

      if (mSAConfigOptions.mMaxCacheSize == 0L) {
         mSAConfigOptions.setMaxCacheSize(33554432L);
      }

      if (mSAConfigOptions.isSubProcessFlushData && DbAdapter.getInstance().isFirstProcess()) {
         DbAdapter.getInstance().commitFirstProcessState(false);
         DbAdapter.getInstance().commitSubProcessFlushState(false);
      }

      this.mAutoTrack = var5.getBoolean("com.sensorsdata.analytics.android.AutoTrack", false);
      if (mSAConfigOptions.mAutoTrackEventType != 0) {
         this.enableAutoTrack(mSAConfigOptions.mAutoTrackEventType);
         this.mAutoTrack = true;
      }

      if (!mSAConfigOptions.mInvokeHeatMapEnabled) {
         mSAConfigOptions.mHeatMapEnabled = var5.getBoolean("com.sensorsdata.analytics.android.HeatMap", false);
      }

      if (!mSAConfigOptions.mInvokeHeatMapConfirmDialog) {
         mSAConfigOptions.mHeatMapConfirmDialogEnabled = var5.getBoolean("com.sensorsdata.analytics.android.EnableHeatMapConfirmDialog", false);
      }

      if (!mSAConfigOptions.mInvokeVisualizedEnabled) {
         mSAConfigOptions.mVisualizedEnabled = var5.getBoolean("com.sensorsdata.analytics.android.VisualizedAutoTrack", false);
      }

      if (!mSAConfigOptions.mInvokeVisualizedConfirmDialog) {
         mSAConfigOptions.mVisualizedConfirmDialogEnabled = var5.getBoolean("com.sensorsdata.analytics.android.EnableVisualizedAutoTrackConfirmDialog", false);
      }

      this.enableTrackScreenOrientation(mSAConfigOptions.mTrackScreenOrientationEnabled);
      if (!TextUtils.isEmpty(mSAConfigOptions.mAnonymousId)) {
         this.identify(mSAConfigOptions.mAnonymousId);
      }

      SHOW_DEBUG_INFO_VIEW = var5.getBoolean("com.sensorsdata.analytics.android.ShowDebugInfoView", true);
      this.mDisableDefaultRemoteConfig = var5.getBoolean("com.sensorsdata.analytics.android.DisableDefaultRemoteConfig", false);
      var1 = AppInfoUtils.getMainProcessName(this.mContext);
      this.mMainProcessName = var1;
      if (TextUtils.isEmpty(var1)) {
         this.mMainProcessName = var5.getString("com.sensorsdata.analytics.android.MainProcessName");
      }

      mIsMainProcess = AppInfoUtils.isMainProcess(this.mContext, this.mMainProcessName);
      this.mDisableTrackDeviceId = var5.getBoolean("com.sensorsdata.analytics.android.DisableTrackDeviceId", false);
      if (this.isSaveDeepLinkInfo()) {
         ChannelUtils.loadUtmByLocal(this.mContext);
      } else {
         ChannelUtils.clearLocalUtm(this.mContext);
      }

   }

   public boolean isAppHeatMapConfirmDialogEnabled() {
      return mSAConfigOptions.mHeatMapConfirmDialogEnabled;
   }

   public boolean isDisableDefaultRemoteConfig() {
      return this.mDisableDefaultRemoteConfig;
   }

   protected boolean isFirstDay(long var1) {
      String var4 = (String)this.mFirstDay.get();
      if (var4 == null) {
         return true;
      } else {
         try {
            if (this.mIsFirstDayDateFormat == null) {
               SimpleDateFormat var5 = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault());
               this.mIsFirstDayDateFormat = var5;
            }

            boolean var3 = var4.equals(this.mIsFirstDayDateFormat.format(var1));
            return var3;
         } catch (Exception var6) {
            SALog.printStackTrace(var6);
            return true;
         }
      }
   }

   boolean isMultiProcessFlushData() {
      return mSAConfigOptions.isSubProcessFlushData;
   }

   boolean isSaveDeepLinkInfo() {
      return mSAConfigOptions.mEnableSaveDeepLinkInfo;
   }

   public boolean isVisualizedAutoTrackConfirmDialogEnabled() {
      return mSAConfigOptions.mVisualizedConfirmDialogEnabled;
   }

   public void setDebugMode(SensorsDataAPI.DebugMode var1) {
      this.mDebugMode = var1;
      if (var1 == SensorsDataAPI.DebugMode.DEBUG_OFF) {
         this.enableLog(false);
         SALog.setDebug(false);
         this.mServerUrl = this.mOriginServerUrl;
      } else {
         this.enableLog(true);
         SALog.setDebug(true);
         this.setServerUrl(this.mOriginServerUrl);
      }

   }

   public void setRemoteManager(BaseSensorsDataSDKRemoteManager var1) {
      this.mRemoteManager = var1;
   }

   protected Map<String, Object> setupDeviceInfo() {
      HashMap var1 = new HashMap();
      var1.put("$lib", "Android");
      var1.put("$lib_version", "5.1.0");
      var1.put("$os", "Android");
      var1.put("$os_version", DeviceUtils.getOS());
      var1.put("$manufacturer", DeviceUtils.getManufacturer());
      var1.put("$model", DeviceUtils.getModel());
      var1.put("$app_version", AppInfoUtils.getAppVersionName(this.mContext));
      int[] var2 = DeviceUtils.getDeviceSize(this.mContext);
      var1.put("$screen_width", var2[0]);
      var1.put("$screen_height", var2[1]);
      String var3 = SensorsDataUtils.getCarrier(this.mContext);
      if (!TextUtils.isEmpty(var3)) {
         var1.put("$carrier", var3);
      }

      if (!this.mDisableTrackDeviceId && !TextUtils.isEmpty(this.mAndroidId)) {
         var1.put("$device_id", this.mAndroidId);
      }

      Integer var4 = TimeUtils.getZoneOffset();
      if (var4 != null) {
         var1.put("$timezone_offset", var4);
      }

      var1.put("$app_id", AppInfoUtils.getProcessName(this.mContext));
      var1.put("$app_name", AppInfoUtils.getAppName(this.mContext));
      return Collections.unmodifiableMap(var1);
   }

   void trackAutoEvent(String var1, JSONObject var2) {
      this.trackInternal(var1, SADataHelper.appendLibMethodAutoTrack(var2));
   }

   void trackChannelDebugInstallation() {
      JSONObject var1 = new JSONObject();
      this.addTimeProperty(var1);
      this.transformInstallationTaskQueue(new Runnable(this, var1) {
         final AbstractSensorsDataAPI this$0;
         final JSONObject val$_properties;

         {
            this.this$0 = var1;
            this.val$_properties = var2;
         }

         public void run() {
            // $FF: Couldn't be decompiled
         }
      });
   }

   protected void trackEvent(EventType var1, String var2, JSONObject var3, String var4) {
      this.trackEvent(var1, var2, var3, (JSONObject)null, var4);
   }

   protected void trackEvent(EventType param1, String param2, JSONObject param3, JSONObject param4, String param5) {
      // $FF: Couldn't be decompiled
   }

   protected void trackEventH5(String param1) {
      // $FF: Couldn't be decompiled
   }

   public void trackInternal(String var1, JSONObject var2) {
      this.mTrackTaskManager.addTrackEventTask(new Runnable(this, var1, var2) {
         final AbstractSensorsDataAPI this$0;
         final String val$eventName;
         final JSONObject val$properties;

         {
            this.this$0 = var1;
            this.val$eventName = var2;
            this.val$properties = var3;
         }

         public void run() {
            try {
               this.this$0.trackEvent(EventType.TRACK, this.val$eventName, this.val$properties, (String)null);
            } catch (Exception var2) {
               SALog.printStackTrace(var2);
            }

         }
      });
   }

   protected void trackItemEvent(String var1, String var2, String var3, long var4, JSONObject var6) {
      Exception var10000;
      label90: {
         boolean var10001;
         try {
            SADataHelper.assertKey(var1);
            SADataHelper.assertValue(var2);
            SADataHelper.assertPropertyTypes(var6);
            if (!mSAConfigOptions.isDataCollectEnable) {
               this.transformItemTaskQueue(var1, var2, var3, var4, var6);
               return;
            }
         } catch (Exception var18) {
            var10000 = var18;
            var10001 = false;
            break label90;
         }

         JSONObject var8 = null;
         String var7 = var8;
         if (var6 != null) {
            var7 = var8;

            try {
               if (var6.has("$project")) {
                  var7 = (String)var6.get("$project");
                  var6.remove("$project");
               }
            } catch (Exception var17) {
               var10000 = var17;
               var10001 = false;
               break label90;
            }
         }

         try {
            var8 = new JSONObject();
            var8.put("$lib", "Android");
            var8.put("$lib_version", "5.1.0");
            var8.put("$lib_method", "code");
            if (this.mDeviceInfo.containsKey("$app_version")) {
               var8.put("$app_version", this.mDeviceInfo.get("$app_version"));
            }
         } catch (Exception var16) {
            var10000 = var16;
            var10001 = false;
            break label90;
         }

         JSONObject var9;
         try {
            var9 = (JSONObject)this.mSuperProperties.get();
         } catch (Exception var15) {
            var10000 = var15;
            var10001 = false;
            break label90;
         }

         if (var9 != null) {
            try {
               if (var9.has("$app_version")) {
                  var8.put("$app_version", var9.get("$app_version"));
               }
            } catch (Exception var14) {
               var10000 = var14;
               var10001 = false;
               break label90;
            }
         }

         label91: {
            StackTraceElement[] var22;
            try {
               Exception var21 = new Exception();
               var22 = var21.getStackTrace();
               if (var22.length <= 1) {
                  break label91;
               }
            } catch (Exception var13) {
               var10000 = var13;
               var10001 = false;
               break label90;
            }

            StackTraceElement var23 = var22[0];

            try {
               String var24 = String.format("%s##%s##%s##%s", var23.getClassName(), var23.getMethodName(), var23.getFileName(), var23.getLineNumber());
               if (!TextUtils.isEmpty(var24)) {
                  var8.put("$lib_detail", var24);
               }
            } catch (Exception var12) {
               var10000 = var12;
               var10001 = false;
               break label90;
            }
         }

         try {
            var9 = new JSONObject();
            var9.put("item_type", var1);
            var9.put("item_id", var2);
            var9.put("type", var3);
            var9.put("time", var4);
            var9.put("properties", TimeUtils.formatDate(var6));
            var9.put("lib", var8);
            if (!TextUtils.isEmpty(var7)) {
               var9.put("project", var7);
            }
         } catch (Exception var11) {
            var10000 = var11;
            var10001 = false;
            break label90;
         }

         try {
            this.mMessages.enqueueEventMessage(var3, var9);
            StringBuilder var20 = new StringBuilder();
            var20.append("track event:\n");
            var20.append(JSONUtils.formatJson(var9.toString()));
            SALog.i("SA.SensorsDataAPI", var20.toString());
            return;
         } catch (Exception var10) {
            var10000 = var10;
            var10001 = false;
         }
      }

      Exception var19 = var10000;
      SALog.printStackTrace(var19);
   }

   protected void trackTimerState(String var1, boolean var2) {
      long var3 = SystemClock.elapsedRealtime();
      this.mTrackTaskManager.addTrackEventTask(new Runnable(this, var1, var2, var3) {
         final AbstractSensorsDataAPI this$0;
         final String val$eventName;
         final boolean val$isPause;
         final long val$startTime;

         {
            this.this$0 = var1;
            this.val$eventName = var2;
            this.val$isPause = var3;
            this.val$startTime = var4;
         }

         public void run() {
            // $FF: Couldn't be decompiled
         }
      });
   }

   protected void transformInstallationTaskQueue(Runnable var1) {
      if (!mSAConfigOptions.isDataCollectEnable) {
         this.mTrackTaskManager.addTrackEventTask(new Runnable(this, var1) {
            final AbstractSensorsDataAPI this$0;
            final Runnable val$runnable;

            {
               this.this$0 = var1;
               this.val$runnable = var2;
            }

            public void run() {
               this.this$0.mTrackTaskManager.transformTaskQueue(this.val$runnable);
            }
         });
      } else {
         this.mTrackTaskManager.addTrackEventTask(var1);
      }
   }
}
