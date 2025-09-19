package kotlin.reflect.jvm.internal.impl.descriptors;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.reflect.jvm.internal.impl.builtins.UnsignedTypes;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.TypeUtils;

public final class ConstUtilKt {
   public static final boolean canBeUsedForConstVal(KotlinType var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      boolean var1;
      if ((!KotlinBuiltIns.isPrimitiveType(var0) && !UnsignedTypes.isUnsignedType(var0) || TypeUtils.isNullableType(var0)) && !KotlinBuiltIns.isString(var0)) {
         var1 = false;
      } else {
         var1 = true;
      }

      return var1;
   }
}
