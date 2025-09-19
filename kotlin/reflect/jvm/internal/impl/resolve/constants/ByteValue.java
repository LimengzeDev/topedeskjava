package kotlin.reflect.jvm.internal.impl.resolve.constants;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;

public final class ByteValue extends IntegerValueConstant<Byte> {
   public ByteValue(byte var1) {
      super(var1);
   }

   public SimpleType getType(ModuleDescriptor var1) {
      Intrinsics.checkNotNullParameter(var1, "module");
      SimpleType var2 = var1.getBuiltIns().getByteType();
      Intrinsics.checkNotNullExpressionValue(var2, "module.builtIns.byteType");
      return var2;
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append(((Number)this.getValue()).intValue());
      var1.append(".toByte()");
      return var1.toString();
   }
}
