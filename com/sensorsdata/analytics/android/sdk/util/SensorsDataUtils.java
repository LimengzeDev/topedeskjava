package com.sensorsdata.analytics.android.sdk.util;

import android.app.ActionBar;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.os.Build.VERSION;
import android.provider.Settings.Secure;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.view.View;
import android.webkit.WebSettings;
import com.sensorsdata.analytics.android.sdk.R;
import com.sensorsdata.analytics.android.sdk.SALog;
import com.sensorsdata.analytics.android.sdk.ScreenAutoTracker;
import com.sensorsdata.analytics.android.sdk.SensorsDataAutoTrackAppViewScreenUrl;
import java.net.NetworkInterface;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import org.json.JSONObject;

public final class SensorsDataUtils {
   private static final String SHARED_PREF_APP_VERSION = "sensorsdata.app.version";
   private static final String SHARED_PREF_DEVICE_ID_KEY = "sensorsdata.device.id";
   private static final String SHARED_PREF_EDITS_FILE = "sensorsdata";
   private static final String SHARED_PREF_USER_AGENT_KEY = "sensorsdata.user.agent";
   private static final String TAG = "SA.SensorsDataUtils";
   private static final List<String> mInvalidAndroidId = new ArrayList<String>() {
      {
         this.add("9774d56d682e549c");
         this.add("0123456789abcdef");
      }
   };
   private static final String marshmallowMacAddress = "02:00:00:00:00:00";
   private static final Map<String, String> sCarrierMap = new HashMap<String, String>() {
      {
         this.put("46000", "中国移动");
         this.put("46002", "中国移动");
         this.put("46007", "中国移动");
         this.put("46008", "中国移动");
         this.put("46001", "中国联通");
         this.put("46006", "中国联通");
         this.put("46009", "中国联通");
         this.put("46003", "中国电信");
         this.put("46005", "中国电信");
         this.put("46011", "中国电信");
         this.put("46004", "中国卫通");
         this.put("46020", "中国铁通");
      }
   };

   public static boolean checkHasPermission(Context var0, String var1) {
      Class var2;
      try {
         var2 = Class.forName("androidx.core.content.ContextCompat");
      } catch (Exception var6) {
         var2 = null;
      }

      Class var3 = var2;
      if (var2 == null) {
         try {
            var3 = Class.forName("androidx.core.content.ContextCompat");
         } catch (Exception var5) {
            var3 = var2;
         }
      }

      if (var3 == null) {
         return true;
      } else {
         try {
            if ((Integer)var3.getMethod("checkSelfPermission", Context.class, String.class).invoke((Object)null, var0, var1) != 0) {
               StringBuilder var7 = new StringBuilder();
               var7.append("You can fix this by adding the following to your AndroidManifest.xml file:\n<uses-permission android:name=\"");
               var7.append(var1);
               var7.append("\" />");
               SALog.i("SA.SensorsDataUtils", var7.toString());
               return false;
            } else {
               return true;
            }
         } catch (Exception var4) {
            SALog.i("SA.SensorsDataUtils", var4.toString());
            return true;
         }
      }
   }

   public static boolean checkVersionIsNew(Context var0, String var1) {
      try {
         SharedPreferences var4 = getSharedPreferences(var0);
         String var2 = var4.getString("sensorsdata.app.version", "");
         if (!TextUtils.isEmpty(var1) && !var1.equals(var2)) {
            var4.edit().putString("sensorsdata.app.version", var1).apply();
            return true;
         } else {
            return false;
         }
      } catch (Exception var3) {
         SALog.printStackTrace(var3);
         return true;
      }
   }

   private static Class<?> compatActivity() {
      Class var0;
      try {
         var0 = Class.forName("androidx.appcompat.app.AppCompatActivity");
      } catch (Exception var3) {
         var0 = null;
      }

      Class var1 = var0;
      if (var0 == null) {
         try {
            var1 = Class.forName("androidx.appcompat.app.AppCompatActivity");
         } catch (Exception var2) {
            var1 = var0;
         }
      }

      return var1;
   }

