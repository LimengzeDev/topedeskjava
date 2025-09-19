package com.tpln.msgpush.exts;

import com.tpln.core.storage.TPS;
import com.tpln.core.storage.TPSKV;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000$\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0007\u001a\n\u0010\u0005\u001a\u00020\u0006*\u00020\u0007\u001a\n\u0010\b\u001a\u00020\t*\u00020\u0007\u001a\n\u0010\n\u001a\u00020\t*\u00020\u0007\u001a\n\u0010\u000b\u001a\u00020\u0006*\u00020\u0007\u001a\u0012\u0010\f\u001a\u00020\r*\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u0006\u001a\u0012\u0010\u000f\u001a\u00020\r*\u00020\u00072\u0006\u0010\u0010\u001a\u00020\t\u001a\u0012\u0010\u0011\u001a\u00020\r*\u00020\u00072\u0006\u0010\u0012\u001a\u00020\t\u001a\n\u0010\u0013\u001a\u00020\r*\u00020\u0007\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0003\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0004\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0014"},
   d2 = {"IS_INIT_DISTURB_DATA", "", "disturb_all", "float_xDelta", "float_yDelta", "getDisturbAll", "", "Lcom/tpln/core/storage/TPSKV;", "getFloatxDelta", "", "getFloatyDelta", "isInitDisturbData", "setDisturbAll", "", "disturb", "setFloatxDelta", "xValue", "setFloatyDelta", "yValue", "setInitDisturbData", "msgpush_release"},
   k = 2,
   mv = {1, 6, 0},
   xi = 48
)
public final class TpskvExtKt {
   public static final String IS_INIT_DISTURB_DATA = "is_init_disturb_data";
   public static final String disturb_all = "disturb_all";
   public static final String float_xDelta = "float_xDelta";
   public static final String float_yDelta = "float_yDelta";

   public static final boolean getDisturbAll(TPSKV var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      return (Boolean)TPS.INSTANCE.get("disturb_all", false);
   }

   public static final float getFloatxDelta(TPSKV var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      return ((Number)TPS.INSTANCE.get("float_xDelta", -1.0F)).floatValue();
   }

   public static final float getFloatyDelta(TPSKV var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      return ((Number)TPS.INSTANCE.get("float_yDelta", 0.0F)).floatValue();
   }

   public static final boolean isInitDisturbData(TPSKV var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      return (Boolean)TPS.INSTANCE.get("is_init_disturb_data", false);
   }

   public static final void setDisturbAll(TPSKV var0, boolean var1) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      TPS.INSTANCE.set("disturb_all", var1);
   }

   public static final void setFloatxDelta(TPSKV var0, float var1) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      TPS.INSTANCE.set("float_xDelta", var1);
   }

   public static final void setFloatyDelta(TPSKV var0, float var1) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      TPS.INSTANCE.set("float_yDelta", var1);
   }

   public static final void setInitDisturbData(TPSKV var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      TPS.INSTANCE.set("is_init_disturb_data", true);
   }
}
