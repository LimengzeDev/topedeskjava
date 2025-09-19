package com.alibaba.android.arouter.routes;

import com.alibaba.android.arouter.facade.enums.RouteType;
import com.alibaba.android.arouter.facade.model.RouteMeta;
import com.alibaba.android.arouter.facade.template.IRouteGroup;
import com.tpln.webview.WebViewLandscapeActivity;
import com.tpln.webview.WebViewPortraitActivity;
import java.util.Map;

public class ARouter$$Group$$web implements IRouteGroup {
   public void loadInto(Map<String, RouteMeta> var1) {
      var1.put("/web/landscape", RouteMeta.build(RouteType.ACTIVITY, WebViewLandscapeActivity.class, "/web/landscape", "web", (Map)null, -1, Integer.MIN_VALUE));
      var1.put("/web/portrait", RouteMeta.build(RouteType.ACTIVITY, WebViewPortraitActivity.class, "/web/portrait", "web", (Map)null, -1, Integer.MIN_VALUE));
   }
}
