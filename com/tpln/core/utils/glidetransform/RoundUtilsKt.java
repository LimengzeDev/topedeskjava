package com.tpln.core.utils.glidetransform;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u000e\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003¨\u0006\u0004"},
   d2 = {"directionToCornerType", "Lcom/tpln/core/utils/glidetransform/GlideRoundedCornersTransform$CornerType;", "direction", "Lcom/tpln/core/utils/glidetransform/RoundDirection;", "core_release"},
   k = 2,
   mv = {1, 6, 0},
   xi = 48
)
public final class RoundUtilsKt {
   public static final GlideRoundedCornersTransform.CornerType directionToCornerType(RoundDirection var0) {
      Intrinsics.checkNotNullParameter(var0, "direction");
      GlideRoundedCornersTransform.CornerType var1;
      switch (RoundUtilsKt.WhenMappings.$EnumSwitchMapping$0[var0.ordinal()]) {
         case 1:
            var1 = GlideRoundedCornersTransform.CornerType.LEFT;
            break;
         case 2:
            var1 = GlideRoundedCornersTransform.CornerType.TOP;
            break;
         case 3:
            var1 = GlideRoundedCornersTransform.CornerType.RIGHT;
            break;
         case 4:
            var1 = GlideRoundedCornersTransform.CornerType.BOTTOM;
            break;
         case 5:
            var1 = GlideRoundedCornersTransform.CornerType.TOP_LEFT;
            break;
         case 6:
            var1 = GlideRoundedCornersTransform.CornerType.TOP_RIGHT;
            break;
         case 7:
            var1 = GlideRoundedCornersTransform.CornerType.BOTTOM_LEFT;
            break;
         case 8:
            var1 = GlideRoundedCornersTransform.CornerType.BOTTOM_RIGHT;
            break;
         case 9:
            var1 = GlideRoundedCornersTransform.CornerType.TOP_LEFT_BOTTOM_RIGHT;
            break;
         case 10:
            var1 = GlideRoundedCornersTransform.CornerType.TOP_RIGHT_BOTTOM_LEFT;
            break;
         case 11:
            var1 = GlideRoundedCornersTransform.CornerType.TOP_LEFT_TOP_RIGHT_BOTTOM_RIGHT;
            break;
         case 12:
            var1 = GlideRoundedCornersTransform.CornerType.TOP_RIGHT_BOTTOM_RIGHT_BOTTOM_LEFT;
            break;
         default:
            var1 = GlideRoundedCornersTransform.CornerType.ALL;
      }

      return var1;
   }

   // $FF: synthetic class
   @Metadata(
      k = 3,
      mv = {1, 6, 0},
      xi = 48
   )
   public final class WhenMappings {
      public static final int[] $EnumSwitchMapping$0;

      static {
         int[] var0 = new int[RoundDirection.values().length];
         var0[RoundDirection.LEFT.ordinal()] = 1;
         var0[RoundDirection.TOP.ordinal()] = 2;
         var0[RoundDirection.RIGHT.ordinal()] = 3;
         var0[RoundDirection.BOTTOM.ordinal()] = 4;
         var0[RoundDirection.TOP_LEFT.ordinal()] = 5;
         var0[RoundDirection.TOP_RIGHT.ordinal()] = 6;
         var0[RoundDirection.BOTTOM_LEFT.ordinal()] = 7;
         var0[RoundDirection.BOTTOM_RIGHT.ordinal()] = 8;
         var0[RoundDirection.TOP_LEFT_BOTTOM_RIGHT.ordinal()] = 9;
         var0[RoundDirection.TOP_RIGHT_BOTTOM_LEFT.ordinal()] = 10;
         var0[RoundDirection.TOP_LEFT_TOP_RIGHT_BOTTOM_RIGHT.ordinal()] = 11;
         var0[RoundDirection.TOP_RIGHT_BOTTOM_RIGHT_BOTTOM_LEFT.ordinal()] = 12;
         $EnumSwitchMapping$0 = var0;
      }
   }
}
