package kotlin.reflect.jvm.internal.impl.load.java;

import kotlin.reflect.jvm.internal.impl.builtins.CompanionObjectMapping;
import kotlin.reflect.jvm.internal.impl.builtins.CompanionObjectMappingUtilsKt;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.FieldDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;
import kotlin.reflect.jvm.internal.impl.resolve.DescriptorUtils;

public final class DescriptorsJvmAbiUtil {
   // $FF: synthetic method
   private static void $$$reportNull$$$0(int var0) {
      Object[] var1 = new Object[3];
      if (var0 != 1 && var0 != 2) {
         if (var0 != 3) {
            var1[0] = "propertyDescriptor";
         } else {
            var1[0] = "memberDescriptor";
         }
      } else {
         var1[0] = "companionObject";
      }

      var1[1] = "kotlin/reflect/jvm/internal/impl/load/java/DescriptorsJvmAbiUtil";
      if (var0 != 1) {
         if (var0 != 2) {
            if (var0 != 3) {
               var1[2] = "isPropertyWithBackingFieldInOuterClass";
            } else {
               var1[2] = "hasJvmFieldAnnotation";
            }
         } else {
            var1[2] = "isMappedIntrinsicCompanionObject";
         }
      } else {
         var1[2] = "isClassCompanionObjectWithBackingFieldsInOuter";
      }

      throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", var1));
   }

   public static boolean hasJvmFieldAnnotation(CallableMemberDescriptor var0) {
      if (var0 == null) {
         $$$reportNull$$$0(3);
      }

      if (var0 instanceof PropertyDescriptor) {
         FieldDescriptor var1 = ((PropertyDescriptor)var0).getBackingField();
         if (var1 != null && var1.getAnnotations().hasAnnotation(JvmAbi.JVM_FIELD_ANNOTATION_FQ_NAME)) {
            return true;
         }
      }

      return var0.getAnnotations().hasAnnotation(JvmAbi.JVM_FIELD_ANNOTATION_FQ_NAME);
   }

   public static boolean isClassCompanionObjectWithBackingFieldsInOuter(DeclarationDescriptor var0) {
      boolean var1 = true;
      if (var0 == null) {
         $$$reportNull$$$0(1);
      }

      if (!DescriptorUtils.isCompanionObject(var0) || !DescriptorUtils.isClassOrEnumClass(var0.getContainingDeclaration()) || isMappedIntrinsicCompanionObject((ClassDescriptor)var0)) {
         var1 = false;
      }

      return var1;
   }

   public static boolean isMappedIntrinsicCompanionObject(ClassDescriptor var0) {
      if (var0 == null) {
         $$$reportNull$$$0(2);
      }

      return CompanionObjectMappingUtilsKt.isMappedIntrinsicCompanionObject(CompanionObjectMapping.INSTANCE, var0);
   }

   public static boolean isPropertyWithBackingFieldInOuterClass(PropertyDescriptor var0) {
      boolean var2 = false;
      if (var0 == null) {
         $$$reportNull$$$0(0);
      }

      if (var0.getKind() == CallableMemberDescriptor.Kind.FAKE_OVERRIDE) {
         return false;
      } else if (isClassCompanionObjectWithBackingFieldsInOuter(var0.getContainingDeclaration())) {
         return true;
      } else {
         boolean var1 = var2;
         if (DescriptorUtils.isCompanionObject(var0.getContainingDeclaration())) {
            var1 = var2;
            if (hasJvmFieldAnnotation(var0)) {
               var1 = true;
            }
         }

         return var1;
      }
   }
}
