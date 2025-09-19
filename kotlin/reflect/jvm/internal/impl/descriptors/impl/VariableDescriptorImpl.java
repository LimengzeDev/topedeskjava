package kotlin.reflect.jvm.internal.impl.descriptors.impl;

import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ReceiverParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.VariableDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;

public abstract class VariableDescriptorImpl extends DeclarationDescriptorNonRootImpl implements VariableDescriptor {
   static final boolean $assertionsDisabled = false;
   protected KotlinType outType;

   // $FF: synthetic method
   private static void $$$reportNull$$$0(int var0) {
      String var2;
      switch (var0) {
         case 4:
         case 5:
         case 6:
         case 7:
         case 8:
         case 9:
         case 10:
            var2 = "@NotNull method %s.%s must not return null";
            break;
         default:
            var2 = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
      }

      byte var1;
      switch (var0) {
         case 4:
         case 5:
         case 6:
         case 7:
         case 8:
         case 9:
         case 10:
            var1 = 2;
            break;
         default:
            var1 = 3;
      }

      Object[] var3 = new Object[var1];
      switch (var0) {
         case 1:
            var3[0] = "annotations";
            break;
         case 2:
            var3[0] = "name";
            break;
         case 3:
            var3[0] = "source";
            break;
         case 4:
         case 5:
         case 6:
         case 7:
         case 8:
         case 9:
         case 10:
            var3[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/VariableDescriptorImpl";
            break;
         default:
            var3[0] = "containingDeclaration";
      }

      switch (var0) {
         case 4:
            var3[1] = "getType";
            break;
         case 5:
            var3[1] = "getOriginal";
            break;
         case 6:
            var3[1] = "getValueParameters";
            break;
         case 7:
            var3[1] = "getOverriddenDescriptors";
            break;
         case 8:
            var3[1] = "getTypeParameters";
            break;
         case 9:
            var3[1] = "getContextReceiverParameters";
            break;
         case 10:
            var3[1] = "getReturnType";
            break;
         default:
            var3[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/VariableDescriptorImpl";
      }

      switch (var0) {
         default:
            var3[2] = "<init>";
         case 4:
         case 5:
         case 6:
         case 7:
         case 8:
         case 9:
         case 10:
            var2 = String.format(var2, var3);
            Object var4;
            switch (var0) {
               case 4:
               case 5:
               case 6:
               case 7:
               case 8:
               case 9:
               case 10:
                  var4 = new IllegalStateException(var2);
                  break;
               default:
                  var4 = new IllegalArgumentException(var2);
            }

            throw var4;
      }
   }

   public VariableDescriptorImpl(DeclarationDescriptor var1, Annotations var2, Name var3, KotlinType var4, SourceElement var5) {
      if (var1 == null) {
         $$$reportNull$$$0(0);
      }

      if (var2 == null) {
         $$$reportNull$$$0(1);
      }

      if (var3 == null) {
         $$$reportNull$$$0(2);
      }

      if (var5 == null) {
         $$$reportNull$$$0(3);
      }

      super(var1, var2, var3, var5);
      this.outType = var4;
   }

   public List<ReceiverParameterDescriptor> getContextReceiverParameters() {
      List var1 = Collections.emptyList();
      if (var1 == null) {
         $$$reportNull$$$0(9);
      }

      return var1;
   }

   public ReceiverParameterDescriptor getDispatchReceiverParameter() {
      return null;
   }

   public ReceiverParameterDescriptor getExtensionReceiverParameter() {
      return null;
   }

   public VariableDescriptor getOriginal() {
      VariableDescriptor var1 = (VariableDescriptor)super.getOriginal();
      if (var1 == null) {
         $$$reportNull$$$0(5);
      }

      return var1;
   }

   public Collection<? extends CallableDescriptor> getOverriddenDescriptors() {
      Set var1 = Collections.emptySet();
      if (var1 == null) {
         $$$reportNull$$$0(7);
      }

      return var1;
   }

   public KotlinType getReturnType() {
      KotlinType var1 = this.getType();
      if (var1 == null) {
         $$$reportNull$$$0(10);
      }

      return var1;
   }

   public KotlinType getType() {
      KotlinType var1 = this.outType;
      if (var1 == null) {
         $$$reportNull$$$0(4);
      }

      return var1;
   }

   public List<TypeParameterDescriptor> getTypeParameters() {
      List var1 = Collections.emptyList();
      if (var1 == null) {
         $$$reportNull$$$0(8);
      }

      return var1;
   }

   public <V> V getUserData(CallableDescriptor.UserDataKey<V> var1) {
      return null;
   }

   public List<ValueParameterDescriptor> getValueParameters() {
      List var1 = Collections.emptyList();
      if (var1 == null) {
         $$$reportNull$$$0(6);
      }

      return var1;
   }

   public boolean hasSynthesizedParameterNames() {
      return false;
   }

   public boolean isConst() {
      return false;
   }

   public void setOutType(KotlinType var1) {
      this.outType = var1;
   }
}
