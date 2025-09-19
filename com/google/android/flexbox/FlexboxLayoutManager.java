package com.google.android.flexbox;

import android.content.Context;
import android.graphics.PointF;
import android.graphics.Rect;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.View.MeasureSpec;
import androidx.recyclerview.widget.LinearSmoothScroller;
import androidx.recyclerview.widget.OrientationHelper;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

public class FlexboxLayoutManager extends RecyclerView.LayoutManager implements FlexContainer, RecyclerView.SmoothScroller.ScrollVectorProvider {
   static final boolean $assertionsDisabled = false;
   private static final boolean DEBUG = false;
   private static final String TAG = "FlexboxLayoutManager";
   private static final Rect TEMP_RECT = new Rect();
   private int mAlignItems;
   private AnchorInfo mAnchorInfo;
   private final Context mContext;
   private int mDirtyPosition;
   private int mFlexDirection;
   private List<FlexLine> mFlexLines;
   private FlexboxHelper.FlexLinesResult mFlexLinesResult;
   private int mFlexWrap;
   private final FlexboxHelper mFlexboxHelper;
   private boolean mFromBottomToTop;
   private boolean mIsRtl;
   private int mJustifyContent;
   private int mLastHeight;
   private int mLastWidth;
   private LayoutState mLayoutState;
   private int mMaxLine;
   private OrientationHelper mOrientationHelper;
   private View mParent;
   private SavedState mPendingSavedState;
   private int mPendingScrollPosition;
   private int mPendingScrollPositionOffset;
   private boolean mRecycleChildrenOnDetach;
   private RecyclerView.Recycler mRecycler;
   private RecyclerView.State mState;
   private OrientationHelper mSubOrientationHelper;
   private SparseArray<View> mViewCache;

   public FlexboxLayoutManager(Context var1) {
      this(var1, 0, 1);
   }

   public FlexboxLayoutManager(Context var1, int var2) {
      this(var1, var2, 1);
   }

   public FlexboxLayoutManager(Context var1, int var2, int var3) {
      this.mMaxLine = -1;
      this.mFlexLines = new ArrayList();
      this.mFlexboxHelper = new FlexboxHelper(this);
      this.mAnchorInfo = new AnchorInfo(this);
      this.mPendingScrollPosition = -1;
      this.mPendingScrollPositionOffset = Integer.MIN_VALUE;
      this.mLastWidth = Integer.MIN_VALUE;
      this.mLastHeight = Integer.MIN_VALUE;
      this.mViewCache = new SparseArray();
      this.mDirtyPosition = -1;
      this.mFlexLinesResult = new FlexboxHelper.FlexLinesResult();
      this.setFlexDirection(var2);
      this.setFlexWrap(var3);
      this.setAlignItems(4);
      this.mContext = var1;
   }

   public FlexboxLayoutManager(Context var1, AttributeSet var2, int var3, int var4) {
      this.mMaxLine = -1;
      this.mFlexLines = new ArrayList();
      this.mFlexboxHelper = new FlexboxHelper(this);
      this.mAnchorInfo = new AnchorInfo(this);
      this.mPendingScrollPosition = -1;
      this.mPendingScrollPositionOffset = Integer.MIN_VALUE;
      this.mLastWidth = Integer.MIN_VALUE;
      this.mLastHeight = Integer.MIN_VALUE;
      this.mViewCache = new SparseArray();
      this.mDirtyPosition = -1;
      this.mFlexLinesResult = new FlexboxHelper.FlexLinesResult();
      RecyclerView.LayoutManager.Properties var5 = getProperties(var1, var2, var3, var4);
      var3 = var5.orientation;
      if (var3 != 0) {
         if (var3 == 1) {
            if (var5.reverseLayout) {
               this.setFlexDirection(3);
            } else {
               this.setFlexDirection(2);
            }
         }
      } else if (var5.reverseLayout) {
         this.setFlexDirection(1);
      } else {
         this.setFlexDirection(0);
      }

      this.setFlexWrap(1);
      this.setAlignItems(4);
      this.mContext = var1;
   }

   private boolean canViewBeRecycledFromEnd(View var1, int var2) {
      boolean var5 = this.isMainAxisDirectionHorizontal();
      boolean var4 = true;
      boolean var3 = true;
      if (!var5 && this.mIsRtl) {
         if (this.mOrientationHelper.getDecoratedEnd(var1) > var2) {
            var3 = false;
         }

         return var3;
      } else {
         if (this.mOrientationHelper.getDecoratedStart(var1) >= this.mOrientationHelper.getEnd() - var2) {
            var3 = var4;
         } else {
            var3 = false;
         }

         return var3;
      }
   }

   private boolean canViewBeRecycledFromStart(View var1, int var2) {
      boolean var5 = this.isMainAxisDirectionHorizontal();
      boolean var3 = true;
      boolean var4 = true;
      if (!var5 && this.mIsRtl) {
         if (this.mOrientationHelper.getEnd() - this.mOrientationHelper.getDecoratedStart(var1) <= var2) {
            var3 = var4;
         } else {
            var3 = false;
         }

         return var3;
      } else {
         if (this.mOrientationHelper.getDecoratedEnd(var1) > var2) {
            var3 = false;
         }

         return var3;
      }
   }

   private void clearFlexLines() {
      this.mFlexLines.clear();
      this.mAnchorInfo.reset();
      this.mAnchorInfo.mPerpendicularCoordinate = 0;
   }

   private int computeScrollExtent(RecyclerView.State var1) {
      if (this.getChildCount() == 0) {
         return 0;
      } else {
         int var2 = var1.getItemCount();
         this.ensureOrientationHelper();
         View var4 = this.findFirstReferenceChild(var2);
         View var5 = this.findLastReferenceChild(var2);
         if (var1.getItemCount() != 0 && var4 != null && var5 != null) {
            int var3 = this.mOrientationHelper.getDecoratedEnd(var5);
            var2 = this.mOrientationHelper.getDecoratedStart(var4);
            return Math.min(this.mOrientationHelper.getTotalSpace(), var3 - var2);
         } else {
            return 0;
         }
      }
   }

   private int computeScrollOffset(RecyclerView.State var1) {
      if (this.getChildCount() == 0) {
         return 0;
      } else {
         int var3 = var1.getItemCount();
         View var6 = this.findFirstReferenceChild(var3);
         View var7 = this.findLastReferenceChild(var3);
         if (var1.getItemCount() != 0 && var6 != null && var7 != null) {
            int var5 = this.getPosition(var6);
            int var4 = this.getPosition(var7);
            var3 = Math.abs(this.mOrientationHelper.getDecoratedEnd(var7) - this.mOrientationHelper.getDecoratedStart(var6));
            var5 = this.mFlexboxHelper.mIndexToFlexLine[var5];
            if (var5 != 0 && var5 != -1) {
               var4 = this.mFlexboxHelper.mIndexToFlexLine[var4];
               float var2 = (float)var3 / (float)(var4 - var5 + 1);
               return Math.round((float)var5 * var2 + (float)(this.mOrientationHelper.getStartAfterPadding() - this.mOrientationHelper.getDecoratedStart(var6)));
            }
         }

         return 0;
      }
   }

   private int computeScrollRange(RecyclerView.State var1) {
      if (this.getChildCount() == 0) {
         return 0;
      } else {
         int var2 = var1.getItemCount();
         View var5 = this.findFirstReferenceChild(var2);
         View var4 = this.findLastReferenceChild(var2);
         if (var1.getItemCount() != 0 && var5 != null && var4 != null) {
            int var3 = this.findFirstVisibleItemPosition();
            var2 = this.findLastVisibleItemPosition();
            return (int)((float)Math.abs(this.mOrientationHelper.getDecoratedEnd(var4) - this.mOrientationHelper.getDecoratedStart(var5)) / (float)(var2 - var3 + 1) * (float)var1.getItemCount());
         } else {
            return 0;
         }
      }
   }

   private void ensureLayoutState() {
      if (this.mLayoutState == null) {
         this.mLayoutState = new LayoutState();
      }

   }

   private void ensureOrientationHelper() {
      if (this.mOrientationHelper == null) {
         if (this.isMainAxisDirectionHorizontal()) {
            if (this.mFlexWrap == 0) {
               this.mOrientationHelper = OrientationHelper.createHorizontalHelper(this);
               this.mSubOrientationHelper = OrientationHelper.createVerticalHelper(this);
            } else {
               this.mOrientationHelper = OrientationHelper.createVerticalHelper(this);
               this.mSubOrientationHelper = OrientationHelper.createHorizontalHelper(this);
            }
         } else if (this.mFlexWrap == 0) {
            this.mOrientationHelper = OrientationHelper.createVerticalHelper(this);
            this.mSubOrientationHelper = OrientationHelper.createHorizontalHelper(this);
         } else {
            this.mOrientationHelper = OrientationHelper.createHorizontalHelper(this);
            this.mSubOrientationHelper = OrientationHelper.createVerticalHelper(this);
         }

      }
   }

   private int fill(RecyclerView.Recycler var1, RecyclerView.State var2, LayoutState var3) {
      if (var3.mScrollingOffset != Integer.MIN_VALUE) {
         if (var3.mAvailable < 0) {
            FlexboxLayoutManager.LayoutState.access$2012(var3, var3.mAvailable);
         }

         this.recycleByLayoutState(var1, var3);
      }

      int var6 = var3.mAvailable;
      int var5 = var3.mAvailable;
      int var4 = 0;

      FlexLine var8;
      for(boolean var7 = this.isMainAxisDirectionHorizontal(); (var5 > 0 || this.mLayoutState.mInfinite) && var3.hasMore(var2, this.mFlexLines); var5 -= var8.getCrossSize()) {
         var8 = (FlexLine)this.mFlexLines.get(var3.mFlexLinePosition);
         var3.mPosition = var8.mFirstIndex;
         var4 += this.layoutFlexLine(var8, var3);
         if (!var7 && this.mIsRtl) {
            FlexboxLayoutManager.LayoutState.access$1020(var3, var8.getCrossSize() * var3.mLayoutDirection);
         } else {
            FlexboxLayoutManager.LayoutState.access$1012(var3, var8.getCrossSize() * var3.mLayoutDirection);
         }
      }

      FlexboxLayoutManager.LayoutState.access$1220(var3, var4);
      if (var3.mScrollingOffset != Integer.MIN_VALUE) {
         FlexboxLayoutManager.LayoutState.access$2012(var3, var4);
         if (var3.mAvailable < 0) {
            FlexboxLayoutManager.LayoutState.access$2012(var3, var3.mAvailable);
         }

         this.recycleByLayoutState(var1, var3);
      }

      return var6 - var3.mAvailable;
   }

   private View findFirstReferenceChild(int var1) {
      View var2 = this.findReferenceChild(0, this.getChildCount(), var1);
      if (var2 == null) {
         return null;
      } else {
         var1 = this.getPosition(var2);
         var1 = this.mFlexboxHelper.mIndexToFlexLine[var1];
         return var1 == -1 ? null : this.findFirstReferenceViewInLine(var2, (FlexLine)this.mFlexLines.get(var1));
      }
   }

