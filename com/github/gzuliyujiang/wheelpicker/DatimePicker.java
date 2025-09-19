package com.github.gzuliyujiang.wheelpicker;

import android.app.Activity;
import android.view.View;
import com.github.gzuliyujiang.basepicker.ConfirmPicker;
import com.github.gzuliyujiang.wheelpicker.contract.OnDatimePickedListener;
import com.github.gzuliyujiang.wheelpicker.widget.DatimeWheelLayout;

public class DatimePicker extends ConfirmPicker {
   private OnDatimePickedListener onDatimePickedListener;
   protected DatimeWheelLayout wheelLayout;

   public DatimePicker(Activity var1) {
      super(var1);
   }

   public DatimePicker(Activity var1, int var2) {
      super(var1, var2);
   }

   protected View createBodyView(Activity var1) {
      DatimeWheelLayout var2 = new DatimeWheelLayout(var1);
      this.wheelLayout = var2;
      return var2;
   }

   public final DatimeWheelLayout getWheelLayout() {
      return this.wheelLayout;
   }

   protected void initData() {
      super.initData();
      this.wheelLayout.setDateMode(this.provideDateMode());
      this.wheelLayout.setTimeMode(this.provideTimeMode());
   }

   protected void onCancel() {
   }

   protected void onOk() {
      if (this.onDatimePickedListener != null) {
         int var3 = this.wheelLayout.getSelectedYear();
         int var4 = this.wheelLayout.getSelectedMonth();
         int var1 = this.wheelLayout.getSelectedDay();
         int var5 = this.wheelLayout.getSelectedHour();
         int var6 = this.wheelLayout.getSelectedMinute();
         int var2 = this.wheelLayout.getSelectedSecond();
         this.onDatimePickedListener.onDatimePicked(var3, var4, var1, var5, var6, var2);
      }

   }

   protected int provideDateMode() {
      return 0;
   }

   protected int provideTimeMode() {
      return 1;
   }

   public void setOnDatimePickedListener(OnDatimePickedListener var1) {
      this.onDatimePickedListener = var1;
   }
}
