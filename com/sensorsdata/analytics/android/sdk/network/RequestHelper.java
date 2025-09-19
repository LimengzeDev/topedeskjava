package com.sensorsdata.analytics.android.sdk.network;

import android.text.TextUtils;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.Iterator;
import java.util.Map;

public class RequestHelper {
   private boolean isRedirected;

   private RequestHelper(HttpMethod var1, String var2, Map<String, String> var3, Map<String, String> var4, int var5, HttpCallback var6) {
      this.isRedirected = false;
      int var7 = null.$SwitchMap$com$sensorsdata$analytics$android$sdk$network$HttpMethod[var1.ordinal()];
      if (var7 != 1) {
         if (var7 == 2) {
            this.urlHttpPost(var2, var3, "", var4, var5, var6);
         }
      } else {
         this.urlHttpGet(var2, var3, var4, var5, var6);
      }

   }

   // $FF: synthetic method
   RequestHelper(HttpMethod var1, String var2, Map var3, Map var4, int var5, HttpCallback var6, Object var7) {
      this(var1, var2, var3, var4, var5, var6);
   }

   private RequestHelper(String var1, String var2, Map<String, String> var3, int var4, HttpCallback var5) {
      this.isRedirected = false;
      this.urlHttpPost(var1, (Map)null, var2, var3, var4, var5);
   }

   // $FF: synthetic method
   RequestHelper(String var1, String var2, Map var3, int var4, HttpCallback var5, Object var6) {
      this(var1, var2, var3, var4, var5);
   }

   private String getPostBody(Map<String, String> var1, String var2) {
      if (var1 != null) {
         return this.getPostBodyFormParamsMap(var1);
      } else {
         return !TextUtils.isEmpty(var2) ? var2 : null;
      }
   }

   private String getPostBodyFormParamsMap(Map<String, String> var1) {
      if (var1 != null) {
         StringBuilder var3 = new StringBuilder();
         boolean var2 = true;

         boolean var10001;
         Iterator var10;
         try {
            var10 = var1.entrySet().iterator();
         } catch (UnsupportedEncodingException var8) {
            var10001 = false;
            return null;
         }

         while(true) {
            Map.Entry var4;
            try {
               if (!var10.hasNext()) {
                  break;
               }

               var4 = (Map.Entry)var10.next();
            } catch (UnsupportedEncodingException var9) {
               var10001 = false;
               return null;
            }

            if (var2) {
               var2 = false;
            } else {
               try {
                  var3.append("&");
               } catch (UnsupportedEncodingException var7) {
                  var10001 = false;
                  return null;
               }
            }

            try {
               var3.append(URLEncoder.encode((String)var4.getKey(), "UTF-8"));
               var3.append("=");
               var3.append(URLEncoder.encode((String)var4.getValue(), "UTF-8"));
            } catch (UnsupportedEncodingException var6) {
               var10001 = false;
               return null;
            }
         }

         try {
            String var11 = var3.toString();
            return var11;
         } catch (UnsupportedEncodingException var5) {
            var10001 = false;
         }
      }

      return null;
   }

   private String getPostBodyType(Map<String, String> var1, String var2) {
      if (var1 != null) {
         return null;
      } else {
         return !TextUtils.isEmpty(var2) ? "application/json;charset=utf-8" : null;
      }
   }

   private String getUrl(String var1, Map<String, String> var2) {
      String var3 = var1;
      if (var1 != null) {
         var3 = var1;
         if (var2 != null) {
            StringBuilder var6;
            if (!var1.contains("?")) {
               var6 = new StringBuilder();
               var6.append(var1);
               var6.append("?");
               var1 = var6.toString();
            } else {
               var6 = new StringBuilder();
               var6.append(var1);
               var6.append("&");
               var1 = var6.toString();
            }

            StringBuilder var4;
            for(Iterator var7 = var2.keySet().iterator(); var7.hasNext(); var1 = var4.toString()) {
               String var5 = (String)var7.next();
               var4 = new StringBuilder();
               var4.append(var1);
               var4.append(var5);
               var4.append("=");
               var4.append((String)var2.get(var5));
               var4.append("&");
            }

            var3 = var1.substring(0, var1.length() - 1);
         }
      }

      return var3;
   }