   private View findFirstReferenceViewInLine(View var1, FlexLine var2) {
      boolean var5 = this.isMainAxisDirectionHorizontal();
      int var4 = var2.mItemCount;
      int var3 = 1;

      View var7;
      for(var7 = var1; var3 < var4; var7 = var1) {
         View var6 = this.getChildAt(var3);
         var1 = var7;
         if (var6 != null) {
            if (var6.getVisibility() == 8) {
               var1 = var7;
            } else {
               label38: {
                  if (this.mIsRtl && !var5) {
                     var1 = var7;
                     if (this.mOrientationHelper.getDecoratedEnd(var7) >= this.mOrientationHelper.getDecoratedEnd(var6)) {
                        break label38;
                     }
                  } else {
                     var1 = var7;
                     if (this.mOrientationHelper.getDecoratedStart(var7) <= this.mOrientationHelper.getDecoratedStart(var6)) {
                        break label38;
                     }
                  }

                  var1 = var6;
               }
            }
         }

         ++var3;
      }

      return var7;
   }

   private View findLastReferenceChild(int var1) {
      View var2 = this.findReferenceChild(this.getChildCount() - 1, -1, var1);
      if (var2 == null) {
         return null;
      } else {
         var1 = this.getPosition(var2);
         var1 = this.mFlexboxHelper.mIndexToFlexLine[var1];
         return this.findLastReferenceViewInLine(var2, (FlexLine)this.mFlexLines.get(var1));
      }
   }

   private View findLastReferenceViewInLine(View var1, FlexLine var2) {
      boolean var6 = this.isMainAxisDirectionHorizontal();
      int var3 = this.getChildCount() - 2;
      int var4 = this.getChildCount();

      View var8;
      for(int var5 = var2.mItemCount; var3 > var4 - var5 - 1; var1 = var8) {
         View var7 = this.getChildAt(var3);
         var8 = var1;
         if (var7 != null) {
            if (var7.getVisibility() == 8) {
               var8 = var1;
            } else {
               label38: {
                  if (this.mIsRtl && !var6) {
                     var8 = var1;
                     if (this.mOrientationHelper.getDecoratedStart(var1) <= this.mOrientationHelper.getDecoratedStart(var7)) {
                        break label38;
                     }
                  } else {
                     var8 = var1;
                     if (this.mOrientationHelper.getDecoratedEnd(var1) >= this.mOrientationHelper.getDecoratedEnd(var7)) {
                        break label38;
                     }
                  }

                  var8 = var7;
               }
            }
         }

         --var3;
      }

      return var1;
   }

   private View findOneVisibleChild(int var1, int var2, boolean var3) {
      byte var4;
      if (var2 > var1) {
         var4 = 1;
      } else {
         var4 = -1;
      }

      while(var1 != var2) {
         View var5 = this.getChildAt(var1);
         if (this.isViewVisible(var5, var3)) {
            return var5;
         }

         var1 += var4;
      }

      return null;
   }

   private View findReferenceChild(int var1, int var2, int var3) {
      this.ensureOrientationHelper();
      this.ensureLayoutState();
      int var6 = this.mOrientationHelper.getStartAfterPadding();
      int var5 = this.mOrientationHelper.getEndAfterPadding();
      byte var4;
      if (var2 > var1) {
         var4 = 1;
      } else {
         var4 = -1;
      }

      View var9 = null;

      View var8;
      View var10;
      for(var8 = null; var1 != var2; var8 = var10) {
         View var12 = this.getChildAt(var1);
         View var11;
         if (var12 == null) {
            var11 = var9;
            var10 = var8;
         } else {
            int var7 = this.getPosition(var12);
            var11 = var9;
            var10 = var8;
            if (var7 >= 0) {
               var11 = var9;
               var10 = var8;
               if (var7 < var3) {
                  if (((RecyclerView.LayoutParams)var12.getLayoutParams()).isItemRemoved()) {
                     var11 = var9;
                     var10 = var8;
                     if (var8 == null) {
                        var10 = var12;
                        var11 = var9;
                     }
                  } else {
                     if (this.mOrientationHelper.getDecoratedStart(var12) >= var6 && this.mOrientationHelper.getDecoratedEnd(var12) <= var5) {
                        return var12;
                     }

                     var11 = var9;
                     var10 = var8;
                     if (var9 == null) {
                        var11 = var12;
                        var10 = var8;
                     }
                  }
               }
            }
         }

         var1 += var4;
         var9 = var11;
      }

      if (var9 == null) {
         var9 = var8;
      }

      return var9;
   }

   private int fixLayoutEndGap(int var1, RecyclerView.Recycler var2, RecyclerView.State var3, boolean var4) {
      boolean var5;
      if (!this.isMainAxisDirectionHorizontal() && this.mIsRtl) {
         var5 = true;
      } else {
         var5 = false;
      }

      int var6;
      if (var5) {
         var6 = var1 - this.mOrientationHelper.getStartAfterPadding();
         if (var6 <= 0) {
            return 0;
         }

         var6 = this.handleScrollingMainOrientation(var6, var2, var3);
      } else {
         var6 = this.mOrientationHelper.getEndAfterPadding() - var1;
         if (var6 <= 0) {
            return 0;
         }

         var6 = -this.handleScrollingMainOrientation(-var6, var2, var3);
      }

      if (var4) {
         var1 = this.mOrientationHelper.getEndAfterPadding() - (var1 + var6);
         if (var1 > 0) {
            this.mOrientationHelper.offsetChildren(var1);
            return var1 + var6;
         }
      }

      return var6;
   }

   private int fixLayoutStartGap(int var1, RecyclerView.Recycler var2, RecyclerView.State var3, boolean var4) {
      int var5;
      if (!this.isMainAxisDirectionHorizontal() && this.mIsRtl) {
         var5 = this.mOrientationHelper.getEndAfterPadding() - var1;
         if (var5 <= 0) {
            return 0;
         }

         var5 = this.handleScrollingMainOrientation(-var5, var2, var3);
      } else {
         var5 = var1 - this.mOrientationHelper.getStartAfterPadding();
         if (var5 <= 0) {
            return 0;
         }

         var5 = -this.handleScrollingMainOrientation(var5, var2, var3);
      }

      int var6 = var5;
      if (var4) {
         var1 = var1 + var5 - this.mOrientationHelper.getStartAfterPadding();
         var6 = var5;
         if (var1 > 0) {
            this.mOrientationHelper.offsetChildren(-var1);
            var6 = var5 - var1;
         }
      }

      return var6;
   }

   private int getChildBottom(View var1) {
      RecyclerView.LayoutParams var2 = (RecyclerView.LayoutParams)var1.getLayoutParams();
      return this.getDecoratedBottom(var1) + var2.bottomMargin;
   }

   private View getChildClosestToStart() {
      return this.getChildAt(0);
   }

   private int getChildLeft(View var1) {
      RecyclerView.LayoutParams var2 = (RecyclerView.LayoutParams)var1.getLayoutParams();
      return this.getDecoratedLeft(var1) - var2.leftMargin;
   }

   private int getChildRight(View var1) {
      RecyclerView.LayoutParams var2 = (RecyclerView.LayoutParams)var1.getLayoutParams();
      return this.getDecoratedRight(var1) + var2.rightMargin;
   }

   private int getChildTop(View var1) {
      RecyclerView.LayoutParams var2 = (RecyclerView.LayoutParams)var1.getLayoutParams();
      return this.getDecoratedTop(var1) - var2.topMargin;
   }

   private int handleScrollingMainOrientation(int var1, RecyclerView.Recycler var2, RecyclerView.State var3) {
      if (this.getChildCount() != 0 && var1 != 0) {
         this.ensureOrientationHelper();
         LayoutState var8 = this.mLayoutState;
         byte var5 = 1;
         var8.mShouldRecycle = true;
         boolean var4;
         if (!this.isMainAxisDirectionHorizontal() && this.mIsRtl) {
            var4 = true;
         } else {
            var4 = false;
         }

         label35: {
            if (var4) {
               if (var1 < 0) {
                  break label35;
               }
            } else if (var1 > 0) {
               break label35;
            }

            var5 = -1;
         }

         int var6 = Math.abs(var1);
         this.updateLayoutState(var5, var6);
         int var7 = this.mLayoutState.mScrollingOffset + this.fill(var2, var3, this.mLayoutState);
         if (var7 < 0) {
            return 0;
         } else {
            if (var4) {
               if (var6 > var7) {
                  var1 = -var5 * var7;
               }
            } else if (var6 > var7) {
               var1 = var5 * var7;
            }

            this.mOrientationHelper.offsetChildren(-var1);
            this.mLayoutState.mLastScrollDelta = var1;
            return var1;
         }
      } else {
         return 0;
      }
   }

   private int handleScrollingSubOrientation(int var1) {
      int var2 = this.getChildCount();
      boolean var4 = false;
      if (var2 != 0 && var1 != 0) {
         this.ensureOrientationHelper();
         boolean var5 = this.isMainAxisDirectionHorizontal();
         View var6 = this.mParent;
         if (var5) {
            var2 = var6.getWidth();
         } else {
            var2 = var6.getHeight();
         }

         int var3;
         if (var5) {
            var3 = this.getWidth();
         } else {
            var3 = this.getHeight();
         }

         if (this.getLayoutDirection() == 1) {
            var4 = true;
         }

         if (var4) {
            int var7 = Math.abs(var1);
            if (var1 < 0) {
               var1 = Math.min(var3 + this.mAnchorInfo.mPerpendicularCoordinate - var2, var7);
            } else {
               var2 = var1;
               if (this.mAnchorInfo.mPerpendicularCoordinate + var1 <= 0) {
                  return var2;
               }

               var1 = this.mAnchorInfo.mPerpendicularCoordinate;
            }
         } else {
            if (var1 > 0) {
               var2 = Math.min(var3 - this.mAnchorInfo.mPerpendicularCoordinate - var2, var1);
               return var2;
            }

            if (this.mAnchorInfo.mPerpendicularCoordinate + var1 >= 0) {
               var2 = var1;
               return var2;
            }

            var1 = this.mAnchorInfo.mPerpendicularCoordinate;
         }

         var2 = -var1;
         return var2;
      } else {
         return 0;
      }
   }

   private static boolean isMeasurementUpToDate(int var0, int var1, int var2) {
      int var3 = MeasureSpec.getMode(var1);
      var1 = MeasureSpec.getSize(var1);
      boolean var5 = false;
      boolean var4 = false;
      if (var2 > 0 && var0 != var2) {
         return false;
      } else if (var3 != Integer.MIN_VALUE) {
         if (var3 != 0) {
            if (var3 != 1073741824) {
               return false;
            } else {
               if (var1 == var0) {
                  var4 = true;
               }

               return var4;
            }
         } else {
            return true;
         }
      } else {
         var4 = var5;
         if (var1 >= var0) {
            var4 = true;
         }

         return var4;
      }
   }

   private boolean isViewVisible(View var1, boolean var2) {
      int var11 = this.getPaddingLeft();
      int var7 = this.getPaddingTop();
      int var10 = this.getWidth() - this.getPaddingRight();
      int var6 = this.getHeight() - this.getPaddingBottom();
      int var4 = this.getChildLeft(var1);
      int var8 = this.getChildTop(var1);
      int var5 = this.getChildRight(var1);
      int var9 = this.getChildBottom(var1);
      boolean var13 = true;
      boolean var12 = true;
      boolean var3;
      if (var11 <= var4 && var10 >= var5) {
         var3 = true;
      } else {
         var3 = false;
      }

      boolean var14;
      if (var4 < var10 && var5 < var11) {
         var14 = false;
      } else {
         var14 = true;
      }

      boolean var15;
      if (var7 <= var8 && var6 >= var9) {
         var15 = true;
      } else {
         var15 = false;
      }

      boolean var16;
      if (var8 < var6 && var9 < var7) {
         var16 = false;
      } else {
         var16 = true;
      }

      if (var2) {
         if (var3 && var15) {
            var2 = var12;
         } else {
            var2 = false;
         }

         return var2;
      } else {
         if (var14 && var16) {
            var2 = var13;
         } else {
            var2 = false;
         }

         return var2;
      }
   }

