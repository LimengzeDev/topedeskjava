package kotlin.reflect.jvm.internal.impl.load.java;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyAccessorDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SimpleFunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.load.java.descriptors.JavaClassDescriptor;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.DescriptorUtils;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.reflect.jvm.internal.impl.types.checker.TypeCheckingProcedure;

public final class SpecialBuiltinMembers {
   public static final boolean doesOverrideBuiltinWithDifferentJvmName(CallableMemberDescriptor var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      boolean var1;
      if (getOverriddenBuiltinWithDifferentJvmName(var0) != null) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public static final String getJvmMethodNameIfSpecial(CallableMemberDescriptor var0) {
      Intrinsics.checkNotNullParameter(var0, "callableMemberDescriptor");
      CallableMemberDescriptor var2 = getOverriddenBuiltinThatAffectsJvmName(var0);
      Object var1 = null;
      String var3 = (String)var1;
      if (var2 != null) {
         var2 = DescriptorUtilsKt.getPropertyIfAccessor(var2);
         if (var2 == null) {
            var3 = (String)var1;
         } else if (var2 instanceof PropertyDescriptor) {
            var3 = ClassicBuiltinSpecialProperties.INSTANCE.getBuiltinSpecialPropertyGetterName(var2);
         } else {
            var3 = (String)var1;
            if (var2 instanceof SimpleFunctionDescriptor) {
               Name var4 = BuiltinMethodsWithDifferentJvmName.INSTANCE.getJvmName((SimpleFunctionDescriptor)var2);
               var3 = (String)var1;
               if (var4 != null) {
                  var3 = var4.asString();
               }
            }
         }
      }

      return var3;
   }

   private static final CallableMemberDescriptor getOverriddenBuiltinThatAffectsJvmName(CallableMemberDescriptor var0) {
      if (KotlinBuiltIns.isBuiltIn((DeclarationDescriptor)var0)) {
         var0 = getOverriddenBuiltinWithDifferentJvmName(var0);
      } else {
         var0 = null;
      }

      return var0;
   }

   public static final <T extends CallableMemberDescriptor> T getOverriddenBuiltinWithDifferentJvmName(T var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      boolean var1 = SpecialGenericSignatures.Companion.getORIGINAL_SHORT_NAMES().contains(var0.getName());
      CallableMemberDescriptor var2 = null;
      if (!var1 && !BuiltinSpecialProperties.INSTANCE.getSPECIAL_SHORT_NAMES().contains(DescriptorUtilsKt.getPropertyIfAccessor(var0).getName())) {
         return null;
      } else {
         if (var0 instanceof PropertyDescriptor) {
            var1 = true;
         } else {
            var1 = var0 instanceof PropertyAccessorDescriptor;
         }

         if (var1) {
            var2 = DescriptorUtilsKt.firstOverridden$default(var0, false, (Function1)null.INSTANCE, 1, (Object)null);
         } else if (var0 instanceof SimpleFunctionDescriptor) {
            var2 = DescriptorUtilsKt.firstOverridden$default(var0, false, (Function1)null.INSTANCE, 1, (Object)null);
         }

         return var2;
      }
   }

   public static final <T extends CallableMemberDescriptor> T getOverriddenSpecialBuiltin(T var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      CallableMemberDescriptor var1 = getOverriddenBuiltinWithDifferentJvmName(var0);
      if (var1 != null) {
         return var1;
      } else {
         BuiltinMethodsWithSpecialGenericSignature var2 = BuiltinMethodsWithSpecialGenericSignature.INSTANCE;
         Name var3 = var0.getName();
         Intrinsics.checkNotNullExpressionValue(var3, "name");
         return !var2.getSameAsBuiltinMethodWithErasedValueParameters(var3) ? null : DescriptorUtilsKt.firstOverridden$default(var0, false, (Function1)null.INSTANCE, 1, (Object)null);
      }
   }

   public static final boolean hasRealKotlinSuperClassWithOverrideOf(ClassDescriptor var0, CallableDescriptor var1) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var1, "specialCallableDescriptor");
      DeclarationDescriptor var3 = var1.getContainingDeclaration();
      Intrinsics.checkNotNull(var3, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
      SimpleType var4 = ((ClassDescriptor)var3).getDefaultType();
      Intrinsics.checkNotNullExpressionValue(var4, "specialCallableDescripto…ssDescriptor).defaultType");
      var0 = DescriptorUtils.getSuperClassDescriptor(var0);

      while(true) {
         boolean var2 = false;
         if (var0 == null) {
            return false;
         }

         if (!(var0 instanceof JavaClassDescriptor)) {
            if (TypeCheckingProcedure.findCorrespondingSupertype((KotlinType)var0.getDefaultType(), (KotlinType)var4) != null) {
               var2 = true;
            }

            if (var2) {
               return KotlinBuiltIns.isBuiltIn((DeclarationDescriptor)var0) ^ true;
            }
         }

         var0 = DescriptorUtils.getSuperClassDescriptor(var0);
      }
   }

   public static final boolean isFromJava(CallableMemberDescriptor var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      return DescriptorUtilsKt.getPropertyIfAccessor(var0).getContainingDeclaration() instanceof JavaClassDescriptor;
   }

   public static final boolean isFromJavaOrBuiltins(CallableMemberDescriptor var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      boolean var1;
      if (!isFromJava(var0) && !KotlinBuiltIns.isBuiltIn((DeclarationDescriptor)var0)) {
         var1 = false;
      } else {
         var1 = true;
      }

      return var1;
   }
}
