package com.alibaba.android.arouter.routes;

import com.alibaba.android.arouter.facade.template.IRouteGroup;
import com.alibaba.android.arouter.facade.template.IRouteRoot;
import java.util.Map;

public class ARouter$$Root$$webview implements IRouteRoot {
   public void loadInto(Map<String, Class<? extends IRouteGroup>> var1) {
      var1.put("web", ARouter$$Group$$web.class);
   }
}
