package com.google.android.flexbox;

import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.View.MeasureSpec;
import android.widget.CompoundButton;
import androidx.core.view.MarginLayoutParamsCompat;
import androidx.core.widget.CompoundButtonCompat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

class FlexboxHelper {
   static final boolean $assertionsDisabled = false;
   private static final int INITIAL_CAPACITY = 10;
   private static final long MEASURE_SPEC_WIDTH_MASK = 4294967295L;
   private boolean[] mChildrenFrozen;
   private final FlexContainer mFlexContainer;
   int[] mIndexToFlexLine;
   long[] mMeasureSpecCache;
   private long[] mMeasuredSizeCache;

   FlexboxHelper(FlexContainer var1) {
      this.mFlexContainer = var1;
   }

   private void addFlexLine(List<FlexLine> var1, FlexLine var2, int var3, int var4) {
      var2.mSumCrossSizeBefore = var4;
      this.mFlexContainer.onNewFlexLineAdded(var2);
      var2.mLastIndex = var3;
      var1.add(var2);
   }

   private void checkSizeConstraints(View var1, int var2) {
      int var3;
      int var4;
      boolean var5;
      int var6;
      FlexItem var8;
      boolean var9;
      label27: {
         var8 = (FlexItem)var1.getLayoutParams();
         var4 = var1.getMeasuredWidth();
         var6 = var1.getMeasuredHeight();
         var3 = var8.getMinWidth();
         var5 = true;
         if (var4 < var3) {
            var3 = var8.getMinWidth();
         } else {
            if (var4 <= var8.getMaxWidth()) {
               var9 = false;
               break label27;
            }

            var3 = var8.getMaxWidth();
         }

         boolean var7 = true;
         var4 = var3;
         var9 = var7;
      }

      if (var6 < var8.getMinHeight()) {
         var3 = var8.getMinHeight();
      } else if (var6 > var8.getMaxHeight()) {
         var3 = var8.getMaxHeight();
      } else {
         var5 = var9;
         var3 = var6;
      }

      if (var5) {
         var4 = MeasureSpec.makeMeasureSpec(var4, 1073741824);
         var3 = MeasureSpec.makeMeasureSpec(var3, 1073741824);
         var1.measure(var4, var3);
         this.updateMeasureCache(var2, var4, var3, var1);
         this.mFlexContainer.updateViewCache(var2, var1);
      }

   }

   private List<FlexLine> constructFlexLinesForAlignContentCenter(List<FlexLine> var1, int var2, int var3) {
      var2 = (var2 - var3) / 2;
      ArrayList var5 = new ArrayList();
      FlexLine var4 = new FlexLine();
      var4.mCrossSize = var2;
      var3 = var1.size();

      for(var2 = 0; var2 < var3; ++var2) {
         if (var2 == 0) {
            var5.add(var4);
         }

         var5.add((FlexLine)var1.get(var2));
         if (var2 == var1.size() - 1) {
            var5.add(var4);
         }
      }

      return var5;
   }

   private List<Order> createOrders(int var1) {
      ArrayList var5 = new ArrayList(var1);

      for(int var2 = 0; var2 < var1; ++var2) {
         FlexItem var4 = (FlexItem)this.mFlexContainer.getFlexItemAt(var2).getLayoutParams();
         Order var3 = new Order();
         var3.order = var4.getOrder();
         var3.index = var2;
         var5.add(var3);
      }

      return var5;
   }

   private void ensureChildrenFrozen(int var1) {
      boolean[] var2 = this.mChildrenFrozen;
      if (var2 == null) {
         this.mChildrenFrozen = new boolean[Math.max(var1, 10)];
      } else if (var2.length < var1) {
         this.mChildrenFrozen = new boolean[Math.max(var2.length * 2, var1)];
      } else {
         Arrays.fill(var2, false);
      }

   }

   private void evaluateMinimumSizeForCompoundButton(CompoundButton var1) {
      FlexItem var7 = (FlexItem)var1.getLayoutParams();
      int var6 = var7.getMinWidth();
      int var5 = var7.getMinHeight();
      Drawable var8 = CompoundButtonCompat.getButtonDrawable(var1);
      int var2 = 0;
      int var3;
      if (var8 == null) {
         var3 = 0;
      } else {
         var3 = var8.getMinimumWidth();
      }

      if (var8 != null) {
         var2 = var8.getMinimumHeight();
      }

      int var4 = var6;
      if (var6 == -1) {
         var4 = var3;
      }

      var7.setMinWidth(var4);
      var3 = var5;
      if (var5 == -1) {
         var3 = var2;
      }

      var7.setMinHeight(var3);
   }

