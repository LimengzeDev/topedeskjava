package com.tpln.view.widget.xrecyclerview;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.google.android.material.appbar.AppBarLayout;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class XRecyclerView extends RecyclerView {
   private static final int HEADER_INIT_INDEX = 10002;
   private static final int TYPE_FOOTER = 10001;
   private static final int TYPE_REFRESH_HEADER = 10000;
   private static List<Integer> sHeaderTypes = new ArrayList();
   private AppBarStateChangeListener.State appbarState;
   private float dragRate;
   private CustomFooterViewCallBack footerViewCallBack;
   private boolean isLoadingData;
   private boolean isNoMore;
   private int limitNumberToCallLoadMore;
   private boolean loadingMoreEnabled;
   private final RecyclerView.AdapterDataObserver mDataObserver;
   private View mEmptyView;
   private View mFootView;
   private ArrayList<View> mHeaderViews;
   private float mLastY;
   private LoadingListener mLoadingListener;
   private ArrowRefreshHeader mRefreshHeader;
   private WrapAdapter mWrapAdapter;
   private boolean pullRefreshEnabled;
   private ScrollAlphaChangeListener scrollAlphaChangeListener;
   private int scrollDyCounter;

   public XRecyclerView(Context var1) {
      this(var1, (AttributeSet)null);
   }

   public XRecyclerView(Context var1, AttributeSet var2) {
      this(var1, var2, 0);
   }

   public XRecyclerView(Context var1, AttributeSet var2, int var3) {
      super(var1, var2, var3);
      this.isLoadingData = false;
      this.isNoMore = false;
      this.mHeaderViews = new ArrayList();
      this.mLastY = -1.0F;
      this.dragRate = 3.0F;
      this.pullRefreshEnabled = true;
      this.loadingMoreEnabled = true;
      this.mDataObserver = new DataObserver(this);
      this.appbarState = AppBarStateChangeListener.State.EXPANDED;
      this.limitNumberToCallLoadMore = 1;
      this.scrollDyCounter = 0;
      this.init();
   }

   private int findMax(int[] var1) {
      int var3 = 0;
      int var2 = var1[0];

      int var4;
      for(int var6 = var1.length; var3 < var6; var2 = var4) {
         int var5 = var1[var3];
         var4 = var2;
         if (var5 > var2) {
            var4 = var5;
         }

         ++var3;
      }

      return var2;
   }

   private View getHeaderViewByType(int var1) {
      if (!this.isHeaderType(var1)) {
         return null;
      } else {
         ArrayList var2 = this.mHeaderViews;
         return var2 == null ? null : (View)var2.get(var1 - 10002);
      }
   }

   private int getHeaders_includingRefreshCount() {
      WrapAdapter var1 = this.mWrapAdapter;
      return var1 == null ? 0 : var1.getHeadersCount() + 1;
   }

   private void init() {
      this.setItemAnimator((RecyclerView.ItemAnimator)null);
   }

   private boolean isHeaderType(int var1) {
      ArrayList var4 = this.mHeaderViews;
      boolean var3 = false;
      boolean var2 = var3;
      if (var4 != null) {
         if (sHeaderTypes == null) {
            var2 = var3;
         } else {
            var2 = var3;
            if (var4.size() > 0) {
               var2 = var3;
               if (sHeaderTypes.contains(var1)) {
                  var2 = true;
               }
            }
         }
      }

      return var2;
   }

   private boolean isOnTop() {
      ArrowRefreshHeader var1 = this.mRefreshHeader;
      if (var1 == null) {
         return false;
      } else {
         return var1.getParent() != null;
      }
   }

   private boolean isReservedItemViewType(int var1) {
      return var1 == 10000 || var1 == 10001 || sHeaderTypes.contains(var1);
   }

   public void addHeaderView(View var1) {
      ArrayList var3 = this.mHeaderViews;
      if (var3 != null) {
         List var2 = sHeaderTypes;
         if (var2 != null) {
            var2.add(var3.size() + 10002);
            this.mHeaderViews.add(var1);
            WrapAdapter var4 = this.mWrapAdapter;
            if (var4 != null) {
               var4.notifyDataSetChanged();
            }
         }
      }

   }

   public void destroy() {
      ArrayList var1 = this.mHeaderViews;
      if (var1 != null) {
         var1.clear();
         this.mHeaderViews = null;
      }

      View var2 = this.mFootView;
      if (var2 instanceof LoadingMoreFooter) {
         ((LoadingMoreFooter)var2).destroy();
         this.mFootView = null;
      }

      ArrowRefreshHeader var3 = this.mRefreshHeader;
      if (var3 != null) {
         var3.destroy();
         this.mRefreshHeader = null;
      }

   }

   public RecyclerView.Adapter getAdapter() {
      WrapAdapter var1 = this.mWrapAdapter;
      return var1 != null ? var1.getOriginalAdapter() : null;
   }

   public LoadingMoreFooter getDefaultFootView() {
      View var1 = this.mFootView;
      if (var1 == null) {
         return null;
      } else {
         return var1 instanceof LoadingMoreFooter ? (LoadingMoreFooter)var1 : null;
      }
   }

   public ArrowRefreshHeader getDefaultRefreshHeaderView() {
      ArrowRefreshHeader var2 = this.mRefreshHeader;
      ArrowRefreshHeader var1 = var2;
      if (var2 == null) {
         var1 = null;
      }

      return var1;
   }

   @Deprecated
   public View getEmptyView() {
      return this.mEmptyView;
   }

   public View getFootView() {
      if (this.mFootView == null) {
         this.mFootView = new LoadingMoreFooter(this.getContext());
      }

      return this.mFootView;
   }

   public boolean isMore() {
      return this.isNoMore ^ true;
   }

   public void loadMoreComplete() {
      this.isLoadingData = false;
      View var2 = this.mFootView;
      if (var2 instanceof LoadingMoreFooter) {
         ((LoadingMoreFooter)var2).setState(1);
      } else {
         CustomFooterViewCallBack var1 = this.footerViewCallBack;
         if (var1 != null) {
            var1.onLoadMoreComplete(var2);
         }
      }

   }

   public void notifyItemChanged(int var1) {
      if (this.mWrapAdapter.adapter != null) {
         int var2 = this.getHeaders_includingRefreshCount();
         this.mWrapAdapter.adapter.notifyItemChanged(var1 + var2);
      }
   }

   public void notifyItemChanged(int var1, Object var2) {
      if (this.mWrapAdapter.adapter != null) {
         int var3 = this.getHeaders_includingRefreshCount();
         this.mWrapAdapter.adapter.notifyItemChanged(var1 + var3, var2);
      }
   }

   public <T> void notifyItemInserted(List<T> var1, int var2) {
      if (this.mWrapAdapter.adapter != null) {
         int var3 = this.getHeaders_includingRefreshCount();
         this.mWrapAdapter.adapter.notifyItemInserted(var2 + var3);
         this.mWrapAdapter.adapter.notifyItemRangeChanged(var3, var1.size(), new Object());
      }
   }

   public <T> void notifyItemRemoved(List<T> var1, int var2) {
      if (this.mWrapAdapter.adapter != null) {
         int var3 = this.getHeaders_includingRefreshCount();
         this.mWrapAdapter.adapter.notifyItemRemoved(var2 + var3);
         this.mWrapAdapter.adapter.notifyItemRangeChanged(var3, var1.size(), new Object());
      }
   }

   protected void onAttachedToWindow() {
      super.onAttachedToWindow();

      ViewParent var2;
      for(var2 = this.getParent(); var2 != null && !(var2 instanceof CoordinatorLayout); var2 = var2.getParent()) {
      }

      if (var2 instanceof CoordinatorLayout) {
         CoordinatorLayout var4 = (CoordinatorLayout)var2;
         int var1 = var4.getChildCount() - 1;

         AppBarLayout var5;
         while(true) {
            if (var1 < 0) {
               var5 = null;
               break;
            }

            View var3 = var4.getChildAt(var1);
            if (var3 instanceof AppBarLayout) {
               var5 = (AppBarLayout)var3;
               break;
            }

            --var1;
         }

         if (var5 != null) {
            var5.addOnOffsetChangedListener(new AppBarStateChangeListener(this) {
               final XRecyclerView this$0;

               {
                  this.this$0 = var1;
               }

               public void onStateChanged(AppBarLayout var1, AppBarStateChangeListener.State var2) {
                  this.this$0.appbarState = var2;
               }
            });
         }
      }

   }

   public void onScrollStateChanged(int var1) {
      super.onScrollStateChanged(var1);
      if (var1 == 0 && this.mLoadingListener != null && !this.isLoadingData && this.loadingMoreEnabled) {
         RecyclerView.LayoutManager var3 = this.getLayoutManager();
         if (var3 instanceof GridLayoutManager) {
            var1 = ((GridLayoutManager)var3).findLastVisibleItemPosition();
         } else if (var3 instanceof StaggeredGridLayoutManager) {
            StaggeredGridLayoutManager var5 = (StaggeredGridLayoutManager)var3;
            int[] var4 = new int[var5.getSpanCount()];
            var5.findLastVisibleItemPositions(var4);
            var1 = this.findMax(var4);
         } else {
            var1 = ((LinearLayoutManager)var3).findLastVisibleItemPosition();
         }

         var3.getItemCount();
         this.getHeaders_includingRefreshCount();
         int var2 = 3;
         ArrowRefreshHeader var7 = this.mRefreshHeader;
         if (var7 != null) {
            var2 = var7.getState();
         }

         if (var3.getChildCount() > 0 && var1 >= this.mWrapAdapter.getItemCount() - 1 && !this.isNoMore && var2 < 2) {
            this.isLoadingData = true;
            View var8 = this.mFootView;
            if (var8 instanceof LoadingMoreFooter) {
               ((LoadingMoreFooter)var8).setState(0);
            } else {
               CustomFooterViewCallBack var6 = this.footerViewCallBack;
               if (var6 != null) {
                  var6.onLoadingMore(var8);
               }
            }

            this.mLoadingListener.onLoadMore();
         }
      }

   }

   public void onScrolled(int var1, int var2) {
      super.onScrolled(var1, var2);
      ScrollAlphaChangeListener var4 = this.scrollAlphaChangeListener;
      if (var4 != null) {
         var1 = var4.setLimitHeight();
         var2 += this.scrollDyCounter;
         this.scrollDyCounter = var2;
         if (var2 <= 0) {
            this.scrollAlphaChangeListener.onAlphaChange(0);
         } else if (var2 <= var1 && var2 > 0) {
            float var3 = (float)var2 / (float)var1;
            this.scrollAlphaChangeListener.onAlphaChange((int)(var3 * 255.0F));
         } else {
            this.scrollAlphaChangeListener.onAlphaChange(255);
         }

      }
   }

   public boolean onTouchEvent(MotionEvent var1) {
      if (this.mLastY == -1.0F) {
         this.mLastY = var1.getRawY();
      }

      int var4 = var1.getAction();
      if (var4 != 0) {
         ArrowRefreshHeader var5;
         if (var4 != 2) {
            this.mLastY = -1.0F;
            if (this.isOnTop() && this.pullRefreshEnabled && this.appbarState == AppBarStateChangeListener.State.EXPANDED) {
               var5 = this.mRefreshHeader;
               if (var5 != null && var5.releaseAction()) {
                  LoadingListener var6 = this.mLoadingListener;
                  if (var6 != null) {
                     var6.onRefresh();
                  }
               }
            }
         } else {
            float var2 = var1.getRawY();
            float var3 = this.mLastY;
            this.mLastY = var1.getRawY();
            if (this.isOnTop() && this.pullRefreshEnabled && this.appbarState == AppBarStateChangeListener.State.EXPANDED) {
               var5 = this.mRefreshHeader;
               if (var5 != null) {
                  var5.onMove((var2 - var3) / this.dragRate);
                  if (this.mRefreshHeader.getVisibleHeight() > 0 && this.mRefreshHeader.getState() < 2) {
                     return false;
                  }
               }
            }
         }
      } else {
         this.mLastY = var1.getRawY();
      }

      return super.onTouchEvent(var1);
   }

   public void refresh() {
      if (this.pullRefreshEnabled && this.mLoadingListener != null) {
         if (this.mRefreshHeader == null) {
            this.mRefreshHeader = new ArrowRefreshHeader(this.getContext());
         }

         this.mRefreshHeader.setState(2);
         this.mLoadingListener.onRefresh();
      }

   }

   public void refreshComplete() {
      ArrowRefreshHeader var1 = this.mRefreshHeader;
      if (var1 != null) {
         var1.refreshComplete();
      }

      this.setNoMore(false);
   }

   public void removeAllHeaderView() {
      ArrayList var1 = this.mHeaderViews;
      if (var1 != null && sHeaderTypes != null) {
         var1.clear();
         WrapAdapter var2 = this.mWrapAdapter;
         if (var2 != null) {
            var2.notifyDataSetChanged();
         }
      }

   }

   public void removeHeaderView(View var1) {
      ArrayList var2 = this.mHeaderViews;
      if (var2 != null && sHeaderTypes != null && var1 != null) {
         Iterator var5 = var2.iterator();

         while(var5.hasNext()) {
            View var3 = (View)var5.next();
            if (var3 == var1) {
               this.mHeaderViews.remove(var3);
               break;
            }
         }

         WrapAdapter var4 = this.mWrapAdapter;
         if (var4 != null) {
            var4.notifyDataSetChanged();
         }
      }

   }

   public void reset() {
      this.setNoMore(false);
      this.loadMoreComplete();
      this.refreshComplete();
   }

   public void scrollToPosition(int var1) {
      super.scrollToPosition(var1);
      if (var1 == 0) {
         this.scrollDyCounter = 0;
      }

   }

   public void setAdapter(RecyclerView.Adapter var1) {
      WrapAdapter var2 = new WrapAdapter(this, var1);
      this.mWrapAdapter = var2;
      super.setAdapter(var2);
      var1.registerAdapterDataObserver(this.mDataObserver);
      this.mDataObserver.onChanged();
   }

   public void setDragRate(float var1) {
      if (!((double)var1 <= 0.5)) {
         this.dragRate = var1;
      }
   }

   @Deprecated
   public void setEmptyView(View var1) {
      this.mEmptyView = var1;
      this.mDataObserver.onChanged();
   }

   public void setFootView(View var1, CustomFooterViewCallBack var2) {
      if (var1 != null && var2 != null) {
         this.mFootView = var1;
         this.footerViewCallBack = var2;
      }

   }

   public void setFootViewText(String var1, String var2) {
      View var3 = this.mFootView;
      if (var3 instanceof LoadingMoreFooter) {
         ((LoadingMoreFooter)var3).setLoadingHint(var1);
         ((LoadingMoreFooter)this.mFootView).setNoMoreHint(var2);
      }

   }

   public void setLayoutManager(RecyclerView.LayoutManager var1) {
      super.setLayoutManager(var1);
      if (this.mWrapAdapter != null && var1 instanceof GridLayoutManager) {
         GridLayoutManager var2 = (GridLayoutManager)var1;
         var2.setSpanSizeLookup(new GridLayoutManager.SpanSizeLookup(this, var2) {
            final XRecyclerView this$0;
            final GridLayoutManager val$gridManager;

            {
               this.this$0 = var1;
               this.val$gridManager = var2;
            }

            public int getSpanSize(int var1) {
               if (!this.this$0.mWrapAdapter.isHeader(var1) && !this.this$0.mWrapAdapter.isFooter(var1) && !this.this$0.mWrapAdapter.isRefreshHeader(var1)) {
                  var1 = 1;
               } else {
                  var1 = this.val$gridManager.getSpanCount();
               }

               return var1;
            }
         });
      }

   }

   public void setLimitNumberToCallLoadMore(int var1) {
      this.limitNumberToCallLoadMore = var1;
   }

   public void setLoadingListener(LoadingListener var1) {
      this.mLoadingListener = var1;
   }

   public void setLoadingMoreEnabled(boolean var1) {
      this.loadingMoreEnabled = var1;
      if (!var1) {
         View var2 = this.mFootView;
         if (var2 instanceof LoadingMoreFooter) {
            ((LoadingMoreFooter)var2).setState(1);
         }
      }

   }

   public void setNoMore(boolean var1) {
      this.isLoadingData = false;
      this.isNoMore = var1;
      View var3 = this.mFootView;
      if (var3 instanceof LoadingMoreFooter) {
         LoadingMoreFooter var5 = (LoadingMoreFooter)var3;
         byte var2;
         if (var1) {
            var2 = 2;
         } else {
            var2 = 1;
         }

         var5.setState(var2);
      } else {
         CustomFooterViewCallBack var4 = this.footerViewCallBack;
         if (var4 != null) {
            var4.onSetNoMore(var3, var1);
         }
      }

   }

   public void setPullRefreshEnabled(boolean var1) {
      this.pullRefreshEnabled = var1;
   }

   public void setRefreshTimeSpKeyName(String var1) {
      ArrowRefreshHeader var2 = this.mRefreshHeader;
      if (var2 != null) {
         var2.setXrRefreshTimeKey(var1);
      }

   }

   public void setScrollAlphaChangeListener(ScrollAlphaChangeListener var1) {
      this.scrollAlphaChangeListener = var1;
   }

   private class DataObserver extends RecyclerView.AdapterDataObserver {
      final XRecyclerView this$0;

      private DataObserver(XRecyclerView var1) {
         this.this$0 = var1;
      }

      // $FF: synthetic method
      DataObserver(XRecyclerView var1, Object var2) {
         this(var1);
      }

      public void onChanged() {
         if (this.this$0.mWrapAdapter != null) {
            this.this$0.mWrapAdapter.notifyDataSetChanged();
         }

         if (this.this$0.mWrapAdapter != null && this.this$0.mEmptyView != null) {
            int var2 = this.this$0.mWrapAdapter.getHeadersCount() + 1;
            int var1 = var2;
            if (this.this$0.loadingMoreEnabled) {
               var1 = var2 + 1;
            }

            if (this.this$0.mWrapAdapter.getItemCount() == var1) {
               this.this$0.mEmptyView.setVisibility(0);
               this.this$0.setVisibility(8);
            } else {
               this.this$0.mEmptyView.setVisibility(8);
               this.this$0.setVisibility(0);
            }
         }

      }

      public void onItemRangeChanged(int var1, int var2) {
         this.this$0.mWrapAdapter.notifyItemRangeChanged(var1, var2);
      }

      public void onItemRangeChanged(int var1, int var2, Object var3) {
         this.this$0.mWrapAdapter.notifyItemRangeChanged(var1, var2, var3);
      }

      public void onItemRangeInserted(int var1, int var2) {
         this.this$0.mWrapAdapter.notifyItemRangeInserted(var1, var2);
      }

      public void onItemRangeMoved(int var1, int var2, int var3) {
         this.this$0.mWrapAdapter.notifyItemMoved(var1, var2);
      }

      public void onItemRangeRemoved(int var1, int var2) {
         this.this$0.mWrapAdapter.notifyItemRangeRemoved(var1, var2);
      }
   }

   public class DividerItemDecoration extends RecyclerView.ItemDecoration {
      private Drawable mDivider;
      private int mOrientation;
      final XRecyclerView this$0;

      public DividerItemDecoration(XRecyclerView var1, Drawable var2) {
         this.this$0 = var1;
         this.mDivider = var2;
      }

      private void drawHorizontalDividers(Canvas var1, RecyclerView var2) {
         int var7 = var2.getPaddingTop();
         int var6 = var2.getHeight();
         int var5 = var2.getPaddingBottom();
         int var4 = var2.getChildCount();

         for(int var3 = 0; var3 < var4 - 1; ++var3) {
            View var11 = var2.getChildAt(var3);
            RecyclerView.LayoutParams var10 = (RecyclerView.LayoutParams)var11.getLayoutParams();
            int var9 = var11.getRight() + var10.rightMargin;
            int var8 = this.mDivider.getIntrinsicWidth();
            this.mDivider.setBounds(var9, var7, var8 + var9, var6 - var5);
            this.mDivider.draw(var1);
         }

      }

      private void drawVerticalDividers(Canvas var1, RecyclerView var2) {
         int var7 = var2.getPaddingLeft();
         int var4 = var2.getWidth();
         int var6 = var2.getPaddingRight();
         int var5 = var2.getChildCount();

         for(int var3 = 0; var3 < var5 - 1; ++var3) {
            View var11 = var2.getChildAt(var3);
            RecyclerView.LayoutParams var10 = (RecyclerView.LayoutParams)var11.getLayoutParams();
            int var9 = var11.getBottom() + var10.bottomMargin;
            int var8 = this.mDivider.getIntrinsicHeight();
            this.mDivider.setBounds(var7, var9, var4 - var6, var8 + var9);
            this.mDivider.draw(var1);
         }

      }

      public void getItemOffsets(Rect var1, View var2, RecyclerView var3, RecyclerView.State var4) {
         super.getItemOffsets(var1, var2, var3, var4);
         if (var3.getChildAdapterPosition(var2) > this.this$0.mWrapAdapter.getHeadersCount() + 1) {
            int var5 = ((LinearLayoutManager)var3.getLayoutManager()).getOrientation();
            this.mOrientation = var5;
            if (var5 == 0) {
               var1.left = this.mDivider.getIntrinsicWidth();
            } else if (var5 == 1) {
               var1.top = this.mDivider.getIntrinsicHeight();
            }

         }
      }

      public void onDraw(Canvas var1, RecyclerView var2, RecyclerView.State var3) {
         int var4 = this.mOrientation;
         if (var4 == 0) {
            this.drawHorizontalDividers(var1, var2);
         } else if (var4 == 1) {
            this.drawVerticalDividers(var1, var2);
         }

      }
   }

   public interface LoadingListener {
      void onLoadMore();

      void onRefresh();
   }

   public interface ScrollAlphaChangeListener {
      void onAlphaChange(int var1);

      int setLimitHeight();
   }

   private class WrapAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
      private RecyclerView.Adapter adapter;
      final XRecyclerView this$0;

      public WrapAdapter(XRecyclerView var1, RecyclerView.Adapter var2) {
         this.this$0 = var1;
         this.adapter = var2;
      }

      public int getHeadersCount() {
         return this.this$0.mHeaderViews == null ? 0 : this.this$0.mHeaderViews.size();
      }

      public int getItemCount() {
         byte var1;
         if (this.this$0.loadingMoreEnabled) {
            var1 = 2;
         } else {
            var1 = 1;
         }

         int var2;
         if (this.adapter != null) {
            var2 = this.getHeadersCount() + this.adapter.getItemCount();
         } else {
            var2 = this.getHeadersCount();
         }

         return var2 + var1;
      }

      public long getItemId(int var1) {
         if (this.adapter != null && var1 >= this.getHeadersCount() + 1) {
            var1 -= this.getHeadersCount() + 1;
            if (var1 < this.adapter.getItemCount()) {
               return this.adapter.getItemId(var1);
            }
         }

         return -1L;
      }

      public int getItemViewType(int var1) {
         int var2 = var1 - (this.getHeadersCount() + 1);
         if (this.isRefreshHeader(var1)) {
            return 10000;
         } else if (this.isHeader(var1)) {
            return (Integer)XRecyclerView.sHeaderTypes.get(var1 - 1);
         } else if (this.isFooter(var1)) {
            return 10001;
         } else {
            RecyclerView.Adapter var3 = this.adapter;
            if (var3 != null && var2 < var3.getItemCount()) {
               var1 = this.adapter.getItemViewType(var2);
               if (!this.this$0.isReservedItemViewType(var1)) {
                  return var1;
               } else {
                  throw new IllegalStateException("XRecyclerView require itemViewType in adapter should be less than 10000 ");
               }
            } else {
               return 0;
            }
         }
      }

      public RecyclerView.Adapter getOriginalAdapter() {
         return this.adapter;
      }

      public boolean isFooter(int var1) {
         boolean var4 = this.this$0.loadingMoreEnabled;
         boolean var3 = false;
         boolean var2 = var3;
         if (var4) {
            var2 = var3;
            if (var1 == this.getItemCount() - 1) {
               var2 = true;
            }
         }

         return var2;
      }

      public boolean isHeader(int var1) {
         ArrayList var4 = this.this$0.mHeaderViews;
         boolean var3 = false;
         if (var4 == null) {
            return false;
         } else {
            boolean var2 = var3;
            if (var1 >= 1) {
               var2 = var3;
               if (var1 < this.this$0.mHeaderViews.size() + 1) {
                  var2 = true;
               }
            }

            return var2;
         }
      }

      public boolean isRefreshHeader(int var1) {
         boolean var2;
         if (var1 == 0) {
            var2 = true;
         } else {
            var2 = false;
         }

         return var2;
      }

      public void onAttachedToRecyclerView(RecyclerView var1) {
         super.onAttachedToRecyclerView(var1);
         RecyclerView.LayoutManager var2 = var1.getLayoutManager();
         if (var2 instanceof GridLayoutManager) {
            GridLayoutManager var3 = (GridLayoutManager)var2;
            var3.setSpanSizeLookup(new GridLayoutManager.SpanSizeLookup(this, var3) {
               final WrapAdapter this$1;
               final GridLayoutManager val$gridManager;

               {
                  this.this$1 = var1;
                  this.val$gridManager = var2;
               }

               public int getSpanSize(int var1) {
                  if (!this.this$1.isHeader(var1) && !this.this$1.isFooter(var1) && !this.this$1.isRefreshHeader(var1)) {
                     var1 = 1;
                  } else {
                     var1 = this.val$gridManager.getSpanCount();
                  }

                  return var1;
               }
            });
         }

         this.adapter.onAttachedToRecyclerView(var1);
      }

      public void onBindViewHolder(RecyclerView.ViewHolder var1, int var2) {
         if (!this.isHeader(var2) && !this.isRefreshHeader(var2)) {
            var2 -= this.getHeadersCount() + 1;
            RecyclerView.Adapter var3 = this.adapter;
            if (var3 != null && var2 < var3.getItemCount()) {
               this.adapter.onBindViewHolder(var1, var2);
            }
         }

      }

      public void onBindViewHolder(RecyclerView.ViewHolder var1, int var2, List<Object> var3) {
         if (!this.isHeader(var2) && !this.isRefreshHeader(var2)) {
            var2 -= this.getHeadersCount() + 1;
            RecyclerView.Adapter var4 = this.adapter;
            if (var4 != null && var2 < var4.getItemCount()) {
               if (var3.isEmpty()) {
                  this.adapter.onBindViewHolder(var1, var2);
               } else {
                  this.adapter.onBindViewHolder(var1, var2, var3);
               }
            }
         }

      }

      public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup var1, int var2) {
         if (var2 == 10000) {
            if (this.this$0.mRefreshHeader == null) {
               this.this$0.mRefreshHeader = new ArrowRefreshHeader(var1.getContext());
            }

            return new SimpleViewHolder(this, this.this$0.mRefreshHeader);
         } else if (this.this$0.isHeaderType(var2)) {
            return new SimpleViewHolder(this, this.this$0.getHeaderViewByType(var2));
         } else if (var2 == 10001) {
            if (this.this$0.mFootView == null) {
               this.this$0.mFootView = new LoadingMoreFooter(var1.getContext());
            }

            this.this$0.mFootView.setVisibility(8);
            return new SimpleViewHolder(this, this.this$0.mFootView);
         } else {
            return this.adapter.onCreateViewHolder(var1, var2);
         }
      }

      public void onDetachedFromRecyclerView(RecyclerView var1) {
         this.adapter.onDetachedFromRecyclerView(var1);
      }

      public boolean onFailedToRecycleView(RecyclerView.ViewHolder var1) {
         return this.adapter.onFailedToRecycleView(var1);
      }

      public void onViewAttachedToWindow(RecyclerView.ViewHolder var1) {
         super.onViewAttachedToWindow(var1);
         ViewGroup.LayoutParams var2 = var1.itemView.getLayoutParams();
         if (var2 != null && var2 instanceof StaggeredGridLayoutManager.LayoutParams && (this.isHeader(var1.getLayoutPosition()) || this.isRefreshHeader(var1.getLayoutPosition()) || this.isFooter(var1.getLayoutPosition()))) {
            ((StaggeredGridLayoutManager.LayoutParams)var2).setFullSpan(true);
         }

         this.adapter.onViewAttachedToWindow(var1);
      }

      public void onViewDetachedFromWindow(RecyclerView.ViewHolder var1) {
         this.adapter.onViewDetachedFromWindow(var1);
      }

      public void onViewRecycled(RecyclerView.ViewHolder var1) {
         this.adapter.onViewRecycled(var1);
      }

      public void registerAdapterDataObserver(RecyclerView.AdapterDataObserver var1) {
         this.adapter.registerAdapterDataObserver(var1);
      }

      public void unregisterAdapterDataObserver(RecyclerView.AdapterDataObserver var1) {
         this.adapter.unregisterAdapterDataObserver(var1);
      }

      private class SimpleViewHolder extends RecyclerView.ViewHolder {
         final WrapAdapter this$1;

         public SimpleViewHolder(WrapAdapter var1, View var2) {
            super(var2);
            this.this$1 = var1;
         }
      }
   }
}
