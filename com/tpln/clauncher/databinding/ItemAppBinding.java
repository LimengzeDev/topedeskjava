package com.tpln.clauncher.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;

public abstract class ItemAppBinding extends ViewDataBinding {
   public final ImageView ivApp;
   public final TextView tvAppName;
   public final TextView tvAppSize;
   public final TextView tvClear;

   protected ItemAppBinding(Object var1, View var2, int var3, ImageView var4, TextView var5, TextView var6, TextView var7) {
      super(var1, var2, var3);
      this.ivApp = var4;
      this.tvAppName = var5;
      this.tvAppSize = var6;
      this.tvClear = var7;
   }

   public static ItemAppBinding bind(View var0) {
      return bind(var0, DataBindingUtil.getDefaultComponent());
   }

   @Deprecated
   public static ItemAppBinding bind(View var0, Object var1) {
      return (ItemAppBinding)bind(var1, var0, 2131493042);
   }

   public static ItemAppBinding inflate(LayoutInflater var0) {
      return inflate(var0, DataBindingUtil.getDefaultComponent());
   }

   public static ItemAppBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2) {
      return inflate(var0, var1, var2, DataBindingUtil.getDefaultComponent());
   }

   @Deprecated
   public static ItemAppBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2, Object var3) {
      return (ItemAppBinding)ViewDataBinding.inflateInternal(var0, 2131493042, var1, var2, var3);
   }

   @Deprecated
   public static ItemAppBinding inflate(LayoutInflater var0, Object var1) {
      return (ItemAppBinding)ViewDataBinding.inflateInternal(var0, 2131493042, (ViewGroup)null, false, var1);
   }
}
