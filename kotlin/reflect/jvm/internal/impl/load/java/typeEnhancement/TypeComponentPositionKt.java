package kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement;

import kotlin.jvm.internal.Intrinsics;

public final class TypeComponentPositionKt {
   public static final boolean shouldEnhance(TypeComponentPosition var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      boolean var1;
      if (var0 != TypeComponentPosition.INFLEXIBLE) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }
}
