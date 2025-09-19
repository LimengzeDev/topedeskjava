package com.haibin.calendarview;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import com.sensorsdata.analytics.android.sdk.SensorsDataAutoTrackHelper;

public abstract class RangeWeekView extends BaseWeekView {
   public RangeWeekView(Context var1) {
      super(var1);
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
            boolean var4 = this.onCalendarIntercept(var5);
            boolean var3 = true;
            if (var4) {
               this.mDelegate.mCalendarInterceptListener.onCalendarInterceptClick(var5, true);
               SensorsDataAutoTrackHelper.trackViewOnClick(var1);
            } else if (!this.isInRange(var5)) {
               if (this.mDelegate.mCalendarRangeSelectListener != null) {
                  this.mDelegate.mCalendarRangeSelectListener.onCalendarSelectOutOfRange(var5);
               }

               SensorsDataAutoTrackHelper.trackViewOnClick(var1);
            } else {
               int var2;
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
               if (this.mDelegate.mInnerListener != null) {
                  this.mDelegate.mInnerListener.onWeekDateSelected(var5, true);
               }

               if (this.mParentLayout != null) {
                  var2 = CalendarUtil.getWeekFromDayInMonth(var5, this.mDelegate.getWeekStart());
                  this.mParentLayout.updateSelectWeek(var2);
               }

               if (this.mDelegate.mCalendarRangeSelectListener != null) {
                  CalendarView.OnCalendarRangeSelectListener var6 = this.mDelegate.mCalendarRangeSelectListener;
                  if (this.mDelegate.mSelectedEndRangeCalendar == null) {
                     var3 = false;
                  }

                  var6.onCalendarRangeSelect(var5, var3);
               }

               this.invalidate();
               SensorsDataAutoTrackHelper.trackViewOnClick(var1);
            }
         }
      }
   }

   protected void onDraw(Canvas var1) {
      if (this.mItems.size() != 0) {
         this.mItemWidth = (this.getWidth() - this.mDelegate.getCalendarPaddingLeft() - this.mDelegate.getCalendarPaddingRight()) / 7;
         this.onPreviewHook();

         for(int var2 = 0; var2 < 7; ++var2) {
            int var4 = this.mItemWidth * var2 + this.mDelegate.getCalendarPaddingLeft();
            this.onLoopStart(var4);
            Calendar var10 = (Calendar)this.mItems.get(var2);
            boolean var7 = this.isCalendarSelected(var10);
            boolean var5 = this.isSelectPreCalendar(var10, var2);
            boolean var8 = this.isSelectNextCalendar(var10, var2);
            boolean var6 = var10.hasScheme();
            if (var6) {
               if (var7) {
                  var5 = this.onDrawSelected(var1, var10, var4, true, var5, var8);
               } else {
                  var5 = false;
               }

               if (var5 || !var7) {
                  Paint var9 = this.mSchemePaint;
                  int var3;
                  if (var10.getSchemeColor() != 0) {
                     var3 = var10.getSchemeColor();
                  } else {
                     var3 = this.mDelegate.getSchemeThemeColor();
                  }

                  var9.setColor(var3);
                  this.onDrawScheme(var1, var10, var4, var7);
               }
            } else if (var7) {
               this.onDrawSelected(var1, var10, var4, false, var5, var8);
            }

            this.onDrawText(var1, var10, var4, var6, var7);
         }

      }
   }

   protected abstract void onDrawScheme(Canvas var1, Calendar var2, int var3, boolean var4);

   protected abstract boolean onDrawSelected(Canvas var1, Calendar var2, int var3, boolean var4, boolean var5, boolean var6);

   protected abstract void onDrawText(Canvas var1, Calendar var2, int var3, boolean var4, boolean var5);

   public boolean onLongClick(View var1) {
      return false;
   }
}
