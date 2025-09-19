package kotlin.reflect.jvm.internal.impl.descriptors;

public interface DeclarationDescriptorVisitor<R, D> {
   R visitClassDescriptor(ClassDescriptor var1, D var2);

   R visitConstructorDescriptor(ConstructorDescriptor var1, D var2);

   R visitFunctionDescriptor(FunctionDescriptor var1, D var2);

   R visitModuleDeclaration(ModuleDescriptor var1, D var2);

   R visitPackageFragmentDescriptor(PackageFragmentDescriptor var1, D var2);

   R visitPackageViewDescriptor(PackageViewDescriptor var1, D var2);

   R visitPropertyDescriptor(PropertyDescriptor var1, D var2);

   R visitPropertyGetterDescriptor(PropertyGetterDescriptor var1, D var2);

   R visitPropertySetterDescriptor(PropertySetterDescriptor var1, D var2);

   R visitReceiverParameterDescriptor(ReceiverParameterDescriptor var1, D var2);

   R visitTypeAliasDescriptor(TypeAliasDescriptor var1, D var2);

   R visitTypeParameterDescriptor(TypeParameterDescriptor var1, D var2);

   R visitValueParameterDescriptor(ValueParameterDescriptor var1, D var2);
}