   public static String getActivityTitle(Activity var0) {
      if (var0 != null) {
         boolean var10001;
         String var2;
         label63: {
            try {
               if (VERSION.SDK_INT >= 11) {
                  var2 = getToolbarTitle(var0);
                  if (!TextUtils.isEmpty(var2)) {
                     break label63;
                  }
               }
            } catch (Exception var8) {
               var10001 = false;
               return null;
            }

            var2 = null;
         }

         String var1 = var2;

         try {
            if (TextUtils.isEmpty(var2)) {
               var1 = var0.getTitle().toString();
            }
         } catch (Exception var7) {
            var10001 = false;
            return null;
         }

         var2 = var1;

         PackageManager var3;
         try {
            if (!TextUtils.isEmpty(var1)) {
               return var2;
            }

            var3 = var0.getPackageManager();
         } catch (Exception var6) {
            var10001 = false;
            return null;
         }

         var2 = var1;
         if (var3 != null) {
            ActivityInfo var9;
            try {
               var9 = var3.getActivityInfo(var0.getComponentName(), 0);
            } catch (Exception var5) {
               var10001 = false;
               return null;
            }

            var2 = var1;

            try {
               if (!TextUtils.isEmpty(var9.loadLabel(var3))) {
                  var2 = var9.loadLabel(var3).toString();
               }
            } catch (Exception var4) {
               var10001 = false;
               return null;
            }
         }

         return var2;
      } else {
         return null;
      }
   }

   public static String getAndroidID(Context var0) {
      String var2;
      try {
         var2 = Secure.getString(var0.getContentResolver(), "android_id");
      } catch (Exception var1) {
         SALog.printStackTrace(var1);
         var2 = "";
      }

      return var2;
   }

   public static String getCarrier(Context param0) {
      // $FF: Couldn't be decompiled
   }

   private static String getCarrierFromJsonObject(JSONObject var0, String var1) {
      return var0 != null && !TextUtils.isEmpty(var1) ? var0.optString(var1) : null;
   }

   private static String getDeviceID(Context var0, int var1) {
      String var2 = "";

      String var9;
      Exception var10000;
      label62: {
         boolean var10001;
         try {
            if (!hasReadPhoneStatePermission(var0)) {
               return "";
            }
         } catch (Exception var8) {
            var10000 = var8;
            var10001 = false;
            break label62;
         }

         TelephonyManager var3;
         try {
            var3 = (TelephonyManager)var0.getSystemService("phone");
         } catch (Exception var7) {
            var10000 = var7;
            var10001 = false;
            break label62;
         }

         var9 = var2;
         if (var3 == null) {
            return var9;
         }

         if (var1 == -1) {
            try {
               var9 = var3.getDeviceId();
               return var9;
            } catch (Exception var4) {
               var10000 = var4;
               var10001 = false;
            }
         } else {
            label63: {
               if (var1 == -2) {
                  try {
                     if (VERSION.SDK_INT >= 26) {
                        var9 = var3.getMeid();
                        return var9;
                     }
                  } catch (Exception var6) {
                     var10000 = var6;
                     var10001 = false;
                     break label63;
                  }
               }

               var9 = var2;

               try {
                  if (VERSION.SDK_INT >= 23) {
                     var9 = var3.getDeviceId(var1);
                  }

                  return var9;
               } catch (Exception var5) {
                  var10000 = var5;
                  var10001 = false;
               }
            }
         }
      }

      Exception var10 = var10000;
      SALog.printStackTrace(var10);
      var9 = var2;
      return var9;
   }

