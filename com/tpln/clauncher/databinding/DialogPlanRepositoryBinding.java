package com.tpln.clauncher.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.viewpager2.widget.ViewPager2;
import com.google.android.material.tabs.TabLayout;

public abstract class DialogPlanRepositoryBinding extends ViewDataBinding {
   public final LayoutDialogTitleBinding lTitle;
   public final TabLayout tlPlan;
   public final View vLine;
   public final ViewPager2 vpPlan;

   protected DialogPlanRepositoryBinding(Object var1, View var2, int var3, LayoutDialogTitleBinding var4, TabLayout var5, View var6, ViewPager2 var7) {
      super(var1, var2, var3);
      this.lTitle = var4;
      this.tlPlan = var5;
      this.vLine = var6;
      this.vpPlan = var7;
   }

   public static DialogPlanRepositoryBinding bind(View var0) {
      return bind(var0, DataBindingUtil.getDefaultComponent());
   }

   @Deprecated
   public static DialogPlanRepositoryBinding bind(View var0, Object var1) {
      return (DialogPlanRepositoryBinding)bind(var1, var0, 2131492993);
   }

   public static DialogPlanRepositoryBinding inflate(LayoutInflater var0) {
      return inflate(var0, DataBindingUtil.getDefaultComponent());
   }

   public static DialogPlanRepositoryBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2) {
      return inflate(var0, var1, var2, DataBindingUtil.getDefaultComponent());
   }

   @Deprecated
   public static DialogPlanRepositoryBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2, Object var3) {
      return (DialogPlanRepositoryBinding)ViewDataBinding.inflateInternal(var0, 2131492993, var1, var2, var3);
   }

   @Deprecated
   public static DialogPlanRepositoryBinding inflate(LayoutInflater var0, Object var1) {
      return (DialogPlanRepositoryBinding)ViewDataBinding.inflateInternal(var0, 2131492993, (ViewGroup)null, false, var1);
   }
}
