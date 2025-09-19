package com.google.android.material.datepicker;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import com.google.android.material.R;
import java.util.Collection;
import java.util.Iterator;

class MonthAdapter extends BaseAdapter {
   static final int MAXIMUM_WEEKS = UtcDates.getUtcCalendar().getMaximum(4);
   final CalendarConstraints calendarConstraints;
   CalendarStyle calendarStyle;
   final DateSelector<?> dateSelector;
   final Month month;
   private Collection<Long> previouslySelectedDates;

   MonthAdapter(Month var1, DateSelector<?> var2, CalendarConstraints var3) {
      this.month = var1;
      this.dateSelector = var2;
      this.calendarConstraints = var3;
      this.previouslySelectedDates = var2.getSelectedDays();
   }

   private void initializeStyles(Context var1) {
      if (this.calendarStyle == null) {
         this.calendarStyle = new CalendarStyle(var1);
      }

   }

   private boolean isSelected(long var1) {
      Iterator var5 = this.dateSelector.getSelectedDays().iterator();

      long var3;
      do {
         if (!var5.hasNext()) {
            return false;
         }

         var3 = (Long)var5.next();
      } while(UtcDates.canonicalYearMonthDay(var1) != UtcDates.canonicalYearMonthDay(var3));

      return true;
   }

   private void updateSelectedState(TextView var1, long var2) {
      if (var1 != null) {
         CalendarItemStyle var4;
         if (this.calendarConstraints.getDateValidator().isValid(var2)) {
            var1.setEnabled(true);
            if (this.isSelected(var2)) {
               var4 = this.calendarStyle.selectedDay;
            } else if (UtcDates.getTodayCalendar().getTimeInMillis() == var2) {
               var4 = this.calendarStyle.todayDay;
            } else {
               var4 = this.calendarStyle.day;
            }
         } else {
            var1.setEnabled(false);
            var4 = this.calendarStyle.invalidDay;
         }

         var4.styleItem(var1);
      }
   }

   private void updateSelectedStateForDate(MaterialCalendarGridView var1, long var2) {
      if (Month.create(var2).equals(this.month)) {
         int var4 = this.month.getDayOfMonth(var2);
         this.updateSelectedState((TextView)var1.getChildAt(var1.getAdapter().dayToPosition(var4) - var1.getFirstVisiblePosition()), var2);
      }

   }

   int dayToPosition(int var1) {
      return this.firstPositionInMonth() + (var1 - 1);
   }

   int firstPositionInMonth() {
      return this.month.daysFromStartOfWeekToFirstOfMonth();
   }

   public int getCount() {
      return this.month.daysInMonth + this.firstPositionInMonth();
   }

   public Long getItem(int var1) {
      return var1 >= this.month.daysFromStartOfWeekToFirstOfMonth() && var1 <= this.lastPositionInMonth() ? this.month.getDay(this.positionToDay(var1)) : null;
   }

   public long getItemId(int var1) {
      return (long)(var1 / this.month.daysInWeek);
   }

   public TextView getView(int var1, View var2, ViewGroup var3) {
      this.initializeStyles(var3.getContext());
      TextView var7 = (TextView)var2;
      if (var2 == null) {
         var7 = (TextView)LayoutInflater.from(var3.getContext()).inflate(R.layout.mtrl_calendar_day, var3, false);
      }

      int var4 = var1 - this.firstPositionInMonth();
      if (var4 >= 0 && var4 < this.month.daysInMonth) {
         ++var4;
         var7.setTag(this.month);
         var7.setText(String.format(var7.getResources().getConfiguration().locale, "%d", var4));
         long var5 = this.month.getDay(var4);
         if (this.month.year == Month.current().year) {
            var7.setContentDescription(DateStrings.getMonthDayOfWeekDay(var5));
         } else {
            var7.setContentDescription(DateStrings.getYearMonthDayOfWeekDay(var5));
         }

         var7.setVisibility(0);
         var7.setEnabled(true);
      } else {
         var7.setVisibility(8);
         var7.setEnabled(false);
      }

      Long var8 = this.getItem(var1);
      if (var8 == null) {
         return var7;
      } else {
         this.updateSelectedState(var7, var8);
         return var7;
      }
   }

   public boolean hasStableIds() {
      return true;
   }

   boolean isFirstInRow(int var1) {
      boolean var2;
      if (var1 % this.month.daysInWeek == 0) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   boolean isLastInRow(int var1) {
      boolean var2 = true;
      if ((var1 + 1) % this.month.daysInWeek != 0) {
         var2 = false;
      }

      return var2;
   }

   int lastPositionInMonth() {
      return this.month.daysFromStartOfWeekToFirstOfMonth() + this.month.daysInMonth - 1;
   }

   int positionToDay(int var1) {
      return var1 - this.month.daysFromStartOfWeekToFirstOfMonth() + 1;
   }

   public void updateSelectedStates(MaterialCalendarGridView var1) {
      Iterator var2 = this.previouslySelectedDates.iterator();

      while(var2.hasNext()) {
         this.updateSelectedStateForDate(var1, (Long)var2.next());
      }

      DateSelector var3 = this.dateSelector;
      if (var3 != null) {
         var2 = var3.getSelectedDays().iterator();

         while(var2.hasNext()) {
            this.updateSelectedStateForDate(var1, (Long)var2.next());
         }

         this.previouslySelectedDates = this.dateSelector.getSelectedDays();
      }

   }

   boolean withinMonth(int var1) {
      boolean var2;
      if (var1 >= this.firstPositionInMonth() && var1 <= this.lastPositionInMonth()) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }
}
