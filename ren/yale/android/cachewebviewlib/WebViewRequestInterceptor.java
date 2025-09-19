package ren.yale.android.cachewebviewlib;

import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import java.io.File;
import java.io.InputStream;
import java.util.Map;

public interface WebViewRequestInterceptor {
   void clearCache();

   void enableForce(boolean var1);

   InputStream getCacheFile(String var1);

   File getCachePath();

   void initAssetsData();

   WebResourceResponse interceptRequest(WebResourceRequest var1);

   WebResourceResponse interceptRequest(String var1);

   void loadUrl(WebView var1, String var2);

   void loadUrl(WebView var1, String var2, Map<String, String> var3);

   void loadUrl(String var1, String var2);

   void loadUrl(String var1, Map<String, String> var2, String var3);
}
