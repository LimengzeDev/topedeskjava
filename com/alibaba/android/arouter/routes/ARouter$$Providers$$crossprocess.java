package com.alibaba.android.arouter.routes;

import com.alibaba.android.arouter.facade.enums.RouteType;
import com.alibaba.android.arouter.facade.model.RouteMeta;
import com.alibaba.android.arouter.facade.template.IProviderGroup;
import com.tpln.crossprocess.ClockProviderImpl;
import com.tpln.crossprocess.EyeProtectionProviderImpl;
import java.util.Map;

public class ARouter$$Providers$$crossprocess implements IProviderGroup {
   public void loadInto(Map<String, RouteMeta> var1) {
      var1.put("com.tpln.crossprocess.ClockProvider", RouteMeta.build(RouteType.PROVIDER, ClockProviderImpl.class, "/tpprotection/clock/", "tpprotection", (Map)null, -1, Integer.MIN_VALUE));
      var1.put("com.tpln.crossprocess.EyeProtectionProvider", RouteMeta.build(RouteType.PROVIDER, EyeProtectionProviderImpl.class, "/tpprotection/protection", "tpprotection", (Map)null, -1, Integer.MIN_VALUE));
   }
}
