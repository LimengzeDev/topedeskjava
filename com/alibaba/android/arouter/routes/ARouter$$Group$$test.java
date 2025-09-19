package com.alibaba.android.arouter.routes;

import com.alibaba.android.arouter.facade.enums.RouteType;
import com.alibaba.android.arouter.facade.model.RouteMeta;
import com.alibaba.android.arouter.facade.template.IRouteGroup;
import com.tpln.core.router.provider.test.KTestProviderImpl;
import java.util.Map;

public class ARouter$$Group$$test implements IRouteGroup {
   public void loadInto(Map<String, RouteMeta> var1) {
      var1.put("/test/test", RouteMeta.build(RouteType.PROVIDER, KTestProviderImpl.class, "/test/test", "test", (Map)null, -1, Integer.MIN_VALUE));
   }
}
