package com.tpln.clauncher.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;

public abstract class ItemAccountListInfoBinding extends ViewDataBinding {
   public final LinearLayout llModuleContainer;
   public final TextView tvAccountName;
   public final TextView tvAccountState;
   public final TextView tvAccountTime;
   public final TextView tvTip;

   protected ItemAccountListInfoBinding(Object var1, View var2, int var3, LinearLayout var4, TextView var5, TextView var6, TextView var7, TextView var8) {
      super(var1, var2, var3);
      this.llModuleContainer = var4;
      this.tvAccountName = var5;
      this.tvAccountState = var6;
      this.tvAccountTime = var7;
      this.tvTip = var8;
   }

   public static ItemAccountListInfoBinding bind(View var0) {
      return bind(var0, DataBindingUtil.getDefaultComponent());
   }

   @Deprecated
   public static ItemAccountListInfoBinding bind(View var0, Object var1) {
      return (ItemAccountListInfoBinding)bind(var1, var0, 2131493039);
   }

   public static ItemAccountListInfoBinding inflate(LayoutInflater var0) {
      return inflate(var0, DataBindingUtil.getDefaultComponent());
   }

   public static ItemAccountListInfoBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2) {
      return inflate(var0, var1, var2, DataBindingUtil.getDefaultComponent());
   }

   @Deprecated
   public static ItemAccountListInfoBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2, Object var3) {
      return (ItemAccountListInfoBinding)ViewDataBinding.inflateInternal(var0, 2131493039, var1, var2, var3);
   }

   @Deprecated
   public static ItemAccountListInfoBinding inflate(LayoutInflater var0, Object var1) {
      return (ItemAccountListInfoBinding)ViewDataBinding.inflateInternal(var0, 2131493039, (ViewGroup)null, false, var1);
   }
}
