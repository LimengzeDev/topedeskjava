package com.tpln.clauncher.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;

public abstract class DialogItemClockinResultBinding extends ViewDataBinding {
   public final ImageView imgIcon;
   public final ImageView imgIconBg;
   public final TextView tvPlanName;
   public final TextView tvPlanTime;

   protected DialogItemClockinResultBinding(Object var1, View var2, int var3, ImageView var4, ImageView var5, TextView var6, TextView var7) {
      super(var1, var2, var3);
      this.imgIcon = var4;
      this.imgIconBg = var5;
      this.tvPlanName = var6;
      this.tvPlanTime = var7;
   }

   public static DialogItemClockinResultBinding bind(View var0) {
      return bind(var0, DataBindingUtil.getDefaultComponent());
   }

   @Deprecated
   public static DialogItemClockinResultBinding bind(View var0, Object var1) {
      return (DialogItemClockinResultBinding)bind(var1, var0, 2131492983);
   }

   public static DialogItemClockinResultBinding inflate(LayoutInflater var0) {
      return inflate(var0, DataBindingUtil.getDefaultComponent());
   }

   public static DialogItemClockinResultBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2) {
      return inflate(var0, var1, var2, DataBindingUtil.getDefaultComponent());
   }

   @Deprecated
   public static DialogItemClockinResultBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2, Object var3) {
      return (DialogItemClockinResultBinding)ViewDataBinding.inflateInternal(var0, 2131492983, var1, var2, var3);
   }

   @Deprecated
   public static DialogItemClockinResultBinding inflate(LayoutInflater var0, Object var1) {
      return (DialogItemClockinResultBinding)ViewDataBinding.inflateInternal(var0, 2131492983, (ViewGroup)null, false, var1);
   }
}
