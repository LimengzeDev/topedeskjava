package com.tpln.clauncher.activity;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.http.SslError;
import android.view.View;
import android.webkit.JavascriptInterface;
import android.webkit.SslErrorHandler;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceRequest;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.ImageView;
import com.sensorsdata.analytics.android.sdk.SensorsDataAutoTrackHelper;
import com.tpln.clauncher.databinding.ActivityContactAiBinding;
import com.tpln.core.exts.ViewKt;
import com.tpln.core.storage.TPSKV;
import com.tpln.mvvm.activity.StateLessActivity;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\u0018\u0000 \u000b2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002\n\u000bB\u0005¢\u0006\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0016J\b\u0010\u0006\u001a\u00020\u0007H\u0016J\b\u0010\b\u001a\u00020\u0007H\u0016J\b\u0010\t\u001a\u00020\u0007H\u0016¨\u0006\f"},
   d2 = {"Lcom/tpln/clauncher/activity/ContactAIActivity;", "Lcom/tpln/mvvm/activity/StateLessActivity;", "Lcom/tpln/clauncher/databinding/ActivityContactAiBinding;", "()V", "getLayoutId", "", "initData", "", "initObserve", "initView", "CommonInteraction", "Companion", "app_tclRelease"},
   k = 1,
   mv = {1, 7, 1},
   xi = 48
)
public final class ContactAIActivity extends StateLessActivity<ActivityContactAiBinding> {
   public static final Companion Companion = new Companion((DefaultConstructorMarker)null);
   private static final String INTENT_AI_URL = "intent_ai_url";

   public int getLayoutId() {
      return 2131492904;
   }

   public void initData() {
      WebSettings var1 = ((ActivityContactAiBinding)this.getBinding()).webView.getSettings();
      Intrinsics.checkNotNullExpressionValue(var1, "binding.webView.settings");
      var1.setSupportZoom(false);
      var1.setJavaScriptEnabled(true);
      ((ActivityContactAiBinding)this.getBinding()).webView.addJavascriptInterface(new CommonInteraction(this), "commInteract");
      ((ActivityContactAiBinding)this.getBinding()).webView.setWebChromeClient(new WebChromeClient());
      ((ActivityContactAiBinding)this.getBinding()).webView.setWebViewClient((WebViewClient)(new WebViewClient() {
         public void onReceivedSslError(WebView var1, SslErrorHandler var2, SslError var3) {
            Intrinsics.checkNotNullParameter(var1, "view");
            Intrinsics.checkNotNullParameter(var2, "handler");
            Intrinsics.checkNotNullParameter(var3, "error");
            var2.proceed();
         }

         public boolean shouldOverrideUrlLoading(WebView var1, WebResourceRequest var2) {
            return super.shouldOverrideUrlLoading(var1, var2);
         }
      }));
      String var3 = this.getIntent().getStringExtra("intent_ai_url");
      if (var3 != null) {
         WebView var2 = ((ActivityContactAiBinding)this.getBinding()).webView;
         var2.loadUrl(var3);
         SensorsDataAutoTrackHelper.loadUrl2(var2, var3);
      }

   }

   public void initObserve() {
   }

   public void initView() {
      ViewKt.clickDelay$default((View)((ActivityContactAiBinding)this.getBinding()).ivBack, (Function1)(new Function1<ImageView, Unit>(this) {
         final ContactAIActivity this$0;

         {
            this.this$0 = var1;
         }

         public final void invoke(ImageView var1) {
            Intrinsics.checkNotNullParameter(var1, "it");
            this.this$0.finish();
         }
      }), 0, 0, false, 14, (Object)null);
   }

   @Metadata(
      d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0007J\b\u0010\u0005\u001a\u00020\u0004H\u0007J\b\u0010\u0006\u001a\u00020\u0004H\u0007J\b\u0010\u0007\u001a\u00020\bH\u0007J\b\u0010\t\u001a\u00020\u0004H\u0007J\b\u0010\n\u001a\u00020\u0004H\u0007J\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u0004H\u0007¨\u0006\u000e"},
      d2 = {"Lcom/tpln/clauncher/activity/ContactAIActivity$CommonInteraction;", "", "(Lcom/tpln/clauncher/activity/ContactAIActivity;)V", "getCountryCode", "", "getCurrentLanguage", "getPortraitUrl", "getSource", "", "getStudentId", "getToken", "setTitle", "", "title", "app_tclRelease"},
      k = 1,
      mv = {1, 7, 1},
      xi = 48
   )
   public final class CommonInteraction {
      final ContactAIActivity this$0;

      // $FF: synthetic method
      public static void $r8$lambda$dTD_k1iSrFUCm_015ThKyRibRmE/* $FF was: $r8$lambda$dTD-k1iSrFUCm_015ThKyRibRmE*/(ContactAIActivity var0, String var1) {
         setTitle$lambda$0(var0, var1);
      }

      public CommonInteraction(ContactAIActivity var1) {
         this.this$0 = var1;
      }

      private static final void setTitle$lambda$0(ContactAIActivity var0, String var1) {
         Intrinsics.checkNotNullParameter(var0, "this$0");
         Intrinsics.checkNotNullParameter(var1, "$title");
         ((ActivityContactAiBinding)var0.getBinding()).tvTitle.setText((CharSequence)var1);
      }

      @JavascriptInterface
      public final String getCountryCode() {
         return TPSKV.INSTANCE.getCountryCode();
      }

      @JavascriptInterface
      public final String getCurrentLanguage() {
         return TPSKV.INSTANCE.getLanguage();
      }

      @JavascriptInterface
      public final String getPortraitUrl() {
         return TPSKV.INSTANCE.getPortraitUrl();
      }

      @JavascriptInterface
      public final int getSource() {
         return 2;
      }

      @JavascriptInterface
      public final String getStudentId() {
         return TPSKV.INSTANCE.getStudentId();
      }

      @JavascriptInterface
      public final String getToken() {
         return TPSKV.INSTANCE.getToken();
      }

      @JavascriptInterface
      public final void setTitle(String var1) {
         Intrinsics.checkNotNullParameter(var1, "title");
         ContactAIActivity var2 = this.this$0;
         var2.runOnUiThread(new ContactAIActivity$CommonInteraction$$ExternalSyntheticLambda0(var2, var1));
      }
   }

   @Metadata(
      d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0016\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0004R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\n"},
      d2 = {"Lcom/tpln/clauncher/activity/ContactAIActivity$Companion;", "", "()V", "INTENT_AI_URL", "", "start", "", "a", "Landroid/app/Activity;", "url", "app_tclRelease"},
      k = 1,
      mv = {1, 7, 1},
      xi = 48
   )
   public static final class Companion {
      private Companion() {
      }

      // $FF: synthetic method
      public Companion(DefaultConstructorMarker var1) {
         this();
      }

      public final void start(Activity var1, String var2) {
         Intrinsics.checkNotNullParameter(var1, "a");
         Intrinsics.checkNotNullParameter(var2, "url");
         Intent var3 = new Intent((Context)var1, ContactAIActivity.class);
         var3.putExtra("intent_ai_url", var2);
         var1.startActivity(var3);
      }
   }
}
