package com.bigkoo.pickerview.builder;

import android.content.Context;
import android.graphics.Typeface;
import android.view.View;
import android.view.ViewGroup;
import com.bigkoo.pickerview.configure.PickerOptions;
import com.bigkoo.pickerview.listener.CustomListener;
import com.bigkoo.pickerview.listener.OnOptionsSelectChangeListener;
import com.bigkoo.pickerview.listener.OnOptionsSelectListener;
import com.bigkoo.pickerview.view.OptionsPickerView;
import com.contrarywind.view.WheelView;

public class OptionsPickerBuilder {
   private PickerOptions mPickerOptions;

   public OptionsPickerBuilder(Context var1, OnOptionsSelectListener var2) {
      PickerOptions var3 = new PickerOptions(1);
      this.mPickerOptions = var3;
      var3.context = var1;
      this.mPickerOptions.optionsSelectListener = var2;
   }

   public OptionsPickerBuilder addOnCancelClickListener(View.OnClickListener var1) {
      this.mPickerOptions.cancelListener = var1;
      return this;
   }

   public <T> OptionsPickerView<T> build() {
      return new OptionsPickerView(this.mPickerOptions);
   }

   public OptionsPickerBuilder isAlphaGradient(boolean var1) {
      this.mPickerOptions.isAlphaGradient = var1;
      return this;
   }

   public OptionsPickerBuilder isCenterLabel(boolean var1) {
      this.mPickerOptions.isCenterLabel = var1;
      return this;
   }

   public OptionsPickerBuilder isDialog(boolean var1) {
      this.mPickerOptions.isDialog = var1;
      return this;
   }

   public OptionsPickerBuilder isRestoreItem(boolean var1) {
      this.mPickerOptions.isRestoreItem = var1;
      return this;
   }

   @Deprecated
   public OptionsPickerBuilder setBackgroundId(int var1) {
      this.mPickerOptions.outSideColor = var1;
      return this;
   }

   public OptionsPickerBuilder setBgColor(int var1) {
      this.mPickerOptions.bgColorWheel = var1;
      return this;
   }

   public OptionsPickerBuilder setCancelColor(int var1) {
      this.mPickerOptions.textColorCancel = var1;
      return this;
   }

   public OptionsPickerBuilder setCancelText(String var1) {
      this.mPickerOptions.textContentCancel = var1;
      return this;
   }

   public OptionsPickerBuilder setContentTextSize(int var1) {
      this.mPickerOptions.textSizeContent = var1;
      return this;
   }

   public OptionsPickerBuilder setCyclic(boolean var1, boolean var2, boolean var3) {
      this.mPickerOptions.cyclic1 = var1;
      this.mPickerOptions.cyclic2 = var2;
      this.mPickerOptions.cyclic3 = var3;
      return this;
   }

   public OptionsPickerBuilder setDecorView(ViewGroup var1) {
      this.mPickerOptions.decorView = var1;
      return this;
   }

   public OptionsPickerBuilder setDividerColor(int var1) {
      this.mPickerOptions.dividerColor = var1;
      return this;
   }

   public OptionsPickerBuilder setDividerType(WheelView.DividerType var1) {
      this.mPickerOptions.dividerType = var1;
      return this;
   }

   public OptionsPickerBuilder setItemVisibleCount(int var1) {
      this.mPickerOptions.itemsVisibleCount = var1;
      return this;
   }

   public OptionsPickerBuilder setLabels(String var1, String var2, String var3) {
      this.mPickerOptions.label1 = var1;
      this.mPickerOptions.label2 = var2;
      this.mPickerOptions.label3 = var3;
      return this;
   }

   public OptionsPickerBuilder setLayoutRes(int var1, CustomListener var2) {
      this.mPickerOptions.layoutRes = var1;
      this.mPickerOptions.customListener = var2;
      return this;
   }

   public OptionsPickerBuilder setLineSpacingMultiplier(float var1) {
      this.mPickerOptions.lineSpacingMultiplier = var1;
      return this;
   }

   public OptionsPickerBuilder setOptionsSelectChangeListener(OnOptionsSelectChangeListener var1) {
      this.mPickerOptions.optionsSelectChangeListener = var1;
      return this;
   }

   public OptionsPickerBuilder setOutSideCancelable(boolean var1) {
      this.mPickerOptions.cancelable = var1;
      return this;
   }

   public OptionsPickerBuilder setOutSideColor(int var1) {
      this.mPickerOptions.outSideColor = var1;
      return this;
   }

   public OptionsPickerBuilder setSelectOptions(int var1) {
      this.mPickerOptions.option1 = var1;
      return this;
   }

   public OptionsPickerBuilder setSelectOptions(int var1, int var2) {
      this.mPickerOptions.option1 = var1;
      this.mPickerOptions.option2 = var2;
      return this;
   }

   public OptionsPickerBuilder setSelectOptions(int var1, int var2, int var3) {
      this.mPickerOptions.option1 = var1;
      this.mPickerOptions.option2 = var2;
      this.mPickerOptions.option3 = var3;
      return this;
   }

   public OptionsPickerBuilder setSubCalSize(int var1) {
      this.mPickerOptions.textSizeSubmitCancel = var1;
      return this;
   }

   public OptionsPickerBuilder setSubmitColor(int var1) {
      this.mPickerOptions.textColorConfirm = var1;
      return this;
   }

   public OptionsPickerBuilder setSubmitText(String var1) {
      this.mPickerOptions.textContentConfirm = var1;
      return this;
   }

   public OptionsPickerBuilder setTextColorCenter(int var1) {
      this.mPickerOptions.textColorCenter = var1;
      return this;
   }

   public OptionsPickerBuilder setTextColorOut(int var1) {
      this.mPickerOptions.textColorOut = var1;
      return this;
   }

   public OptionsPickerBuilder setTextXOffset(int var1, int var2, int var3) {
      this.mPickerOptions.x_offset_one = var1;
      this.mPickerOptions.x_offset_two = var2;
      this.mPickerOptions.x_offset_three = var3;
      return this;
   }

   public OptionsPickerBuilder setTitleBgColor(int var1) {
      this.mPickerOptions.bgColorTitle = var1;
      return this;
   }

   public OptionsPickerBuilder setTitleColor(int var1) {
      this.mPickerOptions.textColorTitle = var1;
      return this;
   }

   public OptionsPickerBuilder setTitleSize(int var1) {
      this.mPickerOptions.textSizeTitle = var1;
      return this;
   }

   public OptionsPickerBuilder setTitleText(String var1) {
      this.mPickerOptions.textContentTitle = var1;
      return this;
   }

   public OptionsPickerBuilder setTypeface(Typeface var1) {
      this.mPickerOptions.font = var1;
      return this;
   }
}
