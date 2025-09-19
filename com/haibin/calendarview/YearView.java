package com.haibin.calendarview;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Paint.Align;
import android.graphics.Paint.Style;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import java.util.Iterator;
import java.util.List;

public abstract class YearView extends View {
   protected Paint mCurDayLunarTextPaint;
   protected Paint mCurDayTextPaint;
   protected Paint mCurMonthLunarTextPaint;
   protected Paint mCurMonthTextPaint;
   CalendarViewDelegate mDelegate;
   protected int mItemHeight;
   protected int mItemWidth;
   List<Calendar> mItems;
   protected int mLineCount;
   protected int mMonth;
   protected float mMonthTextBaseLine;
   protected Paint mMonthTextPaint;
   protected int mNextDiff;
   protected Paint mOtherMonthLunarTextPaint;
   protected Paint mOtherMonthTextPaint;
   protected Paint mSchemeLunarTextPaint;
   protected Paint mSchemePaint;
   protected Paint mSchemeTextPaint;
   protected Paint mSelectTextPaint;
   protected Paint mSelectedLunarTextPaint;
   protected Paint mSelectedPaint;
   protected float mTextBaseLine;
   protected int mWeekStart;
   protected float mWeekTextBaseLine;
   protected Paint mWeekTextPaint;
   protected int mYear;

   public YearView(Context var1) {
      this(var1, (AttributeSet)null);
   }

   public YearView(Context var1, AttributeSet var2) {
      super(var1, var2);
      this.mCurMonthTextPaint = new Paint();
      this.mOtherMonthTextPaint = new Paint();
      this.mCurMonthLunarTextPaint = new Paint();
      this.mSelectedLunarTextPaint = new Paint();
      this.mOtherMonthLunarTextPaint = new Paint();
      this.mSchemeLunarTextPaint = new Paint();
      this.mSchemePaint = new Paint();
      this.mSelectedPaint = new Paint();
      this.mSchemeTextPaint = new Paint();
      this.mSelectTextPaint = new Paint();
      this.mCurDayTextPaint = new Paint();
      this.mCurDayLunarTextPaint = new Paint();
      this.mMonthTextPaint = new Paint();
      this.mWeekTextPaint = new Paint();
      this.initPaint();
   }

   private void addSchemesFromMap() {
      if (this.mDelegate.mSchemeDatesMap != null && this.mDelegate.mSchemeDatesMap.size() != 0) {
         Iterator var2 = this.mItems.iterator();

         while(var2.hasNext()) {
            Calendar var4 = (Calendar)var2.next();
            if (this.mDelegate.mSchemeDatesMap.containsKey(var4.toString())) {
               Calendar var3 = (Calendar)this.mDelegate.mSchemeDatesMap.get(var4.toString());
               if (var3 != null) {
                  String var1;
                  if (TextUtils.isEmpty(var3.getScheme())) {
                     var1 = this.mDelegate.getSchemeText();
                  } else {
                     var1 = var3.getScheme();
                  }

                  var4.setScheme(var1);
                  var4.setSchemeColor(var3.getSchemeColor());
                  var4.setSchemes(var3.getSchemes());
               }
            } else {
               var4.setScheme("");
               var4.setSchemeColor(0);
               var4.setSchemes((List)null);
            }
         }
      }

   }

   private void draw(Canvas var1, Calendar var2, int var3, int var4, int var5) {
      var4 = var4 * this.mItemWidth + this.mDelegate.getYearViewMonthPaddingLeft();
      var5 = var3 * this.mItemHeight + this.getMonthViewTop();
      boolean var7 = var2.equals(this.mDelegate.mSelectedCalendar);
      boolean var8 = var2.hasScheme();
      if (var8) {
         boolean var6 = false;
         if (var7) {
            var6 = this.onDrawSelected(var1, var2, var4, var5, true);
         }

         if (var6 || !var7) {
            Paint var9 = this.mSchemePaint;
            if (var2.getSchemeColor() != 0) {
               var3 = var2.getSchemeColor();
            } else {
               var3 = this.mDelegate.getSchemeThemeColor();
            }

            var9.setColor(var3);
            this.onDrawScheme(var1, var2, var4, var5);
         }
      } else if (var7) {
         this.onDrawSelected(var1, var2, var4, var5, false);
      }

      this.onDrawText(var1, var2, var4, var5, var8, var7);
   }

   private int getMonthViewTop() {
      return this.mDelegate.getYearViewMonthPaddingTop() + this.mDelegate.getYearViewMonthHeight() + this.mDelegate.getYearViewMonthPaddingBottom() + this.mDelegate.getYearViewWeekHeight();
   }

