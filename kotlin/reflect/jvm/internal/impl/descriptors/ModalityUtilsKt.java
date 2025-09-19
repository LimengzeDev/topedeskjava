package kotlin.reflect.jvm.internal.impl.descriptors;

import kotlin.jvm.internal.Intrinsics;

public final class ModalityUtilsKt {
   public static final boolean isFinalClass(ClassDescriptor var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      boolean var1;
      if (var0.getModality() == Modality.FINAL && var0.getKind() != ClassKind.ENUM_CLASS) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }
}
