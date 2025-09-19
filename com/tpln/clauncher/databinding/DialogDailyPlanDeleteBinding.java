package com.tpln.clauncher.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.databinding.Bindable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;

public abstract class DialogDailyPlanDeleteBinding extends ViewDataBinding {
   @Bindable
   protected Boolean mRepeat;
   public final TextView tvAllDay;
   public final TextView tvCancel;
   public final TextView tvOnlyToday;
   public final TextView tvSure;
   public final TextView tvTitle;
   public final View vLine;

   protected DialogDailyPlanDeleteBinding(Object var1, View var2, int var3, TextView var4, TextView var5, TextView var6, TextView var7, TextView var8, View var9) {
      super(var1, var2, var3);
      this.tvAllDay = var4;
      this.tvCancel = var5;
      this.tvOnlyToday = var6;
      this.tvSure = var7;
      this.tvTitle = var8;
      this.vLine = var9;
   }

   public static DialogDailyPlanDeleteBinding bind(View var0) {
      return bind(var0, DataBindingUtil.getDefaultComponent());
   }

   @Deprecated
   public static DialogDailyPlanDeleteBinding bind(View var0, Object var1) {
      return (DialogDailyPlanDeleteBinding)bind(var1, var0, 2131492965);
   }

   public static DialogDailyPlanDeleteBinding inflate(LayoutInflater var0) {
      return inflate(var0, DataBindingUtil.getDefaultComponent());
   }

   public static DialogDailyPlanDeleteBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2) {
      return inflate(var0, var1, var2, DataBindingUtil.getDefaultComponent());
   }

   @Deprecated
   public static DialogDailyPlanDeleteBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2, Object var3) {
      return (DialogDailyPlanDeleteBinding)ViewDataBinding.inflateInternal(var0, 2131492965, var1, var2, var3);
   }

   @Deprecated
   public static DialogDailyPlanDeleteBinding inflate(LayoutInflater var0, Object var1) {
      return (DialogDailyPlanDeleteBinding)ViewDataBinding.inflateInternal(var0, 2131492965, (ViewGroup)null, false, var1);
   }

   public Boolean getRepeat() {
      return this.mRepeat;
   }

   public abstract void setRepeat(Boolean var1);
}
