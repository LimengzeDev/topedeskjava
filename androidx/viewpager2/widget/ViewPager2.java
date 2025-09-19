package androidx.viewpager2.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.Build.VERSION;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.Gravity;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.core.view.accessibility.AccessibilityViewCommand;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.PagerSnapHelper;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.R;
import androidx.viewpager2.adapter.StatefulAdapter;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

public final class ViewPager2 extends ViewGroup {
   public static final int OFFSCREEN_PAGE_LIMIT_DEFAULT = -1;
   public static final int ORIENTATION_HORIZONTAL = 0;
   public static final int ORIENTATION_VERTICAL = 1;
   public static final int SCROLL_STATE_DRAGGING = 1;
   public static final int SCROLL_STATE_IDLE = 0;
   public static final int SCROLL_STATE_SETTLING = 2;
   static boolean sFeatureEnhancedA11yEnabled;
   AccessibilityProvider mAccessibilityProvider;
   int mCurrentItem;
   private RecyclerView.AdapterDataObserver mCurrentItemDataSetChangeObserver = new DataSetChangeObserver(this) {
      final ViewPager2 this$0;

      {
         this.this$0 = var1;
      }

      public void onChanged() {
         this.this$0.mCurrentItemDirty = true;
         this.this$0.mScrollEventAdapter.notifyDataSetChangeHappened();
      }
   };
   boolean mCurrentItemDirty = false;
   private CompositeOnPageChangeCallback mExternalPageChangeCallbacks = new CompositeOnPageChangeCallback(3);
   private FakeDrag mFakeDragger;
   private LinearLayoutManager mLayoutManager;
   private int mOffscreenPageLimit = -1;
   private CompositeOnPageChangeCallback mPageChangeEventDispatcher;
   private PageTransformerAdapter mPageTransformerAdapter;
   private PagerSnapHelper mPagerSnapHelper;
   private Parcelable mPendingAdapterState;
   private int mPendingCurrentItem = -1;
   RecyclerView mRecyclerView;
   private RecyclerView.ItemAnimator mSavedItemAnimator = null;
   private boolean mSavedItemAnimatorPresent = false;
   ScrollEventAdapter mScrollEventAdapter;
   private final Rect mTmpChildRect = new Rect();
   private final Rect mTmpContainerRect = new Rect();
   private boolean mUserInputEnabled = true;

   public ViewPager2(Context var1) {
      super(var1);
      this.initialize(var1, (AttributeSet)null);
   }

   public ViewPager2(Context var1, AttributeSet var2) {
      super(var1, var2);
      this.initialize(var1, var2);
   }

   public ViewPager2(Context var1, AttributeSet var2, int var3) {
      super(var1, var2, var3);
      this.initialize(var1, var2);
   }

   public ViewPager2(Context var1, AttributeSet var2, int var3, int var4) {
      super(var1, var2, var3, var4);
      this.initialize(var1, var2);
   }

   private RecyclerView.OnChildAttachStateChangeListener enforceChildFillListener() {
      return new RecyclerView.OnChildAttachStateChangeListener(this) {
         final ViewPager2 this$0;

         {
            this.this$0 = var1;
         }

         public void onChildViewAttachedToWindow(View var1) {
            RecyclerView.LayoutParams var2 = (RecyclerView.LayoutParams)var1.getLayoutParams();
            if (var2.width != -1 || var2.height != -1) {
               throw new IllegalStateException("Pages must fill the whole ViewPager2 (use match_parent)");
            }
         }

         public void onChildViewDetachedFromWindow(View var1) {
         }
      };
   }

