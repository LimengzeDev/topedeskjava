package com.tpln.webview.interation;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.webkit.JavascriptInterface;
import android.webkit.WebView;
import com.tpln.core.utils.LDBus;
import com.tpln.webview.listener.WebViewListener;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0016\u0018\u00002\u00020\u0001B1\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0002\u0010\nJ\n\u0010\r\u001a\u0004\u0018\u00010\u0007H\u0007J\n\u0010\u000e\u001a\u0004\u0018\u00010\u0007H\u0007J\b\u0010\u000f\u001a\u00020\u0010H\u0007J\u0014\u0010\u0011\u001a\u00020\u00102\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0007H\u0007R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0013"},
   d2 = {"Lcom/tpln/webview/interation/PaymentInteraction;", "Lcom/tpln/webview/interation/WebCommonInteraction;", "context", "Landroid/content/Context;", "webView", "Landroid/webkit/WebView;", "gson", "", "mWebViewListener", "Lcom/tpln/webview/listener/WebViewListener;", "(Landroid/content/Context;Landroid/webkit/WebView;Ljava/lang/String;Lcom/tpln/webview/listener/WebViewListener;)V", "getContext", "()Landroid/content/Context;", "getBusinessType", "getProduct", "paySuccess", "", "paySuccessV2", "product", "webview_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public class PaymentInteraction extends WebCommonInteraction {
   private final Context context;

   // $FF: synthetic method
   public static void $r8$lambda$0atd_h4q8is64jZSgxXInQ70kko(PaymentInteraction var0) {
      paySuccess$lambda-1(var0);
   }

   // $FF: synthetic method
   public static void $r8$lambda$IgEZMzsBldzHfDvjf_y0jGZvaT0(String var0) {
      paySuccessV2$lambda-2(var0);
   }

   public PaymentInteraction(Context var1, WebView var2, String var3, WebViewListener var4) {
      super(var1, var2, var3, var4);
      this.context = var1;
   }

   // $FF: synthetic method
   public PaymentInteraction(Context var1, WebView var2, String var3, WebViewListener var4, int var5, DefaultConstructorMarker var6) {
      if ((var5 & 2) != 0) {
         var2 = null;
      }

      if ((var5 & 8) != 0) {
         var4 = null;
      }

      this(var1, var2, var3, var4);
   }

   private static final void paySuccess$lambda_1/* $FF was: paySuccess$lambda-1*/(PaymentInteraction var0) {
      Intrinsics.checkNotNullParameter(var0, "this$0");
      LDBus.INSTANCE.sendSpecial("ldbus_key_pay_success", "");
      Context var1 = var0.context;
      if (var1 != null && var1 instanceof Activity) {
         ((Activity)var1).setResult(-1, new Intent());
         ((Activity)var0.context).finish();
      }

   }

   // $FF: synthetic method
   public static void paySuccessV2$default(PaymentInteraction var0, String var1, int var2, Object var3) {
      if (var3 == null) {
         if ((var2 & 1) != 0) {
            var1 = "";
         }

         var0.paySuccessV2(var1);
      } else {
         throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: paySuccessV2");
      }
   }

   private static final void paySuccessV2$lambda_2/* $FF was: paySuccessV2$lambda-2*/(String var0) {
      LDBus var2 = LDBus.INSTANCE;
      String var1 = var0;
      if (var0 == null) {
         var1 = "";
      }

      var2.sendSpecial("ldbus_key_pay_success", var1);
   }

   @JavascriptInterface
   public final String getBusinessType() {
      return CommonInteraction.getDataFromGson$default((CommonInteraction)this, "businessType", (String)null, 2, (Object)null);
   }

   public final Context getContext() {
      return this.context;
   }

   @JavascriptInterface
   public final String getProduct() {
      return CommonInteraction.getDataFromGson$default((CommonInteraction)this, "product", (String)null, 2, (Object)null);
   }

   @JavascriptInterface
   public final void paySuccess() {
      this.runOnUiThread(new PaymentInteraction$$ExternalSyntheticLambda0(this));
   }

   @JavascriptInterface
   public final void paySuccessV2(String var1) {
      this.runOnUiThread(new PaymentInteraction$$ExternalSyntheticLambda1(var1));
   }
}
