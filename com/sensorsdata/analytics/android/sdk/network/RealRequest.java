package com.sensorsdata.analytics.android.sdk.network;

import com.sensorsdata.analytics.android.sdk.SAConfigOptions;
import com.sensorsdata.analytics.android.sdk.SALog;
import com.sensorsdata.analytics.android.sdk.SensorsDataAPI;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Iterator;
import java.util.Map;
import javax.net.ssl.HttpsURLConnection;

class RealRequest {
   private static final int CONNECT_TIMEOUT = 30000;
   private static final int READ_TIMEOUT = 30000;
   private static final String TAG = "SA.HttpRequest";
   private static String sRequestURL;

   private RealResponse getExceptionResponse(Exception var1) {
      RealResponse var2 = new RealResponse();
      var2.exception = var1;
      var2.errorMsg = var1.getMessage();
      SALog.i("SA.HttpRequest", var2.toString());
      return var2;
   }

   private HttpURLConnection getHttpURLConnection(String var1, String var2) throws IOException {
      HttpURLConnection var3 = (HttpURLConnection)(new URL(var1)).openConnection();
      var3.setRequestMethod(var2);
      var3.setUseCaches(false);
      var3.setConnectTimeout(30000);
      var3.setReadTimeout(30000);
      if (var2.equals("POST")) {
         var3.setDoOutput(true);
      }

      SAConfigOptions var4 = SensorsDataAPI.getConfigOptions();
      if (var4 != null && var4.mSSLSocketFactory != null && var3 instanceof HttpsURLConnection) {
         ((HttpsURLConnection)var3).setSSLSocketFactory(var4.mSSLSocketFactory);
      }

      return var3;
   }

   private RealResponse getRealResponse(HttpURLConnection var1) {
      RealResponse var2 = new RealResponse();

      label84: {
         try {
            var2.code = var1.getResponseCode();
            if (HttpUtils.needRedirects(var2.code)) {
               var2.location = HttpUtils.getLocation(var1, sRequestURL);
            }

            var2.contentLength = (long)var1.getContentLength();
            if (var2.code < 400) {
               var2.result = HttpUtils.getRetString(var1.getInputStream());
            } else {
               var2.errorMsg = HttpUtils.getRetString(var1.getErrorStream());
            }
            break label84;
         } catch (IOException var5) {
            var2 = this.getExceptionResponse(var5);
         } finally {
            if (var1 != null) {
               var1.disconnect();
            }

         }

         return var2;
      }

      SALog.i("SA.HttpRequest", var2.toString());
      return var2;
   }

   private void setHeader(HttpURLConnection var1, Map<String, String> var2) {
      if (var2 != null) {
         Iterator var4 = var2.keySet().iterator();

         while(var4.hasNext()) {
            String var3 = (String)var4.next();
            var1.setRequestProperty(var3, (String)var2.get(var3));
         }
      }

   }

   RealResponse getData(String var1, Map<String, String> var2) {
      Exception var10000;
      label27: {
         boolean var10001;
         HttpURLConnection var6;
         try {
            SALog.i("SA.HttpRequest", String.format("url:%s,\nmethod:GET", var1));
            sRequestURL = var1;
            var6 = this.getHttpURLConnection(var1, "GET");
         } catch (Exception var5) {
            var10000 = var5;
            var10001 = false;
            break label27;
         }

         if (var2 != null) {
            try {
               this.setHeader(var6, var2);
            } catch (Exception var4) {
               var10000 = var4;
               var10001 = false;
               break label27;
            }
         }

         try {
            var6.connect();
            RealResponse var8 = this.getRealResponse(var6);
            return var8;
         } catch (Exception var3) {
            var10000 = var3;
            var10001 = false;
         }
      }

      Exception var7 = var10000;
      return this.getExceptionResponse(var7);
   }

   RealResponse postData(String param1, String param2, String param3, Map<String, String> param4) {
      // $FF: Couldn't be decompiled
   }
}
