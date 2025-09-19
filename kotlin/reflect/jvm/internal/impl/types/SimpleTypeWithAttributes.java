package kotlin.reflect.jvm.internal.impl.types;

import kotlin.jvm.internal.Intrinsics;

final class SimpleTypeWithAttributes extends DelegatingSimpleTypeImpl {
   private final TypeAttributes attributes;

   public SimpleTypeWithAttributes(SimpleType var1, TypeAttributes var2) {
      Intrinsics.checkNotNullParameter(var1, "delegate");
      Intrinsics.checkNotNullParameter(var2, "attributes");
      super(var1);
      this.attributes = var2;
   }

   public TypeAttributes getAttributes() {
      return this.attributes;
   }

   public SimpleTypeWithAttributes replaceDelegate(SimpleType var1) {
      Intrinsics.checkNotNullParameter(var1, "delegate");
      return new SimpleTypeWithAttributes(var1, this.getAttributes());
   }
}
