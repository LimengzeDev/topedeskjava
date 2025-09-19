package kotlin.reflect.jvm.internal.impl.load.java;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibility;
import kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.Visibility;
import kotlin.reflect.jvm.internal.impl.load.java.descriptors.JavaMethodDescriptor;

public final class UtilsKt {
   public static final boolean hasErasedValueParameters(CallableMemberDescriptor var0) {
      Intrinsics.checkNotNullParameter(var0, "memberDescriptor");
      boolean var2 = var0 instanceof FunctionDescriptor;
      boolean var1 = true;
      if (!var2 || !Intrinsics.areEqual(var0.getUserData(JavaMethodDescriptor.HAS_ERASED_VALUE_PARAMETERS), true)) {
         var1 = false;
      }

      return var1;
   }

   public static final boolean isJspecifyEnabledInStrictMode(JavaTypeEnhancementState var0) {
      Intrinsics.checkNotNullParameter(var0, "javaTypeEnhancementState");
      boolean var1;
      if (var0.getGetReportLevelForAnnotation().invoke(JavaNullabilityAnnotationSettingsKt.getJSPECIFY_ANNOTATIONS_PACKAGE()) == ReportLevel.STRICT) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public static final DescriptorVisibility toDescriptorVisibility(Visibility var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      DescriptorVisibility var1 = JavaDescriptorVisibilities.toDescriptorVisibility(var0);
      Intrinsics.checkNotNullExpressionValue(var1, "toDescriptorVisibility(this)");
      return var1;
   }
}
