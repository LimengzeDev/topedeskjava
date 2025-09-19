package androidx.recyclerview.widget;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.View.MeasureSpec;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import java.util.Arrays;

public class GridLayoutManager extends LinearLayoutManager {
   private static final boolean DEBUG = false;
   public static final int DEFAULT_SPAN_COUNT = -1;
   private static final String TAG = "GridLayoutManager";
   int[] mCachedBorders;
   final Rect mDecorInsets = new Rect();
   boolean mPendingSpanCountChange = false;
   final SparseIntArray mPreLayoutSpanIndexCache = new SparseIntArray();
   final SparseIntArray mPreLayoutSpanSizeCache = new SparseIntArray();
   View[] mSet;
   int mSpanCount = -1;
   SpanSizeLookup mSpanSizeLookup = new DefaultSpanSizeLookup();
   private boolean mUsingSpansToEstimateScrollBarDimensions;

   public GridLayoutManager(Context var1, int var2) {
      super(var1);
      this.setSpanCount(var2);
   }

   public GridLayoutManager(Context var1, int var2, int var3, boolean var4) {
      super(var1, var3, var4);
      this.setSpanCount(var2);
   }

   public GridLayoutManager(Context var1, AttributeSet var2, int var3, int var4) {
      super(var1, var2, var3, var4);
      this.setSpanCount(getProperties(var1, var2, var3, var4).spanCount);
   }

   private void assignSpans(RecyclerView.Recycler var1, RecyclerView.State var2, int var3, boolean var4) {
      int var7 = 0;
      int var5 = -1;
      byte var6;
      if (var4) {
         byte var8 = 0;
         var6 = 1;
         var5 = var3;
         var3 = var8;
      } else {
         --var3;
         var6 = -1;
      }

      while(var3 != var5) {
         View var10 = this.mSet[var3];
         LayoutParams var9 = (LayoutParams)var10.getLayoutParams();
         var9.mSpanSize = this.getSpanSize(var1, var2, this.getPosition(var10));
         var9.mSpanIndex = var7;
         var7 += var9.mSpanSize;
         var3 += var6;
      }

   }

   private void cachePreLayoutSpanMapping() {
      int var2 = this.getChildCount();

      for(int var1 = 0; var1 < var2; ++var1) {
         LayoutParams var4 = (LayoutParams)this.getChildAt(var1).getLayoutParams();
         int var3 = var4.getViewLayoutPosition();
         this.mPreLayoutSpanSizeCache.put(var3, var4.getSpanSize());
         this.mPreLayoutSpanIndexCache.put(var3, var4.getSpanIndex());
      }

   }

   private void calculateItemBorders(int var1) {
      this.mCachedBorders = calculateItemBorders(this.mCachedBorders, this.mSpanCount, var1);
   }

   static int[] calculateItemBorders(int[] var0, int var1, int var2) {
      int var4;
      int[] var8;
      label29: {
         var4 = 1;
         if (var0 != null && var0.length == var1 + 1) {
            var8 = var0;
            if (var0[var0.length - 1] == var2) {
               break label29;
            }
         }

         var8 = new int[var1 + 1];
      }

      int var5 = 0;
      var8[0] = 0;
      int var6 = var2 / var1;
      int var7 = var2 % var1;
      int var3 = 0;

      for(var2 = var5; var4 <= var1; ++var4) {
         var2 += var7;
         if (var2 > 0 && var1 - var2 < var7) {
            var5 = var6 + 1;
            var2 -= var1;
         } else {
            var5 = var6;
         }

         var3 += var5;
         var8[var4] = var3;
      }

      return var8;
   }

   private void clearPreLayoutSpanMappingCache() {
      this.mPreLayoutSpanSizeCache.clear();
      this.mPreLayoutSpanIndexCache.clear();
   }

   private int computeScrollOffsetWithSpanInfo(RecyclerView.State var1) {
      if (this.getChildCount() != 0 && var1.getItemCount() != 0) {
         this.ensureLayoutState();
         boolean var7 = this.isSmoothScrollbarEnabled();
         View var9 = this.findFirstVisibleChildClosestToStart(var7 ^ true, true);
         View var8 = this.findFirstVisibleChildClosestToEnd(var7 ^ true, true);
         if (var9 != null && var8 != null) {
            int var5 = this.mSpanSizeLookup.getCachedSpanGroupIndex(this.getPosition(var9), this.mSpanCount);
            int var4 = this.mSpanSizeLookup.getCachedSpanGroupIndex(this.getPosition(var8), this.mSpanCount);
            int var3 = Math.min(var5, var4);
            var5 = Math.max(var5, var4);
            var4 = this.mSpanSizeLookup.getCachedSpanGroupIndex(var1.getItemCount() - 1, this.mSpanCount);
            if (this.mShouldReverseLayout) {
               var3 = Math.max(0, var4 + 1 - var5 - 1);
            } else {
               var3 = Math.max(0, var3);
            }

            if (!var7) {
               return var3;
            }

            var5 = Math.abs(this.mOrientationHelper.getDecoratedEnd(var8) - this.mOrientationHelper.getDecoratedStart(var9));
            var4 = this.mSpanSizeLookup.getCachedSpanGroupIndex(this.getPosition(var9), this.mSpanCount);
            int var6 = this.mSpanSizeLookup.getCachedSpanGroupIndex(this.getPosition(var8), this.mSpanCount);
            float var2 = (float)var5 / (float)(var6 - var4 + 1);
            return Math.round((float)var3 * var2 + (float)(this.mOrientationHelper.getStartAfterPadding() - this.mOrientationHelper.getDecoratedStart(var9)));
         }
      }

      return 0;
   }

