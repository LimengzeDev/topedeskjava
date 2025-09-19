package com.tpln.view.widget.magicindicator.buildins.commonnavigator.titles.badge;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import com.tpln.view.widget.magicindicator.buildins.commonnavigator.abs.IMeasurablePagerTitleView;
import com.tpln.view.widget.magicindicator.buildins.commonnavigator.abs.IPagerTitleView;

public class BadgePagerTitleView extends FrameLayout implements IMeasurablePagerTitleView {
   private boolean mAutoCancelBadge = true;
   private View mBadgeView;
   private IPagerTitleView mInnerPagerTitleView;
   private BadgeRule mXBadgeRule;
   private BadgeRule mYBadgeRule;

   public BadgePagerTitleView(Context var1) {
      super(var1);
   }

   public View getBadgeView() {
      return this.mBadgeView;
   }

   public int getContentBottom() {
      IPagerTitleView var1 = this.mInnerPagerTitleView;
      return var1 instanceof IMeasurablePagerTitleView ? ((IMeasurablePagerTitleView)var1).getContentBottom() : this.getBottom();
   }

   public int getContentLeft() {
      return this.mInnerPagerTitleView instanceof IMeasurablePagerTitleView ? this.getLeft() + ((IMeasurablePagerTitleView)this.mInnerPagerTitleView).getContentLeft() : this.getLeft();
   }

   public int getContentRight() {
      return this.mInnerPagerTitleView instanceof IMeasurablePagerTitleView ? this.getLeft() + ((IMeasurablePagerTitleView)this.mInnerPagerTitleView).getContentRight() : this.getRight();
   }

   public int getContentTop() {
      IPagerTitleView var1 = this.mInnerPagerTitleView;
      return var1 instanceof IMeasurablePagerTitleView ? ((IMeasurablePagerTitleView)var1).getContentTop() : this.getTop();
   }

   public IPagerTitleView getInnerPagerTitleView() {
      return this.mInnerPagerTitleView;
   }

   public BadgeRule getXBadgeRule() {
      return this.mXBadgeRule;
   }

   public BadgeRule getYBadgeRule() {
      return this.mYBadgeRule;
   }

   public boolean isAutoCancelBadge() {
      return this.mAutoCancelBadge;
   }

   public void onDeselected(int var1, int var2) {
      IPagerTitleView var3 = this.mInnerPagerTitleView;
      if (var3 != null) {
         var3.onDeselected(var1, var2);
      }

   }

   public void onEnter(int var1, int var2, float var3, boolean var4) {
      IPagerTitleView var5 = this.mInnerPagerTitleView;
      if (var5 != null) {
         var5.onEnter(var1, var2, var3, var4);
      }

   }

   protected void onLayout(boolean var1, int var2, int var3, int var4, int var5) {
      super.onLayout(var1, var2, var3, var4, var5);
      IPagerTitleView var7 = this.mInnerPagerTitleView;
      if (var7 instanceof View && this.mBadgeView != null) {
         int[] var6 = new int[14];
         View var10 = (View)var7;
         var6[0] = var10.getLeft();
         var6[1] = var10.getTop();
         var6[2] = var10.getRight();
         var6[3] = var10.getBottom();
         IPagerTitleView var8 = this.mInnerPagerTitleView;
         if (var8 instanceof IMeasurablePagerTitleView) {
            IMeasurablePagerTitleView var12 = (IMeasurablePagerTitleView)var8;
            var6[4] = var12.getContentLeft();
            var6[5] = var12.getContentTop();
            var6[6] = var12.getContentRight();
            var6[7] = var12.getContentBottom();
         } else {
            for(var2 = 4; var2 < 8; ++var2) {
               var6[var2] = var6[var2 - 4];
            }
         }

         var6[8] = var10.getWidth() / 2;
         var6[9] = var10.getHeight() / 2;
         var6[10] = var6[4] / 2;
         var6[11] = var6[5] / 2;
         var6[12] = var6[6] + (var6[2] - var6[6]) / 2;
         var6[13] = var6[7] + (var6[3] - var6[7]) / 2;
         BadgeRule var11 = this.mXBadgeRule;
         if (var11 != null) {
            var3 = var6[var11.getAnchor().ordinal()];
            var2 = this.mXBadgeRule.getOffset();
            var10 = this.mBadgeView;
            var10.offsetLeftAndRight(var3 + var2 - var10.getLeft());
         }

         var11 = this.mYBadgeRule;
         if (var11 != null) {
            var2 = var6[var11.getAnchor().ordinal()];
            var3 = this.mYBadgeRule.getOffset();
            View var9 = this.mBadgeView;
            var9.offsetTopAndBottom(var2 + var3 - var9.getTop());
         }
      }

   }

