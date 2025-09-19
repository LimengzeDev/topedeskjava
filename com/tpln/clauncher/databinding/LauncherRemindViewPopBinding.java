package com.tpln.clauncher.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;

public abstract class LauncherRemindViewPopBinding extends ViewDataBinding {
   public final ImageView ivTop;
   public final TextView tvTip;

   protected LauncherRemindViewPopBinding(Object var1, View var2, int var3, ImageView var4, TextView var5) {
      super(var1, var2, var3);
      this.ivTop = var4;
      this.tvTip = var5;
   }

   public static LauncherRemindViewPopBinding bind(View var0) {
      return bind(var0, DataBindingUtil.getDefaultComponent());
   }

   @Deprecated
   public static LauncherRemindViewPopBinding bind(View var0, Object var1) {
      return (LauncherRemindViewPopBinding)bind(var1, var0, 2131493078);
   }

   public static LauncherRemindViewPopBinding inflate(LayoutInflater var0) {
      return inflate(var0, DataBindingUtil.getDefaultComponent());
   }

   public static LauncherRemindViewPopBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2) {
      return inflate(var0, var1, var2, DataBindingUtil.getDefaultComponent());
   }

   @Deprecated
   public static LauncherRemindViewPopBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2, Object var3) {
      return (LauncherRemindViewPopBinding)ViewDataBinding.inflateInternal(var0, 2131493078, var1, var2, var3);
   }

   @Deprecated
   public static LauncherRemindViewPopBinding inflate(LayoutInflater var0, Object var1) {
      return (LauncherRemindViewPopBinding)ViewDataBinding.inflateInternal(var0, 2131493078, (ViewGroup)null, false, var1);
   }
}