   private void initialize(Context var1, AttributeSet var2) {
      Object var3;
      if (sFeatureEnhancedA11yEnabled) {
         var3 = new PageAwareAccessibilityProvider(this);
      } else {
         var3 = new BasicAccessibilityProvider(this);
      }

      this.mAccessibilityProvider = (AccessibilityProvider)var3;
      RecyclerViewImpl var11 = new RecyclerViewImpl(this, var1);
      this.mRecyclerView = var11;
      var11.setId(ViewCompat.generateViewId());
      this.mRecyclerView.setDescendantFocusability(131072);
      LinearLayoutManagerImpl var12 = new LinearLayoutManagerImpl(this, var1);
      this.mLayoutManager = var12;
      this.mRecyclerView.setLayoutManager(var12);
      this.mRecyclerView.setScrollingTouchSlop(1);
      this.setOrientation(var1, var2);
      this.mRecyclerView.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
      this.mRecyclerView.addOnChildAttachStateChangeListener(this.enforceChildFillListener());
      ScrollEventAdapter var4 = new ScrollEventAdapter(this);
      this.mScrollEventAdapter = var4;
      this.mFakeDragger = new FakeDrag(this, var4, this.mRecyclerView);
      PagerSnapHelperImpl var5 = new PagerSnapHelperImpl(this);
      this.mPagerSnapHelper = var5;
      var5.attachToRecyclerView(this.mRecyclerView);
      this.mRecyclerView.addOnScrollListener(this.mScrollEventAdapter);
      CompositeOnPageChangeCallback var6 = new CompositeOnPageChangeCallback(3);
      this.mPageChangeEventDispatcher = var6;
      this.mScrollEventAdapter.setOnPageChangeCallback(var6);
      OnPageChangeCallback var7 = new OnPageChangeCallback(this) {
         final ViewPager2 this$0;

         {
            this.this$0 = var1;
         }

         public void onPageScrollStateChanged(int var1) {
            if (var1 == 0) {
               this.this$0.updateCurrentItem();
            }

         }

         public void onPageSelected(int var1) {
            if (this.this$0.mCurrentItem != var1) {
               this.this$0.mCurrentItem = var1;
               this.this$0.mAccessibilityProvider.onSetNewCurrentItem();
            }

         }
      };
      OnPageChangeCallback var8 = new OnPageChangeCallback(this) {
         final ViewPager2 this$0;

         {
            this.this$0 = var1;
         }

         public void onPageSelected(int var1) {
            this.this$0.clearFocus();
            if (this.this$0.hasFocus()) {
               this.this$0.mRecyclerView.requestFocus(2);
            }

         }
      };
      this.mPageChangeEventDispatcher.addOnPageChangeCallback(var7);
      this.mPageChangeEventDispatcher.addOnPageChangeCallback(var8);
      this.mAccessibilityProvider.onInitialize(this.mPageChangeEventDispatcher, this.mRecyclerView);
      this.mPageChangeEventDispatcher.addOnPageChangeCallback(this.mExternalPageChangeCallbacks);
      PageTransformerAdapter var9 = new PageTransformerAdapter(this.mLayoutManager);
      this.mPageTransformerAdapter = var9;
      this.mPageChangeEventDispatcher.addOnPageChangeCallback(var9);
      RecyclerView var10 = this.mRecyclerView;
      this.attachViewToParent(var10, 0, var10.getLayoutParams());
   }

   private void registerCurrentItemDataSetTracker(RecyclerView.Adapter<?> var1) {
      if (var1 != null) {
         var1.registerAdapterDataObserver(this.mCurrentItemDataSetChangeObserver);
      }

   }

   private void restorePendingState() {
      if (this.mPendingCurrentItem != -1) {
         RecyclerView.Adapter var3 = this.getAdapter();
         if (var3 != null) {
            Parcelable var2 = this.mPendingAdapterState;
            if (var2 != null) {
               if (var3 instanceof StatefulAdapter) {
                  ((StatefulAdapter)var3).restoreState(var2);
               }

               this.mPendingAdapterState = null;
            }

            int var1 = Math.max(0, Math.min(this.mPendingCurrentItem, var3.getItemCount() - 1));
            this.mCurrentItem = var1;
            this.mPendingCurrentItem = -1;
            this.mRecyclerView.scrollToPosition(var1);
            this.mAccessibilityProvider.onRestorePendingState();
         }
      }
   }

   private void setOrientation(Context var1, AttributeSet var2) {
      TypedArray var3 = var1.obtainStyledAttributes(var2, R.styleable.ViewPager2);
      if (VERSION.SDK_INT >= 29) {
         this.saveAttributeDataForStyleable(var1, R.styleable.ViewPager2, var2, var3, 0, 0);
      }

      try {
         this.setOrientation(var3.getInt(R.styleable.ViewPager2_android_orientation, 0));
      } finally {
         var3.recycle();
      }

   }

   private void unregisterCurrentItemDataSetTracker(RecyclerView.Adapter<?> var1) {
      if (var1 != null) {
         var1.unregisterAdapterDataObserver(this.mCurrentItemDataSetChangeObserver);
      }

   }

   public void addItemDecoration(RecyclerView.ItemDecoration var1) {
      this.mRecyclerView.addItemDecoration(var1);
   }

   public void addItemDecoration(RecyclerView.ItemDecoration var1, int var2) {
      this.mRecyclerView.addItemDecoration(var1, var2);
   }

   public boolean beginFakeDrag() {
      return this.mFakeDragger.beginFakeDrag();
   }

   public boolean canScrollHorizontally(int var1) {
      return this.mRecyclerView.canScrollHorizontally(var1);
   }

   public boolean canScrollVertically(int var1) {
      return this.mRecyclerView.canScrollVertically(var1);
   }

   protected void dispatchRestoreInstanceState(SparseArray<Parcelable> var1) {
      Parcelable var3 = (Parcelable)var1.get(this.getId());
      if (var3 instanceof SavedState) {
         int var2 = ((SavedState)var3).mRecyclerViewId;
         var1.put(this.mRecyclerView.getId(), var1.get(var2));
         var1.remove(var2);
      }

      super.dispatchRestoreInstanceState(var1);
      this.restorePendingState();
   }

   public boolean endFakeDrag() {
      return this.mFakeDragger.endFakeDrag();
   }

