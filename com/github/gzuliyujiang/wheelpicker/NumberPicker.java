package com.github.gzuliyujiang.wheelpicker;

import android.app.Activity;
import android.view.View;
import android.widget.TextView;
import com.github.gzuliyujiang.basepicker.ConfirmPicker;
import com.github.gzuliyujiang.wheelpicker.contract.OnNumberPickedListener;
import com.github.gzuliyujiang.wheelpicker.widget.NumberWheelLayout;
import com.github.gzuliyujiang.wheelview.contract.WheelFormatter;
import com.github.gzuliyujiang.wheelview.widget.WheelView;

public class NumberPicker extends ConfirmPicker {
   private OnNumberPickedListener onNumberPickedListener;
   protected NumberWheelLayout wheelLayout;

   public NumberPicker(Activity var1) {
      super(var1);
   }

   public NumberPicker(Activity var1, int var2) {
      super(var1, var2);
   }

   protected View createBodyView(Activity var1) {
      NumberWheelLayout var2 = new NumberWheelLayout(var1);
      this.wheelLayout = var2;
      return var2;
   }

   public final TextView getLabelView() {
      return this.wheelLayout.getLabelView();
   }

   public final NumberWheelLayout getWheelLayout() {
      return this.wheelLayout;
   }

   public final WheelView getWheelView() {
      return this.wheelLayout.getWheelView();
   }

   protected void onCancel() {
   }

   protected void onOk() {
      if (this.onNumberPickedListener != null) {
         int var1 = this.wheelLayout.getWheelView().getCurrentPosition();
         Object var2 = this.wheelLayout.getWheelView().getCurrentItem();
         this.onNumberPickedListener.onNumberPicked(var1, (Number)var2);
      }

   }

   public void setDefaultPosition(int var1) {
      this.wheelLayout.setDefaultPosition(var1);
   }

   public void setDefaultValue(Object var1) {
      this.wheelLayout.setDefaultValue(var1);
   }

   public void setFormatter(WheelFormatter var1) {
      this.wheelLayout.getWheelView().setFormatter(var1);
   }

   public final void setOnNumberPickedListener(OnNumberPickedListener var1) {
      this.onNumberPickedListener = var1;
   }

   public void setRange(float var1, float var2, float var3) {
      this.wheelLayout.setRange(var1, var2, var3);
   }

   public void setRange(int var1, int var2, int var3) {
      this.wheelLayout.setRange(var1, var2, var3);
   }
}