   public static String getIMEI(Context var0) {
      String var1 = "";

      String var9;
      Exception var10000;
      label72: {
         boolean var10001;
         try {
            if (!hasReadPhoneStatePermission(var0)) {
               return "";
            }
         } catch (Exception var6) {
            var10000 = var6;
            var10001 = false;
            break label72;
         }

         TelephonyManager var2;
         try {
            var2 = (TelephonyManager)var0.getSystemService("phone");
         } catch (Exception var5) {
            var10000 = var5;
            var10001 = false;
            break label72;
         }

         var9 = var1;
         if (var2 == null) {
            return var9;
         }

         label90: {
            try {
               if (VERSION.SDK_INT <= 28) {
                  break label90;
               }

               if (var2.hasCarrierPrivileges()) {
                  var9 = var2.getImei();
                  return var9;
               }
            } catch (Exception var8) {
               var10000 = var8;
               var10001 = false;
               break label72;
            }

            try {
               SALog.d("SA.SensorsDataUtils", "Can not get IMEI info.");
            } catch (Exception var3) {
               var10000 = var3;
               var10001 = false;
               break label72;
            }

            var9 = var1;
            return var9;
         }

         try {
            if (VERSION.SDK_INT >= 26) {
               var9 = var2.getImei();
               return var9;
            }
         } catch (Exception var7) {
            var10000 = var7;
            var10001 = false;
            break label72;
         }

         try {
            var9 = var2.getDeviceId();
            return var9;
         } catch (Exception var4) {
            var10000 = var4;
            var10001 = false;
         }
      }

      Exception var10 = var10000;
      SALog.printStackTrace(var10);
      var9 = var1;
      return var9;
   }

   public static String getIMEIOld(Context var0) {
      return getDeviceID(var0, -1);
   }

   private static String getJsonFromAssets(String param0, Context param1) {
      // $FF: Couldn't be decompiled
   }

   public static String getMEID(Context var0) {
      return getDeviceID(var0, -2);
   }

   public static String getMacAddress(Context var0) {
      boolean var10001;
      try {
         if (!checkHasPermission(var0, "android.permission.ACCESS_WIFI_STATE")) {
            return "";
         }
      } catch (Exception var7) {
         var10001 = false;
         return "";
      }

      WifiManager var8;
      try {
         var8 = (WifiManager)var0.getApplicationContext().getSystemService("wifi");
      } catch (Exception var6) {
         var10001 = false;
         return "";
      }

      if (var8 == null) {
         return "";
      } else {
         WifiInfo var9;
         try {
            var9 = var8.getConnectionInfo();
         } catch (Exception var5) {
            var10001 = false;
            return "";
         }

         String var10;
         if (var9 != null) {
            boolean var1;
            try {
               var1 = "02:00:00:00:00:00".equals(var9.getMacAddress());
            } catch (Exception var4) {
               var10001 = false;
               return "";
            }

            if (var1) {
               try {
                  var10 = getMacAddressByInterface();
               } catch (Exception var2) {
                  return "02:00:00:00:00:00";
               }

               if (var10 != null) {
                  return var10;
               }

               return "02:00:00:00:00:00";
            }
         }

         if (var9 != null) {
            try {
               if (var9.getMacAddress() != null) {
                  var10 = var9.getMacAddress();
                  return var10;
               }
            } catch (Exception var3) {
               var10001 = false;
            }
         }

         return "";
      }
   }

   private static String getMacAddressByInterface() {
      boolean var10001;
      Iterator var3;
      try {
         var3 = Collections.list(NetworkInterface.getNetworkInterfaces()).iterator();
      } catch (Exception var9) {
         var10001 = false;
         return null;
      }

      byte[] var10;
      try {
         NetworkInterface var2;
         do {
            if (!var3.hasNext()) {
               return null;
            }

            var2 = (NetworkInterface)var3.next();
         } while(!"wlan0".equalsIgnoreCase(var2.getName()));

         var10 = var2.getHardwareAddress();
      } catch (Exception var8) {
         var10001 = false;
         return null;
      }

      if (var10 == null) {
         return "";
      } else {
         int var1;
         StringBuilder var12;
         try {
            var12 = new StringBuilder();
            var1 = var10.length;
         } catch (Exception var7) {
            var10001 = false;
            return null;
         }

         for(int var0 = 0; var0 < var1; ++var0) {
            try {
               var12.append(String.format("%02X:", var10[var0]));
            } catch (Exception var6) {
               var10001 = false;
               return null;
            }
         }

         try {
            if (var12.length() > 0) {
               var12.deleteCharAt(var12.length() - 1);
            }
         } catch (Exception var5) {
            var10001 = false;
            return null;
         }

         try {
            String var11 = var12.toString();
            return var11;
         } catch (Exception var4) {
            var10001 = false;
            return null;
         }
      }
   }

