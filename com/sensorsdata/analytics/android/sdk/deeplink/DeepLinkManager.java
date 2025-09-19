package com.sensorsdata.analytics.android.sdk.deeplink;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Build.VERSION;
import android.text.TextUtils;
import com.sensorsdata.analytics.android.sdk.SALog;
import com.sensorsdata.analytics.android.sdk.SensorsDataAPI;
import com.sensorsdata.analytics.android.sdk.ServerUrl;
import com.sensorsdata.analytics.android.sdk.util.ChannelUtils;
import com.sensorsdata.analytics.android.sdk.util.SensorsDataUtils;
import java.util.List;
import java.util.Set;
import org.json.JSONException;
import org.json.JSONObject;

public class DeepLinkManager {
   public static final String IS_ANALYTICS_DEEPLINK = "is_analytics_deeplink";
   private static DeepLinkProcessor mDeepLinkProcessor;

   private static DeepLinkProcessor createDeepLink(Intent var0, String var1) {
      if (var0 == null) {
         return null;
      } else if (isSensorsDataDeepLink(var0, (new ServerUrl(var1)).getHost())) {
         return new SensorsDataDeepLink(var0, var1);
      } else {
         return isUtmDeepLink(var0) ? new ChannelDeepLink(var0) : null;
      }
   }

   private static boolean isDeepLink(Intent var0) {
      boolean var1;
      if (VERSION.SDK_INT >= 11 && var0 != null && "android.intent.action.VIEW".equals(var0.getAction())) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   private static boolean isSensorsDataDeepLink(Intent var0, String var1) {
      boolean var4 = isDeepLink(var0);
      boolean var3 = false;
      boolean var2 = var3;
      if (var4) {
         var2 = var3;
         if (!TextUtils.isEmpty(var1)) {
            if (var0.getData() == null) {
               var2 = var3;
            } else {
               Uri var6 = var0.getData();
               List var5 = var6.getPathSegments();
               var2 = var3;
               if (var5 != null) {
                  var2 = var3;
                  if (!var5.isEmpty()) {
                     var2 = var3;
                     if (((String)var5.get(0)).equals("sd")) {
                        String var7 = var6.getHost();
                        var2 = var3;
                        if (!TextUtils.isEmpty(var7)) {
                           if (!var7.equals(var1)) {
                              var2 = var3;
                              if (!var7.equals("sensorsdata")) {
                                 return var2;
                              }
                           }

                           var2 = true;
                        }
                     }
                  }
               }
            }
         }
      }

      return var2;
   }

   private static boolean isUtmDeepLink(Intent var0) {
      if (isDeepLink(var0) && var0.getData() != null) {
         Set var1 = var0.getData().getQueryParameterNames();
         if (var1 != null && var1.size() > 0) {
            return ChannelUtils.hasLinkUtmProperties(var1);
         }
      }

      return false;
   }

   public static void mergeDeepLinkProperty(JSONObject param0) {
      // $FF: Couldn't be decompiled
   }

   public static boolean parseDeepLink(Activity param0, boolean param1, SensorsDataDeepLinkCallback param2) {
      // $FF: Couldn't be decompiled
   }

   public static void resetDeepLinkProcessor() {
      mDeepLinkProcessor = null;
   }

   private static void trackDeepLinkLaunchEvent(DeepLinkProcessor var0) {
      JSONObject var1 = new JSONObject();

      try {
         var1.put("$deeplink_url", var0.getDeepLinkUrl());
      } catch (JSONException var2) {
         SALog.printStackTrace(var2);
      }

      SensorsDataUtils.mergeJSONObject(ChannelUtils.getUtmProperties(), var1);
      SensorsDataAPI.sharedInstance().track("$AppDeeplinkLaunch", var1);
   }

   public static enum DeepLinkType {
      private static final DeepLinkType[] $VALUES;
      CHANNEL,
      SENSORSDATA;

      static {
         DeepLinkType var1 = new DeepLinkType("CHANNEL", 0);
         CHANNEL = var1;
         DeepLinkType var0 = new DeepLinkType("SENSORSDATA", 1);
         SENSORSDATA = var0;
         $VALUES = new DeepLinkType[]{var1, var0};
      }
   }

   public interface OnDeepLinkParseFinishCallback {
      void onFinish(DeepLinkType var1, String var2, boolean var3, long var4);
   }
}
