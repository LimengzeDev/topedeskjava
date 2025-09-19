package com.haibin.calendarview;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;

public class YearViewPager extends ViewPager {
   static final boolean $assertionsDisabled = false;
   private boolean isUpdateYearView;
   private CalendarViewDelegate mDelegate;
   private YearRecyclerView.OnMonthSelectedListener mListener;
   private int mYearCount;

   public YearViewPager(Context var1) {
      this(var1, (AttributeSet)null);
   }

   public YearViewPager(Context var1, AttributeSet var2) {
      super(var1, var2);
   }

   private static int getHeight(Context var0, View var1) {
      int var2 = ((WindowManager)var0.getSystemService("window")).getDefaultDisplay().getHeight();
      int[] var3 = new int[2];
      var1.getLocationInWindow(var3);
      var1.getLocationOnScreen(var3);
      return var2 - var3[1];
   }

   void notifyDataSetChanged() {
      this.mYearCount = this.mDelegate.getMaxYear() - this.mDelegate.getMinYear() + 1;
      if (this.getAdapter() != null) {
         this.getAdapter().notifyDataSetChanged();
      }

   }

   public boolean onInterceptTouchEvent(MotionEvent var1) {
      boolean var2;
      if (this.mDelegate.isYearViewScrollable() && super.onInterceptTouchEvent(var1)) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   protected void onMeasure(int var1, int var2) {
      super.onMeasure(var1, var2);
   }

   public boolean onTouchEvent(MotionEvent var1) {
      boolean var2;
      if (this.mDelegate.isYearViewScrollable() && super.onTouchEvent(var1)) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   void scrollToYear(int var1, boolean var2) {
      this.setCurrentItem(var1 - this.mDelegate.getMinYear(), var2);
   }

   public void setCurrentItem(int var1) {
      this.setCurrentItem(var1, false);
   }

   public void setCurrentItem(int var1, boolean var2) {
      if (Math.abs(this.getCurrentItem() - var1) > 1) {
         super.setCurrentItem(var1, false);
      } else {
         super.setCurrentItem(var1, false);
      }

   }

   final void setOnMonthSelectedListener(YearRecyclerView.OnMonthSelectedListener var1) {
      this.mListener = var1;
   }

   void setup(CalendarViewDelegate var1) {
      this.mDelegate = var1;
      this.mYearCount = var1.getMaxYear() - this.mDelegate.getMinYear() + 1;
      this.setAdapter(new PagerAdapter(this) {
         final YearViewPager this$0;

         {
            this.this$0 = var1;
         }

         public void destroyItem(ViewGroup var1, int var2, Object var3) {
            var1.removeView((View)var3);
         }

         public int getCount() {
            return this.this$0.mYearCount;
         }

         public int getItemPosition(Object var1) {
            int var2;
            if (this.this$0.isUpdateYearView) {
               var2 = -2;
            } else {
               var2 = super.getItemPosition(var1);
            }

            return var2;
         }

         public Object instantiateItem(ViewGroup var1, int var2) {
            YearRecyclerView var3 = new YearRecyclerView(this.this$0.getContext());
            var1.addView(var3);
            var3.setup(this.this$0.mDelegate);
            var3.setOnMonthSelectedListener(this.this$0.mListener);
            var3.init(var2 + this.this$0.mDelegate.getMinYear());
            return var3;
         }

         public boolean isViewFromObject(View var1, Object var2) {
            boolean var3;
            if (var1 == var2) {
               var3 = true;
            } else {
               var3 = false;
            }

            return var3;
         }
      });
      this.setCurrentItem(this.mDelegate.getCurrentDay().getYear() - this.mDelegate.getMinYear());
   }

   final void update() {
      for(int var1 = 0; var1 < this.getChildCount(); ++var1) {
         ((YearRecyclerView)this.getChildAt(var1)).notifyAdapterDataSetChanged();
      }

   }

   final void updateRange() {
      this.isUpdateYearView = true;
      this.notifyDataSetChanged();
      this.isUpdateYearView = false;
   }

   final void updateStyle() {
      for(int var1 = 0; var1 < this.getChildCount(); ++var1) {
         ((YearRecyclerView)this.getChildAt(var1)).updateStyle();
      }

   }

   final void updateWeekStart() {
      for(int var1 = 0; var1 < this.getChildCount(); ++var1) {
         YearRecyclerView var2 = (YearRecyclerView)this.getChildAt(var1);
         var2.updateWeekStart();
         var2.notifyAdapterDataSetChanged();
      }

   }
}