   public void onLeave(int var1, int var2, float var3, boolean var4) {
      IPagerTitleView var5 = this.mInnerPagerTitleView;
      if (var5 != null) {
         var5.onLeave(var1, var2, var3, var4);
      }

   }

   public void onSelected(int var1, int var2) {
      IPagerTitleView var3 = this.mInnerPagerTitleView;
      if (var3 != null) {
         var3.onSelected(var1, var2);
      }

      if (this.mAutoCancelBadge) {
         this.setBadgeView((View)null);
      }

   }

   public void setAutoCancelBadge(boolean var1) {
      this.mAutoCancelBadge = var1;
   }

   public void setBadgeView(View var1) {
      if (this.mBadgeView != var1) {
         this.mBadgeView = var1;
         this.removeAllViews();
         FrameLayout.LayoutParams var2;
         if (this.mInnerPagerTitleView instanceof View) {
            var2 = new FrameLayout.LayoutParams(-1, -1);
            this.addView((View)this.mInnerPagerTitleView, var2);
         }

         if (this.mBadgeView != null) {
            var2 = new FrameLayout.LayoutParams(-2, -2);
            this.addView(this.mBadgeView, var2);
         }

      }
   }

   public void setInnerPagerTitleView(IPagerTitleView var1) {
      if (this.mInnerPagerTitleView != var1) {
         this.mInnerPagerTitleView = var1;
         this.removeAllViews();
         FrameLayout.LayoutParams var2;
         if (this.mInnerPagerTitleView instanceof View) {
            var2 = new FrameLayout.LayoutParams(-1, -1);
            this.addView((View)this.mInnerPagerTitleView, var2);
         }

         if (this.mBadgeView != null) {
            var2 = new FrameLayout.LayoutParams(-2, -2);
            this.addView(this.mBadgeView, var2);
         }

      }
   }

   public void setXBadgeRule(BadgeRule var1) {
      if (var1 != null) {
         BadgeAnchor var2 = var1.getAnchor();
         if (var2 != BadgeAnchor.LEFT && var2 != BadgeAnchor.RIGHT && var2 != BadgeAnchor.CONTENT_LEFT && var2 != BadgeAnchor.CONTENT_RIGHT && var2 != BadgeAnchor.CENTER_X && var2 != BadgeAnchor.LEFT_EDGE_CENTER_X && var2 != BadgeAnchor.RIGHT_EDGE_CENTER_X) {
            throw new IllegalArgumentException("x badge rule is wrong.");
         }
      }

      this.mXBadgeRule = var1;
   }

   public void setYBadgeRule(BadgeRule var1) {
      if (var1 != null) {
         BadgeAnchor var2 = var1.getAnchor();
         if (var2 != BadgeAnchor.TOP && var2 != BadgeAnchor.BOTTOM && var2 != BadgeAnchor.CONTENT_TOP && var2 != BadgeAnchor.CONTENT_BOTTOM && var2 != BadgeAnchor.CENTER_Y && var2 != BadgeAnchor.TOP_EDGE_CENTER_Y && var2 != BadgeAnchor.BOTTOM_EDGE_CENTER_Y) {
            throw new IllegalArgumentException("y badge rule is wrong.");
         }
      }

      this.mYBadgeRule = var1;
   }
}