   private int layoutFlexLine(FlexLine var1, LayoutState var2) {
      return this.isMainAxisDirectionHorizontal() ? this.layoutFlexLineMainAxisHorizontal(var1, var2) : this.layoutFlexLineMainAxisVertical(var1, var2);
   }

   private int layoutFlexLineMainAxisHorizontal(FlexLine var1, LayoutState var2) {
      int var13 = this.getPaddingLeft();
      int var12 = this.getPaddingRight();
      int var10 = this.getWidth();
      int var8 = var2.mOffset;
      int var9 = var8;
      if (var2.mLayoutDirection == -1) {
         var9 = var8 - var1.mCrossSize;
      }

      float var3;
      float var4;
      float var5;
      float var6;
      int var11;
      label73: {
         var11 = var2.mPosition;
         var8 = this.mJustifyContent;
         if (var8 != 0) {
            if (var8 == 1) {
               var3 = (float)(var10 - var1.mMainSize + var12);
               var4 = (float)(var1.mMainSize - var13);
               var5 = 0.0F;
               break label73;
            }

            if (var8 != 2) {
               if (var8 != 3) {
                  if (var8 != 4) {
                     if (var8 != 5) {
                        StringBuilder var19 = new StringBuilder();
                        var19.append("Invalid justifyContent is set: ");
                        var19.append(this.mJustifyContent);
                        throw new IllegalStateException(var19.toString());
                     }

                     if (var1.mItemCount != 0) {
                        var5 = (float)(var10 - var1.mMainSize) / (float)(var1.mItemCount + 1);
                     } else {
                        var5 = 0.0F;
                     }

                     var3 = (float)var13 + var5;
                     var4 = (float)(var10 - var12) - var5;
                  } else {
                     if (var1.mItemCount != 0) {
                        var5 = (float)(var10 - var1.mMainSize) / (float)var1.mItemCount;
                     } else {
                        var5 = 0.0F;
                     }

                     var3 = (float)var13;
                     var4 = var5 / 2.0F;
                     var3 += var4;
                     var4 = (float)(var10 - var12) - var4;
                  }
               } else {
                  var4 = (float)var13;
                  if (var1.mItemCount != 1) {
                     var3 = (float)(var1.mItemCount - 1);
                  } else {
                     var3 = 1.0F;
                  }

                  var5 = (float)(var10 - var1.mMainSize) / var3;
                  var6 = (float)(var10 - var12);
                  var3 = var4;
                  var4 = var6;
               }
               break label73;
            }

            var3 = (float)var13 + (float)(var10 - var1.mMainSize) / 2.0F;
            var4 = (float)(var10 - var12) - (float)(var10 - var1.mMainSize) / 2.0F;
         } else {
            var3 = (float)var13;
            var4 = (float)(var10 - var12);
         }

         var5 = 0.0F;
      }

      var6 = var3 - (float)this.mAnchorInfo.mPerpendicularCoordinate;
      var3 = var4 - (float)this.mAnchorInfo.mPerpendicularCoordinate;
      var5 = Math.max(var5, 0.0F);
      var8 = 0;
      var12 = var1.getItemCount();
      var10 = var11;

      for(var4 = var6; var10 < var11 + var12; ++var10) {
         View var17 = this.getFlexItemAt(var10);
         if (var17 != null) {
            if (var2.mLayoutDirection == 1) {
               this.calculateItemDecorationsForChild(var17, TEMP_RECT);
               this.addView(var17);
            } else {
               this.calculateItemDecorationsForChild(var17, TEMP_RECT);
               this.addView(var17, var8);
               ++var8;
            }

            long var15 = this.mFlexboxHelper.mMeasureSpecCache[var10];
            int var14 = this.mFlexboxHelper.extractLowerInt(var15);
            var13 = this.mFlexboxHelper.extractHigherInt(var15);
            LayoutParams var18 = (LayoutParams)var17.getLayoutParams();
            if (this.shouldMeasureChild(var17, var14, var13, var18)) {
               var17.measure(var14, var13);
            }

            var4 += (float)(var18.leftMargin + this.getLeftDecorationWidth(var17));
            var3 -= (float)(var18.rightMargin + this.getRightDecorationWidth(var17));
            var13 = var9 + this.getTopDecorationHeight(var17);
            if (this.mIsRtl) {
               this.mFlexboxHelper.layoutSingleChildHorizontal(var17, var1, Math.round(var3) - var17.getMeasuredWidth(), var13, Math.round(var3), var13 + var17.getMeasuredHeight());
            } else {
               this.mFlexboxHelper.layoutSingleChildHorizontal(var17, var1, Math.round(var4), var13, Math.round(var4) + var17.getMeasuredWidth(), var13 + var17.getMeasuredHeight());
            }

            float var7 = (float)(var17.getMeasuredWidth() + var18.rightMargin + this.getRightDecorationWidth(var17));
            var6 = (float)(var17.getMeasuredWidth() + var18.leftMargin + this.getLeftDecorationWidth(var17));
            var4 += var7 + var5;
            var3 -= var6 + var5;
         }
      }

      FlexboxLayoutManager.LayoutState.access$1512(var2, this.mLayoutState.mLayoutDirection);
      return var1.getCrossSize();
   }

   private int layoutFlexLineMainAxisVertical(FlexLine var1, LayoutState var2) {
      int var15 = this.getPaddingTop();
      int var14 = this.getPaddingBottom();
      int var13 = this.getHeight();
      int var11 = var2.mOffset;
      int var8 = var2.mOffset;
      int var10 = var11;
      int var9 = var8;
      if (var2.mLayoutDirection == -1) {
         var10 = var11 - var1.mCrossSize;
         var9 = var8 + var1.mCrossSize;
      }

      float var3;
      float var4;
      float var5;
      float var6;
      int var12;
      label79: {
         var12 = var2.mPosition;
         var8 = this.mJustifyContent;
         if (var8 != 0) {
            if (var8 == 1) {
               var3 = (float)(var13 - var1.mMainSize + var14);
               var4 = (float)(var1.mMainSize - var15);
               var5 = 0.0F;
               break label79;
            }

            if (var8 != 2) {
               if (var8 != 3) {
                  if (var8 != 4) {
                     if (var8 != 5) {
                        StringBuilder var21 = new StringBuilder();
                        var21.append("Invalid justifyContent is set: ");
                        var21.append(this.mJustifyContent);
                        throw new IllegalStateException(var21.toString());
                     }

                     if (var1.mItemCount != 0) {
                        var5 = (float)(var13 - var1.mMainSize) / (float)(var1.mItemCount + 1);
                     } else {
                        var5 = 0.0F;
                     }

                     var3 = (float)var15 + var5;
                     var4 = (float)(var13 - var14) - var5;
                  } else {
                     if (var1.mItemCount != 0) {
                        var5 = (float)(var13 - var1.mMainSize) / (float)var1.mItemCount;
                     } else {
                        var5 = 0.0F;
                     }

                     var3 = (float)var15;
                     var4 = var5 / 2.0F;
                     var3 += var4;
                     var4 = (float)(var13 - var14) - var4;
                  }
               } else {
                  var4 = (float)var15;
                  if (var1.mItemCount != 1) {
                     var3 = (float)(var1.mItemCount - 1);
                  } else {
                     var3 = 1.0F;
                  }

                  var5 = (float)(var13 - var1.mMainSize) / var3;
                  var6 = (float)(var13 - var14);
                  var3 = var4;
                  var4 = var6;
               }
               break label79;
            }

            var3 = (float)var15 + (float)(var13 - var1.mMainSize) / 2.0F;
            var4 = (float)(var13 - var14) - (float)(var13 - var1.mMainSize) / 2.0F;
         } else {
            var3 = (float)var15;
            var4 = (float)(var13 - var14);
         }

         var5 = 0.0F;
      }

      var6 = var3 - (float)this.mAnchorInfo.mPerpendicularCoordinate;
      var3 = var4 - (float)this.mAnchorInfo.mPerpendicularCoordinate;
      var5 = Math.max(var5, 0.0F);
      var8 = 0;
      var13 = var1.getItemCount();
      var11 = var12;

      for(var4 = var6; var11 < var12 + var13; ++var11) {
         View var20 = this.getFlexItemAt(var11);
         if (var20 != null) {
            long var16 = this.mFlexboxHelper.mMeasureSpecCache[var11];
            var14 = this.mFlexboxHelper.extractLowerInt(var16);
            var15 = this.mFlexboxHelper.extractHigherInt(var16);
            LayoutParams var19 = (LayoutParams)var20.getLayoutParams();
            if (this.shouldMeasureChild(var20, var14, var15, var19)) {
               var20.measure(var14, var15);
            }

            var4 += (float)(var19.topMargin + this.getTopDecorationHeight(var20));
            var3 -= (float)(var19.rightMargin + this.getBottomDecorationHeight(var20));
            if (var2.mLayoutDirection == 1) {
               this.calculateItemDecorationsForChild(var20, TEMP_RECT);
               this.addView(var20);
            } else {
               this.calculateItemDecorationsForChild(var20, TEMP_RECT);
               this.addView(var20, var8);
               ++var8;
            }

            var15 = var10 + this.getLeftDecorationWidth(var20);
            var14 = var9 - this.getRightDecorationWidth(var20);
            boolean var18 = this.mIsRtl;
            if (var18) {
               if (this.mFromBottomToTop) {
                  this.mFlexboxHelper.layoutSingleChildVertical(var20, var1, var18, var14 - var20.getMeasuredWidth(), Math.round(var3) - var20.getMeasuredHeight(), var14, Math.round(var3));
               } else {
                  this.mFlexboxHelper.layoutSingleChildVertical(var20, var1, var18, var14 - var20.getMeasuredWidth(), Math.round(var4), var14, Math.round(var4) + var20.getMeasuredHeight());
               }
            } else if (this.mFromBottomToTop) {
               this.mFlexboxHelper.layoutSingleChildVertical(var20, var1, var18, var15, Math.round(var3) - var20.getMeasuredHeight(), var15 + var20.getMeasuredWidth(), Math.round(var3));
            } else {
               this.mFlexboxHelper.layoutSingleChildVertical(var20, var1, var18, var15, Math.round(var4), var15 + var20.getMeasuredWidth(), Math.round(var4) + var20.getMeasuredHeight());
            }

            float var7 = (float)(var20.getMeasuredHeight() + var19.topMargin + this.getBottomDecorationHeight(var20));
            var6 = (float)(var20.getMeasuredHeight() + var19.bottomMargin + this.getTopDecorationHeight(var20));
            var4 += var7 + var5;
            var3 -= var6 + var5;
         }
      }

      FlexboxLayoutManager.LayoutState.access$1512(var2, this.mLayoutState.mLayoutDirection);
      return var1.getCrossSize();
   }

   private void recycleByLayoutState(RecyclerView.Recycler var1, LayoutState var2) {
      if (var2.mShouldRecycle) {
         if (var2.mLayoutDirection == -1) {
            this.recycleFlexLinesFromEnd(var1, var2);
         } else {
            this.recycleFlexLinesFromStart(var1, var2);
         }

      }
   }

