package com.tpln.view.widget.magicindicator;

import android.util.SparseArray;
import android.util.SparseBooleanArray;

public class NavigatorHelper {
   private int mCurrentIndex;
   private SparseBooleanArray mDeselectedItems = new SparseBooleanArray();
   private int mLastIndex;
   private float mLastPositionOffsetSum;
   private SparseArray<Float> mLeavedPercents = new SparseArray();
   private OnNavigatorScrollListener mNavigatorScrollListener;
   private int mScrollState;
   private boolean mSkimOver;
   private int mTotalCount;

   private void dispatchOnDeselected(int var1) {
      OnNavigatorScrollListener var2 = this.mNavigatorScrollListener;
      if (var2 != null) {
         var2.onDeselected(var1, this.mTotalCount);
      }

      this.mDeselectedItems.put(var1, true);
   }

   private void dispatchOnEnter(int var1, float var2, boolean var3, boolean var4) {
      if (this.mSkimOver || var1 == this.mCurrentIndex || this.mScrollState == 1 || var4) {
         OnNavigatorScrollListener var5 = this.mNavigatorScrollListener;
         if (var5 != null) {
            var5.onEnter(var1, this.mTotalCount, var2, var3);
         }

         this.mLeavedPercents.put(var1, 1.0F - var2);
      }

   }

   private void dispatchOnLeave(int var1, float var2, boolean var3, boolean var4) {
      if (!this.mSkimOver && var1 != this.mLastIndex && this.mScrollState != 1) {
         int var5 = this.mCurrentIndex;
         if ((var1 != var5 - 1 && var1 != var5 + 1 || (Float)this.mLeavedPercents.get(var1, 0.0F) == 1.0F) && !var4) {
            return;
         }
      }

      OnNavigatorScrollListener var6 = this.mNavigatorScrollListener;
      if (var6 != null) {
         var6.onLeave(var1, this.mTotalCount, var2, var3);
      }

      this.mLeavedPercents.put(var1, var2);
   }

   private void dispatchOnSelected(int var1) {
      OnNavigatorScrollListener var2 = this.mNavigatorScrollListener;
      if (var2 != null) {
         var2.onSelected(var1, this.mTotalCount);
      }

      this.mDeselectedItems.put(var1, false);
   }

   public int getCurrentIndex() {
      return this.mCurrentIndex;
   }

   public int getScrollState() {
      return this.mScrollState;
   }

   public int getTotalCount() {
      return this.mTotalCount;
   }

   public void onPageScrollStateChanged(int var1) {
      this.mScrollState = var1;
   }

   public void onPageScrolled(int var1, float var2, int var3) {
      float var4 = (float)var1 + var2;
      float var5 = this.mLastPositionOffsetSum;
      boolean var8;
      if (var5 <= var4) {
         var8 = true;
      } else {
         var8 = false;
      }

      if (this.mScrollState != 0) {
         if (var4 == var5) {
            return;
         }

         var3 = var1 + 1;
         boolean var6;
         if (var2 == 0.0F && var8) {
            var3 = var1 - 1;
            var6 = false;
         } else {
            var6 = true;
         }

         for(int var7 = 0; var7 < this.mTotalCount; ++var7) {
            if (var7 != var1 && var7 != var3 && (Float)this.mLeavedPercents.get(var7, 0.0F) != 1.0F) {
               this.dispatchOnLeave(var7, 1.0F, var8, true);
            }
         }

         if (var6) {
            if (var8) {
               this.dispatchOnLeave(var1, var2, true, false);
               this.dispatchOnEnter(var3, var2, true, false);
            } else {
               var2 = 1.0F - var2;
               this.dispatchOnLeave(var3, var2, false, false);
               this.dispatchOnEnter(var1, var2, false, false);
            }
         } else {
            var2 = 1.0F - var2;
            this.dispatchOnLeave(var3, var2, true, false);
            this.dispatchOnEnter(var1, var2, true, false);
         }
      } else {
         for(var1 = 0; var1 < this.mTotalCount; ++var1) {
            if (var1 != this.mCurrentIndex) {
               if (!this.mDeselectedItems.get(var1)) {
                  this.dispatchOnDeselected(var1);
               }

               if ((Float)this.mLeavedPercents.get(var1, 0.0F) != 1.0F) {
                  this.dispatchOnLeave(var1, 1.0F, false, true);
               }
            }
         }

         this.dispatchOnEnter(this.mCurrentIndex, 1.0F, false, true);
         this.dispatchOnSelected(this.mCurrentIndex);
      }

      this.mLastPositionOffsetSum = var4;
   }

   public void onPageSelected(int var1) {
      this.mLastIndex = this.mCurrentIndex;
      this.mCurrentIndex = var1;
      this.dispatchOnSelected(var1);

      for(var1 = 0; var1 < this.mTotalCount; ++var1) {
         if (var1 != this.mCurrentIndex && !this.mDeselectedItems.get(var1)) {
            this.dispatchOnDeselected(var1);
         }
      }

   }

   public void setNavigatorScrollListener(OnNavigatorScrollListener var1) {
      this.mNavigatorScrollListener = var1;
   }

   public void setSkimOver(boolean var1) {
      this.mSkimOver = var1;
   }

   public void setTotalCount(int var1) {
      this.mTotalCount = var1;
      this.mDeselectedItems.clear();
      this.mLeavedPercents.clear();
   }

   public interface OnNavigatorScrollListener {
      void onDeselected(int var1, int var2);

      void onEnter(int var1, int var2, float var3, boolean var4);

      void onLeave(int var1, int var2, float var3, boolean var4);

      void onSelected(int var1, int var2);
   }
}
