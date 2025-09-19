package com.alibaba.android.arouter.routes;

import com.alibaba.android.arouter.facade.enums.RouteType;
import com.alibaba.android.arouter.facade.model.RouteMeta;
import com.alibaba.android.arouter.facade.template.IRouteGroup;
import com.tpln.desktop_login.activity.AgreementWebActivity;
import com.tpln.desktop_login.activity.SecuritySetActivity;
import java.util.Map;

public class ARouter$$Group$$tplogin implements IRouteGroup {
   public void loadInto(Map<String, RouteMeta> var1) {
      var1.put("/tplogin/login_agreement", RouteMeta.build(RouteType.ACTIVITY, AgreementWebActivity.class, "/tplogin/login_agreement", "tplogin", (Map)null, -1, Integer.MIN_VALUE));
      var1.put("/tplogin/login_security_set", RouteMeta.build(RouteType.ACTIVITY, SecuritySetActivity.class, "/tplogin/login_security_set", "tplogin", (Map)null, -1, Integer.MIN_VALUE));
   }
}
