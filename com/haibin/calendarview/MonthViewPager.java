package com.haibin.calendarview;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import java.util.List;

public final class MonthViewPager extends ViewPager {
   private boolean isUpdateMonthView;
   private boolean isUsingScrollToCalendar;
   private int mCurrentViewHeight;
   private CalendarViewDelegate mDelegate;
   private int mMonthCount;
   private int mNextViewHeight;
   CalendarLayout mParentLayout;
   private int mPreViewHeight;
   WeekBar mWeekBar;
   WeekViewPager mWeekPager;

   public MonthViewPager(Context var1) {
      this(var1, (AttributeSet)null);
   }

   public MonthViewPager(Context var1, AttributeSet var2) {
      super(var1, var2);
      this.isUsingScrollToCalendar = false;
   }

   private void init() {
      this.mMonthCount = (this.mDelegate.getMaxYear() - this.mDelegate.getMinYear()) * 12 - this.mDelegate.getMinYearMonth() + 1 + this.mDelegate.getMaxYearMonth();
      this.setAdapter(new MonthViewPagerAdapter(this));
      this.addOnPageChangeListener(new ViewPager.OnPageChangeListener(this) {
         final MonthViewPager this$0;

         {
            this.this$0 = var1;
         }

         public void onPageScrollStateChanged(int var1) {
         }

         public void onPageScrolled(int var1, float var2, int var3) {
            if (this.this$0.mDelegate.getMonthViewShowMode() != 0) {
               float var4;
               if (var1 < this.this$0.getCurrentItem()) {
                  var4 = (float)this.this$0.mPreViewHeight * (1.0F - var2);
                  var1 = this.this$0.mCurrentViewHeight;
               } else {
                  var4 = (float)this.this$0.mCurrentViewHeight * (1.0F - var2);
                  var1 = this.this$0.mNextViewHeight;
               }

               var1 = (int)(var4 + (float)var1 * var2);
               ViewGroup.LayoutParams var5 = this.this$0.getLayoutParams();
               var5.height = var1;
               this.this$0.setLayoutParams(var5);
            }
         }

         public void onPageSelected(int var1) {
            Calendar var2 = CalendarUtil.getFirstCalendarFromMonthViewPager(var1, this.this$0.mDelegate);
            if (this.this$0.getVisibility() == 0) {
               if (!this.this$0.mDelegate.isShowYearSelectedLayout && this.this$0.mDelegate.mIndexCalendar != null && var2.getYear() != this.this$0.mDelegate.mIndexCalendar.getYear() && this.this$0.mDelegate.mYearChangeListener != null) {
                  this.this$0.mDelegate.mYearChangeListener.onYearChange(var2.getYear());
               }

               this.this$0.mDelegate.mIndexCalendar = var2;
            }

            if (this.this$0.mDelegate.mMonthChangeListener != null) {
               this.this$0.mDelegate.mMonthChangeListener.onMonthChange(var2.getYear(), var2.getMonth());
            }

            if (this.this$0.mWeekPager.getVisibility() == 0) {
               this.this$0.updateMonthViewHeight(var2.getYear(), var2.getMonth());
            } else {
               if (this.this$0.mDelegate.getSelectMode() == 0) {
                  if (!var2.isCurrentMonth()) {
                     this.this$0.mDelegate.mSelectedCalendar = var2;
                  } else {
                     this.this$0.mDelegate.mSelectedCalendar = CalendarUtil.getRangeEdgeCalendar(var2, this.this$0.mDelegate);
                  }

                  this.this$0.mDelegate.mIndexCalendar = this.this$0.mDelegate.mSelectedCalendar;
               } else if (this.this$0.mDelegate.mSelectedStartRangeCalendar != null && this.this$0.mDelegate.mSelectedStartRangeCalendar.isSameMonth(this.this$0.mDelegate.mIndexCalendar)) {
                  this.this$0.mDelegate.mIndexCalendar = this.this$0.mDelegate.mSelectedStartRangeCalendar;
               } else if (var2.isSameMonth(this.this$0.mDelegate.mSelectedCalendar)) {
                  this.this$0.mDelegate.mIndexCalendar = this.this$0.mDelegate.mSelectedCalendar;
               }

               this.this$0.mDelegate.updateSelectCalendarScheme();
               if (!this.this$0.isUsingScrollToCalendar && this.this$0.mDelegate.getSelectMode() == 0) {
                  this.this$0.mWeekBar.onDateSelected(this.this$0.mDelegate.mSelectedCalendar, this.this$0.mDelegate.getWeekStart(), false);
                  if (this.this$0.mDelegate.mCalendarSelectListener != null) {
                     this.this$0.mDelegate.mCalendarSelectListener.onCalendarSelect(this.this$0.mDelegate.mSelectedCalendar, false);
                  }
               }

               BaseMonthView var3 = (BaseMonthView)this.this$0.findViewWithTag(var1);
               if (var3 != null) {
                  var1 = var3.getSelectedIndex(this.this$0.mDelegate.mIndexCalendar);
                  if (this.this$0.mDelegate.getSelectMode() == 0) {
                     var3.mCurrentItem = var1;
                  }

                  if (var1 >= 0 && this.this$0.mParentLayout != null) {
                     this.this$0.mParentLayout.updateSelectPosition(var1);
                  }

                  var3.invalidate();
               }

               this.this$0.mWeekPager.updateSelected(this.this$0.mDelegate.mIndexCalendar, false);
               this.this$0.updateMonthViewHeight(var2.getYear(), var2.getMonth());
               this.this$0.isUsingScrollToCalendar = false;
            }
         }
      });
   }

