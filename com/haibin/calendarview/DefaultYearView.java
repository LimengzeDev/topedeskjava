package com.haibin.calendarview;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import com.tpln.view.R.array;

public class DefaultYearView extends YearView {
   private int mTextPadding;

   public DefaultYearView(Context var1) {
      super(var1);
      this.mTextPadding = CalendarUtil.dipToPx(var1, 3.0F);
   }

   protected void onDrawMonth(Canvas var1, int var2, int var3, int var4, int var5, int var6, int var7) {
      var1.drawText(this.getContext().getResources().getStringArray(array.month_string_array)[var3 - 1], (float)(var4 + this.mItemWidth / 2 - this.mTextPadding), (float)var5 + this.mMonthTextBaseLine, this.mMonthTextPaint);
   }

   protected void onDrawScheme(Canvas var1, Calendar var2, int var3, int var4) {
   }

   protected boolean onDrawSelected(Canvas var1, Calendar var2, int var3, int var4, boolean var5) {
      return false;
   }

   protected void onDrawText(Canvas var1, Calendar var2, int var3, int var4, boolean var5, boolean var6) {
      float var7 = this.mTextBaseLine + (float)var4;
      var3 += this.mItemWidth / 2;
      float var8;
      Paint var9;
      if (var6) {
         var4 = var2.getDay();
         var8 = (float)var3;
         if (var5) {
            var9 = this.mSchemeTextPaint;
         } else {
            var9 = this.mSelectTextPaint;
         }

         var1.drawText(String.valueOf(var4), var8, var7, var9);
      } else if (var5) {
         var4 = var2.getDay();
         var8 = (float)var3;
         if (var2.isCurrentDay()) {
            var9 = this.mCurDayTextPaint;
         } else if (var2.isCurrentMonth()) {
            var9 = this.mSchemeTextPaint;
         } else {
            var9 = this.mOtherMonthTextPaint;
         }

         var1.drawText(String.valueOf(var4), var8, var7, var9);
      } else {
         var4 = var2.getDay();
         var8 = (float)var3;
         if (var2.isCurrentDay()) {
            var9 = this.mCurDayTextPaint;
         } else if (var2.isCurrentMonth()) {
            var9 = this.mCurMonthTextPaint;
         } else {
            var9 = this.mOtherMonthTextPaint;
         }

         var1.drawText(String.valueOf(var4), var8, var7, var9);
      }

   }

   protected void onDrawWeek(Canvas var1, int var2, int var3, int var4, int var5, int var6) {
      var1.drawText(this.getContext().getResources().getStringArray(array.year_view_week_string_array)[var2], (float)(var3 + var5 / 2), (float)var4 + this.mWeekTextBaseLine, this.mWeekTextPaint);
   }
}
