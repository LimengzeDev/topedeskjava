package com.tpln.webview.interation;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.webkit.JavascriptInterface;
import android.webkit.WebView;
import com.alibaba.android.arouter.launcher.ARouter;
import com.tpln.core.router.provider.IEtpMatchProvider;
import com.tpln.core.router.provider.StatisticService;
import com.tpln.core.storage.TPSKV;
import com.tpln.core.utils.international.InternationalConfig;
import com.tpln.webview.R;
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
   d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\b\b\u0016\u0018\u00002\u00020\u0001B1\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0002\u0010\nJ\n\u0010\u0013\u001a\u0004\u0018\u00010\u0007H\u0007J\n\u0010\u0014\u001a\u0004\u0018\u00010\u0007H\u0007J\b\u0010\u0015\u001a\u00020\u0007H\u0007J\b\u0010\u0016\u001a\u00020\u0017H\u0007J\b\u0010\u0018\u001a\u00020\fH\u0007J \u0010\u0019\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u00072\u0006\u0010\u001b\u001a\u00020\u00072\u0006\u0010\u001c\u001a\u00020\u0007H\u0007J\u0018\u0010\u001d\u001a\u00020\u00172\u0006\u0010\u001b\u001a\u00020\u00072\u0006\u0010\u001c\u001a\u00020\u0007H\u0007J\b\u0010\u001e\u001a\u00020\u0017H\u0007J\u0010\u0010\u001f\u001a\u00020\u00172\u0006\u0010 \u001a\u00020\fH\u0007J*\u0010!\u001a\u00020\u00172\u0006\u0010\"\u001a\u00020\u00072\u0006\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020\u00072\b\u0010&\u001a\u0004\u0018\u00010\u0007H\u0007J\b\u0010'\u001a\u00020\fH\u0007J\b\u0010(\u001a\u00020\fH\u0007J\b\u0010)\u001a\u00020\u0017H\u0007J\b\u0010*\u001a\u00020\u0017H\u0007J\b\u0010+\u001a\u00020\u0017H\u0007R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u001d\u0010\r\u001a\u0004\u0018\u00010\u000e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u000f\u0010\u0010¨\u0006,"},
   d2 = {"Lcom/tpln/webview/interation/ETPGameCommonInteraction;", "Lcom/tpln/webview/interation/GameCommonInteraction;", "mContext", "Landroid/content/Context;", "webView", "Landroid/webkit/WebView;", "gson", "", "mWebViewListener", "Lcom/tpln/webview/listener/WebViewListener;", "(Landroid/content/Context;Landroid/webkit/WebView;Ljava/lang/String;Lcom/tpln/webview/listener/WebViewListener;)V", "isGoToHome", "", "metpMathProvider", "Lcom/tpln/core/router/provider/IEtpMatchProvider;", "getMetpMathProvider", "()Lcom/tpln/core/router/provider/IEtpMatchProvider;", "metpMathProvider$delegate", "Lkotlin/Lazy;", "getChapterId", "getPlayerId", "getSourceType", "isGameOver", "", "isNext", "openETPVideo", "isFrom", "url", "title", "openTalentShowH5Voice", "returnAchievement", "setBackEnable", "enable", "showReportDialog", "objectID", "sentenceIndex", "", "status", "sentenceContent", "switchStatus", "switchVideo", "toDubBook", "toDubMain", "toDubVideo", "webview_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public class ETPGameCommonInteraction extends GameCommonInteraction {
   private boolean isGoToHome;
   private final Lazy metpMathProvider$delegate;

   // $FF: synthetic method
   public static void $r8$lambda$ImTXzWAtosO4HefYt_PPP6qzEKg/* $FF was: $r8$lambda$ImTXzWAtosO4HefYt-PPP6qzEKg*/(String var0, int var1, String var2, String var3, ETPGameCommonInteraction var4) {
      showReportDialog$lambda-2(var0, var1, var2, var3, var4);
   }

   // $FF: synthetic method
   public static void $r8$lambda$NA1FSZes3hv0D4PENtQeRnJz_nw/* $FF was: $r8$lambda$NA1FSZes3hv0D4PENtQeRnJz-nw*/(String var0, ETPGameCommonInteraction var1, String var2, String var3) {
      openETPVideo$lambda-1(var0, var1, var2, var3);
   }

   // $FF: synthetic method
   public static void $r8$lambda$W2yR6ndJzcnFZYxCDqv9JYwKfe0(ETPGameCommonInteraction var0) {
      toDubBook$lambda-3(var0);
   }

   // $FF: synthetic method
   public static void $r8$lambda$fImxLPDnWD2OiVIvZqfgJMbXQyY(ETPGameCommonInteraction var0) {
      toDubVideo$lambda-4(var0);
   }

   // $FF: synthetic method
   public static void $r8$lambda$o0icJC9gJrGyEnKAjk3kSrih5zU(ETPGameCommonInteraction var0, String var1, String var2) {
      openTalentShowH5Voice$lambda-0(var0, var1, var2);
   }

   // $FF: synthetic method
   public static void $r8$lambda$sZsOkQ1mcBTl_yvX56eqthqKFDk/* $FF was: $r8$lambda$sZsOkQ1mcBTl-yvX56eqthqKFDk*/(ETPGameCommonInteraction var0) {
      toDubMain$lambda-5(var0);
   }

   // $FF: synthetic method
   public static void $r8$lambda$xi2b7TApPf2tfsO501ErsUeNVBQ(ETPGameCommonInteraction var0) {
      returnAchievement$lambda-6(var0);
   }

   public ETPGameCommonInteraction(Context var1, WebView var2, String var3, WebViewListener var4) {
      super(var1, var2, var3, var4);
      this.metpMathProvider$delegate = LazyKt.lazy((Function0)null.INSTANCE);
   }

   // $FF: synthetic method
   public ETPGameCommonInteraction(Context var1, WebView var2, String var3, WebViewListener var4, int var5, DefaultConstructorMarker var6) {
      if ((var5 & 2) != 0) {
         var2 = null;
      }

      if ((var5 & 8) != 0) {
         var4 = null;
      }

      this(var1, var2, var3, var4);
   }

   private final IEtpMatchProvider getMetpMathProvider() {
      return (IEtpMatchProvider)this.metpMathProvider$delegate.getValue();
   }

   private static final void openETPVideo$lambda_1/* $FF was: openETPVideo$lambda-1*/(String var0, ETPGameCommonInteraction var1, String var2, String var3) {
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

   private static final void openTalentShowH5Voice$lambda_0/* $FF was: openTalentShowH5Voice$lambda-0*/(ETPGameCommonInteraction var0, String var1, String var2) {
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

   private static final void returnAchievement$lambda_6/* $FF was: returnAchievement$lambda-6*/(ETPGameCommonInteraction var0) {
      Intrinsics.checkNotNullParameter(var0, "this$0");
      ExtraWebViewListener var1 = (ExtraWebViewListener)var0.getMWebViewListener();
      if (var1 != null) {
         var1.returnAchievement();
      }

   }

   private static final void showReportDialog$lambda_2/* $FF was: showReportDialog$lambda-2*/(String var0, int var1, String var2, String var3, ETPGameCommonInteraction var4) {
      Intrinsics.checkNotNullParameter(var0, "$objectID");
      Intrinsics.checkNotNullParameter(var2, "$status");
      Intrinsics.checkNotNullParameter(var4, "this$0");
      Bundle var5 = new Bundle();
      var5.putString("kind", "1");
      var5.putString("type", "3");
      StringBuilder var6 = new StringBuilder();
      var6.append(var0);
      var6.append("");
      var5.putString("objectID", var6.toString());
      StringBuilder var7 = new StringBuilder();
      var7.append(var1);
      var7.append("");
      var5.putString("sentenceIndex", var7.toString());
      var7 = new StringBuilder();
      var7.append("");
      var7.append(var2);
      var5.putString("status", var7.toString());
      var5.putString("sentenceContent", var3);
      ARouter.getInstance().build("/error/activity").with(var5).withTransition(R.anim.anim_enter, R.anim.anim_exit).navigation(var4.getContext());
   }

   private static final void toDubBook$lambda_3/* $FF was: toDubBook$lambda-3*/(ETPGameCommonInteraction var0) {
      Intrinsics.checkNotNullParameter(var0, "this$0");
      IEtpMatchProvider var1 = var0.getMetpMathProvider();
      if (var1 != null) {
         Context var2 = var0.getContext();
         Objects.requireNonNull(var2, "null cannot be cast to non-null type android.app.Activity");
         var1.toDubBook((Activity)var2);
      }

   }

   private static final void toDubMain$lambda_5/* $FF was: toDubMain$lambda-5*/(ETPGameCommonInteraction var0) {
      Intrinsics.checkNotNullParameter(var0, "this$0");
      IEtpMatchProvider var1 = var0.getMetpMathProvider();
      if (var1 != null) {
         Context var2 = var0.getContext();
         Objects.requireNonNull(var2, "null cannot be cast to non-null type android.app.Activity");
         var1.toDubMain((Activity)var2);
      }

   }

   private static final void toDubVideo$lambda_4/* $FF was: toDubVideo$lambda-4*/(ETPGameCommonInteraction var0) {
      Intrinsics.checkNotNullParameter(var0, "this$0");
      IEtpMatchProvider var1 = var0.getMetpMathProvider();
      if (var1 != null) {
         Context var2 = var0.getContext();
         Objects.requireNonNull(var2, "null cannot be cast to non-null type android.app.Activity");
         var1.toDubVideo((Activity)var2);
      }

   }

   @JavascriptInterface
   public final String getChapterId() {
      return CommonInteraction.getDataFromGson$default((CommonInteraction)this, "chapterId", (String)null, 2, (Object)null);
   }

   @JavascriptInterface
   public final String getPlayerId() {
      return CommonInteraction.getDataFromGson$default((CommonInteraction)this, "playerId", (String)null, 2, (Object)null);
   }

   @JavascriptInterface
   public final String getSourceType() {
      String var2 = CommonInteraction.getDataFromGson$default((CommonInteraction)this, "sourceType", (String)null, 2, (Object)null);
      String var1 = var2;
      if (var2 == null) {
         var1 = "1";
      }

      return var1;
   }

   @JavascriptInterface
   public final void isGameOver() {
      if (this.isFromRecommend() && this.getRecommendMode() == 0) {
         StatisticService var1 = this.getMStatisticService();
         Intrinsics.checkNotNull(var1);
         this.isGoToHome = var1.isNeedToGoHome(2, TPSKV.INSTANCE.getStudentId());
      }

   }

   @JavascriptInterface
   public final boolean isNext() {
      boolean var4 = this.isFromRecommend();
      boolean var2 = false;
      boolean var3 = false;
      boolean var1 = var2;
      if (var4) {
         var1 = var2;
         if (this.getRecommendMode() == 0) {
            if (this.isGoToHome) {
               var1 = true;
            } else {
               StatisticService var5 = this.getMStatisticService();
               var2 = var3;
               if (var5 != null) {
                  var2 = var5.isTimeAllowToGoHome(2, TPSKV.INSTANCE.getStudentId());
               }

               var1 = var2;
               if (!var2) {
                  this.toRecommend();
                  var1 = var2;
               }
            }
         }
      }

      return var1;
   }

   @JavascriptInterface
   public final void openETPVideo(String var1, String var2, String var3) {
      Intrinsics.checkNotNullParameter(var1, "isFrom");
      Intrinsics.checkNotNullParameter(var2, "url");
      Intrinsics.checkNotNullParameter(var3, "title");
      this.runOnUiThread(new ETPGameCommonInteraction$$ExternalSyntheticLambda6(var1, this, var2, var3));
   }

   @JavascriptInterface
   public final void openTalentShowH5Voice(String var1, String var2) {
      Intrinsics.checkNotNullParameter(var1, "url");
      Intrinsics.checkNotNullParameter(var2, "title");
      this.runOnUiThread(new ETPGameCommonInteraction$$ExternalSyntheticLambda4(this, var1, var2));
   }

   @JavascriptInterface
   public final void returnAchievement() {
      this.runOnUiThread(new ETPGameCommonInteraction$$ExternalSyntheticLambda3(this));
   }

   @JavascriptInterface
   public final void setBackEnable(boolean var1) {
      ExtraWebViewListener var2 = (ExtraWebViewListener)this.getMWebViewListener();
      if (var2 != null) {
         var2.setBackEnable(var1);
      }

   }

   @JavascriptInterface
   public final void showReportDialog(String var1, int var2, String var3, String var4) {
      Intrinsics.checkNotNullParameter(var1, "objectID");
      Intrinsics.checkNotNullParameter(var3, "status");
      this.runOnUiThread(new ETPGameCommonInteraction$$ExternalSyntheticLambda5(var1, var2, var3, var4, this));
   }

   @JavascriptInterface
   public final boolean switchStatus() {
      return InternationalConfig.getStatus("etpVideoAndAudio");
   }

   @JavascriptInterface
   public final boolean switchVideo() {
      return InternationalConfig.getStatus("oral");
   }

   @JavascriptInterface
   public final void toDubBook() {
      this.runOnUiThread(new ETPGameCommonInteraction$$ExternalSyntheticLambda0(this));
   }

   @JavascriptInterface
   public final void toDubMain() {
      this.runOnUiThread(new ETPGameCommonInteraction$$ExternalSyntheticLambda2(this));
   }

   @JavascriptInterface
   public final void toDubVideo() {
      this.runOnUiThread(new ETPGameCommonInteraction$$ExternalSyntheticLambda1(this));
   }
}
