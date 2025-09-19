package com.haibin.calendarview;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Paint.Align;
import android.graphics.Paint.Style;

public final class DefaultMonthView extends MonthView {
   private int mPadding;
   private float mRadio;
   private float mSchemeBaseLine;
   private Paint mSchemeBasicPaint = new Paint();
   private Paint mTextPaint = new Paint();

   public DefaultMonthView(Context var1) {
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

   protected void onDrawScheme(Canvas var1, Calendar var2, int var3, int var4) {
      this.mSchemeBasicPaint.setColor(var2.getSchemeColor());
      int var7 = this.mItemWidth;
      int var8 = this.mPadding;
      float var6 = (float)(var7 + var3 - var8);
      float var5 = this.mRadio;
      var1.drawCircle(var6 - var5 / 2.0F, (float)(var8 + var4) + var5, var5, this.mSchemeBasicPaint);
      var1.drawText(var2.getScheme(), (float)(var3 + this.mItemWidth - this.mPadding) - this.mRadio / 2.0F - this.getTextWidth(var2.getScheme()) / 2.0F, (float)(var4 + this.mPadding) + this.mSchemeBaseLine, this.mTextPaint);
   }

   protected boolean onDrawSelected(Canvas var1, Calendar var2, int var3, int var4, boolean var5) {
      this.mSelectedPaint.setStyle(Style.FILL);
      int var6 = this.mPadding;
      var1.drawRect((float)(var3 + var6), (float)(var6 + var4), (float)(var3 + this.mItemWidth - this.mPadding), (float)(var4 + this.mItemHeight - this.mPadding), this.mSelectedPaint);
      return true;
   }

   protected void onDrawText(Canvas var1, Calendar var2, int var3, int var4, boolean var5, boolean var6) {
      int var11 = var3 + this.mItemWidth / 2;
      var3 = var4 - this.mItemHeight / 6;
      float var7;
      int var12;
      if (var6) {
         var12 = var2.getDay();
         var7 = (float)var11;
         var1.drawText(String.valueOf(var12), var7, this.mTextBaseLine + (float)var3, this.mSelectTextPaint);
         var1.drawText(var2.getLunar(), var7, this.mTextBaseLine + (float)var4 + (float)(this.mItemHeight / 10), this.mSelectedLunarTextPaint);
      } else {
         float var8;
         float var9;
         float var10;
         Paint var13;
         Paint var14;
         String var15;
         if (var5) {
            var12 = var2.getDay();
            var7 = (float)var11;
            var9 = this.mTextBaseLine;
            var8 = (float)var3;
            if (var2.isCurrentDay()) {
               var13 = this.mCurDayTextPaint;
            } else if (var2.isCurrentMonth()) {
               var13 = this.mSchemeTextPaint;
            } else {
               var13 = this.mOtherMonthTextPaint;
            }

            var1.drawText(String.valueOf(var12), var7, var9 + var8, var13);
            var15 = var2.getLunar();
            var9 = this.mTextBaseLine;
            var10 = (float)var4;
            var8 = (float)(this.mItemHeight / 10);
            if (var2.isCurrentDay()) {
               var14 = this.mCurDayLunarTextPaint;
            } else {
               var14 = this.mSchemeLunarTextPaint;
            }

            var1.drawText(var15, var7, var9 + var10 + var8, var14);
         } else {
            var12 = var2.getDay();
            var7 = (float)var11;
            var8 = this.mTextBaseLine;
            var9 = (float)var3;
            if (var2.isCurrentDay()) {
               var13 = this.mCurDayTextPaint;
            } else if (var2.isCurrentMonth()) {
               var13 = this.mCurMonthTextPaint;
            } else {
               var13 = this.mOtherMonthTextPaint;
            }

            var1.drawText(String.valueOf(var12), var7, var8 + var9, var13);
            var15 = var2.getLunar();
            var9 = this.mTextBaseLine;
            var8 = (float)var4;
            var10 = (float)(this.mItemHeight / 10);
            if (var2.isCurrentDay()) {
               var14 = this.mCurDayLunarTextPaint;
            } else if (var2.isCurrentMonth()) {
               var14 = this.mCurMonthLunarTextPaint;
            } else {
               var14 = this.mOtherMonthLunarTextPaint;
            }

            var1.drawText(var15, var7, var9 + var8 + var10, var14);
         }
      }

   }
}