   private int computeScrollRangeWithSpanInfo(RecyclerView.State var1) {
      if (this.getChildCount() != 0 && var1.getItemCount() != 0) {
         this.ensureLayoutState();
         View var8 = this.findFirstVisibleChildClosestToStart(this.isSmoothScrollbarEnabled() ^ true, true);
         View var7 = this.findFirstVisibleChildClosestToEnd(this.isSmoothScrollbarEnabled() ^ true, true);
         if (var8 != null && var7 != null) {
            if (!this.isSmoothScrollbarEnabled()) {
               return this.mSpanSizeLookup.getCachedSpanGroupIndex(var1.getItemCount() - 1, this.mSpanCount) + 1;
            }

            int var4 = this.mOrientationHelper.getDecoratedEnd(var7);
            int var2 = this.mOrientationHelper.getDecoratedStart(var8);
            int var5 = this.mSpanSizeLookup.getCachedSpanGroupIndex(this.getPosition(var8), this.mSpanCount);
            int var6 = this.mSpanSizeLookup.getCachedSpanGroupIndex(this.getPosition(var7), this.mSpanCount);
            int var3 = this.mSpanSizeLookup.getCachedSpanGroupIndex(var1.getItemCount() - 1, this.mSpanCount);
            return (int)((float)(var4 - var2) / (float)(var6 - var5 + 1) * (float)(var3 + 1));
         }
      }

      return 0;
   }

   private void ensureAnchorIsInCorrectSpan(RecyclerView.Recycler var1, RecyclerView.State var2, LinearLayoutManager.AnchorInfo var3, int var4) {
      boolean var5;
      if (var4 == 1) {
         var5 = true;
      } else {
         var5 = false;
      }

      var4 = this.getSpanIndex(var1, var2, var3.mPosition);
      if (var5) {
         while(var4 > 0 && var3.mPosition > 0) {
            --var3.mPosition;
            var4 = this.getSpanIndex(var1, var2, var3.mPosition);
         }
      } else {
         int var8 = var2.getItemCount();

         int var6;
         int var9;
         for(var9 = var3.mPosition; var9 < var8 - 1; var4 = var6) {
            int var7 = var9 + 1;
            var6 = this.getSpanIndex(var1, var2, var7);
            if (var6 <= var4) {
               break;
            }

            var9 = var7;
         }

         var3.mPosition = var9;
      }

   }

   private void ensureViewSet() {
      View[] var1 = this.mSet;
      if (var1 == null || var1.length != this.mSpanCount) {
         this.mSet = new View[this.mSpanCount];
      }

   }

   private int getSpanGroupIndex(RecyclerView.Recycler var1, RecyclerView.State var2, int var3) {
      if (!var2.isPreLayout()) {
         return this.mSpanSizeLookup.getCachedSpanGroupIndex(var3, this.mSpanCount);
      } else {
         int var4 = var1.convertPreLayoutPositionToPostLayout(var3);
         if (var4 == -1) {
            StringBuilder var5 = new StringBuilder();
            var5.append("Cannot find span size for pre layout position. ");
            var5.append(var3);
            Log.w("GridLayoutManager", var5.toString());
            return 0;
         } else {
            return this.mSpanSizeLookup.getCachedSpanGroupIndex(var4, this.mSpanCount);
         }
      }
   }

   private int getSpanIndex(RecyclerView.Recycler var1, RecyclerView.State var2, int var3) {
      if (!var2.isPreLayout()) {
         return this.mSpanSizeLookup.getCachedSpanIndex(var3, this.mSpanCount);
      } else {
         int var4 = this.mPreLayoutSpanIndexCache.get(var3, -1);
         if (var4 != -1) {
            return var4;
         } else {
            var4 = var1.convertPreLayoutPositionToPostLayout(var3);
            if (var4 == -1) {
               StringBuilder var5 = new StringBuilder();
               var5.append("Cannot find span size for pre layout position. It is not cached, not in the adapter. Pos:");
               var5.append(var3);
               Log.w("GridLayoutManager", var5.toString());
               return 0;
            } else {
               return this.mSpanSizeLookup.getCachedSpanIndex(var4, this.mSpanCount);
            }
         }
      }
   }

