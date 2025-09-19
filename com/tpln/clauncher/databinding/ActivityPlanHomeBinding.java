package com.tpln.clauncher.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.viewpager2.widget.ViewPager2;

public abstract class ActivityPlanHomeBinding extends ViewDataBinding {
   public final ImageView ivTabStart;
   public final ViewPager2 pager;
   public final RadioButton rbDay;
   public final RadioButton rbWeek;
   public final RadioGroup rgPlan;

   protected ActivityPlanHomeBinding(Object var1, View var2, int var3, ImageView var4, ViewPager2 var5, RadioButton var6, RadioButton var7, RadioGroup var8) {
      super(var1, var2, var3);
      this.ivTabStart = var4;
      this.pager = var5;
      this.rbDay = var6;
      this.rbWeek = var7;
      this.rgPlan = var8;
   }

   public static ActivityPlanHomeBinding bind(View var0) {
      return bind(var0, DataBindingUtil.getDefaultComponent());
   }

   @Deprecated
   public static ActivityPlanHomeBinding bind(View var0, Object var1) {
      return (ActivityPlanHomeBinding)bind(var1, var0, 2131492918);
   }

   public static ActivityPlanHomeBinding inflate(LayoutInflater var0) {
      return inflate(var0, DataBindingUtil.getDefaultComponent());
   }

   public static ActivityPlanHomeBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2) {
      return inflate(var0, var1, var2, DataBindingUtil.getDefaultComponent());
   }

   @Deprecated
   public static ActivityPlanHomeBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2, Object var3) {
      return (ActivityPlanHomeBinding)ViewDataBinding.inflateInternal(var0, 2131492918, var1, var2, var3);
   }

   @Deprecated
   public static ActivityPlanHomeBinding inflate(LayoutInflater var0, Object var1) {
      return (ActivityPlanHomeBinding)ViewDataBinding.inflateInternal(var0, 2131492918, (ViewGroup)null, false, var1);
   }
}
