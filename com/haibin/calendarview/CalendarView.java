package com.haibin.calendarview;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.View.MeasureSpec;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import androidx.viewpager.widget.ViewPager;
import com.tpln.view.R.id;
import com.tpln.view.R.layout;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class CalendarView extends FrameLayout {
   private final CalendarViewDelegate mDelegate;
   private MonthViewPager mMonthPager;
   CalendarLayout mParentLayout;
   private WeekBar mWeekBar;
   private View mWeekLine;
   private WeekViewPager mWeekPager;
   private YearViewPager mYearViewPager;

   public CalendarView(Context var1) {
      this(var1, (AttributeSet)null);
   }

   public CalendarView(Context var1, AttributeSet var2) {
      super(var1, var2);
      this.mDelegate = new CalendarViewDelegate(var1, var2);
      this.init(var1);
   }

   private void closeSelectLayout(int var1) {
      this.mYearViewPager.setVisibility(8);
      this.mWeekBar.setVisibility(0);
      if (var1 == this.mMonthPager.getCurrentItem()) {
         if (this.mDelegate.mCalendarSelectListener != null && this.mDelegate.getSelectMode() != 1) {
            this.mDelegate.mCalendarSelectListener.onCalendarSelect(this.mDelegate.mSelectedCalendar, false);
         }
      } else {
         this.mMonthPager.setCurrentItem(var1, false);
      }

      this.mWeekBar.animate().translationY(0.0F).setInterpolator(new LinearInterpolator()).setDuration(280L).setListener(new AnimatorListenerAdapter(this) {
         final CalendarView this$0;

         {
            this.this$0 = var1;
         }

         public void onAnimationEnd(Animator var1) {
            super.onAnimationEnd(var1);
            this.this$0.mWeekBar.setVisibility(0);
         }
      });
      this.mMonthPager.animate().scaleX(1.0F).scaleY(1.0F).setDuration(180L).setInterpolator(new LinearInterpolator()).setListener(new AnimatorListenerAdapter(this) {
         final CalendarView this$0;

         {
            this.this$0 = var1;
         }

         public void onAnimationEnd(Animator var1) {
            super.onAnimationEnd(var1);
            if (this.this$0.mDelegate.mYearViewChangeListener != null) {
               this.this$0.mDelegate.mYearViewChangeListener.onYearViewChange(true);
            }

            if (this.this$0.mParentLayout != null) {
               this.this$0.mParentLayout.showContentView();
               if (this.this$0.mParentLayout.isExpand()) {
                  this.this$0.mMonthPager.setVisibility(0);
               } else {
                  this.this$0.mWeekPager.setVisibility(0);
                  this.this$0.mParentLayout.shrink();
               }
            } else {
               this.this$0.mMonthPager.setVisibility(0);
            }

            this.this$0.mMonthPager.clearAnimation();
         }
      });
   }

   private void setShowMode(int var1) {
      if (var1 == 0 || var1 == 1 || var1 == 2) {
         if (this.mDelegate.getMonthViewShowMode() != var1) {
            this.mDelegate.setMonthViewShowMode(var1);
            this.mWeekPager.updateShowMode();
            this.mMonthPager.updateShowMode();
            this.mWeekPager.notifyDataSetChanged();
         }
      }
   }

   private void setWeekStart(int var1) {
      if (var1 == 1 || var1 == 2 || var1 == 7) {
         if (var1 != this.mDelegate.getWeekStart()) {
            this.mDelegate.setWeekStart(var1);
            this.mWeekBar.onWeekStartChange(var1);
            this.mWeekBar.onDateSelected(this.mDelegate.mSelectedCalendar, var1, false);
            this.mWeekPager.updateWeekStart();
            this.mMonthPager.updateWeekStart();
            this.mYearViewPager.updateWeekStart();
         }
      }
   }

   private void showSelectLayout(int var1) {
      CalendarLayout var2 = this.mParentLayout;
      if (var2 != null && var2.mContentView != null && !this.mParentLayout.isExpand()) {
         this.mParentLayout.expand();
      }

      this.mWeekPager.setVisibility(8);
      this.mDelegate.isShowYearSelectedLayout = true;
      var2 = this.mParentLayout;
      if (var2 != null) {
         var2.hideContentView();
      }

      this.mWeekBar.animate().translationY((float)(-this.mWeekBar.getHeight())).setInterpolator(new LinearInterpolator()).setDuration(260L).setListener(new AnimatorListenerAdapter(this, var1) {
         final CalendarView this$0;
         final int val$year;

         {
            this.this$0 = var1;
            this.val$year = var2;
         }

         public void onAnimationEnd(Animator var1) {
            super.onAnimationEnd(var1);
            this.this$0.mWeekBar.setVisibility(8);
            this.this$0.mYearViewPager.setVisibility(0);
            this.this$0.mYearViewPager.scrollToYear(this.val$year, false);
            if (this.this$0.mParentLayout != null && this.this$0.mParentLayout.mContentView != null) {
               this.this$0.mParentLayout.expand();
            }

         }
      });
      this.mMonthPager.animate().scaleX(0.0F).scaleY(0.0F).setDuration(260L).setInterpolator(new LinearInterpolator()).setListener(new AnimatorListenerAdapter(this) {
         final CalendarView this$0;

         {
            this.this$0 = var1;
         }

         public void onAnimationEnd(Animator var1) {
            super.onAnimationEnd(var1);
            if (this.this$0.mDelegate.mYearViewChangeListener != null) {
               this.this$0.mDelegate.mYearViewChangeListener.onYearViewChange(false);
            }

         }
      });
   }

   public final void addSchemeDate(Calendar var1) {
      if (var1 != null && var1.isAvailable()) {
         if (this.mDelegate.mSchemeDatesMap == null) {
            this.mDelegate.mSchemeDatesMap = new HashMap();
         }

         this.mDelegate.mSchemeDatesMap.remove(var1.toString());
         this.mDelegate.mSchemeDatesMap.put(var1.toString(), var1);
         this.mDelegate.updateSelectCalendarScheme();
         this.mYearViewPager.update();
         this.mMonthPager.updateScheme();
         this.mWeekPager.updateScheme();
      }

   }

   public final void addSchemeDate(Map<String, Calendar> var1) {
      if (this.mDelegate != null && var1 != null && var1.size() != 0) {
         if (this.mDelegate.mSchemeDatesMap == null) {
            this.mDelegate.mSchemeDatesMap = new HashMap();
         }

         this.mDelegate.addSchemes(var1);
         this.mDelegate.updateSelectCalendarScheme();
         this.mYearViewPager.update();
         this.mMonthPager.updateScheme();
         this.mWeekPager.updateScheme();
      }

   }

   public final void clearMultiSelect() {
      this.mDelegate.mSelectedCalendars.clear();
      this.mMonthPager.clearMultiSelect();
      this.mWeekPager.clearMultiSelect();
   }

   public final void clearSchemeDate() {
      this.mDelegate.mSchemeDatesMap = null;
      this.mDelegate.clearSelectedScheme();
      this.mYearViewPager.update();
      this.mMonthPager.updateScheme();
      this.mWeekPager.updateScheme();
   }

   public final void clearSelectRange() {
      this.mDelegate.clearSelectRange();
      this.mMonthPager.clearSelectRange();
      this.mWeekPager.clearSelectRange();
   }

   public final void clearSingleSelect() {
      this.mDelegate.mSelectedCalendar = new Calendar();
      this.mMonthPager.clearSingleSelect();
      this.mWeekPager.clearSingleSelect();
   }

   public void closeYearSelectLayout() {
      if (this.mYearViewPager.getVisibility() != 8) {
         this.closeSelectLayout((this.mDelegate.mSelectedCalendar.getYear() - this.mDelegate.getMinYear()) * 12 + this.mDelegate.mSelectedCalendar.getMonth() - this.mDelegate.getMinYearMonth());
         this.mDelegate.isShowYearSelectedLayout = false;
      }
   }

   public int getCurDay() {
      return this.mDelegate.getCurrentDay().getDay();
   }

   public int getCurMonth() {
      return this.mDelegate.getCurrentDay().getMonth();
   }

   public int getCurYear() {
      return this.mDelegate.getCurrentDay().getYear();
   }

   public List<Calendar> getCurrentMonthCalendars() {
      return this.mMonthPager.getCurrentMonthCalendars();
   }

   public List<Calendar> getCurrentWeekCalendars() {
      return this.mWeekPager.getCurrentWeekCalendars();
   }

   protected int getLayoutId() {
      return layout.cv_layout_calendar_view;
   }

   public final int getMaxMultiSelectSize() {
      return this.mDelegate.getMaxMultiSelectSize();
   }

   public Calendar getMaxRangeCalendar() {
      return this.mDelegate.getMaxRangeCalendar();
   }

   public final int getMaxSelectRange() {
      return this.mDelegate.getMaxSelectRange();
   }

   public Calendar getMinRangeCalendar() {
      return this.mDelegate.getMinRangeCalendar();
   }

   public final int getMinSelectRange() {
      return this.mDelegate.getMinSelectRange();
   }

   public MonthViewPager getMonthViewPager() {
      return this.mMonthPager;
   }

   public final List<Calendar> getMultiSelectCalendars() {
      ArrayList var1 = new ArrayList();
      if (this.mDelegate.mSelectedCalendars.size() == 0) {
         return var1;
      } else {
         var1.addAll(this.mDelegate.mSelectedCalendars.values());
         Collections.sort(var1);
         return var1;
      }
   }

   public final List<Calendar> getSelectCalendarRange() {
      return this.mDelegate.getSelectCalendarRange();
   }

   public Calendar getSelectedCalendar() {
      return this.mDelegate.mSelectedCalendar;
   }

   public WeekViewPager getWeekViewPager() {
      return this.mWeekPager;
   }

   protected void init(Context var1) {
      LayoutInflater.from(var1).inflate(this.getLayoutId(), this, true);
      FrameLayout var4 = (FrameLayout)this.findViewById(id.frameContent);
      WeekViewPager var2 = (WeekViewPager)this.findViewById(id.vp_week);
      this.mWeekPager = var2;
      var2.setup(this.mDelegate);

      try {
         this.mWeekBar = (WeekBar)this.mDelegate.getWeekBarClass().getConstructor(Context.class).newInstance(this.getContext());
      } catch (Exception var3) {
         var3.printStackTrace();
      }

      var4.addView(this.mWeekBar, 2);
      this.mWeekBar.setup(this.mDelegate);
      this.mWeekBar.onWeekStartChange(this.mDelegate.getWeekStart());
      View var5 = this.findViewById(id.line);
      this.mWeekLine = var5;
      var5.setBackgroundColor(this.mDelegate.getWeekLineBackground());
      FrameLayout.LayoutParams var6 = (FrameLayout.LayoutParams)this.mWeekLine.getLayoutParams();
      var6.setMargins(this.mDelegate.getWeekLineMargin(), this.mDelegate.getWeekBarHeight(), this.mDelegate.getWeekLineMargin(), 0);
      this.mWeekLine.setLayoutParams(var6);
      MonthViewPager var7 = (MonthViewPager)this.findViewById(id.vp_month);
      this.mMonthPager = var7;
      var7.mWeekPager = this.mWeekPager;
      this.mMonthPager.mWeekBar = this.mWeekBar;
      var6 = (FrameLayout.LayoutParams)this.mMonthPager.getLayoutParams();
      var6.setMargins(0, this.mDelegate.getWeekBarHeight(), 0, 0);
      this.mWeekPager.setLayoutParams(var6);
      YearViewPager var8 = (YearViewPager)this.findViewById(id.selectLayout);
      this.mYearViewPager = var8;
      var8.setPadding(this.mDelegate.getYearViewPaddingLeft(), 0, this.mDelegate.getYearViewPaddingRight(), 0);
      this.mYearViewPager.setBackgroundColor(this.mDelegate.getYearViewBackground());
      this.mYearViewPager.addOnPageChangeListener(new ViewPager.OnPageChangeListener(this) {
         final CalendarView this$0;

         {
            this.this$0 = var1;
         }

         public void onPageScrollStateChanged(int var1) {
         }

         public void onPageScrolled(int var1, float var2, int var3) {
         }

         public void onPageSelected(int var1) {
            if (this.this$0.mWeekPager.getVisibility() != 0) {
               if (this.this$0.mDelegate.mYearChangeListener != null) {
                  this.this$0.mDelegate.mYearChangeListener.onYearChange(var1 + this.this$0.mDelegate.getMinYear());
               }

            }
         }
      });
      this.mDelegate.mInnerListener = new OnInnerDateSelectedListener(this) {
         final CalendarView this$0;

         {
            this.this$0 = var1;
         }

         public void onMonthDateSelected(Calendar var1, boolean var2) {
            if (var1.getYear() != this.this$0.mDelegate.getCurrentDay().getYear() || var1.getMonth() != this.this$0.mDelegate.getCurrentDay().getMonth() || this.this$0.mMonthPager.getCurrentItem() == this.this$0.mDelegate.mCurrentMonthViewItem) {
               this.this$0.mDelegate.mIndexCalendar = var1;
               if (this.this$0.mDelegate.getSelectMode() == 0 || var2) {
                  this.this$0.mDelegate.mSelectedCalendar = var1;
               }

               this.this$0.mWeekPager.updateSelected(this.this$0.mDelegate.mIndexCalendar, false);
               this.this$0.mMonthPager.updateSelected();
               if (this.this$0.mWeekBar != null && (this.this$0.mDelegate.getSelectMode() == 0 || var2)) {
                  this.this$0.mWeekBar.onDateSelected(var1, this.this$0.mDelegate.getWeekStart(), var2);
               }

            }
         }

         public void onWeekDateSelected(Calendar var1, boolean var2) {
            this.this$0.mDelegate.mIndexCalendar = var1;
            if (this.this$0.mDelegate.getSelectMode() == 0 || var2 || this.this$0.mDelegate.mIndexCalendar.equals(this.this$0.mDelegate.mSelectedCalendar)) {
               this.this$0.mDelegate.mSelectedCalendar = var1;
            }

            int var6 = var1.getYear();
            int var3 = this.this$0.mDelegate.getMinYear();
            int var4 = this.this$0.mDelegate.mIndexCalendar.getMonth();
            int var5 = this.this$0.mDelegate.getMinYearMonth();
            this.this$0.mWeekPager.updateSingleSelect();
            this.this$0.mMonthPager.setCurrentItem((var6 - var3) * 12 + var4 - var5, false);
            this.this$0.mMonthPager.updateSelected();
            if (this.this$0.mWeekBar != null && (this.this$0.mDelegate.getSelectMode() == 0 || var2 || this.this$0.mDelegate.mIndexCalendar.equals(this.this$0.mDelegate.mSelectedCalendar))) {
               this.this$0.mWeekBar.onDateSelected(var1, this.this$0.mDelegate.getWeekStart(), var2);
            }

         }
      };
      CalendarViewDelegate var9;
      if (this.mDelegate.getSelectMode() == 0) {
         if (this.isInRange(this.mDelegate.getCurrentDay())) {
            var9 = this.mDelegate;
            var9.mSelectedCalendar = var9.createCurrentDate();
         } else {
            var9 = this.mDelegate;
            var9.mSelectedCalendar = var9.getMinRangeCalendar();
         }
      } else {
         this.mDelegate.mSelectedCalendar = new Calendar();
      }

      var9 = this.mDelegate;
      var9.mIndexCalendar = var9.mSelectedCalendar;
      this.mWeekBar.onDateSelected(this.mDelegate.mSelectedCalendar, this.mDelegate.getWeekStart(), false);
      this.mMonthPager.setup(this.mDelegate);
      this.mMonthPager.setCurrentItem(this.mDelegate.mCurrentMonthViewItem);
      this.mYearViewPager.setOnMonthSelectedListener(new YearRecyclerView.OnMonthSelectedListener(this) {
         final CalendarView this$0;

         {
            this.this$0 = var1;
         }

         public void onMonthSelected(int var1, int var2) {
            int var4 = this.this$0.mDelegate.getMinYear();
            int var3 = this.this$0.mDelegate.getMinYearMonth();
            this.this$0.closeSelectLayout((var1 - var4) * 12 + var2 - var3);
            this.this$0.mDelegate.isShowYearSelectedLayout = false;
         }
      });
      this.mYearViewPager.setup(this.mDelegate);
      this.mWeekPager.updateSelected(this.mDelegate.createCurrentDate(), false);
   }

   protected final boolean isInRange(Calendar var1) {
      CalendarViewDelegate var3 = this.mDelegate;
      boolean var2;
      if (var3 != null && CalendarUtil.isCalendarInRange(var1, var3)) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   public boolean isSingleSelectMode() {
      int var1 = this.mDelegate.getSelectMode();
      boolean var2 = true;
      if (var1 != 1) {
         var2 = false;
      }

      return var2;
   }

   public boolean isYearSelectLayoutVisible() {
      boolean var1;
      if (this.mYearViewPager.getVisibility() == 0) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   protected void onAttachedToWindow() {
      super.onAttachedToWindow();
      if (this.getParent() != null && this.getParent() instanceof CalendarLayout) {
         CalendarLayout var1 = (CalendarLayout)this.getParent();
         this.mParentLayout = var1;
         this.mMonthPager.mParentLayout = var1;
         this.mWeekPager.mParentLayout = this.mParentLayout;
         this.mParentLayout.mWeekBar = this.mWeekBar;
         this.mParentLayout.setup(this.mDelegate);
         this.mParentLayout.initStatus();
      }

   }

   protected final boolean onCalendarIntercept(Calendar var1) {
      boolean var2;
      if (this.mDelegate.mCalendarInterceptListener != null && this.mDelegate.mCalendarInterceptListener.onCalendarIntercept(var1)) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   protected void onMeasure(int var1, int var2) {
      int var3 = MeasureSpec.getSize(var2);
      CalendarViewDelegate var4 = this.mDelegate;
      if (var4 != null && var4.isFullScreenCalendar()) {
         this.setCalendarItemHeight((var3 - this.mDelegate.getWeekBarHeight()) / 6);
         super.onMeasure(var1, var2);
      } else {
         super.onMeasure(var1, var2);
      }
   }

   protected void onRestoreInstanceState(Parcelable var1) {
      Bundle var3 = (Bundle)var1;
      Parcelable var2 = var3.getParcelable("super");
      this.mDelegate.mSelectedCalendar = (Calendar)var3.getSerializable("selected_calendar");
      this.mDelegate.mIndexCalendar = (Calendar)var3.getSerializable("index_calendar");
      if (this.mDelegate.mCalendarSelectListener != null) {
         this.mDelegate.mCalendarSelectListener.onCalendarSelect(this.mDelegate.mSelectedCalendar, false);
      }

      if (this.mDelegate.mIndexCalendar != null) {
         this.scrollToCalendar(this.mDelegate.mIndexCalendar.getYear(), this.mDelegate.mIndexCalendar.getMonth(), this.mDelegate.mIndexCalendar.getDay());
      }

      this.update();
      super.onRestoreInstanceState(var2);
   }

   protected Parcelable onSaveInstanceState() {
      if (this.mDelegate == null) {
         return super.onSaveInstanceState();
      } else {
         Bundle var1 = new Bundle();
         var1.putParcelable("super", super.onSaveInstanceState());
         var1.putSerializable("selected_calendar", this.mDelegate.mSelectedCalendar);
         var1.putSerializable("index_calendar", this.mDelegate.mIndexCalendar);
         return var1;
      }
   }

   public final void putMultiSelect(Calendar... var1) {
      if (var1 != null && var1.length != 0) {
         int var3 = var1.length;

         for(int var2 = 0; var2 < var3; ++var2) {
            Calendar var4 = var1[var2];
            if (var4 != null && !this.mDelegate.mSelectedCalendars.containsKey(var4.toString())) {
               this.mDelegate.mSelectedCalendars.put(var4.toString(), var4);
            }
         }

         this.update();
      }

   }

   public final void removeMultiSelect(Calendar... var1) {
      if (var1 != null && var1.length != 0) {
         int var3 = var1.length;

         for(int var2 = 0; var2 < var3; ++var2) {
            Calendar var4 = var1[var2];
            if (var4 != null && this.mDelegate.mSelectedCalendars.containsKey(var4.toString())) {
               this.mDelegate.mSelectedCalendars.remove(var4.toString());
            }
         }

         this.update();
      }

   }

   public final void removeSchemeDate(Calendar var1) {
      if (var1 != null) {
         if (this.mDelegate.mSchemeDatesMap != null && this.mDelegate.mSchemeDatesMap.size() != 0) {
            this.mDelegate.mSchemeDatesMap.remove(var1.toString());
            if (this.mDelegate.mSelectedCalendar.equals(var1)) {
               this.mDelegate.clearSelectedScheme();
            }

            this.mYearViewPager.update();
            this.mMonthPager.updateScheme();
            this.mWeekPager.updateScheme();
         }

      }
   }

   public void scrollToCalendar(int var1, int var2, int var3) {
      this.scrollToCalendar(var1, var2, var3, false, true);
   }

   public void scrollToCalendar(int var1, int var2, int var3, boolean var4) {
      this.scrollToCalendar(var1, var2, var3, var4, true);
   }

   public void scrollToCalendar(int var1, int var2, int var3, boolean var4, boolean var5) {
      Calendar var6 = new Calendar();
      var6.setYear(var1);
      var6.setMonth(var2);
      var6.setDay(var3);
      if (var6.isAvailable()) {
         if (this.isInRange(var6)) {
            if (this.mDelegate.mCalendarInterceptListener != null && this.mDelegate.mCalendarInterceptListener.onCalendarIntercept(var6)) {
               this.mDelegate.mCalendarInterceptListener.onCalendarInterceptClick(var6, false);
            } else {
               if (this.mWeekPager.getVisibility() == 0) {
                  this.mWeekPager.scrollToCalendar(var1, var2, var3, var4, var5);
               } else {
                  this.mMonthPager.scrollToCalendar(var1, var2, var3, var4, var5);
               }

            }
         }
      }
   }

   public void scrollToCurrent() {
      this.scrollToCurrent(false);
   }

   public void scrollToCurrent(boolean var1) {
      if (this.isInRange(this.mDelegate.getCurrentDay())) {
         Calendar var2 = this.mDelegate.createCurrentDate();
         if (this.mDelegate.mCalendarInterceptListener != null && this.mDelegate.mCalendarInterceptListener.onCalendarIntercept(var2)) {
            this.mDelegate.mCalendarInterceptListener.onCalendarInterceptClick(var2, false);
         } else {
            CalendarViewDelegate var3 = this.mDelegate;
            var3.mSelectedCalendar = var3.createCurrentDate();
            var3 = this.mDelegate;
            var3.mIndexCalendar = var3.mSelectedCalendar;
            this.mDelegate.updateSelectCalendarScheme();
            this.mWeekBar.onDateSelected(this.mDelegate.mSelectedCalendar, this.mDelegate.getWeekStart(), false);
            if (this.mMonthPager.getVisibility() == 0) {
               this.mMonthPager.scrollToCurrent(var1);
               this.mWeekPager.updateSelected(this.mDelegate.mIndexCalendar, false);
            } else {
               this.mWeekPager.scrollToCurrent(var1);
            }

            this.mYearViewPager.scrollToYear(this.mDelegate.getCurrentDay().getYear(), var1);
         }
      }
   }

   public void scrollToNext() {
      this.scrollToNext(false);
   }

   public void scrollToNext(boolean var1) {
      if (this.isYearSelectLayoutVisible()) {
         YearViewPager var2 = this.mYearViewPager;
         var2.setCurrentItem(var2.getCurrentItem() + 1, var1);
      } else if (this.mWeekPager.getVisibility() == 0) {
         WeekViewPager var3 = this.mWeekPager;
         var3.setCurrentItem(var3.getCurrentItem() + 1, var1);
      } else {
         MonthViewPager var4 = this.mMonthPager;
         var4.setCurrentItem(var4.getCurrentItem() + 1, var1);
      }

   }

   public void scrollToPre() {
      this.scrollToPre(false);
   }

   public void scrollToPre(boolean var1) {
      if (this.isYearSelectLayoutVisible()) {
         YearViewPager var2 = this.mYearViewPager;
         var2.setCurrentItem(var2.getCurrentItem() - 1, var1);
      } else if (this.mWeekPager.getVisibility() == 0) {
         WeekViewPager var3 = this.mWeekPager;
         var3.setCurrentItem(var3.getCurrentItem() - 1, var1);
      } else {
         MonthViewPager var4 = this.mMonthPager;
         var4.setCurrentItem(var4.getCurrentItem() - 1, var1);
      }

   }

   public void scrollToSelectCalendar() {
      if (this.mDelegate.mSelectedCalendar.isAvailable()) {
         this.scrollToCalendar(this.mDelegate.mSelectedCalendar.getYear(), this.mDelegate.mSelectedCalendar.getMonth(), this.mDelegate.mSelectedCalendar.getDay(), false, true);
      }
   }

   public void scrollToYear(int var1) {
      this.scrollToYear(var1, false);
   }

   public void scrollToYear(int var1, boolean var2) {
      if (this.mYearViewPager.getVisibility() == 0) {
         this.mYearViewPager.scrollToYear(var1, var2);
      }
   }

   public void setAllMode() {
      this.setShowMode(0);
   }

   public void setBackground(int var1, int var2, int var3) {
      this.mWeekBar.setBackgroundColor(var2);
      this.mYearViewPager.setBackgroundColor(var1);
   }

   public final void setCalendarItemHeight(int var1) {
      if (this.mDelegate.getCalendarItemHeight() != var1) {
         this.mDelegate.setCalendarItemHeight(var1);
         this.mMonthPager.updateItemHeight();
         this.mWeekPager.updateItemHeight();
         CalendarLayout var2 = this.mParentLayout;
         if (var2 != null) {
            var2.updateCalendarItemHeight();
         }
      }
   }

   public void setCalendarPadding(int var1) {
      CalendarViewDelegate var2 = this.mDelegate;
      if (var2 != null) {
         var2.setCalendarPadding(var1);
         this.update();
      }
   }

   public void setCalendarPaddingLeft(int var1) {
      CalendarViewDelegate var2 = this.mDelegate;
      if (var2 != null) {
         var2.setCalendarPaddingLeft(var1);
         this.update();
      }
   }

   public void setCalendarPaddingRight(int var1) {
      CalendarViewDelegate var2 = this.mDelegate;
      if (var2 != null) {
         var2.setCalendarPaddingRight(var1);
         this.update();
      }
   }

   public final void setDefaultMonthViewSelectDay() {
      this.mDelegate.setDefaultCalendarSelectDay(0);
   }

   public void setFixMode() {
      this.setShowMode(2);
   }

   public final void setLastMonthViewSelectDay() {
      this.mDelegate.setDefaultCalendarSelectDay(1);
   }

   public final void setLastMonthViewSelectDayIgnoreCurrent() {
      this.mDelegate.setDefaultCalendarSelectDay(2);
   }

   public final void setMaxMultiSelectSize(int var1) {
      this.mDelegate.setMaxMultiSelectSize(var1);
   }

   public final void setMonthView(Class<?> var1) {
      if (var1 != null) {
         if (!this.mDelegate.getMonthViewClass().equals(var1)) {
            this.mDelegate.setMonthViewClass(var1);
            this.mMonthPager.updateMonthViewClass();
         }
      }
   }

   public final void setMonthViewScrollable(boolean var1) {
      this.mDelegate.setMonthViewScrollable(var1);
   }

   public final void setOnCalendarInterceptListener(OnCalendarInterceptListener var1) {
      if (var1 == null) {
         this.mDelegate.mCalendarInterceptListener = null;
      }

      if (var1 != null && this.mDelegate.getSelectMode() != 0) {
         this.mDelegate.mCalendarInterceptListener = var1;
         if (!var1.onCalendarIntercept(this.mDelegate.mSelectedCalendar)) {
            return;
         }

         this.mDelegate.mSelectedCalendar = new Calendar();
      }

   }

   public void setOnCalendarLongClickListener(OnCalendarLongClickListener var1) {
      this.mDelegate.mCalendarLongClickListener = var1;
   }

   public void setOnCalendarLongClickListener(OnCalendarLongClickListener var1, boolean var2) {
      this.mDelegate.mCalendarLongClickListener = var1;
      this.mDelegate.setPreventLongPressedSelected(var2);
   }

   public final void setOnCalendarMultiSelectListener(OnCalendarMultiSelectListener var1) {
      this.mDelegate.mCalendarMultiSelectListener = var1;
   }

   public final void setOnCalendarRangeSelectListener(OnCalendarRangeSelectListener var1) {
      this.mDelegate.mCalendarRangeSelectListener = var1;
   }

   public void setOnCalendarSelectListener(OnCalendarSelectListener var1) {
      this.mDelegate.mCalendarSelectListener = var1;
      if (this.mDelegate.mCalendarSelectListener != null) {
         if (this.mDelegate.getSelectMode() == 0) {
            if (this.isInRange(this.mDelegate.mSelectedCalendar)) {
               this.mDelegate.updateSelectCalendarScheme();
            }
         }
      }
   }

   public final void setOnClickCalendarPaddingListener(OnClickCalendarPaddingListener var1) {
      if (var1 == null) {
         this.mDelegate.mClickCalendarPaddingListener = null;
      }

      if (var1 != null) {
         this.mDelegate.mClickCalendarPaddingListener = var1;
      }
   }

   public void setOnMonthChangeListener(OnMonthChangeListener var1) {
      this.mDelegate.mMonthChangeListener = var1;
   }

   public void setOnViewChangeListener(OnViewChangeListener var1) {
      this.mDelegate.mViewChangeListener = var1;
   }

   public void setOnWeekChangeListener(OnWeekChangeListener var1) {
      this.mDelegate.mWeekChangeListener = var1;
   }

   public void setOnYearChangeListener(OnYearChangeListener var1) {
      this.mDelegate.mYearChangeListener = var1;
   }

   public void setOnYearViewChangeListener(OnYearViewChangeListener var1) {
      this.mDelegate.mYearViewChangeListener = var1;
   }

   public void setOnlyCurrentMode() {
      this.setShowMode(1);
   }

   public void setRange(int var1, int var2, int var3, int var4, int var5, int var6) {
      if (CalendarUtil.compareTo(var1, var2, var3, var4, var5, var6) <= 0) {
         this.mDelegate.setRange(var1, var2, var3, var4, var5, var6);
         this.mWeekPager.notifyDataSetChanged();
         this.mYearViewPager.notifyDataSetChanged();
         this.mMonthPager.notifyDataSetChanged();
         if (!this.isInRange(this.mDelegate.mSelectedCalendar)) {
            CalendarViewDelegate var7 = this.mDelegate;
            var7.mSelectedCalendar = var7.getMinRangeCalendar();
            this.mDelegate.updateSelectCalendarScheme();
            var7 = this.mDelegate;
            var7.mIndexCalendar = var7.mSelectedCalendar;
         }

         this.mWeekPager.updateRange();
         this.mMonthPager.updateRange();
         this.mYearViewPager.updateRange();
      }
   }

   public void setSchemeColor(int var1, int var2, int var3) {
      CalendarViewDelegate var4 = this.mDelegate;
      if (var4 != null && this.mMonthPager != null && this.mWeekPager != null) {
         var4.setSchemeColor(var1, var2, var3);
         this.mMonthPager.updateStyle();
         this.mWeekPager.updateStyle();
      }

   }

   public final void setSchemeDate(Map<String, Calendar> var1) {
      this.mDelegate.mSchemeDatesMap = var1;
      this.mDelegate.updateSelectCalendarScheme();
      this.mYearViewPager.update();
      this.mMonthPager.updateScheme();
      this.mWeekPager.updateScheme();
   }

   public final void setSelectCalendarRange(int var1, int var2, int var3, int var4, int var5, int var6) {
      if (this.mDelegate.getSelectMode() == 2) {
         Calendar var7 = new Calendar();
         var7.setYear(var1);
         var7.setMonth(var2);
         var7.setDay(var3);
         Calendar var8 = new Calendar();
         var8.setYear(var4);
         var8.setMonth(var5);
         var8.setDay(var6);
         this.setSelectCalendarRange(var7, var8);
      }
   }

   public final void setSelectCalendarRange(Calendar var1, Calendar var2) {
      if (this.mDelegate.getSelectMode() == 2) {
         if (var1 != null && var2 != null) {
            if (this.onCalendarIntercept(var1)) {
               if (this.mDelegate.mCalendarInterceptListener != null) {
                  this.mDelegate.mCalendarInterceptListener.onCalendarInterceptClick(var1, false);
               }

               return;
            }

            if (this.onCalendarIntercept(var2)) {
               if (this.mDelegate.mCalendarInterceptListener != null) {
                  this.mDelegate.mCalendarInterceptListener.onCalendarInterceptClick(var2, false);
               }

               return;
            }

            int var3 = var2.differ(var1);
            if (var3 < 0) {
               return;
            }

            if (this.isInRange(var1) && this.isInRange(var2)) {
               if (this.mDelegate.getMinSelectRange() != -1 && this.mDelegate.getMinSelectRange() > var3 + 1) {
                  if (this.mDelegate.mCalendarRangeSelectListener != null) {
                     this.mDelegate.mCalendarRangeSelectListener.onSelectOutOfRange(var2, true);
                  }

                  return;
               }

               if (this.mDelegate.getMaxSelectRange() != -1 && this.mDelegate.getMaxSelectRange() < var3 + 1) {
                  if (this.mDelegate.mCalendarRangeSelectListener != null) {
                     this.mDelegate.mCalendarRangeSelectListener.onSelectOutOfRange(var2, false);
                  }

                  return;
               }

               if (this.mDelegate.getMinSelectRange() == -1 && var3 == 0) {
                  this.mDelegate.mSelectedStartRangeCalendar = var1;
                  this.mDelegate.mSelectedEndRangeCalendar = null;
                  if (this.mDelegate.mCalendarRangeSelectListener != null) {
                     this.mDelegate.mCalendarRangeSelectListener.onCalendarRangeSelect(var1, false);
                  }

                  this.scrollToCalendar(var1.getYear(), var1.getMonth(), var1.getDay());
                  return;
               }

               this.mDelegate.mSelectedStartRangeCalendar = var1;
               this.mDelegate.mSelectedEndRangeCalendar = var2;
               if (this.mDelegate.mCalendarRangeSelectListener != null) {
                  this.mDelegate.mCalendarRangeSelectListener.onCalendarRangeSelect(var1, false);
                  this.mDelegate.mCalendarRangeSelectListener.onCalendarRangeSelect(var2, true);
               }

               this.scrollToCalendar(var1.getYear(), var1.getMonth(), var1.getDay());
            }
         }

      }
   }

   public final void setSelectDefaultMode() {
      if (this.mDelegate.getSelectMode() != 0) {
         CalendarViewDelegate var1 = this.mDelegate;
         var1.mSelectedCalendar = var1.mIndexCalendar;
         this.mDelegate.setSelectMode(0);
         this.mWeekBar.onDateSelected(this.mDelegate.mSelectedCalendar, this.mDelegate.getWeekStart(), false);
         this.mMonthPager.updateDefaultSelect();
         this.mWeekPager.updateDefaultSelect();
      }
   }

   public final void setSelectEndCalendar(int var1, int var2, int var3) {
      if (this.mDelegate.getSelectMode() == 2) {
         if (this.mDelegate.mSelectedStartRangeCalendar != null) {
            Calendar var4 = new Calendar();
            var4.setYear(var1);
            var4.setMonth(var2);
            var4.setDay(var3);
            this.setSelectEndCalendar(var4);
         }
      }
   }

   public final void setSelectEndCalendar(Calendar var1) {
      if (this.mDelegate.getSelectMode() == 2) {
         if (this.mDelegate.mSelectedStartRangeCalendar != null) {
            this.setSelectCalendarRange(this.mDelegate.mSelectedStartRangeCalendar, var1);
         }
      }
   }

   public void setSelectMultiMode() {
      if (this.mDelegate.getSelectMode() != 3) {
         this.mDelegate.setSelectMode(3);
         this.clearMultiSelect();
      }
   }

   public final void setSelectRange(int var1, int var2) {
      if (var1 <= var2) {
         this.mDelegate.setSelectRange(var1, var2);
      }
   }

   public void setSelectRangeMode() {
      if (this.mDelegate.getSelectMode() != 2) {
         this.mDelegate.setSelectMode(2);
         this.clearSelectRange();
      }
   }

   public void setSelectSingleMode() {
      if (this.mDelegate.getSelectMode() != 1) {
         this.mDelegate.setSelectMode(1);
         this.mWeekPager.updateSelected();
         this.mMonthPager.updateSelected();
      }
   }

   public final void setSelectStartCalendar(int var1, int var2, int var3) {
      if (this.mDelegate.getSelectMode() == 2) {
         Calendar var4 = new Calendar();
         var4.setYear(var1);
         var4.setMonth(var2);
         var4.setDay(var3);
         this.setSelectStartCalendar(var4);
      }
   }

   public final void setSelectStartCalendar(Calendar var1) {
      if (this.mDelegate.getSelectMode() == 2) {
         if (var1 != null) {
            if (!this.isInRange(var1)) {
               if (this.mDelegate.mCalendarRangeSelectListener != null) {
                  this.mDelegate.mCalendarRangeSelectListener.onSelectOutOfRange(var1, true);
               }

            } else if (this.onCalendarIntercept(var1)) {
               if (this.mDelegate.mCalendarInterceptListener != null) {
                  this.mDelegate.mCalendarInterceptListener.onCalendarInterceptClick(var1, false);
               }

            } else {
               this.mDelegate.mSelectedEndRangeCalendar = null;
               this.mDelegate.mSelectedStartRangeCalendar = var1;
               this.scrollToCalendar(var1.getYear(), var1.getMonth(), var1.getDay());
            }
         }
      }
   }

   public void setSelectedColor(int var1, int var2, int var3) {
      CalendarViewDelegate var4 = this.mDelegate;
      if (var4 != null && this.mMonthPager != null && this.mWeekPager != null) {
         var4.setSelectColor(var1, var2, var3);
         this.mMonthPager.updateStyle();
         this.mWeekPager.updateStyle();
      }

   }

   public void setTextColor(int var1, int var2, int var3, int var4, int var5) {
      CalendarViewDelegate var6 = this.mDelegate;
      if (var6 != null && this.mMonthPager != null && this.mWeekPager != null) {
         var6.setTextColor(var1, var2, var3, var4, var5);
         this.mMonthPager.updateStyle();
         this.mWeekPager.updateStyle();
      }

   }

   public void setThemeColor(int var1, int var2) {
      CalendarViewDelegate var3 = this.mDelegate;
      if (var3 != null && this.mMonthPager != null && this.mWeekPager != null) {
         var3.setThemeColor(var1, var2);
         this.mMonthPager.updateStyle();
         this.mWeekPager.updateStyle();
      }

   }

   public void setWeeColor(int var1, int var2) {
      WeekBar var3 = this.mWeekBar;
      if (var3 != null) {
         var3.setBackgroundColor(var1);
         this.mWeekBar.setTextColor(var2);
      }
   }

   public final void setWeekBar(Class<?> var1) {
      if (var1 != null) {
         if (!this.mDelegate.getWeekBarClass().equals(var1)) {
            this.mDelegate.setWeekBarClass(var1);
            FrameLayout var2 = (FrameLayout)this.findViewById(id.frameContent);
            var2.removeView(this.mWeekBar);

            try {
               this.mWeekBar = (WeekBar)var1.getConstructor(Context.class).newInstance(this.getContext());
            } catch (Exception var3) {
               var3.printStackTrace();
            }

            var2.addView(this.mWeekBar, 2);
            this.mWeekBar.setup(this.mDelegate);
            this.mWeekBar.onWeekStartChange(this.mDelegate.getWeekStart());
            this.mMonthPager.mWeekBar = this.mWeekBar;
            this.mWeekBar.onDateSelected(this.mDelegate.mSelectedCalendar, this.mDelegate.getWeekStart(), false);
         }
      }
   }

   public void setWeekStarWithMon() {
      this.setWeekStart(2);
   }

   public void setWeekStarWithSat() {
      this.setWeekStart(7);
   }

   public void setWeekStarWithSun() {
      this.setWeekStart(1);
   }

   public final void setWeekView(Class<?> var1) {
      if (var1 != null) {
         if (!this.mDelegate.getWeekBarClass().equals(var1)) {
            this.mDelegate.setWeekViewClass(var1);
            this.mWeekPager.updateWeekViewClass();
         }
      }
   }

   public final void setWeekViewScrollable(boolean var1) {
      this.mDelegate.setWeekViewScrollable(var1);
   }

   public final void setYearViewScrollable(boolean var1) {
      this.mDelegate.setYearViewScrollable(var1);
   }

   public void setYearViewTextColor(int var1, int var2, int var3) {
      CalendarViewDelegate var4 = this.mDelegate;
      if (var4 != null && this.mYearViewPager != null) {
         var4.setYearViewTextColor(var1, var2, var3);
         this.mYearViewPager.updateStyle();
      }

   }

   public void showYearSelectLayout(int var1) {
      this.showSelectLayout(var1);
   }

   public final void update() {
      this.mWeekBar.onWeekStartChange(this.mDelegate.getWeekStart());
      this.mYearViewPager.update();
      this.mMonthPager.updateScheme();
      this.mWeekPager.updateScheme();
   }

   public final void updateCurrentDate() {
      if (this.mDelegate != null && this.mMonthPager != null && this.mWeekPager != null) {
         int var1 = java.util.Calendar.getInstance().get(5);
         if (this.getCurDay() == var1) {
            return;
         }

         this.mDelegate.updateCurrentDay();
         this.mMonthPager.updateCurrentDate();
         this.mWeekPager.updateCurrentDate();
      }

   }

   public void updateWeekBar() {
      this.mWeekBar.onWeekStartChange(this.mDelegate.getWeekStart());
   }

   public interface OnCalendarInterceptListener {
      boolean onCalendarIntercept(Calendar var1);

      void onCalendarInterceptClick(Calendar var1, boolean var2);
   }

   public interface OnCalendarLongClickListener {
      void onCalendarLongClick(Calendar var1);

      void onCalendarLongClickOutOfRange(Calendar var1);
   }

   public interface OnCalendarMultiSelectListener {
      void onCalendarMultiSelect(Calendar var1, int var2, int var3);

      void onCalendarMultiSelectOutOfRange(Calendar var1);

      void onMultiSelectOutOfSize(Calendar var1, int var2);
   }

   public interface OnCalendarRangeSelectListener {
      void onCalendarRangeSelect(Calendar var1, boolean var2);

      void onCalendarSelectOutOfRange(Calendar var1);

      void onSelectOutOfRange(Calendar var1, boolean var2);
   }

   public interface OnCalendarSelectListener {
      void onCalendarOutOfRange(Calendar var1);

      void onCalendarSelect(Calendar var1, boolean var2);
   }

   public interface OnClickCalendarPaddingListener {
      void onClickCalendarPadding(float var1, float var2, boolean var3, Calendar var4, Object var5);
   }

   interface OnInnerDateSelectedListener {
      void onMonthDateSelected(Calendar var1, boolean var2);

      void onWeekDateSelected(Calendar var1, boolean var2);
   }

   public interface OnMonthChangeListener {
      void onMonthChange(int var1, int var2);
   }

   public interface OnViewChangeListener {
      void onViewChange(boolean var1);
   }

   public interface OnWeekChangeListener {
      void onWeekChange(List<Calendar> var1);
   }

   public interface OnYearChangeListener {
      void onYearChange(int var1);
   }

   public interface OnYearViewChangeListener {
      void onYearViewChange(boolean var1);
   }
}