   private int getSpanSize(RecyclerView.Recycler var1, RecyclerView.State var2, int var3) {
      if (!var2.isPreLayout()) {
         return this.mSpanSizeLookup.getSpanSize(var3);
      } else {
         int var4 = this.mPreLayoutSpanSizeCache.get(var3, -1);
         if (var4 != -1) {
            return var4;
         } else {
            var4 = var1.convertPreLayoutPositionToPostLayout(var3);
            if (var4 == -1) {
               StringBuilder var5 = new StringBuilder();
               var5.append("Cannot find span size for pre layout position. It is not cached, not in the adapter. Pos:");
               var5.append(var3);
               Log.w("GridLayoutManager", var5.toString());
               return 1;
            } else {
               return this.mSpanSizeLookup.getSpanSize(var4);
            }
         }
      }
   }

   private void guessMeasurement(float var1, int var2) {
      this.calculateItemBorders(Math.max(Math.round(var1 * (float)this.mSpanCount), var2));
   }

   private void measureChild(View var1, int var2, boolean var3) {
      LayoutParams var7 = (LayoutParams)var1.getLayoutParams();
      Rect var8 = var7.mDecorInsets;
      int var5 = var8.top + var8.bottom + var7.topMargin + var7.bottomMargin;
      int var4 = var8.left + var8.right + var7.leftMargin + var7.rightMargin;
      int var6 = this.getSpaceForSpanRange(var7.mSpanIndex, var7.mSpanSize);
      if (this.mOrientation == 1) {
         var4 = getChildMeasureSpec(var6, var2, var4, var7.width, false);
         var2 = getChildMeasureSpec(this.mOrientationHelper.getTotalSpace(), this.getHeightMode(), var5, var7.height, true);
      } else {
         var2 = getChildMeasureSpec(var6, var2, var5, var7.height, false);
         var4 = getChildMeasureSpec(this.mOrientationHelper.getTotalSpace(), this.getWidthMode(), var4, var7.width, true);
      }

      this.measureChildWithDecorationsAndMargin(var1, var4, var2, var3);
   }

   private void measureChildWithDecorationsAndMargin(View var1, int var2, int var3, boolean var4) {
      RecyclerView.LayoutParams var5 = (RecyclerView.LayoutParams)var1.getLayoutParams();
      if (var4) {
         var4 = this.shouldReMeasureChild(var1, var2, var3, var5);
      } else {
         var4 = this.shouldMeasureChild(var1, var2, var3, var5);
      }

      if (var4) {
         var1.measure(var2, var3);
      }

   }

   private void updateMeasurements() {
      int var1;
      int var2;
      if (this.getOrientation() == 1) {
         var1 = this.getWidth() - this.getPaddingRight();
         var2 = this.getPaddingLeft();
      } else {
         var1 = this.getHeight() - this.getPaddingBottom();
         var2 = this.getPaddingTop();
      }

      this.calculateItemBorders(var1 - var2);
   }

   public boolean checkLayoutParams(RecyclerView.LayoutParams var1) {
      return var1 instanceof LayoutParams;
   }

   void collectPrefetchPositionsForLayoutState(RecyclerView.State var1, LinearLayoutManager.LayoutState var2, RecyclerView.LayoutManager.LayoutPrefetchRegistry var3) {
      int var5 = this.mSpanCount;

      for(int var4 = 0; var4 < this.mSpanCount && var2.hasMore(var1) && var5 > 0; ++var4) {
         int var6 = var2.mCurrentPosition;
         var3.addPosition(var6, Math.max(0, var2.mScrollingOffset));
         var5 -= this.mSpanSizeLookup.getSpanSize(var6);
         var2.mCurrentPosition += var2.mItemDirection;
      }

   }

   public int computeHorizontalScrollOffset(RecyclerView.State var1) {
      return this.mUsingSpansToEstimateScrollBarDimensions ? this.computeScrollOffsetWithSpanInfo(var1) : super.computeHorizontalScrollOffset(var1);
   }

   public int computeHorizontalScrollRange(RecyclerView.State var1) {
      return this.mUsingSpansToEstimateScrollBarDimensions ? this.computeScrollRangeWithSpanInfo(var1) : super.computeHorizontalScrollRange(var1);
   }

   public int computeVerticalScrollOffset(RecyclerView.State var1) {
      return this.mUsingSpansToEstimateScrollBarDimensions ? this.computeScrollOffsetWithSpanInfo(var1) : super.computeVerticalScrollOffset(var1);
   }

   public int computeVerticalScrollRange(RecyclerView.State var1) {
      return this.mUsingSpansToEstimateScrollBarDimensions ? this.computeScrollRangeWithSpanInfo(var1) : super.computeVerticalScrollRange(var1);
   }

