package com.github.gzuliyujiang.wheelpicker;

import android.app.Activity;
import android.view.View;
import com.github.gzuliyujiang.basepicker.ConfirmPicker;
import com.github.gzuliyujiang.wheelpicker.contract.OnDatePickedListener;
import com.github.gzuliyujiang.wheelpicker.widget.DateWheelLayout;

public class DatePicker extends ConfirmPicker {
   private OnDatePickedListener onDatePickedListener;
   protected DateWheelLayout wheelLayout;

   public DatePicker(Activity var1) {
      super(var1);
   }

   public DatePicker(Activity var1, int var2) {
      super(var1, var2);
   }

   protected View createBodyView(Activity var1) {
      DateWheelLayout var2 = new DateWheelLayout(var1);
      this.wheelLayout = var2;
      return var2;
   }

   public final DateWheelLayout getWheelLayout() {
      return this.wheelLayout;
   }

   protected void initData() {
      super.initData();
      this.wheelLayout.setDateMode(this.provideDateMode());
   }

   protected void initView(View var1) {
      super.initView(var1);
   }

   protected void onCancel() {
   }

   protected void onOk() {
      if (this.onDatePickedListener != null) {
         int var1 = this.wheelLayout.getSelectedYear();
         int var2 = this.wheelLayout.getSelectedMonth();
         int var3 = this.wheelLayout.getSelectedDay();
         this.onDatePickedListener.onDatePicked(var1, var2, var3);
      }

   }

   protected int provideDateMode() {
      return 0;
   }

   public void setOnDatePickedListener(OnDatePickedListener var1) {
      this.onDatePickedListener = var1;
   }
}
