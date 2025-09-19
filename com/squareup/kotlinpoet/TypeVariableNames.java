package com.squareup.kotlinpoet;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import javax.lang.model.element.Element;
import javax.lang.model.element.TypeParameterElement;
import javax.lang.model.type.TypeMirror;
import javax.lang.model.type.TypeVariable;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KType;
import kotlin.reflect.KTypeParameter;
import kotlin.reflect.KVariance;

@Metadata(
   d1 = {"\u0000\u0016\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\u0011\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0007¢\u0006\u0002\b\u0003\u001a\u0011\u0010\u0000\u001a\u00020\u0001*\u00020\u0004H\u0007¢\u0006\u0002\b\u0003\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0005¨\u0006\u0006"},
   d2 = {"asTypeVariableName", "Lcom/squareup/kotlinpoet/TypeVariableName;", "Ljavax/lang/model/element/TypeParameterElement;", "get", "Ljavax/lang/model/type/TypeVariable;", "Lkotlin/reflect/KTypeParameter;", "kotlinpoet"},
   k = 2,
   mv = {1, 7, 1},
   xi = 48
)
public final class TypeVariableNames {
   public static final TypeVariableName asTypeVariableName(KTypeParameter var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      TypeVariableName.Companion var5 = TypeVariableName.Companion;
      String var4 = var0.getName();
      Iterable var3 = (Iterable)var0.getUpperBounds();
      Collection var2 = (Collection)(new ArrayList(CollectionsKt.collectionSizeOrDefault(var3, 10)));
      Iterator var10 = var3.iterator();

      while(var10.hasNext()) {
         var2.add(ParameterizedTypeNames.asTypeName((KType)var10.next()));
      }

      Collection var12 = (Collection)((List)var2);
      TypeVariableName.Companion var6 = TypeVariableName.Companion;
      Object var9 = var12;
      if (var12.isEmpty()) {
         var9 = var6.getNULLABLE_ANY_LIST$kotlinpoet();
      }

      List var11 = (List)var9;
      KVariance var7 = var0.getVariance();
      int var1 = TypeVariableNames.WhenMappings.$EnumSwitchMapping$0[var7.ordinal()];
      KModifier var8;
      if (var1 != 1) {
         if (var1 != 2) {
            if (var1 != 3) {
               throw new NoWhenBranchMatchedException();
            }

            var8 = KModifier.OUT;
         } else {
            var8 = KModifier.IN;
         }
      } else {
         var8 = null;
      }

      return var5.of$kotlinpoet(var4, var11, var8);
   }

   public static final TypeVariableName get(TypeParameterElement var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      String var2 = var0.getSimpleName().toString();
      List var4 = var0.getBounds();
      Intrinsics.checkNotNullExpressionValue(var4, "bounds");
      Iterable var1 = (Iterable)var4;
      Collection var5 = (Collection)(new ArrayList(CollectionsKt.collectionSizeOrDefault(var1, 10)));
      Iterator var7 = var1.iterator();

      while(var7.hasNext()) {
         var5.add(TypeNames.get((TypeMirror)var7.next()));
      }

      Collection var8 = (Collection)((List)var5);
      TypeVariableName.Companion var3 = TypeVariableName.Companion;
      Object var6 = var8;
      if (var8.isEmpty()) {
         var6 = var3.getNULLABLE_ANY_LIST$kotlinpoet();
      }

      var4 = (List)var6;
      return TypeVariableName.Companion.of$kotlinpoet(var2, var4, (KModifier)null);
   }

   public static final TypeVariableName get(TypeVariable var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Element var1 = var0.asElement();
      Intrinsics.checkNotNull(var1, "null cannot be cast to non-null type javax.lang.model.element.TypeParameterElement");
      return get((TypeParameterElement)var1);
   }

   // $FF: synthetic class
   @Metadata(
      k = 3,
      mv = {1, 7, 1},
      xi = 48
   )
   public final class WhenMappings {
      public static final int[] $EnumSwitchMapping$0;

      static {
         int[] var0 = new int[KVariance.values().length];
         var0[KVariance.INVARIANT.ordinal()] = 1;
         var0[KVariance.IN.ordinal()] = 2;
         var0[KVariance.OUT.ordinal()] = 3;
         $EnumSwitchMapping$0 = var0;
      }
   }
}
