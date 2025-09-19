package kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import java.util.List;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;

public interface ErrorReporter {
   ErrorReporter DO_NOTHING = new ErrorReporter() {
      // $FF: synthetic method
      private static void $$$reportNull$$$0(int var0) {
         Object[] var1 = new Object[3];
         if (var0 != 1) {
            var1[0] = "descriptor";
         } else {
            var1[0] = "unresolvedSuperClasses";
         }

         var1[1] = "kotlin/reflect/jvm/internal/impl/serialization/deserialization/ErrorReporter$1";
         if (var0 != 2) {
            var1[2] = "reportIncompleteHierarchy";
         } else {
            var1[2] = "reportCannotInferVisibility";
         }

         throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", var1));
      }

      public void reportCannotInferVisibility(CallableMemberDescriptor var1) {
         if (var1 == null) {
            $$$reportNull$$$0(2);
         }

      }

      public void reportIncompleteHierarchy(ClassDescriptor var1, List<String> var2) {
         if (var1 == null) {
            $$$reportNull$$$0(0);
         }

         if (var2 == null) {
            $$$reportNull$$$0(1);
         }

      }
   };

   void reportCannotInferVisibility(CallableMemberDescriptor var1);

   void reportIncompleteHierarchy(ClassDescriptor var1, List<String> var2);
}
