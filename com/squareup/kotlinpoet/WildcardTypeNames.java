package com.squareup.kotlinpoet;

import java.lang.reflect.WildcardType;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u0011\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0007¢\u0006\u0002\b\u0003\u001a\u0011\u0010\u0000\u001a\u00020\u0001*\u00020\u0004H\u0007¢\u0006\u0002\b\u0003¨\u0006\u0005"},
   d2 = {"asWildcardTypeName", "Lcom/squareup/kotlinpoet/TypeName;", "Ljava/lang/reflect/WildcardType;", "get", "Ljavax/lang/model/type/WildcardType;", "kotlinpoet"},
   k = 2,
   mv = {1, 7, 1},
   xi = 48
)
public final class WildcardTypeNames {
   public static final TypeName get(WildcardType var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      return WildcardTypeName.Companion.get$kotlinpoet(var0, (Map)(new LinkedHashMap()));
   }

   public static final TypeName get(javax.lang.model.type.WildcardType var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      return WildcardTypeName.Companion.get$kotlinpoet(var0, (Map)(new LinkedHashMap()));
   }
}
