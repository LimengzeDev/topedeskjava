package com.tpln.webview;

import android.graphics.Bitmap;
import android.net.http.SslError;
import android.webkit.SslErrorHandler;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.sensorsdata.analytics.android.sdk.SensorsDataAutoTrackHelper;
import com.tpln.core.bean.H5LocalBean;
import com.tpln.core.utils.L;
import com.tpln.core.utils.net.NetworkUtilsKt;
import com.tpln.webview.builder.WebSetting;
import com.tpln.webview.listener.WebViewClientListener;
import com.tpln.webview.utils.WebViewDnsUtils;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.WeakHashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import ren.yale.android.cachewebviewlib.WebViewCacheInterceptorInst;

@Metadata(
   d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\u0018\u00002\u00020\u0001B\u001d\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\u0018\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\nH\u0016J&\u0010\u0017\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\n2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019H\u0016J \u0010\u001a\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001eH\u0016J \u0010\u001f\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010 \u001a\u00020!2\u0006\u0010\u001d\u001a\u00020\"H\u0016J\u000e\u0010#\u001a\u00020\u00132\u0006\u0010$\u001a\u00020\bJ\u000e\u0010%\u001a\u00020\u00132\u0006\u0010&\u001a\u00020\nJ\"\u0010'\u001a\u00020\u00132\u0012\u0010(\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010)\u001a\u00020\nJ\u001a\u0010*\u001a\u0004\u0018\u00010+2\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u001b\u001a\u00020\u001cH\u0017J\u001a\u0010*\u001a\u0004\u0018\u00010+2\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\nH\u0016J\u0018\u0010,\u001a\u00020-2\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\nH\u0016R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\r0\fX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\nX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006."},
   d2 = {"Lcom/tpln/webview/TPWebViewClient;", "Landroid/webkit/WebViewClient;", "mWebSetting", "Lcom/tpln/webview/builder/WebSetting;", "mWebViewClientListener", "Lcom/tpln/webview/listener/WebViewClientListener;", "(Lcom/tpln/webview/builder/WebSetting;Lcom/tpln/webview/listener/WebViewClientListener;)V", "cacheType", "", "h5BaseLocalPath", "", "h5LocalMap", "Ljava/util/WeakHashMap;", "Lcom/tpln/core/bean/H5LocalBean;", "mJsonStr", "mTimeOutCount", "getMWebSetting", "()Lcom/tpln/webview/builder/WebSetting;", "onPageFinished", "", "view", "Landroid/webkit/WebView;", "url", "onPageStarted", "favicon", "Landroid/graphics/Bitmap;", "onReceivedError", "request", "Landroid/webkit/WebResourceRequest;", "error", "Landroid/webkit/WebResourceError;", "onReceivedSslError", "handler", "Landroid/webkit/SslErrorHandler;", "Landroid/net/http/SslError;", "setCacheType", "type", "setH5BaseLocalPath", "h5LocalPath", "setLocalMap", "localMap", "jsonStr", "shouldInterceptRequest", "Landroid/webkit/WebResourceResponse;", "shouldOverrideUrlLoading", "", "webview_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public final class TPWebViewClient extends WebViewClient {
   private int cacheType;
   private String h5BaseLocalPath;
   private WeakHashMap<String, H5LocalBean> h5LocalMap;
   private String mJsonStr;
   private int mTimeOutCount;
   private final WebSetting mWebSetting;
   private final WebViewClientListener mWebViewClientListener;

   public TPWebViewClient() {
      this((WebSetting)null, (WebViewClientListener)null, 3, (DefaultConstructorMarker)null);
   }

   public TPWebViewClient(WebSetting var1, WebViewClientListener var2) {
      this.mWebSetting = var1;
      this.mWebViewClientListener = var2;
      this.cacheType = -1;
      this.h5BaseLocalPath = "";
   }

   // $FF: synthetic method
   public TPWebViewClient(WebSetting var1, WebViewClientListener var2, int var3, DefaultConstructorMarker var4) {
      if ((var3 & 1) != 0) {
         var1 = null;
      }

      if ((var3 & 2) != 0) {
         var2 = null;
      }

      this(var1, var2);
   }

   public final WebSetting getMWebSetting() {
      return this.mWebSetting;
   }

   public void onPageFinished(WebView var1, String var2) {
      Intrinsics.checkNotNullParameter(var1, "view");
      Intrinsics.checkNotNullParameter(var2, "url");
      WebViewClientListener var3 = this.mWebViewClientListener;
      if (var3 != null) {
         var3.onPageLoadFinished(var2);
      }

      var1.loadUrl("javascript:window.commInteract.getSource(document.documentElement.outerHTML)");
      SensorsDataAutoTrackHelper.loadUrl2(var1, "javascript:window.commInteract.getSource(document.documentElement.outerHTML)");
      super.onPageFinished(var1, var2);
   }

   public void onPageStarted(WebView var1, String var2, Bitmap var3) {
      WebViewClientListener var4 = this.mWebViewClientListener;
      if (var4 != null) {
         var4.onPageStarted(var2, var3);
      }

      super.onPageStarted(var1, var2, var3);
   }

   public void onReceivedError(WebView var1, WebResourceRequest var2, WebResourceError var3) {
      Intrinsics.checkNotNullParameter(var1, "view");
      Intrinsics.checkNotNullParameter(var2, "request");
      Intrinsics.checkNotNullParameter(var3, "error");
      super.onReceivedError(var1, var2, var3);
      if (var2.isForMainFrame() || !NetworkUtilsKt.isNetConnected()) {
         WebViewClientListener var6 = this.mWebViewClientListener;
         if (var6 != null) {
            WebSetting var4 = this.mWebSetting;
            String var5;
            if (var4 != null) {
               var5 = var4.getUrl();
            } else {
               var5 = null;
            }

            var6.onPageLoadErrorPage(var5);
         }
      }

   }

   public void onReceivedSslError(WebView var1, SslErrorHandler var2, SslError var3) {
      Intrinsics.checkNotNullParameter(var1, "view");
      Intrinsics.checkNotNullParameter(var2, "handler");
      Intrinsics.checkNotNullParameter(var3, "error");
      var2.proceed();
   }

   public final void setCacheType(int var1) {
      this.cacheType = var1;
      StringBuilder var2 = new StringBuilder();
      var2.append("cacheType = ");
      var2.append(this.cacheType);
      L.el(" setCacheType ", var2.toString());
   }

   public final void setH5BaseLocalPath(String var1) {
      Intrinsics.checkNotNullParameter(var1, "h5LocalPath");
      this.h5BaseLocalPath = var1;
   }

   public final void setLocalMap(WeakHashMap<String, H5LocalBean> var1, String var2) {
      Intrinsics.checkNotNullParameter(var1, "localMap");
      Intrinsics.checkNotNullParameter(var2, "jsonStr");
      this.h5LocalMap = var1;
      this.mJsonStr = var2;
   }

   public WebResourceResponse shouldInterceptRequest(WebView var1, WebResourceRequest var2) {
      Intrinsics.checkNotNullParameter(var1, "view");
      Intrinsics.checkNotNullParameter(var2, "request");
      int var3 = this.cacheType;
      WebResourceResponse var4;
      if (var3 == 1) {
         var4 = WebViewDnsUtils.INSTANCE.dnsResponse(var2);
         WebResourceResponse var8 = var4;
         if (var4 == null) {
            var8 = WebViewCacheInterceptorInst.getInstance().interceptRequest(var2);
         }

         return var8;
      } else {
         WebResourceResponse var5;
         if (var3 == 2) {
            String var6 = this.mJsonStr;
            var5 = null;
            String var9 = var6;
            if (var6 == null) {
               Intrinsics.throwUninitializedPropertyAccessException("mJsonStr");
               var9 = null;
            }

            CharSequence var11 = (CharSequence)var9;
            var6 = var2.getUrl().toString();
            Intrinsics.checkNotNullExpressionValue(var6, "request.url.toString()");
            if (StringsKt.contains$default(var11, (CharSequence)var6, false, 2, (Object)null)) {
               WeakHashMap var13 = this.h5LocalMap;
               if (var13 == null) {
                  Intrinsics.throwUninitializedPropertyAccessException("h5LocalMap");
                  var13 = var5;
               }

               H5LocalBean var16 = (H5LocalBean)var13.get(var2.getUrl().toString());
               if (var16 != null) {
                  try {
                     StringBuilder var10 = new StringBuilder();
                     var10.append(this.h5BaseLocalPath);
                     var10.append('/');
                     var10.append(var16.getPath());
                     String var12 = var10.toString();
                     File var14 = new File(var12);
                     if (var14.exists()) {
                        StringBuilder var15 = new StringBuilder();
                        var15.append("shouldInterceptRequest,fromLocal,url=");
                        var15.append(var2.getUrl());
                        L.el(" === ", var15.toString());
                        FileInputStream var17 = new FileInputStream(var12);
                        var4 = new WebResourceResponse(var16.getMimeType(), "UTF-8", (InputStream)var17);
                        return var4;
                     }
                  } catch (IOException var7) {
                     var7.printStackTrace();
                  }
               }
            }

            StringBuilder var18 = new StringBuilder();
            var18.append("shouldInterceptRequest,fromServer,url=");
            var18.append(var2.getUrl());
            L.el(" === ", var18.toString());
            var5 = WebViewDnsUtils.INSTANCE.dnsResponse(var2);
            var4 = var5;
            if (var5 == null) {
               var4 = super.shouldInterceptRequest(var1, var2);
            }

            return var4;
         } else {
            var5 = WebViewDnsUtils.INSTANCE.dnsResponse(var2);
            var4 = var5;
            if (var5 == null) {
               var4 = super.shouldInterceptRequest(var1, var2);
            }

            return var4;
         }
      }
   }

   public WebResourceResponse shouldInterceptRequest(WebView var1, String var2) {
      Intrinsics.checkNotNullParameter(var1, "view");
      Intrinsics.checkNotNullParameter(var2, "url");
      int var3 = this.cacheType;
      if (var3 == 1) {
         return WebViewCacheInterceptorInst.getInstance().interceptRequest(var2);
      } else if (var3 == 2) {
         String var6 = this.mJsonStr;
         StringBuilder var5 = null;
         String var4 = var6;
         if (var6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mJsonStr");
            var4 = null;
         }

         if (StringsKt.contains$default((CharSequence)var4, (CharSequence)var2, false, 2, (Object)null)) {
            WeakHashMap var8 = this.h5LocalMap;
            if (var8 == null) {
               Intrinsics.throwUninitializedPropertyAccessException("h5LocalMap");
               var8 = var5;
            }

            H5LocalBean var10 = (H5LocalBean)var8.get(var2);
            if (var10 != null) {
               try {
                  var5 = new StringBuilder();
                  var5.append(this.h5BaseLocalPath);
                  var5.append('/');
                  var5.append(var10.getPath());
                  String var9 = var5.toString();
                  File var12 = new File(var9);
                  if (var12.exists()) {
                     StringBuilder var13 = new StringBuilder();
                     var13.append("shouldInterceptRequest,fromLocal,url=");
                     var13.append(var2);
                     L.el(" === ", var13.toString());
                     FileInputStream var15 = new FileInputStream(var9);
                     WebResourceResponse var14 = new WebResourceResponse(var10.getMimeType(), "UTF-8", (InputStream)var15);
                     return var14;
                  }
               } catch (IOException var7) {
                  var7.printStackTrace();
               }
            }
         }

         StringBuilder var11 = new StringBuilder();
         var11.append("shouldInterceptRequest,fromServer,url=");
         var11.append(var2);
         L.el(" === ", var11.toString());
         return super.shouldInterceptRequest(var1, var2);
      } else {
         return super.shouldInterceptRequest(var1, var2);
      }
   }

   public boolean shouldOverrideUrlLoading(WebView var1, String var2) {
      Intrinsics.checkNotNullParameter(var1, "view");
      Intrinsics.checkNotNullParameter(var2, "url");
      if (StringsKt.contains$default((CharSequence)var2, (CharSequence)"/timeout", false, 2, (Object)null)) {
         L.el(" === ", "shouldOverrideUrlLoading = timeout");
         int var3 = this.mTimeOutCount + 1;
         this.mTimeOutCount = var3;
         if (var3 < 10) {
            TPWBUtilKt.clearCookie();
         }
      }

      WebViewClientListener var5 = this.mWebViewClientListener;
      boolean var4;
      if (var5 != null) {
         var4 = var5.shouldOverrideUrlLoading(var1, var2);
      } else {
         var4 = super.shouldOverrideUrlLoading(var1, var2);
      }

      return var4;
   }
}
