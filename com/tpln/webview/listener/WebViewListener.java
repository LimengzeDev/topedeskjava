package com.tpln.webview.listener;

import android.webkit.WebView;
import kotlin.Metadata;

@Metadata(
   d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&J\u001c\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H&J\b\u0010\u0007\u001a\u00020\u0003H&J\u0010\u0010\b\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\tH&J\u0012\u0010\n\u001a\u00020\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\u0005H&J\u0012\u0010\f\u001a\u00020\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\u0005H&J\u0012\u0010\r\u001a\u00020\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\u0005H&J\u001c\u0010\u000e\u001a\u00020\t2\b\u0010\u000f\u001a\u0004\u0018\u00010\u00102\b\u0010\u000b\u001a\u0004\u0018\u00010\u0005H&¨\u0006\u0011"},
   d2 = {"Lcom/tpln/webview/listener/WebViewListener;", "", "callJSMethod", "", "method", "", "params", "closeWin", "isCanClose", "", "onPageLoadErrorPage", "url", "onPageLoadFinished", "onPageStarted", "shouldOverrideUrlLoading", "webView", "Landroid/webkit/WebView;", "webview_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public interface WebViewListener {
   void callJSMethod(String var1);

   void callJSMethod(String var1, String var2);

   void closeWin();

   void isCanClose(boolean var1);

   void onPageLoadErrorPage(String var1);

   void onPageLoadFinished(String var1);

   void onPageStarted(String var1);

   boolean shouldOverrideUrlLoading(WebView var1, String var2);
}
