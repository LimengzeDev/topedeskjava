package com.alibaba.fastjson.serializer;

public interface PropertyPreFilter extends SerializeFilter {
   boolean apply(JSONSerializer var1, Object var2, String var3);
}
