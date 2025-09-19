package kotlin.reflect.jvm.internal.impl.resolve.scopes.receivers;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;

public final class ContextReceiver extends AbstractReceiverValue implements ImplicitReceiver {
   private final CallableDescriptor declarationDescriptor;

   public ContextReceiver(CallableDescriptor var1, KotlinType var2, ReceiverValue var3) {
      Intrinsics.checkNotNullParameter(var1, "declarationDescriptor");
      Intrinsics.checkNotNullParameter(var2, "receiverType");
      super(var2, var3);
      this.declarationDescriptor = var1;
   }

   public CallableDescriptor getDeclarationDescriptor() {
      return this.declarationDescriptor;
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("Cxt { ");
      var1.append(this.getDeclarationDescriptor());
      var1.append(" }");
      return var1.toString();
   }
}
