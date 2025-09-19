package com.tpln.clauncher.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;

public abstract class DialogRepeatPlanEditBinding extends ViewDataBinding {
   public final TextView tvEveryDay;
   public final TextView tvTitle;
   public final TextView tvToday;
   public final View vLine;

   protected DialogRepeatPlanEditBinding(Object var1, View var2, int var3, TextView var4, TextView var5, TextView var6, View var7) {
      super(var1, var2, var3);
      this.tvEveryDay = var4;
      this.tvTitle = var5;
      this.tvToday = var6;
      this.vLine = var7;
   }

   public static DialogRepeatPlanEditBinding bind(View var0) {
      return bind(var0, DataBindingUtil.getDefaultComponent());
   }

   @Deprecated
   public static DialogRepeatPlanEditBinding bind(View var0, Object var1) {
      return (DialogRepeatPlanEditBinding)bind(var1, var0, 2131492997);
   }

   public static DialogRepeatPlanEditBinding inflate(LayoutInflater var0) {
      return inflate(var0, DataBindingUtil.getDefaultComponent());
   }

   public static DialogRepeatPlanEditBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2) {
      return inflate(var0, var1, var2, DataBindingUtil.getDefaultComponent());
   }

   @Deprecated
   public static DialogRepeatPlanEditBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2, Object var3) {
      return (DialogRepeatPlanEditBinding)ViewDataBinding.inflateInternal(var0, 2131492997, var1, var2, var3);
   }

   @Deprecated
   public static DialogRepeatPlanEditBinding inflate(LayoutInflater var0, Object var1) {
      return (DialogRepeatPlanEditBinding)ViewDataBinding.inflateInternal(var0, 2131492997, (ViewGroup)null, false, var1);
   }
}
