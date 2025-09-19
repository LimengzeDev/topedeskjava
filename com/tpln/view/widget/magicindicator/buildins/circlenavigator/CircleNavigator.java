package com.tpln.view.widget.magicindicator.buildins.circlenavigator;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PointF;
import android.graphics.Paint.Style;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.View.MeasureSpec;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import com.tpln.view.widget.magicindicator.IPagerNavigator;
import com.tpln.view.widget.magicindicator.buildins.UIUtil;
import java.util.ArrayList;
import java.util.List;

public class CircleNavigator extends View implements IPagerNavigator {
   private OnCircleClickListener mCircleClickListener;
   private int mCircleColor;
   private List<PointF> mCirclePoints = new ArrayList();
   private int mCircleSpacing;
   private int mCurrentIndex;
   private float mDownX;
   private float mDownY;
   private boolean mFollowTouch = true;
   private float mIndicatorX;
   private Paint mPaint = new Paint(1);
   private int mRadius;
   private Interpolator mStartInterpolator = new LinearInterpolator();
   private int mStrokeWidth;
   private int mTotalCount;
   private int mTouchSlop;
   private boolean mTouchable;

   public CircleNavigator(Context var1) {
      super(var1);
      this.init(var1);
   }

   private void drawCircles(Canvas var1) {
      this.mPaint.setStyle(Style.STROKE);
      this.mPaint.setStrokeWidth((float)this.mStrokeWidth);
      int var3 = this.mCirclePoints.size();

      for(int var2 = 0; var2 < var3; ++var2) {
         PointF var4 = (PointF)this.mCirclePoints.get(var2);
         var1.drawCircle(var4.x, var4.y, (float)this.mRadius, this.mPaint);
      }

   }

   private void drawIndicator(Canvas var1) {
      this.mPaint.setStyle(Style.FILL);
      if (this.mCirclePoints.size() > 0) {
         var1.drawCircle(this.mIndicatorX, (float)((int)((float)this.getHeight() / 2.0F + 0.5F)), (float)this.mRadius, this.mPaint);
      }

   }

   private void init(Context var1) {
      this.mTouchSlop = ViewConfiguration.get(var1).getScaledTouchSlop();
      this.mRadius = UIUtil.dip2px(var1, 3.0);
      this.mCircleSpacing = UIUtil.dip2px(var1, 8.0);
      this.mStrokeWidth = UIUtil.dip2px(var1, 1.0);
   }

   private int measureHeight(int var1) {
      int var2 = MeasureSpec.getMode(var1);
      var1 = MeasureSpec.getSize(var1);
      if (var2 != Integer.MIN_VALUE && var2 != 0) {
         if (var2 != 1073741824) {
            var1 = 0;
         }
      } else {
         var1 = this.mRadius * 2 + this.mStrokeWidth * 2 + this.getPaddingTop() + this.getPaddingBottom();
      }

      return var1;
   }

   private int measureWidth(int var1) {
      int var2 = MeasureSpec.getMode(var1);
      var1 = MeasureSpec.getSize(var1);
      if (var2 != Integer.MIN_VALUE && var2 != 0) {
         if (var2 != 1073741824) {
            var1 = 0;
         }
      } else {
         int var5 = this.mTotalCount;
         var1 = this.mRadius;
         int var3 = this.mCircleSpacing;
         var2 = this.getPaddingLeft();
         int var4 = this.getPaddingRight();
         var1 = this.mStrokeWidth * 2 + var1 * var5 * 2 + (var5 - 1) * var3 + var2 + var4;
      }

      return var1;
   }

   private void prepareCirclePoints() {
      this.mCirclePoints.clear();
      if (this.mTotalCount > 0) {
         int var4 = (int)((float)this.getHeight() / 2.0F + 0.5F);
         int var5 = this.mRadius;
         int var3 = this.mCircleSpacing;
         int var2 = var5 + (int)((float)this.mStrokeWidth / 2.0F + 0.5F) + this.getPaddingLeft();

         for(int var1 = 0; var1 < this.mTotalCount; ++var1) {
            PointF var6 = new PointF((float)var2, (float)var4);
            this.mCirclePoints.add(var6);
            var2 += var5 * 2 + var3;
         }

         this.mIndicatorX = ((PointF)this.mCirclePoints.get(this.mCurrentIndex)).x;
      }

   }

   public OnCircleClickListener getCircleClickListener() {
      return this.mCircleClickListener;
   }

