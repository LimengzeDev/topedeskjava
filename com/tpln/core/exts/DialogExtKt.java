package com.tpln.core.exts;

import android.app.Dialog;
import android.view.Window;
import com.tpln.core.utils.ScreenUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002¨\u0006\u0003"},
   d2 = {"fullScreenShow", "", "Landroid/app/Dialog;", "core_release"},
   k = 2,
   mv = {1, 6, 0},
   xi = 48
)
public final class DialogExtKt {
   public static final void fullScreenShow(Dialog var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      ScreenUtils.INSTANCE.fullscreenWithoutNav(var0.getWindow());
      Window var1 = var0.getWindow();
      if (var1 != null) {
         var1.addFlags(8);
      }

      var0.show();
      Window var2 = var0.getWindow();
      if (var2 != null) {
         var2.clearFlags(8);
      }

   }
}
