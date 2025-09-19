package com.haibin.calendarview;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.View.MeasureSpec;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import java.util.List;

public final class WeekViewPager extends ViewPager {
   private boolean isUpdateWeekView;
   private boolean isUsingScrollToCalendar;
   private CalendarViewDelegate mDelegate;
   CalendarLayout mParentLayout;
   private int mWeekCount;

   public WeekViewPager(Context var1) {
      this(var1, (AttributeSet)null);
   }

   public WeekViewPager(Context var1, AttributeSet var2) {
      super(var1, var2);
      this.isUsingScrollToCalendar = false;
   }

   private void init() {
      this.mWeekCount = CalendarUtil.getWeekCountBetweenBothCalendar(this.mDelegate.getMinYear(), this.mDelegate.getMinYearMonth(), this.mDelegate.getMinYearDay(), this.mDelegate.getMaxYear(), this.mDelegate.getMaxYearMonth(), this.mDelegate.getMaxYearDay(), this.mDelegate.getWeekStart());
      this.setAdapter(new WeekViewPagerAdapter(this));
      this.addOnPageChangeListener(new ViewPager.OnPageChangeListener(this) {
         final WeekViewPager this$0;

         {
            this.this$0 = var1;
         }

         public void onPageScrollStateChanged(int var1) {
         }

         public void onPageScrolled(int var1, float var2, int var3) {
         }

         public void onPageSelected(int var1) {
            if (this.this$0.getVisibility() != 0) {
               this.this$0.isUsingScrollToCalendar = false;
            } else if (this.this$0.isUsingScrollToCalendar) {
               this.this$0.isUsingScrollToCalendar = false;
            } else {
               BaseWeekView var3 = (BaseWeekView)this.this$0.findViewWithTag(var1);
               if (var3 != null) {
                  Calendar var2;
                  if (this.this$0.mDelegate.getSelectMode() != 0) {
                     var2 = this.this$0.mDelegate.mIndexCalendar;
                  } else {
                     var2 = this.this$0.mDelegate.mSelectedCalendar;
                  }

                  var3.performClickCalendar(var2, this.this$0.isUsingScrollToCalendar ^ true);
                  if (this.this$0.mDelegate.mWeekChangeListener != null) {
                     this.this$0.mDelegate.mWeekChangeListener.onWeekChange(this.this$0.getCurrentWeekCalendars());
                  }
               }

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

   final void clearMultiSelect() {
      for(int var1 = 0; var1 < this.getChildCount(); ++var1) {
         BaseWeekView var2 = (BaseWeekView)this.getChildAt(var1);
         var2.mCurrentItem = -1;
         var2.invalidate();
      }

   }

   final void clearSelectRange() {
      for(int var1 = 0; var1 < this.getChildCount(); ++var1) {
         ((BaseWeekView)this.getChildAt(var1)).invalidate();
      }

   }

   final void clearSingleSelect() {
      for(int var1 = 0; var1 < this.getChildCount(); ++var1) {
         BaseWeekView var2 = (BaseWeekView)this.getChildAt(var1);
         var2.mCurrentItem = -1;
         var2.invalidate();
      }

   }

   List<Calendar> getCurrentWeekCalendars() {
      List var1 = CalendarUtil.getWeekCalendars(this.mDelegate.mIndexCalendar, this.mDelegate);
      this.mDelegate.addSchemesFromMap(var1);
      return var1;
   }

   void notifyDataSetChanged() {
      this.mWeekCount = CalendarUtil.getWeekCountBetweenBothCalendar(this.mDelegate.getMinYear(), this.mDelegate.getMinYearMonth(), this.mDelegate.getMinYearDay(), this.mDelegate.getMaxYear(), this.mDelegate.getMaxYearMonth(), this.mDelegate.getMaxYearDay(), this.mDelegate.getWeekStart());
      this.notifyAdapterDataSetChanged();
   }

   public boolean onInterceptTouchEvent(MotionEvent var1) {
      boolean var2;
      if (this.mDelegate.isWeekViewScrollable() && super.onInterceptTouchEvent(var1)) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   protected void onMeasure(int var1, int var2) {
      super.onMeasure(var1, MeasureSpec.makeMeasureSpec(this.mDelegate.getCalendarItemHeight(), 1073741824));
   }

   public boolean onTouchEvent(MotionEvent var1) {
      boolean var2;
      if (this.mDelegate.isWeekViewScrollable() && super.onTouchEvent(var1)) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   void scrollToCalendar(int var1, int var2, int var3, boolean var4, boolean var5) {
      this.isUsingScrollToCalendar = true;
      Calendar var6 = new Calendar();
      var6.setYear(var1);
      var6.setMonth(var2);
      var6.setDay(var3);
      var6.setCurrentDay(var6.equals(this.mDelegate.getCurrentDay()));
      LunarCalendar.setupLunarCalendar(var6);
      this.mDelegate.mIndexCalendar = var6;
      this.mDelegate.mSelectedCalendar = var6;
      this.mDelegate.updateSelectCalendarScheme();
      this.updateSelected(var6, var4);
      if (this.mDelegate.mInnerListener != null) {
         this.mDelegate.mInnerListener.onWeekDateSelected(var6, false);
      }

      if (this.mDelegate.mCalendarSelectListener != null && var5) {
         this.mDelegate.mCalendarSelectListener.onCalendarSelect(var6, false);
      }

      var1 = CalendarUtil.getWeekFromDayInMonth(var6, this.mDelegate.getWeekStart());
      this.mParentLayout.updateSelectWeek(var1);
   }

   void scrollToCurrent(boolean var1) {
      this.isUsingScrollToCalendar = true;
      int var2 = CalendarUtil.getWeekFromCalendarStartWithMinCalendar(this.mDelegate.getCurrentDay(), this.mDelegate.getMinYear(), this.mDelegate.getMinYearMonth(), this.mDelegate.getMinYearDay(), this.mDelegate.getWeekStart()) - 1;
      if (this.getCurrentItem() == var2) {
         this.isUsingScrollToCalendar = false;
      }

      this.setCurrentItem(var2, var1);
      BaseWeekView var3 = (BaseWeekView)this.findViewWithTag(var2);
      if (var3 != null) {
         var3.performClickCalendar(this.mDelegate.getCurrentDay(), false);
         var3.setSelectedCalendar(this.mDelegate.getCurrentDay());
         var3.invalidate();
      }

      if (this.mDelegate.mCalendarSelectListener != null && this.getVisibility() == 0) {
         this.mDelegate.mCalendarSelectListener.onCalendarSelect(this.mDelegate.mSelectedCalendar, false);
      }

      if (this.getVisibility() == 0) {
         this.mDelegate.mInnerListener.onWeekDateSelected(this.mDelegate.getCurrentDay(), false);
      }

      var2 = CalendarUtil.getWeekFromDayInMonth(this.mDelegate.getCurrentDay(), this.mDelegate.getWeekStart());
      this.mParentLayout.updateSelectWeek(var2);
   }

   void setup(CalendarViewDelegate var1) {
      this.mDelegate = var1;
      this.init();
   }

   void updateCurrentDate() {
      for(int var1 = 0; var1 < this.getChildCount(); ++var1) {
         ((BaseWeekView)this.getChildAt(var1)).updateCurrentDate();
      }

   }

   void updateDefaultSelect() {
      BaseWeekView var1 = (BaseWeekView)this.findViewWithTag(this.getCurrentItem());
      if (var1 != null) {
         var1.setSelectedCalendar(this.mDelegate.mSelectedCalendar);
         var1.invalidate();
      }

   }

   final void updateItemHeight() {
      for(int var1 = 0; var1 < this.getChildCount(); ++var1) {
         BaseWeekView var2 = (BaseWeekView)this.getChildAt(var1);
         var2.updateItemHeight();
         var2.requestLayout();
      }

   }

   void updateRange() {
      this.isUpdateWeekView = true;
      this.notifyDataSetChanged();
      this.isUpdateWeekView = false;
      if (this.getVisibility() == 0) {
         this.isUsingScrollToCalendar = true;
         Calendar var2 = this.mDelegate.mSelectedCalendar;
         this.updateSelected(var2, false);
         if (this.mDelegate.mInnerListener != null) {
            this.mDelegate.mInnerListener.onWeekDateSelected(var2, false);
         }

         if (this.mDelegate.mCalendarSelectListener != null) {
            this.mDelegate.mCalendarSelectListener.onCalendarSelect(var2, false);
         }

         int var1 = CalendarUtil.getWeekFromDayInMonth(var2, this.mDelegate.getWeekStart());
         this.mParentLayout.updateSelectWeek(var1);
      }
   }

   void updateScheme() {
      for(int var1 = 0; var1 < this.getChildCount(); ++var1) {
         ((BaseWeekView)this.getChildAt(var1)).update();
      }

   }

   void updateSelected() {
      for(int var1 = 0; var1 < this.getChildCount(); ++var1) {
         BaseWeekView var2 = (BaseWeekView)this.getChildAt(var1);
         var2.setSelectedCalendar(this.mDelegate.mSelectedCalendar);
         var2.invalidate();
      }

   }

   void updateSelected(Calendar var1, boolean var2) {
      int var3 = CalendarUtil.getWeekFromCalendarStartWithMinCalendar(var1, this.mDelegate.getMinYear(), this.mDelegate.getMinYearMonth(), this.mDelegate.getMinYearDay(), this.mDelegate.getWeekStart());
      boolean var4 = true;
      --var3;
      if (this.getCurrentItem() == var3) {
         var4 = false;
      }

      this.isUsingScrollToCalendar = var4;
      this.setCurrentItem(var3, var2);
      BaseWeekView var5 = (BaseWeekView)this.findViewWithTag(var3);
      if (var5 != null) {
         var5.setSelectedCalendar(var1);
         var5.invalidate();
      }

   }

   void updateShowMode() {
      for(int var1 = 0; var1 < this.getChildCount(); ++var1) {
         ((BaseWeekView)this.getChildAt(var1)).updateShowMode();
      }

   }

   void updateSingleSelect() {
      if (this.mDelegate.getSelectMode() != 0) {
         for(int var1 = 0; var1 < this.getChildCount(); ++var1) {
            ((BaseWeekView)this.getChildAt(var1)).updateSingleSelect();
         }

      }
   }

   final void updateStyle() {
      for(int var1 = 0; var1 < this.getChildCount(); ++var1) {
         BaseWeekView var2 = (BaseWeekView)this.getChildAt(var1);
         var2.updateStyle();
         var2.invalidate();
      }

   }

   void updateWeekStart() {
      if (this.getAdapter() != null) {
         int var2 = this.getAdapter().getCount();
         int var1 = CalendarUtil.getWeekCountBetweenBothCalendar(this.mDelegate.getMinYear(), this.mDelegate.getMinYearMonth(), this.mDelegate.getMinYearDay(), this.mDelegate.getMaxYear(), this.mDelegate.getMaxYearMonth(), this.mDelegate.getMaxYearDay(), this.mDelegate.getWeekStart());
         this.mWeekCount = var1;
         if (var2 != var1) {
            this.isUpdateWeekView = true;
            this.getAdapter().notifyDataSetChanged();
         }

         for(var1 = 0; var1 < this.getChildCount(); ++var1) {
            ((BaseWeekView)this.getChildAt(var1)).updateWeekStart();
         }

         this.isUpdateWeekView = false;
         this.updateSelected(this.mDelegate.mSelectedCalendar, false);
      }
   }

   void updateWeekViewClass() {
      this.isUpdateWeekView = true;
      this.notifyAdapterDataSetChanged();
      this.isUpdateWeekView = false;
   }

   private class WeekViewPagerAdapter extends PagerAdapter {
      final WeekViewPager this$0;

      private WeekViewPagerAdapter(WeekViewPager var1) {
         this.this$0 = var1;
      }

      // $FF: synthetic method
      WeekViewPagerAdapter(WeekViewPager var1, Object var2) {
         this(var1);
      }

      public void destroyItem(ViewGroup var1, int var2, Object var3) {
         BaseWeekView var4 = (BaseWeekView)var3;
         var4.onDestroy();
         var1.removeView(var4);
      }

      public int getCount() {
         return this.this$0.mWeekCount;
      }

      public int getItemPosition(Object var1) {
         int var2;
         if (this.this$0.isUpdateWeekView) {
            var2 = -2;
         } else {
            var2 = super.getItemPosition(var1);
         }

         return var2;
      }

      public Object instantiateItem(ViewGroup var1, int var2) {
         Calendar var3 = CalendarUtil.getFirstCalendarStartWithMinCalendar(this.this$0.mDelegate.getMinYear(), this.this$0.mDelegate.getMinYearMonth(), this.this$0.mDelegate.getMinYearDay(), var2 + 1, this.this$0.mDelegate.getWeekStart());

         BaseWeekView var4;
         try {
            var4 = (BaseWeekView)this.this$0.mDelegate.getWeekViewClass().getConstructor(Context.class).newInstance(this.this$0.getContext());
         } catch (Exception var5) {
            var5.printStackTrace();
            return new DefaultWeekView(this.this$0.getContext());
         }

         var4.mParentLayout = this.this$0.mParentLayout;
         var4.setup(this.this$0.mDelegate);
         var4.setup(var3);
         var4.setTag(var2);
         var4.setSelectedCalendar(this.this$0.mDelegate.mSelectedCalendar);
         var1.addView(var4);
         return var4;
      }

      public boolean isViewFromObject(View var1, Object var2) {
         return var1.equals(var2);
      }
   }
}
