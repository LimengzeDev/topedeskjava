package com.tpln.view.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import com.tpln.view.widget.xrecyclerview.XRecyclerView;

public class RecyclerViewAtViewPager2 extends XRecyclerView {
   private int startX;
   private int startY;

   public RecyclerViewAtViewPager2(Context var1) {
      super(var1);
   }

   public RecyclerViewAtViewPager2(Context var1, AttributeSet var2) {
      super(var1, var2);
   }

   public RecyclerViewAtViewPager2(Context var1, AttributeSet var2, int var3) {
      super(var1, var2, var3);
   }

   public boolean dispatchTouchEvent(MotionEvent var1) {
      int var2 = var1.getAction();
      if (var2 != 0) {
         if (var2 != 1) {
            if (var2 == 2) {
               var2 = (int)var1.getX();
               int var3 = (int)var1.getY();
               if (Math.abs(var2 - this.startX) > Math.abs(var3 - this.startY)) {
                  this.getParent().requestDisallowInterceptTouchEvent(false);
               } else {
                  this.getParent().requestDisallowInterceptTouchEvent(true);
               }

               return super.dispatchTouchEvent(var1);
            }

            if (var2 != 3) {
               return super.dispatchTouchEvent(var1);
            }
         }

         this.getParent().requestDisallowInterceptTouchEvent(true);
      } else {
         this.startX = (int)var1.getX();
         this.startY = (int)var1.getY();
         this.getParent().requestDisallowInterceptTouchEvent(true);
      }

      return super.dispatchTouchEvent(var1);
   }
}