   public boolean fakeDragBy(float var1) {
      return this.mFakeDragger.fakeDragBy(var1);
   }

   public CharSequence getAccessibilityClassName() {
      return (CharSequence)(this.mAccessibilityProvider.handlesGetAccessibilityClassName() ? this.mAccessibilityProvider.onGetAccessibilityClassName() : super.getAccessibilityClassName());
   }

   public RecyclerView.Adapter getAdapter() {
      return this.mRecyclerView.getAdapter();
   }

   public int getCurrentItem() {
      return this.mCurrentItem;
   }

   public RecyclerView.ItemDecoration getItemDecorationAt(int var1) {
      return this.mRecyclerView.getItemDecorationAt(var1);
   }

   public int getItemDecorationCount() {
      return this.mRecyclerView.getItemDecorationCount();
   }

   public int getOffscreenPageLimit() {
      return this.mOffscreenPageLimit;
   }

   public int getOrientation() {
      return this.mLayoutManager.getOrientation();
   }

   int getPageSize() {
      RecyclerView var3 = this.mRecyclerView;
      int var1;
      int var2;
      if (this.getOrientation() == 0) {
         var2 = var3.getWidth() - var3.getPaddingLeft();
         var1 = var3.getPaddingRight();
      } else {
         var2 = var3.getHeight() - var3.getPaddingTop();
         var1 = var3.getPaddingBottom();
      }

      return var2 - var1;
   }

   public int getScrollState() {
      return this.mScrollEventAdapter.getScrollState();
   }

   public void invalidateItemDecorations() {
      this.mRecyclerView.invalidateItemDecorations();
   }

   public boolean isFakeDragging() {
      return this.mFakeDragger.isFakeDragging();
   }

   boolean isRtl() {
      int var1 = this.mLayoutManager.getLayoutDirection();
      boolean var2 = true;
      if (var1 != 1) {
         var2 = false;
      }

      return var2;
   }

   public boolean isUserInputEnabled() {
      return this.mUserInputEnabled;
   }

