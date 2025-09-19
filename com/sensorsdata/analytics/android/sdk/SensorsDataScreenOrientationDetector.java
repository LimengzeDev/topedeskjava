package com.sensorsdata.analytics.android.sdk;

import android.content.Context;
import android.view.OrientationEventListener;

public class SensorsDataScreenOrientationDetector extends OrientationEventListener {
   private int mCurrentOrientation;

   public SensorsDataScreenOrientationDetector(Context var1, int var2) {
      super(var1, var2);
   }

   public String getOrientation() {
      int var1 = this.mCurrentOrientation;
      if (var1 != 0 && var1 != 180) {
         return var1 != 90 && var1 != 270 ? null : "landscape";
      } else {
         return "portrait";
      }
   }

   public void onOrientationChanged(int var1) {
      if (var1 != -1) {
         if (var1 >= 45 && var1 <= 315) {
            if (var1 > 45 && var1 < 135) {
               this.mCurrentOrientation = 90;
            } else if (var1 > 135 && var1 < 225) {
               this.mCurrentOrientation = 180;
            } else if (var1 > 225 && var1 < 315) {
               this.mCurrentOrientation = 270;
            }
         } else {
            this.mCurrentOrientation = 0;
         }

      }
   }
}
