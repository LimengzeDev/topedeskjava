package com.squareup.kotlinpoet;

import java.lang.reflect.ParameterizedType;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;
import kotlin.reflect.KClassifier;
import kotlin.reflect.KType;
import kotlin.reflect.KTypeParameter;

@Metadata(
   d1 = {"\u0000\u0018\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\u0011\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0007¢\u0006\u0002\b\u0003\u001a\n\u0010\u0004\u001a\u00020\u0005*\u00020\u0006¨\u0006\u0007"},
   d2 = {"asParameterizedTypeName", "Lcom/squareup/kotlinpoet/ParameterizedTypeName;", "Ljava/lang/reflect/ParameterizedType;", "get", "asTypeName", "Lcom/squareup/kotlinpoet/TypeName;", "Lkotlin/reflect/KType;", "kotlinpoet"},
   k = 2,
   mv = {1, 7, 1},
   xi = 48
)
public final class ParameterizedTypeNames {
   public static final TypeName asTypeName(KType var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      KClassifier var1 = var0.getClassifier();
      if (var1 instanceof KTypeParameter) {
         TypeVariableName var4 = TypeVariableNames.asTypeVariableName((KTypeParameter)var1);
         TypeName var2;
         if (var0.isMarkedNullable()) {
            var2 = TypeName.copy$default((TypeName)var4, true, (List)null, 2, (Object)null);
         } else {
            var2 = (TypeName)var4;
         }

         return var2;
      } else if (var1 != null && var1 instanceof KClass) {
         return ParameterizedTypeName.Companion.get$kotlinpoet((KClass)var1, var0.isMarkedNullable(), var0.getArguments());
      } else {
         StringBuilder var3 = new StringBuilder();
         var3.append("Cannot build TypeName for ");
         var3.append(var0);
         throw new IllegalArgumentException(var3.toString());
      }
   }

   public static final ParameterizedTypeName get(ParameterizedType var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      return ParameterizedTypeName.Companion.get$kotlinpoet(var0, (Map)(new LinkedHashMap()));
   }
}
