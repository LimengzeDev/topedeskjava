package com.tpln.clauncher.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;

public abstract class DialogPswEditBinding extends ViewDataBinding {
   public final EditText editPsw;
   public final ImageView ivBg;
   public final ImageView ivCancel;
   public final ImageView ivSure;
   public final TextView tvTitle;

   protected DialogPswEditBinding(Object var1, View var2, int var3, EditText var4, ImageView var5, ImageView var6, ImageView var7, TextView var8) {
      super(var1, var2, var3);
      this.editPsw = var4;
      this.ivBg = var5;
      this.ivCancel = var6;
      this.ivSure = var7;
      this.tvTitle = var8;
   }

   public static DialogPswEditBinding bind(View var0) {
      return bind(var0, DataBindingUtil.getDefaultComponent());
   }

   @Deprecated
   public static DialogPswEditBinding bind(View var0, Object var1) {
      return (DialogPswEditBinding)bind(var1, var0, 2131492995);
   }

   public static DialogPswEditBinding inflate(LayoutInflater var0) {
      return inflate(var0, DataBindingUtil.getDefaultComponent());
   }

   public static DialogPswEditBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2) {
      return inflate(var0, var1, var2, DataBindingUtil.getDefaultComponent());
   }

   @Deprecated
   public static DialogPswEditBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2, Object var3) {
      return (DialogPswEditBinding)ViewDataBinding.inflateInternal(var0, 2131492995, var1, var2, var3);
   }

   @Deprecated
   public static DialogPswEditBinding inflate(LayoutInflater var0, Object var1) {
      return (DialogPswEditBinding)ViewDataBinding.inflateInternal(var0, 2131492995, (ViewGroup)null, false, var1);
   }
}
