package kotlin.reflect.jvm.internal.impl.types;

import kotlin.jvm.internal.Intrinsics;

final class NotNullSimpleType extends DelegatingSimpleTypeImpl {
   public NotNullSimpleType(SimpleType var1) {
      Intrinsics.checkNotNullParameter(var1, "delegate");
      super(var1);
   }

   public boolean isMarkedNullable() {
      return false;
   }

   public NotNullSimpleType replaceDelegate(SimpleType var1) {
      Intrinsics.checkNotNullParameter(var1, "delegate");
      return new NotNullSimpleType(var1);
   }
}
