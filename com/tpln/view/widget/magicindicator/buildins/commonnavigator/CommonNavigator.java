package com.tpln.view.widget.magicindicator.buildins.commonnavigator;

import android.content.Context;
import android.database.DataSetObserver;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.LinearLayout;
import com.tpln.view.R;
import com.tpln.view.widget.magicindicator.IPagerNavigator;
import com.tpln.view.widget.magicindicator.NavigatorHelper;
import com.tpln.view.widget.magicindicator.buildins.commonnavigator.abs.CommonNavigatorAdapter;
import com.tpln.view.widget.magicindicator.buildins.commonnavigator.abs.IMeasurablePagerTitleView;
import com.tpln.view.widget.magicindicator.buildins.commonnavigator.abs.IPagerIndicator;
import com.tpln.view.widget.magicindicator.buildins.commonnavigator.abs.IPagerTitleView;
import com.tpln.view.widget.magicindicator.buildins.commonnavigator.model.PositionData;
import java.util.ArrayList;
import java.util.List;

public class CommonNavigator extends FrameLayout implements IPagerNavigator, NavigatorHelper.OnNavigatorScrollListener {
   private CommonNavigatorAdapter mAdapter;
   private boolean mAdjustMode;
   private boolean mEnablePivotScroll;
   private boolean mFollowTouch = true;
   private IPagerIndicator mIndicator;
   private LinearLayout mIndicatorContainer;
   private boolean mIndicatorOnTop;
   private int mLeftPadding;
   private NavigatorHelper mNavigatorHelper;
   private DataSetObserver mObserver = new DataSetObserver(this) {
      final CommonNavigator this$0;

      {
         this.this$0 = var1;
      }

      public void onChanged() {
         this.this$0.mNavigatorHelper.setTotalCount(this.this$0.mAdapter.getCount());
         this.this$0.init();
      }

      public void onInvalidated() {
      }
   };
   private List<PositionData> mPositionDataList = new ArrayList();
   private boolean mReselectWhenLayout = true;
   private int mRightPadding;
   private float mScrollPivotX = 0.5F;
   private HorizontalScrollView mScrollView;
   private boolean mSkimOver;
   private boolean mSmoothScroll = true;
   private LinearLayout mTitleContainer;

   public CommonNavigator(Context var1) {
      super(var1);
      NavigatorHelper var2 = new NavigatorHelper();
      this.mNavigatorHelper = var2;
      var2.setNavigatorScrollListener(this);
   }

   private void init() {
      this.removeAllViews();
      View var1;
      if (this.mAdjustMode) {
         var1 = LayoutInflater.from(this.getContext()).inflate(R.layout.pager_navigator_layout_no_scroll, this);
      } else {
         var1 = LayoutInflater.from(this.getContext()).inflate(R.layout.pager_navigator_layout, this);
      }

      this.mScrollView = (HorizontalScrollView)var1.findViewById(R.id.scroll_view);
      LinearLayout var2 = (LinearLayout)var1.findViewById(R.id.title_container);
      this.mTitleContainer = var2;
      var2.setPadding(this.mLeftPadding, 0, this.mRightPadding, 0);
      LinearLayout var3 = (LinearLayout)var1.findViewById(R.id.indicator_container);
      this.mIndicatorContainer = var3;
      if (this.mIndicatorOnTop) {
         var3.getParent().bringChildToFront(this.mIndicatorContainer);
      }

      this.initTitlesAndIndicator();
   }

   private void initTitlesAndIndicator() {
      int var2 = this.mNavigatorHelper.getTotalCount();

      for(int var1 = 0; var1 < var2; ++var1) {
         IPagerTitleView var3 = this.mAdapter.getTitleView(this.getContext(), var1);
         if (var3 instanceof View) {
            View var4 = (View)var3;
            LinearLayout.LayoutParams var5;
            if (this.mAdjustMode) {
               var5 = new LinearLayout.LayoutParams(0, -1);
               var5.weight = this.mAdapter.getTitleWeight(this.getContext(), var1);
            } else {
               var5 = new LinearLayout.LayoutParams(-2, -1);
            }

            this.mTitleContainer.addView(var4, var5);
         }
      }

      CommonNavigatorAdapter var6 = this.mAdapter;
      if (var6 != null) {
         IPagerIndicator var7 = var6.getIndicator(this.getContext());
         this.mIndicator = var7;
         if (var7 instanceof View) {
            FrameLayout.LayoutParams var8 = new FrameLayout.LayoutParams(-1, -1);
            this.mIndicatorContainer.addView((View)this.mIndicator, var8);
         }
      }

   }

