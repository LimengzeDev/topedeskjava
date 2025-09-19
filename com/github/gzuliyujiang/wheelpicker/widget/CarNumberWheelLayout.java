package com.github.gzuliyujiang.wheelpicker.widget;

import android.content.Context;
import android.util.AttributeSet;
import com.github.gzuliyujiang.wheelpicker.impl.CarNumberProvider;

public class CarNumberWheelLayout extends LinkageWheelLayout {
   public CarNumberWheelLayout(Context var1) {
      super(var1);
   }

   public CarNumberWheelLayout(Context var1, AttributeSet var2) {
      super(var1, var2);
   }

   public CarNumberWheelLayout(Context var1, AttributeSet var2, int var3) {
      super(var1, var2, var3);
   }

   public CarNumberWheelLayout(Context var1, AttributeSet var2, int var3, int var4) {
      super(var1, var2, var3, var4);
   }

   protected void onInit(Context var1) {
      super.onInit(var1);
      this.setData(new CarNumberProvider());
   }
}
