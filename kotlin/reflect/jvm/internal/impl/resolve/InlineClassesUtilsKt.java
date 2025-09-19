package kotlin.reflect.jvm.internal.impl.resolve;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.InlineClassRepresentation;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyGetterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.VariableDescriptor;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;

public final class InlineClassesUtilsKt {
   private static final ClassId JVM_INLINE_ANNOTATION_CLASS_ID;
   private static final FqName JVM_INLINE_ANNOTATION_FQ_NAME;

   static {
      FqName var0 = new FqName("kotlin.jvm.JvmInline");
      JVM_INLINE_ANNOTATION_FQ_NAME = var0;
      ClassId var1 = ClassId.topLevel(var0);
      Intrinsics.checkNotNullExpressionValue(var1, "topLevel(JVM_INLINE_ANNOTATION_FQ_NAME)");
      JVM_INLINE_ANNOTATION_CLASS_ID = var1;
   }

   public static final boolean isGetterOfUnderlyingPropertyOfInlineClass(CallableDescriptor var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      boolean var1;
      if (var0 instanceof PropertyGetterDescriptor) {
         PropertyDescriptor var2 = ((PropertyGetterDescriptor)var0).getCorrespondingProperty();
         Intrinsics.checkNotNullExpressionValue(var2, "correspondingProperty");
         if (isUnderlyingPropertyOfInlineClass((VariableDescriptor)var2)) {
            var1 = true;
            return var1;
         }
      }

      var1 = false;
      return var1;
   }

   public static final boolean isInlineClass(DeclarationDescriptor var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      boolean var1;
      if (var0 instanceof ClassDescriptor && ((ClassDescriptor)var0).getValueClassRepresentation() instanceof InlineClassRepresentation) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public static final boolean isInlineClassType(KotlinType var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      ClassifierDescriptor var2 = var0.getConstructor().getDeclarationDescriptor();
      boolean var1;
      if (var2 != null) {
         var1 = isInlineClass((DeclarationDescriptor)var2);
      } else {
         var1 = false;
      }

      return var1;
   }

   public static final boolean isUnderlyingPropertyOfInlineClass(VariableDescriptor var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      boolean var1;
      if (var0.getExtensionReceiverParameter() == null) {
         DeclarationDescriptor var2 = var0.getContainingDeclaration();
         var1 = var2 instanceof ClassDescriptor;
         Object var4 = null;
         ClassDescriptor var3;
         if (var1) {
            var3 = (ClassDescriptor)var2;
         } else {
            var3 = null;
         }

         Name var5 = (Name)var4;
         if (var3 != null) {
            InlineClassRepresentation var6 = DescriptorUtilsKt.getInlineClassRepresentation(var3);
            var5 = (Name)var4;
            if (var6 != null) {
               var5 = var6.getUnderlyingPropertyName();
            }
         }

         if (Intrinsics.areEqual(var5, var0.getName())) {
            var1 = true;
            return var1;
         }
      }

      var1 = false;
      return var1;
   }

   public static final KotlinType unsubstitutedUnderlyingType(KotlinType var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      ClassifierDescriptor var4 = var0.getConstructor().getDeclarationDescriptor();
      boolean var1 = var4 instanceof ClassDescriptor;
      Object var2 = null;
      if (!var1) {
         var4 = null;
      }

      ClassDescriptor var3 = (ClassDescriptor)var4;
      SimpleType var5 = (SimpleType)var2;
      if (var3 != null) {
         InlineClassRepresentation var6 = DescriptorUtilsKt.getInlineClassRepresentation(var3);
         var5 = (SimpleType)var2;
         if (var6 != null) {
            var5 = (SimpleType)var6.getUnderlyingType();
         }
      }

      return (KotlinType)var5;
   }
}
