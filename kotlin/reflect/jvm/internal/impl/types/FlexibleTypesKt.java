package kotlin.reflect.jvm.internal.impl.types;

import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

public final class FlexibleTypesKt {
   public static final FlexibleType asFlexibleType(KotlinType var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      UnwrappedType var1 = var0.unwrap();
      Intrinsics.checkNotNull(var1, "null cannot be cast to non-null type org.jetbrains.kotlin.types.FlexibleType");
      return (FlexibleType)var1;
   }

   public static final boolean isFlexible(KotlinType var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      return var0.unwrap() instanceof FlexibleType;
   }

   public static final SimpleType lowerIfFlexible(KotlinType var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      UnwrappedType var1 = var0.unwrap();
      SimpleType var2;
      if (var1 instanceof FlexibleType) {
         var2 = ((FlexibleType)var1).getLowerBound();
      } else {
         if (!(var1 instanceof SimpleType)) {
            throw new NoWhenBranchMatchedException();
         }

         var2 = (SimpleType)var1;
      }

      return var2;
   }

   public static final SimpleType upperIfFlexible(KotlinType var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      UnwrappedType var1 = var0.unwrap();
      SimpleType var2;
      if (var1 instanceof FlexibleType) {
         var2 = ((FlexibleType)var1).getUpperBound();
      } else {
         if (!(var1 instanceof SimpleType)) {
            throw new NoWhenBranchMatchedException();
         }

         var2 = (SimpleType)var1;
      }

      return var2;
   }
}
