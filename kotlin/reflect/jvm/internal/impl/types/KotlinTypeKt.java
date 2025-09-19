package kotlin.reflect.jvm.internal.impl.types;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorType;

public final class KotlinTypeKt {
   public static final boolean isError(KotlinType var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      UnwrappedType var2 = var0.unwrap();
      boolean var1;
      if (var2 instanceof ErrorType || var2 instanceof FlexibleType && ((FlexibleType)var2).getDelegate() instanceof ErrorType) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public static final boolean isNullable(KotlinType var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      return TypeUtils.isNullableType(var0);
   }
}
