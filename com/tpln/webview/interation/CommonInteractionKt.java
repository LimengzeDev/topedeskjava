package com.tpln.webview.interation;

import com.tpln.core.utils.AppManagerKt;
import com.tpln.core.utils.PadType;
import kotlin.Metadata;

@Metadata(
   d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0002"},
   d2 = {"deviceHeaderName", "", "webview_release"},
   k = 2,
   mv = {1, 6, 0},
   xi = 48
)
public final class CommonInteractionKt {
   private static final String deviceHeaderName;

   static {
      PadType var1 = AppManagerKt.getDeviceType();
      int var0 = CommonInteractionKt.WhenMappings.$EnumSwitchMapping$0[var1.ordinal()];
      String var2;
      if (var0 != 1) {
         if (var0 != 2) {
            if (var0 != 3 && var0 != 4) {
               var2 = "other";
            } else {
               var2 = "i5";
            }
         } else {
            var2 = "i4";
         }
      } else {
         var2 = "i3";
      }

      deviceHeaderName = var2;
   }

   // $FF: synthetic method
   public static final String access$getDeviceHeaderName$p() {
      return deviceHeaderName;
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
         int[] var0 = new int[PadType.values().length];
         var0[PadType.I3.ordinal()] = 1;
         var0[PadType.I4.ordinal()] = 2;
         var0[PadType.I5.ordinal()] = 3;
         var0[PadType.I5NORMAL.ordinal()] = 4;
         $EnumSwitchMapping$0 = var0;
      }
   }
}
