package com.tpln.webview;

import android.view.View;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;

@Metadata(
   d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002¨\u0006\u0003"},
   d2 = {"Lcom/tpln/webview/WebViewPortraitActivity;", "Lcom/tpln/webview/WebViewLandscapeActivity;", "()V", "webview_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public final class WebViewPortraitActivity extends WebViewLandscapeActivity {
   public Map<Integer, View> _$_findViewCache;

   public WebViewPortraitActivity() {
      this._$_findViewCache = (Map)(new LinkedHashMap());
      super();
   }

   public void _$_clearFindViewByIdCache() {
      this._$_findViewCache.clear();
   }

   public View _$_findCachedViewById(int var1) {
      Map var4 = this._$_findViewCache;
      View var3 = (View)var4.get(var1);
      View var2 = var3;
      if (var3 == null) {
         var2 = this.findViewById(var1);
         if (var2 != null) {
            var4.put(var1, var2);
         } else {
            var2 = null;
         }
      }

      return var2;
   }
}
