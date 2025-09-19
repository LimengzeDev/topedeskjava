package com.sensorsdata.analytics.android.sdk;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.os.SystemClock;
import android.text.TextUtils;
import com.sensorsdata.analytics.android.sdk.data.DbAdapter;
import com.sensorsdata.analytics.android.sdk.data.persistent.PersistentFirstDay;
import com.sensorsdata.analytics.android.sdk.data.persistent.PersistentFirstStart;
import com.sensorsdata.analytics.android.sdk.deeplink.DeepLinkManager;
import com.sensorsdata.analytics.android.sdk.util.AopUtil;
import com.sensorsdata.analytics.android.sdk.util.ChannelUtils;
import com.sensorsdata.analytics.android.sdk.util.SADataHelper;
import com.sensorsdata.analytics.android.sdk.util.SensorsDataUtils;
import com.sensorsdata.analytics.android.sdk.util.TimeUtils;
import com.sensorsdata.analytics.android.sdk.visual.HeatMapService;
import com.sensorsdata.analytics.android.sdk.visual.VisualizedAutoTrackService;
import java.util.Locale;
import org.json.JSONObject;

class SensorsDataActivityLifecycleCallbacks implements Application.ActivityLifecycleCallbacks {
   private static final String APP_VERSION = "$app_version";
   private static final String EVENT_TIMER = "event_timer";
   private static final String LIB_VERSION = "$lib_version";
   private static final String TAG = "SA.LifecycleCallbacks";
   private static final int TIME_INTERVAL = 2000;
   private static final String TRACK_TIMER = "track_timer";
   private final String APP_END_DATA = "app_end_data";
   private final String APP_END_MESSAGE_TIME = "app_end_message_time";
   private final String APP_END_TIME = "app_end_time";
   private final String APP_RESET_STATE = "app_reset_state";
   private final String APP_START_TIME = "app_start_time";
   private final String ELAPSE_TIME = "elapse_time";
   private final int MESSAGE_CODE_APP_END = 0;
   private final int MESSAGE_CODE_START = 100;
   private final int MESSAGE_CODE_STOP = 200;
   private final int MESSAGE_CODE_TIMER = 300;
   private final String TIME = "time";
   private JSONObject activityProperty = new JSONObject();
   private String app_version;
   private final JSONObject endDataProperty = new JSONObject();
   private String lib_version;
   private final DbAdapter mDbAdapter;
   private JSONObject mDeepLinkProperty = new JSONObject();
   private final PersistentFirstDay mFirstDay;
   private final PersistentFirstStart mFirstStart;
   private Handler mHandler;
   private final SensorsDataAPI mSensorsDataInstance;
   private int mStartActivityCount;
   private int mStartTimerCount;
   private long messageReceiveTime = 0L;
   private boolean resumeFromBackground = false;

   SensorsDataActivityLifecycleCallbacks(SensorsDataAPI var1, PersistentFirstStart var2, PersistentFirstDay var3, Context var4) {
      this.mSensorsDataInstance = var1;
      this.mFirstStart = var2;
      this.mFirstDay = var3;
      this.mDbAdapter = DbAdapter.getInstance();

      try {
         this.app_version = var4.getPackageManager().getPackageInfo(var4.getPackageName(), 0).versionName;
         this.lib_version = "5.1.0";
      } catch (Exception var5) {
         SALog.i("SA.LifecycleCallbacks", "Exception getting version name = ", var5);
      }

      this.initHandler();
   }

   private void buildScreenProperties(Activity var1) {
      JSONObject var2 = AopUtil.buildTitleNoAutoTrackerProperties(var1);
      this.activityProperty = var2;
      SensorsDataUtils.mergeJSONObject(var2, this.endDataProperty);
      if (this.isDeepLinkParseSuccess(var1)) {
         ChannelUtils.removeDeepLinkInfo(this.endDataProperty);
         if (this.mDeepLinkProperty == null) {
            this.mDeepLinkProperty = new JSONObject();
         }

         DeepLinkManager.mergeDeepLinkProperty(this.mDeepLinkProperty);
      }

   }

