package kotlin.reflect.jvm.internal.impl.descriptors.impl;

import java.util.Collection;
import java.util.Collections;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorVisitor;
import kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibility;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertySetterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.name.SpecialNames;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;

public class PropertySetterDescriptorImpl extends PropertyAccessorDescriptorImpl implements PropertySetterDescriptor {
   static final boolean $assertionsDisabled = false;
   private final PropertySetterDescriptor original;
   private ValueParameterDescriptor parameter;

   // $FF: synthetic method
   private static void $$$reportNull$$$0(int var0) {
      String var2;
      switch (var0) {
         case 10:
         case 11:
         case 12:
         case 13:
            var2 = "@NotNull method %s.%s must not return null";
            break;
         default:
            var2 = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
      }

      byte var1;
      switch (var0) {
         case 10:
         case 11:
         case 12:
         case 13:
            var1 = 2;
            break;
         default:
            var1 = 3;
      }

      Object[] var3 = new Object[var1];
      switch (var0) {
         case 1:
         case 9:
            var3[0] = "annotations";
            break;
         case 2:
            var3[0] = "modality";
            break;
         case 3:
            var3[0] = "visibility";
            break;
         case 4:
            var3[0] = "kind";
            break;
         case 5:
            var3[0] = "source";
            break;
         case 6:
            var3[0] = "parameter";
            break;
         case 7:
            var3[0] = "setterDescriptor";
            break;
         case 8:
            var3[0] = "type";
            break;
         case 10:
         case 11:
         case 12:
         case 13:
            var3[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/PropertySetterDescriptorImpl";
            break;
         default:
            var3[0] = "correspondingProperty";
      }

      switch (var0) {
         case 10:
            var3[1] = "getOverriddenDescriptors";
            break;
         case 11:
            var3[1] = "getValueParameters";
            break;
         case 12:
            var3[1] = "getReturnType";
            break;
         case 13:
            var3[1] = "getOriginal";
            break;
         default:
            var3[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/PropertySetterDescriptorImpl";
      }

      switch (var0) {
         case 6:
            var3[2] = "initialize";
            break;
         case 7:
         case 8:
         case 9:
            var3[2] = "createSetterParameter";
         case 10:
         case 11:
         case 12:
         case 13:
            break;
         default:
            var3[2] = "<init>";
      }

      var2 = String.format(var2, var3);
      Object var4;
      switch (var0) {
         case 10:
         case 11:
         case 12:
         case 13:
            var4 = new IllegalStateException(var2);
            break;
         default:
            var4 = new IllegalArgumentException(var2);
      }

      throw var4;
   }

   public PropertySetterDescriptorImpl(PropertyDescriptor var1, Annotations var2, Modality var3, DescriptorVisibility var4, boolean var5, boolean var6, boolean var7, CallableMemberDescriptor.Kind var8, PropertySetterDescriptor var9, SourceElement var10) {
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

      if (var8 == null) {
         $$$reportNull$$$0(4);
      }

      if (var10 == null) {
         $$$reportNull$$$0(5);
      }

      StringBuilder var11 = new StringBuilder();
      var11.append("<set-");
      var11.append(var1.getName());
      var11.append(">");
      super(var3, var4, var1, var2, Name.special(var11.toString()), var5, var6, var7, var8, var10);
      if (var9 == null) {
         var9 = this;
      }

      this.original = (PropertySetterDescriptor)var9;
   }

   public static ValueParameterDescriptorImpl createSetterParameter(PropertySetterDescriptor var0, KotlinType var1, Annotations var2) {
      if (var0 == null) {
         $$$reportNull$$$0(7);
      }

      if (var1 == null) {
         $$$reportNull$$$0(8);
      }

      if (var2 == null) {
         $$$reportNull$$$0(9);
      }

      return new ValueParameterDescriptorImpl(var0, (ValueParameterDescriptor)null, 0, var2, SpecialNames.IMPLICIT_SET_PARAMETER, var1, false, false, false, (KotlinType)null, SourceElement.NO_SOURCE);
   }

   public <R, D> R accept(DeclarationDescriptorVisitor<R, D> var1, D var2) {
      return var1.visitPropertySetterDescriptor(this, var2);
   }

   public PropertySetterDescriptor getOriginal() {
      PropertySetterDescriptor var1 = this.original;
      if (var1 == null) {
         $$$reportNull$$$0(13);
      }

      return var1;
   }

   public Collection<? extends PropertySetterDescriptor> getOverriddenDescriptors() {
      Collection var1 = super.getOverriddenDescriptors(false);
      if (var1 == null) {
         $$$reportNull$$$0(10);
      }

      return var1;
   }

   public KotlinType getReturnType() {
      SimpleType var1 = DescriptorUtilsKt.getBuiltIns(this).getUnitType();
      if (var1 == null) {
         $$$reportNull$$$0(12);
      }

      return var1;
   }

   public List<ValueParameterDescriptor> getValueParameters() {
      ValueParameterDescriptor var1 = this.parameter;
      if (var1 != null) {
         List var2 = Collections.singletonList(var1);
         if (var2 == null) {
            $$$reportNull$$$0(11);
         }

         return var2;
      } else {
         throw new IllegalStateException();
      }
   }

   public void initialize(ValueParameterDescriptor var1) {
      if (var1 == null) {
         $$$reportNull$$$0(6);
      }

      this.parameter = var1;
   }
}
