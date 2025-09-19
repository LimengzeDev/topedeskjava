package kotlin.reflect.jvm.internal;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ReceiverParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.DeclarationDescriptorVisitorEmptyBodies;

@Metadata(
   d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0010\u0018\u00002\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\r\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J!\u0010\u0007\u001a\u0006\u0012\u0002\b\u00030\u00022\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0003H\u0016¢\u0006\u0002\u0010\u000bJ!\u0010\f\u001a\u0006\u0012\u0002\b\u00030\u00022\u0006\u0010\b\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\u0003H\u0016¢\u0006\u0002\u0010\u000eR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"},
   d2 = {"Lkotlin/reflect/jvm/internal/CreateKCallableVisitor;", "Lkotlin/reflect/jvm/internal/impl/descriptors/impl/DeclarationDescriptorVisitorEmptyBodies;", "Lkotlin/reflect/jvm/internal/KCallableImpl;", "", "container", "Lkotlin/reflect/jvm/internal/KDeclarationContainerImpl;", "(Lkotlin/reflect/jvm/internal/KDeclarationContainerImpl;)V", "visitFunctionDescriptor", "descriptor", "Lkotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor;", "data", "(Lorg/jetbrains/kotlin/descriptors/FunctionDescriptor;Lkotlin/Unit;)Lkotlin/reflect/jvm/internal/KCallableImpl;", "visitPropertyDescriptor", "Lkotlin/reflect/jvm/internal/impl/descriptors/PropertyDescriptor;", "(Lorg/jetbrains/kotlin/descriptors/PropertyDescriptor;Lkotlin/Unit;)Lkotlin/reflect/jvm/internal/KCallableImpl;", "kotlin-reflection"},
   k = 1,
   mv = {1, 7, 1},
   xi = 48
)
public class CreateKCallableVisitor extends DeclarationDescriptorVisitorEmptyBodies<KCallableImpl<?>, Unit> {
   private final KDeclarationContainerImpl container;

   public CreateKCallableVisitor(KDeclarationContainerImpl var1) {
      Intrinsics.checkNotNullParameter(var1, "container");
      super();
      this.container = var1;
   }

   public KCallableImpl<?> visitFunctionDescriptor(FunctionDescriptor var1, Unit var2) {
      Intrinsics.checkNotNullParameter(var1, "descriptor");
      Intrinsics.checkNotNullParameter(var2, "data");
      return (KCallableImpl)(new KFunctionImpl(this.container, var1));
   }

   public KCallableImpl<?> visitPropertyDescriptor(PropertyDescriptor var1, Unit var2) {
      Intrinsics.checkNotNullParameter(var1, "descriptor");
      Intrinsics.checkNotNullParameter(var2, "data");
      ReceiverParameterDescriptor var5 = var1.getDispatchReceiverParameter();
      byte var4 = 0;
      int var3;
      if (var5 != null) {
         var3 = 1;
      } else {
         var3 = 0;
      }

      if (var1.getExtensionReceiverParameter() != null) {
         var4 = 1;
      }

      var3 += var4;
      if (var1.isVar()) {
         if (var3 == 0) {
            return (KCallableImpl)(new KMutableProperty0Impl(this.container, var1));
         }

         if (var3 == 1) {
            return (KCallableImpl)(new KMutableProperty1Impl(this.container, var1));
         }

         if (var3 == 2) {
            return (KCallableImpl)(new KMutableProperty2Impl(this.container, var1));
         }
      } else {
         if (var3 == 0) {
            return (KCallableImpl)(new KProperty0Impl(this.container, var1));
         }

         if (var3 == 1) {
            return (KCallableImpl)(new KProperty1Impl(this.container, var1));
         }

         if (var3 == 2) {
            return (KCallableImpl)(new KProperty2Impl(this.container, var1));
         }
      }

      StringBuilder var6 = new StringBuilder();
      var6.append("Unsupported property: ");
      var6.append(var1);
      throw new KotlinReflectionInternalError(var6.toString());
   }
}