   private void expandFlexItems(int var1, int var2, FlexLine var3, int var4, int var5, boolean var6) {
      if (!(var3.mTotalFlexGrow <= 0.0F) && var4 >= var3.mMainSize) {
         int var14 = var3.mMainSize;
         float var13 = (float)(var4 - var3.mMainSize) / var3.mTotalFlexGrow;
         var3.mMainSize = var5 + var3.mDividerLengthInMainSize;
         if (!var6) {
            var3.mCrossSize = Integer.MIN_VALUE;
         }

         int var18 = 0;
         boolean var15 = false;
         int var19 = 0;

         for(float var9 = 0.0F; var18 < var3.mItemCount; ++var18) {
            int var21 = var3.mFirstIndex + var18;
            View var23 = this.mFlexContainer.getReorderedFlexItemAt(var21);
            if (var23 != null && var23.getVisibility() != 8) {
               FlexItem var24 = (FlexItem)var23.getLayoutParams();
               int var16 = this.mFlexContainer.getFlexDirection();
               double var7;
               float var10;
               float var11;
               float var12;
               int var17;
               int var20;
               int var22;
               long[] var25;
               int var26;
               boolean var27;
               if (var16 != 0 && var16 != 1) {
                  var16 = var23.getMeasuredHeight();
                  var25 = this.mMeasuredSizeCache;
                  if (var25 != null) {
                     var16 = this.extractHigherInt(var25[var21]);
                  }

                  var17 = var23.getMeasuredWidth();
                  var25 = this.mMeasuredSizeCache;
                  if (var25 != null) {
                     var17 = this.extractLowerInt(var25[var21]);
                  }

                  if (!this.mChildrenFrozen[var21] && var24.getFlexGrow() > 0.0F) {
                     var12 = (float)var16 + var24.getFlexGrow() * var13;
                     var10 = var9;
                     var11 = var12;
                     if (var18 == var3.mItemCount - 1) {
                        var11 = var12 + var9;
                        var10 = 0.0F;
                     }

                     var20 = Math.round(var11);
                     if (var20 > var24.getMaxHeight()) {
                        var17 = var24.getMaxHeight();
                        this.mChildrenFrozen[var21] = true;
                        var3.mTotalFlexGrow -= var24.getFlexGrow();
                        var27 = true;
                        var9 = var10;
                     } else {
                        label95: {
                           var9 = var10 + (var11 - (float)var20);
                           var7 = (double)var9;
                           if (var7 > 1.0) {
                              var17 = var20 + 1;
                              --var7;
                           } else {
                              var27 = var15;
                              var17 = var20;
                              if (!(var7 < -1.0)) {
                                 break label95;
                              }

                              var17 = var20 - 1;
                              ++var7;
                           }

                           var9 = (float)var7;
                           var27 = var15;
                        }
                     }

                     var26 = this.getChildWidthMeasureSpecInternal(var1, var24, var3.mSumCrossSizeBefore);
                     var22 = MeasureSpec.makeMeasureSpec(var17, 1073741824);
                     var23.measure(var26, var22);
                     var20 = var23.getMeasuredWidth();
                     var17 = var23.getMeasuredHeight();
                     this.updateMeasureCache(var21, var26, var22, var23);
                     this.mFlexContainer.updateViewCache(var21, var23);
                     var15 = var27;
                     var16 = var17;
                     var17 = var20;
                  }

                  var17 = Math.max(var19, var17 + var24.getMarginLeft() + var24.getMarginRight() + this.mFlexContainer.getDecorationLengthCrossAxis(var23));
                  var3.mMainSize += var16 + var24.getMarginTop() + var24.getMarginBottom();
                  var16 = var17;
               } else {
                  var16 = var23.getMeasuredWidth();
                  var25 = this.mMeasuredSizeCache;
                  if (var25 != null) {
                     var16 = this.extractLowerInt(var25[var21]);
                  }

                  var20 = var23.getMeasuredHeight();
                  var25 = this.mMeasuredSizeCache;
                  var17 = var20;
                  if (var25 != null) {
                     var17 = this.extractHigherInt(var25[var21]);
                  }

                  if (!this.mChildrenFrozen[var21] && var24.getFlexGrow() > 0.0F) {
                     var12 = (float)var16 + var24.getFlexGrow() * var13;
                     var11 = var12;
                     var10 = var9;
                     if (var18 == var3.mItemCount - 1) {
                        var11 = var12 + var9;
                        var10 = 0.0F;
                     }

                     var20 = Math.round(var11);
                     if (var20 > var24.getMaxWidth()) {
                        var17 = var24.getMaxWidth();
                        this.mChildrenFrozen[var21] = true;
                        var3.mTotalFlexGrow -= var24.getFlexGrow();
                        var27 = true;
                        var9 = var10;
                     } else {
                        label75: {
                           var9 = var10 + (var11 - (float)var20);
                           var7 = (double)var9;
                           if (var7 > 1.0) {
                              var17 = var20 + 1;
                              --var7;
                           } else {
                              var17 = var20;
                              var27 = var15;
                              if (!(var7 < -1.0)) {
                                 break label75;
                              }

                              var17 = var20 - 1;
                              ++var7;
                           }

                           var9 = (float)var7;
                           var27 = var15;
                        }
                     }

                     var26 = this.getChildHeightMeasureSpecInternal(var2, var24, var3.mSumCrossSizeBefore);
                     var22 = MeasureSpec.makeMeasureSpec(var17, 1073741824);
                     var23.measure(var22, var26);
                     var17 = var23.getMeasuredWidth();
                     var20 = var23.getMeasuredHeight();
                     this.updateMeasureCache(var21, var22, var26, var23);
                     this.mFlexContainer.updateViewCache(var21, var23);
                     var15 = var27;
                  } else {
                     var20 = var17;
                     var17 = var16;
                  }

                  var16 = Math.max(var19, var20 + var24.getMarginTop() + var24.getMarginBottom() + this.mFlexContainer.getDecorationLengthCrossAxis(var23));
                  var3.mMainSize += var17 + var24.getMarginLeft() + var24.getMarginRight();
               }

               var3.mCrossSize = Math.max(var3.mCrossSize, var16);
               var19 = var16;
            }
         }

         if (var15 && var14 != var3.mMainSize) {
            this.expandFlexItems(var1, var2, var3, var4, var5, true);
         }
      }

   }

   private int getChildHeightMeasureSpecInternal(int var1, FlexItem var2, int var3) {
      FlexContainer var5 = this.mFlexContainer;
      var3 = var5.getChildHeightMeasureSpec(var1, var5.getPaddingTop() + this.mFlexContainer.getPaddingBottom() + var2.getMarginTop() + var2.getMarginBottom() + var3, var2.getHeight());
      int var4 = MeasureSpec.getSize(var3);
      if (var4 > var2.getMaxHeight()) {
         var1 = MeasureSpec.makeMeasureSpec(var2.getMaxHeight(), MeasureSpec.getMode(var3));
      } else {
         var1 = var3;
         if (var4 < var2.getMinHeight()) {
            var1 = MeasureSpec.makeMeasureSpec(var2.getMinHeight(), MeasureSpec.getMode(var3));
         }
      }

      return var1;
   }

   private int getChildWidthMeasureSpecInternal(int var1, FlexItem var2, int var3) {
      FlexContainer var5 = this.mFlexContainer;
      var3 = var5.getChildWidthMeasureSpec(var1, var5.getPaddingLeft() + this.mFlexContainer.getPaddingRight() + var2.getMarginLeft() + var2.getMarginRight() + var3, var2.getWidth());
      int var4 = MeasureSpec.getSize(var3);
      if (var4 > var2.getMaxWidth()) {
         var1 = MeasureSpec.makeMeasureSpec(var2.getMaxWidth(), MeasureSpec.getMode(var3));
      } else {
         var1 = var3;
         if (var4 < var2.getMinWidth()) {
            var1 = MeasureSpec.makeMeasureSpec(var2.getMinWidth(), MeasureSpec.getMode(var3));
         }
      }

      return var1;
   }

   private int getFlexItemMarginEndCross(FlexItem var1, boolean var2) {
      return var2 ? var1.getMarginBottom() : var1.getMarginRight();
   }

   private int getFlexItemMarginEndMain(FlexItem var1, boolean var2) {
      return var2 ? var1.getMarginRight() : var1.getMarginBottom();
   }

   private int getFlexItemMarginStartCross(FlexItem var1, boolean var2) {
      return var2 ? var1.getMarginTop() : var1.getMarginLeft();
   }

   private int getFlexItemMarginStartMain(FlexItem var1, boolean var2) {
      return var2 ? var1.getMarginLeft() : var1.getMarginTop();
   }

   private int getFlexItemSizeCross(FlexItem var1, boolean var2) {
      return var2 ? var1.getHeight() : var1.getWidth();
   }

