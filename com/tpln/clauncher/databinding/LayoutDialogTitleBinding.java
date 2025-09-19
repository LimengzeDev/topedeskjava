package com.tpln.clauncher.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;

public abstract class LayoutDialogTitleBinding extends ViewDataBinding {
   public final TextView tvCancel;
   public final TextView tvOk;
   public final TextView tvTitle;

   protected LayoutDialogTitleBinding(Object var1, View var2, int var3, TextView var4, TextView var5, TextView var6) {
      super(var1, var2, var3);
      this.tvCancel = var4;
      this.tvOk = var5;
      this.tvTitle = var6;
   }

   public static LayoutDialogTitleBinding bind(View var0) {
      return bind(var0, DataBindingUtil.getDefaultComponent());
   }

   @Deprecated
   public static LayoutDialogTitleBinding bind(View var0, Object var1) {
      return (LayoutDialogTitleBinding)bind(var1, var0, 2131493085);
   }

   public static LayoutDialogTitleBinding inflate(LayoutInflater var0) {
      return inflate(var0, DataBindingUtil.getDefaultComponent());
   }

   public static LayoutDialogTitleBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2) {
      return inflate(var0, var1, var2, DataBindingUtil.getDefaultComponent());
   }

   @Deprecated
   public static LayoutDialogTitleBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2, Object var3) {
      return (LayoutDialogTitleBinding)ViewDataBinding.inflateInternal(var0, 2131493085, var1, var2, var3);
   }

   @Deprecated
   public static LayoutDialogTitleBinding inflate(LayoutInflater var0, Object var1) {
      return (LayoutDialogTitleBinding)ViewDataBinding.inflateInternal(var0, 2131493085, (ViewGroup)null, false, var1);
   }
}
