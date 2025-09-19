package kotlin.reflect.jvm.internal.impl.resolve.jvm;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.builtins.StandardNames;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassConstructorDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibilities;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.resolve.DescriptorUtils;
import kotlin.reflect.jvm.internal.impl.resolve.InlineClassesUtilsKt;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt;

public final class InlineClassManglingRulesKt {
   private static final boolean isDontMangleClass(ClassDescriptor var0) {
      return Intrinsics.areEqual(DescriptorUtilsKt.getFqNameSafe((DeclarationDescriptor)var0), StandardNames.RESULT_FQ_NAME);
   }

   public static final boolean isInlineClassThatRequiresMangling(DeclarationDescriptor var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      boolean var1;
      if (InlineClassesUtilsKt.isInlineClass(var0) && !isDontMangleClass((ClassDescriptor)var0)) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public static final boolean isInlineClassThatRequiresMangling(KotlinType var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      ClassifierDescriptor var2 = var0.getConstructor().getDeclarationDescriptor();
      boolean var1 = true;
      if (var2 == null || !isInlineClassThatRequiresMangling((DeclarationDescriptor)var2)) {
         var1 = false;
      }

      return var1;
   }

   private static final boolean isTypeParameterWithUpperBoundThatRequiresMangling(KotlinType var0) {
      ClassifierDescriptor var1 = var0.getConstructor().getDeclarationDescriptor();
      TypeParameterDescriptor var2;
      if (var1 instanceof TypeParameterDescriptor) {
         var2 = (TypeParameterDescriptor)var1;
      } else {
         var2 = null;
      }

      return var2 == null ? false : requiresFunctionNameManglingInParameterTypes(TypeUtilsKt.getRepresentativeUpperBound(var2));
   }

   private static final boolean requiresFunctionNameManglingInParameterTypes(KotlinType var0) {
      boolean var1;
      if (!isInlineClassThatRequiresMangling(var0) && !isTypeParameterWithUpperBoundThatRequiresMangling(var0)) {
         var1 = false;
      } else {
         var1 = true;
      }

      return var1;
   }

   public static final boolean shouldHideConstructorDueToInlineClassTypeValueParameters(CallableMemberDescriptor var0) {
      Intrinsics.checkNotNullParameter(var0, "descriptor");
      ClassConstructorDescriptor var4;
      if (var0 instanceof ClassConstructorDescriptor) {
         var4 = (ClassConstructorDescriptor)var0;
      } else {
         var4 = null;
      }

      boolean var2 = false;
      if (var4 == null) {
         return false;
      } else if (DescriptorVisibilities.isPrivate(var4.getVisibility())) {
         return false;
      } else {
         ClassDescriptor var3 = var4.getConstructedClass();
         Intrinsics.checkNotNullExpressionValue(var3, "constructorDescriptor.constructedClass");
         if (InlineClassesUtilsKt.isInlineClass((DeclarationDescriptor)var3)) {
            return false;
         } else if (DescriptorUtils.isSealedClass((DeclarationDescriptor)var4.getConstructedClass())) {
            return false;
         } else {
            List var5 = var4.getValueParameters();
            Intrinsics.checkNotNullExpressionValue(var5, "constructorDescriptor.valueParameters");
            Iterable var6 = (Iterable)var5;
            boolean var1;
            if (var6 instanceof Collection && ((Collection)var6).isEmpty()) {
               var1 = var2;
            } else {
               Iterator var8 = var6.iterator();

               while(true) {
                  var1 = var2;
                  if (!var8.hasNext()) {
                     break;
                  }

                  KotlinType var7 = ((ValueParameterDescriptor)var8.next()).getType();
                  Intrinsics.checkNotNullExpressionValue(var7, "it.type");
                  if (requiresFunctionNameManglingInParameterTypes(var7)) {
                     var1 = true;
                     break;
                  }
               }
            }

            return var1;
         }
      }
   }
}
