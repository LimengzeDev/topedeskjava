package com.haibin.calendarview;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.Paint.Align;
import android.graphics.Paint.Style;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import java.util.Iterator;
import java.util.List;

public abstract class BaseView extends View implements View.OnClickListener, View.OnLongClickListener {
   static final int TEXT_SIZE = 14;
   boolean isClick;
   protected Paint mCurDayLunarTextPaint;
   protected Paint mCurDayTextPaint;
   protected Paint mCurMonthLunarTextPaint;
   protected Paint mCurMonthTextPaint;
   int mCurrentItem;
   CalendarViewDelegate mDelegate;
   protected int mItemHeight;
   protected int mItemWidth;
   protected List<Calendar> mItems;
   protected Paint mOtherMonthLunarTextPaint;
   protected Paint mOtherMonthTextPaint;
   CalendarLayout mParentLayout;
   protected Paint mSchemeLunarTextPaint;
   protected Paint mSchemePaint;
   protected Paint mSchemeTextPaint;
   protected Paint mSelectTextPaint;
   protected Paint mSelectedLunarTextPaint;
   protected Paint mSelectedPaint;
   protected float mTextBaseLine;
   int mWeekStartWidth;
   protected float mX;
   protected float mY;

   public BaseView(Context var1) {
      this(var1, (AttributeSet)null);
   }

   public BaseView(Context var1, AttributeSet var2) {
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
      this.isClick = true;
      this.mCurrentItem = -1;
      this.initPaint(var1);
   }

   private void initPaint(Context var1) {
      this.mCurMonthTextPaint.setAntiAlias(true);
      this.mCurMonthTextPaint.setTextAlign(Align.CENTER);
      this.mCurMonthTextPaint.setColor(-15658735);
      this.mCurMonthTextPaint.setFakeBoldText(true);
      this.mCurMonthTextPaint.setTextSize((float)CalendarUtil.dipToPx(var1, 14.0F));
      this.mOtherMonthTextPaint.setAntiAlias(true);
      this.mOtherMonthTextPaint.setTextAlign(Align.CENTER);
      this.mOtherMonthTextPaint.setColor(-1973791);
      this.mOtherMonthTextPaint.setFakeBoldText(true);
      this.mOtherMonthTextPaint.setTextSize((float)CalendarUtil.dipToPx(var1, 14.0F));
      this.mCurMonthLunarTextPaint.setAntiAlias(true);
      this.mCurMonthLunarTextPaint.setTextAlign(Align.CENTER);
      this.mSelectedLunarTextPaint.setAntiAlias(true);
      this.mSelectedLunarTextPaint.setTextAlign(Align.CENTER);
      this.mOtherMonthLunarTextPaint.setAntiAlias(true);
      this.mOtherMonthLunarTextPaint.setTextAlign(Align.CENTER);
      this.mSchemeLunarTextPaint.setAntiAlias(true);
      this.mSchemeLunarTextPaint.setTextAlign(Align.CENTER);
      this.mSchemeTextPaint.setAntiAlias(true);
      this.mSchemeTextPaint.setStyle(Style.FILL);
      this.mSchemeTextPaint.setTextAlign(Align.CENTER);
      this.mSchemeTextPaint.setColor(-1223853);
      this.mSchemeTextPaint.setFakeBoldText(true);
      this.mSchemeTextPaint.setTextSize((float)CalendarUtil.dipToPx(var1, 14.0F));
      this.mSelectTextPaint.setAntiAlias(true);
      this.mSelectTextPaint.setStyle(Style.FILL);
      this.mSelectTextPaint.setTextAlign(Align.CENTER);
      this.mSelectTextPaint.setColor(-1223853);
      this.mSelectTextPaint.setFakeBoldText(true);
      this.mSelectTextPaint.setTextSize((float)CalendarUtil.dipToPx(var1, 14.0F));
      this.mSchemePaint.setAntiAlias(true);
      this.mSchemePaint.setStyle(Style.FILL);
      this.mSchemePaint.setStrokeWidth(2.0F);
      this.mSchemePaint.setColor(-1052689);
      this.mCurDayTextPaint.setAntiAlias(true);
      this.mCurDayTextPaint.setTextAlign(Align.CENTER);
      this.mCurDayTextPaint.setColor(-65536);
      this.mCurDayTextPaint.setFakeBoldText(true);
      this.mCurDayTextPaint.setTextSize((float)CalendarUtil.dipToPx(var1, 14.0F));
      this.mCurDayLunarTextPaint.setAntiAlias(true);
      this.mCurDayLunarTextPaint.setTextAlign(Align.CENTER);
      this.mCurDayLunarTextPaint.setColor(-65536);
      this.mCurDayLunarTextPaint.setFakeBoldText(true);
      this.mCurDayLunarTextPaint.setTextSize((float)CalendarUtil.dipToPx(var1, 14.0F));
      this.mSelectedPaint.setAntiAlias(true);
      this.mSelectedPaint.setStyle(Style.FILL);
      this.mSelectedPaint.setStrokeWidth(2.0F);
      this.setOnClickListener(this);
      this.setOnLongClickListener(this);
   }

