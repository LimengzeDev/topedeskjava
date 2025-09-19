package kotlin.reflect.jvm.internal.impl.resolve;

import java.util.Collections;
import kotlin.reflect.jvm.internal.impl.builtins.StandardNames;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ConstructorDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibilities;
import kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibility;
import kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyGetterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertySetterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ReceiverParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SimpleFunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.ClassConstructorDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.PropertyGetterDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.PropertySetterDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.ReceiverParameterDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.SimpleFunctionDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.ValueParameterDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.receivers.ContextClassReceiver;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.receivers.ContextReceiver;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.receivers.ExtensionReceiver;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.receivers.ReceiverValue;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.Variance;

public class DescriptorFactory {
   // $FF: synthetic method
   private static void $$$reportNull$$$0(int var0) {
      String var2;
      if (var0 != 12 && var0 != 23 && var0 != 25) {
         var2 = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
      } else {
         var2 = "@NotNull method %s.%s must not return null";
      }

      byte var1;
      if (var0 != 12 && var0 != 23 && var0 != 25) {
         var1 = 3;
      } else {
         var1 = 2;
      }

      Object[] var3 = new Object[var1];
      switch (var0) {
         case 1:
         case 4:
         case 8:
         case 14:
         case 16:
         case 18:
         case 30:
         case 32:
         case 34:
            var3[0] = "annotations";
            break;
         case 2:
         case 5:
         case 9:
            var3[0] = "parameterAnnotations";
            break;
         case 3:
         case 7:
         case 13:
         case 15:
         case 17:
         default:
            var3[0] = "propertyDescriptor";
            break;
         case 6:
         case 11:
         case 19:
            var3[0] = "sourceElement";
            break;
         case 10:
            var3[0] = "visibility";
            break;
         case 12:
         case 23:
         case 25:
            var3[0] = "kotlin/reflect/jvm/internal/impl/resolve/DescriptorFactory";
            break;
         case 20:
            var3[0] = "containingClass";
            break;
         case 21:
            var3[0] = "source";
            break;
         case 22:
         case 24:
            var3[0] = "enumClass";
            break;
         case 26:
         case 27:
         case 28:
            var3[0] = "descriptor";
            break;
         case 29:
         case 31:
         case 33:
            var3[0] = "owner";
      }

      if (var0 != 12) {
         if (var0 != 23) {
            if (var0 != 25) {
               var3[1] = "kotlin/reflect/jvm/internal/impl/resolve/DescriptorFactory";
            } else {
               var3[1] = "createEnumValueOfMethod";
            }
         } else {
            var3[1] = "createEnumValuesMethod";
         }
      } else {
         var3[1] = "createSetter";
      }

      switch (var0) {
         case 3:
         case 4:
         case 5:
         case 6:
         case 7:
         case 8:
         case 9:
         case 10:
         case 11:
            var3[2] = "createSetter";
         case 12:
         case 23:
         case 25:
            break;
         case 13:
         case 14:
            var3[2] = "createDefaultGetter";
            break;
         case 15:
         case 16:
         case 17:
         case 18:
         case 19:
            var3[2] = "createGetter";
            break;
         case 20:
         case 21:
            var3[2] = "createPrimaryConstructorForObject";
            break;
         case 22:
            var3[2] = "createEnumValuesMethod";
            break;
         case 24:
            var3[2] = "createEnumValueOfMethod";
            break;
         case 26:
            var3[2] = "isEnumValuesMethod";
            break;
         case 27:
            var3[2] = "isEnumValueOfMethod";
            break;
         case 28:
            var3[2] = "isEnumSpecialMethod";
            break;
         case 29:
         case 30:
            var3[2] = "createExtensionReceiverParameterForCallable";
            break;
         case 31:
         case 32:
            var3[2] = "createContextReceiverParameterForCallable";
            break;
         case 33:
         case 34:
            var3[2] = "createContextReceiverParameterForClass";
            break;
         default:
            var3[2] = "createDefaultSetter";
      }

      var2 = String.format(var2, var3);
      Object var4;
      if (var0 != 12 && var0 != 23 && var0 != 25) {
         var4 = new IllegalArgumentException(var2);
      } else {
         var4 = new IllegalStateException(var2);
      }

      throw var4;
   }

   public static ReceiverParameterDescriptor createContextReceiverParameterForCallable(CallableDescriptor var0, KotlinType var1, Annotations var2) {
      if (var0 == null) {
         $$$reportNull$$$0(31);
      }

      if (var2 == null) {
         $$$reportNull$$$0(32);
      }

      Object var3 = null;
      ReceiverParameterDescriptorImpl var4;
      if (var1 == null) {
         var4 = (ReceiverParameterDescriptorImpl)var3;
      } else {
         var4 = new ReceiverParameterDescriptorImpl(var0, new ContextReceiver(var0, var1, (ReceiverValue)null), var2);
      }

      return var4;
   }

