package com.tpln.clauncher.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;

public abstract class ItemAccountModuleInfoBinding extends ViewDataBinding {
   public final TextView tvModuleValidTime;

   protected ItemAccountModuleInfoBinding(Object var1, View var2, int var3, TextView var4) {
      super(var1, var2, var3);
      this.tvModuleValidTime = var4;
   }

   public static ItemAccountModuleInfoBinding bind(View var0) {
      return bind(var0, DataBindingUtil.getDefaultComponent());
   }

   @Deprecated
   public static ItemAccountModuleInfoBinding bind(View var0, Object var1) {
      return (ItemAccountModuleInfoBinding)bind(var1, var0, 2131493040);
   }

   public static ItemAccountModuleInfoBinding inflate(LayoutInflater var0) {
      return inflate(var0, DataBindingUtil.getDefaultComponent());
   }

   public static ItemAccountModuleInfoBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2) {
      return inflate(var0, var1, var2, DataBindingUtil.getDefaultComponent());
   }

   @Deprecated
   public static ItemAccountModuleInfoBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2, Object var3) {
      return (ItemAccountModuleInfoBinding)ViewDataBinding.inflateInternal(var0, 2131493040, var1, var2, var3);
   }

   @Deprecated
   public static ItemAccountModuleInfoBinding inflate(LayoutInflater var0, Object var1) {
      return (ItemAccountModuleInfoBinding)ViewDataBinding.inflateInternal(var0, 2131493040, (ViewGroup)null, false, var1);
   }
}