   private void recycleChildren(RecyclerView.Recycler var1, int var2, int var3) {
      while(var3 >= var2) {
         this.removeAndRecycleViewAt(var3, var1);
         --var3;
      }

   }

   private void recycleFlexLinesFromEnd(RecyclerView.Recycler var1, LayoutState var2) {
      if (var2.mScrollingOffset >= 0) {
         int var4 = this.getChildCount();
         if (var4 != 0) {
            int var7 = var4 - 1;
            View var8 = this.getChildAt(var7);
            if (var8 != null) {
               int var5 = this.mFlexboxHelper.mIndexToFlexLine[this.getPosition(var8)];
               if (var5 != -1) {
                  FlexLine var9 = (FlexLine)this.mFlexLines.get(var5);
                  int var3 = var7;

                  int var6;
                  while(true) {
                     var6 = var4;
                     if (var3 < 0) {
                        break;
                     }

                     View var10 = this.getChildAt(var3);
                     FlexLine var11;
                     if (var10 == null) {
                        var6 = var5;
                        var11 = var9;
                     } else {
                        var6 = var4;
                        if (!this.canViewBeRecycledFromEnd(var10, var2.mScrollingOffset)) {
                           break;
                        }

                        var6 = var5;
                        var11 = var9;
                        if (var9.mFirstIndex == this.getPosition(var10)) {
                           if (var5 <= 0) {
                              var6 = var3;
                              break;
                           }

                           var6 = var5 + var2.mLayoutDirection;
                           var11 = (FlexLine)this.mFlexLines.get(var6);
                           var4 = var3;
                        }
                     }

                     --var3;
                     var5 = var6;
                     var9 = var11;
                  }

                  this.recycleChildren(var1, var6, var7);
               }
            }
         }
      }
   }

   private void recycleFlexLinesFromStart(RecyclerView.Recycler var1, LayoutState var2) {
      if (var2.mScrollingOffset >= 0) {
         int var7 = this.getChildCount();
         if (var7 != 0) {
            View var8 = this.getChildAt(0);
            if (var8 != null) {
               int var5 = this.mFlexboxHelper.mIndexToFlexLine[this.getPosition(var8)];
               int var4 = -1;
               if (var5 != -1) {
                  FlexLine var11 = (FlexLine)this.mFlexLines.get(var5);
                  int var3 = 0;

                  int var6;
                  while(true) {
                     var6 = var4;
                     if (var3 >= var7) {
                        break;
                     }

                     View var10 = this.getChildAt(var3);
                     FlexLine var9;
                     if (var10 == null) {
                        var6 = var5;
                        var9 = var11;
                     } else {
                        var6 = var4;
                        if (!this.canViewBeRecycledFromStart(var10, var2.mScrollingOffset)) {
                           break;
                        }

                        var6 = var5;
                        var9 = var11;
                        if (var11.mLastIndex == this.getPosition(var10)) {
                           if (var5 >= this.mFlexLines.size() - 1) {
                              var6 = var3;
                              break;
                           }

                           var6 = var5 + var2.mLayoutDirection;
                           var9 = (FlexLine)this.mFlexLines.get(var6);
                           var4 = var3;
                        }
                     }

                     ++var3;
                     var5 = var6;
                     var11 = var9;
                  }

                  this.recycleChildren(var1, 0, var6);
               }
            }
         }
      }
   }

   private void resolveInfiniteAmount() {
      int var1;
      if (this.isMainAxisDirectionHorizontal()) {
         var1 = this.getHeightMode();
      } else {
         var1 = this.getWidthMode();
      }

      LayoutState var3 = this.mLayoutState;
      boolean var2;
      if (var1 != 0 && var1 != Integer.MIN_VALUE) {
         var2 = false;
      } else {
         var2 = true;
      }

      var3.mInfinite = var2;
   }

   private void resolveLayoutDirection() {
      int var1 = this.getLayoutDirection();
      int var2 = this.mFlexDirection;
      boolean var5 = false;
      boolean var4 = false;
      boolean var3 = false;
      if (var2 != 0) {
         if (var2 != 1) {
            if (var2 != 2) {
               if (var2 != 3) {
                  this.mIsRtl = false;
                  this.mFromBottomToTop = false;
               } else {
                  if (var1 == 1) {
                     var3 = true;
                  }

                  this.mIsRtl = var3;
                  if (this.mFlexWrap == 2) {
                     this.mIsRtl = var3 ^ true;
                  }

                  this.mFromBottomToTop = true;
               }
            } else {
               if (var1 == 1) {
                  var3 = true;
               } else {
                  var3 = false;
               }

               this.mIsRtl = var3;
               if (this.mFlexWrap == 2) {
                  this.mIsRtl = var3 ^ true;
               }

               this.mFromBottomToTop = false;
            }
         } else {
            if (var1 != 1) {
               var3 = true;
            } else {
               var3 = false;
            }

            this.mIsRtl = var3;
            var3 = var5;
            if (this.mFlexWrap == 2) {
               var3 = true;
            }

            this.mFromBottomToTop = var3;
         }
      } else {
         if (var1 == 1) {
            var3 = true;
         } else {
            var3 = false;
         }

         this.mIsRtl = var3;
         var3 = var4;
         if (this.mFlexWrap == 2) {
            var3 = true;
         }

         this.mFromBottomToTop = var3;
      }

   }

   private boolean shouldMeasureChild(View var1, int var2, int var3, RecyclerView.LayoutParams var4) {
      boolean var5;
      if (!var1.isLayoutRequested() && this.isMeasurementCacheEnabled() && isMeasurementUpToDate(var1.getWidth(), var2, var4.width) && isMeasurementUpToDate(var1.getHeight(), var3, var4.height)) {
         var5 = false;
      } else {
         var5 = true;
      }

      return var5;
   }

   private boolean updateAnchorFromChildren(RecyclerView.State var1, AnchorInfo var2) {
      int var4 = this.getChildCount();
      boolean var3 = false;
      if (var4 == 0) {
         return false;
      } else {
         View var5;
         if (var2.mLayoutFromEnd) {
            var5 = this.findLastReferenceChild(var1.getItemCount());
         } else {
            var5 = this.findFirstReferenceChild(var1.getItemCount());
         }

         if (var5 == null) {
            return false;
         } else {
            var2.assignFromView(var5);
            if (!var1.isPreLayout() && this.supportsPredictiveItemAnimations()) {
               if (this.mOrientationHelper.getDecoratedStart(var5) >= this.mOrientationHelper.getEndAfterPadding() || this.mOrientationHelper.getDecoratedEnd(var5) < this.mOrientationHelper.getStartAfterPadding()) {
                  var3 = true;
               }

               if (var3) {
                  int var6;
                  if (var2.mLayoutFromEnd) {
                     var6 = this.mOrientationHelper.getEndAfterPadding();
                  } else {
                     var6 = this.mOrientationHelper.getStartAfterPadding();
                  }

                  var2.mCoordinate = var6;
               }
            }

            return true;
         }
      }
   }

   private boolean updateAnchorFromPendingState(RecyclerView.State var1, AnchorInfo var2, SavedState var3) {
      boolean var6 = var1.isPreLayout();
      boolean var5 = false;
      if (!var6) {
         int var4 = this.mPendingScrollPosition;
         if (var4 != -1) {
            if (var4 >= 0 && var4 < var1.getItemCount()) {
               var2.mPosition = this.mPendingScrollPosition;
               var2.mFlexLinePosition = this.mFlexboxHelper.mIndexToFlexLine[var2.mPosition];
               SavedState var7 = this.mPendingSavedState;
               if (var7 != null && var7.hasValidAnchor(var1.getItemCount())) {
                  var2.mCoordinate = this.mOrientationHelper.getStartAfterPadding() + var3.mAnchorOffset;
                  var2.mAssignedFromSavedState = true;
                  var2.mFlexLinePosition = -1;
                  return true;
               }

               if (this.mPendingScrollPositionOffset == Integer.MIN_VALUE) {
                  View var8 = this.findViewByPosition(this.mPendingScrollPosition);
                  if (var8 != null) {
                     if (this.mOrientationHelper.getDecoratedMeasurement(var8) > this.mOrientationHelper.getTotalSpace()) {
                        var2.assignCoordinateFromPadding();
                        return true;
                     }

                     if (this.mOrientationHelper.getDecoratedStart(var8) - this.mOrientationHelper.getStartAfterPadding() < 0) {
                        var2.mCoordinate = this.mOrientationHelper.getStartAfterPadding();
                        var2.mLayoutFromEnd = false;
                        return true;
                     }

                     if (this.mOrientationHelper.getEndAfterPadding() - this.mOrientationHelper.getDecoratedEnd(var8) < 0) {
                        var2.mCoordinate = this.mOrientationHelper.getEndAfterPadding();
                        var2.mLayoutFromEnd = true;
                        return true;
                     }

                     if (var2.mLayoutFromEnd) {
                        var4 = this.mOrientationHelper.getDecoratedEnd(var8) + this.mOrientationHelper.getTotalSpaceChange();
                     } else {
                        var4 = this.mOrientationHelper.getDecoratedStart(var8);
                     }

                     var2.mCoordinate = var4;
                  } else {
                     if (this.getChildCount() > 0) {
                        var8 = this.getChildAt(0);
                        if (var8 != null) {
                           var4 = this.getPosition(var8);
                           if (this.mPendingScrollPosition < var4) {
                              var5 = true;
                           }

                           var2.mLayoutFromEnd = var5;
                        }
                     }

                     var2.assignCoordinateFromPadding();
                  }

                  return true;
               }

               if (!this.isMainAxisDirectionHorizontal() && this.mIsRtl) {
                  var2.mCoordinate = this.mPendingScrollPositionOffset - this.mOrientationHelper.getEndPadding();
               } else {
                  var2.mCoordinate = this.mOrientationHelper.getStartAfterPadding() + this.mPendingScrollPositionOffset;
               }

               return true;
            }

            this.mPendingScrollPosition = -1;
            this.mPendingScrollPositionOffset = Integer.MIN_VALUE;
         }
      }

      return false;
   }

   private void updateAnchorInfoForLayout(RecyclerView.State var1, AnchorInfo var2) {
      if (!this.updateAnchorFromPendingState(var1, var2, this.mPendingSavedState)) {
         if (!this.updateAnchorFromChildren(var1, var2)) {
            var2.assignCoordinateFromPadding();
            var2.mPosition = 0;
            var2.mFlexLinePosition = 0;
         }
      }
   }

   private void updateDirtyPosition(int var1) {
      if (var1 < this.findLastVisibleItemPosition()) {
         int var2 = this.getChildCount();
         this.mFlexboxHelper.ensureMeasureSpecCache(var2);
         this.mFlexboxHelper.ensureMeasuredSizeCache(var2);
         this.mFlexboxHelper.ensureIndexToFlexLine(var2);
         if (var1 < this.mFlexboxHelper.mIndexToFlexLine.length) {
            this.mDirtyPosition = var1;
            View var3 = this.getChildClosestToStart();
            if (var3 != null) {
               this.mPendingScrollPosition = this.getPosition(var3);
               if (!this.isMainAxisDirectionHorizontal() && this.mIsRtl) {
                  this.mPendingScrollPositionOffset = this.mOrientationHelper.getDecoratedEnd(var3) + this.mOrientationHelper.getEndPadding();
               } else {
                  this.mPendingScrollPositionOffset = this.mOrientationHelper.getDecoratedStart(var3) - this.mOrientationHelper.getStartAfterPadding();
               }

            }
         }
      }
   }