   private int getFlexItemSizeMain(FlexItem var1, boolean var2) {
      return var2 ? var1.getWidth() : var1.getHeight();
   }

   private int getPaddingEndCross(boolean var1) {
      return var1 ? this.mFlexContainer.getPaddingBottom() : this.mFlexContainer.getPaddingEnd();
   }

   private int getPaddingEndMain(boolean var1) {
      return var1 ? this.mFlexContainer.getPaddingEnd() : this.mFlexContainer.getPaddingBottom();
   }

   private int getPaddingStartCross(boolean var1) {
      return var1 ? this.mFlexContainer.getPaddingTop() : this.mFlexContainer.getPaddingStart();
   }

   private int getPaddingStartMain(boolean var1) {
      return var1 ? this.mFlexContainer.getPaddingStart() : this.mFlexContainer.getPaddingTop();
   }

   private int getViewMeasuredSizeCross(View var1, boolean var2) {
      return var2 ? var1.getMeasuredHeight() : var1.getMeasuredWidth();
   }

   private int getViewMeasuredSizeMain(View var1, boolean var2) {
      return var2 ? var1.getMeasuredWidth() : var1.getMeasuredHeight();
   }

   private boolean isLastFlexItem(int var1, int var2, FlexLine var3) {
      boolean var4 = true;
      if (var1 != var2 - 1 || var3.getItemCountNotGone() == 0) {
         var4 = false;
      }

      return var4;
   }

   private boolean isWrapRequired(View var1, int var2, int var3, int var4, int var5, FlexItem var6, int var7, int var8, int var9) {
      int var10 = this.mFlexContainer.getFlexWrap();
      boolean var11 = false;
      if (var10 == 0) {
         return false;
      } else if (var6.isWrapBefore()) {
         return true;
      } else if (var2 == 0) {
         return false;
      } else {
         var2 = this.mFlexContainer.getMaxLine();
         if (var2 != -1 && var2 <= var9 + 1) {
            return false;
         } else {
            var7 = this.mFlexContainer.getDecorationLengthMainAxis(var1, var7, var8);
            var2 = var5;
            if (var7 > 0) {
               var2 = var5 + var7;
            }

            if (var3 < var4 + var2) {
               var11 = true;
            }

            return var11;
         }
      }
   }

   private void shrinkFlexItems(int var1, int var2, FlexLine var3, int var4, int var5, boolean var6) {
      int var20 = var3.mMainSize;
      if (!(var3.mTotalFlexShrink <= 0.0F) && var4 <= var3.mMainSize) {
         float var13 = (float)(var3.mMainSize - var4) / var3.mTotalFlexShrink;
         var3.mMainSize = var5 + var3.mDividerLengthInMainSize;
         if (!var6) {
            var3.mCrossSize = Integer.MIN_VALUE;
         }

         int var17 = 0;
         boolean var14 = false;
         int var18 = 0;

         for(float var9 = 0.0F; var17 < var3.mItemCount; ++var17) {
            int var21 = var3.mFirstIndex + var17;
            View var24 = this.mFlexContainer.getReorderedFlexItemAt(var21);
            if (var24 != null && var24.getVisibility() != 8) {
               FlexItem var23 = (FlexItem)var24.getLayoutParams();
               int var15 = this.mFlexContainer.getFlexDirection();
               double var7;
               float var10;
               float var11;
               float var12;
               int var16;
               int var19;
               int var22;
               long[] var25;
               int var26;
               boolean var27;
               if (var15 != 0 && var15 != 1) {
                  var15 = var24.getMeasuredHeight();
                  var25 = this.mMeasuredSizeCache;
                  if (var25 != null) {
                     var15 = this.extractHigherInt(var25[var21]);
                  }

                  var16 = var24.getMeasuredWidth();
                  var25 = this.mMeasuredSizeCache;
                  if (var25 != null) {
                     var16 = this.extractLowerInt(var25[var21]);
                  }

                  if (!this.mChildrenFrozen[var21] && var23.getFlexShrink() > 0.0F) {
                     var12 = (float)var15 - var23.getFlexShrink() * var13;
                     var10 = var9;
                     var11 = var12;
                     if (var17 == var3.mItemCount - 1) {
                        var11 = var12 + var9;
                        var10 = 0.0F;
                     }

                     var19 = Math.round(var11);
                     if (var19 < var23.getMinHeight()) {
                        var15 = var23.getMinHeight();
                        this.mChildrenFrozen[var21] = true;
                        var3.mTotalFlexShrink -= var23.getFlexShrink();
                        var27 = true;
                        var9 = var10;
                     } else {
                        var10 += var11 - (float)var19;
                        var7 = (double)var10;
                        if (var7 > 1.0) {
                           var15 = var19 + 1;
                           var9 = var10 - 1.0F;
                           var27 = var14;
                        } else {
                           var27 = var14;
                           var9 = var10;
                           var15 = var19;
                           if (var7 < -1.0) {
                              var15 = var19 - 1;
                              var9 = var10 + 1.0F;
                              var27 = var14;
                           }
                        }
                     }

                     var26 = this.getChildWidthMeasureSpecInternal(var1, var23, var3.mSumCrossSizeBefore);
                     var22 = MeasureSpec.makeMeasureSpec(var15, 1073741824);
                     var24.measure(var26, var22);
                     var19 = var24.getMeasuredWidth();
                     var15 = var24.getMeasuredHeight();
                     this.updateMeasureCache(var21, var26, var22, var24);
                     this.mFlexContainer.updateViewCache(var21, var24);
                     var14 = var27;
                     var16 = var19;
                  }

                  var16 = Math.max(var18, var16 + var23.getMarginLeft() + var23.getMarginRight() + this.mFlexContainer.getDecorationLengthCrossAxis(var24));
                  var3.mMainSize += var15 + var23.getMarginTop() + var23.getMarginBottom();
                  var15 = var16;
               } else {
                  var15 = var24.getMeasuredWidth();
                  var25 = this.mMeasuredSizeCache;
                  if (var25 != null) {
                     var15 = this.extractLowerInt(var25[var21]);
                  }

                  var16 = var24.getMeasuredHeight();
                  var25 = this.mMeasuredSizeCache;
                  if (var25 != null) {
                     var16 = this.extractHigherInt(var25[var21]);
                  }

                  if (!this.mChildrenFrozen[var21] && var23.getFlexShrink() > 0.0F) {
                     var12 = (float)var15 - var23.getFlexShrink() * var13;
                     var11 = var12;
                     var10 = var9;
                     if (var17 == var3.mItemCount - 1) {
                        var11 = var12 + var9;
                        var10 = 0.0F;
                     }

                     var19 = Math.round(var11);
                     if (var19 < var23.getMinWidth()) {
                        var15 = var23.getMinWidth();
                        this.mChildrenFrozen[var21] = true;
                        var3.mTotalFlexShrink -= var23.getFlexShrink();
                        var27 = true;
                        var9 = var10;
                     } else {
                        var10 += var11 - (float)var19;
                        var7 = (double)var10;
                        if (var7 > 1.0) {
                           var15 = var19 + 1;
                           var9 = var10 - 1.0F;
                           var27 = var14;
                        } else {
                           var27 = var14;
                           var9 = var10;
                           var15 = var19;
                           if (var7 < -1.0) {
                              var15 = var19 - 1;
                              var9 = var10 + 1.0F;
                              var27 = var14;
                           }
                        }
                     }

                     var26 = this.getChildHeightMeasureSpecInternal(var2, var23, var3.mSumCrossSizeBefore);
                     var22 = MeasureSpec.makeMeasureSpec(var15, 1073741824);
                     var24.measure(var22, var26);
                     var15 = var24.getMeasuredWidth();
                     var19 = var24.getMeasuredHeight();
                     this.updateMeasureCache(var21, var22, var26, var24);
                     this.mFlexContainer.updateViewCache(var21, var24);
                     var14 = var27;
                     var16 = var19;
                  }

                  var16 = Math.max(var18, var16 + var23.getMarginTop() + var23.getMarginBottom() + this.mFlexContainer.getDecorationLengthCrossAxis(var24));
                  var3.mMainSize += var15 + var23.getMarginLeft() + var23.getMarginRight();
                  var15 = var16;
               }

               var3.mCrossSize = Math.max(var3.mCrossSize, var15);
               var18 = var15;
            }
         }

         if (var14 && var20 != var3.mMainSize) {
            this.shrinkFlexItems(var1, var2, var3, var4, var5, true);
         }
      }

   }

