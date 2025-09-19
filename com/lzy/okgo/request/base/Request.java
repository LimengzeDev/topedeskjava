package com.lzy.okgo.request.base;

import android.text.TextUtils;
import com.lzy.okgo.OkGo;
import com.lzy.okgo.adapter.AdapterParam;
import com.lzy.okgo.adapter.CacheCall;
import com.lzy.okgo.adapter.Call;
import com.lzy.okgo.adapter.CallAdapter;
import com.lzy.okgo.cache.CacheMode;
import com.lzy.okgo.cache.policy.CachePolicy;
import com.lzy.okgo.callback.Callback;
import com.lzy.okgo.convert.Converter;
import com.lzy.okgo.model.HttpHeaders;
import com.lzy.okgo.model.HttpMethod;
import com.lzy.okgo.model.HttpParams;
import com.lzy.okgo.utils.HttpUtils;
import java.io.IOException;
import java.io.Serializable;
import java.util.List;
import java.util.Map;
import okhttp3.OkHttpClient;
import okhttp3.RequestBody;
import okhttp3.Response;

public abstract class Request<T, R extends Request> implements Serializable {
   private static final long serialVersionUID = -7174118653689916252L;
   protected String baseUrl;
   protected String cacheKey;
   protected CacheMode cacheMode;
   protected transient CachePolicy<T> cachePolicy;
   protected long cacheTime;
   protected transient Call<T> call;
   protected transient Callback<T> callback;
   protected transient OkHttpClient client;
   protected transient Converter<T> converter;
   protected HttpHeaders headers = new HttpHeaders();
   protected transient okhttp3.Request mRequest;
   protected HttpParams params = new HttpParams();
   protected int retryCount;
   protected transient Object tag;
   protected transient ProgressRequestBody.UploadInterceptor uploadInterceptor;
   protected String url;

   public Request(String var1) {
      this.url = var1;
      this.baseUrl = var1;
      OkGo var3 = OkGo.getInstance();
      String var2 = HttpHeaders.getAcceptLanguage();
      if (!TextUtils.isEmpty(var2)) {
         this.headers("Accept-Language", var2);
      }

      var2 = HttpHeaders.getUserAgent();
      if (!TextUtils.isEmpty(var2)) {
         this.headers("User-Agent", var2);
      }

      if (var3.getCommonParams() != null) {
         this.params(var3.getCommonParams());
      }

      if (var3.getCommonHeaders() != null) {
         this.headers(var3.getCommonHeaders());
      }

      this.retryCount = var3.getRetryCount();
      this.cacheMode = var3.getCacheMode();
      this.cacheTime = var3.getCacheTime();
   }

   public Call<T> adapt() {
      Call var2 = this.call;
      Object var1 = var2;
      if (var2 == null) {
         var1 = new CacheCall(this);
      }

      return (Call)var1;
   }

   public <E> E adapt(AdapterParam var1, CallAdapter<T, E> var2) {
      Call var4 = this.call;
      Object var3 = var4;
      if (var4 == null) {
         var3 = new CacheCall(this);
      }

      return var2.adapt((Call)var3, var1);
   }

   public <E> E adapt(CallAdapter<T, E> var1) {
      Call var3 = this.call;
      Object var2 = var3;
      if (var3 == null) {
         var2 = new CacheCall(this);
      }

      return var1.adapt((Call)var2, (AdapterParam)null);
   }

   public R addUrlParams(String var1, List<String> var2) {
      this.params.putUrlParams(var1, var2);
      return this;
   }

   public R cacheKey(String var1) {
      HttpUtils.checkNotNull(var1, "cacheKey == null");
      this.cacheKey = var1;
      return this;
   }

   public R cacheMode(CacheMode var1) {
      this.cacheMode = var1;
      return this;
   }

   public R cachePolicy(CachePolicy<T> var1) {
      HttpUtils.checkNotNull(var1, "cachePolicy == null");
      this.cachePolicy = var1;
      return this;
   }

   public R cacheTime(long var1) {
      long var3 = var1;
      if (var1 <= -1L) {
         var3 = -1L;
      }

      this.cacheTime = var3;
      return this;
   }

   public R call(Call<T> var1) {
      HttpUtils.checkNotNull(var1, "call == null");
      this.call = var1;
      return this;
   }

   public R client(OkHttpClient var1) {
      HttpUtils.checkNotNull(var1, "OkHttpClient == null");
      this.client = var1;
      return this;
   }

   public R converter(Converter<T> var1) {
      HttpUtils.checkNotNull(var1, "converter == null");
      this.converter = var1;
      return this;
   }

