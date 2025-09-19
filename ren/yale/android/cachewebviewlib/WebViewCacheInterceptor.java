package ren.yale.android.cachewebviewlib;

import android.content.Context;
import android.text.TextUtils;
import android.webkit.URLUtil;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import com.sensorsdata.analytics.android.sdk.SensorsDataAutoTrackHelper;
import java.io.File;
import java.io.InputStream;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSession;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.X509TrustManager;
import okhttp3.Cache;
import okhttp3.Dns;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import ren.yale.android.cachewebviewlib.config.CacheExtensionConfig;
import ren.yale.android.cachewebviewlib.utils.FileUtil;
import ren.yale.android.cachewebviewlib.utils.MimeTypeMapUtils;
import ren.yale.android.cachewebviewlib.utils.NetUtils;
import ren.yale.android.cachewebviewlib.utils.OKHttpFile;

public class WebViewCacheInterceptor implements WebViewRequestInterceptor {
   public static final String KEY_CACHE = "WebResourceInterceptor-Key-Cache";
   private String mAssetsDir = null;
   private CacheExtensionConfig mCacheExtensionConfig;
   private File mCacheFile;
   private long mCacheSize;
   private CacheType mCacheType;
   private long mConnectTimeout;
   private Context mContext;
   private boolean mDebug;
   private Dns mDns = null;
   private OkHttpClient mHttpClient = null;
   private boolean mIsSuffixMod = false;
   private String mOrigin = "";
   private long mReadTimeout;
   private String mReferer = "";
   private ResourceInterceptor mResourceInterceptor;
   private SSLSocketFactory mSSLSocketFactory = null;
   private boolean mTrustAllHostname = false;
   private String mUserAgent = "";
   private X509TrustManager mX509TrustManager = null;

   public WebViewCacheInterceptor(Builder var1) {
      this.mCacheExtensionConfig = var1.mCacheExtensionConfig;
      this.mCacheFile = var1.mCacheFile;
      this.mCacheSize = var1.mCacheSize;
      this.mCacheType = var1.mCacheType;
      this.mConnectTimeout = var1.mConnectTimeout;
      this.mReadTimeout = var1.mReadTimeout;
      this.mContext = var1.mContext;
      this.mDebug = var1.mDebug;
      this.mAssetsDir = var1.mAssetsDir;
      this.mX509TrustManager = var1.mX509TrustManager;
      this.mSSLSocketFactory = var1.mSSLSocketFactory;
      this.mTrustAllHostname = var1.mTrustAllHostname;
      this.mResourceInterceptor = var1.mResourceInterceptor;
      this.mIsSuffixMod = var1.mIsSuffixMod;
      this.mDns = var1.mDns;
      this.initHttpClient();
      if (this.isEnableAssets()) {
         this.initAssetsLoader();
      }

   }

   private Map<String, String> buildHeaders() {
      HashMap var1 = new HashMap();
      if (!TextUtils.isEmpty(this.mOrigin)) {
         var1.put("Origin", this.mOrigin);
      }

      if (!TextUtils.isEmpty(this.mReferer)) {
         var1.put("Referer", this.mReferer);
      }

      if (!TextUtils.isEmpty(this.mUserAgent)) {
         var1.put("User-Agent", this.mUserAgent);
      }

      return var1;
   }

   private boolean checkUrl(String var1) {
      if (TextUtils.isEmpty(var1)) {
         return false;
      } else if (!var1.startsWith("http")) {
         return false;
      } else {
         ResourceInterceptor var2 = this.mResourceInterceptor;
         if (var2 != null && !var2.interceptor(var1)) {
            return false;
         } else {
            var1 = MimeTypeMapUtils.getFileExtensionFromUrl(var1);
            if (TextUtils.isEmpty(var1)) {
               return false;
            } else if (this.mCacheExtensionConfig.isMedia(var1)) {
               return false;
            } else {
               return this.mCacheExtensionConfig.canCache(var1);
            }
         }
      }
   }

   private void initAssetsLoader() {
      AssetsLoader.getInstance().init(this.mContext).setDir(this.mAssetsDir).isAssetsSuffixMod(this.mIsSuffixMod);
   }

   private void initHttpClient() {
      Cache var1 = new Cache(this.mCacheFile, this.mCacheSize);
      OkHttpClient.Builder var4 = (new OkHttpClient.Builder()).cache(var1).connectTimeout(this.mConnectTimeout, TimeUnit.SECONDS).readTimeout(this.mReadTimeout, TimeUnit.SECONDS).addNetworkInterceptor(new HttpCacheInterceptor());
      if (this.mTrustAllHostname) {
         var4.hostnameVerifier(new HostnameVerifier(this) {
            final WebViewCacheInterceptor this$0;

            {
               this.this$0 = var1;
            }

            public boolean verify(String var1, SSLSession var2) {
               return true;
            }
         });
      }

      SSLSocketFactory var2 = this.mSSLSocketFactory;
      if (var2 != null) {
         X509TrustManager var3 = this.mX509TrustManager;
         if (var3 != null) {
            var4.sslSocketFactory(var2, var3);
         }
      }

      Dns var5 = this.mDns;
      if (var5 != null) {
         var4.dns(var5);
      }

      this.mHttpClient = var4.build();
   }

   private WebResourceResponse interceptRequest(String param1, Map<String, String> param2) {
      // $FF: Couldn't be decompiled
   }

