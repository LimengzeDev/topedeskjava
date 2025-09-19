package com.tpln.clauncher.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;

public abstract class ItemPlanWeekSourceCnBinding extends ViewDataBinding {
   public final ConstraintLayout clContent;
   public final ImageView ivState;
   public final TextView tvTitle;

   protected ItemPlanWeekSourceCnBinding(Object var1, View var2, int var3, ConstraintLayout var4, ImageView var5, TextView var6) {
      super(var1, var2, var3);
      this.clContent = var4;
      this.ivState = var5;
      this.tvTitle = var6;
   }

   public static ItemPlanWeekSourceCnBinding bind(View var0) {
      return bind(var0, DataBindingUtil.getDefaultComponent());
   }

   @Deprecated
   public static ItemPlanWeekSourceCnBinding bind(View var0, Object var1) {
      return (ItemPlanWeekSourceCnBinding)bind(var1, var0, 2131493063);
   }

   public static ItemPlanWeekSourceCnBinding inflate(LayoutInflater var0) {
      return inflate(var0, DataBindingUtil.getDefaultComponent());
   }

   public static ItemPlanWeekSourceCnBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2) {
      return inflate(var0, var1, var2, DataBindingUtil.getDefaultComponent());
   }

   @Deprecated
   public static ItemPlanWeekSourceCnBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2, Object var3) {
      return (ItemPlanWeekSourceCnBinding)ViewDataBinding.inflateInternal(var0, 2131493063, var1, var2, var3);
   }

   @Deprecated
   public static ItemPlanWeekSourceCnBinding inflate(LayoutInflater var0, Object var1) {
      return (ItemPlanWeekSourceCnBinding)ViewDataBinding.inflateInternal(var0, 2131493063, (ViewGroup)null, false, var1);
   }
}
