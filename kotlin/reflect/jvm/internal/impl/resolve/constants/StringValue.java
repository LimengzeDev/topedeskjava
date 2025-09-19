package kotlin.reflect.jvm.internal.impl.resolve.constants;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;

public final class StringValue extends ConstantValue<String> {
   public StringValue(String var1) {
      Intrinsics.checkNotNullParameter(var1, "value");
      super(var1);
   }

   public SimpleType getType(ModuleDescriptor var1) {
      Intrinsics.checkNotNullParameter(var1, "module");
      SimpleType var2 = var1.getBuiltIns().getStringType();
      Intrinsics.checkNotNullExpressionValue(var2, "module.builtIns.stringType");
      return var2;
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append('"');
      var1.append((String)this.getValue());
      var1.append('"');
      return var1.toString();
   }
}
