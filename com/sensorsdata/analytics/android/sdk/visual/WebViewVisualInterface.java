package com.sensorsdata.analytics.android.sdk.visual;

import android.text.TextUtils;
import android.view.View;
import android.webkit.JavascriptInterface;
import com.sensorsdata.analytics.android.sdk.SALog;
import com.sensorsdata.analytics.android.sdk.util.ReflectUtil;
import java.lang.ref.WeakReference;

public class WebViewVisualInterface {
   private static final String TAG = "SA.Visual.WebViewVisualInterface";
   private WeakReference<View> mWebView;

   public WebViewVisualInterface(View var1) {
      this.mWebView = new WeakReference(var1);
   }

   @JavascriptInterface
   public void sensorsdata_hover_web_nodes(String var1) {
      try {
         StringBuilder var2 = new StringBuilder();
         var2.append("sensorsdata_hover_web_nodes msg: ");
         var2.append(var1);
         SALog.i("SA.Visual.WebViewVisualInterface", var2.toString());
         WebNodesManager.getInstance().handlerMessage(var1);
      } catch (Exception var3) {
         SALog.printStackTrace(var3);
      }

   }

   @JavascriptInterface
   public void sensorsdata_visualized_alert_info(String var1) {
      try {
         StringBuilder var2 = new StringBuilder();
         var2.append("sensorsdata_visualized_alert_info msg: ");
         var2.append(var1);
         SALog.i("SA.Visual.WebViewVisualInterface", var2.toString());
         if (this.mWebView.get() != null) {
            View var5 = (View)this.mWebView.get();
            Runnable var3 = new Runnable(this, var1) {
               final WebViewVisualInterface this$0;
               final String val$msg;

               {
                  this.this$0 = var1;
                  this.val$msg = var2;
               }

               public void run() {
                  String var1 = (String)ReflectUtil.callMethod(this.this$0.mWebView.get(), "getUrl");
                  if (!TextUtils.isEmpty(var1)) {
                     StringBuilder var2 = new StringBuilder();
                     var2.append("sensorsdata_visualized_alert_info url: ");
                     var2.append(var1);
                     SALog.i("SA.Visual.WebViewVisualInterface", var2.toString());
                     WebNodesManager.getInstance().handlerFailure(var1, this.val$msg);
                  }

               }
            };
            var5.post(var3);
         }
      } catch (Exception var4) {
         SALog.printStackTrace(var4);
      }

   }

   @JavascriptInterface
   public boolean sensorsdata_visualized_mode() {
      boolean var1;
      if (!VisualizedAutoTrackService.getInstance().isServiceRunning() && !HeatMapService.getInstance().isServiceRunning()) {
         var1 = false;
      } else {
         var1 = true;
      }

      return var1;
   }
}
