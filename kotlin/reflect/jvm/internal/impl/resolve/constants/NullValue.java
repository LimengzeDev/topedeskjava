package kotlin.reflect.jvm.internal.impl.resolve.constants;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;

public final class NullValue extends ConstantValue<Void> {
   public NullValue() {
      super((Object)null);
   }

   public SimpleType getType(ModuleDescriptor var1) {
      Intrinsics.checkNotNullParameter(var1, "module");
      SimpleType var2 = var1.getBuiltIns().getNullableNothingType();
      Intrinsics.checkNotNullExpressionValue(var2, "module.builtIns.nullableNothingType");
      return var2;
   }
}
