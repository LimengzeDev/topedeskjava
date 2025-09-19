package com.tpln.core.utils;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.TypeReference;
import com.alibaba.fastjson.parser.Feature;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J)\u0010\u0003\u001a\u0004\u0018\u0001H\u0004\"\u0004\b\u0000\u0010\u00042\u0006\u0010\u0005\u001a\u00020\u00062\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u0002H\u00040\b¢\u0006\u0002\u0010\tJ*\u0010\n\u001a\n\u0012\u0004\u0012\u0002H\u0004\u0018\u00010\u000b\"\u0004\b\u0000\u0010\u00042\u0006\u0010\u0005\u001a\u00020\u00062\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u0002H\u00040\bJ.\u0010\f\u001a\"\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0001\u0018\u00010\rj\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0001\u0018\u0001`\u000e2\u0006\u0010\u0005\u001a\u00020\u0006J\u000e\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u0001J\u0014\u0010\u0011\u001a\u00020\u00062\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00010\u000bJ*\u0010\u0013\u001a\u00020\u00062\"\u0010\u0014\u001a\u001e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\rj\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u0001`\u000e¨\u0006\u0015"},
   d2 = {"Lcom/tpln/core/utils/FastJsonUtil;", "", "()V", "fromJson", "T", "json", "", "clazz", "Ljava/lang/Class;", "(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;", "fromJsonArray", "", "fromJsonToMap", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "toJson", "obj", "toJsonArray", "list", "toJsonObjectMap", "map", "core_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public final class FastJsonUtil {
   public static final FastJsonUtil INSTANCE = new FastJsonUtil();

   private FastJsonUtil() {
   }

   public final <T> T fromJson(String var1, Class<T> var2) {
      Intrinsics.checkNotNullParameter(var1, "json");
      Intrinsics.checkNotNullParameter(var2, "clazz");
      return JSON.parseObject(var1, var2);
   }

   public final <T> List<T> fromJsonArray(String var1, Class<T> var2) {
      Intrinsics.checkNotNullParameter(var1, "json");
      Intrinsics.checkNotNullParameter(var2, "clazz");
      return JSON.parseArray(var1, var2);
   }

   public final HashMap<String, Object> fromJsonToMap(String var1) {
      Intrinsics.checkNotNullParameter(var1, "json");
      return (HashMap)JSON.parseObject(var1, (TypeReference)(new TypeReference<HashMap<String, Object>>() {
      }), new Feature[0]);
   }

   public final String toJson(Object var1) {
      Intrinsics.checkNotNullParameter(var1, "obj");
      String var2 = JSON.toJSONString(var1);
      Intrinsics.checkNotNullExpressionValue(var2, "toJSONString(obj)");
      return var2;
   }

   public final String toJsonArray(List<? extends Object> var1) {
      Intrinsics.checkNotNullParameter(var1, "list");
      String var2 = JSON.toJSONString(var1);
      Intrinsics.checkNotNullExpressionValue(var2, "toJSONString(list)");
      return var2;
   }

   public final String toJsonObjectMap(HashMap<Object, Object> var1) {
      Intrinsics.checkNotNullParameter(var1, "map");
      String var2 = JSON.toJSONString(var1);
      Intrinsics.checkNotNullExpressionValue(var2, "toJSONString(map)");
      return var2;
   }
}
