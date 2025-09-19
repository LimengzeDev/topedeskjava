package com.tpln.webview.interation;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.webkit.JavascriptInterface;
import android.webkit.WebView;
import com.tpln.core.router.provider.IEtpMatchProvider;
import com.tpln.webview.WebViewLandscapeActivity;
import com.tpln.webview.listener.ExtraWebViewListener;
import com.tpln.webview.listener.WebViewListener;
import java.util.Objects;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\n\b\u0016\u0018\u00002\u00020\u0001B1\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0002\u0010\nJ&\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u00072\b\u0010\u0014\u001a\u0004\u0018\u00010\u00072\b\u0010\u0015\u001a\u0004\u0018\u00010\u0007H\u0007J \u0010\u0016\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u0007H\u0007J\u0010\u0010\u0017\u001a\u00020\u00122\u0006\u0010\u0018\u001a\u00020\u0007H\u0007J\u0018\u0010\u0019\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u0007H\u0007J\u0012\u0010\u001a\u001a\u00020\u00122\b\u0010\u001b\u001a\u0004\u0018\u00010\u0007H\u0007R\u001d\u0010\u000b\u001a\u0004\u0018\u00010\f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\r\u0010\u000e¨\u0006\u001c"},
   d2 = {"Lcom/tpln/webview/interation/OperatingeCommonInteraction;", "Lcom/tpln/webview/interation/GameCommonInteraction;", "mContext", "Landroid/content/Context;", "webView", "Landroid/webkit/WebView;", "gson", "", "mWebViewListener", "Lcom/tpln/webview/listener/WebViewListener;", "(Landroid/content/Context;Landroid/webkit/WebView;Ljava/lang/String;Lcom/tpln/webview/listener/WebViewListener;)V", "metpMathProvider", "Lcom/tpln/core/router/provider/IEtpMatchProvider;", "getMetpMathProvider", "()Lcom/tpln/core/router/provider/IEtpMatchProvider;", "metpMathProvider$delegate", "Lkotlin/Lazy;", "clickLookVideo", "", "isFrom", "url", "title", "openETPVideo", "openRace", "gameUrl", "openTalentShowH5Voice", "setPageTitle", "pageTitle", "webview_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public class OperatingeCommonInteraction extends GameCommonInteraction {
   private final Lazy metpMathProvider$delegate;

   // $FF: synthetic method
   public static void $r8$lambda$8PUBL38GkvZjEFa2ovR67qfFQ9M(OperatingeCommonInteraction var0, String var1) {
      openRace$lambda-6(var0, var1);
   }

   // $FF: synthetic method
   public static void $r8$lambda$EMCyHVZcjM_GIiedU4c8W_FV9e0/* $FF was: $r8$lambda$EMCyHVZcjM-GIiedU4c8W-FV9e0*/(OperatingeCommonInteraction var0, String var1) {
      setPageTitle$lambda-4$lambda-3(var0, var1);
   }

   // $FF: synthetic method
   public static void $r8$lambda$H0MJzuMIMX6ex6Ij52wRAYmVcws(OperatingeCommonInteraction var0, String var1) {
      openRace$lambda-6$lambda-5(var0, var1);
   }

   // $FF: synthetic method
   public static void $r8$lambda$KYFvg0zb_mXhoahzhAflvVgVSyM/* $FF was: $r8$lambda$KYFvg0zb-mXhoahzhAflvVgVSyM*/(OperatingeCommonInteraction var0, String var1, String var2) {
      openTalentShowH5Voice$lambda-1(var0, var1, var2);
   }

   // $FF: synthetic method
   public static void $r8$lambda$_8hpiIH_XSy8yg8qr34Ar_Pzhfk/* $FF was: $r8$lambda$_8hpiIH-XSy8yg8qr34Ar_Pzhfk*/(OperatingeCommonInteraction var0, String var1) {
      setPageTitle$lambda-4(var0, var1);
   }

   // $FF: synthetic method
   public static void $r8$lambda$aupwnqPfpvwsfBb5RI9UjOyPq2o(OperatingeCommonInteraction var0, String var1, String var2, String var3) {
      clickLookVideo$lambda-2(var0, var1, var2, var3);
   }

   // $FF: synthetic method
   public static void $r8$lambda$eFydhRYSN4waCl9_Db9_uwnn3TA(String var0, OperatingeCommonInteraction var1, String var2, String var3) {
      openETPVideo$lambda-0(var0, var1, var2, var3);
   }

   public OperatingeCommonInteraction(Context var1, WebView var2, String var3, WebViewListener var4) {
      super(var1, var2, var3, var4);
      this.metpMathProvider$delegate = LazyKt.lazy((Function0)null.INSTANCE);
   }

   // $FF: synthetic method
   public OperatingeCommonInteraction(Context var1, WebView var2, String var3, WebViewListener var4, int var5, DefaultConstructorMarker var6) {
      if ((var5 & 2) != 0) {
         var2 = null;
      }

      if ((var5 & 8) != 0) {
         var4 = null;
      }

      this(var1, var2, var3, var4);
   }

   private static final void clickLookVideo$lambda_2/* $FF was: clickLookVideo$lambda-2*/(OperatingeCommonInteraction var0, String var1, String var2, String var3) {
      Intrinsics.checkNotNullParameter(var0, "this$0");
      if (var0.getContext() instanceof Activity) {
         CharSequence var4 = (CharSequence)var1;
         if (!TextUtils.equals(var4, (CharSequence)"1") && !TextUtils.equals(var4, (CharSequence)"2")) {
            var1 = var2;
            if (var2 == null) {
               var1 = "";
            }

            var2 = var3;
            if (var3 == null) {
               var2 = "";
            }

            var0.openTalentShowH5Voice(var1, var2);
         } else {
            String var5 = var1;
            if (var1 == null) {
               var5 = "";
            }

            var1 = var2;
            if (var2 == null) {
               var1 = "";
            }

            var2 = var3;
            if (var3 == null) {
               var2 = "";
            }

            var0.openETPVideo(var5, var1, var2);
         }
      }

   }

   private final IEtpMatchProvider getMetpMathProvider() {
      return (IEtpMatchProvider)this.metpMathProvider$delegate.getValue();
   }

   private static final void openETPVideo$lambda_0/* $FF was: openETPVideo$lambda-0*/(String var0, OperatingeCommonInteraction var1, String var2, String var3) {
      Intrinsics.checkNotNullParameter(var0, "$isFrom");
      Intrinsics.checkNotNullParameter(var1, "this$0");
      Intrinsics.checkNotNullParameter(var2, "$url");
      Intrinsics.checkNotNullParameter(var3, "$title");
      if (Intrinsics.areEqual((Object)var0, (Object)"1") || Intrinsics.areEqual((Object)var0, (Object)"2")) {
         IEtpMatchProvider var4 = var1.getMetpMathProvider();
         if (var4 != null) {
            Context var5 = var1.getContext();
            Objects.requireNonNull(var5, "null cannot be cast to non-null type android.app.Activity");
            var4.openVideo((Activity)var5, var0, var2, var3);
         }
      }

   }

   private static final void openRace$lambda_6/* $FF was: openRace$lambda-6*/(OperatingeCommonInteraction var0, String var1) {
      Intrinsics.checkNotNullParameter(var0, "this$0");
      Intrinsics.checkNotNullParameter(var1, "$gameUrl");
      IEtpMatchProvider var2 = var0.getMetpMathProvider();
      if (var2 != null) {
         var2.openRace(var1, "");
      }

      if (var0.getContext() instanceof WebViewLandscapeActivity && var0.getContext() instanceof ExtraWebViewListener) {
         ((WebViewLandscapeActivity)var0.getContext()).runOnUiThread(new OperatingeCommonInteraction$$ExternalSyntheticLambda2(var0, var1));
      }

   }

   private static final void openRace$lambda_6$lambda_5/* $FF was: openRace$lambda-6$lambda-5*/(OperatingeCommonInteraction var0, String var1) {
      Intrinsics.checkNotNullParameter(var0, "this$0");
      Intrinsics.checkNotNullParameter(var1, "$gameUrl");
      ((WebViewLandscapeActivity)var0.getContext()).onOpenRace(var1);
   }

   private static final void openTalentShowH5Voice$lambda_1/* $FF was: openTalentShowH5Voice$lambda-1*/(OperatingeCommonInteraction var0, String var1, String var2) {
      Intrinsics.checkNotNullParameter(var0, "this$0");
      Intrinsics.checkNotNullParameter(var1, "$url");
      Intrinsics.checkNotNullParameter(var2, "$title");
      IEtpMatchProvider var3 = var0.getMetpMathProvider();
      if (var3 != null) {
         Context var4 = var0.getContext();
         Objects.requireNonNull(var4, "null cannot be cast to non-null type android.app.Activity");
         var3.openTalentShowH5Voice((Activity)var4, var1, var2);
      }

   }

   private static final void setPageTitle$lambda_4/* $FF was: setPageTitle$lambda-4*/(OperatingeCommonInteraction var0, String var1) {
      Intrinsics.checkNotNullParameter(var0, "this$0");
      if (var0.getContext() instanceof WebViewLandscapeActivity && !TextUtils.isEmpty((CharSequence)var1)) {
         ((WebViewLandscapeActivity)var0.getContext()).runOnUiThread(new OperatingeCommonInteraction$$ExternalSyntheticLambda1(var0, var1));
      }

   }

   private static final void setPageTitle$lambda_4$lambda_3/* $FF was: setPageTitle$lambda-4$lambda-3*/(OperatingeCommonInteraction var0, String var1) {
      Intrinsics.checkNotNullParameter(var0, "this$0");
      ((WebViewLandscapeActivity)var0.getContext()).hideHeader(true);
      ((WebViewLandscapeActivity)var0.getContext()).updateTitleText(var1);
   }

   @JavascriptInterface
   public final void clickLookVideo(String var1, String var2, String var3) {
      this.runOnUiThread(new OperatingeCommonInteraction$$ExternalSyntheticLambda5(this, var1, var2, var3));
   }

   @JavascriptInterface
   public final void openETPVideo(String var1, String var2, String var3) {
      Intrinsics.checkNotNullParameter(var1, "isFrom");
      Intrinsics.checkNotNullParameter(var2, "url");
      Intrinsics.checkNotNullParameter(var3, "title");
      this.runOnUiThread(new OperatingeCommonInteraction$$ExternalSyntheticLambda6(var1, this, var2, var3));
   }

   @JavascriptInterface
   public final void openRace(String var1) {
      Intrinsics.checkNotNullParameter(var1, "gameUrl");
      this.runOnUiThread(new OperatingeCommonInteraction$$ExternalSyntheticLambda0(this, var1));
   }

   @JavascriptInterface
   public final void openTalentShowH5Voice(String var1, String var2) {
      Intrinsics.checkNotNullParameter(var1, "url");
      Intrinsics.checkNotNullParameter(var2, "title");
      this.runOnUiThread(new OperatingeCommonInteraction$$ExternalSyntheticLambda4(this, var1, var2));
   }

   @JavascriptInterface
   public final void setPageTitle(String var1) {
      this.runOnUiThread(new OperatingeCommonInteraction$$ExternalSyntheticLambda3(this, var1));
   }
}
