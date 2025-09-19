package com.github.gzuliyujiang.wheelpicker;

import android.app.Activity;
import android.view.View;
import android.widget.TextView;
import com.github.gzuliyujiang.basepicker.ConfirmPicker;
import com.github.gzuliyujiang.wheelpicker.contract.OnOptionPickedListener;
import com.github.gzuliyujiang.wheelpicker.widget.OptionWheelLayout;
import com.github.gzuliyujiang.wheelview.widget.WheelView;
import java.util.Arrays;
import java.util.List;

public class OptionPicker extends ConfirmPicker {
   private List<?> data;
   private int defaultPosition = -1;
   private Object defaultValue;
   private boolean initialized = false;
   private OnOptionPickedListener onOptionPickedListener;
   protected OptionWheelLayout wheelLayout;

   public OptionPicker(Activity var1) {
      super(var1);
   }

   public OptionPicker(Activity var1, int var2) {
      super(var1, var2);
   }

   protected View createBodyView(Activity var1) {
      OptionWheelLayout var2 = new OptionWheelLayout(var1);
      this.wheelLayout = var2;
      return var2;
   }

   public final TextView getLabelView() {
      return this.wheelLayout.getLabelView();
   }

   public final OptionWheelLayout getWheelLayout() {
      return this.wheelLayout;
   }

   public final WheelView getWheelView() {
      return this.wheelLayout.getWheelView();
   }

   protected void initData() {
      super.initData();
      this.initialized = true;
      List var2 = this.data;
      if (var2 == null || var2.size() == 0) {
         this.data = this.provideData();
      }

      this.wheelLayout.setData(this.data);
      Object var3 = this.defaultValue;
      if (var3 != null) {
         this.wheelLayout.setDefaultValue(var3);
      }

      int var1 = this.defaultPosition;
      if (var1 != -1) {
         this.wheelLayout.setDefaultPosition(var1);
      }

   }

   protected void onCancel() {
   }

   protected void onOk() {
      if (this.onOptionPickedListener != null) {
         int var1 = this.wheelLayout.getWheelView().getCurrentPosition();
         Object var2 = this.wheelLayout.getWheelView().getCurrentItem();
         this.onOptionPickedListener.onOptionPicked(var1, var2);
      }

   }

   protected List<?> provideData() {
      return null;
   }

   public void setData(List<?> var1) {
      this.data = var1;
      if (this.initialized) {
         this.wheelLayout.setData(var1);
      }

   }

   public void setData(Object... var1) {
      this.setData(Arrays.asList(var1));
   }

   public void setDefaultPosition(int var1) {
      this.defaultPosition = var1;
      if (this.initialized) {
         this.wheelLayout.setDefaultPosition(var1);
      }

   }

   public void setDefaultValue(Object var1) {
      this.defaultValue = var1;
      if (this.initialized) {
         this.wheelLayout.setDefaultValue(var1);
      }

   }

   public void setOnOptionPickedListener(OnOptionPickedListener var1) {
      this.onOptionPickedListener = var1;
   }
}
