package com.alibaba.fastjson.serializer;

public interface PropertyFilter extends SerializeFilter {
   boolean apply(Object var1, String var2, Object var3);
}
