package com.tpln.view.widget.magicindicator.buildins.commonnavigator.titles;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.view.View;
import android.view.View.MeasureSpec;
import com.tpln.view.widget.magicindicator.buildins.UIUtil;
import com.tpln.view.widget.magicindicator.buildins.commonnavigator.abs.IMeasurablePagerTitleView;

public class ClipPagerTitleView extends View implements IMeasurablePagerTitleView {
   private int mClipColor;
   private float mClipPercent;
   private boolean mLeftToRight;
   private Paint mPaint;
   private String mText;
   private Rect mTextBounds = new Rect();
   private int mTextColor;

   public ClipPagerTitleView(Context var1) {
      super(var1);
      this.init(var1);
   }

   private void init(Context var1) {
      int var2 = UIUtil.dip2px(var1, 16.0);
      Paint var3 = new Paint(1);
      this.mPaint = var3;
      var3.setTextSize((float)var2);
      var2 = UIUtil.dip2px(var1, 10.0);
      this.setPadding(var2, 0, var2, 0);
   }

   private int measureHeight(int var1) {
      int var2 = MeasureSpec.getMode(var1);
      var1 = MeasureSpec.getSize(var1);
      if (var2 != Integer.MIN_VALUE) {
         if (var2 == 0) {
            var1 = this.mTextBounds.height() + this.getPaddingTop() + this.getPaddingBottom();
         }
      } else {
         var1 = Math.min(this.mTextBounds.height() + this.getPaddingTop() + this.getPaddingBottom(), var1);
      }

      return var1;
   }

   private void measureTextBounds() {
      Paint var2 = this.mPaint;
      String var3 = this.mText;
      int var1;
      if (var3 == null) {
         var1 = 0;
      } else {
         var1 = var3.length();
      }

      var2.getTextBounds(var3, 0, var1, this.mTextBounds);
   }

   private int measureWidth(int var1) {
      int var2 = MeasureSpec.getMode(var1);
      var1 = MeasureSpec.getSize(var1);
      if (var2 != Integer.MIN_VALUE) {
         if (var2 == 0) {
            var1 = this.mTextBounds.width() + this.getPaddingLeft() + this.getPaddingRight();
         }
      } else {
         var1 = Math.min(this.mTextBounds.width() + this.getPaddingLeft() + this.getPaddingRight(), var1);
      }

      return var1;
   }

   public int getClipColor() {
      return this.mClipColor;
   }

   public int getContentBottom() {
      Paint.FontMetrics var3 = this.mPaint.getFontMetrics();
      float var1 = var3.bottom;
      float var2 = var3.top;
      return (int)((float)(this.getHeight() / 2) + (var1 - var2) / 2.0F);
   }

   public int getContentLeft() {
      int var1 = this.mTextBounds.width();
      return this.getLeft() + this.getWidth() / 2 - var1 / 2;
   }

   public int getContentRight() {
      int var1 = this.mTextBounds.width();
      return this.getLeft() + this.getWidth() / 2 + var1 / 2;
   }

   public int getContentTop() {
      Paint.FontMetrics var3 = this.mPaint.getFontMetrics();
      float var2 = var3.bottom;
      float var1 = var3.top;
      return (int)((float)(this.getHeight() / 2) - (var2 - var1) / 2.0F);
   }

   public String getText() {
      return this.mText;
   }

   public int getTextColor() {
      return this.mTextColor;
   }

   public float getTextSize() {
      return this.mPaint.getTextSize();
   }

   public void onDeselected(int var1, int var2) {
   }

   protected void onDraw(Canvas var1) {
      int var4 = (this.getWidth() - this.mTextBounds.width()) / 2;
      Paint.FontMetrics var6 = this.mPaint.getFontMetrics();
      int var5 = (int)(((float)this.getHeight() - var6.bottom - var6.top) / 2.0F);
      this.mPaint.setColor(this.mTextColor);
      String var7 = this.mText;
      float var2 = (float)var4;
      float var3 = (float)var5;
      var1.drawText(var7, var2, var3, this.mPaint);
      var1.save();
      if (this.mLeftToRight) {
         var1.clipRect(0.0F, 0.0F, (float)this.getWidth() * this.mClipPercent, (float)this.getHeight());
      } else {
         var1.clipRect((float)this.getWidth() * (1.0F - this.mClipPercent), 0.0F, (float)this.getWidth(), (float)this.getHeight());
      }

      this.mPaint.setColor(this.mClipColor);
      var1.drawText(this.mText, var2, var3, this.mPaint);
      var1.restore();
   }

   public void onEnter(int var1, int var2, float var3, boolean var4) {
      this.mLeftToRight = var4;
      this.mClipPercent = var3;
      this.invalidate();
   }

   public void onLeave(int var1, int var2, float var3, boolean var4) {
      this.mLeftToRight = var4 ^ true;
      this.mClipPercent = 1.0F - var3;
      this.invalidate();
   }

   protected void onMeasure(int var1, int var2) {
      this.measureTextBounds();
      this.setMeasuredDimension(this.measureWidth(var1), this.measureHeight(var2));
   }

   public void onSelected(int var1, int var2) {
   }

   public void setClipColor(int var1) {
      this.mClipColor = var1;
      this.invalidate();
   }

   public void setText(String var1) {
      this.mText = var1;
      this.requestLayout();
   }

   public void setTextColor(int var1) {
      this.mTextColor = var1;
      this.invalidate();
   }

   public void setTextSize(float var1) {
      this.mPaint.setTextSize(var1);
      this.requestLayout();
   }
}
