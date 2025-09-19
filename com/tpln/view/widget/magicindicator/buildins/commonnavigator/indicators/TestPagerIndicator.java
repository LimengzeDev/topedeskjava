package com.tpln.view.widget.magicindicator.buildins.commonnavigator.indicators;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Paint.Style;
import android.view.View;
import com.tpln.view.widget.magicindicator.FragmentContainerHelper;
import com.tpln.view.widget.magicindicator.buildins.commonnavigator.abs.IPagerIndicator;
import com.tpln.view.widget.magicindicator.buildins.commonnavigator.model.PositionData;
import java.util.List;

public class TestPagerIndicator extends View implements IPagerIndicator {
   private RectF mInnerRect = new RectF();
   private int mInnerRectColor;
   private RectF mOutRect = new RectF();
   private int mOutRectColor;
   private Paint mPaint;
   private List<PositionData> mPositionDataList;

   public TestPagerIndicator(Context var1) {
      super(var1);
      this.init(var1);
   }

   private void init(Context var1) {
      Paint var2 = new Paint(1);
      this.mPaint = var2;
      var2.setStyle(Style.STROKE);
      this.mOutRectColor = -65536;
      this.mInnerRectColor = -16711936;
   }

   public int getInnerRectColor() {
      return this.mInnerRectColor;
   }

   public int getOutRectColor() {
      return this.mOutRectColor;
   }

   protected void onDraw(Canvas var1) {
      this.mPaint.setColor(this.mOutRectColor);
      var1.drawRect(this.mOutRect, this.mPaint);
      this.mPaint.setColor(this.mInnerRectColor);
      var1.drawRect(this.mInnerRect, this.mPaint);
   }

   public void onPageScrollStateChanged(int var1) {
   }

   public void onPageScrolled(int var1, float var2, int var3) {
      List var4 = this.mPositionDataList;
      if (var4 != null && !var4.isEmpty()) {
         PositionData var5 = FragmentContainerHelper.getImitativePositionData(this.mPositionDataList, var1);
         PositionData var6 = FragmentContainerHelper.getImitativePositionData(this.mPositionDataList, var1 + 1);
         this.mOutRect.left = (float)var5.mLeft + (float)(var6.mLeft - var5.mLeft) * var2;
         this.mOutRect.top = (float)var5.mTop + (float)(var6.mTop - var5.mTop) * var2;
         this.mOutRect.right = (float)var5.mRight + (float)(var6.mRight - var5.mRight) * var2;
         this.mOutRect.bottom = (float)var5.mBottom + (float)(var6.mBottom - var5.mBottom) * var2;
         this.mInnerRect.left = (float)var5.mContentLeft + (float)(var6.mContentLeft - var5.mContentLeft) * var2;
         this.mInnerRect.top = (float)var5.mContentTop + (float)(var6.mContentTop - var5.mContentTop) * var2;
         this.mInnerRect.right = (float)var5.mContentRight + (float)(var6.mContentRight - var5.mContentRight) * var2;
         this.mInnerRect.bottom = (float)var5.mContentBottom + (float)(var6.mContentBottom - var5.mContentBottom) * var2;
         this.invalidate();
      }

   }

   public void onPageSelected(int var1) {
   }

   public void onPositionDataProvide(List<PositionData> var1) {
      this.mPositionDataList = var1;
   }

   public void setInnerRectColor(int var1) {
      this.mInnerRectColor = var1;
   }

   public void setOutRectColor(int var1) {
      this.mOutRectColor = var1;
   }
}