   public Response execute() throws IOException {
      return this.getRawCall().execute();
   }

   public void execute(Callback<T> var1) {
      HttpUtils.checkNotNull(var1, "callback == null");
      this.callback = var1;
      this.adapt().execute(var1);
   }

   public abstract okhttp3.Request generateRequest(RequestBody var1);

   protected abstract RequestBody generateRequestBody();

   public String getBaseUrl() {
      return this.baseUrl;
   }

   public String getCacheKey() {
      return this.cacheKey;
   }

   public CacheMode getCacheMode() {
      return this.cacheMode;
   }

   public CachePolicy<T> getCachePolicy() {
      return this.cachePolicy;
   }

   public long getCacheTime() {
      return this.cacheTime;
   }

   public Converter<T> getConverter() {
      if (this.converter == null) {
         this.converter = this.callback;
      }

      HttpUtils.checkNotNull(this.converter, "converter == null, do you forget to call Request#converter(Converter<T>) ?");
      return this.converter;
   }

   public HttpParams.FileWrapper getFileParam(String var1) {
      List var2 = (List)this.params.fileParamsMap.get(var1);
      return var2 != null && var2.size() > 0 ? (HttpParams.FileWrapper)var2.get(0) : null;
   }

   public HttpHeaders getHeaders() {
      return this.headers;
   }

   public abstract HttpMethod getMethod();

   public HttpParams getParams() {
      return this.params;
   }

   public okhttp3.Call getRawCall() {
      RequestBody var1 = this.generateRequestBody();
      if (var1 != null) {
         ProgressRequestBody var2 = new ProgressRequestBody(var1, this.callback);
         var2.setInterceptor(this.uploadInterceptor);
         this.mRequest = this.generateRequest(var2);
      } else {
         this.mRequest = this.generateRequest((RequestBody)null);
      }

      if (this.client == null) {
         this.client = OkGo.getInstance().getOkHttpClient();
      }

      return this.client.newCall(this.mRequest);
   }

   public okhttp3.Request getRequest() {
      return this.mRequest;
   }

   public int getRetryCount() {
      return this.retryCount;
   }

   public Object getTag() {
      return this.tag;
   }

   public String getUrl() {
      return this.url;
   }

   public String getUrlParam(String var1) {
      List var2 = (List)this.params.urlParamsMap.get(var1);
      return var2 != null && var2.size() > 0 ? (String)var2.get(0) : null;
   }

   public R headers(HttpHeaders var1) {
      this.headers.put(var1);
      return this;
   }

   public R headers(String var1, String var2) {
      this.headers.put(var1, var2);
      return this;
   }

   public R params(HttpParams var1) {
      this.params.put(var1);
      return this;
   }

   public R params(String var1, char var2, boolean... var3) {
      this.params.put(var1, var2, var3);
      return this;
   }

   public R params(String var1, double var2, boolean... var4) {
      this.params.put(var1, var2, var4);
      return this;
   }

   public R params(String var1, float var2, boolean... var3) {
      this.params.put(var1, var2, var3);
      return this;
   }

   public R params(String var1, int var2, boolean... var3) {
      this.params.put(var1, var2, var3);
      return this;
   }

   public R params(String var1, long var2, boolean... var4) {
      this.params.put(var1, var2, var4);
      return this;
   }

   public R params(String var1, String var2, boolean... var3) {
      this.params.put(var1, var2, var3);
      return this;
   }

   public R params(String var1, boolean var2, boolean... var3) {
      this.params.put(var1, var2, var3);
      return this;
   }

   public R params(Map<String, String> var1, boolean... var2) {
      this.params.put(var1, var2);
      return this;
   }

   public R removeAllHeaders() {
      this.headers.clear();
      return this;
   }

   public R removeAllParams() {
      this.params.clear();
      return this;
   }

   public R removeHeader(String var1) {
      this.headers.remove(var1);
      return this;
   }

   public R removeParam(String var1) {
      this.params.remove(var1);
      return this;
   }

   public R retryCount(int var1) {
      if (var1 >= 0) {
         this.retryCount = var1;
         return this;
      } else {
         throw new IllegalArgumentException("retryCount must > 0");
      }
   }

   public void setCallback(Callback<T> var1) {
      this.callback = var1;
   }

   public R tag(Object var1) {
      this.tag = var1;
      return this;
   }

   public R uploadInterceptor(ProgressRequestBody.UploadInterceptor var1) {
      this.uploadInterceptor = var1;
      return this;
   }
}