   private void updateFlexLines(int var1) {
      int var5 = MeasureSpec.makeMeasureSpec(this.getWidth(), this.getWidthMode());
      int var4 = MeasureSpec.makeMeasureSpec(this.getHeight(), this.getHeightMode());
      int var6 = this.getWidth();
      int var7 = this.getHeight();
      boolean var8 = this.isMainAxisDirectionHorizontal();
      boolean var3 = true;
      boolean var2 = true;
      int var9;
      int var10;
      if (var8) {
         var10 = this.mLastWidth;
         if (var10 != Integer.MIN_VALUE && var10 != var6) {
            var3 = var2;
         } else {
            var3 = false;
         }

         if (this.mLayoutState.mInfinite) {
            var9 = this.mContext.getResources().getDisplayMetrics().heightPixels;
         } else {
            var9 = this.mLayoutState.mAvailable;
         }
      } else {
         var9 = this.mLastHeight;
         if (var9 == Integer.MIN_VALUE || var9 == var7) {
            var3 = false;
         }

         if (this.mLayoutState.mInfinite) {
            var9 = this.mContext.getResources().getDisplayMetrics().widthPixels;
         } else {
            var9 = this.mLayoutState.mAvailable;
         }
      }

      this.mLastWidth = var6;
      this.mLastHeight = var7;
      var6 = this.mDirtyPosition;
      if (var6 != -1 || this.mPendingScrollPosition == -1 && !var3) {
         if (var6 != -1) {
            var10 = Math.min(var6, this.mAnchorInfo.mPosition);
         } else {
            var10 = this.mAnchorInfo.mPosition;
         }

         this.mFlexLinesResult.reset();
         if (this.isMainAxisDirectionHorizontal()) {
            if (this.mFlexLines.size() > 0) {
               this.mFlexboxHelper.clearFlexLines(this.mFlexLines, var10);
               this.mFlexboxHelper.calculateFlexLines(this.mFlexLinesResult, var5, var4, var9, var10, this.mAnchorInfo.mPosition, this.mFlexLines);
            } else {
               this.mFlexboxHelper.ensureIndexToFlexLine(var1);
               this.mFlexboxHelper.calculateHorizontalFlexLines(this.mFlexLinesResult, var5, var4, var9, 0, this.mFlexLines);
            }
         } else if (this.mFlexLines.size() > 0) {
            this.mFlexboxHelper.clearFlexLines(this.mFlexLines, var10);
            this.mFlexboxHelper.calculateFlexLines(this.mFlexLinesResult, var4, var5, var9, var10, this.mAnchorInfo.mPosition, this.mFlexLines);
         } else {
            this.mFlexboxHelper.ensureIndexToFlexLine(var1);
            this.mFlexboxHelper.calculateVerticalFlexLines(this.mFlexLinesResult, var5, var4, var9, 0, this.mFlexLines);
         }

         this.mFlexLines = this.mFlexLinesResult.mFlexLines;
         this.mFlexboxHelper.determineMainSize(var5, var4, var10);
         this.mFlexboxHelper.stretchViews(var10);
      } else {
         if (this.mAnchorInfo.mLayoutFromEnd) {
            return;
         }

         this.mFlexLines.clear();
         this.mFlexLinesResult.reset();
         if (this.isMainAxisDirectionHorizontal()) {
            this.mFlexboxHelper.calculateHorizontalFlexLinesToIndex(this.mFlexLinesResult, var5, var4, var9, this.mAnchorInfo.mPosition, this.mFlexLines);
         } else {
            this.mFlexboxHelper.calculateVerticalFlexLinesToIndex(this.mFlexLinesResult, var5, var4, var9, this.mAnchorInfo.mPosition, this.mFlexLines);
         }

         this.mFlexLines = this.mFlexLinesResult.mFlexLines;
         this.mFlexboxHelper.determineMainSize(var5, var4);
         this.mFlexboxHelper.stretchViews();
         this.mAnchorInfo.mFlexLinePosition = this.mFlexboxHelper.mIndexToFlexLine[this.mAnchorInfo.mPosition];
         this.mLayoutState.mFlexLinePosition = this.mAnchorInfo.mFlexLinePosition;
      }

   }

   private void updateLayoutState(int var1, int var2) {
      this.mLayoutState.mLayoutDirection = var1;
      boolean var7 = this.isMainAxisDirectionHorizontal();
      int var5 = MeasureSpec.makeMeasureSpec(this.getWidth(), this.getWidthMode());
      int var4 = MeasureSpec.makeMeasureSpec(this.getHeight(), this.getHeightMode());
      boolean var3;
      if (!var7 && this.mIsRtl) {
         var3 = true;
      } else {
         var3 = false;
      }

      View var8;
      LayoutState var10;
      if (var1 == 1) {
         var8 = this.getChildAt(this.getChildCount() - 1);
         if (var8 == null) {
            return;
         }

         this.mLayoutState.mOffset = this.mOrientationHelper.getDecoratedEnd(var8);
         int var6 = this.getPosition(var8);
         var1 = this.mFlexboxHelper.mIndexToFlexLine[var6];
         View var9 = this.findLastReferenceViewInLine(var8, (FlexLine)this.mFlexLines.get(var1));
         this.mLayoutState.mItemDirection = 1;
         var10 = this.mLayoutState;
         var10.mPosition = var6 + var10.mItemDirection;
         if (this.mFlexboxHelper.mIndexToFlexLine.length <= this.mLayoutState.mPosition) {
            this.mLayoutState.mFlexLinePosition = -1;
         } else {
            this.mLayoutState.mFlexLinePosition = this.mFlexboxHelper.mIndexToFlexLine[this.mLayoutState.mPosition];
         }

         if (var3) {
            this.mLayoutState.mOffset = this.mOrientationHelper.getDecoratedStart(var9);
            this.mLayoutState.mScrollingOffset = -this.mOrientationHelper.getDecoratedStart(var9) + this.mOrientationHelper.getStartAfterPadding();
            var10 = this.mLayoutState;
            var10.mScrollingOffset = Math.max(var10.mScrollingOffset, 0);
         } else {
            this.mLayoutState.mOffset = this.mOrientationHelper.getDecoratedEnd(var9);
            this.mLayoutState.mScrollingOffset = this.mOrientationHelper.getDecoratedEnd(var9) - this.mOrientationHelper.getEndAfterPadding();
         }

         if ((this.mLayoutState.mFlexLinePosition == -1 || this.mLayoutState.mFlexLinePosition > this.mFlexLines.size() - 1) && this.mLayoutState.mPosition <= this.getFlexItemCount()) {
            var1 = var2 - this.mLayoutState.mScrollingOffset;
            this.mFlexLinesResult.reset();
            if (var1 > 0) {
               if (var7) {
                  this.mFlexboxHelper.calculateHorizontalFlexLines(this.mFlexLinesResult, var5, var4, var1, this.mLayoutState.mPosition, this.mFlexLines);
               } else {
                  this.mFlexboxHelper.calculateVerticalFlexLines(this.mFlexLinesResult, var5, var4, var1, this.mLayoutState.mPosition, this.mFlexLines);
               }

               this.mFlexboxHelper.determineMainSize(var5, var4, this.mLayoutState.mPosition);
               this.mFlexboxHelper.stretchViews(this.mLayoutState.mPosition);
            }
         }
      } else {
         var8 = this.getChildAt(0);
         if (var8 == null) {
            return;
         }

         this.mLayoutState.mOffset = this.mOrientationHelper.getDecoratedStart(var8);
         var5 = this.getPosition(var8);
         var1 = this.mFlexboxHelper.mIndexToFlexLine[var5];
         var8 = this.findFirstReferenceViewInLine(var8, (FlexLine)this.mFlexLines.get(var1));
         this.mLayoutState.mItemDirection = 1;
         var4 = this.mFlexboxHelper.mIndexToFlexLine[var5];
         var1 = var4;
         if (var4 == -1) {
            var1 = 0;
         }

         if (var1 > 0) {
            FlexLine var11 = (FlexLine)this.mFlexLines.get(var1 - 1);
            this.mLayoutState.mPosition = var5 - var11.getItemCount();
         } else {
            this.mLayoutState.mPosition = -1;
         }

         LayoutState var12 = this.mLayoutState;
         if (var1 > 0) {
            --var1;
         } else {
            var1 = 0;
         }

         var12.mFlexLinePosition = var1;
         if (var3) {
            this.mLayoutState.mOffset = this.mOrientationHelper.getDecoratedEnd(var8);
            this.mLayoutState.mScrollingOffset = this.mOrientationHelper.getDecoratedEnd(var8) - this.mOrientationHelper.getEndAfterPadding();
            var10 = this.mLayoutState;
            var10.mScrollingOffset = Math.max(var10.mScrollingOffset, 0);
         } else {
            this.mLayoutState.mOffset = this.mOrientationHelper.getDecoratedStart(var8);
            this.mLayoutState.mScrollingOffset = -this.mOrientationHelper.getDecoratedStart(var8) + this.mOrientationHelper.getStartAfterPadding();
         }
      }

      var10 = this.mLayoutState;
      var10.mAvailable = var2 - var10.mScrollingOffset;
   }

   private void updateLayoutStateToFillEnd(AnchorInfo var1, boolean var2, boolean var3) {
      if (var3) {
         this.resolveInfiniteAmount();
      } else {
         this.mLayoutState.mInfinite = false;
      }

      if (!this.isMainAxisDirectionHorizontal() && this.mIsRtl) {
         this.mLayoutState.mAvailable = var1.mCoordinate - this.getPaddingRight();
      } else {
         this.mLayoutState.mAvailable = this.mOrientationHelper.getEndAfterPadding() - var1.mCoordinate;
      }

      this.mLayoutState.mPosition = var1.mPosition;
      this.mLayoutState.mItemDirection = 1;
      this.mLayoutState.mLayoutDirection = 1;
      this.mLayoutState.mOffset = var1.mCoordinate;
      this.mLayoutState.mScrollingOffset = Integer.MIN_VALUE;
      this.mLayoutState.mFlexLinePosition = var1.mFlexLinePosition;
      if (var2 && this.mFlexLines.size() > 1 && var1.mFlexLinePosition >= 0 && var1.mFlexLinePosition < this.mFlexLines.size() - 1) {
         FlexLine var4 = (FlexLine)this.mFlexLines.get(var1.mFlexLinePosition);
         FlexboxLayoutManager.LayoutState.access$1508(this.mLayoutState);
         FlexboxLayoutManager.LayoutState.access$2212(this.mLayoutState, var4.getItemCount());
      }

   }

