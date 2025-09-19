package com.sensorsdata.analytics.android.sdk.network;

import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.sensorsdata.analytics.android.sdk.SALog;
import org.json.JSONException;
import org.json.JSONObject;

public abstract class HttpCallback<T> {
   static Handler sMainHandler = new Handler(Looper.getMainLooper());

   public abstract void onAfter();

   void onError(RealResponse var1) {
      String var2;
      if (!TextUtils.isEmpty(var1.result)) {
         var2 = var1.result;
      } else if (!TextUtils.isEmpty(var1.errorMsg)) {
         var2 = var1.errorMsg;
      } else if (var1.exception != null) {
         var2 = var1.exception.toString();
      } else {
         var2 = "unknown error";
      }

      sMainHandler.post(new Runnable(this, var1, var2) {
         final HttpCallback this$0;
         final String val$errorMessage;
         final RealResponse val$response;

         {
            this.this$0 = var1;
            this.val$response = var2;
            this.val$errorMessage = var3;
         }

         public void run() {
            this.this$0.onFailure(this.val$response.code, this.val$errorMessage);
            this.this$0.onAfter();
         }
      });
   }

   public abstract void onFailure(int var1, String var2);

   public abstract T onParseResponse(String var1);

   public abstract void onResponse(T var1);

   void onSuccess(RealResponse var1) {
      Object var2 = this.onParseResponse(var1.result);
      sMainHandler.post(new Runnable(this, var2) {
         final HttpCallback this$0;
         final Object val$obj;

         {
            this.this$0 = var1;
            this.val$obj = var2;
         }

         public void run() {
            this.this$0.onResponse(this.val$obj);
            this.this$0.onAfter();
         }
      });
   }

   public abstract static class JsonCallback extends HttpCallback<JSONObject> {
      public void onAfter() {
      }

      public JSONObject onParseResponse(String var1) {
         try {
            if (!TextUtils.isEmpty(var1)) {
               JSONObject var3 = new JSONObject(var1);
               return var3;
            }
         } catch (JSONException var2) {
            SALog.printStackTrace(var2);
         }

         return null;
      }
   }

   public abstract static class StringCallback extends HttpCallback<String> {
      public String onParseResponse(String var1) {
         return var1;
      }
   }
}
