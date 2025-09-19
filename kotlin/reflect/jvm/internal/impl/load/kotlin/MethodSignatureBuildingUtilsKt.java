package kotlin.reflect.jvm.internal.impl.load.kotlin;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;

public final class MethodSignatureBuildingUtilsKt {
   public static final String signature(SignatureBuildingComponents var0, ClassDescriptor var1, String var2) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var1, "classDescriptor");
      Intrinsics.checkNotNullParameter(var2, "jvmDescriptor");
      return var0.signature(MethodSignatureMappingKt.getInternalName(var1), var2);
   }
}
