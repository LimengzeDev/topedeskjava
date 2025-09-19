package androidx.constraintlayout.solver.widgets;

import java.util.ArrayList;

public class ChainHead {
   private boolean mDefined;
   protected ConstraintWidget mFirst;
   protected ConstraintWidget mFirstMatchConstraintWidget;
   protected ConstraintWidget mFirstVisibleWidget;
   protected boolean mHasComplexMatchWeights;
   protected boolean mHasDefinedWeights;
   protected boolean mHasRatio;
   protected boolean mHasUndefinedWeights;
   protected ConstraintWidget mHead;
   private boolean mIsRtl = false;
   protected ConstraintWidget mLast;
   protected ConstraintWidget mLastMatchConstraintWidget;
   protected ConstraintWidget mLastVisibleWidget;
   boolean mOptimizable;
   private int mOrientation;
   int mTotalMargins;
   int mTotalSize;
   protected float mTotalWeight = 0.0F;
   int mVisibleWidgets;
   protected ArrayList<ConstraintWidget> mWeightedMatchConstraintsWidgets;
   protected int mWidgetsCount;
   protected int mWidgetsMatchCount;

   public ChainHead(ConstraintWidget var1, int var2, boolean var3) {
      this.mFirst = var1;
      this.mOrientation = var2;
      this.mIsRtl = var3;
   }

   private void defineChainProperties() {
      int var3 = this.mOrientation * 2;
      ConstraintWidget var7 = this.mFirst;
      boolean var6 = true;
      this.mOptimizable = true;
      ConstraintWidget var8 = var7;

      ConstraintWidget var9;
      for(boolean var2 = false; !var2; var8 = var9) {
         ++this.mWidgetsCount;
         ConstraintWidget[] var10 = var7.mNextChainWidget;
         int var4 = this.mOrientation;
         var9 = null;
         var10[var4] = null;
         var7.mListNextMatchConstraintsWidget[this.mOrientation] = null;
         ConstraintWidget var12;
         if (var7.getVisibility() != 8) {
            ++this.mVisibleWidgets;
            if (var7.getDimensionBehaviour(this.mOrientation) != ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
               this.mTotalSize += var7.getLength(this.mOrientation);
            }

            int var5 = this.mTotalSize + var7.mListAnchors[var3].getMargin();
            this.mTotalSize = var5;
            ConstraintAnchor[] var11 = var7.mListAnchors;
            var4 = var3 + 1;
            this.mTotalSize = var5 + var11[var4].getMargin();
            var5 = this.mTotalMargins + var7.mListAnchors[var3].getMargin();
            this.mTotalMargins = var5;
            this.mTotalMargins = var5 + var7.mListAnchors[var4].getMargin();
            if (this.mFirstVisibleWidget == null) {
               this.mFirstVisibleWidget = var7;
            }

            this.mLastVisibleWidget = var7;
            if (var7.mListDimensionBehaviors[this.mOrientation] == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
               if (var7.mResolvedMatchConstraintDefault[this.mOrientation] == 0 || var7.mResolvedMatchConstraintDefault[this.mOrientation] == 3 || var7.mResolvedMatchConstraintDefault[this.mOrientation] == 2) {
                  ++this.mWidgetsMatchCount;
                  float var1 = var7.mWeight[this.mOrientation];
                  if (var1 > 0.0F) {
                     this.mTotalWeight += var7.mWeight[this.mOrientation];
                  }

                  if (isMatchConstraintEqualityCandidate(var7, this.mOrientation)) {
                     if (var1 < 0.0F) {
                        this.mHasUndefinedWeights = true;
                     } else {
                        this.mHasDefinedWeights = true;
                     }

                     if (this.mWeightedMatchConstraintsWidgets == null) {
                        this.mWeightedMatchConstraintsWidgets = new ArrayList();
                     }

                     this.mWeightedMatchConstraintsWidgets.add(var7);
                  }

                  if (this.mFirstMatchConstraintWidget == null) {
                     this.mFirstMatchConstraintWidget = var7;
                  }

                  var12 = this.mLastMatchConstraintWidget;
                  if (var12 != null) {
                     var12.mListNextMatchConstraintsWidget[this.mOrientation] = var7;
                  }

                  this.mLastMatchConstraintWidget = var7;
               }

               if (this.mOrientation == 0) {
                  if (var7.mMatchConstraintDefaultWidth != 0) {
                     this.mOptimizable = false;
                  } else if (var7.mMatchConstraintMinWidth != 0 || var7.mMatchConstraintMaxWidth != 0) {
                     this.mOptimizable = false;
                  }
               } else if (var7.mMatchConstraintDefaultHeight != 0) {
                  this.mOptimizable = false;
               } else if (var7.mMatchConstraintMinHeight != 0 || var7.mMatchConstraintMaxHeight != 0) {
                  this.mOptimizable = false;
               }

               if (var7.mDimensionRatio != 0.0F) {
                  this.mOptimizable = false;
                  this.mHasRatio = true;
               }
            }
         }

         if (var8 != var7) {
            var8.mNextChainWidget[this.mOrientation] = var7;
         }

         ConstraintAnchor var13 = var7.mListAnchors[var3 + 1].mTarget;
         var8 = var9;
         if (var13 != null) {
            var12 = var13.mOwner;
            var8 = var9;
            if (var12.mListAnchors[var3].mTarget != null) {
               if (var12.mListAnchors[var3].mTarget.mOwner != var7) {
                  var8 = var9;
               } else {
                  var8 = var12;
               }
            }
         }

         if (var8 == null) {
            var8 = var7;
            var2 = true;
         }

         var9 = var7;
         var7 = var8;
      }

      var8 = this.mFirstVisibleWidget;
      if (var8 != null) {
         this.mTotalSize -= var8.mListAnchors[var3].getMargin();
      }

      var8 = this.mLastVisibleWidget;
      if (var8 != null) {
         this.mTotalSize -= var8.mListAnchors[var3 + 1].getMargin();
      }

      this.mLast = var7;
      if (this.mOrientation == 0 && this.mIsRtl) {
         this.mHead = var7;
      } else {
         this.mHead = this.mFirst;
      }

      if (!this.mHasDefinedWeights || !this.mHasUndefinedWeights) {
         var6 = false;
      }

      this.mHasComplexMatchWeights = var6;
   }

   private static boolean isMatchConstraintEqualityCandidate(ConstraintWidget var0, int var1) {
      boolean var2;
      if (var0.getVisibility() == 8 || var0.mListDimensionBehaviors[var1] != ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT || var0.mResolvedMatchConstraintDefault[var1] != 0 && var0.mResolvedMatchConstraintDefault[var1] != 3) {
         var2 = false;
      } else {
         var2 = true;
      }

      return var2;
   }

   public void define() {
      if (!this.mDefined) {
         this.defineChainProperties();
      }

      this.mDefined = true;
   }

   public ConstraintWidget getFirst() {
      return this.mFirst;
   }

   public ConstraintWidget getFirstMatchConstraintWidget() {
      return this.mFirstMatchConstraintWidget;
   }

   public ConstraintWidget getFirstVisibleWidget() {
      return this.mFirstVisibleWidget;
   }

   public ConstraintWidget getHead() {
      return this.mHead;
   }

   public ConstraintWidget getLast() {
      return this.mLast;
   }

   public ConstraintWidget getLastMatchConstraintWidget() {
      return this.mLastMatchConstraintWidget;
   }

   public ConstraintWidget getLastVisibleWidget() {
      return this.mLastVisibleWidget;
   }

   public float getTotalWeight() {
      return this.mTotalWeight;
   }
}