   private void notifyAdapterDataSetChanged() {
      if (this.getAdapter() != null) {
         this.getAdapter().notifyDataSetChanged();
      }
   }

   private void updateMonthViewHeight(int var1, int var2) {
      if (this.mDelegate.getMonthViewShowMode() == 0) {
         this.mCurrentViewHeight = this.mDelegate.getCalendarItemHeight() * 6;
         this.getLayoutParams().height = this.mCurrentViewHeight;
      } else {
         if (this.mParentLayout != null) {
            if (this.getVisibility() != 0) {
               ViewGroup.LayoutParams var3 = this.getLayoutParams();
               var3.height = CalendarUtil.getMonthViewHeight(var1, var2, this.mDelegate.getCalendarItemHeight(), this.mDelegate.getWeekStart(), this.mDelegate.getMonthViewShowMode());
               this.setLayoutParams(var3);
            }

            this.mParentLayout.updateContentViewTranslateY();
         }

         this.mCurrentViewHeight = CalendarUtil.getMonthViewHeight(var1, var2, this.mDelegate.getCalendarItemHeight(), this.mDelegate.getWeekStart(), this.mDelegate.getMonthViewShowMode());
         if (var2 == 1) {
            this.mPreViewHeight = CalendarUtil.getMonthViewHeight(var1 - 1, 12, this.mDelegate.getCalendarItemHeight(), this.mDelegate.getWeekStart(), this.mDelegate.getMonthViewShowMode());
            this.mNextViewHeight = CalendarUtil.getMonthViewHeight(var1, 2, this.mDelegate.getCalendarItemHeight(), this.mDelegate.getWeekStart(), this.mDelegate.getMonthViewShowMode());
         } else {
            this.mPreViewHeight = CalendarUtil.getMonthViewHeight(var1, var2 - 1, this.mDelegate.getCalendarItemHeight(), this.mDelegate.getWeekStart(), this.mDelegate.getMonthViewShowMode());
            if (var2 == 12) {
               this.mNextViewHeight = CalendarUtil.getMonthViewHeight(var1 + 1, 1, this.mDelegate.getCalendarItemHeight(), this.mDelegate.getWeekStart(), this.mDelegate.getMonthViewShowMode());
            } else {
               this.mNextViewHeight = CalendarUtil.getMonthViewHeight(var1, var2 + 1, this.mDelegate.getCalendarItemHeight(), this.mDelegate.getWeekStart(), this.mDelegate.getMonthViewShowMode());
            }
         }

      }
   }

   final void clearMultiSelect() {
      for(int var1 = 0; var1 < this.getChildCount(); ++var1) {
         BaseMonthView var2 = (BaseMonthView)this.getChildAt(var1);
         var2.mCurrentItem = -1;
         var2.invalidate();
      }

   }

   final void clearSelectRange() {
      for(int var1 = 0; var1 < this.getChildCount(); ++var1) {
         ((BaseMonthView)this.getChildAt(var1)).invalidate();
      }

   }

   final void clearSingleSelect() {
      for(int var1 = 0; var1 < this.getChildCount(); ++var1) {
         BaseMonthView var2 = (BaseMonthView)this.getChildAt(var1);
         var2.mCurrentItem = -1;
         var2.invalidate();
      }

   }

   List<Calendar> getCurrentMonthCalendars() {
      BaseMonthView var1 = (BaseMonthView)this.findViewWithTag(this.getCurrentItem());
      return var1 == null ? null : var1.mItems;
   }