   private void checkFirstDay() {
      if (this.mFirstDay.get() == null && SensorsDataAPI.getConfigOptions().isDataCollectEnable) {
         this.mFirstDay.commit(TimeUtils.formatTime(System.currentTimeMillis(), "yyyy-MM-dd"));
      }

   }

   private String duration(long var1, long var3) {
      var1 = var3 - var1;
      if (var1 >= 0L && var1 <= 86400000L) {
         Exception var10000;
         label27: {
            float var5 = (float)var1 / 1000.0F;
            boolean var10001;
            String var6;
            if (var5 < 0.0F) {
               try {
                  var6 = String.valueOf(0);
               } catch (Exception var9) {
                  var10000 = var9;
                  var10001 = false;
                  break label27;
               }
            } else {
               try {
                  var6 = String.format(Locale.CHINA, "%.3f", var5);
               } catch (Exception var8) {
                  var10000 = var8;
                  var10001 = false;
                  break label27;
               }
            }

            try {
               return var6;
            } catch (Exception var7) {
               var10000 = var7;
               var10001 = false;
            }
         }

         Exception var10 = var10000;
         SALog.printStackTrace(var10);
         return String.valueOf(0);
      } else {
         return String.valueOf(0);
      }
   }

   private void generateAppEndData(long var1, long var3) {
      Exception var10000;
      label45: {
         boolean var10001;
         try {
            if (!SensorsDataAPI.getConfigOptions().isDataCollectEnable) {
               return;
            }
         } catch (Exception var12) {
            var10000 = var12;
            var10001 = false;
            break label45;
         }

         long var5 = var1;
         if (var1 == 0L) {
            try {
               var5 = System.currentTimeMillis();
            } catch (Exception var11) {
               var10000 = var11;
               var10001 = false;
               break label45;
            }
         }

         JSONObject var7;
         try {
            var7 = this.endDataProperty;
         } catch (Exception var10) {
            var10000 = var10;
            var10001 = false;
            break label45;
         }

         var1 = var3;
         if (var3 == 0L) {
            try {
               var1 = SystemClock.elapsedRealtime();
            } catch (Exception var9) {
               var10000 = var9;
               var10001 = false;
               break label45;
            }
         }

         try {
            var7.put("event_timer", var1);
            this.endDataProperty.put("track_timer", var5);
            this.endDataProperty.put("$app_version", this.app_version);
            this.endDataProperty.put("$lib_version", this.lib_version);
            ChannelUtils.mergeUtmToEndData(ChannelUtils.getLatestUtmProperties(), this.endDataProperty);
            this.mDbAdapter.commitAppEndData(this.endDataProperty.toString());
            this.mDbAdapter.commitAppEndTime(var5);
            return;
         } catch (Exception var8) {
            var10000 = var8;
            var10001 = false;
         }
      }

      Exception var13 = var10000;
      SALog.printStackTrace(var13);
   }