   private void updateLayoutStateToFillStart(AnchorInfo var1, boolean var2, boolean var3) {
      if (var3) {
         this.resolveInfiniteAmount();
      } else {
         this.mLayoutState.mInfinite = false;
      }

      if (!this.isMainAxisDirectionHorizontal() && this.mIsRtl) {
         this.mLayoutState.mAvailable = this.mParent.getWidth() - var1.mCoordinate - this.mOrientationHelper.getStartAfterPadding();
      } else {
         this.mLayoutState.mAvailable = var1.mCoordinate - this.mOrientationHelper.getStartAfterPadding();
      }

      this.mLayoutState.mPosition = var1.mPosition;
      this.mLayoutState.mItemDirection = 1;
      this.mLayoutState.mLayoutDirection = -1;
      this.mLayoutState.mOffset = var1.mCoordinate;
      this.mLayoutState.mScrollingOffset = Integer.MIN_VALUE;
      this.mLayoutState.mFlexLinePosition = var1.mFlexLinePosition;
      if (var2 && var1.mFlexLinePosition > 0 && this.mFlexLines.size() > var1.mFlexLinePosition) {
         FlexLine var4 = (FlexLine)this.mFlexLines.get(var1.mFlexLinePosition);
         FlexboxLayoutManager.LayoutState.access$1510(this.mLayoutState);
         FlexboxLayoutManager.LayoutState.access$2220(this.mLayoutState, var4.getItemCount());
      }

   }

   public boolean canScrollHorizontally() {
      if (this.mFlexWrap == 0) {
         return this.isMainAxisDirectionHorizontal();
      } else {
         boolean var4 = this.isMainAxisDirectionHorizontal();
         boolean var3 = false;
         if (var4) {
            int var2 = this.getWidth();
            View var5 = this.mParent;
            int var1;
            if (var5 != null) {
               var1 = var5.getWidth();
            } else {
               var1 = 0;
            }

            if (var2 <= var1) {
               return var3;
            }
         }

         var3 = true;
         return var3;
      }
   }

   public boolean canScrollVertically() {
      int var1 = this.mFlexWrap;
      boolean var4 = true;
      if (var1 == 0) {
         return this.isMainAxisDirectionHorizontal() ^ true;
      } else {
         boolean var3 = var4;
         if (!this.isMainAxisDirectionHorizontal()) {
            int var2 = this.getHeight();
            View var5 = this.mParent;
            if (var5 != null) {
               var1 = var5.getHeight();
            } else {
               var1 = 0;
            }

            if (var2 > var1) {
               var3 = var4;
            } else {
               var3 = false;
            }
         }

         return var3;
      }
   }

   public boolean checkLayoutParams(RecyclerView.LayoutParams var1) {
      return var1 instanceof LayoutParams;
   }

   public int computeHorizontalScrollExtent(RecyclerView.State var1) {
      return this.computeScrollExtent(var1);
   }

   public int computeHorizontalScrollOffset(RecyclerView.State var1) {
      return this.computeScrollOffset(var1);
   }

   public int computeHorizontalScrollRange(RecyclerView.State var1) {
      return this.computeScrollRange(var1);
   }

   public PointF computeScrollVectorForPosition(int var1) {
      if (this.getChildCount() == 0) {
         return null;
      } else {
         View var2 = this.getChildAt(0);
         if (var2 == null) {
            return null;
         } else {
            byte var3;
            if (var1 < this.getPosition(var2)) {
               var3 = -1;
            } else {
               var3 = 1;
            }

            return this.isMainAxisDirectionHorizontal() ? new PointF(0.0F, (float)var3) : new PointF((float)var3, 0.0F);
         }
      }
   }

   public int computeVerticalScrollExtent(RecyclerView.State var1) {
      return this.computeScrollExtent(var1);
   }

   public int computeVerticalScrollOffset(RecyclerView.State var1) {
      return this.computeScrollOffset(var1);
   }

   public int computeVerticalScrollRange(RecyclerView.State var1) {
      return this.computeScrollRange(var1);
   }

   public int findFirstCompletelyVisibleItemPosition() {
      View var2 = this.findOneVisibleChild(0, this.getChildCount(), true);
      int var1;
      if (var2 == null) {
         var1 = -1;
      } else {
         var1 = this.getPosition(var2);
      }

      return var1;
   }

   public int findFirstVisibleItemPosition() {
      View var2 = this.findOneVisibleChild(0, this.getChildCount(), false);
      int var1;
      if (var2 == null) {
         var1 = -1;
      } else {
         var1 = this.getPosition(var2);
      }

      return var1;
   }

   public int findLastCompletelyVisibleItemPosition() {
      int var2 = this.getChildCount();
      int var1 = -1;
      View var3 = this.findOneVisibleChild(var2 - 1, -1, true);
      if (var3 != null) {
         var1 = this.getPosition(var3);
      }

      return var1;
   }

   public int findLastVisibleItemPosition() {
      int var2 = this.getChildCount();
      int var1 = -1;
      View var3 = this.findOneVisibleChild(var2 - 1, -1, false);
      if (var3 != null) {
         var1 = this.getPosition(var3);
      }

      return var1;
   }

   public RecyclerView.LayoutParams generateDefaultLayoutParams() {
      return new LayoutParams(-2, -2);
   }

   public RecyclerView.LayoutParams generateLayoutParams(Context var1, AttributeSet var2) {
      return new LayoutParams(var1, var2);
   }

   public int getAlignContent() {
      return 5;
   }

   public int getAlignItems() {
      return this.mAlignItems;
   }

   public int getChildHeightMeasureSpec(int var1, int var2, int var3) {
      return getChildMeasureSpec(this.getHeight(), this.getHeightMode(), var2, var3, this.canScrollVertically());
   }

   public int getChildWidthMeasureSpec(int var1, int var2, int var3) {
      return getChildMeasureSpec(this.getWidth(), this.getWidthMode(), var2, var3, this.canScrollHorizontally());
   }

   public int getDecorationLengthCrossAxis(View var1) {
      int var2;
      int var3;
      if (this.isMainAxisDirectionHorizontal()) {
         var3 = this.getTopDecorationHeight(var1);
         var2 = this.getBottomDecorationHeight(var1);
      } else {
         var3 = this.getLeftDecorationWidth(var1);
         var2 = this.getRightDecorationWidth(var1);
      }

      return var3 + var2;
   }

   public int getDecorationLengthMainAxis(View var1, int var2, int var3) {
      if (this.isMainAxisDirectionHorizontal()) {
         var3 = this.getLeftDecorationWidth(var1);
         var2 = this.getRightDecorationWidth(var1);
      } else {
         var3 = this.getTopDecorationHeight(var1);
         var2 = this.getBottomDecorationHeight(var1);
      }

      return var3 + var2;
   }

   public int getFlexDirection() {
      return this.mFlexDirection;
   }

   public View getFlexItemAt(int var1) {
      View var2 = (View)this.mViewCache.get(var1);
      return var2 != null ? var2 : this.mRecycler.getViewForPosition(var1);
   }

   public int getFlexItemCount() {
      return this.mState.getItemCount();
   }

   public List<FlexLine> getFlexLines() {
      ArrayList var3 = new ArrayList(this.mFlexLines.size());
      int var2 = this.mFlexLines.size();

      for(int var1 = 0; var1 < var2; ++var1) {
         FlexLine var4 = (FlexLine)this.mFlexLines.get(var1);
         if (var4.getItemCount() != 0) {
            var3.add(var4);
         }
      }

      return var3;
   }

   public List<FlexLine> getFlexLinesInternal() {
      return this.mFlexLines;
   }

   public int getFlexWrap() {
      return this.mFlexWrap;
   }

   public int getJustifyContent() {
      return this.mJustifyContent;
   }

   public int getLargestMainSize() {
      int var2 = this.mFlexLines.size();
      int var1 = 0;
      if (var2 == 0) {
         return 0;
      } else {
         var2 = Integer.MIN_VALUE;

         for(int var3 = this.mFlexLines.size(); var1 < var3; ++var1) {
            var2 = Math.max(var2, ((FlexLine)this.mFlexLines.get(var1)).mMainSize);
         }

         return var2;
      }
   }

   public int getMaxLine() {
      return this.mMaxLine;
   }

   int getPositionToFlexLineIndex(int var1) {
      return this.mFlexboxHelper.mIndexToFlexLine[var1];
   }

   public boolean getRecycleChildrenOnDetach() {
      return this.mRecycleChildrenOnDetach;
   }

   public View getReorderedFlexItemAt(int var1) {
      return this.getFlexItemAt(var1);
   }

   public int getSumOfCrossSize() {
      int var3 = this.mFlexLines.size();
      int var1 = 0;

      int var2;
      for(var2 = 0; var1 < var3; ++var1) {
         var2 += ((FlexLine)this.mFlexLines.get(var1)).mCrossSize;
      }

      return var2;
   }

   public boolean isAutoMeasureEnabled() {
      return true;
   }

   boolean isLayoutRtl() {
      return this.mIsRtl;
   }

   public boolean isMainAxisDirectionHorizontal() {
      int var1 = this.mFlexDirection;
      boolean var3 = true;
      boolean var2 = var3;
      if (var1 != 0) {
         if (var1 == 1) {
            var2 = var3;
         } else {
            var2 = false;
         }
      }

      return var2;
   }

   public void onAdapterChanged(RecyclerView.Adapter var1, RecyclerView.Adapter var2) {
      this.removeAllViews();
   }

   public void onAttachedToWindow(RecyclerView var1) {
      super.onAttachedToWindow(var1);
      this.mParent = (View)var1.getParent();
   }

   public void onDetachedFromWindow(RecyclerView var1, RecyclerView.Recycler var2) {
      super.onDetachedFromWindow(var1, var2);
      if (this.mRecycleChildrenOnDetach) {
         this.removeAndRecycleAllViews(var2);
         var2.clear();
      }

   }

   public void onItemsAdded(RecyclerView var1, int var2, int var3) {
      super.onItemsAdded(var1, var2, var3);
      this.updateDirtyPosition(var2);
   }

   public void onItemsMoved(RecyclerView var1, int var2, int var3, int var4) {
      super.onItemsMoved(var1, var2, var3, var4);
      this.updateDirtyPosition(Math.min(var2, var3));
   }

   public void onItemsRemoved(RecyclerView var1, int var2, int var3) {
      super.onItemsRemoved(var1, var2, var3);
      this.updateDirtyPosition(var2);
   }

   public void onItemsUpdated(RecyclerView var1, int var2, int var3) {
      super.onItemsUpdated(var1, var2, var3);
      this.updateDirtyPosition(var2);
   }

   public void onItemsUpdated(RecyclerView var1, int var2, int var3, Object var4) {
      super.onItemsUpdated(var1, var2, var3, var4);
      this.updateDirtyPosition(var2);
   }

   public void onLayoutChildren(RecyclerView.Recycler var1, RecyclerView.State var2) {
      this.mRecycler = var1;
      this.mState = var2;
      int var3 = var2.getItemCount();
      if (var3 != 0 || !var2.isPreLayout()) {
         this.resolveLayoutDirection();
         this.ensureOrientationHelper();
         this.ensureLayoutState();
         this.mFlexboxHelper.ensureMeasureSpecCache(var3);
         this.mFlexboxHelper.ensureMeasuredSizeCache(var3);
         this.mFlexboxHelper.ensureIndexToFlexLine(var3);
         this.mLayoutState.mShouldRecycle = false;
         SavedState var5 = this.mPendingSavedState;
         if (var5 != null && var5.hasValidAnchor(var3)) {
            this.mPendingScrollPosition = this.mPendingSavedState.mAnchorPosition;
         }

         if (!this.mAnchorInfo.mValid || this.mPendingScrollPosition != -1 || this.mPendingSavedState != null) {
            this.mAnchorInfo.reset();
            this.updateAnchorInfoForLayout(var2, this.mAnchorInfo);
            this.mAnchorInfo.mValid = true;
         }

         this.detachAndScrapAttachedViews(var1);
         if (this.mAnchorInfo.mLayoutFromEnd) {
            this.updateLayoutStateToFillStart(this.mAnchorInfo, false, true);
         } else {
            this.updateLayoutStateToFillEnd(this.mAnchorInfo, false, true);
         }

         this.updateFlexLines(var3);
         this.fill(var1, var2, this.mLayoutState);
         int var4;
         if (this.mAnchorInfo.mLayoutFromEnd) {
            var3 = this.mLayoutState.mOffset;
            this.updateLayoutStateToFillEnd(this.mAnchorInfo, true, false);
            this.fill(var1, var2, this.mLayoutState);
            var4 = this.mLayoutState.mOffset;
         } else {
            var4 = this.mLayoutState.mOffset;
            this.updateLayoutStateToFillStart(this.mAnchorInfo, true, false);
            this.fill(var1, var2, this.mLayoutState);
            var3 = this.mLayoutState.mOffset;
         }

         if (this.getChildCount() > 0) {
            if (this.mAnchorInfo.mLayoutFromEnd) {
               this.fixLayoutStartGap(var3 + this.fixLayoutEndGap(var4, var1, var2, true), var1, var2, false);
            } else {
               this.fixLayoutEndGap(var4 + this.fixLayoutStartGap(var3, var1, var2, true), var1, var2, false);
            }
         }

      }
   }

