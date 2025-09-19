package com.google.android.material.tabs;

import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.View;
import com.google.android.material.animation.AnimationUtils;
import com.google.android.material.internal.ViewUtils;

class TabIndicatorInterpolator {
   private static final int MIN_INDICATOR_WIDTH = 24;

   static RectF calculateIndicatorWidthForTab(TabLayout var0, View var1) {
      if (var1 == null) {
         return new RectF();
      } else {
         return !var0.isTabIndicatorFullWidth() && var1 instanceof TabLayout.TabView ? calculateTabViewContentBounds((TabLayout.TabView)var1, 24) : new RectF((float)var1.getLeft(), (float)var1.getTop(), (float)var1.getRight(), (float)var1.getBottom());
      }
   }

   static RectF calculateTabViewContentBounds(TabLayout.TabView var0, int var1) {
      int var2 = var0.getContentWidth();
      int var4 = var0.getContentHeight();
      int var3 = (int)ViewUtils.dpToPx(var0.getContext(), var1);
      var1 = var2;
      if (var2 < var3) {
         var1 = var3;
      }

      var2 = (var0.getLeft() + var0.getRight()) / 2;
      var3 = (var0.getTop() + var0.getBottom()) / 2;
      var1 /= 2;
      int var5 = var4 / 2;
      var4 = var2 / 2;
      return new RectF((float)(var2 - var1), (float)(var3 - var5), (float)(var1 + var2), (float)(var3 + var4));
   }

   void setIndicatorBoundsForOffset(TabLayout var1, View var2, View var3, float var4, Drawable var5) {
      RectF var7 = calculateIndicatorWidthForTab(var1, var2);
      RectF var6 = calculateIndicatorWidthForTab(var1, var3);
      var5.setBounds(AnimationUtils.lerp((int)var7.left, (int)var6.left, var4), var5.getBounds().top, AnimationUtils.lerp((int)var7.right, (int)var6.right, var4), var5.getBounds().bottom);
   }

   void setIndicatorBoundsForTab(TabLayout var1, View var2, Drawable var3) {
      RectF var4 = calculateIndicatorWidthForTab(var1, var2);
      var3.setBounds((int)var4.left, var3.getBounds().top, (int)var4.right, var3.getBounds().bottom);
   }
}