   private void handleStartedMessage(Message var1) {
      Exception var10000;
      Exception var40;
      label212: {
         int var2;
         DbAdapter var8;
         boolean var10001;
         try {
            var2 = this.mDbAdapter.getActivityCount();
            this.mStartActivityCount = var2;
            var8 = this.mDbAdapter;
         } catch (Exception var37) {
            var10000 = var37;
            var10001 = false;
            break label212;
         }

         ++var2;

         label213: {
            try {
               this.mStartActivityCount = var2;
               var8.commitActivityCount(var2);
               if (this.mStartActivityCount != 1) {
                  break label213;
               }

               if (this.mSensorsDataInstance.isSaveDeepLinkInfo()) {
                  SensorsDataUtils.mergeJSONObject(ChannelUtils.getLatestUtmProperties(), this.endDataProperty);
               }
            } catch (Exception var36) {
               var10000 = var36;
               var10001 = false;
               break label212;
            }

            boolean var7;
            try {
               this.mHandler.removeMessages(0);
               if (!this.isSessionTimeOut()) {
                  break label213;
               }

               this.mHandler.sendMessage(this.obtainAppEndMessage(false));
               this.checkFirstDay();
               var7 = (Boolean)this.mFirstStart.get();
            } catch (Exception var35) {
               var10000 = var35;
               var10001 = false;
               break label212;
            }

            Exception var41;
            try {
               this.mSensorsDataInstance.appBecomeActive();
            } catch (Exception var23) {
               var41 = var23;

               try {
                  SALog.printStackTrace(var41);
               } catch (Exception var22) {
                  var10000 = var22;
                  var10001 = false;
                  break label212;
               }
            }

            try {
               if (this.resumeFromBackground) {
                  this.mSensorsDataInstance.getRemoteManager().applySDKConfigFromCache();
                  this.mSensorsDataInstance.resumeTrackScreenOrientation();
               }
            } catch (Exception var34) {
               var10000 = var34;
               var10001 = false;
               break label212;
            }

            Bundle var38;
            try {
               this.mSensorsDataInstance.getRemoteManager().pullSDKConfigFromServer();
               var38 = var1.getData();
            } catch (Exception var21) {
               var10000 = var21;
               var10001 = false;
               break label212;
            }

            long var3;
            label214: {
               label215: {
                  try {
                     if (!this.mSensorsDataInstance.isAutoTrackEnabled() || this.mSensorsDataInstance.isAutoTrackEventTypeIgnored(SensorsDataAPI.AutoTrackEventType.APP_START)) {
                        break label214;
                     }
                  } catch (Exception var33) {
                     var10000 = var33;
                     var10001 = false;
                     break label215;
                  }

                  if (var7) {
                     try {
                        this.mFirstStart.commit(false);
                     } catch (Exception var32) {
                        var10000 = var32;
                        var10001 = false;
                        break label215;
                     }
                  }

                  JSONObject var9;
                  JSONObject var42;
                  try {
                     var9 = new JSONObject();
                     var9.put("$resume_from_background", this.resumeFromBackground);
                     var9.put("$is_first_time", var7);
                     SensorsDataUtils.mergeJSONObject(this.activityProperty, var9);
                     var42 = this.mDeepLinkProperty;
                  } catch (Exception var31) {
                     var10000 = var31;
                     var10001 = false;
                     break label215;
                  }

                  if (var42 != null) {
                     try {
                        SensorsDataUtils.mergeJSONObject(var42, var9);
                        this.mDeepLinkProperty = null;
                     } catch (Exception var30) {
                        var10000 = var30;
                        var10001 = false;
                        break label215;
                     }
                  }

                  try {
                     var3 = var38.getLong("time");
                  } catch (Exception var29) {
                     var10000 = var29;
                     var10001 = false;
                     break label215;
                  }

                  if (var3 <= 0L) {
                     try {
                        var3 = System.currentTimeMillis();
                     } catch (Exception var28) {
                        var10000 = var28;
                        var10001 = false;
                        break label215;
                     }
                  }

                  try {
                     var9.put("event_time", var3);
                     this.mSensorsDataInstance.trackAutoEvent("$AppStart", var9);
                     break label214;
                  } catch (Exception var27) {
                     var10000 = var27;
                     var10001 = false;
                  }
               }

               var41 = var10000;

               try {
                  SALog.i("SA.LifecycleCallbacks", (Throwable)var41);
               } catch (Exception var20) {
                  var10000 = var20;
                  var10001 = false;
                  break label212;
               }
            }

            try {
               var3 = var38.getLong("elapse_time");
            } catch (Exception var19) {
               var10000 = var19;
               var10001 = false;
               break label212;
            }

            label216: {
               DbAdapter var39;
               label217: {
                  try {
                     var39 = this.mDbAdapter;
                  } catch (Exception var26) {
                     var10001 = false;
                     break label217;
                  }

                  long var5;
                  if (var3 > 0L) {
                     var5 = var3;
                  } else {
                     try {
                        var5 = SystemClock.elapsedRealtime();
                     } catch (Exception var25) {
                        var10001 = false;
                        break label217;
                     }
                  }

                  try {
                     var39.commitAppStartTime(var5);
                     break label216;
                  } catch (Exception var24) {
                     var10001 = false;
                  }
               }

               try {
                  var39 = this.mDbAdapter;
               } catch (Exception var18) {
                  var10000 = var18;
                  var10001 = false;
                  break label212;
               }

               if (var3 <= 0L) {
                  try {
                     var3 = SystemClock.elapsedRealtime();
                  } catch (Exception var17) {
                     var10000 = var17;
                     var10001 = false;
                     break label212;
                  }
               }

               try {
                  var39.commitAppStartTime(var3);
               } catch (Exception var16) {
                  var10000 = var16;
                  var10001 = false;
                  break label212;
               }
            }

            try {
               var7 = this.resumeFromBackground;
            } catch (Exception var15) {
               var10000 = var15;
               var10001 = false;
               break label212;
            }

            if (var7) {
               try {
                  HeatMapService.getInstance().resume();
                  VisualizedAutoTrackService.getInstance().resume();
               } catch (Exception var14) {
                  var40 = var14;

                  try {
                     SALog.printStackTrace(var40);
                  } catch (Exception var13) {
                     var10000 = var13;
                     var10001 = false;
                     break label212;
                  }
               }
            }

            try {
               this.resumeFromBackground = true;
            } catch (Exception var12) {
               var10000 = var12;
               var10001 = false;
               break label212;
            }
         }

         try {
            var2 = this.mStartTimerCount++;
         } catch (Exception var11) {
            var10000 = var11;
            var10001 = false;
            break label212;
         }

         if (var2 != 0) {
            return;
         }

         try {
            this.mHandler.sendEmptyMessage(300);
            return;
         } catch (Exception var10) {
            var10000 = var10;
            var10001 = false;
         }
      }

      var40 = var10000;
      SALog.printStackTrace(var40);
   }