   private void initPaint() {
      this.mCurMonthTextPaint.setAntiAlias(true);
      this.mCurMonthTextPaint.setTextAlign(Align.CENTER);
      this.mCurMonthTextPaint.setColor(-15658735);
      this.mCurMonthTextPaint.setFakeBoldText(true);
      this.mOtherMonthTextPaint.setAntiAlias(true);
      this.mOtherMonthTextPaint.setTextAlign(Align.CENTER);
      this.mOtherMonthTextPaint.setColor(-1973791);
      this.mOtherMonthTextPaint.setFakeBoldText(true);
      this.mCurMonthLunarTextPaint.setAntiAlias(true);
      this.mCurMonthLunarTextPaint.setTextAlign(Align.CENTER);
      this.mSelectedLunarTextPaint.setAntiAlias(true);
      this.mSelectedLunarTextPaint.setTextAlign(Align.CENTER);
      this.mOtherMonthLunarTextPaint.setAntiAlias(true);
      this.mOtherMonthLunarTextPaint.setTextAlign(Align.CENTER);
      this.mMonthTextPaint.setAntiAlias(true);
      this.mMonthTextPaint.setFakeBoldText(true);
      this.mWeekTextPaint.setAntiAlias(true);
      this.mWeekTextPaint.setFakeBoldText(true);
      this.mWeekTextPaint.setTextAlign(Align.CENTER);
      this.mSchemeLunarTextPaint.setAntiAlias(true);
      this.mSchemeLunarTextPaint.setTextAlign(Align.CENTER);
      this.mSchemeTextPaint.setAntiAlias(true);
      this.mSchemeTextPaint.setStyle(Style.FILL);
      this.mSchemeTextPaint.setTextAlign(Align.CENTER);
      this.mSchemeTextPaint.setColor(-1223853);
      this.mSchemeTextPaint.setFakeBoldText(true);
      this.mSelectTextPaint.setAntiAlias(true);
      this.mSelectTextPaint.setStyle(Style.FILL);
      this.mSelectTextPaint.setTextAlign(Align.CENTER);
      this.mSelectTextPaint.setColor(-1223853);
      this.mSelectTextPaint.setFakeBoldText(true);
      this.mSchemePaint.setAntiAlias(true);
      this.mSchemePaint.setStyle(Style.FILL);
      this.mSchemePaint.setStrokeWidth(2.0F);
      this.mSchemePaint.setColor(-1052689);
      this.mCurDayTextPaint.setAntiAlias(true);
      this.mCurDayTextPaint.setTextAlign(Align.CENTER);
      this.mCurDayTextPaint.setColor(-65536);
      this.mCurDayTextPaint.setFakeBoldText(true);
      this.mCurDayLunarTextPaint.setAntiAlias(true);
      this.mCurDayLunarTextPaint.setTextAlign(Align.CENTER);
      this.mCurDayLunarTextPaint.setColor(-65536);
      this.mCurDayLunarTextPaint.setFakeBoldText(true);
      this.mSelectedPaint.setAntiAlias(true);
      this.mSelectedPaint.setStyle(Style.FILL);
      this.mSelectedPaint.setStrokeWidth(2.0F);
   }

   private void onDrawMonth(Canvas var1) {
      this.onDrawMonth(var1, this.mYear, this.mMonth, this.mDelegate.getYearViewMonthPaddingLeft(), this.mDelegate.getYearViewMonthPaddingTop(), this.getWidth() - this.mDelegate.getYearViewMonthPaddingRight() * 2, this.mDelegate.getYearViewMonthHeight() + this.mDelegate.getYearViewMonthPaddingTop());
   }

   private void onDrawMonthView(Canvas var1) {
      int var2 = 0;

      for(int var3 = 0; var3 < this.mLineCount; ++var3) {
         for(int var4 = 0; var4 < 7; ++var4) {
            Calendar var5 = (Calendar)this.mItems.get(var2);
            if (var2 > this.mItems.size() - this.mNextDiff) {
               return;
            }

            if (var5.isCurrentMonth()) {
               this.draw(var1, var5, var3, var4, var2);
            }

            ++var2;
         }
      }

   }

   private void onDrawWeek(Canvas var1) {
      if (this.mDelegate.getYearViewWeekHeight() > 0) {
         int var3 = this.mDelegate.getWeekStart();
         int var2 = var3;
         if (var3 > 0) {
            var2 = var3 - 1;
         }

         int var5 = (this.getWidth() - this.mDelegate.getYearViewMonthPaddingLeft() - this.mDelegate.getYearViewMonthPaddingRight()) / 7;

         for(var3 = 0; var3 < 7; ++var3) {
            this.onDrawWeek(var1, var2, this.mDelegate.getYearViewMonthPaddingLeft() + var3 * var5, this.mDelegate.getYearViewMonthHeight() + this.mDelegate.getYearViewMonthPaddingTop() + this.mDelegate.getYearViewMonthPaddingBottom(), var5, this.mDelegate.getYearViewWeekHeight());
            int var4 = var2 + 1;
            var2 = var4;
            if (var4 >= 7) {
               var2 = 0;
            }
         }

      }
   }

