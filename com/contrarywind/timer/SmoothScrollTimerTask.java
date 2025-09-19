package com.contrarywind.timer;

import com.contrarywind.view.WheelView;
import java.util.TimerTask;

public final class SmoothScrollTimerTask extends TimerTask {
   private int offset;
   private int realOffset;
   private int realTotalOffset;
   private final WheelView wheelView;

   public SmoothScrollTimerTask(WheelView var1, int var2) {
      this.wheelView = var1;
      this.offset = var2;
      this.realTotalOffset = Integer.MAX_VALUE;
      this.realOffset = 0;
   }

   public final void run() {
      if (this.realTotalOffset == Integer.MAX_VALUE) {
         this.realTotalOffset = this.offset;
      }

      int var5 = this.realTotalOffset;
      int var4 = (int)((float)var5 * 0.1F);
      this.realOffset = var4;
      if (var4 == 0) {
         if (var5 < 0) {
            this.realOffset = -1;
         } else {
            this.realOffset = 1;
         }
      }

      if (Math.abs(var5) <= 1) {
         this.wheelView.cancelFuture();
         this.wheelView.getHandler().sendEmptyMessage(3000);
      } else {
         WheelView var6 = this.wheelView;
         var6.setTotalScrollY(var6.getTotalScrollY() + (float)this.realOffset);
         if (!this.wheelView.isLoop()) {
            float var3 = this.wheelView.getItemHeight();
            float var1 = (float)(-this.wheelView.getInitPosition());
            float var2 = (float)(this.wheelView.getItemsCount() - 1 - this.wheelView.getInitPosition());
            if (this.wheelView.getTotalScrollY() <= var1 * var3 || this.wheelView.getTotalScrollY() >= var2 * var3) {
               var6 = this.wheelView;
               var6.setTotalScrollY(var6.getTotalScrollY() - (float)this.realOffset);
               this.wheelView.cancelFuture();
               this.wheelView.getHandler().sendEmptyMessage(3000);
               return;
            }
         }

         this.wheelView.getHandler().sendEmptyMessage(1000);
         this.realTotalOffset -= this.realOffset;
      }

   }
}
