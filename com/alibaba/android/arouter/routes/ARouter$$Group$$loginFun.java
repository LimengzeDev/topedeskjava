package com.alibaba.android.arouter.routes;

import com.alibaba.android.arouter.facade.enums.RouteType;
import com.alibaba.android.arouter.facade.model.RouteMeta;
import com.alibaba.android.arouter.facade.template.IRouteGroup;
import com.tpln.desktop_login.activity.ChangePwdActivity;
import com.tpln.desktop_login.activity.LoginActivity;
import com.tpln.desktop_login.activity.PrimaryPwdSetActivity;
import com.tpln.desktop_login.infoset.InfoSetActivity;
import java.util.Map;

public class ARouter$$Group$$loginFun implements IRouteGroup {
   public void loadInto(Map<String, RouteMeta> var1) {
      var1.put("/loginFun/change_pwd", RouteMeta.build(RouteType.ACTIVITY, ChangePwdActivity.class, "/loginfun/change_pwd", "loginfun", (Map)null, -1, Integer.MIN_VALUE));
      var1.put("/loginFun/infoset", RouteMeta.build(RouteType.ACTIVITY, InfoSetActivity.class, "/loginfun/infoset", "loginfun", (Map)null, -1, Integer.MIN_VALUE));
      var1.put("/loginFun/openLogin", RouteMeta.build(RouteType.ACTIVITY, LoginActivity.class, "/loginfun/openlogin", "loginfun", (Map)null, -1, Integer.MIN_VALUE));
      var1.put("/loginFun/primary_pwd_set", RouteMeta.build(RouteType.ACTIVITY, PrimaryPwdSetActivity.class, "/loginfun/primary_pwd_set", "loginfun", (Map)null, -1, Integer.MIN_VALUE));
   }
}