   public static ReceiverParameterDescriptor createContextReceiverParameterForClass(ClassDescriptor var0, KotlinType var1, Annotations var2) {
      if (var0 == null) {
         $$$reportNull$$$0(33);
      }

      if (var2 == null) {
         $$$reportNull$$$0(34);
      }

      Object var3 = null;
      ReceiverParameterDescriptorImpl var4;
      if (var1 == null) {
         var4 = (ReceiverParameterDescriptorImpl)var3;
      } else {
         var4 = new ReceiverParameterDescriptorImpl(var0, new ContextClassReceiver(var0, var1, (ReceiverValue)null), var2);
      }

      return var4;
   }

   public static PropertyGetterDescriptorImpl createDefaultGetter(PropertyDescriptor var0, Annotations var1) {
      if (var0 == null) {
         $$$reportNull$$$0(13);
      }

      if (var1 == null) {
         $$$reportNull$$$0(14);
      }

      return createGetter(var0, var1, true, false, false);
   }

   public static PropertySetterDescriptorImpl createDefaultSetter(PropertyDescriptor var0, Annotations var1, Annotations var2) {
      if (var0 == null) {
         $$$reportNull$$$0(0);
      }

      if (var1 == null) {
         $$$reportNull$$$0(1);
      }

      if (var2 == null) {
         $$$reportNull$$$0(2);
      }

      return createSetter(var0, var1, var2, true, false, false, var0.getSource());
   }

   public static SimpleFunctionDescriptor createEnumValueOfMethod(ClassDescriptor var0) {
      if (var0 == null) {
         $$$reportNull$$$0(24);
      }

      SimpleFunctionDescriptorImpl var2 = SimpleFunctionDescriptorImpl.create(var0, Annotations.Companion.getEMPTY(), StandardNames.ENUM_VALUE_OF, CallableMemberDescriptor.Kind.SYNTHESIZED, var0.getSource());
      ValueParameterDescriptorImpl var1 = new ValueParameterDescriptorImpl(var2, (ValueParameterDescriptor)null, 0, Annotations.Companion.getEMPTY(), Name.identifier("value"), DescriptorUtilsKt.getBuiltIns(var0).getStringType(), false, false, false, (KotlinType)null, var0.getSource());
      SimpleFunctionDescriptorImpl var3 = var2.initialize((ReceiverParameterDescriptor)null, (ReceiverParameterDescriptor)null, Collections.emptyList(), Collections.emptyList(), Collections.singletonList(var1), var0.getDefaultType(), Modality.FINAL, DescriptorVisibilities.PUBLIC);
      if (var3 == null) {
         $$$reportNull$$$0(25);
      }

      return var3;
   }

   public static SimpleFunctionDescriptor createEnumValuesMethod(ClassDescriptor var0) {
      if (var0 == null) {
         $$$reportNull$$$0(22);
      }

      SimpleFunctionDescriptorImpl var1 = SimpleFunctionDescriptorImpl.create(var0, Annotations.Companion.getEMPTY(), StandardNames.ENUM_VALUES, CallableMemberDescriptor.Kind.SYNTHESIZED, var0.getSource()).initialize((ReceiverParameterDescriptor)null, (ReceiverParameterDescriptor)null, Collections.emptyList(), Collections.emptyList(), Collections.emptyList(), DescriptorUtilsKt.getBuiltIns(var0).getArrayType(Variance.INVARIANT, var0.getDefaultType()), Modality.FINAL, DescriptorVisibilities.PUBLIC);
      if (var1 == null) {
         $$$reportNull$$$0(23);
      }

      return var1;
   }

   public static ReceiverParameterDescriptor createExtensionReceiverParameterForCallable(CallableDescriptor var0, KotlinType var1, Annotations var2) {
      if (var0 == null) {
         $$$reportNull$$$0(29);
      }

      if (var2 == null) {
         $$$reportNull$$$0(30);
      }

      Object var3 = null;
      ReceiverParameterDescriptorImpl var4;
      if (var1 == null) {
         var4 = (ReceiverParameterDescriptorImpl)var3;
      } else {
         var4 = new ReceiverParameterDescriptorImpl(var0, new ExtensionReceiver(var0, var1, (ReceiverValue)null), var2);
      }

      return var4;
   }

   public static PropertyGetterDescriptorImpl createGetter(PropertyDescriptor var0, Annotations var1, boolean var2, boolean var3, boolean var4) {
      if (var0 == null) {
         $$$reportNull$$$0(15);
      }

      if (var1 == null) {
         $$$reportNull$$$0(16);
      }

      return createGetter(var0, var1, var2, var3, var4, var0.getSource());
   }

