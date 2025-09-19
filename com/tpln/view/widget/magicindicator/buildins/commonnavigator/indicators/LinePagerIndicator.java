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
import com.tpln.view.widget.magicindicator.buildins.ArgbEvaluatorHolder;
import com.tpln.view.widget.magicindicator.buildins.UIUtil;
import com.tpln.view.widget.magicindicator.buildins.commonnavigator.abs.IPagerIndicator;
import com.tpln.view.widget.magicindicator.buildins.commonnavigator.model.PositionData;
import java.util.Arrays;
import java.util.List;

public class LinePagerIndicator extends View implements IPagerIndicator {
   public static final int MODE_EXACTLY = 2;
   public static final int MODE_MATCH_EDGE = 0;
   public static final int MODE_WRAP_CONTENT = 1;
   private List<Integer> mColors;
   private Interpolator mEndInterpolator = new LinearInterpolator();
   private float mLineHeight;
   private RectF mLineRect = new RectF();
   private float mLineWidth;
   private int mMode;
   private Paint mPaint;
   private List<PositionData> mPositionDataList;
   private float mRoundRadius;
   private Interpolator mStartInterpolator = new LinearInterpolator();
   private float mXOffset;
   private float mYOffset;

   public LinePagerIndicator(Context var1) {
      super(var1);
      this.init(var1);
   }

   private void init(Context var1) {
      Paint var2 = new Paint(1);
      this.mPaint = var2;
      var2.setStyle(Style.FILL);
      this.mLineHeight = (float)UIUtil.dip2px(var1, 3.0);
      this.mLineWidth = (float)UIUtil.dip2px(var1, 10.0);
   }

   public List<Integer> getColors() {
      return this.mColors;
   }

   public Interpolator getEndInterpolator() {
      return this.mEndInterpolator;
   }

   public float getLineHeight() {
      return this.mLineHeight;
   }

   public float getLineWidth() {
      return this.mLineWidth;
   }

   public int getMode() {
      return this.mMode;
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

   public float getXOffset() {
      return this.mXOffset;
   }

   public float getYOffset() {
      return this.mYOffset;
   }

   protected void onDraw(Canvas var1) {
      RectF var3 = this.mLineRect;
      float var2 = this.mRoundRadius;
      var1.drawRoundRect(var3, var2, var2, this.mPaint);
   }

   public void onPageScrollStateChanged(int var1) {
   }

   public void onPageScrolled(int var1, float var2, int var3) {
      List var9 = this.mPositionDataList;
      if (var9 != null && !var9.isEmpty()) {
         var9 = this.mColors;
         if (var9 != null && var9.size() > 0) {
            var3 = ArgbEvaluatorHolder.eval(var2, (Integer)this.mColors.get(Math.abs(var1) % this.mColors.size()), (Integer)this.mColors.get(Math.abs(var1 + 1) % this.mColors.size()));
            this.mPaint.setColor(var3);
         }

         float var4;
         float var5;
         float var6;
         float var7;
         label24: {
            PositionData var11 = FragmentContainerHelper.getImitativePositionData(this.mPositionDataList, var1);
            PositionData var10 = FragmentContainerHelper.getImitativePositionData(this.mPositionDataList, var1 + 1);
            var1 = this.mMode;
            float var8;
            if (var1 == 0) {
               var6 = (float)var11.mLeft + this.mXOffset;
               var5 = (float)var10.mLeft + this.mXOffset;
               var4 = (float)var11.mRight - this.mXOffset;
               var8 = (float)var10.mRight;
               var7 = this.mXOffset;
            } else {
               if (var1 != 1) {
                  var6 = (float)var11.mLeft + ((float)var11.width() - this.mLineWidth) / 2.0F;
                  var7 = (float)var10.mLeft + ((float)var10.width() - this.mLineWidth) / 2.0F;
                  var4 = (float)var11.mLeft;
                  var4 += ((float)var11.width() + this.mLineWidth) / 2.0F;
                  var5 = (float)var10.mLeft;
                  var5 += ((float)var10.width() + this.mLineWidth) / 2.0F;
                  break label24;
               }

               var6 = (float)var11.mContentLeft + this.mXOffset;
               var5 = (float)var10.mContentLeft + this.mXOffset;
               var4 = (float)var11.mContentRight - this.mXOffset;
               var8 = (float)var10.mContentRight;
               var7 = this.mXOffset;
            }

            var8 -= var7;
            var7 = var5;
            var5 = var8;
         }

         this.mLineRect.left = var6 + (var7 - var6) * this.mStartInterpolator.getInterpolation(var2);
         this.mLineRect.right = var4 + (var5 - var4) * this.mEndInterpolator.getInterpolation(var2);
         this.mLineRect.top = (float)this.getHeight() - this.mLineHeight - this.mYOffset;
         this.mLineRect.bottom = (float)this.getHeight() - this.mYOffset;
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
         this.mEndInterpolator = new LinearInterpolator();
      }

   }

   public void setLineHeight(float var1) {
      this.mLineHeight = var1;
   }

   public void setLineWidth(float var1) {
      this.mLineWidth = var1;
   }

   public void setMode(int var1) {
      if (var1 != 2 && var1 != 0 && var1 != 1) {
         StringBuilder var2 = new StringBuilder();
         var2.append("mode ");
         var2.append(var1);
         var2.append(" not supported.");
         throw new IllegalArgumentException(var2.toString());
      } else {
         this.mMode = var1;
      }
   }

   public void setRoundRadius(float var1) {
      this.mRoundRadius = var1;
   }

   public void setStartInterpolator(Interpolator var1) {
      this.mStartInterpolator = var1;
      if (var1 == null) {
         this.mStartInterpolator = new LinearInterpolator();
      }

   }

   public void setXOffset(float var1) {
      this.mXOffset = var1;
   }

   public void setYOffset(float var1) {
      this.mYOffset = var1;
   }
}
