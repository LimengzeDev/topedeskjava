package com.tpln.clauncher.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.Group;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;

public abstract class LauncherItemTimeMonthBinding extends ViewDataBinding {
   public final Group groupWeek;
   public final RecyclerView rvDays;
   public final TextView tvFriday;
   public final TextView tvMonday;
   public final TextView tvSaturday;
   public final TextView tvSunday;
   public final TextView tvThursday;
   public final TextView tvTuesday;
   public final TextView tvWednesday;
   public final TextView tvYearMonth;
   public final View vSplit;

   protected LauncherItemTimeMonthBinding(Object var1, View var2, int var3, Group var4, RecyclerView var5, TextView var6, TextView var7, TextView var8, TextView var9, TextView var10, TextView var11, TextView var12, TextView var13, View var14) {
      super(var1, var2, var3);
      this.groupWeek = var4;
      this.rvDays = var5;
      this.tvFriday = var6;
      this.tvMonday = var7;
      this.tvSaturday = var8;
      this.tvSunday = var9;
      this.tvThursday = var10;
      this.tvTuesday = var11;
      this.tvWednesday = var12;
      this.tvYearMonth = var13;
      this.vSplit = var14;
   }

   public static LauncherItemTimeMonthBinding bind(View var0) {
      return bind(var0, DataBindingUtil.getDefaultComponent());
   }

   @Deprecated
   public static LauncherItemTimeMonthBinding bind(View var0, Object var1) {
      return (LauncherItemTimeMonthBinding)bind(var1, var0, 2131493076);
   }

   public static LauncherItemTimeMonthBinding inflate(LayoutInflater var0) {
      return inflate(var0, DataBindingUtil.getDefaultComponent());
   }

   public static LauncherItemTimeMonthBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2) {
      return inflate(var0, var1, var2, DataBindingUtil.getDefaultComponent());
   }

   @Deprecated
   public static LauncherItemTimeMonthBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2, Object var3) {
      return (LauncherItemTimeMonthBinding)ViewDataBinding.inflateInternal(var0, 2131493076, var1, var2, var3);
   }

   @Deprecated
   public static LauncherItemTimeMonthBinding inflate(LayoutInflater var0, Object var1) {
      return (LauncherItemTimeMonthBinding)ViewDataBinding.inflateInternal(var0, 2131493076, (ViewGroup)null, false, var1);
   }
}