   public static void getScreenNameAndTitleFromActivity(JSONObject var0, Activity var1) {
      if (var1 != null && var0 != null) {
         Exception var10000;
         label83: {
            boolean var10001;
            try {
               var0.put("$screen_name", var1.getClass().getCanonicalName());
            } catch (Exception var11) {
               var10000 = var11;
               var10001 = false;
               break label83;
            }

            String var3 = null;

            try {
               if (!TextUtils.isEmpty(var1.getTitle())) {
                  var3 = var1.getTitle().toString();
               }
            } catch (Exception var10) {
               var10000 = var10;
               var10001 = false;
               break label83;
            }

            String var2 = var3;

            label84: {
               String var4;
               try {
                  if (VERSION.SDK_INT < 11) {
                     break label84;
                  }

                  var4 = getToolbarTitle(var1);
               } catch (Exception var9) {
                  var10000 = var9;
                  var10001 = false;
                  break label83;
               }

               var2 = var3;

               try {
                  if (TextUtils.isEmpty(var4)) {
                     break label84;
                  }
               } catch (Exception var8) {
                  var10000 = var8;
                  var10001 = false;
                  break label83;
               }

               var2 = var4;
            }

            var3 = var2;

            label56: {
               PackageManager var13;
               try {
                  if (!TextUtils.isEmpty(var2)) {
                     break label56;
                  }

                  var13 = var1.getPackageManager();
               } catch (Exception var7) {
                  var10000 = var7;
                  var10001 = false;
                  break label83;
               }

               var3 = var2;
               if (var13 != null) {
                  try {
                     var3 = var13.getActivityInfo(var1.getComponentName(), 0).loadLabel(var13).toString();
                  } catch (Exception var6) {
                     var10000 = var6;
                     var10001 = false;
                     break label83;
                  }
               }
            }

            try {
               if (!TextUtils.isEmpty(var3)) {
                  var0.put("$title", var3);
               }

               return;
            } catch (Exception var5) {
               var10000 = var5;
               var10001 = false;
            }
         }

         Exception var12 = var10000;
         SALog.printStackTrace(var12);
      }

   }

   public static String getScreenUrl(Object var0) {
      String var2 = null;
      if (var0 == null) {
         return null;
      } else {
         String var1;
         label41: {
            Exception var10000;
            label45: {
               boolean var10001;
               try {
                  if (var0 instanceof ScreenAutoTracker) {
                     var1 = ((ScreenAutoTracker)var0).getScreenUrl();
                     break label41;
                  }
               } catch (Exception var6) {
                  var10000 = var6;
                  var10001 = false;
                  break label45;
               }

               SensorsDataAutoTrackAppViewScreenUrl var3;
               try {
                  var3 = (SensorsDataAutoTrackAppViewScreenUrl)var0.getClass().getAnnotation(SensorsDataAutoTrackAppViewScreenUrl.class);
               } catch (Exception var5) {
                  var10000 = var5;
                  var10001 = false;
                  break label45;
               }

               var1 = var2;
               if (var3 == null) {
                  break label41;
               }

               try {
                  var1 = var3.url();
                  break label41;
               } catch (Exception var4) {
                  var10000 = var4;
                  var10001 = false;
               }
            }

            Exception var7 = var10000;
            SALog.printStackTrace(var7);
            var1 = var2;
         }

         var2 = var1;
         if (var1 == null) {
            var2 = var0.getClass().getCanonicalName();
         }

         return var2;
      }
   }

   public static SharedPreferences getSharedPreferences(Context var0) {
      return var0.getSharedPreferences("sensorsdata", 0);
   }

   public static String getSlot(Context var0, int var1) {
      return getDeviceID(var0, var1);
   }

