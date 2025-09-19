package ren.yale.android.cachewebviewlib;

import android.text.TextUtils;
import java.io.IOException;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;

class HttpCacheInterceptor implements Interceptor {
   public Response intercept(Interceptor.Chain var1) throws IOException {
      Request var3 = var1.request();
      String var2 = var3.header("WebResourceInterceptor-Key-Cache");
      Response var5 = var1.proceed(var3);
      if (!TextUtils.isEmpty(var2)) {
         StringBuilder var4 = new StringBuilder();
         var4.append(CacheType.NORMAL.ordinal());
         var4.append("");
         if (var2.equals(var4.toString())) {
            return var5;
         }
      }

      return var5.newBuilder().removeHeader("pragma").removeHeader("Cache-Control").header("Cache-Control", "max-age=3153600000").build();
   }
}
