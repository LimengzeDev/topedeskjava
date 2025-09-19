package kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;

public final class JavaDescriptorUtilKt {
   public static final boolean isJavaField(PropertyDescriptor var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      boolean var1;
      if (var0.getGetter() == null) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }
}
