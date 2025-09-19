package com.sensorsdata.analytics.android.sdk.visual.view;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import com.sensorsdata.analytics.android.sdk.SALog;
import com.sensorsdata.analytics.android.sdk.SensorsDataAPI;
import com.sensorsdata.analytics.android.sdk.network.HttpCallback;
import com.sensorsdata.analytics.android.sdk.network.HttpMethod;
import com.sensorsdata.analytics.android.sdk.network.RequestHelper;
import com.sensorsdata.analytics.android.sdk.util.SensorsDataUtils;
import java.util.HashMap;
import org.json.JSONObject;

public class PairingCodeRequestHelper {
   private static final String TAG = "SA.ParingCodeHttpRequest";
   private static final String URL_VERIFY_SUFFIX = "api/sdk/heat_maps/scanning/pairing_code";

   public void verifyPairingCodeRequest(Context var1, String var2, IApiCallback var3) {
      try {
         if (TextUtils.isEmpty(SensorsDataAPI.sharedInstance().getServerUrl())) {
            SALog.i("SA.ParingCodeHttpRequest", "verifyParingCodeRequest | server url is null and return");
            return;
         }

         Uri var6 = Uri.parse(SensorsDataAPI.sharedInstance().getServerUrl());
         Uri.Builder var4 = new Uri.Builder();
         var4.scheme(var6.getScheme()).encodedAuthority(var6.getAuthority());
         HashMap var5 = new HashMap();
         var5.put("pairing_code", var2);
         HashMap var8 = new HashMap();
         var8.put("sensorsdata-project", var6.getQueryParameter("project"));
         RequestHelper.Builder var11 = new RequestHelper.Builder(HttpMethod.GET, var4.appendEncodedPath("api/sdk/heat_maps/scanning/pairing_code").toString());
         RequestHelper.Builder var10 = var11.params(var5).header(var8);
         HttpCallback.JsonCallback var9 = new HttpCallback.JsonCallback(this, var3, var1) {
            final PairingCodeRequestHelper this$0;
            final IApiCallback val$callback;
            final Context val$context;

            {
               this.this$0 = var1;
               this.val$callback = var2;
               this.val$context = var3;
            }

            public void onAfter() {
            }

            public void onFailure(int var1, String var2) {
               IApiCallback var3 = this.val$callback;
               if (var3 != null) {
                  var3.onFailure(var2);
               }

            }

            public void onResponse(JSONObject var1) {
               if (var1 != null) {
                  StringBuilder var2 = new StringBuilder();
                  var2.append("verifyParingCodeRequest onResponse | response: ");
                  var2.append(var1.toString());
                  SALog.i("SA.ParingCodeHttpRequest", var2.toString());
                  if (var1.optBoolean("is_success")) {
                     String var5 = var1.optString("url");
                     StringBuilder var3 = new StringBuilder();
                     var3.append("verifyParingCodeRequest onResponse | url: ");
                     var3.append(var5);
                     SALog.i("SA.ParingCodeHttpRequest", var3.toString());
                     if (!TextUtils.isEmpty(var5)) {
                        SensorsDataUtils.handleSchemeUrl((Activity)this.val$context, (new Intent()).setData(Uri.parse(var5)));
                     }

                     IApiCallback var4 = this.val$callback;
                     if (var4 != null) {
                        var4.onSuccess();
                     }
                  } else {
                     IApiCallback var6 = this.val$callback;
                     if (var6 != null) {
                        var6.onFailure(var1.optString("error_msg"));
                     }
                  }

               }
            }
         };
         var10.callback(var9).execute();
      } catch (Exception var7) {
         SALog.printStackTrace(var7);
      }

   }

   public interface IApiCallback {
      void onFailure(String var1);

      void onSuccess();
   }
}
