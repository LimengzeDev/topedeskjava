package com.tpln.webview.interation;

import android.content.Context;
import android.webkit.WebView;
import com.tpln.webview.builder.WebType;
import com.tpln.webview.listener.WebViewListener;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002JB\u0010\u0003\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\t\u001a\u00020\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e¨\u0006\u000f"},
   d2 = {"Lcom/tpln/webview/interation/CommonInteractionFactory;", "", "()V", "createCommonInteraction", "Lcom/tpln/webview/interation/CommonInteraction;", "context", "Landroid/content/Context;", "webView", "Landroid/webkit/WebView;", "webType", "Lcom/tpln/webview/builder/WebType;", "gson", "", "mWebViewListener", "Lcom/tpln/webview/listener/WebViewListener;", "webview_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public final class CommonInteractionFactory {
   public static final CommonInteractionFactory INSTANCE = new CommonInteractionFactory();

   private CommonInteractionFactory() {
   }

   // $FF: synthetic method
   public static CommonInteraction createCommonInteraction$default(CommonInteractionFactory var0, Context var1, WebView var2, WebType var3, String var4, WebViewListener var5, int var6, Object var7) {
      if ((var6 & 1) != 0) {
         var1 = null;
      }

      if ((var6 & 2) != 0) {
         var2 = null;
      }

      if ((var6 & 4) != 0) {
         var3 = WebType.WEB;
      }

      if ((var6 & 8) != 0) {
         var4 = null;
      }

      if ((var6 & 16) != 0) {
         var5 = null;
      }

      return var0.createCommonInteraction(var1, var2, var3, var4, var5);
   }

   public final CommonInteraction createCommonInteraction(Context var1, WebView var2, WebType var3, String var4, WebViewListener var5) {
      Intrinsics.checkNotNullParameter(var3, "webType");
      CommonInteraction var6;
      switch (CommonInteractionFactory.WhenMappings.$EnumSwitchMapping$0[var3.ordinal()]) {
         case 1:
         case 2:
            var6 = (CommonInteraction)(new WebCommonInteraction(var1, var2, var4, var5));
            break;
         case 3:
            var6 = null;
            CommonInteraction var7 = (CommonInteraction)null;
            break;
         case 4:
            var6 = new CommonInteraction(var1, var2, var4, var5);
            break;
         case 5:
            var6 = (CommonInteraction)(new OperatingeCommonInteraction(var1, var2, var4, var5));
            break;
         case 6:
            var6 = (CommonInteraction)(new ETPGameCommonInteraction(var1, var2, var4, var5));
            break;
         case 7:
            var6 = (CommonInteraction)(new ChineseGameInteraction(var1, var2, var4, var5));
            break;
         case 8:
            var6 = (CommonInteraction)(new EBookCommonInteraction(var1, var2, var4, var5));
            break;
         case 9:
            var6 = (CommonInteraction)(new AudioVisualGameInteraction(var1, var2, var4, var5));
            break;
         case 10:
            var6 = (CommonInteraction)(new HighGrammarInteraction(var1, var2, var4, var5));
            break;
         case 11:
            var6 = (CommonInteraction)(new ReadWordGameInteraction(var1, var2, var4, var5));
            break;
         case 12:
            var6 = (CommonInteraction)(new SpeechGameInteraction(var1, var2, var4, var5));
            break;
         case 13:
            var6 = (CommonInteraction)(new LearningSchedulesInteraction(var1, var2, var4, var5));
            break;
         case 14:
            var6 = (CommonInteraction)(new PaymentInteraction(var1, var2, var4, var5));
            break;
         default:
            throw new NoWhenBranchMatchedException();
      }

      return var6;
   }

   // $FF: synthetic class
   @Metadata(
      k = 3,
      mv = {1, 6, 0},
      xi = 48
   )
   public final class WhenMappings {
      public static final int[] $EnumSwitchMapping$0;

      static {
         int[] var0 = new int[WebType.values().length];
         var0[WebType.WEB.ordinal()] = 1;
         var0[WebType.WEB_OTHER.ordinal()] = 2;
         var0[WebType.ETP_WEB.ordinal()] = 3;
         var0[WebType.FLASHCARD_GAME.ordinal()] = 4;
         var0[WebType.OPERATE_WEB.ordinal()] = 5;
         var0[WebType.GAME_WEB.ordinal()] = 6;
         var0[WebType.CHINESE_GAME.ordinal()] = 7;
         var0[WebType.EBOOK_WEB.ordinal()] = 8;
         var0[WebType.AUDIOVISUAL_GAME.ordinal()] = 9;
         var0[WebType.HIGH_GRAMMAR.ordinal()] = 10;
         var0[WebType.GAME_READ_WORD.ordinal()] = 11;
         var0[WebType.LISTEN_SPEAK_WRITE_GAME.ordinal()] = 12;
         var0[WebType.LEARNING_SCHEDULES_WEB.ordinal()] = 13;
         var0[WebType.PAYMENT_WEB.ordinal()] = 14;
         $EnumSwitchMapping$0 = var0;
      }
   }
}
