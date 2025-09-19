package com.sensorsdata.analytics.android.sdk.aop.push;

import android.content.Intent;
import android.net.Uri;
import android.os.SystemClock;
import android.text.TextUtils;
import com.sensorsdata.analytics.android.sdk.SALog;
import com.sensorsdata.analytics.android.sdk.SensorsDataAPI;
import org.json.JSONObject;

public class PushAutoTrackHelper {
   private static final String TAG = "SA.PushAutoTrackHelper";
   private static long lastPushClickTime;

   private static boolean isRepeatEvent() {
      long var0 = SystemClock.elapsedRealtime();
      StringBuilder var2 = new StringBuilder();
      var2.append("currentTime: ");
      var2.append(var0);
      var2.append(",lastPushClickTime: ");
      var2.append(lastPushClickTime);
      SALog.i("SA.PushAutoTrackHelper", var2.toString());
      if (var0 - lastPushClickTime > 2000L) {
         lastPushClickTime = var0;
         return false;
      } else {
         return true;
      }
   }

   public static void trackJPushAppOpenNotification(String var0, String var1, String var2, String var3) {
      if (!SensorsDataAPI.getConfigOptions().mEnableTrackPush) {
         SALog.i("SA.PushAutoTrackHelper", "enableTrackPush is false");
      } else {
         SALog.i("SA.PushAutoTrackHelper", String.format("trackJPushAppOpenNotification is called, title is %s, content is %s, extras is %s, appPushChannel is %s, appPushServiceName is %s", var1, var2, var0, var3, "JPush"));
         trackNotificationOpenedEvent(var0, var1, var2, "JPush", var3);
      }
   }

   public static void trackJPushOpenActivity(Intent var0) {
      if (var0 != null) {
         if (!SensorsDataAPI.getConfigOptions().mEnableTrackPush) {
            SALog.i("SA.PushAutoTrackHelper", "enableTrackPush is false");
         } else {
            Uri var1 = var0.getData();
            String var3 = null;
            String var10;
            if (var1 != null) {
               var10 = var0.getData().toString();
            } else {
               var10 = null;
            }

            String var2 = var10;
            if (TextUtils.isEmpty(var10)) {
               var2 = var10;
               if (var0.getExtras() != null) {
                  var2 = var0.getExtras().getString("JMessageExtra");
               }
            }

            StringBuilder var8 = new StringBuilder();
            var8.append("trackJPushOpenActivity is called, Intent data is ");
            var8.append(var2);
            SALog.i("SA.PushAutoTrackHelper", var8.toString());
            if (!TextUtils.isEmpty(var2)) {
               Exception var10000;
               label73: {
                  JSONObject var9;
                  boolean var10001;
                  try {
                     var9 = new JSONObject(var2);
                  } catch (Exception var6) {
                     try {
                        SALog.i("SA.PushAutoTrackHelper", "Failed to construct JSON");
                     } catch (Exception var5) {
                        var10000 = var5;
                        var10001 = false;
                        break label73;
                     }

                     var9 = var3;
                  }

                  if (var9 == null) {
                     return;
                  }

                  String var11;
                  try {
                     var10 = var9.optString("n_title");
                     var2 = var9.optString("n_content");
                     var3 = var9.optString("n_extras");
                     var11 = PushUtils.getJPushSDKName((byte)var9.optInt("rom_type"));
                     SALog.i("SA.PushAutoTrackHelper", String.format("trackJPushOpenActivity is called, title is %s, content is %s, extras is %s, appPushChannel is %s", var10, var2, var3, var11));
                     if (TextUtils.isEmpty(var10) || TextUtils.isEmpty(var2) || TextUtils.isEmpty(var11)) {
                        return;
                     }
                  } catch (Exception var7) {
                     var10000 = var7;
                     var10001 = false;
                     break label73;
                  }

                  try {
                     trackNotificationOpenedEvent(var3, var10, var2, "JPush", var11);
                     return;
                  } catch (Exception var4) {
                     var10000 = var4;
                     var10001 = false;
                  }
               }

               Exception var12 = var10000;
               SALog.printStackTrace(var12);
            }
         }
      }
   }

