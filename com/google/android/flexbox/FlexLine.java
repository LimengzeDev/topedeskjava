package com.google.android.flexbox;

import android.view.View;
import java.util.ArrayList;
import java.util.List;

public class FlexLine {
   boolean mAnyItemsHaveFlexGrow;
   boolean mAnyItemsHaveFlexShrink;
   int mBottom = Integer.MIN_VALUE;
   int mCrossSize;
   int mDividerLengthInMainSize;
   int mFirstIndex;
   int mGoneItemCount;
   List<Integer> mIndicesAlignSelfStretch = new ArrayList();
   int mItemCount;
   int mLastIndex;
   int mLeft = Integer.MAX_VALUE;
   int mMainSize;
   int mMaxBaseline;
   int mRight = Integer.MIN_VALUE;
   int mSumCrossSizeBefore;
   int mTop = Integer.MAX_VALUE;
   float mTotalFlexGrow;
   float mTotalFlexShrink;

   FlexLine() {
   }

   public int getCrossSize() {
      return this.mCrossSize;
   }

   public int getFirstIndex() {
      return this.mFirstIndex;
   }

   public int getItemCount() {
      return this.mItemCount;
   }

   public int getItemCountNotGone() {
      return this.mItemCount - this.mGoneItemCount;
   }

   public int getMainSize() {
      return this.mMainSize;
   }

   public float getTotalFlexGrow() {
      return this.mTotalFlexGrow;
   }

   public float getTotalFlexShrink() {
      return this.mTotalFlexShrink;
   }

   void updatePositionFromView(View var1, int var2, int var3, int var4, int var5) {
      FlexItem var6 = (FlexItem)var1.getLayoutParams();
      this.mLeft = Math.min(this.mLeft, var1.getLeft() - var6.getMarginLeft() - var2);
      this.mTop = Math.min(this.mTop, var1.getTop() - var6.getMarginTop() - var3);
      this.mRight = Math.max(this.mRight, var1.getRight() + var6.getMarginRight() + var4);
      this.mBottom = Math.max(this.mBottom, var1.getBottom() + var6.getMarginBottom() + var5);
   }
}
