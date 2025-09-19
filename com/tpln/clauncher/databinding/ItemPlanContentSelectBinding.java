package com.tpln.clauncher.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;

public abstract class ItemPlanContentSelectBinding extends ViewDataBinding {
   public final ImageView ivSelect;
   public final RecyclerView rvResource;
   public final TextView tvTitle;

   protected ItemPlanContentSelectBinding(Object var1, View var2, int var3, ImageView var4, RecyclerView var5, TextView var6) {
      super(var1, var2, var3);
      this.ivSelect = var4;
      this.rvResource = var5;
      this.tvTitle = var6;
   }

   public static ItemPlanContentSelectBinding bind(View var0) {
      return bind(var0, DataBindingUtil.getDefaultComponent());
   }

   @Deprecated
   public static ItemPlanContentSelectBinding bind(View var0, Object var1) {
      return (ItemPlanContentSelectBinding)bind(var1, var0, 2131493060);
   }

   public static ItemPlanContentSelectBinding inflate(LayoutInflater var0) {
      return inflate(var0, DataBindingUtil.getDefaultComponent());
   }

   public static ItemPlanContentSelectBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2) {
      return inflate(var0, var1, var2, DataBindingUtil.getDefaultComponent());
   }

   @Deprecated
   public static ItemPlanContentSelectBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2, Object var3) {
      return (ItemPlanContentSelectBinding)ViewDataBinding.inflateInternal(var0, 2131493060, var1, var2, var3);
   }

   @Deprecated
   public static ItemPlanContentSelectBinding inflate(LayoutInflater var0, Object var1) {
      return (ItemPlanContentSelectBinding)ViewDataBinding.inflateInternal(var0, 2131493060, (ViewGroup)null, false, var1);
   }
}
