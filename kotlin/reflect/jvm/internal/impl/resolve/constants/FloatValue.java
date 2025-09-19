package kotlin.reflect.jvm.internal.impl.resolve.constants;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;

public final class FloatValue extends ConstantValue<Float> {
   public FloatValue(float var1) {
      super(var1);
   }

   public SimpleType getType(ModuleDescriptor var1) {
      Intrinsics.checkNotNullParameter(var1, "module");
      SimpleType var2 = var1.getBuiltIns().getFloatType();
      Intrinsics.checkNotNullExpressionValue(var2, "module.builtIns.floatType");
      return var2;
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append(((Number)this.getValue()).floatValue());
      var1.append(".toFloat()");
      return var1.toString();
   }
}
