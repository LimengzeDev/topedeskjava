package com.haibin.calendarview;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import com.sensorsdata.analytics.android.sdk.SensorsDataAutoTrackHelper;

public abstract class WeekView extends BaseWeekView {
   public WeekView(Context var1) {
      super(var1);
   }

   public void onClick(View var1) {
      if (!this.isClick) {
         SensorsDataAutoTrackHelper.trackViewOnClick(var1);
      } else {
         Calendar var3 = this.getIndex();
         if (var3 == null) {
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
            if (this.mDelegate.mInnerListener != null) {
               this.mDelegate.mInnerListener.onWeekDateSelected(var3, true);
            }

            if (this.mParentLayout != null) {
               int var2 = CalendarUtil.getWeekFromDayInMonth(var3, this.mDelegate.getWeekStart());
               this.mParentLayout.updateSelectWeek(var2);
            }

            if (this.mDelegate.mCalendarSelectListener != null) {
               this.mDelegate.mCalendarSelectListener.onCalendarSelect(var3, true);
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

         for(int var2 = 0; var2 < this.mItems.size(); ++var2) {
            int var4 = this.mItemWidth * var2 + this.mDelegate.getCalendarPaddingLeft();
            this.onLoopStart(var4);
            Calendar var9 = (Calendar)this.mItems.get(var2);
            boolean var5;
            if (var2 == this.mCurrentItem) {
               var5 = true;
            } else {
               var5 = false;
            }

            boolean var7 = var9.hasScheme();
            if (var7) {
               boolean var6;
               if (var5) {
                  var6 = this.onDrawSelected(var1, var9, var4, true);
               } else {
                  var6 = false;
               }

               if (var6 || !var5) {
                  Paint var8 = this.mSchemePaint;
                  int var3;
                  if (var9.getSchemeColor() != 0) {
                     var3 = var9.getSchemeColor();
                  } else {
                     var3 = this.mDelegate.getSchemeThemeColor();
                  }

                  var8.setColor(var3);
                  this.onDrawScheme(var1, var9, var4);
               }
            } else if (var5) {
               this.onDrawSelected(var1, var9, var4, false);
            }

            this.onDrawText(var1, var9, var4, var7, var5);
         }

      }
   }

   protected abstract void onDrawScheme(Canvas var1, Calendar var2, int var3);

   protected abstract boolean onDrawSelected(Canvas var1, Calendar var2, int var3, boolean var4);

   protected abstract void onDrawText(Canvas var1, Calendar var2, int var3, boolean var4, boolean var5);

   public boolean onLongClick(View var1) {
      if (this.mDelegate.mCalendarLongClickListener == null) {
         return false;
      } else if (!this.isClick) {
         return false;
      } else {
         Calendar var3 = this.getIndex();
         if (var3 == null) {
            return false;
         } else if (this.onCalendarIntercept(var3)) {
            this.mDelegate.mCalendarInterceptListener.onCalendarInterceptClick(var3, true);
            return true;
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
            this.mDelegate.mIndexCalendar = this.mDelegate.mSelectedCalendar;
            if (this.mDelegate.mInnerListener != null) {
               this.mDelegate.mInnerListener.onWeekDateSelected(var3, true);
            }

            if (this.mParentLayout != null) {
               int var2 = CalendarUtil.getWeekFromDayInMonth(var3, this.mDelegate.getWeekStart());
               this.mParentLayout.updateSelectWeek(var2);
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
