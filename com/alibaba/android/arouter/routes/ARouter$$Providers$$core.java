package com.alibaba.android.arouter.routes;

import com.alibaba.android.arouter.facade.enums.RouteType;
import com.alibaba.android.arouter.facade.model.RouteMeta;
import com.alibaba.android.arouter.facade.template.IProviderGroup;
import com.tpln.core.router.provider.test.KTestProviderImpl;
import java.util.Map;

public class ARouter$$Providers$$core implements IProviderGroup {
   public void loadInto(Map<String, RouteMeta> var1) {
      var1.put("com.tpln.core.router.provider.test.IKTestProvider", RouteMeta.build(RouteType.PROVIDER, KTestProviderImpl.class, "/test/test", "test", (Map)null, -1, Integer.MIN_VALUE));
   }
}
