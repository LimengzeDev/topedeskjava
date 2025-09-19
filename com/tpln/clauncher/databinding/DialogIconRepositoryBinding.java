package com.tpln.clauncher.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;

public abstract class DialogIconRepositoryBinding extends ViewDataBinding {
   public final ImageView ivShowSelect;
   public final LayoutDialogTitleBinding lTitle;
   public final LinearLayout llIconCategory;
   public final RecyclerView rvIcon;
   public final View vBg;

   protected DialogIconRepositoryBinding(Object var1, View var2, int var3, ImageView var4, LayoutDialogTitleBinding var5, LinearLayout var6, RecyclerView var7, View var8) {
      super(var1, var2, var3);
      this.ivShowSelect = var4;
      this.lTitle = var5;
      this.llIconCategory = var6;
      this.rvIcon = var7;
      this.vBg = var8;
   }

   public static DialogIconRepositoryBinding bind(View var0) {
      return bind(var0, DataBindingUtil.getDefaultComponent());
   }

   @Deprecated
   public static DialogIconRepositoryBinding bind(View var0, Object var1) {
      return (DialogIconRepositoryBinding)bind(var1, var0, 2131492982);
   }

   public static DialogIconRepositoryBinding inflate(LayoutInflater var0) {
      return inflate(var0, DataBindingUtil.getDefaultComponent());
   }

   public static DialogIconRepositoryBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2) {
      return inflate(var0, var1, var2, DataBindingUtil.getDefaultComponent());
   }

   @Deprecated
   public static DialogIconRepositoryBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2, Object var3) {
      return (DialogIconRepositoryBinding)ViewDataBinding.inflateInternal(var0, 2131492982, var1, var2, var3);
   }

   @Deprecated
   public static DialogIconRepositoryBinding inflate(LayoutInflater var0, Object var1) {
      return (DialogIconRepositoryBinding)ViewDataBinding.inflateInternal(var0, 2131492982, (ViewGroup)null, false, var1);
   }
}
