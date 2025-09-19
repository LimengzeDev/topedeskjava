package com.tpln.clauncher.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;

public abstract class FragmentPlanWarehouseBinding extends ViewDataBinding {
   public final LinearLayout llPlanCategory;
   public final RecyclerView rvPlan;

   protected FragmentPlanWarehouseBinding(Object var1, View var2, int var3, LinearLayout var4, RecyclerView var5) {
      super(var1, var2, var3);
      this.llPlanCategory = var4;
      this.rvPlan = var5;
   }

   public static FragmentPlanWarehouseBinding bind(View var0) {
      return bind(var0, DataBindingUtil.getDefaultComponent());
   }

   @Deprecated
   public static FragmentPlanWarehouseBinding bind(View var0, Object var1) {
      return (FragmentPlanWarehouseBinding)bind(var1, var0, 2131493029);
   }

   public static FragmentPlanWarehouseBinding inflate(LayoutInflater var0) {
      return inflate(var0, DataBindingUtil.getDefaultComponent());
   }

   public static FragmentPlanWarehouseBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2) {
      return inflate(var0, var1, var2, DataBindingUtil.getDefaultComponent());
   }

   @Deprecated
   public static FragmentPlanWarehouseBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2, Object var3) {
      return (FragmentPlanWarehouseBinding)ViewDataBinding.inflateInternal(var0, 2131493029, var1, var2, var3);
   }

   @Deprecated
   public static FragmentPlanWarehouseBinding inflate(LayoutInflater var0, Object var1) {
      return (FragmentPlanWarehouseBinding)ViewDataBinding.inflateInternal(var0, 2131493029, (ViewGroup)null, false, var1);
   }
}
