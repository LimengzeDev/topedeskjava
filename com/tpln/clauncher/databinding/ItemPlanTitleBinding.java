package com.tpln.clauncher.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;

public abstract class ItemPlanTitleBinding extends ViewDataBinding {
   public final ConstraintLayout clPlan;
   public final TextView tvPlanName;

   protected ItemPlanTitleBinding(Object var1, View var2, int var3, ConstraintLayout var4, TextView var5) {
      super(var1, var2, var3);
      this.clPlan = var4;
      this.tvPlanName = var5;
   }

   public static ItemPlanTitleBinding bind(View var0) {
      return bind(var0, DataBindingUtil.getDefaultComponent());
   }

   @Deprecated
   public static ItemPlanTitleBinding bind(View var0, Object var1) {
      return (ItemPlanTitleBinding)bind(var1, var0, 2131493062);
   }

   public static ItemPlanTitleBinding inflate(LayoutInflater var0) {
      return inflate(var0, DataBindingUtil.getDefaultComponent());
   }

   public static ItemPlanTitleBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2) {
      return inflate(var0, var1, var2, DataBindingUtil.getDefaultComponent());
   }

   @Deprecated
   public static ItemPlanTitleBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2, Object var3) {
      return (ItemPlanTitleBinding)ViewDataBinding.inflateInternal(var0, 2131493062, var1, var2, var3);
   }

   @Deprecated
   public static ItemPlanTitleBinding inflate(LayoutInflater var0, Object var1) {
      return (ItemPlanTitleBinding)ViewDataBinding.inflateInternal(var0, 2131493062, (ViewGroup)null, false, var1);
   }
}
