package com.contrarywind.timer;

import android.os.Handler;
import android.os.Message;
import com.contrarywind.view.WheelView;

public final class MessageHandler extends Handler {
   public static final int WHAT_INVALIDATE_LOOP_VIEW = 1000;
   public static final int WHAT_ITEM_SELECTED = 3000;
   public static final int WHAT_SMOOTH_SCROLL = 2000;
   private final WheelView wheelView;

   public MessageHandler(WheelView var1) {
      this.wheelView = var1;
   }

   public final void handleMessage(Message var1) {
      int var2 = var1.what;
      if (var2 != 1000) {
         if (var2 != 2000) {
            if (var2 == 3000) {
               this.wheelView.onItemSelected();
            }
         } else {
            this.wheelView.smoothScroll(WheelView.ACTION.FLING);
         }
      } else {
         this.wheelView.invalidate();
      }

   }
}
