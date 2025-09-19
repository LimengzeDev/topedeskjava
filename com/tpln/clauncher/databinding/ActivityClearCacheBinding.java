package com.tpln.clauncher.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.databinding.Bindable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.tpln.clauncher.viewmodel.PersonCenterViewModel;

public abstract class ActivityClearCacheBinding extends ViewDataBinding {
   public final ImageView ivBack;
   @Bindable
   protected PersonCenterViewModel mViewModel;
   public final RecyclerView rclAppList;
   public final TextView tvTitle;

   protected ActivityClearCacheBinding(Object var1, View var2, int var3, ImageView var4, RecyclerView var5, TextView var6) {
      super(var1, var2, var3);
      this.ivBack = var4;
      this.rclAppList = var5;
      this.tvTitle = var6;
   }

   public static ActivityClearCacheBinding bind(View var0) {
      return bind(var0, DataBindingUtil.getDefaultComponent());
   }

   @Deprecated
   public static ActivityClearCacheBinding bind(View var0, Object var1) {
      return (ActivityClearCacheBinding)bind(var1, var0, 2131492903);
   }

   public static ActivityClearCacheBinding inflate(LayoutInflater var0) {
      return inflate(var0, DataBindingUtil.getDefaultComponent());
   }

   public static ActivityClearCacheBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2) {
      return inflate(var0, var1, var2, DataBindingUtil.getDefaultComponent());
   }

   @Deprecated
   public static ActivityClearCacheBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2, Object var3) {
      return (ActivityClearCacheBinding)ViewDataBinding.inflateInternal(var0, 2131492903, var1, var2, var3);
   }

   @Deprecated
   public static ActivityClearCacheBinding inflate(LayoutInflater var0, Object var1) {
      return (ActivityClearCacheBinding)ViewDataBinding.inflateInternal(var0, 2131492903, (ViewGroup)null, false, var1);
   }

   public PersonCenterViewModel getViewModel() {
      return this.mViewModel;
   }

   public abstract void setViewModel(PersonCenterViewModel var1);
}
