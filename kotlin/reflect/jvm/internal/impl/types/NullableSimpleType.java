package kotlin.reflect.jvm.internal.impl.types;

import kotlin.jvm.internal.Intrinsics;

final class NullableSimpleType extends DelegatingSimpleTypeImpl {
   public NullableSimpleType(SimpleType var1) {
      Intrinsics.checkNotNullParameter(var1, "delegate");
      super(var1);
   }

   public boolean isMarkedNullable() {
      return true;
   }

   public NullableSimpleType replaceDelegate(SimpleType var1) {
      Intrinsics.checkNotNullParameter(var1, "delegate");
      return new NullableSimpleType(var1);
   }
}