   View findReferenceChild(RecyclerView.Recycler var1, RecyclerView.State var2, int var3, int var4, int var5) {
      this.ensureLayoutState();
      int var7 = this.mOrientationHelper.getStartAfterPadding();
      int var8 = this.mOrientationHelper.getEndAfterPadding();
      byte var6;
      if (var4 > var3) {
         var6 = 1;
      } else {
         var6 = -1;
      }

      View var11 = null;

      View var10;
      View var13;
      for(var10 = null; var3 != var4; var10 = var13) {
         View var14 = this.getChildAt(var3);
         int var9 = this.getPosition(var14);
         View var12 = var11;
         var13 = var10;
         if (var9 >= 0) {
            var12 = var11;
            var13 = var10;
            if (var9 < var5) {
               if (this.getSpanIndex(var1, var2, var9) != 0) {
                  var12 = var11;
                  var13 = var10;
               } else if (((RecyclerView.LayoutParams)var14.getLayoutParams()).isItemRemoved()) {
                  var12 = var11;
                  var13 = var10;
                  if (var10 == null) {
                     var13 = var14;
                     var12 = var11;
                  }
               } else {
                  if (this.mOrientationHelper.getDecoratedStart(var14) < var8 && this.mOrientationHelper.getDecoratedEnd(var14) >= var7) {
                     return var14;
                  }

                  var12 = var11;
                  var13 = var10;
                  if (var11 == null) {
                     var12 = var14;
                     var13 = var10;
                  }
               }
            }
         }

         var3 += var6;
         var11 = var12;
      }

      if (var11 == null) {
         var11 = var10;
      }

      return var11;
   }

   public RecyclerView.LayoutParams generateDefaultLayoutParams() {
      return this.mOrientation == 0 ? new LayoutParams(-2, -1) : new LayoutParams(-1, -2);
   }

   public RecyclerView.LayoutParams generateLayoutParams(Context var1, AttributeSet var2) {
      return new LayoutParams(var1, var2);
   }

   public RecyclerView.LayoutParams generateLayoutParams(ViewGroup.LayoutParams var1) {
      return var1 instanceof ViewGroup.MarginLayoutParams ? new LayoutParams((ViewGroup.MarginLayoutParams)var1) : new LayoutParams(var1);
   }

   public int getColumnCountForAccessibility(RecyclerView.Recycler var1, RecyclerView.State var2) {
      if (this.mOrientation == 1) {
         return this.mSpanCount;
      } else {
         return var2.getItemCount() < 1 ? 0 : this.getSpanGroupIndex(var1, var2, var2.getItemCount() - 1) + 1;
      }
   }

   public int getRowCountForAccessibility(RecyclerView.Recycler var1, RecyclerView.State var2) {
      if (this.mOrientation == 0) {
         return this.mSpanCount;
      } else {
         return var2.getItemCount() < 1 ? 0 : this.getSpanGroupIndex(var1, var2, var2.getItemCount() - 1) + 1;
      }
   }

   int getSpaceForSpanRange(int var1, int var2) {
      int[] var4;
      if (this.mOrientation == 1 && this.isLayoutRTL()) {
         var4 = this.mCachedBorders;
         int var3 = this.mSpanCount;
         return var4[var3 - var1] - var4[var3 - var1 - var2];
      } else {
         var4 = this.mCachedBorders;
         return var4[var2 + var1] - var4[var1];
      }
   }

   public int getSpanCount() {
      return this.mSpanCount;
   }

   public SpanSizeLookup getSpanSizeLookup() {
      return this.mSpanSizeLookup;
   }

   public boolean isUsingSpansToEstimateScrollbarDimensions() {
      return this.mUsingSpansToEstimateScrollBarDimensions;
   }

