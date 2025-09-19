package com.tpln.view.widget.magicindicator.buildins.commonnavigator.indicators;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Paint.Style;
import android.view.View;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import com.tpln.view.widget.magicindicator.FragmentContainerHelper;
import com.tpln.view.widget.magicindicator.buildins.UIUtil;
import com.tpln.view.widget.magicindicator.buildins.commonnavigator.abs.IPagerIndicator;
import com.tpln.view.widget.magicindicator.buildins.commonnavigator.model.PositionData;
import java.util.List;

public class WrapPagerIndicator extends View implements IPagerIndicator {
   private Interpolator mEndInterpolator = new LinearInterpolator();
   private int mFillColor;
   private int mHorizontalPadding;
   private Paint mPaint;
   private List<PositionData> mPositionDataList;
   private RectF mRect = new RectF();
   private float mRoundRadius;
   private boolean mRoundRadiusSet;
   private Interpolator mStartInterpolator = new LinearInterpolator();
   private int mVerticalPadding;

   public WrapPagerIndicator(Context var1) {
      super(var1);
      this.init(var1);
   }

   private void init(Context var1) {
      Paint var2 = new Paint(1);
      this.mPaint = var2;
      var2.setStyle(Style.FILL);
      this.mVerticalPadding = UIUtil.dip2px(var1, 6.0);
      this.mHorizontalPadding = UIUtil.dip2px(var1, 10.0);
   }

   public Interpolator getEndInterpolator() {
      return this.mEndInterpolator;
   }

   public int getFillColor() {
      return this.mFillColor;
   }

   public int getHorizontalPadding() {
      return this.mHorizontalPadding;
   }

   public Paint getPaint() {
      return this.mPaint;
   }

   public float getRoundRadius() {
      return this.mRoundRadius;
   }

   public Interpolator getStartInterpolator() {
      return this.mStartInterpolator;
   }

   public int getVerticalPadding() {
      return this.mVerticalPadding;
   }

   protected void onDraw(Canvas var1) {
      this.mPaint.setColor(this.mFillColor);
      RectF var3 = this.mRect;
      float var2 = this.mRoundRadius;
      var1.drawRoundRect(var3, var2, var2, this.mPaint);
   }

   public void onPageScrollStateChanged(int var1) {
   }

   public void onPageScrolled(int var1, float var2, int var3) {
      List var4 = this.mPositionDataList;
      if (var4 != null && !var4.isEmpty()) {
         PositionData var5 = FragmentContainerHelper.getImitativePositionData(this.mPositionDataList, var1);
         PositionData var6 = FragmentContainerHelper.getImitativePositionData(this.mPositionDataList, var1 + 1);
         this.mRect.left = (float)(var5.mContentLeft - this.mHorizontalPadding) + (float)(var6.mContentLeft - var5.mContentLeft) * this.mEndInterpolator.getInterpolation(var2);
         this.mRect.top = (float)(var5.mContentTop - this.mVerticalPadding);
         this.mRect.right = (float)(var5.mContentRight + this.mHorizontalPadding) + (float)(var6.mContentRight - var5.mContentRight) * this.mStartInterpolator.getInterpolation(var2);
         this.mRect.bottom = (float)(var5.mContentBottom + this.mVerticalPadding);
         if (!this.mRoundRadiusSet) {
            this.mRoundRadius = this.mRect.height() / 2.0F;
         }

         this.invalidate();
      }

   }

   public void onPageSelected(int var1) {
   }

   public void onPositionDataProvide(List<PositionData> var1) {
      this.mPositionDataList = var1;
   }

   public void setEndInterpolator(Interpolator var1) {
      this.mEndInterpolator = var1;
      if (var1 == null) {
         this.mEndInterpolator = new LinearInterpolator();
      }

   }

   public void setFillColor(int var1) {
      this.mFillColor = var1;
   }

   public void setHorizontalPadding(int var1) {
      this.mHorizontalPadding = var1;
   }

   public void setRoundRadius(float var1) {
      this.mRoundRadius = var1;
      this.mRoundRadiusSet = true;
   }

   public void setStartInterpolator(Interpolator var1) {
      this.mStartInterpolator = var1;
      if (var1 == null) {
         this.mStartInterpolator = new LinearInterpolator();
      }

   }

   public void setVerticalPadding(int var1) {
      this.mVerticalPadding = var1;
   }
}
