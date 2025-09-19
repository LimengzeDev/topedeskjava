package com.sensorsdata.analytics.android.sdk;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.webkit.JavascriptInterface;
import com.sensorsdata.analytics.android.sdk.util.ReflectUtil;
import java.lang.ref.WeakReference;
import org.json.JSONException;
import org.json.JSONObject;

class AppWebViewInterface {
   private static final String TAG = "SA.AppWebViewInterface";
   private boolean enableVerify;
   private Context mContext;
   private WeakReference<View> mWebView;
   private JSONObject properties;

   AppWebViewInterface(Context var1, JSONObject var2, boolean var3) {
      this(var1, var2, var3, (View)null);
   }

   AppWebViewInterface(Context var1, JSONObject var2, boolean var3, View var4) {
      this.mContext = var1;
      this.properties = var2;
      this.enableVerify = var3;
      if (var4 != null) {
         this.mWebView = new WeakReference(var4);
      }

   }

   @JavascriptInterface
   public boolean sensorsdata_abtest_module() {
      boolean var1 = false;

      Object var2;
      try {
         var2 = ReflectUtil.callStaticMethod(ReflectUtil.getCurrentClass(new String[]{"com.sensorsdata.abtest.SensorsABTest"}), "shareInstance");
      } catch (Exception var3) {
         SALog.printStackTrace(var3);
         return false;
      }

      if (var2 != null) {
         var1 = true;
      }

      return var1;
   }

   @JavascriptInterface
   public String sensorsdata_call_app() {
      JSONException var10000;
      label43: {
         boolean var10001;
         try {
            if (this.properties == null) {
               JSONObject var2 = new JSONObject();
               this.properties = var2;
            }
         } catch (JSONException var7) {
            var10000 = var7;
            var10001 = false;
            break label43;
         }

         boolean var1;
         String var8;
         try {
            this.properties.put("type", "Android");
            var8 = SensorsDataAPI.sharedInstance(this.mContext).getLoginId();
            var1 = TextUtils.isEmpty(var8);
         } catch (JSONException var6) {
            var10000 = var6;
            var10001 = false;
            break label43;
         }

         if (!var1) {
            try {
               this.properties.put("distinct_id", var8);
               this.properties.put("is_login", true);
            } catch (JSONException var5) {
               var10000 = var5;
               var10001 = false;
               break label43;
            }
         } else {
            try {
               this.properties.put("distinct_id", SensorsDataAPI.sharedInstance(this.mContext).getAnonymousId());
               this.properties.put("is_login", false);
            } catch (JSONException var4) {
               var10000 = var4;
               var10001 = false;
               break label43;
            }
         }

         try {
            var8 = this.properties.toString();
            return var8;
         } catch (JSONException var3) {
            var10000 = var3;
            var10001 = false;
         }
      }

      JSONException var9 = var10000;
      SALog.i("SA.AppWebViewInterface", var9.getMessage());
      return null;
   }

   @JavascriptInterface
   public String sensorsdata_get_server_url() {
      SensorsDataAPI.sharedInstance();
      String var1;
      if (SensorsDataAPI.getConfigOptions().isAutoTrackWebView) {
         var1 = SensorsDataAPI.sharedInstance().getServerUrl();
      } else {
         var1 = "";
      }

      return var1;
   }

   @JavascriptInterface
   public void sensorsdata_js_call_app(String var1) {
      try {
         if (this.mWebView != null) {
            SensorsDataAPI.sharedInstance().handleJsMessage(this.mWebView, var1);
         }
      } catch (Exception var2) {
         SALog.printStackTrace(var2);
      }

   }

   @JavascriptInterface
   public void sensorsdata_track(String var1) {
      try {
         SensorsDataAPI.sharedInstance(this.mContext).trackEventFromH5(var1, this.enableVerify);
      } catch (Exception var2) {
         SALog.printStackTrace(var2);
      }

   }

   @JavascriptInterface
   public boolean sensorsdata_verify(String var1) {
      try {
         if (!this.enableVerify) {
            this.sensorsdata_track(var1);
            return true;
         } else {
            boolean var2 = SensorsDataAPI.sharedInstance(this.mContext)._trackEventFromH5(var1);
            return var2;
         }
      } catch (Exception var3) {
         SALog.printStackTrace(var3);
         return false;
      }
   }

   @JavascriptInterface
   public boolean sensorsdata_visual_verify(String var1) {
      try {
         if (!this.enableVerify) {
            return true;
         }

         if (TextUtils.isEmpty(var1)) {
            return false;
         }

         JSONObject var3 = new JSONObject(var1);
         String var6 = var3.optString("server_url");
         if (!TextUtils.isEmpty(var6)) {
            ServerUrl var5 = new ServerUrl(var6);
            ServerUrl var7 = new ServerUrl(SensorsDataAPI.sharedInstance().getServerUrl());
            boolean var2 = var5.check(var7);
            return var2;
         }
      } catch (Exception var4) {
         SALog.printStackTrace(var4);
      }

      return false;
   }
}
