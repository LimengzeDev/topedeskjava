package com.tpln.webview.interation;

import android.content.Context;
import android.webkit.JavascriptInterface;
import android.webkit.WebView;
import com.tpln.core.utils.L;
import com.tpln.webview.listener.WebViewListener;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\u0018\u00002\u00020\u0001B1\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0002\u0010\nJ\b\u0010\u000b\u001a\u00020\fH\u0007J\n\u0010\r\u001a\u0004\u0018\u00010\u0007H\u0007¨\u0006\u000e"},
   d2 = {"Lcom/tpln/webview/interation/HighGrammarInteraction;", "Lcom/tpln/webview/interation/GameCommonInteraction;", "context", "Landroid/content/Context;", "webView", "Landroid/webkit/WebView;", "gson", "", "mWebViewListener", "Lcom/tpln/webview/listener/WebViewListener;", "(Landroid/content/Context;Landroid/webkit/WebView;Ljava/lang/String;Lcom/tpln/webview/listener/WebViewListener;)V", "getSourceType", "", "levelId", "webview_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public final class HighGrammarInteraction extends GameCommonInteraction {
   public HighGrammarInteraction(Context var1, WebView var2, String var3, WebViewListener var4) {
      super(var1, var2, var3, var4);
   }

   // $FF: synthetic method
   public HighGrammarInteraction(Context var1, WebView var2, String var3, WebViewListener var4, int var5, DefaultConstructorMarker var6) {
      if ((var5 & 2) != 0) {
         var2 = null;
      }

      if ((var5 & 8) != 0) {
         var4 = null;
      }

      this(var1, var2, var3, var4);
   }

   @JavascriptInterface
   public final int getSourceType() {
      String var2 = CommonInteraction.getDataFromGson$default((CommonInteraction)this, "source", (String)null, 2, (Object)null);
      int var1;
      if (var2 != null) {
         var1 = Integer.parseInt(var2);
      } else {
         var1 = 0;
      }

      return var1;
   }

   @JavascriptInterface
   public final String levelId() {
      String var3 = CommonInteraction.getDataFromGson$default((CommonInteraction)this, "stepId", (String)null, 2, (Object)null);
      String var1 = this.getClass().getSimpleName();
      Intrinsics.checkNotNullExpressionValue(var1, "this.javaClass.simpleName");
      StringBuilder var2 = new StringBuilder();
      var2.append(var3);
      var2.append("   levelId");
      L.el(var1, var2.toString());
      return var3;
   }
}