   void layoutChunk(RecyclerView.Recycler var1, RecyclerView.State var2, LinearLayoutManager.LayoutState var3, LinearLayoutManager.LayoutChunkResult var4) {
      int var15 = this.mOrientationHelper.getModeInOther();
      boolean var10;
      if (var15 != 1073741824) {
         var10 = true;
      } else {
         var10 = false;
      }

      int var11;
      if (this.getChildCount() > 0) {
         var11 = this.mCachedBorders[this.mSpanCount];
      } else {
         var11 = 0;
      }

      if (var10) {
         this.updateMeasurements();
      }

      boolean var16;
      if (var3.mItemDirection == 1) {
         var16 = true;
      } else {
         var16 = false;
      }

      int var8 = this.mSpanCount;
      if (!var16) {
         var8 = this.getSpanIndex(var1, var2, var3.mCurrentPosition) + this.getSpanSize(var1, var2, var3.mCurrentPosition);
      }

      int var9;
      int var12;
      int var13;
      View var17;
      for(var13 = 0; var13 < this.mSpanCount && var3.hasMore(var2) && var8 > 0; ++var13) {
         var12 = var3.mCurrentPosition;
         var9 = this.getSpanSize(var1, var2, var12);
         if (var9 > this.mSpanCount) {
            StringBuilder var18 = new StringBuilder();
            var18.append("Item at position ");
            var18.append(var12);
            var18.append(" requires ");
            var18.append(var9);
            var18.append(" spans but GridLayoutManager has only ");
            var18.append(this.mSpanCount);
            var18.append(" spans.");
            throw new IllegalArgumentException(var18.toString());
         }

         var8 -= var9;
         if (var8 < 0) {
            break;
         }

         var17 = var3.next(var1);
         if (var17 == null) {
            break;
         }

         this.mSet[var13] = var17;
      }

      if (var13 == 0) {
         var4.mFinished = true;
      } else {
         float var5 = 0.0F;
         this.assignSpans(var1, var2, var13, var16);
         var9 = 0;

         float var6;
         int var14;
         View var19;
         LayoutParams var21;
         for(var8 = 0; var9 < var13; var5 = var6) {
            var19 = this.mSet[var9];
            if (var3.mScrapList == null) {
               if (var16) {
                  this.addView(var19);
               } else {
                  this.addView(var19, 0);
               }
            } else if (var16) {
               this.addDisappearingView(var19);
            } else {
               this.addDisappearingView(var19, 0);
            }

            this.calculateItemDecorationsForChild(var19, this.mDecorInsets);
            this.measureChild(var19, var15, false);
            var14 = this.mOrientationHelper.getDecoratedMeasurement(var19);
            var12 = var8;
            if (var14 > var8) {
               var12 = var14;
            }

            var21 = (LayoutParams)var19.getLayoutParams();
            float var7 = (float)this.mOrientationHelper.getDecoratedMeasurementInOther(var19) * 1.0F / (float)var21.mSpanSize;
            var6 = var5;
            if (var7 > var5) {
               var6 = var7;
            }

            ++var9;
            var8 = var12;
         }

         var9 = var8;
         int var24;
         if (var10) {
            this.guessMeasurement(var5, var11);
            var24 = 0;
            var8 = 0;

            while(true) {
               var9 = var8;
               if (var24 >= var13) {
                  break;
               }

               var19 = this.mSet[var24];
               this.measureChild(var19, 1073741824, true);
               var11 = this.mOrientationHelper.getDecoratedMeasurement(var19);
               var9 = var8;
               if (var11 > var8) {
                  var9 = var11;
               }

               ++var24;
               var8 = var9;
            }
         }

         for(var8 = 0; var8 < var13; ++var8) {
            var17 = this.mSet[var8];
            if (this.mOrientationHelper.getDecoratedMeasurement(var17) != var9) {
               var21 = (LayoutParams)var17.getLayoutParams();
               Rect var20 = var21.mDecorInsets;
               var24 = var20.top + var20.bottom + var21.topMargin + var21.bottomMargin;
               var11 = var20.left + var20.right + var21.leftMargin + var21.rightMargin;
               var12 = this.getSpaceForSpanRange(var21.mSpanIndex, var21.mSpanSize);
               if (this.mOrientation == 1) {
                  var11 = getChildMeasureSpec(var12, 1073741824, var11, var21.width, false);
                  var24 = MeasureSpec.makeMeasureSpec(var9 - var24, 1073741824);
               } else {
                  var11 = MeasureSpec.makeMeasureSpec(var9 - var11, 1073741824);
                  var24 = getChildMeasureSpec(var12, 1073741824, var24, var21.height, false);
               }

               this.measureChildWithDecorationsAndMargin(var17, var11, var24, true);
            }
         }

         var14 = 0;
         var4.mConsumed = var9;
         if (this.mOrientation == 1) {
            if (var3.mLayoutDirection == -1) {
               var8 = var3.mOffset;
               var9 = var8 - var9;
            } else {
               var24 = var3.mOffset;
               var8 = var24;
               var24 += var9;
               var9 = var8;
               var8 = var24;
            }

            var11 = 0;
            var24 = 0;
         } else if (var3.mLayoutDirection == -1) {
            var11 = var3.mOffset;
            var24 = var11 - var9;
            var9 = 0;
            var8 = 0;
         } else {
            var24 = var3.mOffset;
            var11 = var9 + var24;
            var8 = 0;
            var9 = 0;
         }

         while(var14 < var13) {
            LayoutParams var22;
            View var23;
            label114: {
               var23 = this.mSet[var14];
               var22 = (LayoutParams)var23.getLayoutParams();
               if (this.mOrientation == 1) {
                  if (!this.isLayoutRTL()) {
                     var24 = this.getPaddingLeft() + this.mCachedBorders[var22.mSpanIndex];
                     var11 = this.mOrientationHelper.getDecoratedMeasurementInOther(var23);
                     var12 = var24;
                     var11 += var24;
                     var24 = var9;
                     var9 = var12;
                     break label114;
                  }

                  var11 = this.getPaddingLeft() + this.mCachedBorders[this.mSpanCount - var22.mSpanIndex];
                  var24 = var11 - this.mOrientationHelper.getDecoratedMeasurementInOther(var23);
                  var12 = var9;
               } else {
                  var8 = this.getPaddingTop() + this.mCachedBorders[var22.mSpanIndex];
                  var9 = this.mOrientationHelper.getDecoratedMeasurementInOther(var23);
                  var12 = var8;
                  var8 += var9;
               }

               var9 = var24;
               var24 = var12;
            }

            this.layoutDecoratedWithMargins(var23, var9, var24, var11, var8);
            if (var22.isItemRemoved() || var22.isItemChanged()) {
               var4.mIgnoreConsumed = true;
            }

            var4.mFocusable |= var23.hasFocusable();
            ++var14;
            var12 = var9;
            var9 = var24;
            var24 = var12;
         }

         Arrays.fill(this.mSet, (Object)null);
      }
   }

   void onAnchorReady(RecyclerView.Recycler var1, RecyclerView.State var2, LinearLayoutManager.AnchorInfo var3, int var4) {
      super.onAnchorReady(var1, var2, var3, var4);
      this.updateMeasurements();
      if (var2.getItemCount() > 0 && !var2.isPreLayout()) {
         this.ensureAnchorIsInCorrectSpan(var1, var2, var3, var4);
      }

      this.ensureViewSet();
   }