   public int getCircleColor() {
      return this.mCircleColor;
   }

   public int getCircleCount() {
      return this.mTotalCount;
   }

   public int getCircleSpacing() {
      return this.mCircleSpacing;
   }

   public int getRadius() {
      return this.mRadius;
   }

   public Interpolator getStartInterpolator() {
      return this.mStartInterpolator;
   }

   public int getStrokeWidth() {
      return this.mStrokeWidth;
   }

   public boolean isFollowTouch() {
      return this.mFollowTouch;
   }

   public boolean isTouchable() {
      return this.mTouchable;
   }

   public void notifyDataSetChanged() {
      this.prepareCirclePoints();
      this.invalidate();
   }

   public void onAttachToMagicIndicator() {
   }

   public void onDetachFromMagicIndicator() {
   }

   protected void onDraw(Canvas var1) {
      this.mPaint.setColor(this.mCircleColor);
      this.drawCircles(var1);
      this.drawIndicator(var1);
   }

   protected void onLayout(boolean var1, int var2, int var3, int var4, int var5) {
      this.prepareCirclePoints();
   }

   protected void onMeasure(int var1, int var2) {
      this.setMeasuredDimension(this.measureWidth(var1), this.measureHeight(var2));
   }

   public void onPageScrollStateChanged(int var1) {
   }

   public void onPageScrolled(int var1, float var2, int var3) {
      if (this.mFollowTouch) {
         if (this.mCirclePoints.isEmpty()) {
            return;
         }

         var3 = Math.min(this.mCirclePoints.size() - 1, var1);
         var1 = Math.min(this.mCirclePoints.size() - 1, var1 + 1);
         PointF var5 = (PointF)this.mCirclePoints.get(var3);
         PointF var4 = (PointF)this.mCirclePoints.get(var1);
         this.mIndicatorX = var5.x + (var4.x - var5.x) * this.mStartInterpolator.getInterpolation(var2);
         this.invalidate();
      }

   }

   public void onPageSelected(int var1) {
      this.mCurrentIndex = var1;
      if (!this.mFollowTouch) {
         this.mIndicatorX = ((PointF)this.mCirclePoints.get(var1)).x;
         this.invalidate();
      }

   }

   public boolean onTouchEvent(MotionEvent var1) {
      float var5 = var1.getX();
      float var2 = var1.getY();
      int var6 = var1.getAction();
      if (var6 != 0) {
         if (var6 == 1 && this.mCircleClickListener != null && Math.abs(var5 - this.mDownX) <= (float)this.mTouchSlop && Math.abs(var2 - this.mDownY) <= (float)this.mTouchSlop) {
            float var3 = Float.MAX_VALUE;
            var6 = 0;

            int var7;
            for(var7 = 0; var6 < this.mCirclePoints.size(); var3 = var2) {
               float var4 = Math.abs(((PointF)this.mCirclePoints.get(var6)).x - var5);
               var2 = var3;
               if (var4 < var3) {
                  var7 = var6;
                  var2 = var4;
               }

               ++var6;
            }

            this.mCircleClickListener.onClick(var7);
         }
      } else if (this.mTouchable) {
         this.mDownX = var5;
         this.mDownY = var2;
         return true;
      }

      return super.onTouchEvent(var1);
   }

   public void setCircleClickListener(OnCircleClickListener var1) {
      if (!this.mTouchable) {
         this.mTouchable = true;
      }

      this.mCircleClickListener = var1;
   }

   public void setCircleColor(int var1) {
      this.mCircleColor = var1;
      this.invalidate();
   }

   public void setCircleCount(int var1) {
      this.mTotalCount = var1;
   }

   public void setCircleSpacing(int var1) {
      this.mCircleSpacing = var1;
      this.prepareCirclePoints();
      this.invalidate();
   }

   public void setFollowTouch(boolean var1) {
      this.mFollowTouch = var1;
   }

   public void setRadius(int var1) {
      this.mRadius = var1;
      this.prepareCirclePoints();
      this.invalidate();
   }

   public void setStartInterpolator(Interpolator var1) {
      this.mStartInterpolator = var1;
      if (var1 == null) {
         this.mStartInterpolator = new LinearInterpolator();
      }

   }

   public void setStrokeWidth(int var1) {
      this.mStrokeWidth = var1;
      this.invalidate();
   }

   public void setTouchable(boolean var1) {
      this.mTouchable = var1;
   }

   public interface OnCircleClickListener {
      void onClick(int var1);
   }
}
