package com.tpln.clauncher.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.tpln.view.widget.ShadowLayout;

public abstract class ItemProductListBinding extends ViewDataBinding {
   public final ConstraintLayout clPlan;
   public final ShadowLayout slHeader;
   public final TextView tvTips;
   public final TextView tvTitle;

   protected ItemProductListBinding(Object var1, View var2, int var3, ConstraintLayout var4, ShadowLayout var5, TextView var6, TextView var7) {
      super(var1, var2, var3);
      this.clPlan = var4;
      this.slHeader = var5;
      this.tvTips = var6;
      this.tvTitle = var7;
   }

   public static ItemProductListBinding bind(View var0) {
      return bind(var0, DataBindingUtil.getDefaultComponent());
   }

   @Deprecated
   public static ItemProductListBinding bind(View var0, Object var1) {
      return (ItemProductListBinding)bind(var1, var0, 2131493066);
   }

   public static ItemProductListBinding inflate(LayoutInflater var0) {
      return inflate(var0, DataBindingUtil.getDefaultComponent());
   }

   public static ItemProductListBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2) {
      return inflate(var0, var1, var2, DataBindingUtil.getDefaultComponent());
   }

   @Deprecated
   public static ItemProductListBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2, Object var3) {
      return (ItemProductListBinding)ViewDataBinding.inflateInternal(var0, 2131493066, var1, var2, var3);
   }

   @Deprecated
   public static ItemProductListBinding inflate(LayoutInflater var0, Object var1) {
      return (ItemProductListBinding)ViewDataBinding.inflateInternal(var0, 2131493066, (ViewGroup)null, false, var1);
   }
}