   public View onFocusSearchFailed(View var1, int var2, RecyclerView.Recycler var3, RecyclerView.State var4) {
      View var22 = this.findContainingItemView(var1);
      View var21 = null;
      if (var22 == null) {
         return null;
      } else {
         LayoutParams var23 = (LayoutParams)var22.getLayoutParams();
         int var15 = var23.mSpanIndex;
         int var14 = var23.mSpanIndex + var23.mSpanSize;
         if (super.onFocusSearchFailed(var1, var2, var3, var4) == null) {
            return null;
         } else {
            boolean var20;
            if (this.convertFocusDirectionToLayoutDirection(var2) == 1) {
               var20 = true;
            } else {
               var20 = false;
            }

            boolean var25;
            if (var20 != this.mShouldReverseLayout) {
               var25 = true;
            } else {
               var25 = false;
            }

            int var6;
            byte var8;
            if (var25) {
               var2 = this.getChildCount() - 1;
               var6 = -1;
               var8 = -1;
            } else {
               var6 = this.getChildCount();
               var2 = 0;
               var8 = 1;
            }

            boolean var9;
            if (this.mOrientation == 1 && this.isLayoutRTL()) {
               var9 = true;
            } else {
               var9 = false;
            }

            int var16 = this.getSpanGroupIndex(var3, var4, var2);
            int var11 = var2;
            int var7 = 0;
            int var12 = -1;
            var2 = -1;
            int var5 = 0;
            var1 = null;
            int var10 = var6;

            for(var6 = var7; var11 != var10; var11 += var8) {
               var7 = this.getSpanGroupIndex(var3, var4, var11);
               View var27 = this.getChildAt(var11);
               if (var27 == var22) {
                  break;
               }

               if (var27.hasFocusable() && var7 != var16) {
                  if (var21 != null) {
                     break;
                  }
               } else {
                  LayoutParams var24 = (LayoutParams)var27.getLayoutParams();
                  int var18 = var24.mSpanIndex;
                  int var17 = var24.mSpanIndex + var24.mSpanSize;
                  if (var27.hasFocusable() && var18 == var15 && var17 == var14) {
                     return var27;
                  }

                  boolean var26;
                  label143: {
                     if ((!var27.hasFocusable() || var21 != null) && (var27.hasFocusable() || var1 != null)) {
                        label140: {
                           var7 = Math.max(var18, var15);
                           int var19 = Math.min(var17, var14) - var7;
                           if (var27.hasFocusable()) {
                              if (var19 > var6) {
                                 break label140;
                              }

                              if (var19 == var6) {
                                 if (var18 > var12) {
                                    var26 = true;
                                 } else {
                                    var26 = false;
                                 }

                                 if (var9 == var26) {
                                    break label140;
                                 }
                              }
                           } else if (var21 == null) {
                              boolean var13 = true;
                              var26 = true;
                              if (this.isViewPartiallyVisible(var27, false, true)) {
                                 if (var19 > var5) {
                                    var26 = var13;
                                    break label143;
                                 }

                                 if (var19 == var5) {
                                    if (var18 <= var2) {
                                       var26 = false;
                                    }

                                    if (var9 == var26) {
                                       break label140;
                                    }
                                 }
                              }
                           }

                           var26 = false;
                           break label143;
                        }
                     }

                     var26 = true;
                  }

                  if (var26) {
                     if (var27.hasFocusable()) {
                        var12 = var24.mSpanIndex;
                        var6 = Math.min(var17, var14) - Math.max(var18, var15);
                        var21 = var27;
                     } else {
                        var2 = var24.mSpanIndex;
                        var5 = Math.min(var17, var14) - Math.max(var18, var15);
                        var1 = var27;
                     }
                  }
               }
            }

            if (var21 == null) {
               var21 = var1;
            }

            return var21;
         }
      }
   }

   public void onInitializeAccessibilityNodeInfoForItem(RecyclerView.Recycler var1, RecyclerView.State var2, View var3, AccessibilityNodeInfoCompat var4) {
      ViewGroup.LayoutParams var6 = var3.getLayoutParams();
      if (!(var6 instanceof LayoutParams)) {
         super.onInitializeAccessibilityNodeInfoForItem(var3, var4);
      } else {
         LayoutParams var7 = (LayoutParams)var6;
         int var5 = this.getSpanGroupIndex(var1, var2, var7.getViewLayoutPosition());
         if (this.mOrientation == 0) {
            var4.setCollectionItemInfo(AccessibilityNodeInfoCompat.CollectionItemInfoCompat.obtain(var7.getSpanIndex(), var7.getSpanSize(), var5, 1, false, false));
         } else {
            var4.setCollectionItemInfo(AccessibilityNodeInfoCompat.CollectionItemInfoCompat.obtain(var5, 1, var7.getSpanIndex(), var7.getSpanSize(), false, false));
         }

      }
   }

