package kotlin.reflect.jvm.internal.impl.descriptors;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.receivers.ReceiverValue;

public abstract class DescriptorVisibility {
   protected DescriptorVisibility() {
   }

   public final Integer compareTo(DescriptorVisibility var1) {
      Intrinsics.checkNotNullParameter(var1, "visibility");
      return this.getDelegate().compareTo(var1.getDelegate());
   }

   public abstract Visibility getDelegate();

   public abstract String getInternalDisplayName();

   public final boolean isPublicAPI() {
      return this.getDelegate().isPublicAPI();
   }

   public abstract boolean isVisible(ReceiverValue var1, DeclarationDescriptorWithVisibility var2, DeclarationDescriptor var3, boolean var4);

   public abstract DescriptorVisibility normalize();

   public final String toString() {
      return this.getDelegate().toString();
   }
}
