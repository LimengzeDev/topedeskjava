package kotlin.reflect.jvm.internal.impl.builtins;

import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.resolve.DescriptorUtils;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;

public final class CompanionObjectMappingUtilsKt {
   public static final boolean isMappedIntrinsicCompanionObject(CompanionObjectMapping var0, ClassDescriptor var1) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var1, "classDescriptor");
      boolean var2;
      if (DescriptorUtils.isCompanionObject((DeclarationDescriptor)var1)) {
         Iterable var3 = (Iterable)var0.getClassIds();
         ClassId var4 = DescriptorUtilsKt.getClassId((ClassifierDescriptor)var1);
         if (var4 != null) {
            var4 = var4.getOuterClassId();
         } else {
            var4 = null;
         }

         if (CollectionsKt.contains(var3, var4)) {
            var2 = true;
            return var2;
         }
      }

      var2 = false;
      return var2;
   }
}
