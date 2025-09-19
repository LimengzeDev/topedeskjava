package kotlin.reflect.jvm.internal.impl.types;

import kotlin.jvm.internal.Intrinsics;

public final class DynamicTypesKt {
   public static final boolean isDynamic(KotlinType var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      return var0.unwrap() instanceof DynamicType;
   }
}
