package kotlin.reflect.jvm.internal.impl.types;

import kotlin.jvm.internal.Intrinsics;

public abstract class DelegatingSimpleTypeImpl extends DelegatingSimpleType {
   private final SimpleType delegate;

   public DelegatingSimpleTypeImpl(SimpleType var1) {
      Intrinsics.checkNotNullParameter(var1, "delegate");
      super();
      this.delegate = var1;
   }

   protected SimpleType getDelegate() {
      return this.delegate;
   }

   public SimpleType makeNullableAsSpecified(boolean var1) {
      return var1 == this.isMarkedNullable() ? (SimpleType)this : this.getDelegate().makeNullableAsSpecified(var1).replaceAttributes(this.getAttributes());
   }

   public SimpleType replaceAttributes(TypeAttributes var1) {
      Intrinsics.checkNotNullParameter(var1, "newAttributes");
      SimpleType var2;
      if (var1 != this.getAttributes()) {
         var2 = (SimpleType)(new SimpleTypeWithAttributes((SimpleType)this, var1));
      } else {
         var2 = (SimpleType)this;
      }

      return var2;
   }
}
