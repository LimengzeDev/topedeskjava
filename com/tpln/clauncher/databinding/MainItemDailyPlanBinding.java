package com.tpln.clauncher.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;

public abstract class MainItemDailyPlanBinding extends ViewDataBinding {
   public final View divider;
   public final ImageView imgClockIn;
   public final ImageView imgPoint;
   public final TextView tvTime;
   public final TextView tvTips;
   public final TextView tvTips2;

   protected MainItemDailyPlanBinding(Object var1, View var2, int var3, View var4, ImageView var5, ImageView var6, TextView var7, TextView var8, TextView var9) {
      super(var1, var2, var3);
      this.divider = var4;
      this.imgClockIn = var5;
      this.imgPoint = var6;
      this.tvTime = var7;
      this.tvTips = var8;
      this.tvTips2 = var9;
   }

   public static MainItemDailyPlanBinding bind(View var0) {
      return bind(var0, DataBindingUtil.getDefaultComponent());
   }

   @Deprecated
   public static MainItemDailyPlanBinding bind(View var0, Object var1) {
      return (MainItemDailyPlanBinding)bind(var1, var0, 2131493091);
   }

   public static MainItemDailyPlanBinding inflate(LayoutInflater var0) {
      return inflate(var0, DataBindingUtil.getDefaultComponent());
   }

   public static MainItemDailyPlanBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2) {
      return inflate(var0, var1, var2, DataBindingUtil.getDefaultComponent());
   }

   @Deprecated
   public static MainItemDailyPlanBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2, Object var3) {
      return (MainItemDailyPlanBinding)ViewDataBinding.inflateInternal(var0, 2131493091, var1, var2, var3);
   }

   @Deprecated
   public static MainItemDailyPlanBinding inflate(LayoutInflater var0, Object var1) {
      return (MainItemDailyPlanBinding)ViewDataBinding.inflateInternal(var0, 2131493091, (ViewGroup)null, false, var1);
   }
}
