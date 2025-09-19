package kotlin.reflect.jvm.internal.impl.types.model;

import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.types.Variance;

public final class TypeSystemContextKt {
   public static final TypeVariance convertVariance(Variance var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      int var1 = TypeSystemContextKt.WhenMappings.$EnumSwitchMapping$0[var0.ordinal()];
      TypeVariance var2;
      if (var1 != 1) {
         if (var1 != 2) {
            if (var1 != 3) {
               throw new NoWhenBranchMatchedException();
            }

            var2 = TypeVariance.OUT;
         } else {
            var2 = TypeVariance.IN;
         }
      } else {
         var2 = TypeVariance.INV;
      }

      return var2;
   }

   // $FF: synthetic class
   public final class WhenMappings {
      public static final int[] $EnumSwitchMapping$0;

      static {
         int[] var0 = new int[Variance.values().length];
         var0[Variance.INVARIANT.ordinal()] = 1;
         var0[Variance.IN_VARIANCE.ordinal()] = 2;
         var0[Variance.OUT_VARIANCE.ordinal()] = 3;
         $EnumSwitchMapping$0 = var0;
      }
   }
}