   void notifyDataSetChanged() {
      this.mMonthCount = (this.mDelegate.getMaxYear() - this.mDelegate.getMinYear()) * 12 - this.mDelegate.getMinYearMonth() + 1 + this.mDelegate.getMaxYearMonth();
      this.notifyAdapterDataSetChanged();
   }

   public boolean onInterceptTouchEvent(MotionEvent var1) {
      boolean var2;
      if (this.mDelegate.isMonthViewScrollable() && super.onInterceptTouchEvent(var1)) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   public boolean onTouchEvent(MotionEvent var1) {
      boolean var2;
      if (this.mDelegate.isMonthViewScrollable() && super.onTouchEvent(var1)) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   void scrollToCalendar(int var1, int var2, int var3, boolean var4, boolean var5) {
      this.isUsingScrollToCalendar = true;
      Calendar var7 = new Calendar();
      var7.setYear(var1);
      var7.setMonth(var2);
      var7.setDay(var3);
      var7.setCurrentDay(var7.equals(this.mDelegate.getCurrentDay()));
      LunarCalendar.setupLunarCalendar(var7);
      this.mDelegate.mIndexCalendar = var7;
      this.mDelegate.mSelectedCalendar = var7;
      this.mDelegate.updateSelectCalendarScheme();
      var1 = (var7.getYear() - this.mDelegate.getMinYear()) * 12 + var7.getMonth() - this.mDelegate.getMinYearMonth();
      if (this.getCurrentItem() == var1) {
         this.isUsingScrollToCalendar = false;
      }

      this.setCurrentItem(var1, var4);
      BaseMonthView var6 = (BaseMonthView)this.findViewWithTag(var1);
      if (var6 != null) {
         var6.setSelectedCalendar(this.mDelegate.mIndexCalendar);
         var6.invalidate();
         CalendarLayout var8 = this.mParentLayout;
         if (var8 != null) {
            var8.updateSelectPosition(var6.getSelectedIndex(this.mDelegate.mIndexCalendar));
         }
      }

      if (this.mParentLayout != null) {
         var1 = CalendarUtil.getWeekFromDayInMonth(var7, this.mDelegate.getWeekStart());
         this.mParentLayout.updateSelectWeek(var1);
      }

      if (this.mDelegate.mCalendarSelectListener != null && var5) {
         this.mDelegate.mCalendarSelectListener.onCalendarSelect(var7, false);
      }

      if (this.mDelegate.mInnerListener != null) {
         this.mDelegate.mInnerListener.onMonthDateSelected(var7, false);
      }

      this.updateSelected();
   }

   void scrollToCurrent(boolean var1) {
      this.isUsingScrollToCalendar = true;
      int var2 = (this.mDelegate.getCurrentDay().getYear() - this.mDelegate.getMinYear()) * 12 + this.mDelegate.getCurrentDay().getMonth() - this.mDelegate.getMinYearMonth();
      if (this.getCurrentItem() == var2) {
         this.isUsingScrollToCalendar = false;
      }

      this.setCurrentItem(var2, var1);
      BaseMonthView var3 = (BaseMonthView)this.findViewWithTag(var2);
      if (var3 != null) {
         var3.setSelectedCalendar(this.mDelegate.getCurrentDay());
         var3.invalidate();
         CalendarLayout var4 = this.mParentLayout;
         if (var4 != null) {
            var4.updateSelectPosition(var3.getSelectedIndex(this.mDelegate.getCurrentDay()));
         }
      }

      if (this.mDelegate.mCalendarSelectListener != null && this.getVisibility() == 0) {
         this.mDelegate.mCalendarSelectListener.onCalendarSelect(this.mDelegate.mSelectedCalendar, false);
      }

   }

   public void setCurrentItem(int var1) {
      this.setCurrentItem(var1, true);
   }

   public void setCurrentItem(int var1, boolean var2) {
      if (Math.abs(this.getCurrentItem() - var1) > 1) {
         super.setCurrentItem(var1, false);
      } else {
         super.setCurrentItem(var1, var2);
      }

   }

   void setup(CalendarViewDelegate var1) {
      this.mDelegate = var1;
      this.updateMonthViewHeight(var1.getCurrentDay().getYear(), this.mDelegate.getCurrentDay().getMonth());
      ViewGroup.LayoutParams var2 = this.getLayoutParams();
      var2.height = this.mCurrentViewHeight;
      this.setLayoutParams(var2);
      this.init();
   }

   void updateCurrentDate() {
      for(int var1 = 0; var1 < this.getChildCount(); ++var1) {
         ((BaseMonthView)this.getChildAt(var1)).updateCurrentDate();
      }

   }

   void updateDefaultSelect() {
      BaseMonthView var2 = (BaseMonthView)this.findViewWithTag(this.getCurrentItem());
      if (var2 != null) {
         int var1 = var2.getSelectedIndex(this.mDelegate.mSelectedCalendar);
         var2.mCurrentItem = var1;
         if (var1 >= 0) {
            CalendarLayout var3 = this.mParentLayout;
            if (var3 != null) {
               var3.updateSelectPosition(var1);
            }
         }

         var2.invalidate();
      }

   }

   final void updateItemHeight() {
      int var1;
      for(var1 = 0; var1 < this.getChildCount(); ++var1) {
         BaseMonthView var3 = (BaseMonthView)this.getChildAt(var1);
         var3.updateItemHeight();
         var3.requestLayout();
      }

      int var2 = this.mDelegate.mIndexCalendar.getYear();
      var1 = this.mDelegate.mIndexCalendar.getMonth();
      this.mCurrentViewHeight = CalendarUtil.getMonthViewHeight(var2, var1, this.mDelegate.getCalendarItemHeight(), this.mDelegate.getWeekStart(), this.mDelegate.getMonthViewShowMode());
      if (var1 == 1) {
         this.mPreViewHeight = CalendarUtil.getMonthViewHeight(var2 - 1, 12, this.mDelegate.getCalendarItemHeight(), this.mDelegate.getWeekStart(), this.mDelegate.getMonthViewShowMode());
         this.mNextViewHeight = CalendarUtil.getMonthViewHeight(var2, 2, this.mDelegate.getCalendarItemHeight(), this.mDelegate.getWeekStart(), this.mDelegate.getMonthViewShowMode());
      } else {
         this.mPreViewHeight = CalendarUtil.getMonthViewHeight(var2, var1 - 1, this.mDelegate.getCalendarItemHeight(), this.mDelegate.getWeekStart(), this.mDelegate.getMonthViewShowMode());
         if (var1 == 12) {
            this.mNextViewHeight = CalendarUtil.getMonthViewHeight(var2 + 1, 1, this.mDelegate.getCalendarItemHeight(), this.mDelegate.getWeekStart(), this.mDelegate.getMonthViewShowMode());
         } else {
            this.mNextViewHeight = CalendarUtil.getMonthViewHeight(var2, var1 + 1, this.mDelegate.getCalendarItemHeight(), this.mDelegate.getWeekStart(), this.mDelegate.getMonthViewShowMode());
         }
      }

      ViewGroup.LayoutParams var4 = this.getLayoutParams();
      var4.height = this.mCurrentViewHeight;
      this.setLayoutParams(var4);
   }

   void updateMonthViewClass() {
      this.isUpdateMonthView = true;
      this.notifyAdapterDataSetChanged();
      this.isUpdateMonthView = false;
   }

   final void updateRange() {
      this.isUpdateMonthView = true;
      this.notifyDataSetChanged();
      this.isUpdateMonthView = false;
      if (this.getVisibility() == 0) {
         this.isUsingScrollToCalendar = false;
         Calendar var4 = this.mDelegate.mSelectedCalendar;
         int var1 = (var4.getYear() - this.mDelegate.getMinYear()) * 12 + var4.getMonth() - this.mDelegate.getMinYearMonth();
         this.setCurrentItem(var1, false);
         BaseMonthView var2 = (BaseMonthView)this.findViewWithTag(var1);
         if (var2 != null) {
            var2.setSelectedCalendar(this.mDelegate.mIndexCalendar);
            var2.invalidate();
            CalendarLayout var3 = this.mParentLayout;
            if (var3 != null) {
               var3.updateSelectPosition(var2.getSelectedIndex(this.mDelegate.mIndexCalendar));
            }
         }

         if (this.mParentLayout != null) {
            var1 = CalendarUtil.getWeekFromDayInMonth(var4, this.mDelegate.getWeekStart());
            this.mParentLayout.updateSelectWeek(var1);
         }

         if (this.mDelegate.mInnerListener != null) {
            this.mDelegate.mInnerListener.onMonthDateSelected(var4, false);
         }

         if (this.mDelegate.mCalendarSelectListener != null) {
            this.mDelegate.mCalendarSelectListener.onCalendarSelect(var4, false);
         }

         this.updateSelected();
      }
   }

   void updateScheme() {
      for(int var1 = 0; var1 < this.getChildCount(); ++var1) {
         ((BaseMonthView)this.getChildAt(var1)).update();
      }

   }

   void updateSelected() {
      for(int var1 = 0; var1 < this.getChildCount(); ++var1) {
         BaseMonthView var2 = (BaseMonthView)this.getChildAt(var1);
         var2.setSelectedCalendar(this.mDelegate.mSelectedCalendar);
         var2.invalidate();
      }

   }

   void updateShowMode() {
      int var1;
      for(var1 = 0; var1 < this.getChildCount(); ++var1) {
         BaseMonthView var2 = (BaseMonthView)this.getChildAt(var1);
         var2.updateShowMode();
         var2.requestLayout();
      }

      if (this.mDelegate.getMonthViewShowMode() == 0) {
         var1 = this.mDelegate.getCalendarItemHeight() * 6;
         this.mCurrentViewHeight = var1;
         this.mNextViewHeight = var1;
         this.mPreViewHeight = var1;
      } else {
         this.updateMonthViewHeight(this.mDelegate.mSelectedCalendar.getYear(), this.mDelegate.mSelectedCalendar.getMonth());
      }

      ViewGroup.LayoutParams var3 = this.getLayoutParams();
      var3.height = this.mCurrentViewHeight;
      this.setLayoutParams(var3);
      CalendarLayout var4 = this.mParentLayout;
      if (var4 != null) {
         var4.updateContentViewTranslateY();
      }

   }

   final void updateStyle() {
      for(int var1 = 0; var1 < this.getChildCount(); ++var1) {
         BaseMonthView var2 = (BaseMonthView)this.getChildAt(var1);
         var2.updateStyle();
         var2.invalidate();
      }

   }

   void updateWeekStart() {
      int var1;
      for(var1 = 0; var1 < this.getChildCount(); ++var1) {
         BaseMonthView var2 = (BaseMonthView)this.getChildAt(var1);
         var2.updateWeekStart();
         var2.requestLayout();
      }

      this.updateMonthViewHeight(this.mDelegate.mSelectedCalendar.getYear(), this.mDelegate.mSelectedCalendar.getMonth());
      ViewGroup.LayoutParams var3 = this.getLayoutParams();
      var3.height = this.mCurrentViewHeight;
      this.setLayoutParams(var3);
      if (this.mParentLayout != null) {
         var1 = CalendarUtil.getWeekFromDayInMonth(this.mDelegate.mSelectedCalendar, this.mDelegate.getWeekStart());
         this.mParentLayout.updateSelectWeek(var1);
      }

      this.updateSelected();
   }

   private final class MonthViewPagerAdapter extends PagerAdapter {
      final MonthViewPager this$0;

      private MonthViewPagerAdapter(MonthViewPager var1) {
         this.this$0 = var1;
      }

      // $FF: synthetic method
      MonthViewPagerAdapter(MonthViewPager var1, Object var2) {
         this(var1);
      }

      public void destroyItem(ViewGroup var1, int var2, Object var3) {
         BaseView var4 = (BaseView)var3;
         var4.onDestroy();
         var1.removeView(var4);
      }

      public int getCount() {
         return this.this$0.mMonthCount;
      }

      public int getItemPosition(Object var1) {
         int var2;
         if (this.this$0.isUpdateMonthView) {
            var2 = -2;
         } else {
            var2 = super.getItemPosition(var1);
         }

         return var2;
      }

      public Object instantiateItem(ViewGroup var1, int var2) {
         int var4 = (this.this$0.mDelegate.getMinYearMonth() + var2 - 1) / 12;
         int var5 = this.this$0.mDelegate.getMinYear();
         int var3 = this.this$0.mDelegate.getMinYearMonth();

         BaseMonthView var6;
         try {
            var6 = (BaseMonthView)this.this$0.mDelegate.getMonthViewClass().getConstructor(Context.class).newInstance(this.this$0.getContext());
         } catch (Exception var7) {
            var7.printStackTrace();
            return new DefaultMonthView(this.this$0.getContext());
         }

         var6.mMonthViewPager = this.this$0;
         var6.mParentLayout = this.this$0.mParentLayout;
         var6.setup(this.this$0.mDelegate);
         var6.setTag(var2);
         var6.initMonthWithDate(var4 + var5, (var3 + var2 - 1) % 12 + 1);
         var6.setSelectedCalendar(this.this$0.mDelegate.mSelectedCalendar);
         var1.addView(var6);
         return var6;
      }

      public boolean isViewFromObject(View var1, Object var2) {
         return var1.equals(var2);
      }
   }
}
