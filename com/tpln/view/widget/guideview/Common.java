package com.tpln.view.widget.guideview;

import android.graphics.Rect;
import android.view.LayoutInflater;
import android.view.View;

class Common {
   static View componentToView(LayoutInflater var0, Component var1) {
      View var3 = var1.getView(var0);
      MaskView.LayoutParams var2 = new MaskView.LayoutParams(-2, -2);
      var2.offsetX = var1.getXOffset();
      var2.offsetY = var1.getYOffset();
      var2.targetAnchor = var1.getAnchor();
      var2.targetParentPosition = var1.getFitPosition();
      var3.setLayoutParams(var2);
      return var3;
   }

   static Rect getViewAbsRect(View var0, int var1, int var2) {
      int[] var4 = new int[2];
      var0.getLocationInWindow(var4);
      Rect var3 = new Rect();
      var3.set(var4[0], var4[1], var4[0] + var0.getMeasuredWidth(), var4[1] + var0.getMeasuredHeight());
      var3.offset(-var1, -var2);
      return var3;
   }
}
