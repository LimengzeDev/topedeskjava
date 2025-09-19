package com.haibin.calendarview;

import android.content.Context;
import android.view.View.MeasureSpec;
import java.util.Iterator;

public abstract class BaseMonthView extends BaseView {
   protected int mHeight;
   protected int mLineCount;
   protected int mMonth;
   MonthViewPager mMonthViewPager;
   protected int mNextDiff;
   protected int mYear;

   public BaseMonthView(Context var1) {
      super(var1);
   }

   private void initCalendar() {
      this.mNextDiff = CalendarUtil.getMonthEndDiff(this.mYear, this.mMonth, this.mDelegate.getWeekStart());
      int var1 = CalendarUtil.getMonthViewStartDiff(this.mYear, this.mMonth, this.mDelegate.getWeekStart());
      int var2 = CalendarUtil.getMonthDaysCount(this.mYear, this.mMonth);
      this.mItems = CalendarUtil.initCalendarForMonthView(this.mYear, this.mMonth, this.mDelegate.getCurrentDay(), this.mDelegate.getWeekStart());
      if (this.mItems.contains(this.mDelegate.getCurrentDay())) {
         this.mCurrentItem = this.mItems.indexOf(this.mDelegate.getCurrentDay());
      } else {
         this.mCurrentItem = this.mItems.indexOf(this.mDelegate.mSelectedCalendar);
      }

      if (this.mCurrentItem > 0 && this.mDelegate.mCalendarInterceptListener != null && this.mDelegate.mCalendarInterceptListener.onCalendarIntercept(this.mDelegate.mSelectedCalendar)) {
         this.mCurrentItem = -1;
      }

      if (this.mDelegate.getMonthViewShowMode() == 0) {
         this.mLineCount = 6;
      } else {
         this.mLineCount = (var1 + var2 + this.mNextDiff) / 7;
      }

      this.addSchemesFromMap();
      this.invalidate();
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
            this.mDelegate.mClickCalendarPaddingListener.onClickCalendarPadding(this.mX, this.mY, true, var3, this.getClickCalendarPaddingObject(this.mX, this.mY, var3));
         }
      }
   }

   protected Object getClickCalendarPaddingObject(float var1, float var2, Calendar var3) {
      return null;
   }

   protected Calendar getIndex() {
      if (this.mItemWidth != 0 && this.mItemHeight != 0) {
         if (!(this.mX <= (float)this.mDelegate.getCalendarPaddingLeft()) && !(this.mX >= (float)(this.getWidth() - this.mDelegate.getCalendarPaddingRight()))) {
            int var2 = (int)(this.mX - (float)this.mDelegate.getCalendarPaddingLeft()) / this.mItemWidth;
            int var1 = var2;
            if (var2 >= 7) {
               var1 = 6;
            }

            var1 += (int)this.mY / this.mItemHeight * 7;
            if (var1 >= 0 && var1 < this.mItems.size()) {
               return (Calendar)this.mItems.get(var1);
            }

            return null;
         }

         this.onClickCalendarPadding();
      }

      return null;
   }

   protected final int getSelectedIndex(Calendar var1) {
      return this.mItems.indexOf(var1);
   }

   final void initMonthWithDate(int var1, int var2) {
      this.mYear = var1;
      this.mMonth = var2;
      this.initCalendar();
      this.mHeight = CalendarUtil.getMonthViewHeight(var1, var2, this.mItemHeight, this.mDelegate.getWeekStart(), this.mDelegate.getMonthViewShowMode());
   }

   protected void onDestroy() {
   }

   protected void onLoopStart(int var1, int var2) {
   }

   protected void onMeasure(int var1, int var2) {
      if (this.mLineCount != 0) {
         var2 = MeasureSpec.makeMeasureSpec(this.mHeight, 1073741824);
      }

      super.onMeasure(var1, var2);
   }

   protected void onPreviewHook() {
   }

   final void setSelectedCalendar(Calendar var1) {
      this.mCurrentItem = this.mItems.indexOf(var1);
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

   void updateItemHeight() {
      super.updateItemHeight();
      this.mHeight = CalendarUtil.getMonthViewHeight(this.mYear, this.mMonth, this.mItemHeight, this.mDelegate.getWeekStart(), this.mDelegate.getMonthViewShowMode());
   }

   final void updateShowMode() {
      this.mLineCount = CalendarUtil.getMonthViewLineCount(this.mYear, this.mMonth, this.mDelegate.getWeekStart(), this.mDelegate.getMonthViewShowMode());
      this.mHeight = CalendarUtil.getMonthViewHeight(this.mYear, this.mMonth, this.mItemHeight, this.mDelegate.getWeekStart(), this.mDelegate.getMonthViewShowMode());
      this.invalidate();
   }

   final void updateWeekStart() {
      this.initCalendar();
      this.mHeight = CalendarUtil.getMonthViewHeight(this.mYear, this.mMonth, this.mItemHeight, this.mDelegate.getWeekStart(), this.mDelegate.getMonthViewShowMode());
   }
}
