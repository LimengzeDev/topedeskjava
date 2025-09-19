package com.tpln.desktop_login.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.viewpager.widget.ViewPager;

public class NoScrollViewPager extends ViewPager {
   private boolean isNoScroll = true;

   public NoScrollViewPager(Context var1) {
      super(var1);
   }

   public NoScrollViewPager(Context var1, AttributeSet var2) {
      super(var1, var2);
   }

   public boolean onInterceptTouchEvent(MotionEvent var1) {
      try {
         boolean var2 = super.onInterceptTouchEvent(var1);
         return var2;
      } catch (IllegalArgumentException var3) {
         return false;
      }
   }

   public boolean onTouchEvent(MotionEvent var1) {
      if (this.isNoScroll) {
         return false;
      } else {
         try {
            boolean var2 = super.onTouchEvent(var1);
            return var2;
         } catch (IllegalArgumentException var3) {
            var3.printStackTrace();
            return false;
         }
      }
   }

   public void scrollTo(int var1, int var2) {
      super.scrollTo(var1, var2);
   }

   public void setIsNoScroll(boolean var1) {
      this.isNoScroll = var1;
   }
}
