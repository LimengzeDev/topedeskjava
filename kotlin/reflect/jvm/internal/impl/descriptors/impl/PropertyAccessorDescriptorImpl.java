package kotlin.reflect.jvm.internal.impl.descriptors.impl;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibility;
import kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyAccessorDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ReceiverParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.types.TypeSubstitutor;

public abstract class PropertyAccessorDescriptorImpl extends DeclarationDescriptorNonRootImpl implements PropertyAccessorDescriptor {
   static final boolean $assertionsDisabled = false;
   private final PropertyDescriptor correspondingProperty;
   private FunctionDescriptor initialSignatureDescriptor;
   private boolean isDefault;
   private final boolean isExternal;
   private final boolean isInline;
   private final CallableMemberDescriptor.Kind kind;
   private final Modality modality;
   private DescriptorVisibility visibility;

   // $FF: synthetic method
   private static void $$$reportNull$$$0(int var0) {
      String var2;
      switch (var0) {
         case 6:
         case 8:
         case 9:
         case 10:
         case 11:
         case 12:
         case 13:
         case 14:
            var2 = "@NotNull method %s.%s must not return null";
            break;
         case 7:
         default:
            var2 = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
      }

      byte var1;
      switch (var0) {
         case 6:
         case 8:
         case 9:
         case 10:
         case 11:
         case 12:
         case 13:
         case 14:
            var1 = 2;
            break;
         case 7:
         default:
            var1 = 3;
      }

      Object[] var3 = new Object[var1];
      switch (var0) {
         case 1:
            var3[0] = "visibility";
            break;
         case 2:
            var3[0] = "correspondingProperty";
            break;
         case 3:
            var3[0] = "annotations";
            break;
         case 4:
            var3[0] = "name";
            break;
         case 5:
            var3[0] = "source";
            break;
         case 6:
         case 8:
         case 9:
         case 10:
         case 11:
         case 12:
         case 13:
         case 14:
            var3[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/PropertyAccessorDescriptorImpl";
            break;
         case 7:
            var3[0] = "substitutor";
            break;
         case 15:
            var3[0] = "overriddenDescriptors";
            break;
         default:
            var3[0] = "modality";
      }

      switch (var0) {
         case 6:
            var3[1] = "getKind";
            break;
         case 7:
         default:
            var3[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/PropertyAccessorDescriptorImpl";
            break;
         case 8:
            var3[1] = "getTypeParameters";
            break;
         case 9:
            var3[1] = "getModality";
            break;
         case 10:
            var3[1] = "getVisibility";
            break;
         case 11:
            var3[1] = "getCorrespondingVariable";
            break;
         case 12:
            var3[1] = "getCorrespondingProperty";
            break;
         case 13:
            var3[1] = "getContextReceiverParameters";
            break;
         case 14:
            var3[1] = "getOverriddenDescriptors";
      }

      switch (var0) {
         case 6:
         case 8:
         case 9:
         case 10:
         case 11:
         case 12:
         case 13:
         case 14:
            break;
         case 7:
            var3[2] = "substitute";
            break;
         case 15:
            var3[2] = "setOverriddenDescriptors";
            break;
         default:
            var3[2] = "<init>";
      }

      var2 = String.format(var2, var3);
      Object var4;
      switch (var0) {
         case 6:
         case 8:
         case 9:
         case 10:
         case 11:
         case 12:
         case 13:
         case 14:
            var4 = new IllegalStateException(var2);
            break;
         case 7:
         default:
            var4 = new IllegalArgumentException(var2);
      }

      throw var4;
   }

   public PropertyAccessorDescriptorImpl(Modality var1, DescriptorVisibility var2, PropertyDescriptor var3, Annotations var4, Name var5, boolean var6, boolean var7, boolean var8, CallableMemberDescriptor.Kind var9, SourceElement var10) {
      if (var1 == null) {
         $$$reportNull$$$0(0);
      }

      if (var2 == null) {
         $$$reportNull$$$0(1);
      }

      if (var3 == null) {
         $$$reportNull$$$0(2);
      }

      if (var4 == null) {
         $$$reportNull$$$0(3);
      }

      if (var5 == null) {
         $$$reportNull$$$0(4);
      }

      if (var10 == null) {
         $$$reportNull$$$0(5);
      }

      super(var3.getContainingDeclaration(), var4, var5, var10);
      this.initialSignatureDescriptor = null;
      this.modality = var1;
      this.visibility = var2;
      this.correspondingProperty = var3;
      this.isDefault = var6;
      this.isExternal = var7;
      this.isInline = var8;
      this.kind = var9;
   }

   public PropertyAccessorDescriptor copy(DeclarationDescriptor var1, Modality var2, DescriptorVisibility var3, CallableMemberDescriptor.Kind var4, boolean var5) {
      throw new UnsupportedOperationException("Accessors must be copied by the corresponding property");
   }

   public List<ReceiverParameterDescriptor> getContextReceiverParameters() {
      List var1 = this.getCorrespondingProperty().getContextReceiverParameters();
      if (var1 == null) {
         $$$reportNull$$$0(13);
      }

      return var1;
   }

   public PropertyDescriptor getCorrespondingProperty() {
      PropertyDescriptor var1 = this.correspondingProperty;
      if (var1 == null) {
         $$$reportNull$$$0(12);
      }

      return var1;
   }

   public ReceiverParameterDescriptor getDispatchReceiverParameter() {
      return this.getCorrespondingProperty().getDispatchReceiverParameter();
   }

   public ReceiverParameterDescriptor getExtensionReceiverParameter() {
      return this.getCorrespondingProperty().getExtensionReceiverParameter();
   }

   public FunctionDescriptor getInitialSignatureDescriptor() {
      return this.initialSignatureDescriptor;
   }

   public CallableMemberDescriptor.Kind getKind() {
      CallableMemberDescriptor.Kind var1 = this.kind;
      if (var1 == null) {
         $$$reportNull$$$0(6);
      }

      return var1;
   }

   public Modality getModality() {
      Modality var1 = this.modality;
      if (var1 == null) {
         $$$reportNull$$$0(9);
      }

      return var1;
   }

   public abstract PropertyAccessorDescriptor getOriginal();

   protected Collection<PropertyAccessorDescriptor> getOverriddenDescriptors(boolean var1) {
      ArrayList var4 = new ArrayList(0);
      Iterator var3 = this.getCorrespondingProperty().getOverriddenDescriptors().iterator();

      while(var3.hasNext()) {
         PropertyDescriptor var2 = (PropertyDescriptor)var3.next();
         Object var5;
         if (var1) {
            var5 = var2.getGetter();
         } else {
            var5 = var2.getSetter();
         }

         if (var5 != null) {
            var4.add(var5);
         }
      }

      return var4;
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

   public DescriptorVisibility getVisibility() {
      DescriptorVisibility var1 = this.visibility;
      if (var1 == null) {
         $$$reportNull$$$0(10);
      }

      return var1;
   }

   public boolean hasSynthesizedParameterNames() {
      return false;
   }

   public boolean isActual() {
      return false;
   }

   public boolean isDefault() {
      return this.isDefault;
   }

   public boolean isExpect() {
      return false;
   }

   public boolean isExternal() {
      return this.isExternal;
   }

   public boolean isHiddenForResolutionEverywhereBesideSupercalls() {
      return false;
   }

   public boolean isHiddenToOvercomeSignatureClash() {
      return false;
   }

   public boolean isInfix() {
      return false;
   }

   public boolean isInline() {
      return this.isInline;
   }

   public boolean isOperator() {
      return false;
   }

   public boolean isSuspend() {
      return false;
   }

   public boolean isTailrec() {
      return false;
   }

   public FunctionDescriptor.CopyBuilder<? extends FunctionDescriptor> newCopyBuilder() {
      throw new UnsupportedOperationException("Accessors must be copied by the corresponding property");
   }

   public void setDefault(boolean var1) {
      this.isDefault = var1;
   }

   public void setInitialSignatureDescriptor(FunctionDescriptor var1) {
      this.initialSignatureDescriptor = var1;
   }

   public void setOverriddenDescriptors(Collection<? extends CallableMemberDescriptor> var1) {
      if (var1 == null) {
         $$$reportNull$$$0(15);
      }

   }

   public void setVisibility(DescriptorVisibility var1) {
      this.visibility = var1;
   }

   public FunctionDescriptor substitute(TypeSubstitutor var1) {
      if (var1 == null) {
         $$$reportNull$$$0(7);
      }

      throw new UnsupportedOperationException();
   }
}
