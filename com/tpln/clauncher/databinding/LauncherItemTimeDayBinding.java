package com.tpln.clauncher.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;

public abstract class LauncherItemTimeDayBinding extends ViewDataBinding {
   public final ConstraintLayout clDay;
   public final TextView tvDay;
   public final TextView tvType;
   public final View vBgPlanEnd;
   public final View vBgPlanMid;
   public final View vBgPlanStart;
   public final View vBgSelected;
   public final View vBgSelectedEnd;
   public final View vBgSelectedMid;
   public final View vBgSelectedStart;

   protected LauncherItemTimeDayBinding(Object var1, View var2, int var3, ConstraintLayout var4, TextView var5, TextView var6, View var7, View var8, View var9, View var10, View var11, View var12, View var13) {
      super(var1, var2, var3);
      this.clDay = var4;
      this.tvDay = var5;
      this.tvType = var6;
      this.vBgPlanEnd = var7;
      this.vBgPlanMid = var8;
      this.vBgPlanStart = var9;
      this.vBgSelected = var10;
      this.vBgSelectedEnd = var11;
      this.vBgSelectedMid = var12;
      this.vBgSelectedStart = var13;
   }

   public static LauncherItemTimeDayBinding bind(View var0) {
      return bind(var0, DataBindingUtil.getDefaultComponent());
   }

   @Deprecated
   public static LauncherItemTimeDayBinding bind(View var0, Object var1) {
      return (LauncherItemTimeDayBinding)bind(var1, var0, 2131493075);
   }

   public static LauncherItemTimeDayBinding inflate(LayoutInflater var0) {
      return inflate(var0, DataBindingUtil.getDefaultComponent());
   }

   public static LauncherItemTimeDayBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2) {
      return inflate(var0, var1, var2, DataBindingUtil.getDefaultComponent());
   }

   @Deprecated
   public static LauncherItemTimeDayBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2, Object var3) {
      return (LauncherItemTimeDayBinding)ViewDataBinding.inflateInternal(var0, 2131493075, var1, var2, var3);
   }

   @Deprecated
   public static LauncherItemTimeDayBinding inflate(LayoutInflater var0, Object var1) {
      return (LauncherItemTimeDayBinding)ViewDataBinding.inflateInternal(var0, 2131493075, (ViewGroup)null, false, var1);
   }
}
