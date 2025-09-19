package com.tpln.clauncher.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.databinding.Bindable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.viewpager2.widget.ViewPager2;
import com.tpln.clauncher.viewmodel.DailyPlanViewModel;

public abstract class ActivityDailyPlanHomeBinding extends ViewDataBinding {
   public final ImageView imgAdd;
   @Bindable
   protected DailyPlanViewModel mViewModel;
   public final ViewPager2 pager;
   public final View tab;
   public final TextView tvPlanList;
   public final TextView tvTimeCalendar;
   public final TextView tvTitle;

   protected ActivityDailyPlanHomeBinding(Object var1, View var2, int var3, ImageView var4, ViewPager2 var5, View var6, TextView var7, TextView var8, TextView var9) {
      super(var1, var2, var3);
      this.imgAdd = var4;
      this.pager = var5;
      this.tab = var6;
      this.tvPlanList = var7;
      this.tvTimeCalendar = var8;
      this.tvTitle = var9;
   }

   public static ActivityDailyPlanHomeBinding bind(View var0) {
      return bind(var0, DataBindingUtil.getDefaultComponent());
   }

   @Deprecated
   public static ActivityDailyPlanHomeBinding bind(View var0, Object var1) {
      return (ActivityDailyPlanHomeBinding)bind(var1, var0, 2131492907);
   }

   public static ActivityDailyPlanHomeBinding inflate(LayoutInflater var0) {
      return inflate(var0, DataBindingUtil.getDefaultComponent());
   }

   public static ActivityDailyPlanHomeBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2) {
      return inflate(var0, var1, var2, DataBindingUtil.getDefaultComponent());
   }

   @Deprecated
   public static ActivityDailyPlanHomeBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2, Object var3) {
      return (ActivityDailyPlanHomeBinding)ViewDataBinding.inflateInternal(var0, 2131492907, var1, var2, var3);
   }

   @Deprecated
   public static ActivityDailyPlanHomeBinding inflate(LayoutInflater var0, Object var1) {
      return (ActivityDailyPlanHomeBinding)ViewDataBinding.inflateInternal(var0, 2131492907, (ViewGroup)null, false, var1);
   }

   public DailyPlanViewModel getViewModel() {
      return this.mViewModel;
   }

   public abstract void setViewModel(DailyPlanViewModel var1);
}
