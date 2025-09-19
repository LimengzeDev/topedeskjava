package com.tpln.view.widget.magicindicator;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;

public class MagicIndicator extends FrameLayout {
   private IPagerNavigator mNavigator;

   public MagicIndicator(Context var1) {
      super(var1);
   }

   public MagicIndicator(Context var1, AttributeSet var2) {
      super(var1, var2);
   }

   public IPagerNavigator getNavigator() {
      return this.mNavigator;
   }

   public void onPageScrollStateChanged(int var1) {
      IPagerNavigator var2 = this.mNavigator;
      if (var2 != null) {
         var2.onPageScrollStateChanged(var1);
      }

   }

   public void onPageScrolled(int var1, float var2, int var3) {
      IPagerNavigator var4 = this.mNavigator;
      if (var4 != null) {
         var4.onPageScrolled(var1, var2, var3);
      }

   }

   public void onPageSelected(int var1) {
      IPagerNavigator var2 = this.mNavigator;
      if (var2 != null) {
         var2.onPageSelected(var1);
      }

   }

   public void setNavigator(IPagerNavigator var1) {
      IPagerNavigator var2 = this.mNavigator;
      if (var2 != var1) {
         if (var2 != null) {
            var2.onDetachFromMagicIndicator();
         }

         this.mNavigator = var1;
         this.removeAllViews();
         if (this.mNavigator instanceof View) {
            FrameLayout.LayoutParams var3 = new FrameLayout.LayoutParams(-1, -1);
            this.addView((View)this.mNavigator, var3);
            this.mNavigator.onAttachToMagicIndicator();
         }

      }
   }
}