   private void urlHttpGet(String var1, Map<String, String> var2, Map<String, String> var3, int var4, HttpCallback var5) {
      HttpTaskManager.execute(new Runnable(this, var1, var2, var3, var5, var4, var4 - 1) {
         final RequestHelper this$0;
         final HttpCallback val$callBack;
         final Map val$headerMap;
         final Map val$paramsMap;
         final int val$requestCount;
         final int val$retryCount;
         final String val$url;

         {
            this.this$0 = var1;
            this.val$url = var2;
            this.val$paramsMap = var3;
            this.val$headerMap = var4;
            this.val$callBack = var5;
            this.val$retryCount = var6;
            this.val$requestCount = var7;
         }

         public void run() {
            RealResponse var2 = (new RealRequest()).getData(this.this$0.getUrl(this.val$url, this.val$paramsMap), this.val$headerMap);
            HttpCallback var3;
            if (var2.code != 200 && var2.code != 204) {
               if (!this.this$0.isRedirected && HttpUtils.needRedirects(var2.code)) {
                  this.this$0.isRedirected = true;
                  this.this$0.urlHttpGet(var2.location, this.val$paramsMap, this.val$headerMap, this.val$retryCount, this.val$callBack);
               } else {
                  int var1 = this.val$requestCount;
                  if (var1 != 0) {
                     this.this$0.urlHttpGet(this.val$url, this.val$paramsMap, this.val$headerMap, var1, this.val$callBack);
                  } else {
                     var3 = this.val$callBack;
                     if (var3 != null) {
                        var3.onError(var2);
                     }
                  }
               }
            } else {
               var3 = this.val$callBack;
               if (var3 != null) {
                  var3.onSuccess(var2);
               }
            }

         }
      });
   }

   private void urlHttpPost(String var1, Map<String, String> var2, String var3, Map<String, String> var4, int var5, HttpCallback var6) {
      HttpTaskManager.execute(new Runnable(this, var1, var2, var3, var4, var6, var5, var5 - 1) {
         final RequestHelper this$0;
         final HttpCallback val$callBack;
         final Map val$headerMap;
         final String val$jsonData;
         final Map val$paramsMap;
         final int val$requestCount;
         final int val$retryCount;
         final String val$url;

         {
            this.this$0 = var1;
            this.val$url = var2;
            this.val$paramsMap = var3;
            this.val$jsonData = var4;
            this.val$headerMap = var5;
            this.val$callBack = var6;
            this.val$retryCount = var7;
            this.val$requestCount = var8;
         }

         public void run() {
            RealResponse var2 = (new RealRequest()).postData(this.val$url, this.this$0.getPostBody(this.val$paramsMap, this.val$jsonData), this.this$0.getPostBodyType(this.val$paramsMap, this.val$jsonData), this.val$headerMap);
            HttpCallback var3;
            if (var2.code != 200 && var2.code != 204) {
               if (!this.this$0.isRedirected && HttpUtils.needRedirects(var2.code)) {
                  this.this$0.isRedirected = true;
                  this.this$0.urlHttpPost(var2.location, this.val$paramsMap, this.val$jsonData, this.val$headerMap, this.val$retryCount, this.val$callBack);
               } else {
                  int var1 = this.val$requestCount;
                  if (var1 != 0) {
                     this.this$0.urlHttpPost(this.val$url, this.val$paramsMap, this.val$jsonData, this.val$headerMap, var1, this.val$callBack);
                  } else {
                     var3 = this.val$callBack;
                     if (var3 != null) {
                        var3.onError(var2);
                     }
                  }
               }
            } else {
               var3 = this.val$callBack;
               if (var3 != null) {
                  var3.onSuccess(var2);
               }
            }

         }
      });
   }

   public static class Builder {
      private HttpCallback callBack;
      private Map<String, String> headerMap;
      private HttpMethod httpMethod;
      private String httpUrl;
      private String jsonData;
      private Map<String, String> paramsMap;
      private int retryCount = 1;

      public Builder(HttpMethod var1, String var2) {
         this.httpMethod = var1;
         this.httpUrl = var2;
      }

      public Builder callback(HttpCallback var1) {
         this.callBack = var1;
         return this;
      }

      public void execute() {
         if (this.httpMethod == HttpMethod.POST && this.paramsMap == null) {
            new RequestHelper(this.httpUrl, this.jsonData, this.headerMap, this.retryCount, this.callBack);
         } else {
            new RequestHelper(this.httpMethod, this.httpUrl, this.paramsMap, this.headerMap, this.retryCount, this.callBack);
         }

      }

      public Builder header(Map<String, String> var1) {
         this.headerMap = var1;
         return this;
      }

      public Builder jsonData(String var1) {
         this.jsonData = var1;
         return this;
      }

      public Builder params(Map<String, String> var1) {
         this.paramsMap = var1;
         return this;
      }

      public Builder retryCount(int var1) {
         this.retryCount = var1;
         return this;
      }
   }
}
