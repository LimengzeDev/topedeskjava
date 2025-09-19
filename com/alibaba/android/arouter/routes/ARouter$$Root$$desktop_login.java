package com.alibaba.android.arouter.routes;

import com.alibaba.android.arouter.facade.template.IRouteGroup;
import com.alibaba.android.arouter.facade.template.IRouteRoot;
import java.util.Map;

public class ARouter$$Root$$desktop_login implements IRouteRoot {
   public void loadInto(Map<String, Class<? extends IRouteGroup>> var1) {
      var1.put("loginFun", ARouter$$Group$$loginFun.class);
      var1.put("tplogin", ARouter$$Group$$tplogin.class);
   }
}
