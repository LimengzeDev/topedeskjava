package com.tpln.view.widget.magicindicator.buildins.commonnavigator.indicators;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Paint.Style;
import android.view.View;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import com.tpln.view.widget.magicindicator.FragmentContainerHelper;
import com.tpln.view.widget.magicindicator.buildins.UIUtil;
import com.tpln.view.widget.magicindicator.buildins.commonnavigator.abs.IPagerIndicator;
import com.tpln.view.widget.magicindicator.buildins.commonnavigator.model.PositionData;
import java.util.List;

public class TriangularPagerIndicator extends View implements IPagerIndicator {
   private float mAnchorX;
   private int mLineColor;
   private int mLineHeight;
   private Paint mPaint;
   private Path mPath = new Path();
   private List<PositionData> mPositionDataList;
   private boolean mReverse;
   private Interpolator mStartInterpolator = new LinearInterpolator();
   private int mTriangleHeight;
   private int mTriangleWidth;
   private float mYOffset;

   public TriangularPagerIndicator(Context var1) {
      super(var1);
      this.init(var1);
   }

   private void init(Context var1) {
      Paint var2 = new Paint(1);
      this.mPaint = var2;
      var2.setStyle(Style.FILL);
      this.mLineHeight = UIUtil.dip2px(var1, 3.0);
      this.mTriangleWidth = UIUtil.dip2px(var1, 14.0);
      this.mTriangleHeight = UIUtil.dip2px(var1, 8.0);
   }

   public int getLineColor() {
      return this.mLineColor;
   }

   public int getLineHeight() {
      return this.mLineHeight;
   }

   public Interpolator getStartInterpolator() {
      return this.mStartInterpolator;
   }

   public int getTriangleHeight() {
      return this.mTriangleHeight;
   }

   public int getTriangleWidth() {
      return this.mTriangleWidth;
   }

   public float getYOffset() {
      return this.mYOffset;
   }

   public boolean isReverse() {
      return this.mReverse;
   }

   protected void onDraw(Canvas var1) {
      this.mPaint.setColor(this.mLineColor);
      if (this.mReverse) {
         var1.drawRect(0.0F, (float)this.getHeight() - this.mYOffset - (float)this.mTriangleHeight, (float)this.getWidth(), (float)this.getHeight() - this.mYOffset - (float)this.mTriangleHeight + (float)this.mLineHeight, this.mPaint);
      } else {
         var1.drawRect(0.0F, (float)(this.getHeight() - this.mLineHeight) - this.mYOffset, (float)this.getWidth(), (float)this.getHeight() - this.mYOffset, this.mPaint);
      }

      this.mPath.reset();
      if (this.mReverse) {
         this.mPath.moveTo(this.mAnchorX - (float)(this.mTriangleWidth / 2), (float)this.getHeight() - this.mYOffset - (float)this.mTriangleHeight);
         this.mPath.lineTo(this.mAnchorX, (float)this.getHeight() - this.mYOffset);
         this.mPath.lineTo(this.mAnchorX + (float)(this.mTriangleWidth / 2), (float)this.getHeight() - this.mYOffset - (float)this.mTriangleHeight);
      } else {
         this.mPath.moveTo(this.mAnchorX - (float)(this.mTriangleWidth / 2), (float)this.getHeight() - this.mYOffset);
         this.mPath.lineTo(this.mAnchorX, (float)(this.getHeight() - this.mTriangleHeight) - this.mYOffset);
         this.mPath.lineTo(this.mAnchorX + (float)(this.mTriangleWidth / 2), (float)this.getHeight() - this.mYOffset);
      }

      this.mPath.close();
      var1.drawPath(this.mPath, this.mPaint);
   }

   public void onPageScrollStateChanged(int var1) {
   }

   public void onPageScrolled(int var1, float var2, int var3) {
      List var5 = this.mPositionDataList;
      if (var5 != null && !var5.isEmpty()) {
         PositionData var7 = FragmentContainerHelper.getImitativePositionData(this.mPositionDataList, var1);
         PositionData var6 = FragmentContainerHelper.getImitativePositionData(this.mPositionDataList, var1 + 1);
         float var4 = (float)(var7.mLeft + (var7.mRight - var7.mLeft) / 2);
         this.mAnchorX = var4 + ((float)(var6.mLeft + (var6.mRight - var6.mLeft) / 2) - var4) * this.mStartInterpolator.getInterpolation(var2);
         this.invalidate();
      }

   }

   public void onPageSelected(int var1) {
   }

   public void onPositionDataProvide(List<PositionData> var1) {
      this.mPositionDataList = var1;
   }

   public void setLineColor(int var1) {
      this.mLineColor = var1;
   }

   public void setLineHeight(int var1) {
      this.mLineHeight = var1;
   }

   public void setReverse(boolean var1) {
      this.mReverse = var1;
   }

   public void setStartInterpolator(Interpolator var1) {
      this.mStartInterpolator = var1;
      if (var1 == null) {
         this.mStartInterpolator = new LinearInterpolator();
      }

   }

   public void setTriangleHeight(int var1) {
      this.mTriangleHeight = var1;
   }

   public void setTriangleWidth(int var1) {
      this.mTriangleWidth = var1;
   }

   public void setYOffset(float var1) {
      this.mYOffset = var1;
   }
}