   private int[] sortOrdersIntoReorderedIndices(int var1, List<Order> var2, SparseIntArray var3) {
      Collections.sort(var2);
      var3.clear();
      int[] var4 = new int[var1];
      Iterator var6 = var2.iterator();

      for(var1 = 0; var6.hasNext(); ++var1) {
         Order var5 = (Order)var6.next();
         var4[var1] = var5.index;
         var3.append(var5.index, var5.order);
      }

      return var4;
   }

   private void stretchViewHorizontally(View var1, int var2, int var3) {
      FlexItem var5 = (FlexItem)var1.getLayoutParams();
      int var4 = Math.min(Math.max(var2 - var5.getMarginLeft() - var5.getMarginRight() - this.mFlexContainer.getDecorationLengthCrossAxis(var1), var5.getMinWidth()), var5.getMaxWidth());
      long[] var6 = this.mMeasuredSizeCache;
      if (var6 != null) {
         var2 = this.extractHigherInt(var6[var3]);
      } else {
         var2 = var1.getMeasuredHeight();
      }

      var2 = MeasureSpec.makeMeasureSpec(var2, 1073741824);
      var4 = MeasureSpec.makeMeasureSpec(var4, 1073741824);
      var1.measure(var4, var2);
      this.updateMeasureCache(var3, var4, var2, var1);
      this.mFlexContainer.updateViewCache(var3, var1);
   }

   private void stretchViewVertically(View var1, int var2, int var3) {
      FlexItem var5 = (FlexItem)var1.getLayoutParams();
      int var4 = Math.min(Math.max(var2 - var5.getMarginTop() - var5.getMarginBottom() - this.mFlexContainer.getDecorationLengthCrossAxis(var1), var5.getMinHeight()), var5.getMaxHeight());
      long[] var6 = this.mMeasuredSizeCache;
      if (var6 != null) {
         var2 = this.extractLowerInt(var6[var3]);
      } else {
         var2 = var1.getMeasuredWidth();
      }

      var2 = MeasureSpec.makeMeasureSpec(var2, 1073741824);
      var4 = MeasureSpec.makeMeasureSpec(var4, 1073741824);
      var1.measure(var2, var4);
      this.updateMeasureCache(var3, var2, var4, var1);
      this.mFlexContainer.updateViewCache(var3, var1);
   }

   private void updateMeasureCache(int var1, int var2, int var3, View var4) {
      long[] var5 = this.mMeasureSpecCache;
      if (var5 != null) {
         var5[var1] = this.makeCombinedLong(var2, var3);
      }

      var5 = this.mMeasuredSizeCache;
      if (var5 != null) {
         var5[var1] = this.makeCombinedLong(var4.getMeasuredWidth(), var4.getMeasuredHeight());
      }

   }

