package com.alibaba.android.arouter.routes;

import com.alibaba.android.arouter.facade.enums.RouteType;
import com.alibaba.android.arouter.facade.model.RouteMeta;
import com.alibaba.android.arouter.facade.template.IRouteGroup;
import com.tpln.clauncher.activity.MainActivity;
import java.util.Map;

public class ARouter$$Group$$homeFun implements IRouteGroup {
   public void loadInto(Map<String, RouteMeta> var1) {
      var1.put("/homeFun/openHome", RouteMeta.build(RouteType.ACTIVITY, MainActivity.class, "/homefun/openhome", "homefun", (Map)null, -1, Integer.MIN_VALUE));
   }
}
