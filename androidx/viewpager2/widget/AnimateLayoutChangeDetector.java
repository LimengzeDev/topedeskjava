package androidx.viewpager2.widget;

import android.animation.LayoutTransition;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import java.util.Arrays;
import java.util.Comparator;

final class AnimateLayoutChangeDetector {
   private static final ViewGroup.MarginLayoutParams ZERO_MARGIN_LAYOUT_PARAMS;
   private LinearLayoutManager mLayoutManager;

   static {
      ViewGroup.MarginLayoutParams var0 = new ViewGroup.MarginLayoutParams(-1, -1);
      ZERO_MARGIN_LAYOUT_PARAMS = var0;
      var0.setMargins(0, 0, 0, 0);
   }

   AnimateLayoutChangeDetector(LinearLayoutManager var1) {
      this.mLayoutManager = var1;
   }

   private boolean arePagesLaidOutContiguously() {
      int var5 = this.mLayoutManager.getChildCount();
      if (var5 == 0) {
         return true;
      } else {
         boolean var1;
         if (this.mLayoutManager.getOrientation() == 0) {
            var1 = true;
         } else {
            var1 = false;
         }

         int[][] var7 = new int[var5][2];

         int var2;
         for(var2 = 0; var2 < var5; ++var2) {
            View var8 = this.mLayoutManager.getChildAt(var2);
            if (var8 == null) {
               throw new IllegalStateException("null view contained in the view hierarchy");
            }

            ViewGroup.LayoutParams var6 = var8.getLayoutParams();
            ViewGroup.MarginLayoutParams var11;
            if (var6 instanceof ViewGroup.MarginLayoutParams) {
               var11 = (ViewGroup.MarginLayoutParams)var6;
            } else {
               var11 = ZERO_MARGIN_LAYOUT_PARAMS;
            }

            int[] var9 = var7[var2];
            int var3;
            int var4;
            if (var1) {
               var3 = var8.getLeft();
               var4 = var11.leftMargin;
            } else {
               var3 = var8.getTop();
               var4 = var11.topMargin;
            }

            var9[0] = var3 - var4;
            var9 = var7[var2];
            if (var1) {
               var3 = var8.getRight();
               var4 = var11.rightMargin;
            } else {
               var3 = var8.getBottom();
               var4 = var11.bottomMargin;
            }

            var9[1] = var3 + var4;
         }

         Arrays.sort(var7, new Comparator<int[]>(this) {
            final AnimateLayoutChangeDetector this$0;

            {
               this.this$0 = var1;
            }

            public int compare(int[] var1, int[] var2) {
               return var1[0] - var2[0];
            }
         });

         int var10;
         for(var10 = 1; var10 < var5; ++var10) {
            if (var7[var10 - 1][1] != var7[var10][0]) {
               return false;
            }
         }

         var10 = var7[0][1];
         var2 = var7[0][0];
         if (var7[0][0] <= 0 && var7[var5 - 1][1] >= var10 - var2) {
            return true;
         } else {
            return false;
         }
      }
   }

   private boolean hasRunningChangingLayoutTransition() {
      int var2 = this.mLayoutManager.getChildCount();

      for(int var1 = 0; var1 < var2; ++var1) {
         if (hasRunningChangingLayoutTransition(this.mLayoutManager.getChildAt(var1))) {
            return true;
         }
      }

      return false;
   }

   private static boolean hasRunningChangingLayoutTransition(View var0) {
      if (var0 instanceof ViewGroup) {
         ViewGroup var4 = (ViewGroup)var0;
         LayoutTransition var3 = var4.getLayoutTransition();
         if (var3 != null && var3.isChangingLayout()) {
            return true;
         }

         int var2 = var4.getChildCount();

         for(int var1 = 0; var1 < var2; ++var1) {
            if (hasRunningChangingLayoutTransition(var4.getChildAt(var1))) {
               return true;
            }
         }
      }

      return false;
   }

   boolean mayHaveInterferingAnimations() {
      boolean var2 = this.arePagesLaidOutContiguously();
      boolean var1 = true;
      if (var2 && this.mLayoutManager.getChildCount() > 1 || !this.hasRunningChangingLayoutTransition()) {
         var1 = false;
      }

      return var1;
   }
}
