package com.contrarywind.timer;

import com.contrarywind.view.WheelView;
import java.util.TimerTask;

public final class InertiaTimerTask extends TimerTask {
   private float mCurrentVelocityY;
   private final float mFirstVelocityY;
   private final WheelView mWheelView;

   public InertiaTimerTask(WheelView var1, float var2) {
      this.mWheelView = var1;
      this.mFirstVelocityY = var2;
      this.mCurrentVelocityY = 2.14748365E9F;
   }

   public final void run() {
      float var5;
      float var6;
      if (this.mCurrentVelocityY == 2.14748365E9F) {
         var6 = Math.abs(this.mFirstVelocityY);
         var5 = 2000.0F;
         if (var6 > 2000.0F) {
            if (!(this.mFirstVelocityY > 0.0F)) {
               var5 = -2000.0F;
            }

            this.mCurrentVelocityY = var5;
         } else {
            this.mCurrentVelocityY = this.mFirstVelocityY;
         }
      }

      if (Math.abs(this.mCurrentVelocityY) >= 0.0F && Math.abs(this.mCurrentVelocityY) <= 20.0F) {
         this.mWheelView.cancelFuture();
         this.mWheelView.getHandler().sendEmptyMessage(2000);
      } else {
         int var10 = (int)(this.mCurrentVelocityY / 100.0F);
         WheelView var11 = this.mWheelView;
         var5 = var11.getTotalScrollY();
         float var9 = (float)var10;
         var11.setTotalScrollY(var5 - var9);
         if (!this.mWheelView.isLoop()) {
            var5 = this.mWheelView.getItemHeight();
            float var7 = (float)(-this.mWheelView.getInitPosition()) * var5;
            float var8 = (float)(this.mWheelView.getItemsCount() - 1 - this.mWheelView.getInitPosition()) * var5;
            double var1 = (double)this.mWheelView.getTotalScrollY();
            double var3 = (double)var5 * 0.25;
            if (var1 - var3 < (double)var7) {
               var5 = this.mWheelView.getTotalScrollY() + var9;
               var6 = var8;
            } else {
               var5 = var7;
               var6 = var8;
               if ((double)this.mWheelView.getTotalScrollY() + var3 > (double)var8) {
                  var6 = this.mWheelView.getTotalScrollY() + var9;
                  var5 = var7;
               }
            }

            if (this.mWheelView.getTotalScrollY() <= var5) {
               this.mCurrentVelocityY = 40.0F;
               this.mWheelView.setTotalScrollY((float)((int)var5));
            } else if (this.mWheelView.getTotalScrollY() >= var6) {
               this.mWheelView.setTotalScrollY((float)((int)var6));
               this.mCurrentVelocityY = -40.0F;
            }
         }

         var5 = this.mCurrentVelocityY;
         if (var5 < 0.0F) {
            this.mCurrentVelocityY = var5 + 20.0F;
         } else {
            this.mCurrentVelocityY = var5 - 20.0F;
         }

         this.mWheelView.getHandler().sendEmptyMessage(1000);
      }
   }
}
