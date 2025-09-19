package ren.yale.android.cachewebviewlib;

import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import java.io.File;
import java.io.InputStream;
import java.util.Map;

public class WebViewCacheInterceptorInst implements WebViewRequestInterceptor {
   private static volatile WebViewCacheInterceptorInst webViewCacheInterceptorInst;
   private WebViewRequestInterceptor mInterceptor;

   public static WebViewCacheInterceptorInst getInstance() {
      if (webViewCacheInterceptorInst == null) {
         Class var0 = WebViewCacheInterceptorInst.class;
         synchronized(var0){}

         Throwable var10000;
         boolean var10001;
         label144: {
            try {
               if (webViewCacheInterceptorInst == null) {
                  WebViewCacheInterceptorInst var1 = new WebViewCacheInterceptorInst();
                  webViewCacheInterceptorInst = var1;
               }
            } catch (Throwable var13) {
               var10000 = var13;
               var10001 = false;
               break label144;
            }

            label141:
            try {
               return webViewCacheInterceptorInst;
            } catch (Throwable var12) {
               var10000 = var12;
               var10001 = false;
               break label141;
            }
         }

         while(true) {
            Throwable var14 = var10000;

            try {
               throw var14;
            } catch (Throwable var11) {
               var10000 = var11;
               var10001 = false;
               continue;
            }
         }
      } else {
         return webViewCacheInterceptorInst;
      }
   }

   public void clearCache() {
      WebViewRequestInterceptor var1 = this.mInterceptor;
      if (var1 != null) {
         var1.clearCache();
      }
   }

   public void enableForce(boolean var1) {
      WebViewRequestInterceptor var2 = this.mInterceptor;
      if (var2 != null) {
         var2.enableForce(var1);
      }
   }

   public InputStream getCacheFile(String var1) {
      WebViewRequestInterceptor var2 = this.mInterceptor;
      return var2 == null ? null : var2.getCacheFile(var1);
   }

   public File getCachePath() {
      WebViewRequestInterceptor var1 = this.mInterceptor;
      return var1 == null ? null : var1.getCachePath();
   }

   public void init(WebViewCacheInterceptor.Builder var1) {
      if (var1 != null) {
         this.mInterceptor = var1.build();
      }

   }

   public void initAssetsData() {
      AssetsLoader.getInstance().initData();
   }

   public WebResourceResponse interceptRequest(WebResourceRequest var1) {
      WebViewRequestInterceptor var2 = this.mInterceptor;
      return var2 == null ? null : var2.interceptRequest(var1);
   }

   public WebResourceResponse interceptRequest(String var1) {
      WebViewRequestInterceptor var2 = this.mInterceptor;
      return var2 == null ? null : var2.interceptRequest(var1);
   }

   public void loadUrl(WebView var1, String var2) {
      WebViewRequestInterceptor var3 = this.mInterceptor;
      if (var3 != null) {
         var3.loadUrl(var1, var2);
      }
   }

   public void loadUrl(WebView var1, String var2, Map<String, String> var3) {
      WebViewRequestInterceptor var4 = this.mInterceptor;
      if (var4 != null) {
         var4.loadUrl(var1, var2, var3);
      }
   }

   public void loadUrl(String var1, String var2) {
      WebViewRequestInterceptor var3 = this.mInterceptor;
      if (var3 != null) {
         var3.loadUrl(var1, var2);
      }
   }

   public void loadUrl(String var1, Map<String, String> var2, String var3) {
      WebViewRequestInterceptor var4 = this.mInterceptor;
      if (var4 != null) {
         var4.loadUrl(var1, var2, var3);
      }
   }
}
