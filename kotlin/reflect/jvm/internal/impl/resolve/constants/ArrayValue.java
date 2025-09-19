package kotlin.reflect.jvm.internal.impl.resolve.constants;

import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;

public class ArrayValue extends ConstantValue<List<? extends ConstantValue<?>>> {
   private final Function1<ModuleDescriptor, KotlinType> computeType;

   public ArrayValue(List<? extends ConstantValue<?>> var1, Function1<? super ModuleDescriptor, ? extends KotlinType> var2) {
      Intrinsics.checkNotNullParameter(var1, "value");
      Intrinsics.checkNotNullParameter(var2, "computeType");
      super(var1);
      this.computeType = var2;
   }

   public KotlinType getType(ModuleDescriptor var1) {
      Intrinsics.checkNotNullParameter(var1, "module");
      KotlinType var2 = (KotlinType)this.computeType.invoke(var1);
      if (!KotlinBuiltIns.isArray(var2) && !KotlinBuiltIns.isPrimitiveArray(var2)) {
         KotlinBuiltIns.isUnsignedArrayType(var2);
      }

      return var2;
   }
}