   final void addSchemesFromMap() {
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

   protected int getCalendarPaddingLeft() {
      CalendarViewDelegate var2 = this.mDelegate;
      int var1;
      if (var2 != null) {
         var1 = var2.getCalendarPaddingLeft();
      } else {
         var1 = 0;
      }

      return var1;
   }

   protected int getCalendarPaddingRight() {
      CalendarViewDelegate var2 = this.mDelegate;
      int var1;
      if (var2 != null) {
         var1 = var2.getCalendarPaddingRight();
      } else {
         var1 = 0;
      }

      return var1;
   }

   protected int getWeekStartWith() {
      CalendarViewDelegate var2 = this.mDelegate;
      int var1;
      if (var2 != null) {
         var1 = var2.getWeekStart();
      } else {
         var1 = 1;
      }

      return var1;
   }

   protected void initPaint() {
   }

   protected final boolean isInRange(Calendar var1) {
      CalendarViewDelegate var3 = this.mDelegate;
      boolean var2;
      if (var3 != null && CalendarUtil.isCalendarInRange(var1, var3)) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   protected boolean isSelected(Calendar var1) {
      List var3 = this.mItems;
      boolean var2;
      if (var3 != null && var3.indexOf(var1) == this.mCurrentItem) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   protected final boolean onCalendarIntercept(Calendar var1) {
      boolean var2;
      if (this.mDelegate.mCalendarInterceptListener != null && this.mDelegate.mCalendarInterceptListener.onCalendarIntercept(var1)) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   protected abstract void onDestroy();

   protected void onPreviewHook() {
   }

   public boolean onTouchEvent(MotionEvent var1) {
      int var2 = var1.getPointerCount();
      boolean var3 = false;
      if (var2 > 1) {
         return false;
      } else {
         var2 = var1.getAction();
         if (var2 != 0) {
            if (var2 != 1) {
               if (var2 == 2 && this.isClick) {
                  if (Math.abs(var1.getY() - this.mY) <= 50.0F) {
                     var3 = true;
                  }

                  this.isClick = var3;
               }
            } else {
               this.mX = var1.getX();
               this.mY = var1.getY();
            }
         } else {
            this.mX = var1.getX();
            this.mY = var1.getY();
            this.isClick = true;
         }

         return super.onTouchEvent(var1);
      }
   }

   final void removeSchemes() {
      Iterator var2 = this.mItems.iterator();

      while(var2.hasNext()) {
         Calendar var1 = (Calendar)var2.next();
         var1.setScheme("");
         var1.setSchemeColor(0);
         var1.setSchemes((List)null);
      }

   }

   final void setup(CalendarViewDelegate var1) {
      this.mDelegate = var1;
      this.mWeekStartWidth = var1.getWeekStart();
      this.updateStyle();
      this.updateItemHeight();
      this.initPaint();
   }

   final void update() {
      if (this.mDelegate.mSchemeDatesMap != null && this.mDelegate.mSchemeDatesMap.size() != 0) {
         this.addSchemesFromMap();
         this.invalidate();
      } else {
         this.removeSchemes();
         this.invalidate();
      }
   }

   abstract void updateCurrentDate();

   void updateItemHeight() {
      this.mItemHeight = this.mDelegate.getCalendarItemHeight();
      Paint.FontMetrics var1 = this.mCurMonthTextPaint.getFontMetrics();
      this.mTextBaseLine = (float)(this.mItemHeight / 2) - var1.descent + (var1.bottom - var1.top) / 2.0F;
   }

   final void updateStyle() {
      CalendarViewDelegate var1 = this.mDelegate;
      if (var1 != null) {
         this.mCurDayTextPaint.setColor(var1.getCurDayTextColor());
         this.mCurDayLunarTextPaint.setColor(this.mDelegate.getCurDayLunarTextColor());
         this.mCurMonthTextPaint.setColor(this.mDelegate.getCurrentMonthTextColor());
         this.mOtherMonthTextPaint.setColor(this.mDelegate.getOtherMonthTextColor());
         this.mCurMonthLunarTextPaint.setColor(this.mDelegate.getCurrentMonthLunarTextColor());
         this.mSelectedLunarTextPaint.setColor(this.mDelegate.getSelectedLunarTextColor());
         this.mSelectTextPaint.setColor(this.mDelegate.getSelectedTextColor());
         this.mOtherMonthLunarTextPaint.setColor(this.mDelegate.getOtherMonthLunarTextColor());
         this.mSchemeLunarTextPaint.setColor(this.mDelegate.getSchemeLunarTextColor());
         this.mSchemePaint.setColor(this.mDelegate.getSchemeThemeColor());
         this.mSchemeTextPaint.setColor(this.mDelegate.getSchemeTextColor());
         this.mCurMonthTextPaint.setTextSize((float)this.mDelegate.getDayTextSize());
         this.mOtherMonthTextPaint.setTextSize((float)this.mDelegate.getDayTextSize());
         this.mCurDayTextPaint.setTextSize((float)this.mDelegate.getDayTextSize());
         this.mSchemeTextPaint.setTextSize((float)this.mDelegate.getDayTextSize());
         this.mSelectTextPaint.setTextSize((float)this.mDelegate.getDayTextSize());
         this.mCurMonthLunarTextPaint.setTextSize((float)this.mDelegate.getLunarTextSize());
         this.mSelectedLunarTextPaint.setTextSize((float)this.mDelegate.getLunarTextSize());
         this.mCurDayLunarTextPaint.setTextSize((float)this.mDelegate.getLunarTextSize());
         this.mOtherMonthLunarTextPaint.setTextSize((float)this.mDelegate.getLunarTextSize());
         this.mSchemeLunarTextPaint.setTextSize((float)this.mDelegate.getLunarTextSize());
         this.mSelectedPaint.setStyle(Style.FILL);
         this.mSelectedPaint.setColor(this.mDelegate.getSelectedThemeColor());
      }
   }
}
