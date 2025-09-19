package com.alibaba.android.arouter.facade.service;

import com.alibaba.android.arouter.facade.template.IProvider;
import java.lang.reflect.Type;

public interface SerializationService extends IProvider {
   @Deprecated
   <T> T json2Object(String var1, Class<T> var2);

   String object2Json(Object var1);

   <T> T parseObject(String var1, Type var2);
}