   private void preparePositionData() {
      this.mPositionDataList.clear();
      int var2 = this.mNavigatorHelper.getTotalCount();

      for(int var1 = 0; var1 < var2; ++var1) {
         PositionData var3 = new PositionData();
         View var4 = this.mTitleContainer.getChildAt(var1);
         if (var4 != null) {
            var3.mLeft = var4.getLeft();
            var3.mTop = var4.getTop();
            var3.mRight = var4.getRight();
            var3.mBottom = var4.getBottom();
            if (var4 instanceof IMeasurablePagerTitleView) {
               IMeasurablePagerTitleView var5 = (IMeasurablePagerTitleView)var4;
               var3.mContentLeft = var5.getContentLeft();
               var3.mContentTop = var5.getContentTop();
               var3.mContentRight = var5.getContentRight();
               var3.mContentBottom = var5.getContentBottom();
            } else {
               var3.mContentLeft = var3.mLeft;
               var3.mContentTop = var3.mTop;
               var3.mContentRight = var3.mRight;
               var3.mContentBottom = var3.mBottom;
            }
         }

         this.mPositionDataList.add(var3);
      }

   }

   public CommonNavigatorAdapter getAdapter() {
      return this.mAdapter;
   }

   public int getLeftPadding() {
      return this.mLeftPadding;
   }

   public IPagerIndicator getPagerIndicator() {
      return this.mIndicator;
   }

   public IPagerTitleView getPagerTitleView(int var1) {
      LinearLayout var2 = this.mTitleContainer;
      return var2 == null ? null : (IPagerTitleView)var2.getChildAt(var1);
   }

   public int getRightPadding() {
      return this.mRightPadding;
   }

   public float getScrollPivotX() {
      return this.mScrollPivotX;
   }

   public LinearLayout getTitleContainer() {
      return this.mTitleContainer;
   }

   public boolean isAdjustMode() {
      return this.mAdjustMode;
   }

   public boolean isEnablePivotScroll() {
      return this.mEnablePivotScroll;
   }

   public boolean isFollowTouch() {
      return this.mFollowTouch;
   }

   public boolean isIndicatorOnTop() {
      return this.mIndicatorOnTop;
   }

   public boolean isReselectWhenLayout() {
      return this.mReselectWhenLayout;
   }

   public boolean isSkimOver() {
      return this.mSkimOver;
   }

   public boolean isSmoothScroll() {
      return this.mSmoothScroll;
   }

   public void notifyDataSetChanged() {
      CommonNavigatorAdapter var1 = this.mAdapter;
      if (var1 != null) {
         var1.notifyDataSetChanged();
      }

   }

   public void onAttachToMagicIndicator() {
      this.init();
   }

   public void onDeselected(int var1, int var2) {
      LinearLayout var3 = this.mTitleContainer;
      if (var3 != null) {
         View var4 = var3.getChildAt(var1);
         if (var4 instanceof IPagerTitleView) {
            ((IPagerTitleView)var4).onDeselected(var1, var2);
         }

      }
   }

   public void onDetachFromMagicIndicator() {
   }

   public void onEnter(int var1, int var2, float var3, boolean var4) {
      LinearLayout var5 = this.mTitleContainer;
      if (var5 != null) {
         View var6 = var5.getChildAt(var1);
         if (var6 instanceof IPagerTitleView) {
            ((IPagerTitleView)var6).onEnter(var1, var2, var3, var4);
         }

      }
   }

   protected void onLayout(boolean var1, int var2, int var3, int var4, int var5) {
      super.onLayout(var1, var2, var3, var4, var5);
      if (this.mAdapter != null) {
         this.preparePositionData();
         IPagerIndicator var6 = this.mIndicator;
         if (var6 != null) {
            var6.onPositionDataProvide(this.mPositionDataList);
         }

         if (this.mReselectWhenLayout && this.mNavigatorHelper.getScrollState() == 0) {
            this.onPageSelected(this.mNavigatorHelper.getCurrentIndex());
            this.onPageScrolled(this.mNavigatorHelper.getCurrentIndex(), 0.0F, 0);
         }
      }

   }

   public void onLeave(int var1, int var2, float var3, boolean var4) {
      LinearLayout var5 = this.mTitleContainer;
      if (var5 != null) {
         View var6 = var5.getChildAt(var1);
         if (var6 instanceof IPagerTitleView) {
            ((IPagerTitleView)var6).onLeave(var1, var2, var3, var4);
         }

      }
   }

   public void onPageScrollStateChanged(int var1) {
      if (this.mAdapter != null) {
         this.mNavigatorHelper.onPageScrollStateChanged(var1);
         IPagerIndicator var2 = this.mIndicator;
         if (var2 != null) {
            var2.onPageScrollStateChanged(var1);
         }
      }

   }