   private void handleStoppedMessage(Message var1) {
      Exception var10000;
      label51: {
         boolean var10001;
         int var2;
         try {
            var2 = this.mStartTimerCount - 1;
            this.mStartTimerCount = var2;
         } catch (Exception var7) {
            var10000 = var7;
            var10001 = false;
            break label51;
         }

         if (var2 == 0) {
            try {
               this.mHandler.removeMessages(300);
            } catch (Exception var6) {
               var10000 = var6;
               var10001 = false;
               break label51;
            }
         }

         try {
            var2 = this.mDbAdapter.getActivityCount();
            this.mStartActivityCount = var2;
         } catch (Exception var5) {
            var10000 = var5;
            var10001 = false;
            break label51;
         }

         if (var2 > 0) {
            --var2;

            try {
               this.mStartActivityCount = var2;
            } catch (Exception var4) {
               var10000 = var4;
               var10001 = false;
               break label51;
            }
         } else {
            var2 = 0;
         }

         try {
            this.mStartActivityCount = var2;
            this.mDbAdapter.commitActivityCount(var2);
            if (this.mStartActivityCount <= 0) {
               this.mSensorsDataInstance.flushSync();
               Bundle var9 = var1.getData();
               this.generateAppEndData(var9.getLong("time"), var9.getLong("elapse_time"));
               this.mHandler.sendMessageDelayed(this.obtainAppEndMessage(true), (long)this.mSensorsDataInstance.mSessionTime);
            }

            return;
         } catch (Exception var3) {
            var10000 = var3;
            var10001 = false;
         }
      }

      Exception var8 = var10000;
      SALog.printStackTrace(var8);
   }