   public void onLayoutCompleted(RecyclerView.State var1) {
      super.onLayoutCompleted(var1);
      this.mPendingSavedState = null;
      this.mPendingScrollPosition = -1;
      this.mPendingScrollPositionOffset = Integer.MIN_VALUE;
      this.mDirtyPosition = -1;
      this.mAnchorInfo.reset();
      this.mViewCache.clear();
   }

   public void onNewFlexItemAdded(View var1, int var2, int var3, FlexLine var4) {
      this.calculateItemDecorationsForChild(var1, TEMP_RECT);
      if (this.isMainAxisDirectionHorizontal()) {
         var2 = this.getLeftDecorationWidth(var1) + this.getRightDecorationWidth(var1);
         var4.mMainSize += var2;
         var4.mDividerLengthInMainSize += var2;
      } else {
         var2 = this.getTopDecorationHeight(var1) + this.getBottomDecorationHeight(var1);
         var4.mMainSize += var2;
         var4.mDividerLengthInMainSize += var2;
      }

   }

   public void onNewFlexLineAdded(FlexLine var1) {
   }

   public void onRestoreInstanceState(Parcelable var1) {
      if (var1 instanceof SavedState) {
         this.mPendingSavedState = (SavedState)var1;
         this.requestLayout();
      }

   }

   public Parcelable onSaveInstanceState() {
      if (this.mPendingSavedState != null) {
         return new SavedState(this.mPendingSavedState);
      } else {
         SavedState var1 = new SavedState();
         if (this.getChildCount() > 0) {
            View var2 = this.getChildClosestToStart();
            var1.mAnchorPosition = this.getPosition(var2);
            var1.mAnchorOffset = this.mOrientationHelper.getDecoratedStart(var2) - this.mOrientationHelper.getStartAfterPadding();
         } else {
            var1.invalidateAnchor();
         }

         return var1;
      }
   }

   public int scrollHorizontallyBy(int var1, RecyclerView.Recycler var2, RecyclerView.State var3) {
      if (this.isMainAxisDirectionHorizontal() && this.mFlexWrap != 0) {
         var1 = this.handleScrollingSubOrientation(var1);
         FlexboxLayoutManager.AnchorInfo.access$2412(this.mAnchorInfo, var1);
         this.mSubOrientationHelper.offsetChildren(-var1);
         return var1;
      } else {
         var1 = this.handleScrollingMainOrientation(var1, var2, var3);
         this.mViewCache.clear();
         return var1;
      }
   }

   public void scrollToPosition(int var1) {
      this.mPendingScrollPosition = var1;
      this.mPendingScrollPositionOffset = Integer.MIN_VALUE;
      SavedState var2 = this.mPendingSavedState;
      if (var2 != null) {
         var2.invalidateAnchor();
      }

      this.requestLayout();
   }

   public int scrollVerticallyBy(int var1, RecyclerView.Recycler var2, RecyclerView.State var3) {
      if (this.isMainAxisDirectionHorizontal() || this.mFlexWrap == 0 && !this.isMainAxisDirectionHorizontal()) {
         var1 = this.handleScrollingMainOrientation(var1, var2, var3);
         this.mViewCache.clear();
         return var1;
      } else {
         var1 = this.handleScrollingSubOrientation(var1);
         FlexboxLayoutManager.AnchorInfo.access$2412(this.mAnchorInfo, var1);
         this.mSubOrientationHelper.offsetChildren(-var1);
         return var1;
      }
   }

   public void setAlignContent(int var1) {
      throw new UnsupportedOperationException("Setting the alignContent in the FlexboxLayoutManager is not supported. Use FlexboxLayout if you need to use this attribute.");
   }

   public void setAlignItems(int var1) {
      int var2 = this.mAlignItems;
      if (var2 != var1) {
         if (var2 == 4 || var1 == 4) {
            this.removeAllViews();
            this.clearFlexLines();
         }

         this.mAlignItems = var1;
         this.requestLayout();
      }

   }

   public void setFlexDirection(int var1) {
      if (this.mFlexDirection != var1) {
         this.removeAllViews();
         this.mFlexDirection = var1;
         this.mOrientationHelper = null;
         this.mSubOrientationHelper = null;
         this.clearFlexLines();
         this.requestLayout();
      }

   }

   public void setFlexLines(List<FlexLine> var1) {
      this.mFlexLines = var1;
   }

   public void setFlexWrap(int var1) {
      if (var1 == 2) {
         throw new UnsupportedOperationException("wrap_reverse is not supported in FlexboxLayoutManager");
      } else {
         int var2 = this.mFlexWrap;
         if (var2 != var1) {
            if (var2 == 0 || var1 == 0) {
               this.removeAllViews();
               this.clearFlexLines();
            }

            this.mFlexWrap = var1;
            this.mOrientationHelper = null;
            this.mSubOrientationHelper = null;
            this.requestLayout();
         }

      }
   }

   public void setJustifyContent(int var1) {
      if (this.mJustifyContent != var1) {
         this.mJustifyContent = var1;
         this.requestLayout();
      }

   }

   public void setMaxLine(int var1) {
      if (this.mMaxLine != var1) {
         this.mMaxLine = var1;
         this.requestLayout();
      }

   }

   public void setRecycleChildrenOnDetach(boolean var1) {
      this.mRecycleChildrenOnDetach = var1;
   }

   public void smoothScrollToPosition(RecyclerView var1, RecyclerView.State var2, int var3) {
      LinearSmoothScroller var4 = new LinearSmoothScroller(var1.getContext());
      var4.setTargetPosition(var3);
      this.startSmoothScroll(var4);
   }

   public void updateViewCache(int var1, View var2) {
      this.mViewCache.put(var1, var2);
   }

   private class AnchorInfo {
      static final boolean $assertionsDisabled = false;
      private boolean mAssignedFromSavedState;
      private int mCoordinate;
      private int mFlexLinePosition;
      private boolean mLayoutFromEnd;
      private int mPerpendicularCoordinate;
      private int mPosition;
      private boolean mValid;
      final FlexboxLayoutManager this$0;

      private AnchorInfo(FlexboxLayoutManager var1) {
         this.this$0 = var1;
         this.mPerpendicularCoordinate = 0;
      }

      // $FF: synthetic method
      AnchorInfo(FlexboxLayoutManager var1, Object var2) {
         this(var1);
      }

      // $FF: synthetic method
      static int access$2412(AnchorInfo var0, int var1) {
         var1 += var0.mPerpendicularCoordinate;
         var0.mPerpendicularCoordinate = var1;
         return var1;
      }

      private void assignCoordinateFromPadding() {
         int var1;
         if (!this.this$0.isMainAxisDirectionHorizontal() && this.this$0.mIsRtl) {
            if (this.mLayoutFromEnd) {
               var1 = this.this$0.mOrientationHelper.getEndAfterPadding();
            } else {
               var1 = this.this$0.getWidth() - this.this$0.mOrientationHelper.getStartAfterPadding();
            }

            this.mCoordinate = var1;
         } else {
            if (this.mLayoutFromEnd) {
               var1 = this.this$0.mOrientationHelper.getEndAfterPadding();
            } else {
               var1 = this.this$0.mOrientationHelper.getStartAfterPadding();
            }

            this.mCoordinate = var1;
         }

      }

      private void assignFromView(View var1) {
         OrientationHelper var5;
         if (this.this$0.mFlexWrap == 0) {
            var5 = this.this$0.mSubOrientationHelper;
         } else {
            var5 = this.this$0.mOrientationHelper;
         }

         if (!this.this$0.isMainAxisDirectionHorizontal() && this.this$0.mIsRtl) {
            if (this.mLayoutFromEnd) {
               this.mCoordinate = var5.getDecoratedStart(var1) + var5.getTotalSpaceChange();
            } else {
               this.mCoordinate = var5.getDecoratedEnd(var1);
            }
         } else if (this.mLayoutFromEnd) {
            this.mCoordinate = var5.getDecoratedEnd(var1) + var5.getTotalSpaceChange();
         } else {
            this.mCoordinate = var5.getDecoratedStart(var1);
         }

         this.mPosition = this.this$0.getPosition(var1);
         byte var3 = 0;
         this.mAssignedFromSavedState = false;
         int[] var6 = this.this$0.mFlexboxHelper.mIndexToFlexLine;
         int var2 = this.mPosition;
         if (var2 == -1) {
            var2 = 0;
         }

         int var4 = var6[var2];
         var2 = var3;
         if (var4 != -1) {
            var2 = var4;
         }

         this.mFlexLinePosition = var2;
         if (this.this$0.mFlexLines.size() > this.mFlexLinePosition) {
            this.mPosition = ((FlexLine)this.this$0.mFlexLines.get(this.mFlexLinePosition)).mFirstIndex;
         }

      }

      private void reset() {
         this.mPosition = -1;
         this.mFlexLinePosition = -1;
         this.mCoordinate = Integer.MIN_VALUE;
         boolean var3 = false;
         boolean var4 = false;
         boolean var1 = false;
         boolean var2 = false;
         this.mValid = false;
         this.mAssignedFromSavedState = false;
         if (this.this$0.isMainAxisDirectionHorizontal()) {
            if (this.this$0.mFlexWrap == 0) {
               var1 = var2;
               if (this.this$0.mFlexDirection == 1) {
                  var1 = true;
               }

               this.mLayoutFromEnd = var1;
            } else {
               var1 = var3;
               if (this.this$0.mFlexWrap == 2) {
                  var1 = true;
               }

               this.mLayoutFromEnd = var1;
            }
         } else if (this.this$0.mFlexWrap == 0) {
            var1 = var4;
            if (this.this$0.mFlexDirection == 3) {
               var1 = true;
            }

            this.mLayoutFromEnd = var1;
         } else {
            if (this.this$0.mFlexWrap == 2) {
               var1 = true;
            }

            this.mLayoutFromEnd = var1;
         }

      }

