package com.haibin.calendarview;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View.MeasureSpec;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tpln.view.R.array;
import com.tpln.view.R.layout;

public class WeekBar extends LinearLayout {
   private CalendarViewDelegate mDelegate;

   public WeekBar(Context var1) {
      super(var1);
      if ("com.haibin.calendarview.WeekBar".equals(this.getClass().getName())) {
         LayoutInflater.from(var1).inflate(layout.cv_week_bar, this, true);
      }

   }

   private String getWeekString(int var1, int var2) {
      String[] var4 = this.getContext().getResources().getStringArray(array.week_string_array);
      if (var2 == 1) {
         return var4[var1];
      } else {
         byte var3 = 6;
         if (var2 == 2) {
            if (var1 == 6) {
               var1 = 0;
            } else {
               ++var1;
            }

            return var4[var1];
         } else {
            if (var1 == 0) {
               var1 = var3;
            } else {
               --var1;
            }

            return var4[var1];
         }
      }
   }

   protected int getViewIndexByCalendar(Calendar var1, int var2) {
      int var3 = var1.getWeek() + 1;
      if (var2 == 1) {
         return var3 - 1;
      } else if (var2 == 2) {
         if (var3 == 1) {
            var2 = 6;
         } else {
            var2 = var3 - 2;
         }

         return var2;
      } else {
         var2 = var3;
         if (var3 == 7) {
            var2 = 0;
         }

         return var2;
      }
   }

   protected void onDateSelected(Calendar var1, int var2, boolean var3) {
   }

   protected void onMeasure(int var1, int var2) {
      CalendarViewDelegate var3 = this.mDelegate;
      if (var3 != null) {
         var2 = MeasureSpec.makeMeasureSpec(var3.getWeekBarHeight(), 1073741824);
      } else {
         var2 = MeasureSpec.makeMeasureSpec(CalendarUtil.dipToPx(this.getContext(), 40.0F), 1073741824);
      }

      super.onMeasure(var1, var2);
   }

   protected void onWeekStartChange(int var1) {
      if ("com.haibin.calendarview.WeekBar".equalsIgnoreCase(this.getClass().getName())) {
         for(int var2 = 0; var2 < this.getChildCount(); ++var2) {
            ((TextView)this.getChildAt(var2)).setText(this.getWeekString(var2, var1));
         }

      }
   }

   protected void setTextColor(int var1) {
      for(int var2 = 0; var2 < this.getChildCount(); ++var2) {
         ((TextView)this.getChildAt(var2)).setTextColor(var1);
      }

   }

   protected void setTextSize(int var1) {
      for(int var2 = 0; var2 < this.getChildCount(); ++var2) {
         ((TextView)this.getChildAt(var2)).setTextSize(0, (float)var1);
      }

   }

   void setup(CalendarViewDelegate var1) {
      this.mDelegate = var1;
      if ("com.haibin.calendarview.WeekBar".equalsIgnoreCase(this.getClass().getName())) {
         this.setTextSize(this.mDelegate.getWeekTextSize());
         this.setTextColor(var1.getWeekTextColor());
         this.setBackgroundColor(var1.getWeekBackground());
         this.setPadding(var1.getCalendarPaddingLeft(), 0, var1.getCalendarPaddingRight(), 0);
      }

   }
}