   private void initHandler() {
      try {
         HandlerThread var1 = new HandlerThread("SENSORS_DATA_THREAD");
         var1.start();
         Handler var2 = new Handler(this, var1.getLooper()) {
            final SensorsDataActivityLifecycleCallbacks this$0;

            {
               this.this$0 = var1;
            }

            public void handleMessage(Message var1) {
               int var2 = var1.what;
               if (var2 != 0) {
                  if (var2 != 100) {
                     if (var2 != 200) {
                        if (var2 == 300) {
                           if (this.this$0.mSensorsDataInstance.isAutoTrackEnabled() && this.this$0.isAutoTrackAppEnd()) {
                              this.this$0.generateAppEndData(0L, 0L);
                           }

                           if (this.this$0.mStartTimerCount > 0) {
                              this.this$0.mHandler.sendEmptyMessageDelayed(300, 2000L);
                           }
                        }
                     } else {
                        this.this$0.handleStoppedMessage(var1);
                     }
                  } else {
                     this.this$0.handleStartedMessage(var1);
                  }
               } else {
                  if (this.this$0.messageReceiveTime != 0L && SystemClock.elapsedRealtime() - this.this$0.messageReceiveTime < (long)this.this$0.mSensorsDataInstance.mSessionTime) {
                     SALog.i("SA.LifecycleCallbacks", "$AppEnd 事件已触发。");
                     return;
                  }

                  this.this$0.messageReceiveTime = SystemClock.elapsedRealtime();
                  Bundle var9 = var1.getData();
                  long var5 = var9.getLong("app_start_time");
                  long var7 = var9.getLong("app_end_time");
                  String var10 = var9.getString("app_end_data");
                  if (var9.getBoolean("app_reset_state")) {
                     this.this$0.resetState();
                     if (DbAdapter.getInstance().getActivityCount() <= 0) {
                        this.this$0.trackAppEnd(var5, var7, var10);
                     }
                  } else {
                     long var3 = var9.getLong("app_end_message_time");
                     if (var7 != 0L) {
                        var3 = var7 + 2000L;
                     }

                     this.this$0.trackAppEnd(var5, var3, var10);
                  }
               }

            }
         };
         this.mHandler = var2;
      } catch (Exception var3) {
         SALog.printStackTrace(var3);
      }

   }

   private boolean isAutoTrackAppEnd() {
      return this.mSensorsDataInstance.isAutoTrackEventTypeIgnored(SensorsDataAPI.AutoTrackEventType.APP_END) ^ true;
   }

   private boolean isDeepLinkParseSuccess(Activity var1) {
      try {
         Intent var2 = var1.getIntent();
         if (!var2.getBooleanExtra("is_analytics_deeplink", false) && DeepLinkManager.parseDeepLink(var1, this.mSensorsDataInstance.isSaveDeepLinkInfo(), this.mSensorsDataInstance.getDeepLinkCallback())) {
            var2.putExtra("is_analytics_deeplink", true);
            return true;
         }
      } catch (Exception var3) {
         SALog.printStackTrace(var3);
      }

      return false;
   }

   private boolean isSessionTimeOut() {
      long var6 = Math.max(System.currentTimeMillis(), 946656000000L);
      long var2 = 0L;

      long var4;
      label39: {
         Exception var8;
         label43: {
            label37: {
               label36: {
                  try {
                     String var12 = DbAdapter.getInstance().getAppEndData();
                     if (!TextUtils.isEmpty(var12)) {
                        JSONObject var9 = new JSONObject(var12);
                        var4 = var9.optLong("track_timer");
                        break label36;
                     }
                  } catch (Exception var11) {
                     var8 = var11;
                     break label43;
                  }

                  var2 = 0L;
                  break label37;
               }

               var2 = var4;
            }

            var4 = var2;
            if (var2 != 0L) {
               break label39;
            }

            try {
               var4 = this.mDbAdapter.getAppEndTime();
               break label39;
            } catch (Exception var10) {
               var8 = var10;
            }
         }

         SALog.printStackTrace(var8);
         var4 = var2;
      }

      boolean var1;
      if (Math.abs(var6 - var4) > (long)this.mSensorsDataInstance.mSessionTime) {
         var1 = true;
      } else {
         var1 = false;
      }

      StringBuilder var13 = new StringBuilder();
      var13.append("SessionTimeOut:");
      var13.append(var1);
      SALog.d("SA.LifecycleCallbacks", var13.toString());
      return var1;
   }

