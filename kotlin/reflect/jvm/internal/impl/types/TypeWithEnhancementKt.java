package kotlin.reflect.jvm.internal.impl.types;

import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

public final class TypeWithEnhancementKt {
   public static final KotlinType getEnhancement(KotlinType var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      if (var0 instanceof TypeWithEnhancement) {
         var0 = ((TypeWithEnhancement)var0).getEnhancement();
      } else {
         var0 = null;
      }

      return var0;
   }

   public static final UnwrappedType inheritEnhancement(UnwrappedType var0, KotlinType var1) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var1, "origin");
      return wrapEnhancement(var0, getEnhancement(var1));
   }

   public static final UnwrappedType inheritEnhancement(UnwrappedType var0, KotlinType var1, Function1<? super KotlinType, ? extends KotlinType> var2) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var1, "origin");
      Intrinsics.checkNotNullParameter(var2, "transform");
      var1 = getEnhancement(var1);
      if (var1 != null) {
         var1 = (KotlinType)var2.invoke(var1);
      } else {
         var1 = null;
      }

      return wrapEnhancement(var0, var1);
   }

   public static final UnwrappedType wrapEnhancement(UnwrappedType var0, KotlinType var1) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      if (var0 instanceof TypeWithEnhancement) {
         return wrapEnhancement(((TypeWithEnhancement)var0).getOrigin(), var1);
      } else if (var1 != null && !Intrinsics.areEqual(var1, var0)) {
         if (var0 instanceof SimpleType) {
            var0 = (UnwrappedType)(new SimpleTypeWithEnhancement((SimpleType)var0, var1));
         } else {
            if (!(var0 instanceof FlexibleType)) {
               throw new NoWhenBranchMatchedException();
            }

            var0 = (UnwrappedType)(new FlexibleTypeWithEnhancement((FlexibleType)var0, var1));
         }

         return var0;
      } else {
         return var0;
      }
   }
}
