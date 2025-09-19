package kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaLiteralAnnotationArgument;
import kotlin.reflect.jvm.internal.impl.name.Name;

public final class ReflectJavaLiteralAnnotationArgument extends ReflectJavaAnnotationArgument implements JavaLiteralAnnotationArgument {
   private final Object value;

   public ReflectJavaLiteralAnnotationArgument(Name var1, Object var2) {
      Intrinsics.checkNotNullParameter(var2, "value");
      super(var1, (DefaultConstructorMarker)null);
      this.value = var2;
   }

   public Object getValue() {
      return this.value;
   }
}