   public static PropertyGetterDescriptorImpl createGetter(PropertyDescriptor var0, Annotations var1, boolean var2, boolean var3, boolean var4, SourceElement var5) {
      if (var0 == null) {
         $$$reportNull$$$0(17);
      }

      if (var1 == null) {
         $$$reportNull$$$0(18);
      }

      if (var5 == null) {
         $$$reportNull$$$0(19);
      }

      return new PropertyGetterDescriptorImpl(var0, var1, var0.getModality(), var0.getVisibility(), var2, var3, var4, CallableMemberDescriptor.Kind.DECLARATION, (PropertyGetterDescriptor)null, var5);
   }

   public static ClassConstructorDescriptorImpl createPrimaryConstructorForObject(ClassDescriptor var0, SourceElement var1) {
      if (var0 == null) {
         $$$reportNull$$$0(20);
      }

      if (var1 == null) {
         $$$reportNull$$$0(21);
      }

      return new DefaultClassConstructorDescriptor(var0, var1, false);
   }

   public static PropertySetterDescriptorImpl createSetter(PropertyDescriptor var0, Annotations var1, Annotations var2, boolean var3, boolean var4, boolean var5, DescriptorVisibility var6, SourceElement var7) {
      if (var0 == null) {
         $$$reportNull$$$0(7);
      }

      if (var1 == null) {
         $$$reportNull$$$0(8);
      }

      if (var2 == null) {
         $$$reportNull$$$0(9);
      }

      if (var6 == null) {
         $$$reportNull$$$0(10);
      }

      if (var7 == null) {
         $$$reportNull$$$0(11);
      }

      PropertySetterDescriptorImpl var8 = new PropertySetterDescriptorImpl(var0, var1, var0.getModality(), var6, var3, var4, var5, CallableMemberDescriptor.Kind.DECLARATION, (PropertySetterDescriptor)null, var7);
      var8.initialize(PropertySetterDescriptorImpl.createSetterParameter(var8, var0.getType(), var2));
      return var8;
   }

   public static PropertySetterDescriptorImpl createSetter(PropertyDescriptor var0, Annotations var1, Annotations var2, boolean var3, boolean var4, boolean var5, SourceElement var6) {
      if (var0 == null) {
         $$$reportNull$$$0(3);
      }

      if (var1 == null) {
         $$$reportNull$$$0(4);
      }

      if (var2 == null) {
         $$$reportNull$$$0(5);
      }

      if (var6 == null) {
         $$$reportNull$$$0(6);
      }

      return createSetter(var0, var1, var2, var3, var4, var5, var0.getVisibility(), var6);
   }

   private static boolean isEnumSpecialMethod(FunctionDescriptor var0) {
      if (var0 == null) {
         $$$reportNull$$$0(28);
      }

      boolean var1;
      if (var0.getKind() == CallableMemberDescriptor.Kind.SYNTHESIZED && DescriptorUtils.isEnumClass(var0.getContainingDeclaration())) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public static boolean isEnumValueOfMethod(FunctionDescriptor var0) {
      if (var0 == null) {
         $$$reportNull$$$0(27);
      }

      boolean var1;
      if (var0.getName().equals(StandardNames.ENUM_VALUE_OF) && isEnumSpecialMethod(var0)) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public static boolean isEnumValuesMethod(FunctionDescriptor var0) {
      if (var0 == null) {
         $$$reportNull$$$0(26);
      }

      boolean var1;
      if (var0.getName().equals(StandardNames.ENUM_VALUES) && isEnumSpecialMethod(var0)) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   private static class DefaultClassConstructorDescriptor extends ClassConstructorDescriptorImpl {
      // $FF: synthetic method
      private static void $$$reportNull$$$0(int var0) {
         Object[] var1 = new Object[3];
         if (var0 != 1) {
            var1[0] = "containingClass";
         } else {
            var1[0] = "source";
         }

         var1[1] = "kotlin/reflect/jvm/internal/impl/resolve/DescriptorFactory$DefaultClassConstructorDescriptor";
         var1[2] = "<init>";
         throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", var1));
      }

      public DefaultClassConstructorDescriptor(ClassDescriptor var1, SourceElement var2, boolean var3) {
         if (var1 == null) {
            $$$reportNull$$$0(0);
         }

         if (var2 == null) {
            $$$reportNull$$$0(1);
         }

         super(var1, (ConstructorDescriptor)null, Annotations.Companion.getEMPTY(), true, CallableMemberDescriptor.Kind.DECLARATION, var2);
         this.initialize(Collections.emptyList(), DescriptorUtils.getDefaultConstructorVisibility(var1, var3));
      }
   }
}
