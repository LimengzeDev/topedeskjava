package kotlin.reflect.jvm.internal.impl.resolve.constants;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;

public final class DoubleValue extends ConstantValue<Double> {
   public DoubleValue(double var1) {
      super(var1);
   }

   public SimpleType getType(ModuleDescriptor var1) {
      Intrinsics.checkNotNullParameter(var1, "module");
      SimpleType var2 = var1.getBuiltIns().getDoubleType();
      Intrinsics.checkNotNullExpressionValue(var2, "module.builtIns.doubleType");
      return var2;
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append(((Number)this.getValue()).doubleValue());
      var1.append(".toDouble()");
      return var1.toString();
   }
}
