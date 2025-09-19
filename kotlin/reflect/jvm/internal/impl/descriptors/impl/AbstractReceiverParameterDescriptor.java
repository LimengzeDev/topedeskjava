package kotlin.reflect.jvm.internal.impl.descriptors.impl;

import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorVisitor;
import kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibilities;
import kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibility;
import kotlin.reflect.jvm.internal.impl.descriptors.ParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ReceiverParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.name.SpecialNames;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.receivers.TransientReceiver;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.TypeSubstitutor;
import kotlin.reflect.jvm.internal.impl.types.Variance;

public abstract class AbstractReceiverParameterDescriptor extends DeclarationDescriptorImpl implements ReceiverParameterDescriptor {
   // $FF: synthetic method
   private static void $$$reportNull$$$0(int var0) {
      String var2;
      switch (var0) {
         case 2:
         case 3:
         case 4:
         case 5:
         case 6:
         case 7:
         case 8:
         case 9:
            var2 = "@NotNull method %s.%s must not return null";
            break;
         default:
            var2 = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
      }

      byte var1;
      switch (var0) {
         case 2:
         case 3:
         case 4:
         case 5:
         case 6:
         case 7:
         case 8:
         case 9:
            var1 = 2;
            break;
         default:
            var1 = 3;
      }

      Object[] var3 = new Object[var1];
      switch (var0) {
         case 1:
            var3[0] = "substitutor";
            break;
         case 2:
         case 3:
         case 4:
         case 5:
         case 6:
         case 7:
         case 8:
         case 9:
            var3[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/AbstractReceiverParameterDescriptor";
            break;
         default:
            var3[0] = "annotations";
      }

      switch (var0) {
         case 2:
            var3[1] = "getContextReceiverParameters";
            break;
         case 3:
            var3[1] = "getTypeParameters";
            break;
         case 4:
            var3[1] = "getType";
            break;
         case 5:
            var3[1] = "getValueParameters";
            break;
         case 6:
            var3[1] = "getOverriddenDescriptors";
            break;
         case 7:
            var3[1] = "getVisibility";
            break;
         case 8:
            var3[1] = "getOriginal";
            break;
         case 9:
            var3[1] = "getSource";
            break;
         default:
            var3[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/AbstractReceiverParameterDescriptor";
      }

      switch (var0) {
         case 1:
            var3[2] = "substitute";
         case 2:
         case 3:
         case 4:
         case 5:
         case 6:
         case 7:
         case 8:
         case 9:
            break;
         default:
            var3[2] = "<init>";
      }

      var2 = String.format(var2, var3);
      Object var4;
      switch (var0) {
         case 2:
         case 3:
         case 4:
         case 5:
         case 6:
         case 7:
         case 8:
         case 9:
            var4 = new IllegalStateException(var2);
            break;
         default:
            var4 = new IllegalArgumentException(var2);
      }

      throw var4;
   }

   public AbstractReceiverParameterDescriptor(Annotations var1) {
      if (var1 == null) {
         $$$reportNull$$$0(0);
      }

      super(var1, SpecialNames.THIS);
   }

   public <R, D> R accept(DeclarationDescriptorVisitor<R, D> var1, D var2) {
      return var1.visitReceiverParameterDescriptor(this, var2);
   }

   public List<ReceiverParameterDescriptor> getContextReceiverParameters() {
      List var1 = Collections.emptyList();
      if (var1 == null) {
         $$$reportNull$$$0(2);
      }

      return var1;
   }

   public ReceiverParameterDescriptor getDispatchReceiverParameter() {
      return null;
   }

   public ReceiverParameterDescriptor getExtensionReceiverParameter() {
      return null;
   }

   public ParameterDescriptor getOriginal() {
      return this;
   }

   public Collection<? extends CallableDescriptor> getOverriddenDescriptors() {
      Set var1 = Collections.emptySet();
      if (var1 == null) {
         $$$reportNull$$$0(6);
      }

      return var1;
   }

   public KotlinType getReturnType() {
      return this.getType();
   }

   public SourceElement getSource() {
      SourceElement var1 = SourceElement.NO_SOURCE;
      if (var1 == null) {
         $$$reportNull$$$0(9);
      }

      return var1;
   }

   public KotlinType getType() {
      KotlinType var1 = this.getValue().getType();
      if (var1 == null) {
         $$$reportNull$$$0(4);
      }

      return var1;
   }

   public List<TypeParameterDescriptor> getTypeParameters() {
      List var1 = Collections.emptyList();
      if (var1 == null) {
         $$$reportNull$$$0(3);
      }

      return var1;
   }

   public <V> V getUserData(CallableDescriptor.UserDataKey<V> var1) {
      return null;
   }

   public List<ValueParameterDescriptor> getValueParameters() {
      List var1 = Collections.emptyList();
      if (var1 == null) {
         $$$reportNull$$$0(5);
      }

      return var1;
   }

   public DescriptorVisibility getVisibility() {
      DescriptorVisibility var1 = DescriptorVisibilities.LOCAL;
      if (var1 == null) {
         $$$reportNull$$$0(7);
      }

      return var1;
   }

   public boolean hasSynthesizedParameterNames() {
      return false;
   }

   public ReceiverParameterDescriptor substitute(TypeSubstitutor var1) {
      if (var1 == null) {
         $$$reportNull$$$0(1);
      }

      if (var1.isEmpty()) {
         return this;
      } else {
         KotlinType var2;
         if (this.getContainingDeclaration() instanceof ClassDescriptor) {
            var2 = var1.substitute(this.getType(), Variance.OUT_VARIANCE);
         } else {
            var2 = var1.substitute(this.getType(), Variance.INVARIANT);
         }

         if (var2 == null) {
            return null;
         } else {
            return (ReceiverParameterDescriptor)(var2 == this.getType() ? this : new ReceiverParameterDescriptorImpl(this.getContainingDeclaration(), new TransientReceiver(var2), this.getAnnotations()));
         }
      }
   }
}
