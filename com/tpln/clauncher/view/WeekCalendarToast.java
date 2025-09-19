package com.tpln.clauncher.view;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.Toast;
import com.tpln.clauncher.databinding.LauncherToastWeekCalendarBinding;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u000e\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rR\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0007\u001a\u00020\b8F¢\u0006\u0006\u001a\u0004\b\u0007\u0010\t¨\u0006\u000e"},
   d2 = {"Lcom/tpln/clauncher/view/WeekCalendarToast;", "Landroid/widget/Toast;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "binding", "Lcom/tpln/clauncher/databinding/LauncherToastWeekCalendarBinding;", "isShowing", "", "()Z", "setMessage", "", "message", "", "app_tclRelease"},
   k = 1,
   mv = {1, 7, 1},
   xi = 48
)
public final class WeekCalendarToast extends Toast {
   private final LauncherToastWeekCalendarBinding binding;

   public WeekCalendarToast(Context var1) {
      Intrinsics.checkNotNullParameter(var1, "context");
      super(var1);
      LauncherToastWeekCalendarBinding var2 = LauncherToastWeekCalendarBinding.inflate(LayoutInflater.from(var1), (ViewGroup)null, false);
      Intrinsics.checkNotNullExpressionValue(var2, "inflate(\n        LayoutI…null,\n        false\n    )");
      this.binding = var2;
      this.setGravity(17, 0, 0);
      this.setView(var2.getRoot());
   }

   public final boolean isShowing() {
      return this.binding.getRoot().isAttachedToWindow();
   }

   public final void setMessage(String var1) {
      Intrinsics.checkNotNullParameter(var1, "message");
      this.binding.tvMessage.setText((CharSequence)var1);
   }
}