   public void onPageScrolled(int var1, float var2, int var3) {
      if (this.mAdapter != null) {
         this.mNavigatorHelper.onPageScrolled(var1, var2, var3);
         IPagerIndicator var8 = this.mIndicator;
         if (var8 != null) {
            var8.onPageScrolled(var1, var2, var3);
         }

         if (this.mScrollView != null && this.mPositionDataList.size() > 0 && var1 >= 0 && var1 < this.mPositionDataList.size() && this.mFollowTouch) {
            var3 = Math.min(this.mPositionDataList.size() - 1, var1);
            var1 = Math.min(this.mPositionDataList.size() - 1, var1 + 1);
            PositionData var10 = (PositionData)this.mPositionDataList.get(var3);
            PositionData var9 = (PositionData)this.mPositionDataList.get(var1);
            float var6 = (float)var10.horizontalCenter() - (float)this.mScrollView.getWidth() * this.mScrollPivotX;
            float var5 = (float)var9.horizontalCenter();
            float var7 = (float)this.mScrollView.getWidth();
            float var4 = this.mScrollPivotX;
            this.mScrollView.scrollTo((int)(var6 + (var5 - var7 * var4 - var6) * var2), 0);
         }
      }

   }

   public void onPageSelected(int var1) {
      if (this.mAdapter != null) {
         this.mNavigatorHelper.onPageSelected(var1);
         IPagerIndicator var2 = this.mIndicator;
         if (var2 != null) {
            var2.onPageSelected(var1);
         }
      }

   }

   public void onSelected(int var1, int var2) {
      LinearLayout var4 = this.mTitleContainer;
      if (var4 != null) {
         View var5 = var4.getChildAt(var1);
         if (var5 instanceof IPagerTitleView) {
            ((IPagerTitleView)var5).onSelected(var1, var2);
         }

         if (!this.mAdjustMode && !this.mFollowTouch && this.mScrollView != null && this.mPositionDataList.size() > 0) {
            var1 = Math.min(this.mPositionDataList.size() - 1, var1);
            PositionData var6 = (PositionData)this.mPositionDataList.get(var1);
            if (this.mEnablePivotScroll) {
               float var3 = (float)var6.horizontalCenter() - (float)this.mScrollView.getWidth() * this.mScrollPivotX;
               if (this.mSmoothScroll) {
                  this.mScrollView.smoothScrollTo((int)var3, 0);
               } else {
                  this.mScrollView.scrollTo((int)var3, 0);
               }
            } else if (this.mScrollView.getScrollX() > var6.mLeft) {
               if (this.mSmoothScroll) {
                  this.mScrollView.smoothScrollTo(var6.mLeft, 0);
               } else {
                  this.mScrollView.scrollTo(var6.mLeft, 0);
               }
            } else if (this.mScrollView.getScrollX() + this.getWidth() < var6.mRight) {
               if (this.mSmoothScroll) {
                  this.mScrollView.smoothScrollTo(var6.mRight - this.getWidth(), 0);
               } else {
                  this.mScrollView.scrollTo(var6.mRight - this.getWidth(), 0);
               }
            }
         }

      }
   }

   public void setAdapter(CommonNavigatorAdapter var1) {
      CommonNavigatorAdapter var2 = this.mAdapter;
      if (var2 != var1) {
         if (var2 != null) {
            var2.unregisterDataSetObserver(this.mObserver);
         }

         this.mAdapter = var1;
         if (var1 != null) {
            var1.registerDataSetObserver(this.mObserver);
            this.mNavigatorHelper.setTotalCount(this.mAdapter.getCount());
            if (this.mTitleContainer != null) {
               this.mAdapter.notifyDataSetChanged();
            }
         } else {
            this.mNavigatorHelper.setTotalCount(0);
            this.init();
         }

      }
   }

   public void setAdjustMode(boolean var1) {
      this.mAdjustMode = var1;
   }

   public void setEnablePivotScroll(boolean var1) {
      this.mEnablePivotScroll = var1;
   }

   public void setFollowTouch(boolean var1) {
      this.mFollowTouch = var1;
   }

   public void setIndicatorOnTop(boolean var1) {
      this.mIndicatorOnTop = var1;
   }

   public void setLeftPadding(int var1) {
      this.mLeftPadding = var1;
   }

   public void setReselectWhenLayout(boolean var1) {
      this.mReselectWhenLayout = var1;
   }

   public void setRightPadding(int var1) {
      this.mRightPadding = var1;
   }

   public void setScrollPivotX(float var1) {
      this.mScrollPivotX = var1;
   }

   public void setSkimOver(boolean var1) {
      this.mSkimOver = var1;
      this.mNavigatorHelper.setSkimOver(var1);
   }

   public void setSmoothScroll(boolean var1) {
      this.mSmoothScroll = var1;
   }
}
