package kotlin.reflect.jvm.internal.impl.resolve.scopes.receivers;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;

public final class ContextClassReceiver extends AbstractReceiverValue implements ImplicitReceiver {
   private final ClassDescriptor classDescriptor;

   public ContextClassReceiver(ClassDescriptor var1, KotlinType var2, ReceiverValue var3) {
      Intrinsics.checkNotNullParameter(var1, "classDescriptor");
      Intrinsics.checkNotNullParameter(var2, "receiverType");
      super(var2, var3);
      this.classDescriptor = var1;
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append(this.getType());
      var1.append(": Ctx { ");
      var1.append(this.classDescriptor);
      var1.append(" }");
      return var1.toString();
   }
}
