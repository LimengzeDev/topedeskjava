package com.sensorsdata.analytics.android.sdk.deeplink;

import android.content.Intent;
import android.text.TextUtils;
import com.sensorsdata.analytics.android.sdk.SALog;
import com.sensorsdata.analytics.android.sdk.SensorsDataAPI;
import com.sensorsdata.analytics.android.sdk.ServerUrl;
import com.sensorsdata.analytics.android.sdk.network.HttpCallback;
import com.sensorsdata.analytics.android.sdk.network.HttpMethod;
import com.sensorsdata.analytics.android.sdk.network.RequestHelper;
import com.sensorsdata.analytics.android.sdk.util.ChannelUtils;
import com.sensorsdata.analytics.android.sdk.util.JSONUtils;
import com.sensorsdata.analytics.android.sdk.util.SensorsDataUtils;
import java.util.HashMap;
import java.util.Locale;
import org.json.JSONException;
import org.json.JSONObject;

class SensorsDataDeepLink extends AbsDeepLink {
   private String errorMsg;
   private String pageParams;
   private String project;
   private String serverUrl;
   private boolean success;

   public SensorsDataDeepLink(Intent var1, String var2) {
      super(var1);
      this.serverUrl = var2;
      this.project = (new ServerUrl(var2)).getProject();
   }

   public String getRequestUrl() {
      if (!TextUtils.isEmpty(this.serverUrl)) {
         int var1 = this.serverUrl.lastIndexOf("/");
         if (var1 != -1) {
            StringBuilder var2 = new StringBuilder();
            var2.append(this.serverUrl.substring(0, var1));
            var2.append("/sdk/deeplink/param");
            return var2.toString();
         }
      }

      return "";
   }

   public void mergeDeepLinkProperty(JSONObject var1) {
      try {
         var1.put("$deeplink_url", this.getDeepLinkUrl());
      } catch (JSONException var2) {
         SALog.printStackTrace(var2);
      }

   }

   public void parseDeepLink(Intent var1) {
      if (var1 != null && var1.getData() != null) {
         String var4 = var1.getData().getLastPathSegment();
         if (!TextUtils.isEmpty(var4)) {
            long var2 = System.currentTimeMillis();
            HashMap var5 = new HashMap();
            var5.put("key", var4);
            var5.put("system_type", "ANDROID");
            var5.put("project", this.project);
            (new RequestHelper.Builder(HttpMethod.GET, this.getRequestUrl())).params(var5).callback(new HttpCallback.JsonCallback(this, var2) {
               final SensorsDataDeepLink this$0;
               final long val$requestDeepLinkStartTime;

               {
                  this.this$0 = var1;
                  this.val$requestDeepLinkStartTime = var2;
               }

               public void onAfter() {
                  long var1 = System.currentTimeMillis() - this.val$requestDeepLinkStartTime;
                  JSONObject var4 = new JSONObject();

                  try {
                     if (!TextUtils.isEmpty(this.this$0.pageParams)) {
                        var4.put("$deeplink_options", this.this$0.pageParams);
                     }

                     if (!TextUtils.isEmpty(this.this$0.errorMsg)) {
                        var4.put("$deeplink_match_fail_reason", this.this$0.errorMsg);
                     }

                     var4.put("$deeplink_url", this.this$0.getDeepLinkUrl());
                     var4.put("$event_duration", String.format(Locale.CHINA, "%.3f", (float)var1 / 1000.0F));
                  } catch (JSONException var5) {
                     SALog.printStackTrace(var5);
                  }

                  SensorsDataUtils.mergeJSONObject(ChannelUtils.getUtmProperties(), var4);
                  if (this.this$0.mCallBack != null) {
                     this.this$0.mCallBack.onFinish(DeepLinkManager.DeepLinkType.SENSORSDATA, this.this$0.pageParams, this.this$0.success, var1);
                  }

                  SensorsDataAPI.sharedInstance().track("$AppDeeplinkMatchedResult", var4);
               }

               public void onFailure(int var1, String var2) {
                  this.this$0.errorMsg = var2;
                  this.this$0.success = false;
               }

               public void onResponse(JSONObject var1) {
                  if (var1 != null) {
                     this.this$0.success = true;
                     ChannelUtils.parseParams(JSONUtils.json2Map(var1.optJSONObject("channel_params")));
                     this.this$0.pageParams = var1.optString("page_params");
                     this.this$0.errorMsg = var1.optString("errorMsg");
                     if (!TextUtils.isEmpty(this.this$0.errorMsg)) {
                        this.this$0.success = false;
                     }
                  } else {
                     this.this$0.success = false;
                  }

               }
            }).execute();
         }
      }

   }
}