   public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo var1) {
      super.onInitializeAccessibilityNodeInfo(var1);
      this.mAccessibilityProvider.onInitializeAccessibilityNodeInfo(var1);
   }

   protected void onLayout(boolean var1, int var2, int var3, int var4, int var5) {
      int var7 = this.mRecyclerView.getMeasuredWidth();
      int var6 = this.mRecyclerView.getMeasuredHeight();
      this.mTmpContainerRect.left = this.getPaddingLeft();
      this.mTmpContainerRect.right = var4 - var2 - this.getPaddingRight();
      this.mTmpContainerRect.top = this.getPaddingTop();
      this.mTmpContainerRect.bottom = var5 - var3 - this.getPaddingBottom();
      Gravity.apply(8388659, var7, var6, this.mTmpContainerRect, this.mTmpChildRect);
      this.mRecyclerView.layout(this.mTmpChildRect.left, this.mTmpChildRect.top, this.mTmpChildRect.right, this.mTmpChildRect.bottom);
      if (this.mCurrentItemDirty) {
         this.updateCurrentItem();
      }

   }

   protected void onMeasure(int var1, int var2) {
      this.measureChild(this.mRecyclerView, var1, var2);
      int var7 = this.mRecyclerView.getMeasuredWidth();
      int var6 = this.mRecyclerView.getMeasuredHeight();
      int var3 = this.mRecyclerView.getMeasuredState();
      int var8 = this.getPaddingLeft();
      int var9 = this.getPaddingRight();
      int var4 = this.getPaddingTop();
      int var5 = this.getPaddingBottom();
      var7 = Math.max(var7 + var8 + var9, this.getSuggestedMinimumWidth());
      var4 = Math.max(var6 + var4 + var5, this.getSuggestedMinimumHeight());
      this.setMeasuredDimension(resolveSizeAndState(var7, var1, var3), resolveSizeAndState(var4, var2, var3 << 16));
   }

   protected void onRestoreInstanceState(Parcelable var1) {
      if (!(var1 instanceof SavedState)) {
         super.onRestoreInstanceState(var1);
      } else {
         SavedState var2 = (SavedState)var1;
         super.onRestoreInstanceState(var2.getSuperState());
         this.mPendingCurrentItem = var2.mCurrentItem;
         this.mPendingAdapterState = var2.mAdapterState;
      }
   }

   protected Parcelable onSaveInstanceState() {
      SavedState var3 = new SavedState(super.onSaveInstanceState());
      var3.mRecyclerViewId = this.mRecyclerView.getId();
      int var2 = this.mPendingCurrentItem;
      int var1 = var2;
      if (var2 == -1) {
         var1 = this.mCurrentItem;
      }

      var3.mCurrentItem = var1;
      Parcelable var4 = this.mPendingAdapterState;
      if (var4 != null) {
         var3.mAdapterState = var4;
      } else {
         RecyclerView.Adapter var5 = this.mRecyclerView.getAdapter();
         if (var5 instanceof StatefulAdapter) {
            var3.mAdapterState = ((StatefulAdapter)var5).saveState();
         }
      }

      return var3;
   }

   public void onViewAdded(View var1) {
      StringBuilder var2 = new StringBuilder();
      var2.append(this.getClass().getSimpleName());
      var2.append(" does not support direct child views");
      throw new IllegalStateException(var2.toString());
   }

   public boolean performAccessibilityAction(int var1, Bundle var2) {
      return this.mAccessibilityProvider.handlesPerformAccessibilityAction(var1, var2) ? this.mAccessibilityProvider.onPerformAccessibilityAction(var1, var2) : super.performAccessibilityAction(var1, var2);
   }

   public void registerOnPageChangeCallback(OnPageChangeCallback var1) {
      this.mExternalPageChangeCallbacks.addOnPageChangeCallback(var1);
   }

   public void removeItemDecoration(RecyclerView.ItemDecoration var1) {
      this.mRecyclerView.removeItemDecoration(var1);
   }

   public void removeItemDecorationAt(int var1) {
      this.mRecyclerView.removeItemDecorationAt(var1);
   }

   public void requestTransform() {
      if (this.mPageTransformerAdapter.getPageTransformer() != null) {
         double var1 = this.mScrollEventAdapter.getRelativeScrollPosition();
         int var5 = (int)var1;
         float var3 = (float)(var1 - (double)var5);
         int var4 = Math.round((float)this.getPageSize() * var3);
         this.mPageTransformerAdapter.onPageScrolled(var5, var3, var4);
      }
   }

   public void setAdapter(RecyclerView.Adapter var1) {
      RecyclerView.Adapter var2 = this.mRecyclerView.getAdapter();
      this.mAccessibilityProvider.onDetachAdapter(var2);
      this.unregisterCurrentItemDataSetTracker(var2);
      this.mRecyclerView.setAdapter(var1);
      this.mCurrentItem = 0;
      this.restorePendingState();
      this.mAccessibilityProvider.onAttachAdapter(var1);
      this.registerCurrentItemDataSetTracker(var1);
   }

   public void setCurrentItem(int var1) {
      this.setCurrentItem(var1, true);
   }

   public void setCurrentItem(int var1, boolean var2) {
      if (!this.isFakeDragging()) {
         this.setCurrentItemInternal(var1, var2);
      } else {
         throw new IllegalStateException("Cannot change current item when ViewPager2 is fake dragging");
      }
   }

   void setCurrentItemInternal(int var1, boolean var2) {
      RecyclerView.Adapter var8 = this.getAdapter();
      if (var8 == null) {
         if (this.mPendingCurrentItem != -1) {
            this.mPendingCurrentItem = Math.max(var1, 0);
         }

      } else if (var8.getItemCount() > 0) {
         int var7 = Math.min(Math.max(var1, 0), var8.getItemCount() - 1);
         if (var7 != this.mCurrentItem || !this.mScrollEventAdapter.isIdle()) {
            var1 = this.mCurrentItem;
            if (var7 != var1 || !var2) {
               double var3 = (double)var1;
               this.mCurrentItem = var7;
               this.mAccessibilityProvider.onSetNewCurrentItem();
               if (!this.mScrollEventAdapter.isIdle()) {
                  var3 = this.mScrollEventAdapter.getRelativeScrollPosition();
               }

               this.mScrollEventAdapter.notifyProgrammaticScroll(var7, var2);
               if (!var2) {
                  this.mRecyclerView.scrollToPosition(var7);
               } else {
                  double var5 = (double)var7;
                  if (Math.abs(var5 - var3) > 3.0) {
                     RecyclerView var9 = this.mRecyclerView;
                     if (var5 > var3) {
                        var1 = var7 - 3;
                     } else {
                        var1 = var7 + 3;
                     }

                     var9.scrollToPosition(var1);
                     var9 = this.mRecyclerView;
                     var9.post(new SmoothScrollToPosition(var7, var9));
                  } else {
                     this.mRecyclerView.smoothScrollToPosition(var7);
                  }

               }
            }
         }
      }
   }

   public void setLayoutDirection(int var1) {
      super.setLayoutDirection(var1);
      this.mAccessibilityProvider.onSetLayoutDirection();
   }

   public void setOffscreenPageLimit(int var1) {
      if (var1 < 1 && var1 != -1) {
         throw new IllegalArgumentException("Offscreen page limit must be OFFSCREEN_PAGE_LIMIT_DEFAULT or a number > 0");
      } else {
         this.mOffscreenPageLimit = var1;
         this.mRecyclerView.requestLayout();
      }
   }

   public void setOrientation(int var1) {
      this.mLayoutManager.setOrientation(var1);
      this.mAccessibilityProvider.onSetOrientation();
   }

   public void setPageTransformer(PageTransformer var1) {
      if (var1 != null) {
         if (!this.mSavedItemAnimatorPresent) {
            this.mSavedItemAnimator = this.mRecyclerView.getItemAnimator();
            this.mSavedItemAnimatorPresent = true;
         }

         this.mRecyclerView.setItemAnimator((RecyclerView.ItemAnimator)null);
      } else if (this.mSavedItemAnimatorPresent) {
         this.mRecyclerView.setItemAnimator(this.mSavedItemAnimator);
         this.mSavedItemAnimator = null;
         this.mSavedItemAnimatorPresent = false;
      }

      if (var1 != this.mPageTransformerAdapter.getPageTransformer()) {
         this.mPageTransformerAdapter.setPageTransformer(var1);
         this.requestTransform();
      }
   }

   public void setUserInputEnabled(boolean var1) {
      this.mUserInputEnabled = var1;
      this.mAccessibilityProvider.onSetUserInputEnabled();
   }

   void snapToPage() {
      View var1 = this.mPagerSnapHelper.findSnapView(this.mLayoutManager);
      if (var1 != null) {
         int[] var2 = this.mPagerSnapHelper.calculateDistanceToFinalSnap(this.mLayoutManager, var1);
         if (var2[0] != 0 || var2[1] != 0) {
            this.mRecyclerView.smoothScrollBy(var2[0], var2[1]);
         }

      }
   }

   public void unregisterOnPageChangeCallback(OnPageChangeCallback var1) {
      this.mExternalPageChangeCallbacks.removeOnPageChangeCallback(var1);
   }

   void updateCurrentItem() {
      PagerSnapHelper var2 = this.mPagerSnapHelper;
      if (var2 != null) {
         View var3 = var2.findSnapView(this.mLayoutManager);
         if (var3 != null) {
            int var1 = this.mLayoutManager.getPosition(var3);
            if (var1 != this.mCurrentItem && this.getScrollState() == 0) {
               this.mPageChangeEventDispatcher.onPageSelected(var1);
            }

            this.mCurrentItemDirty = false;
         }
      } else {
         throw new IllegalStateException("Design assumption violated.");
      }
   }

   private abstract class AccessibilityProvider {
      final ViewPager2 this$0;

      private AccessibilityProvider(ViewPager2 var1) {
         this.this$0 = var1;
      }

      // $FF: synthetic method
      AccessibilityProvider(ViewPager2 var1, Object var2) {
         this(var1);
      }

      boolean handlesGetAccessibilityClassName() {
         return false;
      }

      boolean handlesLmPerformAccessibilityAction(int var1) {
         return false;
      }

      boolean handlesPerformAccessibilityAction(int var1, Bundle var2) {
         return false;
      }

      boolean handlesRvGetAccessibilityClassName() {
         return false;
      }

      void onAttachAdapter(RecyclerView.Adapter<?> var1) {
      }

      void onDetachAdapter(RecyclerView.Adapter<?> var1) {
      }

      String onGetAccessibilityClassName() {
         throw new IllegalStateException("Not implemented.");
      }

      void onInitialize(CompositeOnPageChangeCallback var1, RecyclerView var2) {
      }

      void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo var1) {
      }

      void onLmInitializeAccessibilityNodeInfo(AccessibilityNodeInfoCompat var1) {
      }

      boolean onLmPerformAccessibilityAction(int var1) {
         throw new IllegalStateException("Not implemented.");
      }

      boolean onPerformAccessibilityAction(int var1, Bundle var2) {
         throw new IllegalStateException("Not implemented.");
      }

      void onRestorePendingState() {
      }

      CharSequence onRvGetAccessibilityClassName() {
         throw new IllegalStateException("Not implemented.");
      }

      void onRvInitializeAccessibilityEvent(AccessibilityEvent var1) {
      }

      void onSetLayoutDirection() {
      }

      void onSetNewCurrentItem() {
      }

      void onSetOrientation() {
      }

      void onSetUserInputEnabled() {
      }
   }

   class BasicAccessibilityProvider extends AccessibilityProvider {
      final ViewPager2 this$0;

      BasicAccessibilityProvider(ViewPager2 var1) {
         super(var1, null);
         this.this$0 = var1;
      }

      public boolean handlesLmPerformAccessibilityAction(int var1) {
         boolean var2;
         if ((var1 == 8192 || var1 == 4096) && !this.this$0.isUserInputEnabled()) {
            var2 = true;
         } else {
            var2 = false;
         }

         return var2;
      }

      public boolean handlesRvGetAccessibilityClassName() {
         return true;
      }

      public void onLmInitializeAccessibilityNodeInfo(AccessibilityNodeInfoCompat var1) {
         if (!this.this$0.isUserInputEnabled()) {
            var1.removeAction(AccessibilityNodeInfoCompat.AccessibilityActionCompat.ACTION_SCROLL_BACKWARD);
            var1.removeAction(AccessibilityNodeInfoCompat.AccessibilityActionCompat.ACTION_SCROLL_FORWARD);
            var1.setScrollable(false);
         }

      }

      public boolean onLmPerformAccessibilityAction(int var1) {
         if (this.handlesLmPerformAccessibilityAction(var1)) {
            return false;
         } else {
            throw new IllegalStateException();
         }
      }

      public CharSequence onRvGetAccessibilityClassName() {
         if (this.handlesRvGetAccessibilityClassName()) {
            return "androidx.viewpager.widget.ViewPager";
         } else {
            throw new IllegalStateException();
         }
      }
   }

   private abstract static class DataSetChangeObserver extends RecyclerView.AdapterDataObserver {
      private DataSetChangeObserver() {
      }

      // $FF: synthetic method
      DataSetChangeObserver(Object var1) {
         this();
      }

      public abstract void onChanged();

      public final void onItemRangeChanged(int var1, int var2) {
         this.onChanged();
      }

      public final void onItemRangeChanged(int var1, int var2, Object var3) {
         this.onChanged();
      }

      public final void onItemRangeInserted(int var1, int var2) {
         this.onChanged();
      }

      public final void onItemRangeMoved(int var1, int var2, int var3) {
         this.onChanged();
      }

      public final void onItemRangeRemoved(int var1, int var2) {
         this.onChanged();
      }
   }

   private class LinearLayoutManagerImpl extends LinearLayoutManager {
      final ViewPager2 this$0;

      LinearLayoutManagerImpl(ViewPager2 var1, Context var2) {
         super(var2);
         this.this$0 = var1;
      }

      protected void calculateExtraLayoutSpace(RecyclerView.State var1, int[] var2) {
         int var3 = this.this$0.getOffscreenPageLimit();
         if (var3 == -1) {
            super.calculateExtraLayoutSpace(var1, var2);
         } else {
            var3 = this.this$0.getPageSize() * var3;
            var2[0] = var3;
            var2[1] = var3;
         }
      }

      public void onInitializeAccessibilityNodeInfo(RecyclerView.Recycler var1, RecyclerView.State var2, AccessibilityNodeInfoCompat var3) {
         super.onInitializeAccessibilityNodeInfo(var1, var2, var3);
         this.this$0.mAccessibilityProvider.onLmInitializeAccessibilityNodeInfo(var3);
      }

      public boolean performAccessibilityAction(RecyclerView.Recycler var1, RecyclerView.State var2, int var3, Bundle var4) {
         return this.this$0.mAccessibilityProvider.handlesLmPerformAccessibilityAction(var3) ? this.this$0.mAccessibilityProvider.onLmPerformAccessibilityAction(var3) : super.performAccessibilityAction(var1, var2, var3, var4);
      }

      public boolean requestChildRectangleOnScreen(RecyclerView var1, View var2, Rect var3, boolean var4, boolean var5) {
         return false;
      }
   }

   @Retention(RetentionPolicy.SOURCE)
   public @interface OffscreenPageLimit {
   }

   public abstract static class OnPageChangeCallback {
      public void onPageScrollStateChanged(int var1) {
      }

      public void onPageScrolled(int var1, float var2, int var3) {
      }

      public void onPageSelected(int var1) {
      }
   }

   @Retention(RetentionPolicy.SOURCE)
   public @interface Orientation {
   }

   class PageAwareAccessibilityProvider extends AccessibilityProvider {
      private final AccessibilityViewCommand mActionPageBackward;
      private final AccessibilityViewCommand mActionPageForward;
      private RecyclerView.AdapterDataObserver mAdapterDataObserver;
      final ViewPager2 this$0;

      PageAwareAccessibilityProvider(ViewPager2 var1) {
         super(var1, null);
         this.this$0 = var1;
         this.mActionPageForward = new AccessibilityViewCommand(this) {
            final PageAwareAccessibilityProvider this$1;

            {
               this.this$1 = var1;
            }

            public boolean perform(View var1, AccessibilityViewCommand.CommandArguments var2) {
               ViewPager2 var3 = (ViewPager2)var1;
               this.this$1.setCurrentItemFromAccessibilityCommand(var3.getCurrentItem() + 1);
               return true;
            }
         };
         this.mActionPageBackward = new AccessibilityViewCommand(this) {
            final PageAwareAccessibilityProvider this$1;

            {
               this.this$1 = var1;
            }

            public boolean perform(View var1, AccessibilityViewCommand.CommandArguments var2) {
               ViewPager2 var3 = (ViewPager2)var1;
               this.this$1.setCurrentItemFromAccessibilityCommand(var3.getCurrentItem() - 1);
               return true;
            }
         };
      }

      private void addCollectionInfo(AccessibilityNodeInfo var1) {
         int var2;
         int var3;
         label15: {
            if (this.this$0.getAdapter() != null) {
               if (this.this$0.getOrientation() != 1) {
                  var3 = this.this$0.getAdapter().getItemCount();
                  var2 = 0;
                  break label15;
               }

               var2 = this.this$0.getAdapter().getItemCount();
            } else {
               var2 = 0;
            }

            var3 = 0;
         }

         AccessibilityNodeInfoCompat.wrap(var1).setCollectionInfo(AccessibilityNodeInfoCompat.CollectionInfoCompat.obtain(var2, var3, false, 0));
      }

      private void addScrollActions(AccessibilityNodeInfo var1) {
         RecyclerView.Adapter var3 = this.this$0.getAdapter();
         if (var3 != null) {
            int var2 = var3.getItemCount();
            if (var2 != 0 && this.this$0.isUserInputEnabled()) {
               if (this.this$0.mCurrentItem > 0) {
                  var1.addAction(8192);
               }

               if (this.this$0.mCurrentItem < var2 - 1) {
                  var1.addAction(4096);
               }

               var1.setScrollable(true);
            }

         }
      }

      public boolean handlesGetAccessibilityClassName() {
         return true;
      }

      public boolean handlesPerformAccessibilityAction(int var1, Bundle var2) {
         boolean var3;
         if (var1 != 8192 && var1 != 4096) {
            var3 = false;
         } else {
            var3 = true;
         }

         return var3;
      }

      public void onAttachAdapter(RecyclerView.Adapter<?> var1) {
         this.updatePageAccessibilityActions();
         if (var1 != null) {
            var1.registerAdapterDataObserver(this.mAdapterDataObserver);
         }

      }

      public void onDetachAdapter(RecyclerView.Adapter<?> var1) {
         if (var1 != null) {
            var1.unregisterAdapterDataObserver(this.mAdapterDataObserver);
         }

      }

      public String onGetAccessibilityClassName() {
         if (this.handlesGetAccessibilityClassName()) {
            return "androidx.viewpager.widget.ViewPager";
         } else {
            throw new IllegalStateException();
         }
      }

      public void onInitialize(CompositeOnPageChangeCallback var1, RecyclerView var2) {
         ViewCompat.setImportantForAccessibility(var2, 2);
         this.mAdapterDataObserver = new DataSetChangeObserver(this) {
            final PageAwareAccessibilityProvider this$1;

            {
               this.this$1 = var1;
            }

            public void onChanged() {
               this.this$1.updatePageAccessibilityActions();
            }
         };
         if (ViewCompat.getImportantForAccessibility(this.this$0) == 0) {
            ViewCompat.setImportantForAccessibility(this.this$0, 1);
         }

      }

      public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo var1) {
         this.addCollectionInfo(var1);
         if (VERSION.SDK_INT >= 16) {
            this.addScrollActions(var1);
         }

      }

      public boolean onPerformAccessibilityAction(int var1, Bundle var2) {
         if (this.handlesPerformAccessibilityAction(var1, var2)) {
            if (var1 == 8192) {
               var1 = this.this$0.getCurrentItem() - 1;
            } else {
               var1 = this.this$0.getCurrentItem() + 1;
            }

            this.setCurrentItemFromAccessibilityCommand(var1);
            return true;
         } else {
            throw new IllegalStateException();
         }
      }

      public void onRestorePendingState() {
         this.updatePageAccessibilityActions();
      }

      public void onRvInitializeAccessibilityEvent(AccessibilityEvent var1) {
         var1.setSource(this.this$0);
         var1.setClassName(this.onGetAccessibilityClassName());
      }

      public void onSetLayoutDirection() {
         this.updatePageAccessibilityActions();
      }

      public void onSetNewCurrentItem() {
         this.updatePageAccessibilityActions();
      }

      public void onSetOrientation() {
         this.updatePageAccessibilityActions();
      }

      public void onSetUserInputEnabled() {
         this.updatePageAccessibilityActions();
         if (VERSION.SDK_INT < 21) {
            this.this$0.sendAccessibilityEvent(2048);
         }

      }

      void setCurrentItemFromAccessibilityCommand(int var1) {
         if (this.this$0.isUserInputEnabled()) {
            this.this$0.setCurrentItemInternal(var1, true);
         }

      }

      void updatePageAccessibilityActions() {
         ViewPager2 var5 = this.this$0;
         int var2 = 16908360;
         ViewCompat.removeAccessibilityAction(var5, 16908360);
         ViewCompat.removeAccessibilityAction(var5, 16908361);
         ViewCompat.removeAccessibilityAction(var5, 16908358);
         ViewCompat.removeAccessibilityAction(var5, 16908359);
         if (this.this$0.getAdapter() != null) {
            int var3 = this.this$0.getAdapter().getItemCount();
            if (var3 != 0) {
               if (this.this$0.isUserInputEnabled()) {
                  if (this.this$0.getOrientation() == 0) {
                     boolean var4 = this.this$0.isRtl();
                     int var1;
                     if (var4) {
                        var1 = 16908360;
                     } else {
                        var1 = 16908361;
                     }

                     if (var4) {
                        var2 = 16908361;
                     }

                     if (this.this$0.mCurrentItem < var3 - 1) {
                        ViewCompat.replaceAccessibilityAction(var5, new AccessibilityNodeInfoCompat.AccessibilityActionCompat(var1, (CharSequence)null), (CharSequence)null, this.mActionPageForward);
                     }

                     if (this.this$0.mCurrentItem > 0) {
                        ViewCompat.replaceAccessibilityAction(var5, new AccessibilityNodeInfoCompat.AccessibilityActionCompat(var2, (CharSequence)null), (CharSequence)null, this.mActionPageBackward);
                     }
                  } else {
                     if (this.this$0.mCurrentItem < var3 - 1) {
                        ViewCompat.replaceAccessibilityAction(var5, new AccessibilityNodeInfoCompat.AccessibilityActionCompat(16908359, (CharSequence)null), (CharSequence)null, this.mActionPageForward);
                     }

                     if (this.this$0.mCurrentItem > 0) {
                        ViewCompat.replaceAccessibilityAction(var5, new AccessibilityNodeInfoCompat.AccessibilityActionCompat(16908358, (CharSequence)null), (CharSequence)null, this.mActionPageBackward);
                     }
                  }

               }
            }
         }
      }
   }

   public interface PageTransformer {
      void transformPage(View var1, float var2);
   }

   private class PagerSnapHelperImpl extends PagerSnapHelper {
      final ViewPager2 this$0;

      PagerSnapHelperImpl(ViewPager2 var1) {
         this.this$0 = var1;
      }

      public View findSnapView(RecyclerView.LayoutManager var1) {
         View var2;
         if (this.this$0.isFakeDragging()) {
            var2 = null;
         } else {
            var2 = super.findSnapView(var1);
         }

         return var2;
      }
   }

   private class RecyclerViewImpl extends RecyclerView {
      final ViewPager2 this$0;

      RecyclerViewImpl(ViewPager2 var1, Context var2) {
         super(var2);
         this.this$0 = var1;
      }

      public CharSequence getAccessibilityClassName() {
         return this.this$0.mAccessibilityProvider.handlesRvGetAccessibilityClassName() ? this.this$0.mAccessibilityProvider.onRvGetAccessibilityClassName() : super.getAccessibilityClassName();
      }

      public void onInitializeAccessibilityEvent(AccessibilityEvent var1) {
         super.onInitializeAccessibilityEvent(var1);
         var1.setFromIndex(this.this$0.mCurrentItem);
         var1.setToIndex(this.this$0.mCurrentItem);
         this.this$0.mAccessibilityProvider.onRvInitializeAccessibilityEvent(var1);
      }

      public boolean onInterceptTouchEvent(MotionEvent var1) {
         boolean var2;
         if (this.this$0.isUserInputEnabled() && super.onInterceptTouchEvent(var1)) {
            var2 = true;
         } else {
            var2 = false;
         }

         return var2;
      }

      public boolean onTouchEvent(MotionEvent var1) {
         boolean var2;
         if (this.this$0.isUserInputEnabled() && super.onTouchEvent(var1)) {
            var2 = true;
         } else {
            var2 = false;
         }

         return var2;
      }
   }

   static class SavedState extends View.BaseSavedState {
      public static final Parcelable.Creator<SavedState> CREATOR = new Parcelable.ClassLoaderCreator<SavedState>() {
         public SavedState createFromParcel(Parcel var1) {
            return this.createFromParcel(var1, (ClassLoader)null);
         }

         public SavedState createFromParcel(Parcel var1, ClassLoader var2) {
            SavedState var3;
            if (VERSION.SDK_INT >= 24) {
               var3 = new SavedState(var1, var2);
            } else {
               var3 = new SavedState(var1);
            }

            return var3;
         }

         public SavedState[] newArray(int var1) {
            return new SavedState[var1];
         }
      };
      Parcelable mAdapterState;
      int mCurrentItem;
      int mRecyclerViewId;

      SavedState(Parcel var1) {
         super(var1);
         this.readValues(var1, (ClassLoader)null);
      }

      SavedState(Parcel var1, ClassLoader var2) {
         super(var1, var2);
         this.readValues(var1, var2);
      }

      SavedState(Parcelable var1) {
         super(var1);
      }

      private void readValues(Parcel var1, ClassLoader var2) {
         this.mRecyclerViewId = var1.readInt();
         this.mCurrentItem = var1.readInt();
         this.mAdapterState = var1.readParcelable(var2);
      }

      public void writeToParcel(Parcel var1, int var2) {
         super.writeToParcel(var1, var2);
         var1.writeInt(this.mRecyclerViewId);
         var1.writeInt(this.mCurrentItem);
         var1.writeParcelable(this.mAdapterState, var2);
      }
   }

   @Retention(RetentionPolicy.SOURCE)
   public @interface ScrollState {
   }

   private static class SmoothScrollToPosition implements Runnable {
      private final int mPosition;
      private final RecyclerView mRecyclerView;

      SmoothScrollToPosition(int var1, RecyclerView var2) {
         this.mPosition = var1;
         this.mRecyclerView = var2;
      }

      public void run() {
         this.mRecyclerView.smoothScrollToPosition(this.mPosition);
      }
   }
}