   static String getToolbarTitle(Activity var0) {
      Exception var10000;
      label80: {
         boolean var10001;
         try {
            if ("com.tencent.connect.common.AssistActivity".equals(var0.getClass().getCanonicalName())) {
               if (!TextUtils.isEmpty(var0.getTitle())) {
                  return var0.getTitle().toString();
               }

               return null;
            }
         } catch (Exception var8) {
            var10000 = var8;
            var10001 = false;
            break label80;
         }

         ActionBar var1;
         try {
            var1 = var0.getActionBar();
         } catch (Exception var7) {
            var10000 = var7;
            var10001 = false;
            break label80;
         }

         String var10;
         if (var1 == null) {
            Class var12;
            try {
               var12 = compatActivity();
            } catch (Exception var5) {
               var10001 = false;
               return null;
            }

            if (var12 != null) {
               Object var11;
               try {
                  if (!var12.isInstance(var0)) {
                     return null;
                  }

                  var11 = var0.getClass().getMethod("getSupportActionBar").invoke(var0);
               } catch (Exception var4) {
                  var10001 = false;
                  return null;
               }

               if (var11 != null) {
                  CharSequence var13;
                  try {
                     var13 = (CharSequence)var11.getClass().getMethod("getTitle").invoke(var11);
                  } catch (Exception var3) {
                     var10001 = false;
                     return null;
                  }

                  if (var13 != null) {
                     try {
                        var10 = var13.toString();
                        return var10;
                     } catch (Exception var2) {
                        var10001 = false;
                        return null;
                     }
                  }
               }
            }

            return null;
         }

         try {
            if (!TextUtils.isEmpty(var1.getTitle())) {
               var10 = var1.getTitle().toString();
               return var10;
            }

            return null;
         } catch (Exception var6) {
            var10000 = var6;
            var10001 = false;
         }
      }

      Exception var9 = var10000;
      SALog.printStackTrace(var9);
      return null;
   }

   @Deprecated
   public static String getUserAgent(Context var0) {
      Exception var10000;
      label80: {
         String var3;
         SharedPreferences var4;
         boolean var10001;
         try {
            var4 = getSharedPreferences(var0);
            var3 = var4.getString("sensorsdata.user.agent", (String)null);
         } catch (Exception var10) {
            var10000 = var10;
            var10001 = false;
            break label80;
         }

         String var2 = var3;

         int var1;
         try {
            if (!TextUtils.isEmpty(var3)) {
               return var2;
            }

            var1 = VERSION.SDK_INT;
         } catch (Exception var9) {
            var10000 = var9;
            var10001 = false;
            break label80;
         }

         var2 = var3;
         if (var1 >= 17) {
            var2 = var3;

            try {
               if (Class.forName("android.webkit.WebSettings").getMethod("getDefaultUserAgent", Context.class) != null) {
                  var2 = WebSettings.getDefaultUserAgent(var0);
               }
            } catch (Exception var8) {
               try {
                  SALog.i("SA.SensorsDataUtils", "WebSettings NoSuchMethod: getDefaultUserAgent");
               } catch (Exception var7) {
                  var10000 = var7;
                  var10001 = false;
                  break label80;
               }

               var2 = var3;
            }
         }

         String var11 = var2;

         try {
            if (TextUtils.isEmpty(var2)) {
               var11 = System.getProperty("http.agent");
            }
         } catch (Exception var6) {
            var10000 = var6;
            var10001 = false;
            break label80;
         }

         var2 = var11;

         try {
            if (TextUtils.isEmpty(var11)) {
               return var2;
            }

            SharedPreferences.Editor var13 = var4.edit();
            var13.putString("sensorsdata.user.agent", var11);
            var13.apply();
         } catch (Exception var5) {
            var10000 = var5;
            var10001 = false;
            break label80;
         }

         var2 = var11;
         return var2;
      }

      Exception var12 = var10000;
      SALog.printStackTrace(var12);
      return null;
   }

   public static void handleSchemeUrl(Activity var0, Intent var1) {
      SASchemeHelper.handleSchemeUrl(var0, var1);
   }

