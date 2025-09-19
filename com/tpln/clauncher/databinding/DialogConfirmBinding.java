package com.tpln.clauncher.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;

public abstract class DialogConfirmBinding extends ViewDataBinding {
   public final ImageView ivBg;
   public final ImageView ivCancel;
   public final ImageView ivSure;
   public final TextView tvContent;
   public final TextView tvTitle;

   protected DialogConfirmBinding(Object var1, View var2, int var3, ImageView var4, ImageView var5, ImageView var6, TextView var7, TextView var8) {
      super(var1, var2, var3);
      this.ivBg = var4;
      this.ivCancel = var5;
      this.ivSure = var6;
      this.tvContent = var7;
      this.tvTitle = var8;
   }

   public static DialogConfirmBinding bind(View var0) {
      return bind(var0, DataBindingUtil.getDefaultComponent());
   }

   @Deprecated
   public static DialogConfirmBinding bind(View var0, Object var1) {
      return (DialogConfirmBinding)bind(var1, var0, 2131492964);
   }

   public static DialogConfirmBinding inflate(LayoutInflater var0) {
      return inflate(var0, DataBindingUtil.getDefaultComponent());
   }

   public static DialogConfirmBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2) {
      return inflate(var0, var1, var2, DataBindingUtil.getDefaultComponent());
   }

   @Deprecated
   public static DialogConfirmBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2, Object var3) {
      return (DialogConfirmBinding)ViewDataBinding.inflateInternal(var0, 2131492964, var1, var2, var3);
   }

   @Deprecated
   public static DialogConfirmBinding inflate(LayoutInflater var0, Object var1) {
      return (DialogConfirmBinding)ViewDataBinding.inflateInternal(var0, 2131492964, (ViewGroup)null, false, var1);
   }
}
