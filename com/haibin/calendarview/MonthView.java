package com.haibin.calendarview;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import com.sensorsdata.analytics.android.sdk.SensorsDataAutoTrackHelper;

public abstract class MonthView extends BaseMonthView {
   public MonthView(Context var1) {
      super(var1);
   }

   private void draw(Canvas var1, Calendar var2, int var3, int var4, int var5) {
      var4 = var4 * this.mItemWidth + this.mDelegate.getCalendarPaddingLeft();
      int var6 = var3 * this.mItemHeight;
      this.onLoopStart(var4, var6);
      var3 = this.mCurrentItem;
      boolean var8 = false;
      boolean var7;
      if (var5 == var3) {
         var7 = true;
      } else {
         var7 = false;
      }

      boolean var9 = var2.hasScheme();
      if (var9) {
         if (var7) {
            var8 = this.onDrawSelected(var1, var2, var4, var6, true);
         }

         if (var8 || !var7) {
            Paint var10 = this.mSchemePaint;
            if (var2.getSchemeColor() != 0) {
               var3 = var2.getSchemeColor();
            } else {
               var3 = this.mDelegate.getSchemeThemeColor();
            }

            var10.setColor(var3);
            this.onDrawScheme(var1, var2, var4, var6);
         }
      } else if (var7) {
         this.onDrawSelected(var1, var2, var4, var6, false);
      }

      this.onDrawText(var1, var2, var4, var6, var9, var7);
   }

   public void onClick(View var1) {
      if (!this.isClick) {
         SensorsDataAutoTrackHelper.trackViewOnClick(var1);
      } else {
         Calendar var3 = this.getIndex();
         if (var3 == null) {
            SensorsDataAutoTrackHelper.trackViewOnClick(var1);
         } else if (this.mDelegate.getMonthViewShowMode() == 1 && !var3.isCurrentMonth()) {
            SensorsDataAutoTrackHelper.trackViewOnClick(var1);
         } else if (this.onCalendarIntercept(var3)) {
            this.mDelegate.mCalendarInterceptListener.onCalendarInterceptClick(var3, true);
            SensorsDataAutoTrackHelper.trackViewOnClick(var1);
         } else if (!this.isInRange(var3)) {
            if (this.mDelegate.mCalendarSelectListener != null) {
               this.mDelegate.mCalendarSelectListener.onCalendarOutOfRange(var3);
            }

            SensorsDataAutoTrackHelper.trackViewOnClick(var1);
         } else {
            this.mCurrentItem = this.mItems.indexOf(var3);
            if (!var3.isCurrentMonth() && this.mMonthViewPager != null) {
               int var2 = this.mMonthViewPager.getCurrentItem();
               if (this.mCurrentItem < 7) {
                  --var2;
               } else {
                  ++var2;
               }

               this.mMonthViewPager.setCurrentItem(var2);
            }

            if (this.mDelegate.mInnerListener != null) {
               this.mDelegate.mInnerListener.onMonthDateSelected(var3, true);
            }

            if (this.mParentLayout != null) {
               if (var3.isCurrentMonth()) {
                  this.mParentLayout.updateSelectPosition(this.mItems.indexOf(var3));
               } else {
                  this.mParentLayout.updateSelectWeek(CalendarUtil.getWeekFromDayInMonth(var3, this.mDelegate.getWeekStart()));
               }
            }

            if (this.mDelegate.mCalendarSelectListener != null) {
               this.mDelegate.mCalendarSelectListener.onCalendarSelect(var3, true);
            }

            SensorsDataAutoTrackHelper.trackViewOnClick(var1);
         }
      }
   }

   protected void onDraw(Canvas var1) {
      if (this.mLineCount != 0) {
         this.mItemWidth = (this.getWidth() - this.mDelegate.getCalendarPaddingLeft() - this.mDelegate.getCalendarPaddingRight()) / 7;
         this.onPreviewHook();
         int var5 = this.mLineCount;
         int var2 = 0;

         for(int var3 = 0; var3 < this.mLineCount; ++var3) {
            for(int var4 = 0; var4 < 7; ++var4) {
               label35: {
                  Calendar var6 = (Calendar)this.mItems.get(var2);
                  if (this.mDelegate.getMonthViewShowMode() == 1) {
                     if (var2 > this.mItems.size() - this.mNextDiff) {
                        return;
                     }

                     if (!var6.isCurrentMonth()) {
                        break label35;
                     }
                  } else if (this.mDelegate.getMonthViewShowMode() == 2 && var2 >= var5 * 7) {
                     return;
                  }

                  this.draw(var1, var6, var3, var4, var2);
               }

               ++var2;
            }
         }

      }
   }

   protected abstract void onDrawScheme(Canvas var1, Calendar var2, int var3, int var4);

   protected abstract boolean onDrawSelected(Canvas var1, Calendar var2, int var3, int var4, boolean var5);

   protected abstract void onDrawText(Canvas var1, Calendar var2, int var3, int var4, boolean var5, boolean var6);

   public boolean onLongClick(View var1) {
      if (this.mDelegate.mCalendarLongClickListener == null) {
         return false;
      } else if (!this.isClick) {
         return false;
      } else {
         Calendar var3 = this.getIndex();
         if (var3 == null) {
            return false;
         } else if (this.mDelegate.getMonthViewShowMode() == 1 && !var3.isCurrentMonth()) {
            return false;
         } else if (this.onCalendarIntercept(var3)) {
            this.mDelegate.mCalendarInterceptListener.onCalendarInterceptClick(var3, true);
            return false;
         } else if (!this.isInRange(var3)) {
            if (this.mDelegate.mCalendarLongClickListener != null) {
               this.mDelegate.mCalendarLongClickListener.onCalendarLongClickOutOfRange(var3);
            }

            return true;
         } else if (this.mDelegate.isPreventLongPressedSelected()) {
            if (this.mDelegate.mCalendarLongClickListener != null) {
               this.mDelegate.mCalendarLongClickListener.onCalendarLongClick(var3);
            }

            return true;
         } else {
            this.mCurrentItem = this.mItems.indexOf(var3);
            if (!var3.isCurrentMonth() && this.mMonthViewPager != null) {
               int var2 = this.mMonthViewPager.getCurrentItem();
               if (this.mCurrentItem < 7) {
                  --var2;
               } else {
                  ++var2;
               }

               this.mMonthViewPager.setCurrentItem(var2);
            }

            if (this.mDelegate.mInnerListener != null) {
               this.mDelegate.mInnerListener.onMonthDateSelected(var3, true);
            }

            if (this.mParentLayout != null) {
               if (var3.isCurrentMonth()) {
                  this.mParentLayout.updateSelectPosition(this.mItems.indexOf(var3));
               } else {
                  this.mParentLayout.updateSelectWeek(CalendarUtil.getWeekFromDayInMonth(var3, this.mDelegate.getWeekStart()));
               }
            }

            if (this.mDelegate.mCalendarSelectListener != null) {
               this.mDelegate.mCalendarSelectListener.onCalendarSelect(var3, true);
            }

            if (this.mDelegate.mCalendarLongClickListener != null) {
               this.mDelegate.mCalendarLongClickListener.onCalendarLongClick(var3);
            }

            this.invalidate();
            return true;
         }
      }
   }
}