   void calculateFlexLines(FlexLinesResult var1, int var2, int var3, int var4, int var5, int var6, List<FlexLine> var7) {
      int var12 = var3;
      int var13 = var6;
      boolean var25 = this.mFlexContainer.isMainAxisDirectionHorizontal();
      int var15 = MeasureSpec.getMode(var2);
      int var14 = MeasureSpec.getSize(var2);
      if (var7 == null) {
         var7 = new ArrayList();
      }

      var1.mFlexLines = (List)var7;
      boolean var8;
      if (var6 == -1) {
         var8 = true;
      } else {
         var8 = false;
      }

      int var9 = this.getPaddingStartMain(var25);
      int var10 = this.getPaddingEndMain(var25);
      int var23 = this.getPaddingStartCross(var25);
      int var22 = this.getPaddingEndCross(var25);
      FlexLine var28 = new FlexLine();
      var28.mFirstIndex = var5;
      int var16 = var10 + var9;
      var28.mMainSize = var16;
      int var17 = this.mFlexContainer.getFlexItemCount();
      int var19 = 0;
      int var11 = 0;
      int var18 = 0;
      var10 = Integer.MIN_VALUE;
      boolean var35 = var8;
      Object var27 = var7;
      FlexLine var32 = var28;
      int var34 = var19;

      while(true) {
         if (var5 >= var17) {
            var12 = var11;
            break;
         }

         boolean var20;
         label124: {
            View var37 = this.mFlexContainer.getReorderedFlexItemAt(var5);
            if (var37 == null) {
               if (this.isLastFlexItem(var5, var17, var32)) {
                  this.addFlexLine((List)var27, var32, var5, var34);
               }
            } else {
               if (var37.getVisibility() != 8) {
                  if (var37 instanceof CompoundButton) {
                     this.evaluateMinimumSizeForCompoundButton((CompoundButton)var37);
                  }

                  FlexItem var29 = (FlexItem)var37.getLayoutParams();
                  if (var29.getAlignSelf() == 4) {
                     var32.mIndicesAlignSelfStretch.add(var5);
                  }

                  var19 = this.getFlexItemSizeMain(var29, var25);
                  var13 = var19;
                  if (var29.getFlexBasisPercent() != -1.0F) {
                     var13 = var19;
                     if (var15 == 1073741824) {
                        var13 = Math.round((float)var14 * var29.getFlexBasisPercent());
                     }
                  }

                  if (var25) {
                     var13 = this.mFlexContainer.getChildWidthMeasureSpec(var2, var16 + this.getFlexItemMarginStartMain(var29, true) + this.getFlexItemMarginEndMain(var29, true), var13);
                     var12 = this.mFlexContainer.getChildHeightMeasureSpec(var12, var23 + var22 + this.getFlexItemMarginStartCross(var29, true) + this.getFlexItemMarginEndCross(var29, true) + var34, this.getFlexItemSizeCross(var29, true));
                     var37.measure(var13, var12);
                     this.updateMeasureCache(var5, var13, var12, var37);
                  } else {
                     var12 = this.mFlexContainer.getChildWidthMeasureSpec(var12, var23 + var22 + this.getFlexItemMarginStartCross(var29, false) + this.getFlexItemMarginEndCross(var29, false) + var34, this.getFlexItemSizeCross(var29, false));
                     var13 = this.mFlexContainer.getChildHeightMeasureSpec(var2, this.getFlexItemMarginStartMain(var29, false) + var16 + this.getFlexItemMarginEndMain(var29, false), var13);
                     var37.measure(var12, var13);
                     this.updateMeasureCache(var5, var12, var13, var37);
                  }

                  this.mFlexContainer.updateViewCache(var5, var37);
                  this.checkSizeConstraints(var37, var5);
                  var12 = View.combineMeasuredStates(var11, var37.getMeasuredState());
                  int var21 = var32.mMainSize;
                  int var24 = this.getViewMeasuredSizeMain(var37, var25);
                  var11 = this.getFlexItemMarginStartMain(var29, var25);
                  int var36 = this.getFlexItemMarginEndMain(var29, var25);
                  var19 = ((List)var27).size();
                  if (this.isWrapRequired(var37, var15, var14, var21, var36 + var24 + var11, var29, var5, var18, var19)) {
                     if (var32.getItemCountNotGone() > 0) {
                        if (var5 > 0) {
                           var10 = var5 - 1;
                        } else {
                           var10 = 0;
                        }

                        this.addFlexLine((List)var27, var32, var10, var34);
                        var10 = var32.mCrossSize + var34;
                     } else {
                        var10 = var34;
                     }

                     FlexContainer var33;
                     if (var25) {
                        if (var29.getHeight() == -1) {
                           var33 = this.mFlexContainer;
                           var34 = var33.getChildHeightMeasureSpec(var3, var33.getPaddingTop() + this.mFlexContainer.getPaddingBottom() + var29.getMarginTop() + var29.getMarginBottom() + var10, var29.getHeight());
                           var37.measure(var13, var34);
                           this.checkSizeConstraints(var37, var5);
                        }
                     } else if (var29.getWidth() == -1) {
                        var33 = this.mFlexContainer;
                        var37.measure(var33.getChildWidthMeasureSpec(var3, var33.getPaddingLeft() + this.mFlexContainer.getPaddingRight() + var29.getMarginLeft() + var29.getMarginRight() + var10, var29.getWidth()), var13);
                        this.checkSizeConstraints(var37, var5);
                     }

                     var32 = new FlexLine();
                     var32.mItemCount = 1;
                     var32.mMainSize = var16;
                     var32.mFirstIndex = var5;
                     var34 = 0;
                     var11 = Integer.MIN_VALUE;
                  } else {
                     ++var32.mItemCount;
                     ++var18;
                     var13 = var34;
                     var11 = var10;
                     var34 = var18;
                     var10 = var13;
                  }

                  var19 = var5;
                  boolean var26 = var32.mAnyItemsHaveFlexGrow;
                  boolean var31;
                  if (var29.getFlexGrow() != 0.0F) {
                     var31 = true;
                  } else {
                     var31 = false;
                  }

                  var32.mAnyItemsHaveFlexGrow = var26 | var31;
                  var26 = var32.mAnyItemsHaveFlexShrink;
                  if (var29.getFlexShrink() != 0.0F) {
                     var31 = true;
                  } else {
                     var31 = false;
                  }

                  var32.mAnyItemsHaveFlexShrink = var26 | var31;
                  int[] var30 = this.mIndexToFlexLine;
                  if (var30 != null) {
                     var30[var5] = ((List)var27).size();
                  }

                  var32.mMainSize += this.getViewMeasuredSizeMain(var37, var25) + this.getFlexItemMarginStartMain(var29, var25) + this.getFlexItemMarginEndMain(var29, var25);
                  var32.mTotalFlexGrow += var29.getFlexGrow();
                  var32.mTotalFlexShrink += var29.getFlexShrink();
                  this.mFlexContainer.onNewFlexItemAdded(var37, var5, var34, var32);
                  var18 = Math.max(var11, this.getViewMeasuredSizeCross(var37, var25) + this.getFlexItemMarginStartCross(var29, var25) + this.getFlexItemMarginEndCross(var29, var25) + this.mFlexContainer.getDecorationLengthCrossAxis(var37));
                  var32.mCrossSize = Math.max(var32.mCrossSize, var18);
                  if (var25) {
                     if (this.mFlexContainer.getFlexWrap() != 2) {
                        var32.mMaxBaseline = Math.max(var32.mMaxBaseline, var37.getBaseline() + var29.getMarginTop());
                     } else {
                        var32.mMaxBaseline = Math.max(var32.mMaxBaseline, var37.getMeasuredHeight() - var37.getBaseline() + var29.getMarginBottom());
                     }
                  }

                  var11 = var10;
                  if (this.isLastFlexItem(var5, var17, var32)) {
                     this.addFlexLine((List)var27, var32, var5, var10);
                     var11 = var10 + var32.mCrossSize;
                  }

                  if (var6 != -1 && ((List)var27).size() > 0 && ((FlexLine)((List)var27).get(((List)var27).size() - 1)).mLastIndex >= var6 && var5 >= var6 && !var35) {
                     var9 = -var32.getCrossSize();
                     var31 = true;
                  } else {
                     var31 = var35;
                     var9 = var11;
                  }

                  if (var9 > var4 && var31) {
                     break;
                  }

                  var10 = var18;
                  var18 = var34;
                  var11 = var12;
                  var20 = var31;
                  var5 = var6;
                  var34 = var3;
                  var12 = var9;
                  break label124;
               }

               ++var32.mGoneItemCount;
               ++var32.mItemCount;
               if (this.isLastFlexItem(var5, var17, var32)) {
                  this.addFlexLine((List)var27, var32, var5, var34);
               }
            }

            var19 = var12;
            var12 = var34;
            var34 = var19;
            var19 = var5;
            var5 = var13;
            var20 = var35;
         }

         ++var19;
         var9 = var34;
         var13 = var5;
         var34 = var12;
         var5 = var19;
         var12 = var9;
         var35 = var20;
      }

      var1.mChildState = var12;
   }

