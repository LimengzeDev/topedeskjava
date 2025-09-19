package com.tpln.view.widget.note;

import android.app.Dialog;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.Window;

public abstract class BaseOutSideDialog extends Dialog {
   protected BaseOutSideDialog(Context var1, int var2) {
      super(var1, var2);
   }

   private boolean isOutOfBounds(Context var1, MotionEvent var2) {
      int var6 = (int)var2.getX();
      int var5 = (int)var2.getY();
      int var3 = ViewConfiguration.get(var1).getScaledWindowTouchSlop();
      Window var9 = this.getWindow();
      boolean var8 = false;
      boolean var7 = var8;
      if (var9 != null) {
         View var10 = this.getWindow().getDecorView();
         int var4 = -var3;
         if (var6 >= var4 && var5 >= var4 && var6 <= var10.getWidth() + var3) {
            var7 = var8;
            if (var5 <= var10.getHeight() + var3) {
               return var7;
            }
         }

         var7 = true;
      }

      return var7;
   }

   public boolean onTouchEvent(MotionEvent var1) {
      if (this.isOutOfBounds(this.getContext(), var1)) {
         this.onTouchOutside();
      }

      return super.onTouchEvent(var1);
   }

   protected abstract void onTouchOutside();
}