   private Message obtainAppEndMessage(boolean var1) {
      Message var3 = Message.obtain(this.mHandler);
      var3.what = 0;
      Bundle var2 = new Bundle();
      var2.putLong("app_start_time", DbAdapter.getInstance().getAppStartTime());
      var2.putLong("app_end_time", DbAdapter.getInstance().getAppEndTime());
      var2.putString("app_end_data", DbAdapter.getInstance().getAppEndData());
      var2.putLong("app_end_message_time", System.currentTimeMillis());
      var2.putBoolean("app_reset_state", var1);
      var3.setData(var2);
      return var3;
   }

   private void resetState() {
      try {
         this.mSensorsDataInstance.stopTrackScreenOrientation();
         this.mSensorsDataInstance.getRemoteManager().resetPullSDKConfigTimer();
         HeatMapService.getInstance().stop();
         VisualizedAutoTrackService.getInstance().stop();
         this.mSensorsDataInstance.appEnterBackground();
         this.resumeFromBackground = true;
         this.mSensorsDataInstance.clearLastScreenUrl();
      } catch (Exception var2) {
         SALog.printStackTrace(var2);
      }

   }

   private void sendActivityHandleMessage(int var1) {
      Message var3 = this.mHandler.obtainMessage();
      Bundle var2 = new Bundle();
      var2.putLong("time", System.currentTimeMillis());
      var2.putLong("elapse_time", SystemClock.elapsedRealtime());
      var3.what = var1;
      var3.setData(var2);
      this.mHandler.sendMessage(var3);
   }

   private void trackAppEnd(long param1, long param3, String param5) {
      // $FF: Couldn't be decompiled
   }

   public void onActivityCreated(Activity var1, Bundle var2) {
      SensorsDataUtils.handleSchemeUrl(var1, var1.getIntent());
   }

   public void onActivityDestroyed(Activity var1) {
   }

   public void onActivityPaused(Activity var1) {
   }

   public void onActivityResumed(Activity var1) {
      Exception var10000;
      label39: {
         boolean var10001;
         JSONObject var2;
         label38: {
            JSONObject var3;
            try {
               this.buildScreenProperties(var1);
               if (!this.mSensorsDataInstance.isAutoTrackEnabled() || this.mSensorsDataInstance.isActivityAutoTrackAppViewScreenIgnored(var1.getClass()) || this.mSensorsDataInstance.isAutoTrackEventTypeIgnored(SensorsDataAPI.AutoTrackEventType.APP_VIEW_SCREEN)) {
                  return;
               }

               var2 = new JSONObject();
               SensorsDataUtils.mergeJSONObject(this.activityProperty, var2);
               if (!(var1 instanceof ScreenAutoTracker)) {
                  break label38;
               }

               var3 = ((ScreenAutoTracker)var1).getTrackProperties();
            } catch (Exception var6) {
               var10000 = var6;
               var10001 = false;
               break label39;
            }

            if (var3 != null) {
               try {
                  SensorsDataUtils.mergeJSONObject(var3, var2);
               } catch (Exception var5) {
                  var10000 = var5;
                  var10001 = false;
                  break label39;
               }
            }
         }

         try {
            DeepLinkManager.mergeDeepLinkProperty(var2);
            DeepLinkManager.resetDeepLinkProcessor();
            var2 = SADataHelper.appendLibMethodAutoTrack(var2);
            this.mSensorsDataInstance.trackViewScreen(SensorsDataUtils.getScreenUrl(var1), var2);
            return;
         } catch (Exception var4) {
            var10000 = var4;
            var10001 = false;
         }
      }

      Exception var7 = var10000;
      SALog.printStackTrace(var7);
   }

   public void onActivitySaveInstanceState(Activity var1, Bundle var2) {
   }

   public void onActivityStarted(Activity var1) {
      if (this.mStartActivityCount == 0) {
         this.buildScreenProperties(var1);
      }

      this.sendActivityHandleMessage(100);
   }

   public void onActivityStopped(Activity var1) {
      this.sendActivityHandleMessage(200);
   }
}
