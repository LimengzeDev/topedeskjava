package com.tpln.clauncher.utils;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewTreeObserver;
import java.io.PrintStream;

public class SoftKeyBoardListener {
   private OnSoftKeyBoardChangeListener onSoftKeyBoardChangeListener;
   private View rootView;
   int rootViewVisibleHeight;

   public SoftKeyBoardListener(View var1) {
      this.rootView = var1;
      var1.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener(this) {
         final SoftKeyBoardListener this$0;

         {
            this.this$0 = var1;
         }

         public void onGlobalLayout() {
            Rect var2 = new Rect();
            this.this$0.rootView.getWindowVisibleDisplayFrame(var2);
            int var1 = var2.height();
            PrintStream var4 = System.out;
            StringBuilder var3 = new StringBuilder();
            var3.append("");
            var3.append(var1);
            var4.println(var3.toString());
            if (this.this$0.rootViewVisibleHeight == 0) {
               this.this$0.rootViewVisibleHeight = var1;
            } else if (this.this$0.rootViewVisibleHeight != var1) {
               if (this.this$0.rootViewVisibleHeight - var1 > 200) {
                  if (this.this$0.onSoftKeyBoardChangeListener != null) {
                     this.this$0.onSoftKeyBoardChangeListener.keyBoardShow(this.this$0.rootViewVisibleHeight - var1);
                  }

                  this.this$0.rootViewVisibleHeight = var1;
               } else {
                  if (var1 - this.this$0.rootViewVisibleHeight > 200) {
                     if (this.this$0.onSoftKeyBoardChangeListener != null) {
                        this.this$0.onSoftKeyBoardChangeListener.keyBoardHide(var1 - this.this$0.rootViewVisibleHeight);
                     }

                     this.this$0.rootViewVisibleHeight = var1;
                  }

               }
            }
         }
      });
   }

   public static void setListener(View var0, OnSoftKeyBoardChangeListener var1) {
      (new SoftKeyBoardListener(var0)).setOnSoftKeyBoardChangeListener(var1);
   }

   private void setOnSoftKeyBoardChangeListener(OnSoftKeyBoardChangeListener var1) {
      this.onSoftKeyBoardChangeListener = var1;
   }

   public interface OnSoftKeyBoardChangeListener {
      void keyBoardHide(int var1);

      void keyBoardShow(int var1);
   }
}
