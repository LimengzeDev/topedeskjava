package com.tpln.view.widget.magicindicator.buildins.commonnavigator.indicators;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Paint.Style;
import android.view.View;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import com.tpln.view.widget.magicindicator.FragmentContainerHelper;
import com.tpln.view.widget.magicindicator.buildins.ArgbEvaluatorHolder;
import com.tpln.view.widget.magicindicator.buildins.UIUtil;
import com.tpln.view.widget.magicindicator.buildins.commonnavigator.abs.IPagerIndicator;
import com.tpln.view.widget.magicindicator.buildins.commonnavigator.model.PositionData;
import java.util.Arrays;
import java.util.List;

public class BezierPagerIndicator extends View implements IPagerIndicator {
   private List<Integer> mColors;
   private Interpolator mEndInterpolator = new DecelerateInterpolator();
   private float mLeftCircleRadius;
   private float mLeftCircleX;
   private float mMaxCircleRadius;
   private float mMinCircleRadius;
   private Paint mPaint;
   private Path mPath = new Path();
   private List<PositionData> mPositionDataList;
   private float mRightCircleRadius;
   private float mRightCircleX;
   private Interpolator mStartInterpolator = new AccelerateInterpolator();
   private float mYOffset;

   public BezierPagerIndicator(Context var1) {
      super(var1);
      this.init(var1);
   }

   private void drawBezierCurve(Canvas var1) {
      this.mPath.reset();
      float var2 = (float)this.getHeight() - this.mYOffset - this.mMaxCircleRadius;
      this.mPath.moveTo(this.mRightCircleX, var2);
      this.mPath.lineTo(this.mRightCircleX, var2 - this.mRightCircleRadius);
      Path var5 = this.mPath;
      float var4 = this.mRightCircleX;
      float var3 = this.mLeftCircleX;
      var5.quadTo(var4 + (var3 - var4) / 2.0F, var2, var3, var2 - this.mLeftCircleRadius);
      this.mPath.lineTo(this.mLeftCircleX, this.mLeftCircleRadius + var2);
      var5 = this.mPath;
      var3 = this.mRightCircleX;
      var5.quadTo((this.mLeftCircleX - var3) / 2.0F + var3, var2, var3, this.mRightCircleRadius + var2);
      this.mPath.close();
      var1.drawPath(this.mPath, this.mPaint);
   }

   private void init(Context var1) {
      Paint var2 = new Paint(1);
      this.mPaint = var2;
      var2.setStyle(Style.FILL);
      this.mMaxCircleRadius = (float)UIUtil.dip2px(var1, 3.5);
      this.mMinCircleRadius = (float)UIUtil.dip2px(var1, 2.0);
      this.mYOffset = (float)UIUtil.dip2px(var1, 1.5);
   }

   public float getMaxCircleRadius() {
      return this.mMaxCircleRadius;
   }

   public float getMinCircleRadius() {
      return this.mMinCircleRadius;
   }

   public float getYOffset() {
      return this.mYOffset;
   }

   protected void onDraw(Canvas var1) {
      var1.drawCircle(this.mLeftCircleX, (float)this.getHeight() - this.mYOffset - this.mMaxCircleRadius, this.mLeftCircleRadius, this.mPaint);
      var1.drawCircle(this.mRightCircleX, (float)this.getHeight() - this.mYOffset - this.mMaxCircleRadius, this.mRightCircleRadius, this.mPaint);
      this.drawBezierCurve(var1);
   }

   public void onPageScrollStateChanged(int var1) {
   }

   public void onPageScrolled(int var1, float var2, int var3) {
      List var6 = this.mPositionDataList;
      if (var6 != null && !var6.isEmpty()) {
         var6 = this.mColors;
         if (var6 != null && var6.size() > 0) {
            var3 = ArgbEvaluatorHolder.eval(var2, (Integer)this.mColors.get(Math.abs(var1) % this.mColors.size()), (Integer)this.mColors.get(Math.abs(var1 + 1) % this.mColors.size()));
            this.mPaint.setColor(var3);
         }

         PositionData var8 = FragmentContainerHelper.getImitativePositionData(this.mPositionDataList, var1);
         PositionData var7 = FragmentContainerHelper.getImitativePositionData(this.mPositionDataList, var1 + 1);
         float var4 = (float)(var8.mLeft + (var8.mRight - var8.mLeft) / 2);
         float var5 = (float)(var7.mLeft + (var7.mRight - var7.mLeft) / 2) - var4;
         this.mLeftCircleX = this.mStartInterpolator.getInterpolation(var2) * var5 + var4;
         this.mRightCircleX = var4 + var5 * this.mEndInterpolator.getInterpolation(var2);
         var4 = this.mMaxCircleRadius;
         this.mLeftCircleRadius = var4 + (this.mMinCircleRadius - var4) * this.mEndInterpolator.getInterpolation(var2);
         var4 = this.mMinCircleRadius;
         this.mRightCircleRadius = var4 + (this.mMaxCircleRadius - var4) * this.mStartInterpolator.getInterpolation(var2);
         this.invalidate();
      }

   }

   public void onPageSelected(int var1) {
   }

   public void onPositionDataProvide(List<PositionData> var1) {
      this.mPositionDataList = var1;
   }

   public void setColors(Integer... var1) {
      this.mColors = Arrays.asList(var1);
   }

   public void setEndInterpolator(Interpolator var1) {
      this.mEndInterpolator = var1;
      if (var1 == null) {
         this.mEndInterpolator = new DecelerateInterpolator();
      }

   }

   public void setMaxCircleRadius(float var1) {
      this.mMaxCircleRadius = var1;
   }

   public void setMinCircleRadius(float var1) {
      this.mMinCircleRadius = var1;
   }

   public void setStartInterpolator(Interpolator var1) {
      this.mStartInterpolator = var1;
      if (var1 == null) {
         this.mStartInterpolator = new AccelerateInterpolator();
      }

   }

   public void setYOffset(float var1) {
      this.mYOffset = var1;
   }
}
