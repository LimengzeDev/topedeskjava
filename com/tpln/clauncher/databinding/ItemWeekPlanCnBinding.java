package com.tpln.clauncher.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.Space;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;

public abstract class ItemWeekPlanCnBinding extends ViewDataBinding {
   public final ConstraintLayout clPlan;
   public final ImageView ivState;
   public final RecyclerView rvResource;
   public final Space spaceRvResource;
   public final TextView tvPressUnitName;
   public final TextView tvResourceName;
   public final View viewStart;

   protected ItemWeekPlanCnBinding(Object var1, View var2, int var3, ConstraintLayout var4, ImageView var5, RecyclerView var6, Space var7, TextView var8, TextView var9, View var10) {
      super(var1, var2, var3);
      this.clPlan = var4;
      this.ivState = var5;
      this.rvResource = var6;
      this.spaceRvResource = var7;
      this.tvPressUnitName = var8;
      this.tvResourceName = var9;
      this.viewStart = var10;
   }

   public static ItemWeekPlanCnBinding bind(View var0) {
      return bind(var0, DataBindingUtil.getDefaultComponent());
   }

   @Deprecated
   public static ItemWeekPlanCnBinding bind(View var0, Object var1) {
      return (ItemWeekPlanCnBinding)bind(var1, var0, 2131493068);
   }

   public static ItemWeekPlanCnBinding inflate(LayoutInflater var0) {
      return inflate(var0, DataBindingUtil.getDefaultComponent());
   }

   public static ItemWeekPlanCnBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2) {
      return inflate(var0, var1, var2, DataBindingUtil.getDefaultComponent());
   }

   @Deprecated
   public static ItemWeekPlanCnBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2, Object var3) {
      return (ItemWeekPlanCnBinding)ViewDataBinding.inflateInternal(var0, 2131493068, var1, var2, var3);
   }

   @Deprecated
   public static ItemWeekPlanCnBinding inflate(LayoutInflater var0, Object var1) {
      return (ItemWeekPlanCnBinding)ViewDataBinding.inflateInternal(var0, 2131493068, (ViewGroup)null, false, var1);
   }
}
