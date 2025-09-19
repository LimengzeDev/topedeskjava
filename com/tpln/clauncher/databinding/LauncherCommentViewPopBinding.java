package com.tpln.clauncher.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;

public abstract class LauncherCommentViewPopBinding extends ViewDataBinding {
   public final ImageView ivTop;

   protected LauncherCommentViewPopBinding(Object var1, View var2, int var3, ImageView var4) {
      super(var1, var2, var3);
      this.ivTop = var4;
   }

   public static LauncherCommentViewPopBinding bind(View var0) {
      return bind(var0, DataBindingUtil.getDefaultComponent());
   }

   @Deprecated
   public static LauncherCommentViewPopBinding bind(View var0, Object var1) {
      return (LauncherCommentViewPopBinding)bind(var1, var0, 2131493070);
   }

   public static LauncherCommentViewPopBinding inflate(LayoutInflater var0) {
      return inflate(var0, DataBindingUtil.getDefaultComponent());
   }

   public static LauncherCommentViewPopBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2) {
      return inflate(var0, var1, var2, DataBindingUtil.getDefaultComponent());
   }

   @Deprecated
   public static LauncherCommentViewPopBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2, Object var3) {
      return (LauncherCommentViewPopBinding)ViewDataBinding.inflateInternal(var0, 2131493070, var1, var2, var3);
   }

   @Deprecated
   public static LauncherCommentViewPopBinding inflate(LayoutInflater var0, Object var1) {
      return (LauncherCommentViewPopBinding)ViewDataBinding.inflateInternal(var0, 2131493070, (ViewGroup)null, false, var1);
   }
}
