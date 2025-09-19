package com.haibin.calendarview;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import com.sensorsdata.analytics.android.sdk.SensorsDataAutoTrackHelper;

public abstract class MultiMonthView extends BaseMonthView {
   public MultiMonthView(Context var1) {
      super(var1);
   }

   private void draw(Canvas var1, Calendar var2, int var3, int var4, int var5) {
      var5 = var5 * this.mItemWidth + this.mDelegate.getCalendarPaddingLeft();
      var4 *= this.mItemHeight;
      this.onLoopStart(var5, var4);
      boolean var7 = this.isCalendarSelected(var2);
      boolean var8 = var2.hasScheme();
      boolean var9 = this.isSelectPreCalendar(var2, var3);
      boolean var10 = this.isSelectNextCalendar(var2, var3);
      if (var8) {
         boolean var6 = false;
         if (var7) {
            var6 = this.onDrawSelected(var1, var2, var5, var4, true, var9, var10);
         }

         if (var6 || !var7) {
            Paint var11 = this.mSchemePaint;
            if (var2.getSchemeColor() != 0) {
               var3 = var2.getSchemeColor();
            } else {
               var3 = this.mDelegate.getSchemeThemeColor();
            }

            var11.setColor(var3);
            this.onDrawScheme(var1, var2, var5, var4, true);
         }
      } else if (var7) {
         this.onDrawSelected(var1, var2, var5, var4, false, var9, var10);
      }

      this.onDrawText(var1, var2, var5, var4, var8, var7);
   }

   protected boolean isCalendarSelected(Calendar var1) {
      boolean var2;
      if (!this.onCalendarIntercept(var1) && this.mDelegate.mSelectedCalendars.containsKey(var1.toString())) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   protected final boolean isSelectNextCalendar(Calendar var1, int var2) {
      if (var2 == this.mItems.size() - 1) {
         var1 = CalendarUtil.getNextCalendar(var1);
         this.mDelegate.updateCalendarScheme(var1);
      } else {
         var1 = (Calendar)this.mItems.get(var2 + 1);
      }

      return this.isCalendarSelected(var1);
   }

   protected final boolean isSelectPreCalendar(Calendar var1, int var2) {
      if (var2 == 0) {
         var1 = CalendarUtil.getPreCalendar(var1);
         this.mDelegate.updateCalendarScheme(var1);
      } else {
         var1 = (Calendar)this.mItems.get(var2 - 1);
      }

      return this.isCalendarSelected(var1);
   }

   public void onClick(View var1) {
      if (!this.isClick) {
         SensorsDataAutoTrackHelper.trackViewOnClick(var1);
      } else {
         Calendar var4 = this.getIndex();
         if (var4 == null) {
            SensorsDataAutoTrackHelper.trackViewOnClick(var1);
         } else if (this.mDelegate.getMonthViewShowMode() == 1 && !var4.isCurrentMonth()) {
            SensorsDataAutoTrackHelper.trackViewOnClick(var1);
         } else if (this.onCalendarIntercept(var4)) {
            this.mDelegate.mCalendarInterceptListener.onCalendarInterceptClick(var4, true);
            SensorsDataAutoTrackHelper.trackViewOnClick(var1);
         } else if (!this.isInRange(var4)) {
            if (this.mDelegate.mCalendarMultiSelectListener != null) {
               this.mDelegate.mCalendarMultiSelectListener.onCalendarMultiSelectOutOfRange(var4);
            }

            SensorsDataAutoTrackHelper.trackViewOnClick(var1);
         } else {
            String var3 = var4.toString();
            if (this.mDelegate.mSelectedCalendars.containsKey(var3)) {
               this.mDelegate.mSelectedCalendars.remove(var3);
            } else {
               if (this.mDelegate.mSelectedCalendars.size() >= this.mDelegate.getMaxMultiSelectSize()) {
                  if (this.mDelegate.mCalendarMultiSelectListener != null) {
                     this.mDelegate.mCalendarMultiSelectListener.onMultiSelectOutOfSize(var4, this.mDelegate.getMaxMultiSelectSize());
                  }

                  SensorsDataAutoTrackHelper.trackViewOnClick(var1);
                  return;
               }

               this.mDelegate.mSelectedCalendars.put(var3, var4);
            }

            this.mCurrentItem = this.mItems.indexOf(var4);
            if (!var4.isCurrentMonth() && this.mMonthViewPager != null) {
               int var2 = this.mMonthViewPager.getCurrentItem();
               if (this.mCurrentItem < 7) {
                  --var2;
               } else {
                  ++var2;
               }

               this.mMonthViewPager.setCurrentItem(var2);
            }

            if (this.mDelegate.mInnerListener != null) {
               this.mDelegate.mInnerListener.onMonthDateSelected(var4, true);
            }

            if (this.mParentLayout != null) {
               if (var4.isCurrentMonth()) {
                  this.mParentLayout.updateSelectPosition(this.mItems.indexOf(var4));
               } else {
                  this.mParentLayout.updateSelectWeek(CalendarUtil.getWeekFromDayInMonth(var4, this.mDelegate.getWeekStart()));
               }
            }

            if (this.mDelegate.mCalendarMultiSelectListener != null) {
               this.mDelegate.mCalendarMultiSelectListener.onCalendarMultiSelect(var4, this.mDelegate.mSelectedCalendars.size(), this.mDelegate.getMaxMultiSelectSize());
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

                  this.draw(var1, var6, var2, var3, var4);
               }

               ++var2;
            }
         }

      }
   }

   protected abstract void onDrawScheme(Canvas var1, Calendar var2, int var3, int var4, boolean var5);

   protected abstract boolean onDrawSelected(Canvas var1, Calendar var2, int var3, int var4, boolean var5, boolean var6, boolean var7);

   protected abstract void onDrawText(Canvas var1, Calendar var2, int var3, int var4, boolean var5, boolean var6);

   public boolean onLongClick(View var1) {
      return false;
   }
}