   void calculateHorizontalFlexLines(FlexLinesResult var1, int var2, int var3) {
      this.calculateFlexLines(var1, var2, var3, Integer.MAX_VALUE, 0, -1, (List)null);
   }

   void calculateHorizontalFlexLines(FlexLinesResult var1, int var2, int var3, int var4, int var5, List<FlexLine> var6) {
      this.calculateFlexLines(var1, var2, var3, var4, var5, -1, var6);
   }

   void calculateHorizontalFlexLinesToIndex(FlexLinesResult var1, int var2, int var3, int var4, int var5, List<FlexLine> var6) {
      this.calculateFlexLines(var1, var2, var3, var4, 0, var5, var6);
   }

   void calculateVerticalFlexLines(FlexLinesResult var1, int var2, int var3) {
      this.calculateFlexLines(var1, var3, var2, Integer.MAX_VALUE, 0, -1, (List)null);
   }

   void calculateVerticalFlexLines(FlexLinesResult var1, int var2, int var3, int var4, int var5, List<FlexLine> var6) {
      this.calculateFlexLines(var1, var3, var2, var4, var5, -1, var6);
   }

   void calculateVerticalFlexLinesToIndex(FlexLinesResult var1, int var2, int var3, int var4, int var5, List<FlexLine> var6) {
      this.calculateFlexLines(var1, var3, var2, var4, 0, var5, var6);
   }

   void clearFlexLines(List<FlexLine> var1, int var2) {
      int var4 = this.mIndexToFlexLine[var2];
      int var3 = var4;
      if (var4 == -1) {
         var3 = 0;
      }

      if (var1.size() > var3) {
         var1.subList(var3, var1.size()).clear();
      }

      int[] var5 = this.mIndexToFlexLine;
      var3 = var5.length - 1;
      if (var2 > var3) {
         Arrays.fill(var5, -1);
      } else {
         Arrays.fill(var5, var2, var3, -1);
      }

      long[] var6 = this.mMeasureSpecCache;
      var3 = var6.length - 1;
      if (var2 > var3) {
         Arrays.fill(var6, 0L);
      } else {
         Arrays.fill(var6, var2, var3, 0L);
      }

   }

   int[] createReorderedIndices(SparseIntArray var1) {
      int var2 = this.mFlexContainer.getFlexItemCount();
      return this.sortOrdersIntoReorderedIndices(var2, this.createOrders(var2), var1);
   }

   int[] createReorderedIndices(View var1, int var2, ViewGroup.LayoutParams var3, SparseIntArray var4) {
      int var5 = this.mFlexContainer.getFlexItemCount();
      List var7 = this.createOrders(var5);
      Order var6 = new Order();
      if (var1 != null && var3 instanceof FlexItem) {
         var6.order = ((FlexItem)var3).getOrder();
      } else {
         var6.order = 1;
      }

      if (var2 != -1 && var2 != var5) {
         if (var2 < this.mFlexContainer.getFlexItemCount()) {
            for(var6.index = var2; var2 < var5; ++var2) {
               Order var8 = (Order)var7.get(var2);
               ++var8.index;
            }
         } else {
            var6.index = var5;
         }
      } else {
         var6.index = var5;
      }

      var7.add(var6);
      return this.sortOrdersIntoReorderedIndices(var5 + 1, var7, var4);
   }

   void determineCrossSize(int var1, int var2, int var3) {
      int var9 = this.mFlexContainer.getFlexDirection();
      if (var9 != 0 && var9 != 1) {
         if (var9 != 2 && var9 != 3) {
            StringBuilder var18 = new StringBuilder();
            var18.append("Invalid flex direction: ");
            var18.append(var9);
            throw new IllegalArgumentException(var18.toString());
         }

         var9 = MeasureSpec.getMode(var1);
         var1 = MeasureSpec.getSize(var1);
      } else {
         var1 = MeasureSpec.getMode(var2);
         var2 = MeasureSpec.getSize(var2);
         var9 = var1;
         var1 = var2;
      }

      List var12 = this.mFlexContainer.getFlexLinesInternal();
      if (var9 == 1073741824) {
         int var10 = this.mFlexContainer.getSumOfCrossSize() + var3;
         int var11 = var12.size();
         byte var16 = 0;
         var2 = 0;
         if (var11 == 1) {
            ((FlexLine)var12.get(0)).mCrossSize = var1 - var3;
         } else if (var12.size() >= 2) {
            var3 = this.mFlexContainer.getAlignContent();
            FlexLine var13;
            if (var3 != 1) {
               if (var3 != 2) {
                  float var4;
                  float var5;
                  float var6;
                  ArrayList var14;
                  if (var3 != 3) {
                     if (var3 != 4) {
                        if (var3 == 5 && var10 < var1) {
                           float var8 = (float)(var1 - var10) / (float)var12.size();
                           var9 = var12.size();

                           for(var4 = 0.0F; var2 < var9; ++var2) {
                              var13 = (FlexLine)var12.get(var2);
                              float var7 = (float)var13.mCrossSize + var8;
                              var6 = var7;
                              var5 = var4;
                              if (var2 == var12.size() - 1) {
                                 var6 = var7 + var4;
                                 var5 = 0.0F;
                              }

                              var3 = Math.round(var6);
                              var5 += var6 - (float)var3;
                              if (var5 > 1.0F) {
                                 var1 = var3 + 1;
                                 var4 = var5 - 1.0F;
                              } else {
                                 var1 = var3;
                                 var4 = var5;
                                 if (var5 < -1.0F) {
                                    var1 = var3 - 1;
                                    var4 = var5 + 1.0F;
                                 }
                              }

                              var13.mCrossSize = var1;
                           }
                        }
                     } else if (var10 >= var1) {
                        this.mFlexContainer.setFlexLines(this.constructFlexLinesForAlignContentCenter(var12, var1, var10));
                     } else {
                        var1 = (var1 - var10) / (var12.size() * 2);
                        var14 = new ArrayList();
                        var13 = new FlexLine();
                        var13.mCrossSize = var1;
                        Iterator var15 = var12.iterator();

                        while(var15.hasNext()) {
                           FlexLine var17 = (FlexLine)var15.next();
                           var14.add(var13);
                           var14.add(var17);
                           var14.add(var13);
                        }

                        this.mFlexContainer.setFlexLines(var14);
                     }
                  } else if (var10 < var1) {
                     var6 = (float)(var1 - var10) / (float)(var12.size() - 1);
                     var14 = new ArrayList();
                     var2 = var12.size();
                     var4 = 0.0F;

                     for(var1 = var16; var1 < var2; var4 = var5) {
                        var14.add((FlexLine)var12.get(var1));
                        var5 = var4;
                        if (var1 != var12.size() - 1) {
                           var13 = new FlexLine();
                           if (var1 == var12.size() - 2) {
                              var13.mCrossSize = Math.round(var4 + var6);
                              var4 = 0.0F;
                           } else {
                              var13.mCrossSize = Math.round(var6);
                           }

                           var5 = var4 + (var6 - (float)var13.mCrossSize);
                           if (var5 > 1.0F) {
                              ++var13.mCrossSize;
                              var4 = var5 - 1.0F;
                           } else {
                              var4 = var5;
                              if (var5 < -1.0F) {
                                 --var13.mCrossSize;
                                 var4 = var5 + 1.0F;
                              }
                           }

                           var14.add(var13);
                           var5 = var4;
                        }

                        ++var1;
                     }

                     this.mFlexContainer.setFlexLines(var14);
                  }
               } else {
                  this.mFlexContainer.setFlexLines(this.constructFlexLinesForAlignContentCenter(var12, var1, var10));
               }
            } else {
               var13 = new FlexLine();
               var13.mCrossSize = var1 - var10;
               var12.add(0, var13);
            }
         }
      }

   }

