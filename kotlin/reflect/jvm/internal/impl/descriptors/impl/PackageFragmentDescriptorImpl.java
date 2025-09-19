package kotlin.reflect.jvm.internal.impl.descriptors.impl;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorVisitor;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.name.FqName;

public abstract class PackageFragmentDescriptorImpl extends DeclarationDescriptorNonRootImpl implements PackageFragmentDescriptor {
   private final String debugString;
   private final FqName fqName;

   public PackageFragmentDescriptorImpl(ModuleDescriptor var1, FqName var2) {
      Intrinsics.checkNotNullParameter(var1, "module");
      Intrinsics.checkNotNullParameter(var2, "fqName");
      super((DeclarationDescriptor)var1, Annotations.Companion.getEMPTY(), var2.shortNameOrSpecial(), SourceElement.NO_SOURCE);
      this.fqName = var2;
      StringBuilder var3 = new StringBuilder();
      var3.append("package ");
      var3.append(var2);
      var3.append(" of ");
      var3.append(var1);
      this.debugString = var3.toString();
   }

   public <R, D> R accept(DeclarationDescriptorVisitor<R, D> var1, D var2) {
      Intrinsics.checkNotNullParameter(var1, "visitor");
      return var1.visitPackageFragmentDescriptor((PackageFragmentDescriptor)this, var2);
   }

   public ModuleDescriptor getContainingDeclaration() {
      DeclarationDescriptor var1 = super.getContainingDeclaration();
      Intrinsics.checkNotNull(var1, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ModuleDescriptor");
      return (ModuleDescriptor)var1;
   }

   public final FqName getFqName() {
      return this.fqName;
   }

   public SourceElement getSource() {
      SourceElement var1 = SourceElement.NO_SOURCE;
      Intrinsics.checkNotNullExpressionValue(var1, "NO_SOURCE");
      return var1;
   }

   public String toString() {
      return this.debugString;
   }
}
