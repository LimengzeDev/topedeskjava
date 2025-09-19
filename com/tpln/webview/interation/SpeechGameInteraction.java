package com.tpln.webview.interation;

import android.content.Context;
import android.webkit.JavascriptInterface;
import android.webkit.WebView;
import com.tpln.core.exts.UtilExtsKt;
import com.tpln.core.router.provider.ISpeechProvider;
import com.tpln.core.router.provider.SpeechEngineCallback;
import com.tpln.core.utils.AppManagerKt;
import com.tpln.core.utils.L;
import com.tpln.core.utils.PadType;
import com.tpln.core.utils.net.NetworkUtilsKt;
import com.tpln.webview.listener.ExtraWebViewListener;
import com.tpln.webview.listener.WebViewListener;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

@Metadata(
   d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B1\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0002\u0010\nJ\b\u0010\u0017\u001a\u00020\u0018H\u0007J\b\u0010\u0019\u001a\u00020\u0018H\u0007J\b\u0010\u001a\u001a\u00020\u0018H\u0007J\b\u0010\u001b\u001a\u00020\u001cH\u0007J\b\u0010\u001d\u001a\u00020\u001cH\u0007J\b\u0010\u001e\u001a\u00020\u001cH\u0007J\b\u0010\u001f\u001a\u00020\u001cH\u0007J\b\u0010 \u001a\u00020\u0018H\u0016J\b\u0010!\u001a\u00020\u0018H\u0007J \u0010\"\u001a\u00020\u00182\u0006\u0010#\u001a\u00020\u00072\u0006\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020\u0007H\u0007J\b\u0010'\u001a\u00020\u0018H\u0007J\b\u0010(\u001a\u00020\u0018H\u0007R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0011\u001a\u0004\u0018\u00010\u00128BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0013\u0010\u0014¨\u0006)"},
   d2 = {"Lcom/tpln/webview/interation/SpeechGameInteraction;", "Lcom/tpln/webview/interation/WebCommonInteraction;", "context", "Landroid/content/Context;", "webView", "Landroid/webkit/WebView;", "gson", "", "mWebViewListener", "Lcom/tpln/webview/listener/WebViewListener;", "(Landroid/content/Context;Landroid/webkit/WebView;Ljava/lang/String;Lcom/tpln/webview/listener/WebViewListener;)V", "mCallback", "Lcom/tpln/core/router/provider/SpeechEngineCallback;", "getMCallback", "()Lcom/tpln/core/router/provider/SpeechEngineCallback;", "setMCallback", "(Lcom/tpln/core/router/provider/SpeechEngineCallback;)V", "mSpeechProvider", "Lcom/tpln/core/router/provider/ISpeechProvider;", "getMSpeechProvider", "()Lcom/tpln/core/router/provider/ISpeechProvider;", "mSpeechProvider$delegate", "Lkotlin/Lazy;", "cancelAudioRecognize", "", "disableRepeatStart", "initEngine", "is4GWithUs", "", "isI3Device", "isP80Device", "isRecording", "release", "releaseResource", "showTranslateDialog", "paramBookId", "paramTranslateType", "", "paramContent", "startAudioRecognize", "stopAudioRecognize", "webview_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public final class SpeechGameInteraction extends WebCommonInteraction {
   private SpeechEngineCallback mCallback;
   private final Lazy mSpeechProvider$delegate;

   // $FF: synthetic method
   public static void $r8$lambda$Pm1PXu7v06lBohhvCTH03teSBBQ(SpeechGameInteraction var0, String var1, int var2, String var3) {
      showTranslateDialog$lambda-0(var0, var1, var2, var3);
   }

   public SpeechGameInteraction(Context var1, WebView var2, String var3, WebViewListener var4) {
      super(var1, var2, var3, var4);
      this.mSpeechProvider$delegate = LazyKt.lazy((Function0)null.INSTANCE);
   }

   // $FF: synthetic method
   public SpeechGameInteraction(Context var1, WebView var2, String var3, WebViewListener var4, int var5, DefaultConstructorMarker var6) {
      if ((var5 & 2) != 0) {
         var2 = null;
      }

      if ((var5 & 8) != 0) {
         var4 = null;
      }

      this(var1, var2, var3, var4);
   }

   private final ISpeechProvider getMSpeechProvider() {
      return (ISpeechProvider)this.mSpeechProvider$delegate.getValue();
   }

   private static final void showTranslateDialog$lambda_0/* $FF was: showTranslateDialog$lambda-0*/(SpeechGameInteraction var0, String var1, int var2, String var3) {
      Intrinsics.checkNotNullParameter(var0, "this$0");
      Intrinsics.checkNotNullParameter(var1, "$paramBookId");
      Intrinsics.checkNotNullParameter(var3, "$paramContent");
      ExtraWebViewListener var4 = (ExtraWebViewListener)var0.getMWebViewListener();
      if (var4 != null) {
         var4.showTranslateDialog(var1, var2, var3);
      }

   }

   @JavascriptInterface
   public final void cancelAudioRecognize() {
      // $FF: Couldn't be decompiled
   }

   @JavascriptInterface
   public final void disableRepeatStart() {
      ISpeechProvider var1 = this.getMSpeechProvider();
      if (var1 != null) {
         var1.disableRepeatStart();
      }

   }

   public final SpeechEngineCallback getMCallback() {
      return this.mCallback;
   }

   @JavascriptInterface
   public final void initEngine() {
      UtilExtsKt.nullTo(this.mCallback, (Function0)(new Function0<Object>(this) {
         final SpeechGameInteraction this$0;

         {
            this.this$0 = var1;
         }

         public final Object invoke() {
            SpeechGameInteraction var1 = this.this$0;
            var1.setMCallback((SpeechEngineCallback)(new SpeechEngineCallback(var1) {
               final SpeechGameInteraction this$0;

               {
                  this.this$0 = var1;
               }

               public void onError(String var1) {
                  Intrinsics.checkNotNullParameter(var1, "errorMsg");
                  StringBuilder var2 = new StringBuilder();
                  var2.append("语音识别报错");
                  var2.append(var1);
                  L.e(var2.toString());
                  WebViewListener var4 = this.this$0.getMWebViewListener();
                  if (var4 != null) {
                     StringBuilder var3 = new StringBuilder();
                     var3.append('\'');
                     var3.append(StringsKt.replace$default(var1, "'", "\\'", false, 4, (Object)null));
                     var3.append('\'');
                     var4.callJSMethod("engineStartFail", var3.toString());
                  }

               }

               public void onFirstVoiceFlowTimeout() {
                  WebViewListener var1 = this.this$0.getMWebViewListener();
                  if (var1 != null) {
                     var1.callJSMethod("frontTimeOut");
                  }

               }

               public void onNextVoiceFlowTimeout() {
                  WebViewListener var1 = this.this$0.getMWebViewListener();
                  if (var1 != null) {
                     var1.callJSMethod("backTimeout");
                  }

               }

               public void onResult(String var1) {
                  Intrinsics.checkNotNullParameter(var1, "result");
                  StringBuilder var2 = new StringBuilder();
                  var2.append("语音识别结果 === ");
                  var2.append(var1);
                  L.e(var2.toString());
                  WebViewListener var4 = this.this$0.getMWebViewListener();
                  if (var4 != null) {
                     StringBuilder var3 = new StringBuilder();
                     var3.append('\'');
                     var3.append(StringsKt.replace$default(var1, "'", "\\'", false, 4, (Object)null));
                     var3.append('\'');
                     var4.callJSMethod("engineResultPush", var3.toString());
                  }

               }

               public void onStartRecord() {
                  WebViewListener var1 = this.this$0.getMWebViewListener();
                  if (var1 != null) {
                     var1.callJSMethod("engineStarted");
                  }

               }

               public void onStopRecord() {
                  WebViewListener var1 = this.this$0.getMWebViewListener();
                  if (var1 != null) {
                     var1.callJSMethod("engineRecordStopped");
                  }

               }

               public void onVoiceVolume(int var1) {
                  WebViewListener var2 = this.this$0.getMWebViewListener();
                  if (var2 != null) {
                     var2.callJSMethod("engineVolumeChange", String.valueOf(var1));
                  }

               }
            }));
            SpeechEngineCallback var3 = this.this$0.getMCallback();
            Object var2 = null;
            Unit var5 = (Unit)var2;
            if (var3 != null) {
               ISpeechProvider var4 = this.this$0.getMSpeechProvider();
               var5 = (Unit)var2;
               if (var4 != null) {
                  var4.initEngine(var3);
                  var5 = Unit.INSTANCE;
               }
            }

            return var5;
         }
      }));
   }

   @JavascriptInterface
   public final boolean is4GWithUs() {
      return NetworkUtilsKt.is4GWithUs();
   }

   @JavascriptInterface
   public final boolean isI3Device() {
      boolean var1;
      if (AppManagerKt.getDeviceType() == PadType.I3) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   @JavascriptInterface
   public final boolean isP80Device() {
      boolean var1;
      if (AppManagerKt.getDeviceType() == PadType.P80) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   @JavascriptInterface
   public final boolean isRecording() {
      ISpeechProvider var2 = this.getMSpeechProvider();
      boolean var1;
      if (var2 != null) {
         var1 = var2.isRecording();
      } else {
         var1 = false;
      }

      return var1;
   }

   public void release() {
      this.releaseResource();
   }

   @JavascriptInterface
   public final void releaseResource() {
      this.mCallback = null;
      ISpeechProvider var1 = this.getMSpeechProvider();
      if (var1 != null) {
         var1.releaseResource();
      }

   }

   public final void setMCallback(SpeechEngineCallback var1) {
      this.mCallback = var1;
   }

   @JavascriptInterface
   public final void showTranslateDialog(String var1, int var2, String var3) {
      Intrinsics.checkNotNullParameter(var1, "paramBookId");
      Intrinsics.checkNotNullParameter(var3, "paramContent");
      this.runOnUiThread(new SpeechGameInteraction$$ExternalSyntheticLambda0(this, var1, var2, var3));
   }

   @JavascriptInterface
   public final void startAudioRecognize() {
      // $FF: Couldn't be decompiled
   }

   @JavascriptInterface
   public final void stopAudioRecognize() {
      // $FF: Couldn't be decompiled
   }
}
