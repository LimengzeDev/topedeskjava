package com.contrarywind.listener;

import android.view.GestureDetector;
import android.view.MotionEvent;
import com.contrarywind.view.WheelView;

public final class LoopViewGestureListener extends GestureDetector.SimpleOnGestureListener {
   private final WheelView wheelView;

   public LoopViewGestureListener(WheelView var1) {
      this.wheelView = var1;
   }

   public final boolean onFling(MotionEvent var1, MotionEvent var2, float var3, float var4) {
      this.wheelView.scrollBy(var4);
      return true;
   }
}
