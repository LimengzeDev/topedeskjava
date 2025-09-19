package com.tpln.clauncher.view.calendar;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.haibin.calendarview.Calendar;
import com.haibin.calendarview.WeekBar;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004J\u0018\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u0006H\u0002J \u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u0010H\u0014J\u0010\u0010\u0011\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\u0006H\u0014R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0012"},
   d2 = {"Lcom/tpln/clauncher/view/calendar/CustomWeekBar;", "Lcom/haibin/calendarview/WeekBar;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "mPreSelectedIndex", "", "getWeekString", "", "index", "weekStart", "onDateSelected", "", "calendar", "Lcom/haibin/calendarview/Calendar;", "isClick", "", "onWeekStartChange", "app_tclRelease"},
   k = 1,
   mv = {1, 7, 1},
   xi = 48
)
public final class CustomWeekBar extends WeekBar {
   private int mPreSelectedIndex;

   public CustomWeekBar(Context var1) {
      super(var1);
      LayoutInflater.from(var1).inflate(2131492938, (ViewGroup)this, true);
      this.setBackgroundColor(-1);
   }

   private final String getWeekString(int var1, int var2) {
      String[] var4 = this.getContext().getResources().getStringArray(2130903046);
      Intrinsics.checkNotNullExpressionValue(var4, "context.resources.getStr…uncher_week_string_array)");
      String var5;
      if (var2 == 1) {
         var5 = var4[var1];
         Intrinsics.checkNotNullExpressionValue(var5, "weeks[index]");
         return var5;
      } else {
         byte var3 = 6;
         if (var2 == 2) {
            if (var1 == 6) {
               var1 = 0;
            } else {
               ++var1;
            }

            var5 = var4[var1];
            Intrinsics.checkNotNullExpressionValue(var5, "{\n            weeks[if (…else index + 1]\n        }");
         } else {
            if (var1 == 0) {
               var1 = var3;
            } else {
               --var1;
            }

            var5 = var4[var1];
            Intrinsics.checkNotNullExpressionValue(var5, "weeks[if (index == 0) 6 else index - 1]");
         }

         return var5;
      }
   }

   protected void onDateSelected(Calendar var1, int var2, boolean var3) {
      Intrinsics.checkNotNullParameter(var1, "calendar");
      this.getChildAt(this.mPreSelectedIndex).setSelected(false);
      var2 = this.getViewIndexByCalendar(var1, var2);
      this.getChildAt(var2).setSelected(true);
      this.mPreSelectedIndex = var2;
   }

   protected void onWeekStartChange(int var1) {
      String[] var4 = this.getContext().getResources().getStringArray(2130903046);
      Intrinsics.checkNotNullExpressionValue(var4, "context.resources.getStr…uncher_week_string_array)");
      int var3 = this.getChildCount();

      for(int var2 = 0; var2 < var3; ++var2) {
         View var5 = this.getChildAt(var2);
         Intrinsics.checkNotNull(var5, "null cannot be cast to non-null type android.widget.TextView");
         ((TextView)var5).setText((CharSequence)this.getWeekString(var2, var1));
         if (CollectionsKt.listOf(new String[]{var4[0], var4[6]}).contains(this.getWeekString(var2, var1))) {
            var5 = this.getChildAt(var2);
            Intrinsics.checkNotNull(var5, "null cannot be cast to non-null type android.widget.TextView");
            ((TextView)var5).setTextColor(this.getContext().getResources().getColor(2131099842));
         } else {
            var5 = this.getChildAt(var2);
            Intrinsics.checkNotNull(var5, "null cannot be cast to non-null type android.widget.TextView");
            ((TextView)var5).setTextColor(this.getContext().getResources().getColor(2131099767));
         }
      }

   }
}