   private boolean isEnableAssets() {
      boolean var1;
      if (this.mAssetsDir != null) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public void addHeader(Request.Builder var1, Map<String, String> var2) {
      if (var2 != null) {
         Iterator var4 = var2.entrySet().iterator();

         while(var4.hasNext()) {
            Map.Entry var3 = (Map.Entry)var4.next();
            var1.addHeader((String)var3.getKey(), (String)var3.getValue());
         }

      }
   }

   public void clearCache() {
      FileUtil.deleteDirs(this.mCacheFile.getAbsolutePath(), false);
      AssetsLoader.getInstance().clear();
   }

   public void enableForce(boolean var1) {
      if (var1) {
         this.mCacheType = CacheType.FORCE;
      } else {
         this.mCacheType = CacheType.NORMAL;
      }

   }

   public InputStream getCacheFile(String var1) {
      return OKHttpFile.getCacheFile(this.mCacheFile, var1);
   }

   public File getCachePath() {
      return this.mCacheFile;
   }

   public void initAssetsData() {
      AssetsLoader.getInstance().initData();
   }

   public WebResourceResponse interceptRequest(WebResourceRequest var1) {
      return this.interceptRequest(var1.getUrl().toString(), var1.getRequestHeaders());
   }

   public WebResourceResponse interceptRequest(String var1) {
      return this.interceptRequest(var1, this.buildHeaders());
   }

   boolean isValidUrl(String var1) {
      return URLUtil.isValidUrl(var1);
   }

   public void loadUrl(WebView var1, String var2) {
      if (this.isValidUrl(var2)) {
         var1.loadUrl(var2);
         SensorsDataAutoTrackHelper.loadUrl2(var1, var2);
         var2 = var1.getUrl();
         this.mReferer = var2;
         this.mOrigin = NetUtils.getOriginUrl(var2);
         this.mUserAgent = var1.getSettings().getUserAgentString();
      }
   }

   public void loadUrl(WebView var1, String var2, Map<String, String> var3) {
      if (this.isValidUrl(var2)) {
         var1.loadUrl(var2, var3);
         SensorsDataAutoTrackHelper.loadUrl2(var1, var2, var3);
         var2 = var1.getUrl();
         this.mReferer = var2;
         this.mOrigin = NetUtils.getOriginUrl(var2);
         this.mUserAgent = var1.getSettings().getUserAgentString();
      }
   }

   public void loadUrl(String var1, String var2) {
      if (this.isValidUrl(var1)) {
         this.mReferer = var1;
         this.mOrigin = NetUtils.getOriginUrl(var1);
         this.mUserAgent = var2;
      }
   }

   public void loadUrl(String var1, Map<String, String> var2, String var3) {
      if (this.isValidUrl(var1)) {
         this.mReferer = var1;
         this.mOrigin = NetUtils.getOriginUrl(var1);
         this.mUserAgent = var3;
      }
   }

   public static class Builder {
      private String mAssetsDir;
      private CacheExtensionConfig mCacheExtensionConfig;
      private File mCacheFile;
      private long mCacheSize = 104857600L;
      private CacheType mCacheType;
      private long mConnectTimeout = 20L;
      private Context mContext;
      private boolean mDebug = true;
      private Dns mDns;
      private boolean mIsSuffixMod;
      private long mReadTimeout = 20L;
      private ResourceInterceptor mResourceInterceptor;
      private SSLSocketFactory mSSLSocketFactory;
      private boolean mTrustAllHostname;
      private X509TrustManager mX509TrustManager;

      public Builder(Context var1) {
         this.mCacheType = CacheType.FORCE;
         this.mTrustAllHostname = false;
         this.mSSLSocketFactory = null;
         this.mX509TrustManager = null;
         this.mAssetsDir = null;
         this.mIsSuffixMod = false;
         this.mDns = null;
         this.mContext = var1;
         this.mCacheFile = new File(var1.getCacheDir().toString(), "CacheWebViewCache");
         this.mCacheExtensionConfig = new CacheExtensionConfig();
      }

      public WebViewRequestInterceptor build() {
         return new WebViewCacheInterceptor(this);
      }

      public Builder isAssetsSuffixMod(boolean var1) {
         this.mIsSuffixMod = var1;
         return this;
      }

      public Builder setAssetsDir(String var1) {
         if (var1 != null) {
            this.mAssetsDir = var1;
         }

         return this;
      }

      public Builder setCacheExtensionConfig(CacheExtensionConfig var1) {
         if (var1 != null) {
            this.mCacheExtensionConfig = var1;
         }

         return this;
      }

      public Builder setCachePath(File var1) {
         if (var1 != null) {
            this.mCacheFile = var1;
         }

         return this;
      }

      public Builder setCacheSize(long var1) {
         if (var1 > 1024L) {
            this.mCacheSize = var1;
         }

         return this;
      }

      public Builder setCacheType(CacheType var1) {
         this.mCacheType = var1;
         return this;
      }

      public Builder setConnectTimeoutSecond(long var1) {
         if (var1 >= 0L) {
            this.mConnectTimeout = var1;
         }

         return this;
      }

      public Builder setDebug(boolean var1) {
         this.mDebug = var1;
         return this;
      }

      public void setDns(Dns var1) {
         this.mDns = var1;
      }

      public Builder setReadTimeoutSecond(long var1) {
         if (var1 >= 0L) {
            this.mReadTimeout = var1;
         }

         return this;
      }

      public void setResourceInterceptor(ResourceInterceptor var1) {
         this.mResourceInterceptor = var1;
      }

      public Builder setSSLSocketFactory(SSLSocketFactory var1, X509TrustManager var2) {
         if (var1 != null && var2 != null) {
            this.mSSLSocketFactory = var1;
            this.mX509TrustManager = var2;
         }

         return this;
      }

      public Builder setTrustAllHostname() {
         this.mTrustAllHostname = true;
         return this;
      }
   }
}
