package com.tpln.view.widget.magicindicator;

import androidx.viewpager.widget.ViewPager;
import androidx.viewpager2.widget.ViewPager2;

public class ViewPagerHelper {
   public static void bind(MagicIndicator var0, ViewPager var1) {
      var1.addOnPageChangeListener(new ViewPager.OnPageChangeListener(var0) {
         final MagicIndicator val$magicIndicator;

         {
            this.val$magicIndicator = var1;
         }

         public void onPageScrollStateChanged(int var1) {
            this.val$magicIndicator.onPageScrollStateChanged(var1);
         }

         public void onPageScrolled(int var1, float var2, int var3) {
            this.val$magicIndicator.onPageScrolled(var1, var2, var3);
         }

         public void onPageSelected(int var1) {
            this.val$magicIndicator.onPageSelected(var1);
         }
      });
   }

   public static void bind(MagicIndicator var0, ViewPager2 var1) {
      var1.registerOnPageChangeCallback(new ViewPager2.OnPageChangeCallback(var0) {
         final MagicIndicator val$magicIndicator;

         {
            this.val$magicIndicator = var1;
         }

         public void onPageScrollStateChanged(int var1) {
            this.val$magicIndicator.onPageScrollStateChanged(var1);
         }

         public void onPageScrolled(int var1, float var2, int var3) {
            this.val$magicIndicator.onPageScrolled(var1, var2, var3);
         }

         public void onPageSelected(int var1) {
            this.val$magicIndicator.onPageSelected(var1);
         }
      });
   }
}
