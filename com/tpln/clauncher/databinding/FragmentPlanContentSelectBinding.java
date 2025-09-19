package com.tpln.clauncher.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.tabs.TabLayout;

public abstract class FragmentPlanContentSelectBinding extends ViewDataBinding {
   public final ImageView ivClose;
   public final ImageView ivNoData;
   public final ImageView ivSure;
   public final RecyclerView rvContent;
   public final TabLayout tabGrade;
   public final TabLayout tabUnit;
   public final TextView tvTitle;

   protected FragmentPlanContentSelectBinding(Object var1, View var2, int var3, ImageView var4, ImageView var5, ImageView var6, RecyclerView var7, TabLayout var8, TabLayout var9, TextView var10) {
      super(var1, var2, var3);
      this.ivClose = var4;
      this.ivNoData = var5;
      this.ivSure = var6;
      this.rvContent = var7;
      this.tabGrade = var8;
      this.tabUnit = var9;
      this.tvTitle = var10;
   }

   public static FragmentPlanContentSelectBinding bind(View var0) {
      return bind(var0, DataBindingUtil.getDefaultComponent());
   }

   @Deprecated
   public static FragmentPlanContentSelectBinding bind(View var0, Object var1) {
      return (FragmentPlanContentSelectBinding)bind(var1, var0, 2131493028);
   }

   public static FragmentPlanContentSelectBinding inflate(LayoutInflater var0) {
      return inflate(var0, DataBindingUtil.getDefaultComponent());
   }

   public static FragmentPlanContentSelectBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2) {
      return inflate(var0, var1, var2, DataBindingUtil.getDefaultComponent());
   }

   @Deprecated
   public static FragmentPlanContentSelectBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2, Object var3) {
      return (FragmentPlanContentSelectBinding)ViewDataBinding.inflateInternal(var0, 2131493028, var1, var2, var3);
   }

   @Deprecated
   public static FragmentPlanContentSelectBinding inflate(LayoutInflater var0, Object var1) {
      return (FragmentPlanContentSelectBinding)ViewDataBinding.inflateInternal(var0, 2131493028, (ViewGroup)null, false, var1);
   }
}
