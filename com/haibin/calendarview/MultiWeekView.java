package com.haibin.calendarview;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import com.sensorsdata.analytics.android.sdk.SensorsDataAutoTrackHelper;

public abstract class MultiWeekView extends BaseWeekView {
   public MultiWeekView(Context var1) {
      super(var1);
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
            if (this.mDelegate.mInnerListener != null) {
               this.mDelegate.mInnerListener.onWeekDateSelected(var4, true);
            }

            if (this.mParentLayout != null) {
               int var2 = CalendarUtil.getWeekFromDayInMonth(var4, this.mDelegate.getWeekStart());
               this.mParentLayout.updateSelectWeek(var2);
            }

            if (this.mDelegate.mCalendarMultiSelectListener != null) {
               this.mDelegate.mCalendarMultiSelectListener.onCalendarMultiSelect(var4, this.mDelegate.mSelectedCalendars.size(), this.mDelegate.getMaxMultiSelectSize());
            }

            this.invalidate();
            SensorsDataAutoTrackHelper.trackViewOnClick(var1);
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
            boolean var8 = this.isSelectPreCalendar(var10, var2);
            boolean var5 = this.isSelectNextCalendar(var10, var2);
            boolean var6 = var10.hasScheme();
            if (var6) {
               if (var7) {
                  var5 = this.onDrawSelected(var1, var10, var4, true, var8, var5);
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
               this.onDrawSelected(var1, var10, var4, false, var8, var5);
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