   public void onItemsAdded(RecyclerView var1, int var2, int var3) {
      this.mSpanSizeLookup.invalidateSpanIndexCache();
      this.mSpanSizeLookup.invalidateSpanGroupIndexCache();
   }

   public void onItemsChanged(RecyclerView var1) {
      this.mSpanSizeLookup.invalidateSpanIndexCache();
      this.mSpanSizeLookup.invalidateSpanGroupIndexCache();
   }

   public void onItemsMoved(RecyclerView var1, int var2, int var3, int var4) {
      this.mSpanSizeLookup.invalidateSpanIndexCache();
      this.mSpanSizeLookup.invalidateSpanGroupIndexCache();
   }

   public void onItemsRemoved(RecyclerView var1, int var2, int var3) {
      this.mSpanSizeLookup.invalidateSpanIndexCache();
      this.mSpanSizeLookup.invalidateSpanGroupIndexCache();
   }

   public void onItemsUpdated(RecyclerView var1, int var2, int var3, Object var4) {
      this.mSpanSizeLookup.invalidateSpanIndexCache();
      this.mSpanSizeLookup.invalidateSpanGroupIndexCache();
   }

   public void onLayoutChildren(RecyclerView.Recycler var1, RecyclerView.State var2) {
      if (var2.isPreLayout()) {
         this.cachePreLayoutSpanMapping();
      }

      super.onLayoutChildren(var1, var2);
      this.clearPreLayoutSpanMappingCache();
   }

   public void onLayoutCompleted(RecyclerView.State var1) {
      super.onLayoutCompleted(var1);
      this.mPendingSpanCountChange = false;
   }

   public int scrollHorizontallyBy(int var1, RecyclerView.Recycler var2, RecyclerView.State var3) {
      this.updateMeasurements();
      this.ensureViewSet();
      return super.scrollHorizontallyBy(var1, var2, var3);
   }

   public int scrollVerticallyBy(int var1, RecyclerView.Recycler var2, RecyclerView.State var3) {
      this.updateMeasurements();
      this.ensureViewSet();
      return super.scrollVerticallyBy(var1, var2, var3);
   }

   public void setMeasuredDimension(Rect var1, int var2, int var3) {
      if (this.mCachedBorders == null) {
         super.setMeasuredDimension(var1, var2, var3);
      }

      int var4 = this.getPaddingLeft() + this.getPaddingRight();
      int var5 = this.getPaddingTop() + this.getPaddingBottom();
      int[] var6;
      if (this.mOrientation == 1) {
         var3 = chooseSize(var3, var1.height() + var5, this.getMinimumHeight());
         var6 = this.mCachedBorders;
         var4 = chooseSize(var2, var6[var6.length - 1] + var4, this.getMinimumWidth());
         var2 = var3;
         var3 = var4;
      } else {
         var2 = chooseSize(var2, var1.width() + var4, this.getMinimumWidth());
         var6 = this.mCachedBorders;
         var4 = chooseSize(var3, var6[var6.length - 1] + var5, this.getMinimumHeight());
         var3 = var2;
         var2 = var4;
      }

      this.setMeasuredDimension(var3, var2);
   }

   public void setSpanCount(int var1) {
      if (var1 != this.mSpanCount) {
         this.mPendingSpanCountChange = true;
         if (var1 >= 1) {
            this.mSpanCount = var1;
            this.mSpanSizeLookup.invalidateSpanIndexCache();
            this.requestLayout();
         } else {
            StringBuilder var2 = new StringBuilder();
            var2.append("Span count should be at least 1. Provided ");
            var2.append(var1);
            throw new IllegalArgumentException(var2.toString());
         }
      }
   }

   public void setSpanSizeLookup(SpanSizeLookup var1) {
      this.mSpanSizeLookup = var1;
   }

   public void setStackFromEnd(boolean var1) {
      if (!var1) {
         super.setStackFromEnd(false);
      } else {
         throw new UnsupportedOperationException("GridLayoutManager does not support stack from end. Consider using reverse layout");
      }
   }

   public void setUsingSpansToEstimateScrollbarDimensions(boolean var1) {
      this.mUsingSpansToEstimateScrollBarDimensions = var1;
   }

