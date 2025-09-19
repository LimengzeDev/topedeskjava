package com.haibin.calendarview;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Paint.Align;
import android.graphics.Paint.Style;

public final class DefaultWeekView extends WeekView {
   private int mPadding;
   private float mRadio;
   private float mSchemeBaseLine;
   private Paint mSchemeBasicPaint = new Paint();
   private Paint mTextPaint = new Paint();

   public DefaultWeekView(Context var1) {
      super(var1);
      this.mTextPaint.setTextSize((float)CalendarUtil.dipToPx(var1, 8.0F));
      this.mTextPaint.setColor(-1);
      this.mTextPaint.setAntiAlias(true);
      this.mTextPaint.setFakeBoldText(true);
      this.mSchemeBasicPaint.setAntiAlias(true);
      this.mSchemeBasicPaint.setStyle(Style.FILL);
      this.mSchemeBasicPaint.setTextAlign(Align.CENTER);
      this.mSchemeBasicPaint.setColor(-1223853);
      this.mSchemeBasicPaint.setFakeBoldText(true);
      this.mRadio = (float)CalendarUtil.dipToPx(this.getContext(), 7.0F);
      this.mPadding = CalendarUtil.dipToPx(this.getContext(), 4.0F);
      Paint.FontMetrics var2 = this.mSchemeBasicPaint.getFontMetrics();
      this.mSchemeBaseLine = this.mRadio - var2.descent + (var2.bottom - var2.top) / 2.0F + (float)CalendarUtil.dipToPx(this.getContext(), 1.0F);
   }

   private float getTextWidth(String var1) {
      return this.mTextPaint.measureText(var1);
   }

   protected void onDrawScheme(Canvas var1, Calendar var2, int var3) {
      this.mSchemeBasicPaint.setColor(var2.getSchemeColor());
      int var6 = this.mItemWidth;
      int var7 = this.mPadding;
      float var5 = (float)(var6 + var3 - var7);
      float var4 = this.mRadio;
      var1.drawCircle(var5 - var4 / 2.0F, (float)var7 + var4, var4, this.mSchemeBasicPaint);
      var1.drawText(var2.getScheme(), (float)(var3 + this.mItemWidth - this.mPadding) - this.mRadio / 2.0F - this.getTextWidth(var2.getScheme()) / 2.0F, (float)this.mPadding + this.mSchemeBaseLine, this.mTextPaint);
   }

   protected boolean onDrawSelected(Canvas var1, Calendar var2, int var3, boolean var4) {
      this.mSelectedPaint.setStyle(Style.FILL);
      int var5 = this.mPadding;
      var1.drawRect((float)(var3 + var5), (float)var5, (float)(var3 + this.mItemWidth - this.mPadding), (float)(this.mItemHeight - this.mPadding), this.mSelectedPaint);
      return true;
   }

   protected void onDrawText(Canvas var1, Calendar var2, int var3, boolean var4, boolean var5) {
      var3 += this.mItemWidth / 2;
      int var9 = -this.mItemHeight / 6;
      float var6;
      int var10;
      if (var5) {
         var10 = var2.getDay();
         var6 = (float)var3;
         var1.drawText(String.valueOf(var10), var6, this.mTextBaseLine + (float)var9, this.mSelectTextPaint);
         var1.drawText(var2.getLunar(), var6, this.mTextBaseLine + (float)(this.mItemHeight / 10), this.mSelectedLunarTextPaint);
      } else {
         float var7;
         float var8;
         Paint var11;
         Paint var12;
         String var13;
         if (var4) {
            var10 = var2.getDay();
            var6 = (float)var3;
            var8 = this.mTextBaseLine;
            var7 = (float)var9;
            if (var2.isCurrentDay()) {
               var11 = this.mCurDayTextPaint;
            } else if (var2.isCurrentMonth()) {
               var11 = this.mSchemeTextPaint;
            } else {
               var11 = this.mOtherMonthTextPaint;
            }

            var1.drawText(String.valueOf(var10), var6, var8 + var7, var11);
            var13 = var2.getLunar();
            var8 = this.mTextBaseLine;
            var7 = (float)(this.mItemHeight / 10);
            if (var2.isCurrentDay()) {
               var12 = this.mCurDayLunarTextPaint;
            } else {
               var12 = this.mSchemeLunarTextPaint;
            }

            var1.drawText(var13, var6, var8 + var7, var12);
         } else {
            var10 = var2.getDay();
            var6 = (float)var3;
            var7 = this.mTextBaseLine;
            var8 = (float)var9;
            if (var2.isCurrentDay()) {
               var11 = this.mCurDayTextPaint;
            } else if (var2.isCurrentMonth()) {
               var11 = this.mCurMonthTextPaint;
            } else {
               var11 = this.mOtherMonthTextPaint;
            }

            var1.drawText(String.valueOf(var10), var6, var7 + var8, var11);
            var13 = var2.getLunar();
            var7 = this.mTextBaseLine;
            var8 = (float)(this.mItemHeight / 10);
            if (var2.isCurrentDay()) {
               var12 = this.mCurDayLunarTextPaint;
            } else if (var2.isCurrentMonth()) {
               var12 = this.mCurMonthLunarTextPaint;
            } else {
               var12 = this.mOtherMonthLunarTextPaint;
            }

            var1.drawText(var13, var6, var7 + var8, var12);
         }
      }

   }
}
