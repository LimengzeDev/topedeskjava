package kotlin.reflect.jvm.internal.impl.resolve.constants;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;

public final class BooleanValue extends ConstantValue<Boolean> {
   public BooleanValue(boolean var1) {
      super(var1);
   }

   public SimpleType getType(ModuleDescriptor var1) {
      Intrinsics.checkNotNullParameter(var1, "module");
      SimpleType var2 = var1.getBuiltIns().getBooleanType();
      Intrinsics.checkNotNullExpressionValue(var2, "module.builtIns.booleanType");
      return var2;
   }
}