   void determineMainSize(int var1, int var2) {
      this.determineMainSize(var1, var2, 0);
   }

   void determineMainSize(int var1, int var2, int var3) {
      this.ensureChildrenFrozen(this.mFlexContainer.getFlexItemCount());
      if (var3 < this.mFlexContainer.getFlexItemCount()) {
         int var4 = this.mFlexContainer.getFlexDirection();
         int var5 = this.mFlexContainer.getFlexDirection();
         int var6;
         int var7;
         if (var5 != 0 && var5 != 1) {
            if (var5 != 2 && var5 != 3) {
               StringBuilder var11 = new StringBuilder();
               var11.append("Invalid flex direction: ");
               var11.append(var4);
               throw new IllegalArgumentException(var11.toString());
            }

            var5 = MeasureSpec.getMode(var2);
            var4 = MeasureSpec.getSize(var2);
            if (var5 != 1073741824) {
               var4 = this.mFlexContainer.getLargestMainSize();
            }

            var6 = this.mFlexContainer.getPaddingTop();
            var7 = this.mFlexContainer.getPaddingBottom();
            var5 = var4;
         } else {
            var5 = MeasureSpec.getMode(var1);
            var4 = MeasureSpec.getSize(var1);
            var6 = this.mFlexContainer.getLargestMainSize();
            if (var5 != 1073741824) {
               var4 = Math.min(var6, var4);
            }

            var6 = this.mFlexContainer.getPaddingLeft();
            var7 = this.mFlexContainer.getPaddingRight();
            var5 = var4;
         }

         var6 += var7;
         var4 = 0;
         int[] var8 = this.mIndexToFlexLine;
         if (var8 != null) {
            var4 = var8[var3];
         }

         List var10 = this.mFlexContainer.getFlexLinesInternal();

         for(var3 = var10.size(); var4 < var3; ++var4) {
            FlexLine var9 = (FlexLine)var10.get(var4);
            if (var9.mMainSize < var5 && var9.mAnyItemsHaveFlexGrow) {
               this.expandFlexItems(var1, var2, var9, var5, var6, false);
            } else if (var9.mMainSize > var5 && var9.mAnyItemsHaveFlexShrink) {
               this.shrinkFlexItems(var1, var2, var9, var5, var6, false);
            }
         }

      }
   }

   void ensureIndexToFlexLine(int var1) {
      int[] var2 = this.mIndexToFlexLine;
      if (var2 == null) {
         this.mIndexToFlexLine = new int[Math.max(var1, 10)];
      } else if (var2.length < var1) {
         var1 = Math.max(var2.length * 2, var1);
         this.mIndexToFlexLine = Arrays.copyOf(this.mIndexToFlexLine, var1);
      }

   }

   void ensureMeasureSpecCache(int var1) {
      long[] var2 = this.mMeasureSpecCache;
      if (var2 == null) {
         this.mMeasureSpecCache = new long[Math.max(var1, 10)];
      } else if (var2.length < var1) {
         var1 = Math.max(var2.length * 2, var1);
         this.mMeasureSpecCache = Arrays.copyOf(this.mMeasureSpecCache, var1);
      }

   }

   void ensureMeasuredSizeCache(int var1) {
      long[] var2 = this.mMeasuredSizeCache;
      if (var2 == null) {
         this.mMeasuredSizeCache = new long[Math.max(var1, 10)];
      } else if (var2.length < var1) {
         var1 = Math.max(var2.length * 2, var1);
         this.mMeasuredSizeCache = Arrays.copyOf(this.mMeasuredSizeCache, var1);
      }

   }

   int extractHigherInt(long var1) {
      return (int)(var1 >> 32);
   }

   int extractLowerInt(long var1) {
      return (int)var1;
   }

   boolean isOrderChangedFromLastMeasurement(SparseIntArray var1) {
      int var3 = this.mFlexContainer.getFlexItemCount();
      if (var1.size() != var3) {
         return true;
      } else {
         for(int var2 = 0; var2 < var3; ++var2) {
            View var4 = this.mFlexContainer.getFlexItemAt(var2);
            if (var4 != null && ((FlexItem)var4.getLayoutParams()).getOrder() != var1.get(var2)) {
               return true;
            }
         }

         return false;
      }
   }

