package com.github.gzuliyujiang.wheelpicker;

import android.app.Activity;
import android.view.View;
import com.github.gzuliyujiang.wheelpicker.contract.LinkageProvider;
import com.github.gzuliyujiang.wheelpicker.contract.OnCarNumberPickedListener;
import com.github.gzuliyujiang.wheelpicker.contract.OnLinkagePickedListener;
import com.github.gzuliyujiang.wheelpicker.widget.CarNumberWheelLayout;

public class CarNumberPicker extends LinkagePicker {
   private OnCarNumberPickedListener onCarNumberPickedListener;

   public CarNumberPicker(Activity var1) {
      super(var1);
   }

   public CarNumberPicker(Activity var1, int var2) {
      super(var1, var2);
   }

   protected View createBodyView(Activity var1) {
      this.wheelLayout = new CarNumberWheelLayout(var1);
      return this.wheelLayout;
   }

   protected void onOk() {
      if (this.onCarNumberPickedListener != null) {
         String var1 = this.wheelLayout.getFirstWheelView().getCurrentItem().toString();
         String var2 = this.wheelLayout.getSecondWheelView().getCurrentItem().toString();
         this.onCarNumberPickedListener.onCarNumberPicked(var1, var2);
      }

   }

   @Deprecated
   public void setData(LinkageProvider var1) {
      throw new UnsupportedOperationException("Data already preset");
   }

   public void setOnCarNumberPickedListener(OnCarNumberPickedListener var1) {
      this.onCarNumberPickedListener = var1;
   }

   @Deprecated
   public void setOnLinkagePickedListener(OnLinkagePickedListener var1) {
      throw new UnsupportedOperationException("Use setOnCarNumberPickedListener instead");
   }
}
