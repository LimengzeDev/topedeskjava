package kotlin.reflect.jvm.internal.impl.resolve.constants;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationDescriptor;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;

public final class AnnotationValue extends ConstantValue<AnnotationDescriptor> {
   public AnnotationValue(AnnotationDescriptor var1) {
      Intrinsics.checkNotNullParameter(var1, "value");
      super(var1);
   }

   public KotlinType getType(ModuleDescriptor var1) {
      Intrinsics.checkNotNullParameter(var1, "module");
      return ((AnnotationDescriptor)this.getValue()).getType();
   }
}
