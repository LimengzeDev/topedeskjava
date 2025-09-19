package com.tpln.webview.interation;

import android.content.Context;
import android.webkit.JavascriptInterface;
import android.webkit.WebView;
import com.tpln.core.utils.LDBus;
import com.tpln.core.utils.international.InternationalConfig;
import com.tpln.webview.listener.ExtraWebViewListener;
import com.tpln.webview.listener.WebViewListener;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

@Metadata(
   d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\b\u0016\u0018\u00002\u00020\u0001B1\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0002\u0010\nJ\n\u0010\u000f\u001a\u0004\u0018\u00010\u0007H\u0017J\b\u0010\u0010\u001a\u00020\u0011H\u0007J\n\u0010\u0012\u001a\u0004\u0018\u00010\u0007H\u0017J\b\u0010\u0013\u001a\u00020\u0014H\u0007J\b\u0010\u0015\u001a\u00020\u0016H\u0007J\b\u0010\u0017\u001a\u00020\u0016H\u0007J\b\u0010\u0018\u001a\u00020\u0016H\u0007J\b\u0010\u0019\u001a\u00020\u0016H\u0007J\b\u0010\u001a\u001a\u00020\u0016H\u0007J\b\u0010\u001b\u001a\u00020\u0016H\u0007J\b\u0010\u001c\u001a\u00020\u0016H\u0017J\b\u0010\u001d\u001a\u00020\u001eH\u0017R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u001f"},
   d2 = {"Lcom/tpln/webview/interation/GameCommonInteraction;", "Lcom/tpln/webview/interation/CommonInteraction;", "context", "Landroid/content/Context;", "webView", "Landroid/webkit/WebView;", "gson", "", "mWebViewListener", "Lcom/tpln/webview/listener/WebViewListener;", "(Landroid/content/Context;Landroid/webkit/WebView;Ljava/lang/String;Lcom/tpln/webview/listener/WebViewListener;)V", "getContext", "()Landroid/content/Context;", "getGson", "()Ljava/lang/String;", "getFriendId", "getGameStatus", "", "getServiceId", "getStaySeconds", "", "onBackByAndroid", "", "onForceExitByNet", "onPause", "onResume", "onStartWnd", "onStopWnd", "openGrowthParadise", "subError", "", "webview_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public class GameCommonInteraction extends CommonInteraction {
   private final Context context;
   private final String gson;

   // $FF: synthetic method
   public static void $r8$lambda$m8VAp4NMIFpm__w7PPX0lRyxadc/* $FF was: $r8$lambda$m8VAp4NMIFpm_-w7PPX0lRyxadc*/() {
      openGrowthParadise$lambda-0();
   }

   // $FF: synthetic method
   public static void $r8$lambda$xpvljQ_nGTUFKKWuIihJWGiofqw() {
      openGrowthParadise$lambda-1();
   }

   public GameCommonInteraction(Context var1, WebView var2, String var3, WebViewListener var4) {
      super(var1, var2, var3, var4);
      this.context = var1;
      this.gson = var3;
   }

   // $FF: synthetic method
   public GameCommonInteraction(Context var1, WebView var2, String var3, WebViewListener var4, int var5, DefaultConstructorMarker var6) {
      if ((var5 & 2) != 0) {
         var2 = null;
      }

      if ((var5 & 8) != 0) {
         var4 = null;
      }

      this(var1, var2, var3, var4);
   }

   private static final void openGrowthParadise$lambda_0/* $FF was: openGrowthParadise$lambda-0*/() {
      LDBus.INSTANCE.sendSpecial("ld_bus_open_growth_boss", "");
   }

   private static final void openGrowthParadise$lambda_1/* $FF was: openGrowthParadise$lambda-1*/() {
      LDBus.INSTANCE.sendSpecial("ld_bus_key_to_change_home_fragment", "");
   }

   public final Context getContext() {
      return this.context;
   }

   @JavascriptInterface
   public String getFriendId() {
      return CommonInteraction.getDataFromGson$default((CommonInteraction)this, "friendId", (String)null, 2, (Object)null);
   }

   @JavascriptInterface
   public final int getGameStatus() {
      ExtraWebViewListener var2 = (ExtraWebViewListener)this.getMWebViewListener();
      int var1;
      if (var2 != null) {
         var1 = var2.getGameStatus();
      } else {
         var1 = -1;
      }

      return var1;
   }

   public final String getGson() {
      return this.gson;
   }

   @JavascriptInterface
   public String getServiceId() {
      return CommonInteraction.getDataFromGson$default((CommonInteraction)this, "serviceId", (String)null, 2, (Object)null);
   }

   @JavascriptInterface
   public final long getStaySeconds() {
      ExtraWebViewListener var3 = (ExtraWebViewListener)this.getMWebViewListener();
      long var1;
      if (var3 != null) {
         var1 = var3.getStaySeconds();
      } else {
         var1 = 0L;
      }

      return var1;
   }

   @JavascriptInterface
   public final void onBackByAndroid() {
   }

   @JavascriptInterface
   public final void onForceExitByNet() {
   }

   @JavascriptInterface
   public final void onPause() {
   }

   @JavascriptInterface
   public final void onResume() {
   }

   @JavascriptInterface
   public final void onStartWnd() {
   }

   @JavascriptInterface
   public final void onStopWnd() {
   }

   @JavascriptInterface
   public void openGrowthParadise() {
      this.runOnUiThread(GameCommonInteraction$$ExternalSyntheticLambda0.INSTANCE);
      this.runOnUiThread(GameCommonInteraction$$ExternalSyntheticLambda1.INSTANCE);
   }

   @JavascriptInterface
   public boolean subError() {
      return InternationalConfig.getStatus("errorCorrection");
   }
}
