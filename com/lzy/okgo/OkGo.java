package com.lzy.okgo;

import android.app.Application;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import com.lzy.okgo.cache.CacheMode;
import com.lzy.okgo.cookie.CookieJarImpl;
import com.lzy.okgo.https.HttpsUtils;
import com.lzy.okgo.interceptor.HttpLoggingInterceptor;
import com.lzy.okgo.model.HttpHeaders;
import com.lzy.okgo.model.HttpParams;
import com.lzy.okgo.request.DeleteRequest;
import com.lzy.okgo.request.GetRequest;
import com.lzy.okgo.request.HeadRequest;
import com.lzy.okgo.request.OptionsRequest;
import com.lzy.okgo.request.PatchRequest;
import com.lzy.okgo.request.PostRequest;
import com.lzy.okgo.request.PutRequest;
import com.lzy.okgo.request.TraceRequest;
import com.lzy.okgo.utils.HttpUtils;
import java.util.Iterator;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import okhttp3.Call;
import okhttp3.OkHttpClient;

public class OkGo {
   public static final long DEFAULT_MILLISECONDS = 60000L;
   public static long REFRESH_TIME;
   private Application context;
   private CacheMode mCacheMode;
   private long mCacheTime;
   private HttpHeaders mCommonHeaders;
   private HttpParams mCommonParams;
   private Handler mDelivery;
   private int mRetryCount;
   private OkHttpClient okHttpClient;

   private OkGo() {
      this.mDelivery = new Handler(Looper.getMainLooper());
      this.mRetryCount = 3;
      this.mCacheTime = -1L;
      this.mCacheMode = CacheMode.NO_CACHE;
      OkHttpClient.Builder var1 = new OkHttpClient.Builder();
      HttpLoggingInterceptor var2 = new HttpLoggingInterceptor("OkGo");
      var2.setPrintLevel(HttpLoggingInterceptor.Level.BODY);
      var2.setColorLevel(Level.INFO);
      var1.addInterceptor(var2);
      var1.readTimeout(60000L, TimeUnit.MILLISECONDS);
      var1.writeTimeout(60000L, TimeUnit.MILLISECONDS);
      var1.connectTimeout(60000L, TimeUnit.MILLISECONDS);
      HttpsUtils.SSLParams var3 = HttpsUtils.getSslSocketFactory();
      var1.sslSocketFactory(var3.sSLSocketFactory, var3.trustManager);
      var1.hostnameVerifier(HttpsUtils.UnSafeHostnameVerifier);
      this.okHttpClient = var1.build();
   }

   // $FF: synthetic method
   OkGo(Object var1) {
      this();
   }

   public static void cancelAll(OkHttpClient var0) {
      if (var0 != null) {
         Iterator var1 = var0.dispatcher().queuedCalls().iterator();

         while(var1.hasNext()) {
            ((Call)var1.next()).cancel();
         }

         Iterator var2 = var0.dispatcher().runningCalls().iterator();

         while(var2.hasNext()) {
            ((Call)var2.next()).cancel();
         }

      }
   }

   public static void cancelTag(OkHttpClient var0, Object var1) {
      if (var0 != null && var1 != null) {
         Iterator var2 = var0.dispatcher().queuedCalls().iterator();

         while(var2.hasNext()) {
            Call var3 = (Call)var2.next();
            if (var1.equals(var3.request().tag())) {
               var3.cancel();
            }
         }

         Iterator var4 = var0.dispatcher().runningCalls().iterator();

         while(var4.hasNext()) {
            Call var5 = (Call)var4.next();
            if (var1.equals(var5.request().tag())) {
               var5.cancel();
            }
         }
      }

   }

   public static <T> DeleteRequest<T> delete(String var0) {
      return new DeleteRequest(var0);
   }

   public static <T> GetRequest<T> get(String var0) {
      return new GetRequest(var0);
   }

   public static OkGo getInstance() {
      return OkGo.OkGoHolder.holder;
   }

