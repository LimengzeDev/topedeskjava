package kotlin.reflect.jvm.internal.impl.descriptors.deserialization;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SimpleFunctionDescriptor;

public interface PlatformDependentDeclarationFilter {
   boolean isFunctionAvailable(ClassDescriptor var1, SimpleFunctionDescriptor var2);

   public static final class All implements PlatformDependentDeclarationFilter {
      public static final All INSTANCE = new All();

      private All() {
      }

      public boolean isFunctionAvailable(ClassDescriptor var1, SimpleFunctionDescriptor var2) {
         Intrinsics.checkNotNullParameter(var1, "classDescriptor");
         Intrinsics.checkNotNullParameter(var2, "functionDescriptor");
         return true;
      }
   }

   public static final class NoPlatformDependent implements PlatformDependentDeclarationFilter {
      public static final NoPlatformDependent INSTANCE = new NoPlatformDependent();

      private NoPlatformDependent() {
      }

      public boolean isFunctionAvailable(ClassDescriptor var1, SimpleFunctionDescriptor var2) {
         Intrinsics.checkNotNullParameter(var1, "classDescriptor");
         Intrinsics.checkNotNullParameter(var2, "functionDescriptor");
         return var2.getAnnotations().hasAnnotation(PlatformDependentDeclarationFilterKt.getPLATFORM_DEPENDENT_ANNOTATION_FQ_NAME()) ^ true;
      }
   }
}
