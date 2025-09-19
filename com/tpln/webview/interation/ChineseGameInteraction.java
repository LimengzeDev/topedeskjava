package com.tpln.webview.interation;

import android.content.Context;
import android.webkit.JavascriptInterface;
import android.webkit.WebView;
import com.tpln.core.router.provider.EngineResultCallback;
import com.tpln.core.router.provider.IXsProvider;
import com.tpln.core.storage.TPS;
import com.tpln.core.storage.TPSKV;
import com.tpln.crossprocess.FilmPlayProvider;
import com.tpln.crossprocess.StartActivityProvider;
import com.tpln.webview.listener.WebViewListener;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0016\u0018\u00002\u00020\u0001B1\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0002\u0010\nJ\b\u0010\"\u001a\u00020\u0007H\u0007J\b\u0010#\u001a\u00020\u0007H\u0007J\b\u0010$\u001a\u00020\u0007H\u0007J\b\u0010%\u001a\u00020&H\u0016J\b\u0010'\u001a\u00020&H\u0007J\u0018\u0010(\u001a\u00020&2\u0006\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020*H\u0007J\u0012\u0010,\u001a\u00020&2\b\u0010-\u001a\u0004\u0018\u00010\u0007H\u0007J\u0010\u0010.\u001a\u00020&2\u0006\u0010/\u001a\u00020\u0007H\u0007J \u00100\u001a\u00020&2\u0006\u00101\u001a\u00020\u00072\u0006\u00102\u001a\u00020\u00072\u0006\u00103\u001a\u00020\u0007H\u0007J\u0010\u00104\u001a\u00020&2\u0006\u00105\u001a\u00020\u0007H\u0007J\u001a\u00104\u001a\u00020&2\u0006\u00105\u001a\u00020\u00072\b\b\u0002\u00106\u001a\u000207H\u0007J\b\u00108\u001a\u00020&H\u0007J\b\u00109\u001a\u00020&H\u0007R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0011\u001a\u0004\u0018\u00010\u00128FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0013\u0010\u0014R\u001d\u0010\u0017\u001a\u0004\u0018\u00010\u00188BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001b\u0010\u0016\u001a\u0004\b\u0019\u0010\u001aR\u001d\u0010\u001c\u001a\u0004\u0018\u00010\u001d8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b \u0010\u0016\u001a\u0004\b\u001e\u0010\u001fR\u0010\u0010!\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006:"},
   d2 = {"Lcom/tpln/webview/interation/ChineseGameInteraction;", "Lcom/tpln/webview/interation/WebCommonInteraction;", "context", "Landroid/content/Context;", "webView", "Landroid/webkit/WebView;", "gson", "", "mWebViewListener", "Lcom/tpln/webview/listener/WebViewListener;", "(Landroid/content/Context;Landroid/webkit/WebView;Ljava/lang/String;Lcom/tpln/webview/listener/WebViewListener;)V", "callback", "Lcom/tpln/core/router/provider/EngineResultCallback;", "getCallback", "()Lcom/tpln/core/router/provider/EngineResultCallback;", "setCallback", "(Lcom/tpln/core/router/provider/EngineResultCallback;)V", "iXsProvider", "Lcom/tpln/core/router/provider/IXsProvider;", "getIXsProvider", "()Lcom/tpln/core/router/provider/IXsProvider;", "iXsProvider$delegate", "Lkotlin/Lazy;", "mFilmPlayProvider", "Lcom/tpln/crossprocess/FilmPlayProvider;", "getMFilmPlayProvider", "()Lcom/tpln/crossprocess/FilmPlayProvider;", "mFilmPlayProvider$delegate", "mStartActivityProvider", "Lcom/tpln/crossprocess/StartActivityProvider;", "getMStartActivityProvider", "()Lcom/tpln/crossprocess/StartActivityProvider;", "mStartActivityProvider$delegate", "mXsEngineResultType", "getAgeStage", "getAppId", "getLoginName", "release", "", "releaseXsEngine", "setVadTime", "frontVadTime", "", "backVadTime", "setXsEngineResultType", "type", "startActivity", "paramsData", "startFilmPlayActivity", "seasonId", "episodeIndex", "episodeId", "startXsEngine", "content", "enableRealTimeMode", "", "stopEvaluationNeedResult", "stopXsEngine", "webview_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public class ChineseGameInteraction extends WebCommonInteraction {
   private EngineResultCallback callback;
   private final Lazy iXsProvider$delegate;
   private final Lazy mFilmPlayProvider$delegate;
   private final Lazy mStartActivityProvider$delegate;
   private String mXsEngineResultType;

   // $FF: synthetic method
   public static void $r8$lambda$Y1qKDKSQI8tzljmppS_MbVbl_UE/* $FF was: $r8$lambda$Y1qKDKSQI8tzljmppS-MbVbl-UE*/(ChineseGameInteraction var0, String var1) {
      startActivity$lambda-0(var0, var1);
   }

   public ChineseGameInteraction(Context var1, WebView var2, String var3, WebViewListener var4) {
      super(var1, var2, var3, var4);
      this.iXsProvider$delegate = LazyKt.lazy((Function0)null.INSTANCE);
      this.mFilmPlayProvider$delegate = LazyKt.lazy((Function0)null.INSTANCE);
      this.mStartActivityProvider$delegate = LazyKt.lazy((Function0)null.INSTANCE);
   }

   // $FF: synthetic method
   public ChineseGameInteraction(Context var1, WebView var2, String var3, WebViewListener var4, int var5, DefaultConstructorMarker var6) {
      if ((var5 & 2) != 0) {
         var2 = null;
      }

      if ((var5 & 8) != 0) {
         var4 = null;
      }

      this(var1, var2, var3, var4);
   }

   private final FilmPlayProvider getMFilmPlayProvider() {
      return (FilmPlayProvider)this.mFilmPlayProvider$delegate.getValue();
   }

   private final StartActivityProvider getMStartActivityProvider() {
      return (StartActivityProvider)this.mStartActivityProvider$delegate.getValue();
   }

   private static final void startActivity$lambda_0/* $FF was: startActivity$lambda-0*/(ChineseGameInteraction var0, String var1) {
      Intrinsics.checkNotNullParameter(var0, "this$0");
      Intrinsics.checkNotNullParameter(var1, "$paramsData");
      StartActivityProvider var2 = var0.getMStartActivityProvider();
      if (var2 != null) {
         var2.startActivity(var1);
      }

   }

   // $FF: synthetic method
   public static void startXsEngine$default(ChineseGameInteraction var0, String var1, boolean var2, int var3, Object var4) {
      if (var4 == null) {
         if ((var3 & 2) != 0) {
            var2 = false;
         }

         var0.startXsEngine(var1, var2);
      } else {
         throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: startXsEngine");
      }
   }

   @JavascriptInterface
   public final String getAgeStage() {
      return (String)TPS.INSTANCE.get("tps_age_state", "");
   }

   @JavascriptInterface
   public final String getAppId() {
      return (String)TPS.INSTANCE.get("tps_app_id", "");
   }

   public final EngineResultCallback getCallback() {
      return this.callback;
   }

   public final IXsProvider getIXsProvider() {
      return (IXsProvider)this.iXsProvider$delegate.getValue();
   }

   @JavascriptInterface
   public final String getLoginName() {
      return TPSKV.INSTANCE.getLoginName();
   }

   public void release() {
      this.releaseXsEngine();
   }

   @JavascriptInterface
   public final void releaseXsEngine() {
      this.callback = null;
      IXsProvider var1 = this.getIXsProvider();
      if (var1 != null) {
         var1.releaseResource();
      }

   }

   public final void setCallback(EngineResultCallback var1) {
      this.callback = var1;
   }

   @JavascriptInterface
   public final void setVadTime(long var1, long var3) {
      IXsProvider var5 = this.getIXsProvider();
      if (var5 != null) {
         var5.setVadTime(var1, var3);
      }

   }

   @JavascriptInterface
   public final void setXsEngineResultType(String var1) {
      this.mXsEngineResultType = var1;
   }

   @JavascriptInterface
   public final void startActivity(String var1) {
      Intrinsics.checkNotNullParameter(var1, "paramsData");
      this.runOnUiThread(new ChineseGameInteraction$$ExternalSyntheticLambda0(this, var1));
   }

   @JavascriptInterface
   public final void startFilmPlayActivity(String var1, String var2, String var3) {
      Intrinsics.checkNotNullParameter(var1, "seasonId");
      Intrinsics.checkNotNullParameter(var2, "episodeIndex");
      Intrinsics.checkNotNullParameter(var3, "episodeId");
      FilmPlayProvider var4 = this.getMFilmPlayProvider();
      if (var4 != null) {
         var4.startFilmPlayActivity(var1, var2, var3);
      }

   }

   @JavascriptInterface
   public final void startXsEngine(String var1) {
      Intrinsics.checkNotNullParameter(var1, "content");
      this.startXsEngine(var1, false);
   }

   @JavascriptInterface
   public final void startXsEngine(String var1, boolean var2) {
      Intrinsics.checkNotNullParameter(var1, "content");
      if (this.callback == null) {
         this.callback = (EngineResultCallback)(new EngineResultCallback(this) {
            final ChineseGameInteraction this$0;

            {
               this.this$0 = var1;
            }

            public void onBackVadTimeOut() {
               WebViewListener var1 = this.this$0.getMWebViewListener();
               if (var1 != null) {
                  var1.callJSMethod("backTimeout");
               }

            }

            public void onBegin() {
               WebViewListener var1 = this.this$0.getMWebViewListener();
               if (var1 != null) {
                  var1.callJSMethod("engineStarted");
               }

            }

            public void onFrontVadTimeOut() {
               WebViewListener var1 = this.this$0.getMWebViewListener();
               if (var1 != null) {
                  var1.callJSMethod("frontTimeOut");
               }

            }

            public void onRecordStop() {
               WebViewListener var1 = this.this$0.getMWebViewListener();
               if (var1 != null) {
                  var1.callJSMethod("engineRecordStopped");
               }

            }

            public void onResult(int var1, int var2, String var3) {
               WebViewListener var5;
               if (var2 == 0) {
                  if (Intrinsics.areEqual((Object)this.this$0.mXsEngineResultType, (Object)"json")) {
                     WebViewListener var4 = this.this$0.getMWebViewListener();
                     if (var4 != null) {
                        var4.callJSMethod("engineResultPush", String.valueOf(var3));
                     }
                  } else {
                     var5 = this.this$0.getMWebViewListener();
                     if (var5 != null) {
                        var5.callJSMethod("engineResultPush", String.valueOf(var1));
                     }
                  }
               } else {
                  var5 = this.this$0.getMWebViewListener();
                  if (var5 != null) {
                     var5.callJSMethod("engineStartFail", String.valueOf(var2));
                  }
               }

            }

            public void onUpdateVolume(int var1) {
               WebViewListener var2 = this.this$0.getMWebViewListener();
               if (var2 != null) {
                  var2.callJSMethod("engineVolumeChange", String.valueOf(var1));
               }

            }
         });
      }

      IXsProvider var4 = this.getIXsProvider();
      if (var4 != null) {
         EngineResultCallback var3 = this.callback;
         Intrinsics.checkNotNull(var3);
         var4.startEvaluation(var1, var2, var3);
      }

   }

   @JavascriptInterface
   public final void stopEvaluationNeedResult() {
      IXsProvider var1 = this.getIXsProvider();
      if (var1 != null) {
         var1.stopEvaluationNeedResult();
      }

   }

   @JavascriptInterface
   public final void stopXsEngine() {
      this.callback = null;
      IXsProvider var1 = this.getIXsProvider();
      if (var1 != null) {
         var1.stopEvaluation();
      }

   }
}
