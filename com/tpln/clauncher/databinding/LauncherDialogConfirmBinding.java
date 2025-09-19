package com.tpln.clauncher.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;

public abstract class LauncherDialogConfirmBinding extends ViewDataBinding {
   public final ImageView ivBg;
   public final ImageView ivCancel;
   public final ImageView ivSure;
   public final TextView tvContent;
   public final TextView tvTip;
   public final TextView tvTitle;

   protected LauncherDialogConfirmBinding(Object var1, View var2, int var3, ImageView var4, ImageView var5, ImageView var6, TextView var7, TextView var8, TextView var9) {
      super(var1, var2, var3);
      this.ivBg = var4;
      this.ivCancel = var5;
      this.ivSure = var6;
      this.tvContent = var7;
      this.tvTip = var8;
      this.tvTitle = var9;
   }

   public static LauncherDialogConfirmBinding bind(View var0) {
      return bind(var0, DataBindingUtil.getDefaultComponent());
   }

   @Deprecated
   public static LauncherDialogConfirmBinding bind(View var0, Object var1) {
      return (LauncherDialogConfirmBinding)bind(var1, var0, 2131493072);
   }

   public static LauncherDialogConfirmBinding inflate(LayoutInflater var0) {
      return inflate(var0, DataBindingUtil.getDefaultComponent());
   }

   public static LauncherDialogConfirmBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2) {
      return inflate(var0, var1, var2, DataBindingUtil.getDefaultComponent());
   }

   @Deprecated
   public static LauncherDialogConfirmBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2, Object var3) {
      return (LauncherDialogConfirmBinding)ViewDataBinding.inflateInternal(var0, 2131493072, var1, var2, var3);
   }

   @Deprecated
   public static LauncherDialogConfirmBinding inflate(LayoutInflater var0, Object var1) {
      return (LauncherDialogConfirmBinding)ViewDataBinding.inflateInternal(var0, 2131493072, (ViewGroup)null, false, var1);
   }
}