   void layoutSingleChildHorizontal(View var1, FlexLine var2, int var3, int var4, int var5, int var6) {
      FlexItem var9 = (FlexItem)var1.getLayoutParams();
      int var7 = this.mFlexContainer.getAlignItems();
      if (var9.getAlignSelf() != -1) {
         var7 = var9.getAlignSelf();
      }

      int var8 = var2.mCrossSize;
      if (var7 != 0) {
         if (var7 == 1) {
            if (this.mFlexContainer.getFlexWrap() != 2) {
               var4 += var8;
               var1.layout(var3, var4 - var1.getMeasuredHeight() - var9.getMarginBottom(), var5, var4 - var9.getMarginBottom());
            } else {
               var1.layout(var3, var4 - var8 + var1.getMeasuredHeight() + var9.getMarginTop(), var5, var6 - var8 + var1.getMeasuredHeight() + var9.getMarginTop());
            }

            return;
         }

         if (var7 == 2) {
            var6 = (var8 - var1.getMeasuredHeight() + var9.getMarginTop() - var9.getMarginBottom()) / 2;
            if (this.mFlexContainer.getFlexWrap() != 2) {
               var4 += var6;
               var1.layout(var3, var4, var5, var1.getMeasuredHeight() + var4);
            } else {
               var4 -= var6;
               var1.layout(var3, var4, var5, var1.getMeasuredHeight() + var4);
            }

            return;
         }

         if (var7 == 3) {
            if (this.mFlexContainer.getFlexWrap() != 2) {
               var7 = Math.max(var2.mMaxBaseline - var1.getBaseline(), var9.getMarginTop());
               var1.layout(var3, var4 + var7, var5, var6 + var7);
            } else {
               var7 = Math.max(var2.mMaxBaseline - var1.getMeasuredHeight() + var1.getBaseline(), var9.getMarginBottom());
               var1.layout(var3, var4 - var7, var5, var6 - var7);
            }

            return;
         }

         if (var7 != 4) {
            return;
         }
      }

      if (this.mFlexContainer.getFlexWrap() != 2) {
         var1.layout(var3, var4 + var9.getMarginTop(), var5, var6 + var9.getMarginTop());
      } else {
         var1.layout(var3, var4 - var9.getMarginBottom(), var5, var6 - var9.getMarginBottom());
      }

   }

   void layoutSingleChildVertical(View var1, FlexLine var2, boolean var3, int var4, int var5, int var6, int var7) {
      FlexItem var10 = (FlexItem)var1.getLayoutParams();
      int var8 = this.mFlexContainer.getAlignItems();
      if (var10.getAlignSelf() != -1) {
         var8 = var10.getAlignSelf();
      }

      int var9 = var2.mCrossSize;
      if (var8 != 0) {
         if (var8 == 1) {
            if (!var3) {
               var1.layout(var4 + var9 - var1.getMeasuredWidth() - var10.getMarginRight(), var5, var6 + var9 - var1.getMeasuredWidth() - var10.getMarginRight(), var7);
            } else {
               var1.layout(var4 - var9 + var1.getMeasuredWidth() + var10.getMarginLeft(), var5, var6 - var9 + var1.getMeasuredWidth() + var10.getMarginLeft(), var7);
            }

            return;
         }

         if (var8 == 2) {
            ViewGroup.MarginLayoutParams var11 = (ViewGroup.MarginLayoutParams)var1.getLayoutParams();
            var8 = (var9 - var1.getMeasuredWidth() + MarginLayoutParamsCompat.getMarginStart(var11) - MarginLayoutParamsCompat.getMarginEnd(var11)) / 2;
            if (!var3) {
               var1.layout(var4 + var8, var5, var6 + var8, var7);
            } else {
               var1.layout(var4 - var8, var5, var6 - var8, var7);
            }

            return;
         }

         if (var8 != 3 && var8 != 4) {
            return;
         }
      }

      if (!var3) {
         var1.layout(var4 + var10.getMarginLeft(), var5, var6 + var10.getMarginLeft(), var7);
      } else {
         var1.layout(var4 - var10.getMarginRight(), var5, var6 - var10.getMarginRight(), var7);
      }

   }

   long makeCombinedLong(int var1, int var2) {
      long var3 = (long)var2;
      return (long)var1 & 4294967295L | var3 << 32;
   }

   void stretchViews() {
      this.stretchViews(0);
   }

   void stretchViews(int var1) {
      if (var1 < this.mFlexContainer.getFlexItemCount()) {
         int var3 = this.mFlexContainer.getFlexDirection();
         View var9;
         StringBuilder var13;
         if (this.mFlexContainer.getAlignItems() == 4) {
            int[] var7 = this.mIndexToFlexLine;
            if (var7 != null) {
               var1 = var7[var1];
            } else {
               var1 = 0;
            }

            List var12 = this.mFlexContainer.getFlexLinesInternal();

            for(int var4 = var12.size(); var1 < var4; ++var1) {
               FlexLine var8 = (FlexLine)var12.get(var1);
               int var5 = var8.mItemCount;

               for(int var2 = 0; var2 < var5; ++var2) {
                  int var6 = var8.mFirstIndex + var2;
                  if (var2 < this.mFlexContainer.getFlexItemCount()) {
                     var9 = this.mFlexContainer.getReorderedFlexItemAt(var6);
                     if (var9 != null && var9.getVisibility() != 8) {
                        FlexItem var10 = (FlexItem)var9.getLayoutParams();
                        if (var10.getAlignSelf() == -1 || var10.getAlignSelf() == 4) {
                           if (var3 != 0 && var3 != 1) {
                              if (var3 != 2 && var3 != 3) {
                                 var13 = new StringBuilder();
                                 var13.append("Invalid flex direction: ");
                                 var13.append(var3);
                                 throw new IllegalArgumentException(var13.toString());
                              }

                              this.stretchViewHorizontally(var9, var8.mCrossSize, var6);
                           } else {
                              this.stretchViewVertically(var9, var8.mCrossSize, var6);
                           }
                        }
                     }
                  }
               }
            }
         } else {
            Iterator var15 = this.mFlexContainer.getFlexLinesInternal().iterator();

            label68:
            while(var15.hasNext()) {
               FlexLine var11 = (FlexLine)var15.next();
               Iterator var16 = var11.mIndicesAlignSelfStretch.iterator();

               while(true) {
                  while(true) {
                     if (!var16.hasNext()) {
                        continue label68;
                     }

                     Integer var14 = (Integer)var16.next();
                     var9 = this.mFlexContainer.getReorderedFlexItemAt(var14);
                     if (var3 != 0 && var3 != 1) {
                        if (var3 != 2 && var3 != 3) {
                           var13 = new StringBuilder();
                           var13.append("Invalid flex direction: ");
                           var13.append(var3);
                           throw new IllegalArgumentException(var13.toString());
                        }

                        this.stretchViewHorizontally(var9, var11.mCrossSize, var14);
                     } else {
                        this.stretchViewVertically(var9, var11.mCrossSize, var14);
                     }
                  }
               }
            }
         }

      }
   }

   static class FlexLinesResult {
      int mChildState;
      List<FlexLine> mFlexLines;

      void reset() {
         this.mFlexLines = null;
         this.mChildState = 0;
      }
   }

   private static class Order implements Comparable<Order> {
      int index;
      int order;

      private Order() {
      }

      // $FF: synthetic method
      Order(Object var1) {
         this();
      }

      public int compareTo(Order var1) {
         int var2 = this.order;
         int var3 = var1.order;
         return var2 != var3 ? var2 - var3 : this.index - var1.index;
      }

      public String toString() {
         StringBuilder var1 = new StringBuilder();
         var1.append("Order{order=");
         var1.append(this.order);
         var1.append(", index=");
         var1.append(this.index);
         var1.append('}');
         return var1.toString();
      }
   }
}
