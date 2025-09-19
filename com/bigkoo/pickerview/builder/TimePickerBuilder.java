package com.bigkoo.pickerview.builder;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.bigkoo.pickerview.configure.PickerOptions;
import com.bigkoo.pickerview.listener.CustomListener;
import com.bigkoo.pickerview.listener.OnTimeSelectChangeListener;
import com.bigkoo.pickerview.listener.OnTimeSelectListener;
import com.bigkoo.pickerview.view.TimePickerView;
import com.contrarywind.view.WheelView;
import java.util.Calendar;

public class TimePickerBuilder {
   private PickerOptions mPickerOptions;

   public TimePickerBuilder(Context var1, OnTimeSelectListener var2) {
      PickerOptions var3 = new PickerOptions(2);
      this.mPickerOptions = var3;
      var3.context = var1;
      this.mPickerOptions.timeSelectListener = var2;
   }

   public TimePickerBuilder addOnCancelClickListener(View.OnClickListener var1) {
      this.mPickerOptions.cancelListener = var1;
      return this;
   }

   public TimePickerView build() {
      return new TimePickerView(this.mPickerOptions);
   }

   public TimePickerBuilder isAlphaGradient(boolean var1) {
      this.mPickerOptions.isAlphaGradient = var1;
      return this;
   }

   public TimePickerBuilder isCenterLabel(boolean var1) {
      this.mPickerOptions.isCenterLabel = var1;
      return this;
   }

   public TimePickerBuilder isCyclic(boolean var1) {
      this.mPickerOptions.cyclic = var1;
      return this;
   }

   public TimePickerBuilder isDialog(boolean var1) {
      this.mPickerOptions.isDialog = var1;
      return this;
   }

   public TimePickerBuilder isInternationalWheel(boolean var1) {
      this.mPickerOptions.isInternational = var1;
      return this;
   }

   @Deprecated
   public TimePickerBuilder setBackgroundId(int var1) {
      this.mPickerOptions.outSideColor = var1;
      return this;
   }

   public TimePickerBuilder setBgColor(int var1) {
      this.mPickerOptions.bgColorWheel = var1;
      return this;
   }

   public TimePickerBuilder setCancelColor(int var1) {
      this.mPickerOptions.textColorCancel = var1;
      return this;
   }

   public TimePickerBuilder setCancelText(String var1) {
      this.mPickerOptions.textContentCancel = var1;
      return this;
   }

   public TimePickerBuilder setContentTextSize(int var1) {
      this.mPickerOptions.textSizeContent = var1;
      return this;
   }

   public TimePickerBuilder setDate(Calendar var1) {
      this.mPickerOptions.date = var1;
      return this;
   }

   public TimePickerBuilder setDecorView(ViewGroup var1) {
      this.mPickerOptions.decorView = var1;
      return this;
   }

   public TimePickerBuilder setDividerColor(int var1) {
      this.mPickerOptions.dividerColor = var1;
      return this;
   }

   public TimePickerBuilder setDividerType(WheelView.DividerType var1) {
      this.mPickerOptions.dividerType = var1;
      return this;
   }

   public TimePickerBuilder setGravity(int var1) {
      this.mPickerOptions.textGravity = var1;
      return this;
   }

   public TimePickerBuilder setItemVisibleCount(int var1) {
      this.mPickerOptions.itemsVisibleCount = var1;
      return this;
   }

   public TimePickerBuilder setLabel(String var1, String var2, String var3, String var4, String var5, String var6) {
      this.mPickerOptions.label_year = var1;
      this.mPickerOptions.label_month = var2;
      this.mPickerOptions.label_day = var3;
      this.mPickerOptions.label_hours = var4;
      this.mPickerOptions.label_minutes = var5;
      this.mPickerOptions.label_seconds = var6;
      return this;
   }

   public TimePickerBuilder setLayoutRes(int var1, CustomListener var2) {
      this.mPickerOptions.layoutRes = var1;
      this.mPickerOptions.customListener = var2;
      return this;
   }

   public TimePickerBuilder setLineSpacingMultiplier(float var1) {
      this.mPickerOptions.lineSpacingMultiplier = var1;
      return this;
   }

   public TimePickerBuilder setLunarCalendar(boolean var1) {
      this.mPickerOptions.isLunarCalendar = var1;
      return this;
   }

   public TimePickerBuilder setOutSideCancelable(boolean var1) {
      this.mPickerOptions.cancelable = var1;
      return this;
   }

   public TimePickerBuilder setOutSideColor(int var1) {
      this.mPickerOptions.outSideColor = var1;
      return this;
   }

   public TimePickerBuilder setRangDate(Calendar var1, Calendar var2) {
      this.mPickerOptions.startDate = var1;
      this.mPickerOptions.endDate = var2;
      return this;
   }

   public TimePickerBuilder setSubCalSize(int var1) {
      this.mPickerOptions.textSizeSubmitCancel = var1;
      return this;
   }

   public TimePickerBuilder setSubmitColor(int var1) {
      this.mPickerOptions.textColorConfirm = var1;
      return this;
   }

   public TimePickerBuilder setSubmitText(String var1) {
      this.mPickerOptions.textContentConfirm = var1;
      return this;
   }

   public TimePickerBuilder setTextColorCenter(int var1) {
      this.mPickerOptions.textColorCenter = var1;
      return this;
   }

   public TimePickerBuilder setTextColorOut(int var1) {
      this.mPickerOptions.textColorOut = var1;
      return this;
   }

   public TimePickerBuilder setTextXOffset(int var1, int var2, int var3, int var4, int var5, int var6) {
      this.mPickerOptions.x_offset_year = var1;
      this.mPickerOptions.x_offset_month = var2;
      this.mPickerOptions.x_offset_day = var3;
      this.mPickerOptions.x_offset_hours = var4;
      this.mPickerOptions.x_offset_minutes = var5;
      this.mPickerOptions.x_offset_seconds = var6;
      return this;
   }

   public TimePickerBuilder setTimeSelectChangeListener(OnTimeSelectChangeListener var1) {
      this.mPickerOptions.timeSelectChangeListener = var1;
      return this;
   }

   public TimePickerBuilder setTitleBgColor(int var1) {
      this.mPickerOptions.bgColorTitle = var1;
      return this;
   }

   public TimePickerBuilder setTitleColor(int var1) {
      this.mPickerOptions.textColorTitle = var1;
      return this;
   }

   public TimePickerBuilder setTitleSize(int var1) {
      this.mPickerOptions.textSizeTitle = var1;
      return this;
   }

   public TimePickerBuilder setTitleText(String var1) {
      this.mPickerOptions.textContentTitle = var1;
      return this;
   }

   public TimePickerBuilder setType(boolean[] var1) {
      this.mPickerOptions.type = var1;
      return this;
   }
}
