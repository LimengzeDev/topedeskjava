package com.google.android.flexbox;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class FlexboxItemDecoration extends RecyclerView.ItemDecoration {
   public static final int BOTH = 3;
   public static final int HORIZONTAL = 1;
   private static final int[] LIST_DIVIDER_ATTRS = new int[]{16843284};
   public static final int VERTICAL = 2;
   private Drawable mDrawable;
   private int mOrientation;

   public FlexboxItemDecoration(Context var1) {
      TypedArray var2 = var1.obtainStyledAttributes(LIST_DIVIDER_ATTRS);
      this.mDrawable = var2.getDrawable(0);
      var2.recycle();
      this.setOrientation(3);
   }

   private void drawHorizontalDecorations(Canvas var1, RecyclerView var2) {
      if (this.needsHorizontalDecoration()) {
         FlexboxLayoutManager var15 = (FlexboxLayoutManager)var2.getLayoutManager();
         int var9 = var15.getFlexDirection();
         int var12 = var2.getLeft();
         int var13 = var2.getPaddingLeft();
         int var10 = var2.getRight();
         int var14 = var2.getPaddingRight();
         int var11 = var2.getChildCount();

         for(int var4 = 0; var4 < var11; ++var4) {
            View var17 = var2.getChildAt(var4);
            RecyclerView.LayoutParams var16 = (RecyclerView.LayoutParams)var17.getLayoutParams();
            int var5;
            int var6;
            if (var9 == 3) {
               var6 = var17.getBottom() + var16.bottomMargin;
               var5 = this.mDrawable.getIntrinsicHeight() + var6;
            } else {
               var5 = var17.getTop() - var16.topMargin;
               var6 = var5 - this.mDrawable.getIntrinsicHeight();
            }

            int var3;
            int var7;
            label28: {
               int var8;
               if (var15.isMainAxisDirectionHorizontal()) {
                  if (var15.isLayoutRtl()) {
                     var7 = Math.min(var17.getRight() + var16.rightMargin + this.mDrawable.getIntrinsicWidth(), var10 + var14);
                     var3 = var17.getLeft() - var16.leftMargin;
                     break label28;
                  }

                  var3 = Math.max(var17.getLeft() - var16.leftMargin - this.mDrawable.getIntrinsicWidth(), var12 - var13);
                  var8 = var17.getRight();
                  var7 = var16.rightMargin;
               } else {
                  var3 = var17.getLeft() - var16.leftMargin;
                  var8 = var17.getRight();
                  var7 = var16.rightMargin;
               }

               var7 += var8;
            }

            this.mDrawable.setBounds(var3, var6, var7, var5);
            this.mDrawable.draw(var1);
         }

      }
   }

   private void drawVerticalDecorations(Canvas var1, RecyclerView var2) {
      if (this.needsVerticalDecoration()) {
         FlexboxLayoutManager var15 = (FlexboxLayoutManager)var2.getLayoutManager();
         int var12 = var2.getTop();
         int var11 = var2.getPaddingTop();
         int var10 = var2.getBottom();
         int var9 = var2.getPaddingBottom();
         int var13 = var2.getChildCount();
         int var14 = var15.getFlexDirection();

         for(int var4 = 0; var4 < var13; ++var4) {
            View var17 = var2.getChildAt(var4);
            RecyclerView.LayoutParams var16 = (RecyclerView.LayoutParams)var17.getLayoutParams();
            int var5;
            int var6;
            if (var15.isLayoutRtl()) {
               var6 = var17.getRight() + var16.rightMargin;
               var5 = this.mDrawable.getIntrinsicWidth() + var6;
            } else {
               var5 = var17.getLeft() - var16.leftMargin;
               var6 = var5 - this.mDrawable.getIntrinsicWidth();
            }

            int var3;
            int var7;
            label28: {
               int var8;
               if (var15.isMainAxisDirectionHorizontal()) {
                  var3 = var17.getTop() - var16.topMargin;
                  var7 = var17.getBottom();
                  var8 = var16.bottomMargin;
               } else {
                  if (var14 == 3) {
                     var7 = Math.min(var17.getBottom() + var16.bottomMargin + this.mDrawable.getIntrinsicHeight(), var10 + var9);
                     var3 = var17.getTop() - var16.topMargin;
                     break label28;
                  }

                  var3 = Math.max(var17.getTop() - var16.topMargin - this.mDrawable.getIntrinsicHeight(), var12 - var11);
                  var7 = var17.getBottom();
                  var8 = var16.bottomMargin;
               }

               var7 += var8;
            }

            this.mDrawable.setBounds(var6, var3, var5, var7);
            this.mDrawable.draw(var1);
         }

      }
   }

   private boolean isFirstItemInLine(int var1, List<FlexLine> var2, FlexboxLayoutManager var3) {
      int var4 = var3.getPositionToFlexLineIndex(var1);
      boolean var5 = true;
      if (var4 != -1 && var4 < var3.getFlexLinesInternal().size() && ((FlexLine)var3.getFlexLinesInternal().get(var4)).mFirstIndex == var1) {
         return true;
      } else if (var1 == 0) {
         return true;
      } else if (var2.size() == 0) {
         return false;
      } else {
         if (((FlexLine)var2.get(var2.size() - 1)).mLastIndex != var1 - 1) {
            var5 = false;
         }

         return var5;
      }
   }

   private boolean needsHorizontalDecoration() {
      int var1 = this.mOrientation;
      boolean var2 = true;
      if ((var1 & 1) <= 0) {
         var2 = false;
      }

      return var2;
   }

   private boolean needsVerticalDecoration() {
      boolean var1;
      if ((this.mOrientation & 2) > 0) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   private void setOffsetAlongCrossAxis(Rect var1, int var2, FlexboxLayoutManager var3, List<FlexLine> var4) {
      if (var4.size() != 0) {
         if (var3.getPositionToFlexLineIndex(var2) != 0) {
            if (var3.isMainAxisDirectionHorizontal()) {
               if (!this.needsHorizontalDecoration()) {
                  var1.top = 0;
                  var1.bottom = 0;
                  return;
               }

               var1.top = this.mDrawable.getIntrinsicHeight();
               var1.bottom = 0;
            } else {
               if (!this.needsVerticalDecoration()) {
                  return;
               }

               if (var3.isLayoutRtl()) {
                  var1.right = this.mDrawable.getIntrinsicWidth();
                  var1.left = 0;
               } else {
                  var1.left = this.mDrawable.getIntrinsicWidth();
                  var1.right = 0;
               }
            }

         }
      }
   }

   private void setOffsetAlongMainAxis(Rect var1, int var2, FlexboxLayoutManager var3, List<FlexLine> var4, int var5) {
      if (!this.isFirstItemInLine(var2, var4, var3)) {
         if (var3.isMainAxisDirectionHorizontal()) {
            if (!this.needsVerticalDecoration()) {
               var1.left = 0;
               var1.right = 0;
               return;
            }

            if (var3.isLayoutRtl()) {
               var1.right = this.mDrawable.getIntrinsicWidth();
               var1.left = 0;
            } else {
               var1.left = this.mDrawable.getIntrinsicWidth();
               var1.right = 0;
            }
         } else {
            if (!this.needsHorizontalDecoration()) {
               var1.top = 0;
               var1.bottom = 0;
               return;
            }

            if (var5 == 3) {
               var1.bottom = this.mDrawable.getIntrinsicHeight();
               var1.top = 0;
            } else {
               var1.top = this.mDrawable.getIntrinsicHeight();
               var1.bottom = 0;
            }
         }

      }
   }

   public void getItemOffsets(Rect var1, View var2, RecyclerView var3, RecyclerView.State var4) {
      int var5 = var3.getChildAdapterPosition(var2);
      if (var5 != 0) {
         if (!this.needsHorizontalDecoration() && !this.needsVerticalDecoration()) {
            var1.set(0, 0, 0, 0);
         } else {
            FlexboxLayoutManager var6 = (FlexboxLayoutManager)var3.getLayoutManager();
            List var7 = var6.getFlexLines();
            this.setOffsetAlongMainAxis(var1, var5, var6, var7, var6.getFlexDirection());
            this.setOffsetAlongCrossAxis(var1, var5, var6, var7);
         }
      }
   }

   public void onDraw(Canvas var1, RecyclerView var2, RecyclerView.State var3) {
      this.drawHorizontalDecorations(var1, var2);
      this.drawVerticalDecorations(var1, var2);
   }

   public void setDrawable(Drawable var1) {
      if (var1 != null) {
         this.mDrawable = var1;
      } else {
         throw new IllegalArgumentException("Drawable cannot be null.");
      }
   }

   public void setOrientation(int var1) {
      this.mOrientation = var1;
   }
}
