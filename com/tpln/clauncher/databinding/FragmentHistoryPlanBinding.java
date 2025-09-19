package com.tpln.clauncher.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.Group;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;

public abstract class FragmentHistoryPlanBinding extends ViewDataBinding {
   public final Group gGroup;
   public final ImageView ivDustbin;
   public final RecyclerView rvHistoryPlan;
   public final TextView tvDelete;
   public final TextView tvEmpty;
   public final View vBg;

   protected FragmentHistoryPlanBinding(Object var1, View var2, int var3, Group var4, ImageView var5, RecyclerView var6, TextView var7, TextView var8, View var9) {
      super(var1, var2, var3);
      this.gGroup = var4;
      this.ivDustbin = var5;
      this.rvHistoryPlan = var6;
      this.tvDelete = var7;
      this.tvEmpty = var8;
      this.vBg = var9;
   }

   public static FragmentHistoryPlanBinding bind(View var0) {
      return bind(var0, DataBindingUtil.getDefaultComponent());
   }

   @Deprecated
   public static FragmentHistoryPlanBinding bind(View var0, Object var1) {
      return (FragmentHistoryPlanBinding)bind(var1, var0, 2131493027);
   }

   public static FragmentHistoryPlanBinding inflate(LayoutInflater var0) {
      return inflate(var0, DataBindingUtil.getDefaultComponent());
   }

   public static FragmentHistoryPlanBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2) {
      return inflate(var0, var1, var2, DataBindingUtil.getDefaultComponent());
   }

   @Deprecated
   public static FragmentHistoryPlanBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2, Object var3) {
      return (FragmentHistoryPlanBinding)ViewDataBinding.inflateInternal(var0, 2131493027, var1, var2, var3);
   }

   @Deprecated
   public static FragmentHistoryPlanBinding inflate(LayoutInflater var0, Object var1) {
      return (FragmentHistoryPlanBinding)ViewDataBinding.inflateInternal(var0, 2131493027, (ViewGroup)null, false, var1);
   }
}