   private static boolean hasReadPhoneStatePermission(Context var0) {
      if (VERSION.SDK_INT > 28) {
         if (!checkHasPermission(var0, "android.permission.READ_PRECISE_PHONE_STATE")) {
            SALog.i("SA.SensorsDataUtils", "Don't have permission android.permission.READ_PRECISE_PHONE_STATE,getDeviceID failed");
            return false;
         }
      } else if (!checkHasPermission(var0, "android.permission.READ_PHONE_STATE")) {
         SALog.i("SA.SensorsDataUtils", "Don't have permission android.permission.READ_PHONE_STATE,getDeviceID failed");
         return false;
      }

      return true;
   }

   public static boolean isDoubleClick(View var0) {
      if (var0 == null) {
         return false;
      } else {
         try {
            long var1 = System.currentTimeMillis();
            String var3 = (String)var0.getTag(R.id.sensors_analytics_tag_view_onclick_timestamp);
            if (!TextUtils.isEmpty(var3) && var1 - Long.parseLong(var3) < 500L) {
               return true;
            }

            var0.setTag(R.id.sensors_analytics_tag_view_onclick_timestamp, String.valueOf(var1));
         } catch (Exception var4) {
            SALog.printStackTrace(var4);
         }

         return false;
      }
   }

   public static boolean isValidAndroidId(String var0) {
      return TextUtils.isEmpty(var0) ? false : mInvalidAndroidId.contains(var0.toLowerCase(Locale.getDefault())) ^ true;
   }

   public static void mergeJSONObject(JSONObject param0, JSONObject param1) {
      // $FF: Couldn't be decompiled
   }

   public static JSONObject mergeSuperJSONObject(JSONObject var0, JSONObject var1) {
      JSONObject var2 = var0;
      if (var0 == null) {
         var2 = new JSONObject();
      }

      if (var1 == null) {
         return var2;
      } else {
         Exception var10000;
         label63: {
            Iterator var10;
            boolean var10001;
            try {
               var10 = var2.keys();
            } catch (Exception var7) {
               var10000 = var7;
               var10001 = false;
               break label63;
            }

            label54:
            while(true) {
               String var3;
               Iterator var4;
               try {
                  if (!var10.hasNext()) {
                     break;
                  }

                  var3 = (String)var10.next();
                  var4 = var1.keys();
               } catch (Exception var9) {
                  var10000 = var9;
                  var10001 = false;
                  break label63;
               }

               while(true) {
                  try {
                     String var5;
                     do {
                        do {
                           if (!var4.hasNext()) {
                              continue label54;
                           }

                           var5 = (String)var4.next();
                        } while(TextUtils.isEmpty(var3));
                     } while(!var3.equalsIgnoreCase(var5));

                     var4.remove();
                  } catch (Exception var8) {
                     var10000 = var8;
                     var10001 = false;
                     break label63;
                  }
               }
            }

            try {
               mergeJSONObject(var2, var1);
               return var1;
            } catch (Exception var6) {
               var10000 = var6;
               var10001 = false;
            }
         }

         Exception var11 = var10000;
         SALog.printStackTrace(var11);
         return var1;
      }
   }

   private static String operatorToCarrier(Context var0, String var1, String var2) {
      try {
         if (TextUtils.isEmpty(var1)) {
            return var2;
         }

         Map var3 = sCarrierMap;
         if (var3.containsKey(var1)) {
            return (String)var3.get(var1);
         }

         String var6 = getJsonFromAssets("sa_mcc_mnc_mini.json", var0);
         if (TextUtils.isEmpty(var6)) {
            var3.put(var1, var2);
            return var2;
         }

         JSONObject var4 = new JSONObject(var6);
         var6 = getCarrierFromJsonObject(var4, var1);
         if (!TextUtils.isEmpty(var6)) {
            var3.put(var1, var6);
            return var6;
         }
      } catch (Exception var5) {
         SALog.printStackTrace(var5);
      }

      return var2;
   }
}
