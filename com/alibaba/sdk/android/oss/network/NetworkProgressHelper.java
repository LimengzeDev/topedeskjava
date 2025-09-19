package com.alibaba.sdk.android.oss.network;

import java.io.IOException;
import java.io.InputStream;
import okhttp3.Interceptor;
import okhttp3.OkHttpClient;
import okhttp3.Response;

public class NetworkProgressHelper {
   public static ProgressTouchableRequestBody addProgressRequestBody(InputStream var0, long var1, String var3, ExecutionContext var4) {
      return new ProgressTouchableRequestBody(var0, var1, var3, var4);
   }

   public static OkHttpClient addProgressResponseListener(OkHttpClient var0, ExecutionContext var1) {
      return var0.newBuilder().addNetworkInterceptor(new Interceptor(var1) {
         final ExecutionContext val$context;

         {
            this.val$context = var1;
         }

         public Response intercept(Interceptor.Chain var1) throws IOException {
            Response var2 = var1.proceed(var1.request());
            return var2.newBuilder().body(new ProgressTouchableResponseBody(var2.body(), this.val$context)).build();
         }
      }).build();
   }
}
