package kotlin.reflect.jvm.internal.impl.descriptors.runtime.components;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.ErrorReporter;

public final class RuntimeErrorReporter implements ErrorReporter {
   public static final RuntimeErrorReporter INSTANCE = new RuntimeErrorReporter();

   private RuntimeErrorReporter() {
   }

   public void reportCannotInferVisibility(CallableMemberDescriptor var1) {
      Intrinsics.checkNotNullParameter(var1, "descriptor");
      StringBuilder var2 = new StringBuilder();
      var2.append("Cannot infer visibility for ");
      var2.append(var1);
      throw new IllegalStateException(var2.toString());
   }

   public void reportIncompleteHierarchy(ClassDescriptor var1, List<String> var2) {
      Intrinsics.checkNotNullParameter(var1, "descriptor");
      Intrinsics.checkNotNullParameter(var2, "unresolvedSuperClasses");
      StringBuilder var3 = new StringBuilder();
      var3.append("Incomplete hierarchy for class ");
      var3.append(var1.getName());
      var3.append(", unresolved classes ");
      var3.append(var2);
      throw new IllegalStateException(var3.toString());
   }
}
