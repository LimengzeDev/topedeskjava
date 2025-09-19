package com.tpln.clauncher.view.calendar;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Paint.Style;
import com.haibin.calendarview.Calendar;
import com.haibin.calendarview.RangeMonthView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004J0\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u0010H\u0014J@\u0010\u0011\u001a\u00020\u00102\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u0010H\u0014J8\u0010\u0015\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u0010H\u0014J\b\u0010\u0016\u001a\u00020\bH\u0014R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0017"},
   d2 = {"Lcom/tpln/clauncher/view/calendar/CustomRangeMonthView;", "Lcom/haibin/calendarview/RangeMonthView;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "mRadius", "", "onDrawScheme", "", "canvas", "Landroid/graphics/Canvas;", "calendar", "Lcom/haibin/calendarview/Calendar;", "x", "y", "isSelected", "", "onDrawSelected", "hasScheme", "isSelectedPre", "isSelectedNext", "onDrawText", "onPreviewHook", "app_tclRelease"},
   k = 1,
   mv = {1, 7, 1},
   xi = 48
)
public final class CustomRangeMonthView extends RangeMonthView {
   private int mRadius;

   public CustomRangeMonthView(Context var1) {
      super(var1);
   }

   protected void onDrawScheme(Canvas var1, Calendar var2, int var3, int var4, boolean var5) {
      Intrinsics.checkNotNullParameter(var1, "canvas");
      Intrinsics.checkNotNullParameter(var2, "calendar");
   }

   protected boolean onDrawSelected(Canvas var1, Calendar var2, int var3, int var4, boolean var5, boolean var6, boolean var7) {
      Intrinsics.checkNotNullParameter(var1, "canvas");
      Intrinsics.checkNotNullParameter(var2, "calendar");
      int var9 = super.mItemWidth / 2 + var3;
      var4 += super.mItemHeight / 2;
      if (var6) {
         if (var7) {
            var1.drawRect((float)var3, (float)(var4 - this.mRadius), (float)(var3 + super.mItemWidth), (float)(var4 + this.mRadius), super.mSelectedPaint);
         } else {
            float var8 = (float)var3;
            var3 = this.mRadius;
            var1.drawRect(var8, (float)(var4 - var3), (float)var9, (float)(var3 + var4), super.mSelectedPaint);
            super.mSelectedPaint.setColor(this.getContext().getResources().getColor(2131099850));
            var3 = this.mRadius;
            var1.drawRoundRect((float)(var9 - var3), (float)(var4 - var3), (float)(var9 + var3), (float)(var4 + var3), (float)super.mItemWidth * 0.1F, (float)super.mItemWidth * 0.1F, super.mSelectedPaint);
            super.mSelectedPaint.setColor(this.getContext().getResources().getColor(2131099830));
         }
      } else {
         if (var7) {
            var1.drawRect((float)var9, (float)(var4 - this.mRadius), (float)(var3 + super.mItemWidth), (float)(this.mRadius + var4), super.mSelectedPaint);
         }

         super.mSelectedPaint.setColor(this.getContext().getResources().getColor(2131099748));
         var3 = this.mRadius;
         var1.drawRoundRect((float)(var9 - var3), (float)(var4 - var3), (float)(var9 + var3), (float)(var4 + var3), (float)super.mItemWidth * 0.1F, (float)super.mItemWidth * 0.1F, super.mSelectedPaint);
         super.mSelectedPaint.setColor(this.getContext().getResources().getColor(2131099830));
      }

      return false;
   }

   protected void onDrawText(Canvas var1, Calendar var2, int var3, int var4, boolean var5, boolean var6) {
      Intrinsics.checkNotNullParameter(var1, "canvas");
      Intrinsics.checkNotNullParameter(var2, "calendar");
      float var7 = super.mTextBaseLine + (float)var4;
      int var9 = var3 + super.mItemWidth / 2;
      int var10 = var4 + super.mItemHeight / 2;
      boolean var11 = this.isInRange(var2);
      boolean var15 = this.onCalendarIntercept(var2) ^ true;
      if (var6) {
         String var13;
         if (var2.isCurrentDay()) {
            var13 = this.getContext().getResources().getString(2131820820);
         } else {
            var13 = String.valueOf(var2.getDay());
         }

         var1.drawText(var13, (float)var9, var7, super.mSelectTextPaint);
      } else {
         float var8;
         String var12;
         Paint var14;
         if (var5) {
            var1.drawRect((float)var3, (float)(var10 - this.mRadius), (float)(var3 + super.mItemWidth), (float)(var10 + this.mRadius), super.mSelectedPaint);
            if (var2.isCurrentDay()) {
               var12 = this.getContext().getResources().getString(2131820820);
            } else {
               var12 = String.valueOf(var2.getDay());
            }

            var8 = (float)var9;
            if (var2.isCurrentDay()) {
               var14 = super.mCurDayTextPaint;
            } else if (var2.isCurrentMonth() && var11 && var15) {
               var14 = super.mCurMonthTextPaint;
            } else {
               var14 = super.mOtherMonthTextPaint;
            }

            var1.drawText(var12, var8, var7, var14);
         } else {
            if (var2.isCurrentDay()) {
               var12 = this.getContext().getResources().getString(2131820820);
            } else {
               var12 = String.valueOf(var2.getDay());
            }

            var8 = (float)var9;
            if (var2.isCurrentDay()) {
               var14 = super.mCurDayTextPaint;
            } else if (var2.isCurrentMonth() && var11 && var15) {
               var14 = super.mCurMonthTextPaint;
            } else {
               var14 = super.mOtherMonthTextPaint;
            }

            var1.drawText(var12, var8, var7, var14);
         }
      }

   }

   protected void onPreviewHook() {
      this.mRadius = Math.min(super.mItemWidth, super.mItemHeight) / 5 * 2;
      super.mSchemePaint.setStyle(Style.STROKE);
      super.mSelectedPaint.setColor(this.getContext().getResources().getColor(2131099830));
   }
}
