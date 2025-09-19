package com.tpln.webview;

import android.app.Application;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Paint;
import android.graphics.Bitmap.Config;
import android.graphics.drawable.ClipDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.os.Environment;
import android.os.Build.VERSION;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.webkit.WebSettings.LayoutAlgorithm;
import android.webkit.WebSettings.RenderPriority;
import android.widget.ProgressBar;
import com.sensorsdata.analytics.android.sdk.SensorsDataAutoTrackHelper;
import com.tencent.bugly.crashreport.CrashReport;
import com.tpln.core.bean.AutomaticOfflineBean;
import com.tpln.core.exts.UIExtsKt;
import com.tpln.core.exts.UtilExtsKt;
import com.tpln.core.storage.TPSKV;
import com.tpln.core.utils.AppManagerKt;
import com.tpln.core.utils.L;
import com.tpln.core.utils.LDBus;
import com.tpln.core.utils.ThreadManager;
import com.tpln.core.utils.gson.JsonUtil;
import com.tpln.core.utils.net.NetworkUtilsKt;
import com.tpln.network.OkHttpDns;
import com.tpln.webview.builder.WebSetting;
import com.tpln.webview.builder.WebType;
import com.tpln.webview.interation.CommonInteraction;
import com.tpln.webview.interation.CommonInteractionFactory;
import com.tpln.webview.listener.WebViewClientListener;
import com.tpln.webview.listener.WebViewListener;
import com.tpln.webview.model.AudioVisualGameBean;
import java.io.File;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt;
import okhttp3.Dns;
import ren.yale.android.cachewebviewlib.WebViewCacheInterceptor;
import ren.yale.android.cachewebviewlib.WebViewCacheInterceptorInst;
import ren.yale.android.cachewebviewlib.config.CacheExtensionConfig;

