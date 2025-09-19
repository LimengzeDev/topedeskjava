package com.tpln.webview.interation;

import android.content.Context;
import android.media.MediaPlayer;
import android.text.TextUtils;
import android.webkit.JavascriptInterface;
import android.webkit.WebView;
import com.tpln.core.utils.L;
import com.tpln.core.utils.LDBus;
import com.tpln.core.utils.MdmUtils;
import com.tpln.core.utils.mediaplayer.MediaPlayerUtil;
import com.tpln.core.utils.tts.TextToSpeechProxy;
import com.tpln.core.utils.tts.UtteranceProgressListener;
import com.tpln.webview.listener.WebViewListener;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\n\u0018\u00002\u00020\u0001B1\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0002\u0010\nJ\u0010\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017H\u0007J\b\u0010\u0018\u001a\u00020\u0015H\u0002J\u0010\u0010\u0019\u001a\u00020\u00152\u0006\u0010\u001a\u001a\u00020\u0007H\u0007J\u0010\u0010\u001b\u001a\u00020\u00152\u0006\u0010\u001c\u001a\u00020\u0007H\u0007J\b\u0010\u001d\u001a\u00020\u0015H\u0016J\u0010\u0010\u001e\u001a\u00020\u00152\u0006\u0010\u001f\u001a\u00020\u0007H\u0007J\b\u0010 \u001a\u00020\u0015H\u0007R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0010\u0010\r\u001a\u0004\u0018\u00010\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013¨\u0006!"},
   d2 = {"Lcom/tpln/webview/interation/ReadWordGameInteraction;", "Lcom/tpln/webview/interation/ChineseGameInteraction;", "context", "Landroid/content/Context;", "webView", "Landroid/webkit/WebView;", "gson", "", "mWebViewListener", "Lcom/tpln/webview/listener/WebViewListener;", "(Landroid/content/Context;Landroid/webkit/WebView;Ljava/lang/String;Lcom/tpln/webview/listener/WebViewListener;)V", "getContext", "()Landroid/content/Context;", "mp3Url", "textToSpeechProxy", "Lcom/tpln/core/utils/tts/TextToSpeechProxy;", "getTextToSpeechProxy", "()Lcom/tpln/core/utils/tts/TextToSpeechProxy;", "setTextToSpeechProxy", "(Lcom/tpln/core/utils/tts/TextToSpeechProxy;)V", "eyeOpen", "", "open", "", "initMediaPlayer", "playAudio", "fileName", "playWord", "word", "release", "skipBookDialog", "json", "stopAudio", "webview_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public final class ReadWordGameInteraction extends ChineseGameInteraction {
   private final Context context;
   private final String mp3Url;
   private TextToSpeechProxy textToSpeechProxy;

   // $FF: synthetic method
   public static void $r8$lambda$AOexll414pm2Su9H3ftJNAxLQKM(String var0) {
      skipBookDialog$lambda-0(var0);
   }

   public ReadWordGameInteraction(Context var1, WebView var2, String var3, WebViewListener var4) {
      super(var1, var2, var3, var4);
      this.context = var1;
      this.mp3Url = var3;
   }

   // $FF: synthetic method
   public ReadWordGameInteraction(Context var1, WebView var2, String var3, WebViewListener var4, int var5, DefaultConstructorMarker var6) {
      if ((var5 & 2) != 0) {
         var2 = null;
      }

      if ((var5 & 8) != 0) {
         var4 = null;
      }

      this(var1, var2, var3, var4);
   }

   private final void initMediaPlayer() {
      this.setMediaPlayerUtil(new MediaPlayerUtil(true, (Function0)null.INSTANCE, (Function2)null, (Function2)null, (Function0)(new Function0<Unit>(this) {
         final ReadWordGameInteraction this$0;

         {
            this.this$0 = var1;
         }

         public final void invoke() {
            this.this$0.resetMedia();
            WebViewListener var1 = this.this$0.getMWebViewListener();
            if (var1 != null) {
               var1.callJSMethod("playComplete");
            }

         }
      }), (Function3)(new Function3<MediaPlayer, Integer, Integer, Unit>(this) {
         final ReadWordGameInteraction this$0;

         {
            this.this$0 = var1;
         }

         public final void invoke(MediaPlayer var1, int var2, int var3) {
            this.this$0.resetMedia();
         }
      }), 12, (DefaultConstructorMarker)null));
   }

   private static final void skipBookDialog$lambda_0/* $FF was: skipBookDialog$lambda-0*/(String var0) {
      Intrinsics.checkNotNullParameter(var0, "$json");
      L.e("调用跳过弹框");
      LDBus.INSTANCE.sendSpecial("skipBookDialog", var0);
   }

   @JavascriptInterface
   public final void eyeOpen(int var1) {
      if (var1 == 1) {
         MdmUtils.Companion.getINSTANCE().setColorBlindnessEnable();
         LDBus.INSTANCE.sendSpecial("setEyeProtection", true);
      } else {
         MdmUtils.Companion.getINSTANCE().setColorBlindnessDisable();
         LDBus.INSTANCE.sendSpecial("setEyeProtection", false);
      }

   }

   public final Context getContext() {
      return this.context;
   }

   public final TextToSpeechProxy getTextToSpeechProxy() {
      return this.textToSpeechProxy;
   }

   @JavascriptInterface
   public final void playAudio(String var1) {
      Intrinsics.checkNotNullParameter(var1, "fileName");

      Exception var10000;
      label58: {
         boolean var10001;
         label66: {
            label55:
            try {
               if (!TextUtils.isEmpty((CharSequence)var1) && !Intrinsics.areEqual((Object)"undefined", (Object)var1) && !TextUtils.isEmpty((CharSequence)this.mp3Url)) {
                  break label55;
               }
               break label66;
            } catch (Exception var8) {
               var10000 = var8;
               var10001 = false;
               break label58;
            }

            try {
               if (this.getMediaPlayerUtil() == null) {
                  this.initMediaPlayer();
               }
            } catch (Exception var7) {
               var10000 = var7;
               var10001 = false;
               break label58;
            }

            MediaPlayerUtil var2;
            try {
               var2 = this.getMediaPlayerUtil();
            } catch (Exception var6) {
               var10000 = var6;
               var10001 = false;
               break label58;
            }

            if (var2 == null) {
               return;
            }

            try {
               StringBuilder var3 = new StringBuilder();
               var3.append(this.mp3Url);
               var3.append(var1);
               var3.append(".mp3");
               var2.playUrl(var3.toString());
               return;
            } catch (Exception var5) {
               var10000 = var5;
               var10001 = false;
               break label58;
            }
         }

         try {
            L.e("Error:html名称是空的");
            return;
         } catch (Exception var4) {
            var10000 = var4;
            var10001 = false;
         }
      }

      Exception var9 = var10000;
      var9.printStackTrace();
   }

   @JavascriptInterface
   public final void playWord(String var1) {
      Intrinsics.checkNotNullParameter(var1, "word");

      Exception var10000;
      label47: {
         boolean var10001;
         try {
            if (TextUtils.isEmpty((CharSequence)var1)) {
               L.e("查词word:是空的");
               return;
            }
         } catch (Exception var8) {
            var10000 = var8;
            var10001 = false;
            break label47;
         }

         TextToSpeechProxy var2;
         try {
            if (this.textToSpeechProxy == null) {
               var2 = new TextToSpeechProxy();
               this.textToSpeechProxy = var2;
               var2.init(this.context);
               Thread.sleep(500L);
            }
         } catch (Exception var7) {
            var10000 = var7;
            var10001 = false;
            break label47;
         }

         try {
            var2 = this.textToSpeechProxy;
         } catch (Exception var6) {
            var10000 = var6;
            var10001 = false;
            break label47;
         }

         if (var2 == null) {
            return;
         }

         try {
            Locale var3 = Locale.US;
            Intrinsics.checkNotNullExpressionValue(var3, "US");
            UtteranceProgressListener var4 = new UtteranceProgressListener(this) {
               final ReadWordGameInteraction this$0;

               {
                  this.this$0 = var1;
               }

               public void onDone(String var1) {
                  WebViewListener var2 = this.this$0.getMWebViewListener();
                  if (var2 != null) {
                     var2.callJSMethod("wordPlayComplete");
                  }

               }

               public void onError(String var1) {
                  WebViewListener var2 = this.this$0.getMWebViewListener();
                  if (var2 != null) {
                     var2.callJSMethod("wordPlayError");
                  }

                  L.e("播放wordPlayError");
               }

               public void onStart(String var1) {
               }
            };
            var2.readText(var1, var3, (UtteranceProgressListener)var4);
            return;
         } catch (Exception var5) {
            var10000 = var5;
            var10001 = false;
         }
      }

      Exception var9 = var10000;
      var9.printStackTrace();
   }

   public void release() {
      this.resetMedia();
      MediaPlayerUtil var1 = this.getMediaPlayerUtil();
      if (var1 != null) {
         var1.destroy();
      }

      this.setMediaPlayerUtil((MediaPlayerUtil)null);
      this.releaseXsEngine();
      TextToSpeechProxy var2 = this.textToSpeechProxy;
      if (var2 != null) {
         var2.stop();
      }

   }

   public final void setTextToSpeechProxy(TextToSpeechProxy var1) {
      this.textToSpeechProxy = var1;
   }

   @JavascriptInterface
   public final void skipBookDialog(String var1) {
      Intrinsics.checkNotNullParameter(var1, "json");
      this.runOnUiThread(new ReadWordGameInteraction$$ExternalSyntheticLambda0(var1));
   }

   @JavascriptInterface
   public final void stopAudio() {
      try {
         this.resetMedia();
      } catch (Exception var2) {
         var2.printStackTrace();
      }

   }
}
