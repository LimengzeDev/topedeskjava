package com.haibin.calendarview;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import com.sensorsdata.analytics.android.sdk.SensorsDataAutoTrackHelper;

public abstract class RangeMonthView extends BaseMonthView {
   public RangeMonthView(Context var1) {
      super(var1);
   }

   private void draw(Canvas var1, Calendar var2, int var3, int var4, int var5) {
      var5 = var5 * this.mItemWidth + this.mDelegate.getCalendarPaddingLeft();
      var4 *= this.mItemHeight;
      this.onLoopStart(var5, var4);
      boolean var7 = this.isCalendarSelected(var2);
      boolean var8 = var2.hasScheme();
      boolean var10 = this.isSelectPreCalendar(var2, var3);
      boolean var9 = this.isSelectNextCalendar(var2, var3);
      if (var8) {
         boolean var6 = false;
         if (var7) {
            var6 = this.onDrawSelected(var1, var2, var5, var4, true, var10, var9);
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
         this.onDrawSelected(var1, var2, var5, var4, false, var10, var9);
      }

      this.onDrawText(var1, var2, var5, var4, var8, var7);
   }

   protected boolean isCalendarSelected(Calendar var1) {
      Calendar var4 = this.mDelegate.mSelectedStartRangeCalendar;
      boolean var3 = false;
      boolean var2 = false;
      if (var4 == null) {
         return false;
      } else if (this.onCalendarIntercept(var1)) {
         return false;
      } else if (this.mDelegate.mSelectedEndRangeCalendar == null) {
         if (var1.compareTo(this.mDelegate.mSelectedStartRangeCalendar) == 0) {
            var2 = true;
         }

         return var2;
      } else {
         var2 = var3;
         if (var1.compareTo(this.mDelegate.mSelectedStartRangeCalendar) >= 0) {
            var2 = var3;
            if (var1.compareTo(this.mDelegate.mSelectedEndRangeCalendar) <= 0) {
               var2 = true;
            }
         }

         return var2;
      }
   }

   protected final boolean isSelectNextCalendar(Calendar var1, int var2) {
      int var3 = this.mItems.size();
      boolean var4 = true;
      if (var2 == var3 - 1) {
         var1 = CalendarUtil.getNextCalendar(var1);
         this.mDelegate.updateCalendarScheme(var1);
      } else {
         var1 = (Calendar)this.mItems.get(var2 + 1);
      }

      if (this.mDelegate.mSelectedStartRangeCalendar == null || !this.isCalendarSelected(var1)) {
         var4 = false;
      }

      return var4;
   }

   protected final boolean isSelectPreCalendar(Calendar var1, int var2) {
      boolean var3 = true;
      if (var2 == 0) {
         var1 = CalendarUtil.getPreCalendar(var1);
         this.mDelegate.updateCalendarScheme(var1);
      } else {
         var1 = (Calendar)this.mItems.get(var2 - 1);
      }

      if (this.mDelegate.mSelectedStartRangeCalendar == null || !this.isCalendarSelected(var1)) {
         var3 = false;
      }

      return var3;
   }

   public void onClick(View var1) {
      if (!this.isClick) {
         SensorsDataAutoTrackHelper.trackViewOnClick(var1);
      } else {
         Calendar var5 = this.getIndex();
         if (var5 == null) {
            SensorsDataAutoTrackHelper.trackViewOnClick(var1);
         } else {
            int var2 = this.mDelegate.getMonthViewShowMode();
            boolean var3 = true;
            if (var2 == 1 && !var5.isCurrentMonth()) {
               SensorsDataAutoTrackHelper.trackViewOnClick(var1);
            } else if (this.onCalendarIntercept(var5)) {
               this.mDelegate.mCalendarInterceptListener.onCalendarInterceptClick(var5, true);
               SensorsDataAutoTrackHelper.trackViewOnClick(var1);
            } else if (!this.isInRange(var5)) {
               if (this.mDelegate.mCalendarRangeSelectListener != null) {
                  this.mDelegate.mCalendarRangeSelectListener.onCalendarSelectOutOfRange(var5);
               }

               SensorsDataAutoTrackHelper.trackViewOnClick(var1);
            } else {
               if (this.mDelegate.mSelectedStartRangeCalendar != null && this.mDelegate.mSelectedEndRangeCalendar == null) {
                  var2 = CalendarUtil.differ(var5, this.mDelegate.mSelectedStartRangeCalendar);
                  if (var2 >= 0 && this.mDelegate.getMinSelectRange() != -1 && this.mDelegate.getMinSelectRange() > var2 + 1) {
                     if (this.mDelegate.mCalendarRangeSelectListener != null) {
                        this.mDelegate.mCalendarRangeSelectListener.onSelectOutOfRange(var5, true);
                     }

                     SensorsDataAutoTrackHelper.trackViewOnClick(var1);
                     return;
                  }

                  if (this.mDelegate.getMaxSelectRange() != -1 && this.mDelegate.getMaxSelectRange() < CalendarUtil.differ(var5, this.mDelegate.mSelectedStartRangeCalendar) + 1) {
                     if (this.mDelegate.mCalendarRangeSelectListener != null) {
                        this.mDelegate.mCalendarRangeSelectListener.onSelectOutOfRange(var5, false);
                     }

                     SensorsDataAutoTrackHelper.trackViewOnClick(var1);
                     return;
                  }
               }

               if (this.mDelegate.mSelectedStartRangeCalendar != null && this.mDelegate.mSelectedEndRangeCalendar == null) {
                  var2 = var5.compareTo(this.mDelegate.mSelectedStartRangeCalendar);
                  if (this.mDelegate.getMinSelectRange() == -1 && var2 <= 0) {
                     this.mDelegate.mSelectedStartRangeCalendar = var5;
                     this.mDelegate.mSelectedEndRangeCalendar = null;
                  } else if (var2 < 0) {
                     this.mDelegate.mSelectedStartRangeCalendar = var5;
                     this.mDelegate.mSelectedEndRangeCalendar = null;
                  } else if (var2 == 0 && this.mDelegate.getMinSelectRange() == 1) {
                     this.mDelegate.mSelectedEndRangeCalendar = var5;
                  } else {
                     this.mDelegate.mSelectedEndRangeCalendar = var5;
                  }
               } else {
                  this.mDelegate.mSelectedStartRangeCalendar = var5;
                  this.mDelegate.mSelectedEndRangeCalendar = null;
               }

               this.mCurrentItem = this.mItems.indexOf(var5);
               if (!var5.isCurrentMonth() && this.mMonthViewPager != null) {
                  var2 = this.mMonthViewPager.getCurrentItem();
                  if (this.mCurrentItem < 7) {
                     --var2;
                  } else {
                     ++var2;
                  }

                  this.mMonthViewPager.setCurrentItem(var2);
               }

               if (this.mDelegate.mInnerListener != null) {
                  this.mDelegate.mInnerListener.onMonthDateSelected(var5, true);
               }

               if (this.mParentLayout != null) {
                  if (var5.isCurrentMonth()) {
                     this.mParentLayout.updateSelectPosition(this.mItems.indexOf(var5));
                  } else {
                     this.mParentLayout.updateSelectWeek(CalendarUtil.getWeekFromDayInMonth(var5, this.mDelegate.getWeekStart()));
                  }
               }

               if (this.mDelegate.mCalendarRangeSelectListener != null) {
                  CalendarView.OnCalendarRangeSelectListener var4 = this.mDelegate.mCalendarRangeSelectListener;
                  if (this.mDelegate.mSelectedEndRangeCalendar == null) {
                     var3 = false;
                  }

                  var4.onCalendarRangeSelect(var5, var3);
               }

               SensorsDataAutoTrackHelper.trackViewOnClick(var1);
            }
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
