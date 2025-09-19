package com.google.android.material.tabs;

import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.View;
import com.google.android.material.animation.AnimationUtils;

class ElasticTabIndicatorInterpolator extends TabIndicatorInterpolator {
   private static float accInterp(float var0) {
      return (float)(1.0 - Math.cos((double)var0 * Math.PI / 2.0));
   }

   private static float decInterp(float var0) {
      return (float)Math.sin((double)var0 * Math.PI / 2.0);
   }

   void setIndicatorBoundsForOffset(TabLayout var1, View var2, View var3, float var4, Drawable var5) {
      RectF var9 = calculateIndicatorWidthForTab(var1, var2);
      RectF var8 = calculateIndicatorWidthForTab(var1, var3);
      boolean var7;
      if (var9.left < var8.left) {
         var7 = true;
      } else {
         var7 = false;
      }

      float var6;
      if (var7) {
         var6 = accInterp(var4);
         var4 = decInterp(var4);
      } else {
         var6 = decInterp(var4);
         var4 = accInterp(var4);
      }

      var5.setBounds(AnimationUtils.lerp((int)var9.left, (int)var8.left, var6), var5.getBounds().top, AnimationUtils.lerp((int)var9.right, (int)var8.right, var4), var5.getBounds().bottom);
   }
}