      public String toString() {
         StringBuilder var1 = new StringBuilder();
         var1.append("AnchorInfo{mPosition=");
         var1.append(this.mPosition);
         var1.append(", mFlexLinePosition=");
         var1.append(this.mFlexLinePosition);
         var1.append(", mCoordinate=");
         var1.append(this.mCoordinate);
         var1.append(", mPerpendicularCoordinate=");
         var1.append(this.mPerpendicularCoordinate);
         var1.append(", mLayoutFromEnd=");
         var1.append(this.mLayoutFromEnd);
         var1.append(", mValid=");
         var1.append(this.mValid);
         var1.append(", mAssignedFromSavedState=");
         var1.append(this.mAssignedFromSavedState);
         var1.append('}');
         return var1.toString();
      }
   }

   public static class LayoutParams extends RecyclerView.LayoutParams implements FlexItem {
      public static final Parcelable.Creator<LayoutParams> CREATOR = new Parcelable.Creator<LayoutParams>() {
         public LayoutParams createFromParcel(Parcel var1) {
            return new LayoutParams(var1);
         }

         public LayoutParams[] newArray(int var1) {
            return new LayoutParams[var1];
         }
      };
      private int mAlignSelf = -1;
      private float mFlexBasisPercent = -1.0F;
      private float mFlexGrow = 0.0F;
      private float mFlexShrink = 1.0F;
      private int mMaxHeight = 16777215;
      private int mMaxWidth = 16777215;
      private int mMinHeight;
      private int mMinWidth;
      private boolean mWrapBefore;

      public LayoutParams(int var1, int var2) {
         super(var1, var2);
      }

      public LayoutParams(Context var1, AttributeSet var2) {
         super(var1, var2);
      }

      protected LayoutParams(Parcel var1) {
         super(-2, -2);
         this.mFlexGrow = var1.readFloat();
         this.mFlexShrink = var1.readFloat();
         this.mAlignSelf = var1.readInt();
         this.mFlexBasisPercent = var1.readFloat();
         this.mMinWidth = var1.readInt();
         this.mMinHeight = var1.readInt();
         this.mMaxWidth = var1.readInt();
         this.mMaxHeight = var1.readInt();
         boolean var2;
         if (var1.readByte() != 0) {
            var2 = true;
         } else {
            var2 = false;
         }

         this.mWrapBefore = var2;
         this.bottomMargin = var1.readInt();
         this.leftMargin = var1.readInt();
         this.rightMargin = var1.readInt();
         this.topMargin = var1.readInt();
         this.height = var1.readInt();
         this.width = var1.readInt();
      }

      public LayoutParams(ViewGroup.LayoutParams var1) {
         super(var1);
      }

      public LayoutParams(ViewGroup.MarginLayoutParams var1) {
         super(var1);
      }

      public LayoutParams(RecyclerView.LayoutParams var1) {
         super(var1);
      }

      public LayoutParams(LayoutParams var1) {
         super((RecyclerView.LayoutParams)var1);
         this.mFlexGrow = var1.mFlexGrow;
         this.mFlexShrink = var1.mFlexShrink;
         this.mAlignSelf = var1.mAlignSelf;
         this.mFlexBasisPercent = var1.mFlexBasisPercent;
         this.mMinWidth = var1.mMinWidth;
         this.mMinHeight = var1.mMinHeight;
         this.mMaxWidth = var1.mMaxWidth;
         this.mMaxHeight = var1.mMaxHeight;
         this.mWrapBefore = var1.mWrapBefore;
      }

      public int describeContents() {
         return 0;
      }

      public int getAlignSelf() {
         return this.mAlignSelf;
      }

      public float getFlexBasisPercent() {
         return this.mFlexBasisPercent;
      }

      public float getFlexGrow() {
         return this.mFlexGrow;
      }

      public float getFlexShrink() {
         return this.mFlexShrink;
      }

      public int getHeight() {
         return this.height;
      }

      public int getMarginBottom() {
         return this.bottomMargin;
      }

      public int getMarginLeft() {
         return this.leftMargin;
      }

      public int getMarginRight() {
         return this.rightMargin;
      }

      public int getMarginTop() {
         return this.topMargin;
      }

      public int getMaxHeight() {
         return this.mMaxHeight;
      }

      public int getMaxWidth() {
         return this.mMaxWidth;
      }

      public int getMinHeight() {
         return this.mMinHeight;
      }

      public int getMinWidth() {
         return this.mMinWidth;
      }

      public int getOrder() {
         return 1;
      }

      public int getWidth() {
         return this.width;
      }

      public boolean isWrapBefore() {
         return this.mWrapBefore;
      }

      public void setAlignSelf(int var1) {
         this.mAlignSelf = var1;
      }

      public void setFlexBasisPercent(float var1) {
         this.mFlexBasisPercent = var1;
      }

      public void setFlexGrow(float var1) {
         this.mFlexGrow = var1;
      }

      public void setFlexShrink(float var1) {
         this.mFlexShrink = var1;
      }

      public void setHeight(int var1) {
         this.height = var1;
      }

      public void setMaxHeight(int var1) {
         this.mMaxHeight = var1;
      }

      public void setMaxWidth(int var1) {
         this.mMaxWidth = var1;
      }

      public void setMinHeight(int var1) {
         this.mMinHeight = var1;
      }

      public void setMinWidth(int var1) {
         this.mMinWidth = var1;
      }

      public void setOrder(int var1) {
         throw new UnsupportedOperationException("Setting the order in the FlexboxLayoutManager is not supported. Use FlexboxLayout if you need to reorder using the attribute.");
      }

      public void setWidth(int var1) {
         this.width = var1;
      }

      public void setWrapBefore(boolean var1) {
         this.mWrapBefore = var1;
      }

      public void writeToParcel(Parcel var1, int var2) {
         var1.writeFloat(this.mFlexGrow);
         var1.writeFloat(this.mFlexShrink);
         var1.writeInt(this.mAlignSelf);
         var1.writeFloat(this.mFlexBasisPercent);
         var1.writeInt(this.mMinWidth);
         var1.writeInt(this.mMinHeight);
         var1.writeInt(this.mMaxWidth);
         var1.writeInt(this.mMaxHeight);
         var1.writeByte(this.mWrapBefore);
         var1.writeInt(this.bottomMargin);
         var1.writeInt(this.leftMargin);
         var1.writeInt(this.rightMargin);
         var1.writeInt(this.topMargin);
         var1.writeInt(this.height);
         var1.writeInt(this.width);
      }
   }

   private static class LayoutState {
      private static final int ITEM_DIRECTION_TAIL = 1;
      private static final int LAYOUT_END = 1;
      private static final int LAYOUT_START = -1;
      private static final int SCROLLING_OFFSET_NaN = Integer.MIN_VALUE;
      private int mAvailable;
      private int mFlexLinePosition;
      private boolean mInfinite;
      private int mItemDirection;
      private int mLastScrollDelta;
      private int mLayoutDirection;
      private int mOffset;
      private int mPosition;
      private int mScrollingOffset;
      private boolean mShouldRecycle;

      private LayoutState() {
         this.mItemDirection = 1;
         this.mLayoutDirection = 1;
      }

      // $FF: synthetic method
      LayoutState(Object var1) {
         this();
      }

      // $FF: synthetic method
      static int access$1012(LayoutState var0, int var1) {
         var1 += var0.mOffset;
         var0.mOffset = var1;
         return var1;
      }

      // $FF: synthetic method
      static int access$1020(LayoutState var0, int var1) {
         var1 = var0.mOffset - var1;
         var0.mOffset = var1;
         return var1;
      }

      // $FF: synthetic method
      static int access$1220(LayoutState var0, int var1) {
         var1 = var0.mAvailable - var1;
         var0.mAvailable = var1;
         return var1;
      }

      // $FF: synthetic method
      static int access$1508(LayoutState var0) {
         int var1 = var0.mFlexLinePosition++;
         return var1;
      }

      // $FF: synthetic method
      static int access$1510(LayoutState var0) {
         int var1 = var0.mFlexLinePosition--;
         return var1;
      }

      // $FF: synthetic method
      static int access$1512(LayoutState var0, int var1) {
         var1 += var0.mFlexLinePosition;
         var0.mFlexLinePosition = var1;
         return var1;
      }

      // $FF: synthetic method
      static int access$2012(LayoutState var0, int var1) {
         var1 += var0.mScrollingOffset;
         var0.mScrollingOffset = var1;
         return var1;
      }

      // $FF: synthetic method
      static int access$2212(LayoutState var0, int var1) {
         var1 += var0.mPosition;
         var0.mPosition = var1;
         return var1;
      }

      // $FF: synthetic method
      static int access$2220(LayoutState var0, int var1) {
         var1 = var0.mPosition - var1;
         var0.mPosition = var1;
         return var1;
      }

      private boolean hasMore(RecyclerView.State var1, List<FlexLine> var2) {
         int var3 = this.mPosition;
         boolean var4;
         if (var3 >= 0 && var3 < var1.getItemCount()) {
            var3 = this.mFlexLinePosition;
            if (var3 >= 0 && var3 < var2.size()) {
               var4 = true;
               return var4;
            }
         }

         var4 = false;
         return var4;
      }

      public String toString() {
         StringBuilder var1 = new StringBuilder();
         var1.append("LayoutState{mAvailable=");
         var1.append(this.mAvailable);
         var1.append(", mFlexLinePosition=");
         var1.append(this.mFlexLinePosition);
         var1.append(", mPosition=");
         var1.append(this.mPosition);
         var1.append(", mOffset=");
         var1.append(this.mOffset);
         var1.append(", mScrollingOffset=");
         var1.append(this.mScrollingOffset);
         var1.append(", mLastScrollDelta=");
         var1.append(this.mLastScrollDelta);
         var1.append(", mItemDirection=");
         var1.append(this.mItemDirection);
         var1.append(", mLayoutDirection=");
         var1.append(this.mLayoutDirection);
         var1.append('}');
         return var1.toString();
      }
   }

   private static class SavedState implements Parcelable {
      public static final Parcelable.Creator<SavedState> CREATOR = new Parcelable.Creator<SavedState>() {
         public SavedState createFromParcel(Parcel var1) {
            return new SavedState(var1);
         }

         public SavedState[] newArray(int var1) {
            return new SavedState[var1];
         }
      };
      private int mAnchorOffset;
      private int mAnchorPosition;

      SavedState() {
      }

      private SavedState(Parcel var1) {
         this.mAnchorPosition = var1.readInt();
         this.mAnchorOffset = var1.readInt();
      }

      // $FF: synthetic method
      SavedState(Parcel var1, Object var2) {
         this(var1);
      }

      private SavedState(SavedState var1) {
         this.mAnchorPosition = var1.mAnchorPosition;
         this.mAnchorOffset = var1.mAnchorOffset;
      }

      // $FF: synthetic method
      SavedState(SavedState var1, Object var2) {
         this(var1);
      }

      private boolean hasValidAnchor(int var1) {
         int var2 = this.mAnchorPosition;
         boolean var3;
         if (var2 >= 0 && var2 < var1) {
            var3 = true;
         } else {
            var3 = false;
         }

         return var3;
      }

      private void invalidateAnchor() {
         this.mAnchorPosition = -1;
      }

      public int describeContents() {
         return 0;
      }

      public String toString() {
         StringBuilder var1 = new StringBuilder();
         var1.append("SavedState{mAnchorPosition=");
         var1.append(this.mAnchorPosition);
         var1.append(", mAnchorOffset=");
         var1.append(this.mAnchorOffset);
         var1.append('}');
         return var1.toString();
      }

      public void writeToParcel(Parcel var1, int var2) {
         var1.writeInt(this.mAnchorPosition);
         var1.writeInt(this.mAnchorOffset);
      }
   }
}