   public static <T> HeadRequest<T> head(String var0) {
      return new HeadRequest(var0);
   }

   public static <T> OptionsRequest<T> options(String var0) {
      return new OptionsRequest(var0);
   }

   public static <T> PatchRequest<T> patch(String var0) {
      return new PatchRequest(var0);
   }

   public static <T> PostRequest<T> post(String var0) {
      return new PostRequest(var0);
   }

   public static <T> PutRequest<T> put(String var0) {
      return new PutRequest(var0);
   }

   public static <T> TraceRequest<T> trace(String var0) {
      return new TraceRequest(var0);
   }

   public OkGo addCommonHeaders(HttpHeaders var1) {
      if (this.mCommonHeaders == null) {
         this.mCommonHeaders = new HttpHeaders();
      }

      this.mCommonHeaders.put(var1);
      return this;
   }

   public OkGo addCommonParams(HttpParams var1) {
      if (this.mCommonParams == null) {
         this.mCommonParams = new HttpParams();
      }

      this.mCommonParams.put(var1);
      return this;
   }

   public void cancelAll() {
      Iterator var1 = this.getOkHttpClient().dispatcher().queuedCalls().iterator();

      while(var1.hasNext()) {
         ((Call)var1.next()).cancel();
      }

      var1 = this.getOkHttpClient().dispatcher().runningCalls().iterator();

      while(var1.hasNext()) {
         ((Call)var1.next()).cancel();
      }

   }

   public void cancelTag(Object var1) {
      if (var1 != null) {
         Iterator var3 = this.getOkHttpClient().dispatcher().queuedCalls().iterator();

         Call var2;
         while(var3.hasNext()) {
            var2 = (Call)var3.next();
            if (var1.equals(var2.request().tag())) {
               var2.cancel();
            }
         }

         var3 = this.getOkHttpClient().dispatcher().runningCalls().iterator();

         while(var3.hasNext()) {
            var2 = (Call)var3.next();
            if (var1.equals(var2.request().tag())) {
               var2.cancel();
            }
         }

      }
   }

   public CacheMode getCacheMode() {
      return this.mCacheMode;
   }

   public long getCacheTime() {
      return this.mCacheTime;
   }

   public HttpHeaders getCommonHeaders() {
      return this.mCommonHeaders;
   }

   public HttpParams getCommonParams() {
      return this.mCommonParams;
   }

   public Context getContext() {
      HttpUtils.checkNotNull(this.context, "please call OkGo.getInstance().init() first in application!");
      return this.context;
   }

   public CookieJarImpl getCookieJar() {
      return (CookieJarImpl)this.okHttpClient.cookieJar();
   }

   public Handler getDelivery() {
      return this.mDelivery;
   }

   public OkHttpClient getOkHttpClient() {
      HttpUtils.checkNotNull(this.okHttpClient, "please call OkGo.getInstance().setOkHttpClient() first in application!");
      return this.okHttpClient;
   }

   public int getRetryCount() {
      return this.mRetryCount;
   }

   public OkGo init(Application var1) {
      this.context = var1;
      return this;
   }

   public OkGo setCacheMode(CacheMode var1) {
      this.mCacheMode = var1;
      return this;
   }

   public OkGo setCacheTime(long var1) {
      long var3 = var1;
      if (var1 <= -1L) {
         var3 = -1L;
      }

      this.mCacheTime = var3;
      return this;
   }

   public OkGo setOkHttpClient(OkHttpClient var1) {
      HttpUtils.checkNotNull(var1, "okHttpClient == null");
      this.okHttpClient = var1;
      return this;
   }

   public OkGo setRetryCount(int var1) {
      if (var1 >= 0) {
         this.mRetryCount = var1;
         return this;
      } else {
         throw new IllegalArgumentException("retryCount must > 0");
      }
   }

   private static class OkGoHolder {
      private static OkGo holder = new OkGo();
   }
}
