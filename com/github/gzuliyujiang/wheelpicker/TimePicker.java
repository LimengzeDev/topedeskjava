package com.github.gzuliyujiang.wheelpicker;

import android.app.Activity;
import android.view.View;
import com.github.gzuliyujiang.basepicker.ConfirmPicker;
import com.github.gzuliyujiang.wheelpicker.contract.OnTimePickedListener;
import com.github.gzuliyujiang.wheelpicker.widget.TimeWheelLayout;

public class TimePicker extends ConfirmPicker {
   private OnTimePickedListener onTimePickedListener;
   protected TimeWheelLayout wheelLayout;

   public TimePicker(Activity var1) {
      super(var1);
   }

   public TimePicker(Activity var1, int var2) {
      super(var1, var2);
   }

   protected View createBodyView(Activity var1) {
      TimeWheelLayout var2 = new TimeWheelLayout(var1);
      this.wheelLayout = var2;
      return var2;
   }

   public final TimeWheelLayout getWheelLayout() {
      return this.wheelLayout;
   }

   protected void initData() {
      super.initData();
      this.wheelLayout.setTimeMode(this.provideTimeMode());
   }

   protected void initView(View var1) {
      super.initView(var1);
   }

   protected void onCancel() {
   }

   protected void onOk() {
      if (this.onTimePickedListener != null) {
         int var3 = this.wheelLayout.getSelectedHour();
         int var2 = this.wheelLayout.getSelectedMinute();
         int var1 = this.wheelLayout.getSelectedSecond();
         this.onTimePickedListener.onTimePicked(var3, var2, var1);
      }

   }

   protected int provideTimeMode() {
      return 0;
   }

   public void setOnTimePickedListener(OnTimePickedListener var1) {
      this.onTimePickedListener = var1;
   }
}
