package com.tpln.clauncher.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;

public abstract class DialogDeprecatedBinding extends ViewDataBinding {
   public final ImageView ivCancel;
   public final ImageView ivSure;
   public final TextView tvAlertDesc;
   public final TextView tvAlertTitle;

   protected DialogDeprecatedBinding(Object var1, View var2, int var3, ImageView var4, ImageView var5, TextView var6, TextView var7) {
      super(var1, var2, var3);
      this.ivCancel = var4;
      this.ivSure = var5;
      this.tvAlertDesc = var6;
      this.tvAlertTitle = var7;
   }

   public static DialogDeprecatedBinding bind(View var0) {
      return bind(var0, DataBindingUtil.getDefaultComponent());
   }

   @Deprecated
   public static DialogDeprecatedBinding bind(View var0, Object var1) {
      return (DialogDeprecatedBinding)bind(var1, var0, 2131492966);
   }

   public static DialogDeprecatedBinding inflate(LayoutInflater var0) {
      return inflate(var0, DataBindingUtil.getDefaultComponent());
   }

   public static DialogDeprecatedBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2) {
      return inflate(var0, var1, var2, DataBindingUtil.getDefaultComponent());
   }

   @Deprecated
   public static DialogDeprecatedBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2, Object var3) {
      return (DialogDeprecatedBinding)ViewDataBinding.inflateInternal(var0, 2131492966, var1, var2, var3);
   }

   @Deprecated
   public static DialogDeprecatedBinding inflate(LayoutInflater var0, Object var1) {
      return (DialogDeprecatedBinding)ViewDataBinding.inflateInternal(var0, 2131492966, (ViewGroup)null, false, var1);
   }
}