   public boolean supportsPredictiveItemAnimations() {
      boolean var1;
      if (this.mPendingSavedState == null && !this.mPendingSpanCountChange) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public static final class DefaultSpanSizeLookup extends SpanSizeLookup {
      public int getSpanIndex(int var1, int var2) {
         return var1 % var2;
      }

      public int getSpanSize(int var1) {
         return 1;
      }
   }

   public static class LayoutParams extends RecyclerView.LayoutParams {
      public static final int INVALID_SPAN_ID = -1;
      int mSpanIndex = -1;
      int mSpanSize = 0;

      public LayoutParams(int var1, int var2) {
         super(var1, var2);
      }

      public LayoutParams(Context var1, AttributeSet var2) {
         super(var1, var2);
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

      public int getSpanIndex() {
         return this.mSpanIndex;
      }

      public int getSpanSize() {
         return this.mSpanSize;
      }
   }

   public abstract static class SpanSizeLookup {
      private boolean mCacheSpanGroupIndices = false;
      private boolean mCacheSpanIndices = false;
      final SparseIntArray mSpanGroupIndexCache = new SparseIntArray();
      final SparseIntArray mSpanIndexCache = new SparseIntArray();

      static int findFirstKeyLessThan(SparseIntArray var0, int var1) {
         int var3 = var0.size() - 1;
         int var2 = 0;

         while(var2 <= var3) {
            int var4 = var2 + var3 >>> 1;
            if (var0.keyAt(var4) < var1) {
               var2 = var4 + 1;
            } else {
               var3 = var4 - 1;
            }
         }

         var1 = var2 - 1;
         if (var1 >= 0 && var1 < var0.size()) {
            return var0.keyAt(var1);
         } else {
            return -1;
         }
      }

      int getCachedSpanGroupIndex(int var1, int var2) {
         if (!this.mCacheSpanGroupIndices) {
            return this.getSpanGroupIndex(var1, var2);
         } else {
            int var3 = this.mSpanGroupIndexCache.get(var1, -1);
            if (var3 != -1) {
               return var3;
            } else {
               var2 = this.getSpanGroupIndex(var1, var2);
               this.mSpanGroupIndexCache.put(var1, var2);
               return var2;
            }
         }
      }

      int getCachedSpanIndex(int var1, int var2) {
         if (!this.mCacheSpanIndices) {
            return this.getSpanIndex(var1, var2);
         } else {
            int var3 = this.mSpanIndexCache.get(var1, -1);
            if (var3 != -1) {
               return var3;
            } else {
               var2 = this.getSpanIndex(var1, var2);
               this.mSpanIndexCache.put(var1, var2);
               return var2;
            }
         }
      }

      public int getSpanGroupIndex(int var1, int var2) {
         int var3;
         int var4;
         int var5;
         int var6;
         int var7;
         int var8;
         label36: {
            label35: {
               if (this.mCacheSpanGroupIndices) {
                  var3 = findFirstKeyLessThan(this.mSpanGroupIndexCache, var1);
                  if (var3 != -1) {
                     var7 = this.mSpanGroupIndexCache.get(var3);
                     var6 = var3 + 1;
                     var8 = this.getCachedSpanIndex(var3, var2) + this.getSpanSize(var3);
                     var5 = var7;
                     var4 = var6;
                     var3 = var8;
                     if (var8 != var2) {
                        break label36;
                     }

                     var5 = var7 + 1;
                     var4 = var6;
                     break label35;
                  }
               }

               var5 = 0;
               var4 = 0;
            }

            var3 = 0;
         }

         int var9 = this.getSpanSize(var1);
         var6 = var4;

         for(var4 = var5; var6 < var1; var4 = var5) {
            var7 = this.getSpanSize(var6);
            var8 = var3 + var7;
            if (var8 == var2) {
               var5 = var4 + 1;
               var3 = 0;
            } else {
               var5 = var4;
               var3 = var8;
               if (var8 > var2) {
                  var5 = var4 + 1;
                  var3 = var7;
               }
            }

            ++var6;
         }

         var1 = var4;
         if (var3 + var9 > var2) {
            var1 = var4 + 1;
         }

         return var1;
      }

      public int getSpanIndex(int var1, int var2) {
         int var8 = this.getSpanSize(var1);
         if (var8 == var2) {
            return 0;
         } else {
            int var3;
            int var4;
            int var5;
            if (this.mCacheSpanIndices) {
               var5 = findFirstKeyLessThan(this.mSpanIndexCache, var1);
               if (var5 >= 0) {
                  var3 = this.mSpanIndexCache.get(var5) + this.getSpanSize(var5);
                  var4 = var5 + 1;
               } else {
                  var4 = 0;
                  var3 = 0;
               }
            } else {
               var4 = 0;
               var3 = 0;
            }

            for(; var4 < var1; var4 = var5 + 1) {
               int var6 = this.getSpanSize(var4);
               int var7 = var3 + var6;
               if (var7 == var2) {
                  var3 = 0;
                  var5 = var4;
               } else {
                  var5 = var4;
                  var3 = var7;
                  if (var7 > var2) {
                     var3 = var6;
                     var5 = var4;
                  }
               }
            }

            if (var8 + var3 <= var2) {
               return var3;
            } else {
               return 0;
            }
         }
      }

      public abstract int getSpanSize(int var1);

      public void invalidateSpanGroupIndexCache() {
         this.mSpanGroupIndexCache.clear();
      }

      public void invalidateSpanIndexCache() {
         this.mSpanIndexCache.clear();
      }

      public boolean isSpanGroupIndexCacheEnabled() {
         return this.mCacheSpanGroupIndices;
      }

      public boolean isSpanIndexCacheEnabled() {
         return this.mCacheSpanIndices;
      }

      public void setSpanGroupIndexCacheEnabled(boolean var1) {
         if (!var1) {
            this.mSpanGroupIndexCache.clear();
         }

         this.mCacheSpanGroupIndices = var1;
      }

      public void setSpanIndexCacheEnabled(boolean var1) {
         if (!var1) {
            this.mSpanGroupIndexCache.clear();
         }

         this.mCacheSpanIndices = var1;
      }
   }
}