@Metadata(
   d1 = {"\u0000\u0097\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010$\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007*\u0001*\u0018\u00002\u00020\u0001B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\u0019\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007B!\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\u001e\u00100\u001a\u0002012\b\u00102\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u00103\u001a\u0004\u0018\u00010\u0011H\u0007J\u0014\u00104\u001a\u0002012\n\b\u0002\u00105\u001a\u0004\u0018\u00010\u0011H\u0002J\b\u00106\u001a\u000201H\u0016J\b\u00107\u001a\u000201H\u0002J\b\u00108\u001a\u0004\u0018\u00010\u0013J\u0006\u00109\u001a\u000201J\u0006\u0010:\u001a\u000201J\u0010\u0010;\u001a\u0002012\b\u0010<\u001a\u0004\u0018\u00010=J\u001c\u0010>\u001a\u0002012\u0006\u0010?\u001a\u00020\u00112\n\b\u0002\u0010@\u001a\u0004\u0018\u00010\u0011H\u0002J\u0010\u0010A\u001a\u0002012\u0006\u0010B\u001a\u00020\u0011H\u0016J$\u0010A\u001a\u0002012\u0006\u0010B\u001a\u00020\u00112\u0012\u0010C\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00110DH\u0016J\b\u0010E\u001a\u000201H\u0002J\u0006\u0010F\u001a\u000201J\u0006\u0010G\u001a\u000201J*\u0010H\u001a\u0002012\"\u0010I\u001a\u001e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00110\u0019j\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u0011`\u001aJ\u0010\u0010J\u001a\u0002012\u0006\u0010K\u001a\u00020\tH\u0002J\u000e\u0010L\u001a\u0002012\u0006\u0010)\u001a\u00020MJ\u000e\u0010N\u001a\u0002012\u0006\u0010,\u001a\u00020OJ&\u0010P\u001a\u0002012\b\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\u0010Q\u001a\u0004\u0018\u00010\u001e2\b\u0010R\u001a\u0004\u0018\u00010 H\u0007J\b\u0010S\u001a\u000201H\u0007J\b\u0010T\u001a\u000201H\u0002J\b\u0010U\u001a\u000201H\u0002R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0004R*\u0010\u0018\u001a\u001e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00110\u0019j\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u0011`\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u001eX\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u001f\u001a\u0004\u0018\u00010 X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\u0010\u0010%\u001a\u0004\u0018\u00010&X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020(X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010)\u001a\u00020*X\u0082\u0004¢\u0006\u0004\n\u0002\u0010+R\u000e\u0010,\u001a\u00020-X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010.\u001a\u00020/X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006V"},
   d2 = {"Lcom/tpln/webview/TPWebView;", "Landroid/webkit/WebView;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "isAuthorization", "", "isCustomWebChromeClient", "isCustomWebViewClient", "isDestroy", "json", "", "mCommonInteraction", "Lcom/tpln/webview/interation/CommonInteraction;", "mContext", "getMContext", "()Landroid/content/Context;", "setMContext", "mHeaders", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "mLastRealUrl", "mLastUrl", "mWebSetting", "Lcom/tpln/webview/builder/WebSetting;", "mWebViewListener", "Lcom/tpln/webview/listener/WebViewListener;", "getMWebViewListener", "()Lcom/tpln/webview/listener/WebViewListener;", "setMWebViewListener", "(Lcom/tpln/webview/listener/WebViewListener;)V", "progressBar", "Landroid/widget/ProgressBar;", "scope", "Lkotlinx/coroutines/CoroutineScope;", "tpWebChromeClient", "com/tpln/webview/TPWebView$tpWebChromeClient$1", "Lcom/tpln/webview/TPWebView$tpWebChromeClient$1;", "tpWebViewClient", "Lcom/tpln/webview/TPWebViewClient;", "webType", "Lcom/tpln/webview/builder/WebType;", "callJSMethod", "", "method", "params", "createInteraction", "javascriptInterfaceName", "destroy", "fileAccess", "getCommonInteraction", "loadErrorHtml", "loadExitHtml", "loadHtmlFile", "file", "Ljava/io/File;", "loadLocalMap", "h5BaseLocalPath", "preRemoteUrl", "loadUrl", "url", "additionalHttpHeaders", "", "onDestroyVideoPoster", "openDebug", "release", "setHeaders", "headers", "setProgress", "progress", "setTPWebChromeClient", "Landroid/webkit/WebChromeClient;", "setTPWebViewClient", "Landroid/webkit/WebViewClient;", "setWebAttribute", "webSetting", "webViewListener", "setWebView", "setupProgressBar", "webNetCache", "webview_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public final class TPWebView extends WebView {
   public Map<Integer, View> _$_findViewCache;
   private boolean isAuthorization;
   private boolean isCustomWebChromeClient;
   private boolean isCustomWebViewClient;
   private boolean isDestroy;
   private String json;
   private CommonInteraction mCommonInteraction;
   private Context mContext;
   private HashMap<String, String> mHeaders;
   private String mLastRealUrl;
   private String mLastUrl;
   private WebSetting mWebSetting;
   private WebViewListener mWebViewListener;
   private ProgressBar progressBar;
   private final CoroutineScope scope;
   private final <undefinedtype> tpWebChromeClient;
   private final TPWebViewClient tpWebViewClient;
   private WebType webType;

   // $FF: synthetic method
   public static boolean $r8$lambda$eg36sZboFjxFl2mGvLyucpI1oZQ(View var0) {
      return setWebAttribute$lambda-2(var0);
   }

   // $FF: synthetic method
   public static boolean $r8$lambda$xsNBBoH53XcDD6dAXAkJbbdCLNA(View var0) {
      return setWebView$lambda-3(var0);
   }

   public TPWebView(Context var1) {
      Intrinsics.checkNotNullParameter(var1, "context");
      this(var1, (AttributeSet)null);
   }

   public TPWebView(Context var1, AttributeSet var2) {
      Intrinsics.checkNotNullParameter(var1, "context");
      this(var1, var2, Resources.getSystem().getIdentifier("webViewStyle", "attr", "android"));
   }

   public TPWebView(Context var1, AttributeSet var2, int var3) {
      Intrinsics.checkNotNullParameter(var1, "context");
      this._$_findViewCache = (Map)(new LinkedHashMap());
      super(var1, var2, var3);
      this.webType = WebType.WEB;
      this.scope = CoroutineScopeKt.CoroutineScope(JobKt.Job$default((Job)null, 1, (Object)null).plus((CoroutineContext)Dispatchers.getMain()));
      this.mHeaders = new HashMap();
      this.tpWebChromeClient = new WebChromeClient(this) {
         final TPWebView this$0;

         {
            this.this$0 = var1;
         }

         public Bitmap getDefaultVideoPoster() {
            WebSetting var2 = this.this$0.mWebSetting;
            boolean var1;
            if (var2 != null && var2.isEnableCocosVideo()) {
               var1 = true;
            } else {
               var1 = false;
            }

            if (var1) {
               Bitmap var3 = Bitmap.createBitmap(1, 1, Config.ARGB_8888);
               var3.eraseColor(0);
               return var3;
            } else {
               return super.getDefaultVideoPoster();
            }
         }

         public void onProgressChanged(WebView var1, int var2) {
            super.onProgressChanged(var1, var2);
            this.this$0.setProgress(var2);
         }
      };
      this.tpWebViewClient = new TPWebViewClient((WebSetting)null, (WebViewClientListener)(new WebViewClientListener(this) {
         final TPWebView this$0;

         {
            this.this$0 = var1;
         }

         public void onPageLoadErrorPage(String var1) {
            TPWebView var3 = this.this$0;
            WebType var2 = null;
            TPWebView.callJSMethod$default(var3, "onPause", (String)null, 2, (Object)null);
            UIExtsKt.toast$default(this.this$0.getContext(), var1, 0, 2, (Object)null);
            WebSetting var5 = this.this$0.mWebSetting;
            if (var5 != null) {
               var2 = var5.getWebType();
            }

            if (var2 == WebType.AUDIOVISUAL_GAME) {
               this.this$0.loadExitHtml();
            } else {
               this.this$0.loadErrorHtml();
            }

            WebViewListener var4 = this.this$0.getMWebViewListener();
            if (var4 != null) {
               var4.onPageLoadErrorPage(var1);
            }

         }

         public void onPageLoadFinished(String var1) {
            WebViewListener var2 = this.this$0.getMWebViewListener();
            if (var2 != null) {
               var2.onPageLoadFinished(var1);
            }

         }

         public void onPageStarted(String var1, Bitmap var2) {
            WebViewListener var3 = this.this$0.getMWebViewListener();
            if (var3 != null) {
               var3.onPageStarted(var1);
            }

         }

         public boolean shouldOverrideUrlLoading(WebView var1, String var2) {
            boolean var4 = TPWBUtilKt.checkUrlLegality(var2);
            boolean var3 = true;
            if (!var4) {
               Context var8 = this.this$0.getContext();
               WebType var6 = null;
               UIExtsKt.toast$default(var8, "url is wrong", 0, 2, (Object)null);
               UIExtsKt.toast$default(this.this$0.getContext(), var2, 0, 2, (Object)null);
               WebSetting var9 = this.this$0.mWebSetting;
               if (var9 != null) {
                  var6 = var9.getWebType();
               }

               if (var6 == WebType.AUDIOVISUAL_GAME) {
                  this.this$0.loadExitHtml();
               } else {
                  this.this$0.loadErrorHtml();
               }

               StringBuilder var7 = new StringBuilder();
               var7.append("非法地址--->studentId:");
               var7.append(TPSKV.INSTANCE.getStudentId());
               var7.append(",url：");
               var7.append(var2);
               CrashReport.postCatchedException(new Throwable(var7.toString()));
               return true;
            } else {
               WebViewListener var5 = this.this$0.getMWebViewListener();
               if (var5 != null) {
                  var3 = var5.shouldOverrideUrlLoading(var1, var2);
               }

               return var3;
            }
         }
      }));
      this.setWebView();
   }

   // $FF: synthetic method
   public static void callJSMethod$default(TPWebView var0, String var1, String var2, int var3, Object var4) {
      if ((var3 & 2) != 0) {
         var2 = null;
      }

      var0.callJSMethod(var1, var2);
   }

   private final void createInteraction(String var1) {
      CommonInteraction var3 = CommonInteractionFactory.INSTANCE.createCommonInteraction(this.mContext, (WebView)this, this.webType, this.json, this.mWebViewListener);
      this.mCommonInteraction = var3;
      if (var3 != null) {
         String var2 = var1;
         if (var1 == null) {
            var2 = "commInteract";
         }

         this.addJavascriptInterface(var3, var2);
      }

   }

   // $FF: synthetic method
   static void createInteraction$default(TPWebView var0, String var1, int var2, Object var3) {
      if ((var2 & 1) != 0) {
         var1 = "commInteract";
      }

      var0.createInteraction(var1);
   }

   private final void fileAccess() {
      this.getSettings().setDomStorageEnabled(true);
      this.getSettings().setAllowFileAccess(true);
      this.getSettings().setDatabaseEnabled(true);
      this.getSettings().setAllowFileAccessFromFileURLs(true);
      this.getSettings().setAllowUniversalAccessFromFileURLs(true);
   }

   private final void loadLocalMap(String param1, String param2) {
      // $FF: Couldn't be decompiled
   }

   // $FF: synthetic method
   static void loadLocalMap$default(TPWebView var0, String var1, String var2, int var3, Object var4) {
      if ((var3 & 2) != 0) {
         var2 = null;
      }

      var0.loadLocalMap(var1, var2);
   }

   private final void onDestroyVideoPoster() {
      if (VERSION.SDK_INT >= 26) {
         <undefinedtype> var1 = this.tpWebChromeClient;
         Bitmap var2;
         if (var1 != null) {
            var2 = var1.getDefaultVideoPoster();
            if (var2 != null && !var2.isRecycled()) {
               var2.recycle();
            }
         }

         WebChromeClient var3 = this.getWebChromeClient();
         if (var3 != null) {
            var2 = var3.getDefaultVideoPoster();
            if (var2 != null && !var2.isRecycled()) {
               var2.recycle();
            }
         }
      }

   }

   private final void setProgress(int var1) {
      ProgressBar var2;
      if (var1 < 100) {
         var2 = this.progressBar;
         if (var2 != null) {
            var2.setVisibility(0);
         }
      }

      var2 = this.progressBar;
      if (var2 != null) {
         var2.setProgress(var1);
      }

      if (var1 == 100) {
         var2 = this.progressBar;
         if (var2 != null) {
            var2.setVisibility(8);
         }
      }

   }

   private static final boolean setWebAttribute$lambda_2/* $FF was: setWebAttribute$lambda-2*/(View var0) {
      return true;
   }

   private static final boolean setWebView$lambda_3/* $FF was: setWebView$lambda-3*/(View var0) {
      return true;
   }

   private final void setupProgressBar() {
      ProgressBar var1 = new ProgressBar(this.getContext(), (AttributeSet)null, 16842872);
      this.progressBar = var1;
      Drawable var3 = var1.getProgressDrawable();
      if (var3 instanceof LayerDrawable) {
         ClipDrawable var4 = new ClipDrawable(((LayerDrawable)var3).getDrawable(1), 3, 1);
         ProgressBar var2 = this.progressBar;
         if (var2 != null) {
            var2.setProgressDrawable((Drawable)var4);
         }
      }

      this.addView((View)this.progressBar, -1, (int)this.getResources().getDimension(R.dimen.dp_6));
   }

   private final void webNetCache() {
      if (NetworkUtilsKt.isNetConnected()) {
         this.getSettings().setCacheMode(2);
      } else {
         this.getSettings().setCacheMode(2);
      }

   }

   public void _$_clearFindViewByIdCache() {
      this._$_findViewCache.clear();
   }

   public View _$_findCachedViewById(int var1) {
      Map var4 = this._$_findViewCache;
      View var3 = (View)var4.get(var1);
      View var2 = var3;
      if (var3 == null) {
         var2 = this.findViewById(var1);
         if (var2 != null) {
            var4.put(var1, var2);
         } else {
            var2 = null;
         }
      }

      return var2;
   }

   public final void callJSMethod(String var1) {
      callJSMethod$default(this, var1, (String)null, 2, (Object)null);
   }

   public final void callJSMethod(String var1, String var2) {
      BuildersKt.launch$default(this.scope, (CoroutineContext)Dispatchers.getMain(), (CoroutineStart)null, (Function2)(new Function2<CoroutineScope, Continuation<? super Unit>, Object>(var2, var1, this, (Continuation)null) {
         final String $method;
         final String $params;
         int label;
         final TPWebView this$0;

         // $FF: synthetic method
         public static void $r8$lambda$Ri54cw19LuvBvCDVCrAFkPyuT_g/* $FF was: $r8$lambda$Ri54cw19LuvBvCDVCrAFkPyuT-g*/(String var0, String var1) {
            invokeSuspend$lambda-0(var0, var1);
         }

         {
            this.$params = var1;
            this.$method = var2;
            this.this$0 = var3;
         }

         private static final void invokeSuspend$lambda_0/* $FF was: invokeSuspend$lambda-0*/(String var0, String var1) {
            StringBuilder var2 = new StringBuilder();
            var2.append(var0);
            var2.append("  ");
            var2.append(var1);
            L.el("return", var2.toString());
         }

         public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
            return (Continuation)(new <anonymous constructor>(this.$params, this.$method, this.this$0, var2));
         }

         public final Object invoke(CoroutineScope var1, Continuation<? super Unit> var2) {
            return ((<undefinedtype>)this.create(var1, var2)).invokeSuspend(Unit.INSTANCE);
         }

         public final Object invokeSuspend(Object var1) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
               ResultKt.throwOnFailure(var1);
               StringBuilder var2;
               String var3;
               if (this.$params == null) {
                  var2 = new StringBuilder();
                  var2.append(this.$method);
                  var2.append("()");
                  var3 = var2.toString();
               } else {
                  var2 = new StringBuilder();
                  var2.append(this.$method);
                  var2.append('(');
                  var2.append(this.$params);
                  var2.append(')');
                  var3 = var2.toString();
               }

               this.this$0.evaluateJavascript(var3, new TPWebView$callJSMethod$1$$ExternalSyntheticLambda0(var3));
               return Unit.INSTANCE;
            } else {
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
         }
      }), 2, (Object)null);
   }

   public void destroy() {
      this.isDestroy = true;
      WebSetting var2 = this.mWebSetting;
      boolean var1;
      if (var2 != null && var2.isEnableCocosVideo()) {
         var1 = true;
      } else {
         var1 = false;
      }

      if (var1) {
         this.onDestroyVideoPoster();
      }

      this.mContext = null;
      this.mWebViewListener = null;
      this.mCommonInteraction = null;
      this.setWebChromeClient((WebChromeClient)null);
      this.setLayerType(0, (Paint)null);
      ViewGroup var3 = (ViewGroup)this.getParent();
      if (var3 != null) {
         var3.removeView((View)this);
      }

      this.removeAllViews();
      this.progressBar = null;
      super.destroy();
      CoroutineScopeKt.cancel$default(this.scope, (CancellationException)null, 1, (Object)null);
      LDBus.INSTANCE.remove("web_interaction");
   }

   public final CommonInteraction getCommonInteraction() {
      return this.mCommonInteraction;
   }

   public final Context getMContext() {
      return this.mContext;
   }

   public final WebViewListener getMWebViewListener() {
      return this.mWebViewListener;
   }

   public final void loadErrorHtml() {
      if (!TextUtils.equals((CharSequence)this.mLastRealUrl, (CharSequence)"file:///android_asset/no_net_error.html")) {
         this.loadUrl("file:///android_asset/no_net_error.html");
         SensorsDataAutoTrackHelper.loadUrl2(this, "file:///android_asset/no_net_error.html");
         WebViewListener var1 = this.mWebViewListener;
         if (var1 != null) {
            var1.onPageLoadErrorPage("file:///android_asset/no_net_error.html");
         }
      }

   }

   public final void loadExitHtml() {
      if (!TextUtils.equals((CharSequence)this.mLastRealUrl, (CharSequence)"file:///android_asset/no_net_error_exit.html")) {
         this.loadUrl("file:///android_asset/no_net_error_exit.html");
         SensorsDataAutoTrackHelper.loadUrl2(this, "file:///android_asset/no_net_error_exit.html");
         WebViewListener var1 = this.mWebViewListener;
         if (var1 != null) {
            var1.onPageLoadErrorPage("file:///android_asset/no_net_error_exit.html");
         }
      }

   }

   public final void loadHtmlFile(File var1) {
      if (var1 != null && var1.exists()) {
         StringBuilder var2 = new StringBuilder();
         var2.append("file://");
         var2.append(var1.getAbsolutePath());
         String var4 = var2.toString();
         String var5 = this.getClass().getSimpleName();
         Intrinsics.checkNotNullExpressionValue(var5, "this.javaClass.simpleName");
         StringBuilder var3 = new StringBuilder();
         var3.append("=======loadHtmlFile=======");
         var3.append(var4);
         L.il(var5, var3.toString());
         var5 = this.getOriginalUrl();
         if (var5 != null && Intrinsics.areEqual((Object)var5, (Object)var4)) {
            var5 = this.getClass().getSimpleName();
            Intrinsics.checkNotNullExpressionValue(var5, "this.javaClass.simpleName");
            var3 = new StringBuilder();
            var3.append("=======File===重复===");
            var3.append(var4);
            L.il(var5, var3.toString());
         } else {
            this.loadUrl(var4);
            SensorsDataAutoTrackHelper.loadUrl2(this, var4);
         }
      }

   }

   public void loadUrl(String var1) {
      Intrinsics.checkNotNullParameter(var1, "url");
      this.loadUrl(var1, (Map)(new LinkedHashMap()));
   }

   public void loadUrl(String var1, Map<String, String> var2) {
      Intrinsics.checkNotNullParameter(var1, "url");
      Intrinsics.checkNotNullParameter(var2, "additionalHttpHeaders");
      if (!this.isDestroy) {
         HashMap var4 = null;
         String var3;
         if (!StringsKt.startsWith$default(var1, "file://", false, 2, (Object)null) && !StringsKt.startsWith$default(var1, "http://", false, 2, (Object)null) && !StringsKt.startsWith$default(var1, "https://", false, 2, (Object)null) && !StringsKt.startsWith$default(var1, "javascript:", false, 2, (Object)null)) {
            StringBuilder var9 = new StringBuilder();
            var9.append("http://");
            var9.append(var1);
            var3 = var9.toString();
         } else {
            var3 = var1;
         }

         if (TPWBUtilKt.checkUrlLegality(var3)) {
            this.mLastRealUrl = var3;
            CharSequence var5 = (CharSequence)var3;
            if (!TextUtils.equals(var5, (CharSequence)"file:///android_asset/no_net_error.html") && !TextUtils.equals(var5, (CharSequence)"file:///android_asset/no_net_error_exit.html") && !StringsKt.startsWith$default(var3, "javascript:", false, 2, (Object)null)) {
               this.mLastUrl = var3;
            }

            Map var6;
            if (this.isAuthorization) {
               var4 = new HashMap();
               var6 = (Map)var4;
               var6.put("HttpType", "https");
               var6.put("authorization", TPSKV.INSTANCE.getToken());
               if (((Map)this.mHeaders).isEmpty() ^ true) {
                  var4.putAll((Map)this.mHeaders);
               }

               if (var2.isEmpty() ^ true) {
                  var4.putAll(var2);
               }

               super.loadUrl(var3, var6);
            } else {
               var6 = (Map)(new LinkedHashMap());
               if (((Map)this.mHeaders).isEmpty() ^ true) {
                  var6.putAll((Map)this.mHeaders);
               }

               if (var2.isEmpty() ^ true) {
                  var6.putAll(var2);
               }

               if (var6.isEmpty() ^ true) {
                  super.loadUrl(var3, var6);
               } else {
                  super.loadUrl(var3);
               }
            }
         } else {
            UIExtsKt.toast$default(this.getContext(), var1, 0, 2, (Object)null);
            UIExtsKt.toast$default(this.getContext(), "url is wrong", 0, 2, (Object)null);
            WebSetting var7 = this.mWebSetting;
            WebType var8 = var4;
            if (var7 != null) {
               var8 = var7.getWebType();
            }

            if (var8 == WebType.AUDIOVISUAL_GAME) {
               this.loadExitHtml();
            } else {
               this.loadErrorHtml();
            }
         }

         StringBuilder var10 = new StringBuilder();
         var10.append("loadurl = ");
         var10.append(var3);
         L.e(var10.toString());
      }

   }

   public final void openDebug() {
      if (VERSION.SDK_INT >= 19) {
         WebView.setWebContentsDebuggingEnabled(true);
      }

   }

   public final void release() {
      CommonInteraction var1 = this.mCommonInteraction;
      if (var1 != null) {
         var1.release();
      }

   }

   public final void setHeaders(HashMap<String, String> var1) {
      Intrinsics.checkNotNullParameter(var1, "headers");
      this.mHeaders = var1;
   }

   public final void setMContext(Context var1) {
      this.mContext = var1;
   }

   public final void setMWebViewListener(WebViewListener var1) {
      this.mWebViewListener = var1;
   }

   public final void setTPWebChromeClient(WebChromeClient var1) {
      Intrinsics.checkNotNullParameter(var1, "tpWebChromeClient");
      this.isCustomWebChromeClient = true;
      this.setWebChromeClient(var1);
   }

   public final void setTPWebViewClient(WebViewClient var1) {
      Intrinsics.checkNotNullParameter(var1, "tpWebViewClient");
      this.isCustomWebViewClient = true;
      this.setWebViewClient(var1);
   }

   public final void setWebAttribute(Context var1, WebSetting var2, WebViewListener var3) {
      this.mWebSetting = var2;
      this.mContext = var1;
      this.mWebViewListener = var3;
      Object var8 = null;
      WebType var10;
      if (var2 != null) {
         var10 = var2.getWebType();
      } else {
         var10 = null;
      }

      WebType var12 = var10;
      if (var10 == null) {
         var12 = WebType.WEB;
      }

      this.webType = var12;
      String var11;
      if (var2 != null) {
         var11 = var2.getGson();
      } else {
         var11 = null;
      }

      this.json = var11;
      boolean var5 = true;
      boolean var4;
      if (var2 != null && var2.getCacheMode() == -1) {
         var4 = true;
      } else {
         var4 = false;
      }

      if (var4) {
         this.getSettings().setCacheMode(2);
      }

      if (var2 != null && var2.isCache()) {
         var4 = true;
      } else {
         var4 = false;
      }

      if (var4) {
         this.fileAccess();
         this.getSettings().setRenderPriority(RenderPriority.HIGH);
         this.getSettings().setAppCacheEnabled(true);
      } else {
         if (var2 != null && var2.isFileAccess()) {
            var4 = true;
         } else {
            var4 = false;
         }

         if (var4) {
            this.fileAccess();
         }

         this.getSettings().setCacheMode(2);
      }

      WebSettings var13 = this.getSettings();
      boolean var6;
      if (var2 != null) {
         var6 = var2.isLoadWithOverviewMode();
      } else {
         var6 = true;
      }

      var13.setLoadWithOverviewMode(var6);
      var13 = this.getSettings();
      if (var2 != null) {
         var6 = var2.isSaveFormData();
      } else {
         var6 = false;
      }

      var13.setSaveFormData(var6);
      var13 = this.getSettings();
      if (var2 != null) {
         var6 = var2.isJavaScriptCanOpenWindowsAutomatically();
      } else {
         var6 = true;
      }

      var13.setJavaScriptCanOpenWindowsAutomatically(var6);
      if (AppManagerKt.getDebug()) {
         this.openDebug();
      }

      if (var2 != null && var2.isFileCache()) {
         var4 = true;
      } else {
         var4 = false;
      }

      String var16;
      if (var4) {
         this.tpWebViewClient.setCacheType(1);
         CacheExtensionConfig.addGlobalExtension("zip");
         WebViewCacheInterceptor.Builder var14 = new WebViewCacheInterceptor.Builder((Context)AppManagerKt.getApplication());
         OkHttpDns.Companion var15 = OkHttpDns.Companion;
         Application var7 = AppManagerKt.getApplication();
         Intrinsics.checkNotNull(var7);
         var14.setDns((Dns)var15.getInstance((Context)var7));
         WebViewCacheInterceptorInst.getInstance().init(var14);
      } else {
         var11 = TPSKV.INSTANCE.getAutomaticOfflineBean();
         if (StringsKt.isBlank((CharSequence)var11) ^ true) {
            AutomaticOfflineBean var17 = (AutomaticOfflineBean)JsonUtil.INSTANCE.fromJson(var11, AutomaticOfflineBean.class);
            if (var17 != null) {
               label243: {
                  if (var2 != null) {
                     var16 = var2.getUrl();
                     if (var16 != null && StringsKt.startsWith$default(var16, var17.getBaseUrl(), false, 2, (Object)null)) {
                        var4 = true;
                        break label243;
                     }
                  }

                  var4 = false;
               }

               if (var4) {
                  StringBuilder var18 = new StringBuilder();
                  var18.append(Environment.getExternalStorageDirectory().getAbsolutePath());
                  var18.append("/readapp/h5/moduleCode_");
                  var18.append(var17.getModuleCode());
                  var18.append('/');
                  var18.append(var17.getVersion());
                  loadLocalMap$default(this, var18.toString(), (String)null, 2, (Object)null);
               }
            }
         }

         WebSetting var19 = this.mWebSetting;
         if (var19 != null) {
            var10 = var19.getWebType();
         } else {
            var10 = null;
         }

         if (var10 == WebType.AUDIOVISUAL_GAME) {
            var11 = this.json;
            AudioVisualGameBean var20;
            if (var11 != null) {
               var20 = (AudioVisualGameBean)JsonUtil.INSTANCE.fromJson(var11, AudioVisualGameBean.class);
            } else {
               var20 = null;
            }

            if (var20 != null) {
               var16 = var20.getStepId();
            } else {
               var16 = null;
            }

            if (!TextUtils.isEmpty((CharSequence)var16)) {
               TPSKV var21 = TPSKV.INSTANCE;
               Intrinsics.checkNotNull(var16);
               if (var21.getPreloadResAvailable(var16)) {
                  StringBuilder var9 = new StringBuilder();
                  var9.append(TPWBUtilKt.getAVPreloadRootPath());
                  var9.append("anim_");
                  var9.append(var16);
                  var9.append('/');
                  String var22;
                  if (var20 != null) {
                     var22 = var20.getPreloadResMd5();
                  } else {
                     var22 = null;
                  }

                  var9.append(var22);
                  var9.append('/');
                  var9.append(var16);
                  var16 = var9.toString();
                  if (var20 != null) {
                     var11 = var20.getCocosPreRemoteUrl();
                  } else {
                     var11 = null;
                  }

                  this.loadLocalMap(var16, var11);
               }
            }
         }
      }

      if (var2 != null) {
         var6 = var2.isKeepScreenOn();
      } else {
         var6 = false;
      }

      this.setKeepScreenOn(var6);
      if (var2 != null && var2.isWebNetCache()) {
         var4 = true;
      } else {
         var4 = false;
      }

      if (var4) {
         this.webNetCache();
      }

      var13 = this.getSettings();
      if (var2 != null && !var2.isMediaPlaybackRequiresUserGesture()) {
         var4 = true;
      } else {
         var4 = false;
      }

      var13.setMediaPlaybackRequiresUserGesture(var4 ^ true);
      var13 = this.getSettings();
      if (var2 != null) {
         var6 = var2.isDisplayZoomControls();
      } else {
         var6 = false;
      }

      var13.setDisplayZoomControls(var6);
      var13 = this.getSettings();
      if (var2 != null) {
         var6 = var2.isDisplayZoomControls();
      } else {
         var6 = false;
      }

      var13.setSupportZoom(var6);
      var13 = this.getSettings();
      if (var2 != null) {
         var6 = var2.isDisplayZoomControls();
      } else {
         var6 = false;
      }

      var13.setBuiltInZoomControls(var6);
      if (var2 != null) {
         var11 = var2.getCacheDirPath();
      } else {
         var11 = null;
      }

      var16 = var11;
      if (var11 == null) {
         var16 = "";
      }

      if (!TextUtils.isEmpty((CharSequence)var16)) {
         File var23 = new File(var16);
         if (!var23.exists()) {
            var23.mkdirs();
         }

         this.getSettings().setDatabasePath(var16);
         this.getSettings().setAppCachePath(var16);
      }

      if (var2 != null) {
         var6 = var2.isAuthorization();
      } else {
         var6 = false;
      }

      this.isAuthorization = var6;
      var13 = this.getSettings();
      if (var2 != null && var2.isUseWideViewPort()) {
         var6 = true;
      } else {
         var6 = false;
      }

      var13.setUseWideViewPort(var6);
      if (var2 != null && var2.isHardware()) {
         var4 = true;
      } else {
         var4 = false;
      }

      if (var4) {
         if (VERSION.SDK_INT >= 19) {
            this.setLayerType(2, (Paint)null);
         } else {
            this.setLayerType(1, (Paint)null);
         }
      }

      if (var2 != null && var2.isClearCache()) {
         var4 = true;
      } else {
         var4 = false;
      }

      if (var4) {
         this.clearCache(true);
      }

      if (var2 != null && !var2.isBlockLongClick()) {
         var4 = var5;
      } else {
         var4 = false;
      }

      if (!var4) {
         this.setOnLongClickListener(TPWebView$$ExternalSyntheticLambda0.INSTANCE);
      }

      if (var2 != null) {
         var11 = var2.getJavascriptInterfaceName();
      } else {
         var11 = null;
      }

      this.createInteraction(var11);
      if (!this.isCustomWebChromeClient) {
         this.setWebChromeClient((WebChromeClient)this.tpWebChromeClient);
      }

      if (!this.isCustomWebViewClient) {
         this.setWebViewClient((WebViewClient)this.tpWebViewClient);
      }

      var11 = (String)var8;
      if (var2 != null) {
         var11 = var2.getUrl();
      }

      UtilExtsKt.notnullTo((CharSequence)var11, (Function0)(new Function0<Unit>(this, var2) {
         final WebSetting $webSetting;
         final TPWebView this$0;

         {
            this.this$0 = var1;
            this.$webSetting = var2;
         }

         public final void invoke() {
            TPWebView var1 = this.this$0;
            WebSetting var2 = this.$webSetting;
            Intrinsics.checkNotNull(var2);
            String var3 = var2.getUrl();
            Intrinsics.checkNotNullExpressionValue(var3, "webSetting!!.url");
            var1.loadUrl(var3);
            SensorsDataAutoTrackHelper.loadUrl2(var1, var3);
         }
      }));
   }

   public final void setWebView() {
      this.setupProgressBar();
      this.isDestroy = false;
      this.setVerticalScrollBarEnabled(false);
      this.getSettings().setSupportZoom(false);
      this.getSettings().setCacheMode(2);
      this.getSettings().setBuiltInZoomControls(false);
      this.getSettings().setDisplayZoomControls(false);
      this.getSettings().setLayoutAlgorithm(LayoutAlgorithm.SINGLE_COLUMN);
      this.setInitialScale(100);
      this.getSettings().setJavaScriptEnabled(true);
      this.getSettings().setJavaScriptCanOpenWindowsAutomatically(true);
      this.getSettings().setAllowFileAccess(true);
      this.getSettings().setUseWideViewPort(false);
      this.getSettings().setDefaultTextEncodingName("utf-8");
      this.getSettings().setBlockNetworkImage(false);
      this.setOnLongClickListener(TPWebView$$ExternalSyntheticLambda1.INSTANCE);
      this.getSettings().setAllowUniversalAccessFromFileURLs(true);
      if (VERSION.SDK_INT >= 21) {
         this.getSettings().setMixedContentMode(0);
      }

      createInteraction$default(this, (String)null, 1, (Object)null);
      this.setWebChromeClient((WebChromeClient)this.tpWebChromeClient);
      this.setWebViewClient((WebViewClient)this.tpWebViewClient);
      LDBus.INSTANCE.observer("web_interaction", (Function1)(new Function1<Object, Unit>(this) {
         final TPWebView this$0;

         {
            this.this$0 = var1;
         }

         public final void invoke(Object var1) {
            Intrinsics.checkNotNullParameter(var1, "it");
            ThreadManager.Companion.getINSTANCE().mainThread((Function0)(new Function0<Unit>(var1, this.this$0) {
               final Object $it;
               final TPWebView this$0;

               {
                  this.$it = var1;
                  this.this$0 = var2;
               }

               public final void invoke() {
                  if (WebInteractionType.RELOAD == this.$it) {
                     if (TextUtils.isEmpty((CharSequence)this.this$0.mLastUrl)) {
                        Context var2 = this.this$0.getContext();
                        StringBuilder var1 = new StringBuilder();
                        var1.append("mLastUrl:");
                        var1.append(this.this$0.mLastUrl);
                        UIExtsKt.toast$default(var2, var1.toString(), 0, 2, (Object)null);
                        UIExtsKt.toast$default(this.this$0.getContext(), "url is wrong", 0, 2, (Object)null);
                     } else {
                        L.dl("tp-webview", "webview 错误页面点击 刷新按钮");
                        this.this$0.goBack();
                     }
                  }

               }
            }));
         }
      }));
   }
}
