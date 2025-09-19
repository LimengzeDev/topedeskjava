package kotlin.reflect.jvm.internal.impl.descriptors;

import kotlin.jvm.internal.Intrinsics;

public abstract class DelegatedDescriptorVisibility extends DescriptorVisibility {
   private final Visibility delegate;

   public DelegatedDescriptorVisibility(Visibility var1) {
      Intrinsics.checkNotNullParameter(var1, "delegate");
      super();
      this.delegate = var1;
   }

   public Visibility getDelegate() {
      return this.delegate;
   }

   public String getInternalDisplayName() {
      return this.getDelegate().getInternalDisplayName();
   }

   public DescriptorVisibility normalize() {
      DescriptorVisibility var1 = DescriptorVisibilities.toDescriptorVisibility(this.getDelegate().normalize());
      Intrinsics.checkNotNullExpressionValue(var1, "toDescriptorVisibility(delegate.normalize())");
      return var1;
   }
}
