package com.tpln.clauncher.dialog;

import java.util.Calendar;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002\u001a\n\u0010\u0003\u001a\u00020\u0002*\u00020\u0001¨\u0006\u0004"},
   d2 = {"toCalendar", "Ljava/util/Calendar;", "Lcom/tpln/clauncher/dialog/TimeSelectorDialog$DayBean;", "toDayBean", "app_tclRelease"},
   k = 2,
   mv = {1, 7, 1},
   xi = 48
)
public final class TimeSelectorDialogKt {
   public static final Calendar toCalendar(TimeSelectorDialog.DayBean var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Calendar var1 = Calendar.getInstance();
      var1.set(var0.getYear(), var0.getMonth(), var0.getDay());
      var1.set(11, 0);
      var1.set(12, 0);
      var1.set(13, 0);
      var1.set(14, 0);
      Intrinsics.checkNotNullExpressionValue(var1, "getInstance().apply {\n  …dar.MILLISECOND, 0)\n    }");
      return var1;
   }

   public static final TimeSelectorDialog.DayBean toDayBean(Calendar var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      return new TimeSelectorDialog.DayBean(var0.get(1), var0.get(2), var0.get(5));
   }
}