   final void init(int var1, int var2) {
      this.mYear = var1;
      this.mMonth = var2;
      this.mNextDiff = CalendarUtil.getMonthEndDiff(var1, var2, this.mDelegate.getWeekStart());
      CalendarUtil.getMonthViewStartDiff(this.mYear, this.mMonth, this.mDelegate.getWeekStart());
      this.mItems = CalendarUtil.initCalendarForMonthView(this.mYear, this.mMonth, this.mDelegate.getCurrentDay(), this.mDelegate.getWeekStart());
      this.mLineCount = 6;
      this.addSchemesFromMap();
   }

   final void measureSize(int var1, int var2) {
      Rect var4 = new Rect();
      this.mCurMonthTextPaint.getTextBounds("1", 0, 1, var4);
      int var3 = var4.height() * 12 + this.getMonthViewTop();
      if (var2 < var3) {
         var2 = var3;
      }

      this.getLayoutParams().width = var1;
      this.getLayoutParams().height = var2;
      this.mItemHeight = (var2 - this.getMonthViewTop()) / 6;
      Paint.FontMetrics var5 = this.mCurMonthTextPaint.getFontMetrics();
      this.mTextBaseLine = (float)(this.mItemHeight / 2) - var5.descent + (var5.bottom - var5.top) / 2.0F;
      var5 = this.mMonthTextPaint.getFontMetrics();
      this.mMonthTextBaseLine = (float)(this.mDelegate.getYearViewMonthHeight() / 2) - var5.descent + (var5.bottom - var5.top) / 2.0F;
      var5 = this.mWeekTextPaint.getFontMetrics();
      this.mWeekTextBaseLine = (float)(this.mDelegate.getYearViewWeekHeight() / 2) - var5.descent + (var5.bottom - var5.top) / 2.0F;
      this.invalidate();
   }

   protected void onDraw(Canvas var1) {
      this.mItemWidth = (this.getWidth() - this.mDelegate.getYearViewMonthPaddingLeft() - this.mDelegate.getYearViewMonthPaddingRight()) / 7;
      this.onPreviewHook();
      this.onDrawMonth(var1);
      this.onDrawWeek(var1);
      this.onDrawMonthView(var1);
   }

   protected abstract void onDrawMonth(Canvas var1, int var2, int var3, int var4, int var5, int var6, int var7);

   protected abstract void onDrawScheme(Canvas var1, Calendar var2, int var3, int var4);

   protected abstract boolean onDrawSelected(Canvas var1, Calendar var2, int var3, int var4, boolean var5);

   protected abstract void onDrawText(Canvas var1, Calendar var2, int var3, int var4, boolean var5, boolean var6);

   protected abstract void onDrawWeek(Canvas var1, int var2, int var3, int var4, int var5, int var6);

   protected void onPreviewHook() {
   }

   final void setup(CalendarViewDelegate var1) {
      this.mDelegate = var1;
      this.updateStyle();
   }

   final void updateStyle() {
      CalendarViewDelegate var1 = this.mDelegate;
      if (var1 != null) {
         this.mCurMonthTextPaint.setTextSize((float)var1.getYearViewDayTextSize());
         this.mSchemeTextPaint.setTextSize((float)this.mDelegate.getYearViewDayTextSize());
         this.mOtherMonthTextPaint.setTextSize((float)this.mDelegate.getYearViewDayTextSize());
         this.mCurDayTextPaint.setTextSize((float)this.mDelegate.getYearViewDayTextSize());
         this.mSelectTextPaint.setTextSize((float)this.mDelegate.getYearViewDayTextSize());
         this.mSchemeTextPaint.setColor(this.mDelegate.getYearViewSchemeTextColor());
         this.mCurMonthTextPaint.setColor(this.mDelegate.getYearViewDayTextColor());
         this.mOtherMonthTextPaint.setColor(this.mDelegate.getYearViewDayTextColor());
         this.mCurDayTextPaint.setColor(this.mDelegate.getYearViewCurDayTextColor());
         this.mSelectTextPaint.setColor(this.mDelegate.getYearViewSelectTextColor());
         this.mMonthTextPaint.setTextSize((float)this.mDelegate.getYearViewMonthTextSize());
         this.mMonthTextPaint.setColor(this.mDelegate.getYearViewMonthTextColor());
         this.mWeekTextPaint.setColor(this.mDelegate.getYearViewWeekTextColor());
         this.mWeekTextPaint.setTextSize((float)this.mDelegate.getYearViewWeekTextSize());
      }
   }
}