   public static void trackMeizuAppOpenNotification(String var0, String var1, String var2, String var3) {
      if (!SensorsDataAPI.getConfigOptions().mEnableTrackPush) {
         SALog.i("SA.PushAutoTrackHelper", "enableTrackPush is false");
      } else {
         SALog.i("SA.PushAutoTrackHelper", String.format("trackMeizuAppOpenNotification is called, title is %s, content is %s, extras is %s, appPushChannel is %s, appPushServiceName is %s", var1, var2, var0, "Meizu", var3));
         JSONObject var6 = null;

         Exception var10000;
         Exception var16;
         label86: {
            String var7;
            boolean var10001;
            String var17;
            label85: {
               label93: {
                  String var5;
                  label94: {
                     label82: {
                        JSONObject var4;
                        try {
                           var4 = new JSONObject(var0);
                        } catch (Exception var15) {
                           var5 = var0;

                           try {
                              SALog.i("SA.PushAutoTrackHelper", "Failed to construct JSON");
                              break label82;
                           } catch (Exception var14) {
                              var10000 = var14;
                              var10001 = false;
                              break label94;
                           }
                        }

                        var6 = var4;
                     }

                     var17 = var0;
                     var7 = var3;
                     if (var6 == null) {
                        break label85;
                     }

                     var5 = var0;
                     var17 = var0;
                     var7 = var3;

                     try {
                        if (!var6.has("JMessageExtra")) {
                           break label85;
                        }
                     } catch (Exception var13) {
                        var10000 = var13;
                        var10001 = false;
                        break label94;
                     }

                     var5 = var0;

                     try {
                        var6 = var6.optJSONObject("JMessageExtra");
                     } catch (Exception var12) {
                        var10000 = var12;
                        var10001 = false;
                        break label94;
                     }

                     var17 = var0;
                     if (var6 == null) {
                        break label93;
                     }

                     var5 = var0;

                     try {
                        var6 = var6.optJSONObject("m_content");
                     } catch (Exception var11) {
                        var10000 = var11;
                        var10001 = false;
                        break label94;
                     }

                     var17 = var0;
                     if (var6 == null) {
                        break label93;
                     }

                     var5 = var0;

                     try {
                        var17 = var6.optString("n_extras");
                        break label93;
                     } catch (Exception var10) {
                        var10000 = var10;
                        var10001 = false;
                     }
                  }

                  var16 = var10000;

                  try {
                     SALog.printStackTrace(var16);
                  } catch (Exception var9) {
                     var10000 = var9;
                     var10001 = false;
                     break label86;
                  }

                  var7 = var3;
                  var17 = var5;
                  break label85;
               }

               var7 = "JPush";
            }

            try {
               trackNotificationOpenedEvent(var17, var1, var2, var7, "Meizu");
               return;
            } catch (Exception var8) {
               var10000 = var8;
               var10001 = false;
            }
         }

         var16 = var10000;
         SALog.printStackTrace(var16);
      }
   }

   private static void trackNotificationOpenedEvent(String var0, String var1, String var2, String var3, String var4) {
      Exception var10000;
      Exception var18;
      label77: {
         boolean var5;
         boolean var10001;
         try {
            var5 = isRepeatEvent();
         } catch (Exception var15) {
            var10000 = var15;
            var10001 = false;
            break label77;
         }

         if (var5) {
            try {
               SALog.i("SA.PushAutoTrackHelper", String.format("$AppPushClick Repeat trigger, title is %s, content is %s, extras is %s, appPushChannel is %s, appPushServiceName is %s", var1, var2, var0, var4, var3));
               return;
            } catch (Exception var7) {
               var10000 = var7;
               var10001 = false;
            }
         } else {
            label80: {
               JSONObject var6;
               try {
                  var6 = new JSONObject();
                  var6.put("$app_push_msg_title", var1);
                  var6.put("$app_push_msg_content", var2);
                  var6.put("$app_push_service_name", var3);
                  var6.put("$app_push_channel", var4);
               } catch (Exception var14) {
                  var10000 = var14;
                  var10001 = false;
                  break label80;
               }

               label81: {
                  label82: {
                     try {
                        var5 = TextUtils.isEmpty(var0);
                     } catch (Exception var13) {
                        var10000 = var13;
                        var10001 = false;
                        break label82;
                     }

                     JSONObject var16;
                     label64: {
                        if (!var5) {
                           try {
                              JSONObject var19 = new JSONObject(var0);
                              var3 = var19.optString("sf_data");
                              if (!TextUtils.isEmpty(var3)) {
                                 StringBuilder var17 = new StringBuilder();
                                 var17.append("sfData is ");
                                 var17.append(var3);
                                 SALog.i("SA.PushAutoTrackHelper", var17.toString());
                                 var16 = new JSONObject(var3);
                                 break label64;
                              }
                           } catch (Exception var12) {
                              try {
                                 SALog.i("SA.PushAutoTrackHelper", "Failed to construct JSON");
                              } catch (Exception var11) {
                                 var10000 = var11;
                                 var10001 = false;
                                 break label82;
                              }
                           }
                        }

                        var16 = null;
                     }

                     if (var16 == null) {
                        break label81;
                     }

                     try {
                        var6.put("$sf_msg_title", var1);
                        var6.put("$sf_msg_content", var2);
                        var6.put("$sf_msg_id", var16.optString("sf_msg_id", (String)null));
                        var6.put("$sf_plan_id", var16.optString("sf_plan_id", (String)null));
                        var6.put("$sf_audience_id", var16.optString("sf_audience_id", (String)null));
                        var6.put("$sf_link_url", var16.optString("sf_link_url", (String)null));
                        var6.put("$sf_plan_strategy_id", var16.optString("sf_plan_strategy_id", (String)null));
                        var6.put("$sf_plan_type", var16.optString("sf_plan_type", (String)null));
                        var6.put("$sf_strategy_unit_id", var16.optString("sf_strategy_unit_id", (String)null));
                        var6.put("$sf_enter_plan_time", var16.optString("sf_enter_plan_time", (String)null));
                        var6.put("$sf_channel_id", var16.optString("sf_channel_id", (String)null));
                        var6.put("$sf_channel_category", var16.optString("sf_channel_category", (String)null));
                        var6.put("$sf_channel_service_name", var16.optString("sf_channel_service_name", (String)null));
                        break label81;
                     } catch (Exception var10) {
                        var10000 = var10;
                        var10001 = false;
                     }
                  }

                  var18 = var10000;

                  try {
                     SALog.printStackTrace(var18);
                  } catch (Exception var9) {
                     var10000 = var9;
                     var10001 = false;
                     break label80;
                  }
               }

               try {
                  SensorsDataAPI.sharedInstance().track("$AppPushClick", var6);
                  return;
               } catch (Exception var8) {
                  var10000 = var8;
                  var10001 = false;
               }
            }
         }
      }

      var18 = var10000;
      SALog.printStackTrace(var18);
   }
}
