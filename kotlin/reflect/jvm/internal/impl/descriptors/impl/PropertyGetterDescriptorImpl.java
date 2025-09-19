package kotlin.reflect.jvm.internal.impl.descriptors.impl;

import java.util.Collection;
import java.util.Collections;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorVisitor;
import kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibility;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyGetterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;

public class PropertyGetterDescriptorImpl extends PropertyAccessorDescriptorImpl implements PropertyGetterDescriptor {
   private final PropertyGetterDescriptor original;
   private KotlinType returnType;

   // $FF: synthetic method
   private static void $$$reportNull$$$0(int var0) {
      String var2;
      if (var0 != 6 && var0 != 7 && var0 != 8) {
         var2 = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
      } else {
         var2 = "@NotNull method %s.%s must not return null";
      }

      byte var1;
      if (var0 != 6 && var0 != 7 && var0 != 8) {
         var1 = 3;
      } else {
         var1 = 2;
      }

      Object[] var3 = new Object[var1];
      switch (var0) {
         case 1:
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
         case 7:
         case 8:
            var3[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/PropertyGetterDescriptorImpl";
            break;
         default:
            var3[0] = "correspondingProperty";
      }

      if (var0 != 6) {
         if (var0 != 7) {
            if (var0 != 8) {
               var3[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/PropertyGetterDescriptorImpl";
            } else {
               var3[1] = "getOriginal";
            }
         } else {
            var3[1] = "getValueParameters";
         }
      } else {
         var3[1] = "getOverriddenDescriptors";
      }

      if (var0 != 6 && var0 != 7 && var0 != 8) {
         var3[2] = "<init>";
      }

      var2 = String.format(var2, var3);
      Object var4;
      if (var0 != 6 && var0 != 7 && var0 != 8) {
         var4 = new IllegalArgumentException(var2);
      } else {
         var4 = new IllegalStateException(var2);
      }

      throw var4;
   }

   public PropertyGetterDescriptorImpl(PropertyDescriptor var1, Annotations var2, Modality var3, DescriptorVisibility var4, boolean var5, boolean var6, boolean var7, CallableMemberDescriptor.Kind var8, PropertyGetterDescriptor var9, SourceElement var10) {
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
      var11.append("<get-");
      var11.append(var1.getName());
      var11.append(">");
      super(var3, var4, var1, var2, Name.special(var11.toString()), var5, var6, var7, var8, var10);
      Object var12;
      if (var9 != null) {
         var12 = var9;
      } else {
         var12 = this;
      }

      this.original = (PropertyGetterDescriptor)var12;
   }

   public <R, D> R accept(DeclarationDescriptorVisitor<R, D> var1, D var2) {
      return var1.visitPropertyGetterDescriptor(this, var2);
   }

   public PropertyGetterDescriptor getOriginal() {
      PropertyGetterDescriptor var1 = this.original;
      if (var1 == null) {
         $$$reportNull$$$0(8);
      }

      return var1;
   }

   public Collection<? extends PropertyGetterDescriptor> getOverriddenDescriptors() {
      Collection var1 = super.getOverriddenDescriptors(true);
      if (var1 == null) {
         $$$reportNull$$$0(6);
      }

      return var1;
   }

   public KotlinType getReturnType() {
      return this.returnType;
   }

   public List<ValueParameterDescriptor> getValueParameters() {
      List var1 = Collections.emptyList();
      if (var1 == null) {
         $$$reportNull$$$0(7);
      }

      return var1;
   }

   public void initialize(KotlinType var1) {
      KotlinType var2 = var1;
      if (var1 == null) {
         var2 = this.getCorrespondingProperty().getType();
      }

      this.returnType = var2;
   }
}
