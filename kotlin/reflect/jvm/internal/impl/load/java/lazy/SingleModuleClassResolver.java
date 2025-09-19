package kotlin.reflect.jvm.internal.impl.load.java.lazy;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaClass;
import kotlin.reflect.jvm.internal.impl.resolve.jvm.JavaDescriptorResolver;

public final class SingleModuleClassResolver implements ModuleClassResolver {
   public JavaDescriptorResolver resolver;

   public final JavaDescriptorResolver getResolver() {
      JavaDescriptorResolver var1 = this.resolver;
      if (var1 != null) {
         return var1;
      } else {
         Intrinsics.throwUninitializedPropertyAccessException("resolver");
         return null;
      }
   }

   public ClassDescriptor resolveClass(JavaClass var1) {
      Intrinsics.checkNotNullParameter(var1, "javaClass");
      return this.getResolver().resolveClass(var1);
   }

   public final void setResolver(JavaDescriptorResolver var1) {
      Intrinsics.checkNotNullParameter(var1, "<set-?>");
      this.resolver = var1;
   }
}
