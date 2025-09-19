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

public abstract class ItemWeekPlanEditBinding extends ViewDataBinding {
   public final ConstraintLayout clDelete;
   public final ConstraintLayout clPlan;
   public final ImageView ivDelete;
   public final ImageView ivEdit;
   public final RecyclerView rvResource;
   public final Space spaceRvResource;
   public final TextView tvDeleteLabel;
   public final TextView tvEditLabel;
   public final TextView tvPressUnitName;
   public final TextView tvResourceName;
   public final View viewDeleteClick;
   public final View viewEditClick;
   public final View viewStart;

   protected ItemWeekPlanEditBinding(Object var1, View var2, int var3, ConstraintLayout var4, ConstraintLayout var5, ImageView var6, ImageView var7, RecyclerView var8, Space var9, TextView var10, TextView var11, TextView var12, TextView var13, View var14, View var15, View var16) {
      super(var1, var2, var3);
      this.clDelete = var4;
      this.clPlan = var5;
      this.ivDelete = var6;
      this.ivEdit = var7;
      this.rvResource = var8;
      this.spaceRvResource = var9;
      this.tvDeleteLabel = var10;
      this.tvEditLabel = var11;
      this.tvPressUnitName = var12;
      this.tvResourceName = var13;
      this.viewDeleteClick = var14;
      this.viewEditClick = var15;
      this.viewStart = var16;
   }

   public static ItemWeekPlanEditBinding bind(View var0) {
      return bind(var0, DataBindingUtil.getDefaultComponent());
   }

   @Deprecated
   public static ItemWeekPlanEditBinding bind(View var0, Object var1) {
      return (ItemWeekPlanEditBinding)bind(var1, var0, 2131493069);
   }

   public static ItemWeekPlanEditBinding inflate(LayoutInflater var0) {
      return inflate(var0, DataBindingUtil.getDefaultComponent());
   }

   public static ItemWeekPlanEditBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2) {
      return inflate(var0, var1, var2, DataBindingUtil.getDefaultComponent());
   }

   @Deprecated
   public static ItemWeekPlanEditBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2, Object var3) {
      return (ItemWeekPlanEditBinding)ViewDataBinding.inflateInternal(var0, 2131493069, var1, var2, var3);
   }

   @Deprecated
   public static ItemWeekPlanEditBinding inflate(LayoutInflater var0, Object var1) {
      return (ItemWeekPlanEditBinding)ViewDataBinding.inflateInternal(var0, 2131493069, (ViewGroup)null, false, var1);
   }
}
