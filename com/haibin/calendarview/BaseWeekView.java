package com.haibin.calendarview;

import android.content.Context;
import android.view.View.MeasureSpec;
import java.util.Iterator;

public abstract class BaseWeekView extends BaseView {
   public BaseWeekView(Context var1) {
      super(var1);
   }

   private void onClickCalendarPadding() {
      if (this.mDelegate.mClickCalendarPaddingListener != null) {
         Object var4 = null;
         int var2 = (int)(this.mX - (float)this.mDelegate.getCalendarPaddingLeft()) / this.mItemWidth;
         int var1 = var2;
         if (var2 >= 7) {
            var1 = 6;
         }

         var1 += (int)this.mY / this.mItemHeight * 7;
         Calendar var3 = (Calendar)var4;
         if (var1 >= 0) {
            var3 = (Calendar)var4;
            if (var1 < this.mItems.size()) {
               var3 = (Calendar)this.mItems.get(var1);
            }
         }

         if (var3 != null) {
            this.mDelegate.mClickCalendarPaddingListener.onClickCalendarPadding(this.mX, this.mY, false, var3, this.getClickCalendarPaddingObject(this.mX, this.mY, var3));
         }
      }
   }

   protected Object getClickCalendarPaddingObject(float var1, float var2, Calendar var3) {
      return null;
   }

   final int getEdgeIndex(boolean var1) {
      byte var3 = 0;

      for(int var2 = 0; var2 < this.mItems.size(); ++var2) {
         boolean var4 = this.isInRange((Calendar)this.mItems.get(var2));
         if (var1 && var4) {
            return var2;
         }

         if (!var1 && !var4) {
            return var2 - 1;
         }
      }

      byte var5 = var3;
      if (var1) {
         var5 = 6;
      }

      return var5;
   }

   protected Calendar getIndex() {
      if (!(this.mX <= (float)this.mDelegate.getCalendarPaddingLeft()) && !(this.mX >= (float)(this.getWidth() - this.mDelegate.getCalendarPaddingRight()))) {
         int var2 = (int)(this.mX - (float)this.mDelegate.getCalendarPaddingLeft()) / this.mItemWidth;
         int var1 = var2;
         if (var2 >= 7) {
            var1 = 6;
         }

         var1 += (int)this.mY / this.mItemHeight * 7;
         return var1 >= 0 && var1 < this.mItems.size() ? (Calendar)this.mItems.get(var1) : null;
      } else {
         this.onClickCalendarPadding();
         return null;
      }
   }

   final boolean isMinRangeEdge(Calendar var1) {
      java.util.Calendar var7 = java.util.Calendar.getInstance();
      int var2 = this.mDelegate.getMinYear();
      int var3 = this.mDelegate.getMinYearMonth();
      boolean var4 = true;
      var7.set(var2, var3 - 1, this.mDelegate.getMinYearDay());
      long var5 = var7.getTimeInMillis();
      var7.set(var1.getYear(), var1.getMonth() - 1, var1.getDay());
      if (var7.getTimeInMillis() >= var5) {
         var4 = false;
      }

      return var4;
   }

   protected void onDestroy() {
   }

   protected void onLoopStart(int var1) {
   }

   protected void onMeasure(int var1, int var2) {
      super.onMeasure(var1, MeasureSpec.makeMeasureSpec(this.mItemHeight, 1073741824));
   }

   protected void onPreviewHook() {
   }

   final void performClickCalendar(Calendar var1, boolean var2) {
      if (this.mParentLayout != null && this.mDelegate.mInnerListener != null && this.mItems != null && this.mItems.size() != 0) {
         int var3 = CalendarUtil.getWeekViewIndexFromCalendar(var1, this.mDelegate.getWeekStart());
         if (this.mItems.contains(this.mDelegate.getCurrentDay())) {
            var3 = CalendarUtil.getWeekViewIndexFromCalendar(this.mDelegate.getCurrentDay(), this.mDelegate.getWeekStart());
         }

         Calendar var6 = (Calendar)this.mItems.get(var3);
         Calendar var5 = var6;
         if (this.mDelegate.getSelectMode() != 0) {
            if (this.mItems.contains(this.mDelegate.mSelectedCalendar)) {
               var5 = this.mDelegate.mSelectedCalendar;
            } else {
               this.mCurrentItem = -1;
               var5 = var6;
            }
         }

         var6 = var5;
         if (!this.isInRange(var5)) {
            var3 = this.getEdgeIndex(this.isMinRangeEdge(var5));
            var6 = (Calendar)this.mItems.get(var3);
         }

         var6.setCurrentDay(var6.equals(this.mDelegate.getCurrentDay()));
         this.mDelegate.mInnerListener.onWeekDateSelected(var6, false);
         int var4 = CalendarUtil.getWeekFromDayInMonth(var6, this.mDelegate.getWeekStart());
         this.mParentLayout.updateSelectWeek(var4);
         if (this.mDelegate.mCalendarSelectListener != null && var2 && this.mDelegate.getSelectMode() == 0) {
            this.mDelegate.mCalendarSelectListener.onCalendarSelect(var6, false);
         }

         this.mParentLayout.updateContentViewTranslateY();
         if (this.mDelegate.getSelectMode() == 0) {
            this.mCurrentItem = var3;
         }

         if (!this.mDelegate.isShowYearSelectedLayout && this.mDelegate.mIndexCalendar != null && var1.getYear() != this.mDelegate.mIndexCalendar.getYear() && this.mDelegate.mYearChangeListener != null) {
            this.mDelegate.mYearChangeListener.onYearChange(this.mDelegate.mIndexCalendar.getYear());
         }

         this.mDelegate.mIndexCalendar = var6;
         this.invalidate();
      }

   }

   final void setSelectedCalendar(Calendar var1) {
      if (this.mDelegate.getSelectMode() != 1 || var1.equals(this.mDelegate.mSelectedCalendar)) {
         this.mCurrentItem = this.mItems.indexOf(var1);
      }
   }

   final void setup(Calendar var1) {
      this.mItems = CalendarUtil.initCalendarForWeekView(var1, this.mDelegate, this.mDelegate.getWeekStart());
      this.addSchemesFromMap();
      this.invalidate();
   }

   void updateCurrentDate() {
      if (this.mItems != null) {
         if (this.mItems.contains(this.mDelegate.getCurrentDay())) {
            Iterator var2 = this.mItems.iterator();

            while(var2.hasNext()) {
               ((Calendar)var2.next()).setCurrentDay(false);
            }

            int var1 = this.mItems.indexOf(this.mDelegate.getCurrentDay());
            ((Calendar)this.mItems.get(var1)).setCurrentDay(true);
         }

         this.invalidate();
      }
   }

   final void updateShowMode() {
      this.invalidate();
   }

   final void updateSingleSelect() {
      if (!this.mItems.contains(this.mDelegate.mSelectedCalendar)) {
         this.mCurrentItem = -1;
         this.invalidate();
      }

   }

   final void updateWeekStart() {
      int var1 = (Integer)this.getTag();
      Calendar var2 = CalendarUtil.getFirstCalendarStartWithMinCalendar(this.mDelegate.getMinYear(), this.mDelegate.getMinYearMonth(), this.mDelegate.getMinYearDay(), var1 + 1, this.mDelegate.getWeekStart());
      this.setSelectedCalendar(this.mDelegate.mSelectedCalendar);
      this.setup(var2);
   }
}
