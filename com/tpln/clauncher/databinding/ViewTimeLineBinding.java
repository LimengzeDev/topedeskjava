package com.tpln.clauncher.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.widget.NestedScrollView;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;

public abstract class ViewTimeLineBinding extends ViewDataBinding {
   public final FrameLayout flContent;
   public final LinearLayout llCurrentTime;
   public final RecyclerView rclPoint;
   public final NestedScrollView scrollView;
   public final TextView tvCurrentTime;
   public final TextView tvEmpty;

   protected ViewTimeLineBinding(Object var1, View var2, int var3, FrameLayout var4, LinearLayout var5, RecyclerView var6, NestedScrollView var7, TextView var8, TextView var9) {
      super(var1, var2, var3);
      this.flContent = var4;
      this.llCurrentTime = var5;
      this.rclPoint = var6;
      this.scrollView = var7;
      this.tvCurrentTime = var8;
      this.tvEmpty = var9;
   }

   public static ViewTimeLineBinding bind(View var0) {
      return bind(var0, DataBindingUtil.getDefaultComponent());
   }

   @Deprecated
   public static ViewTimeLineBinding bind(View var0, Object var1) {
      return (ViewTimeLineBinding)bind(var1, var0, 2131493205);
   }

   public static ViewTimeLineBinding inflate(LayoutInflater var0) {
      return inflate(var0, DataBindingUtil.getDefaultComponent());
   }

   public static ViewTimeLineBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2) {
      return inflate(var0, var1, var2, DataBindingUtil.getDefaultComponent());
   }

   @Deprecated
   public static ViewTimeLineBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2, Object var3) {
      return (ViewTimeLineBinding)ViewDataBinding.inflateInternal(var0, 2131493205, var1, var2, var3);
   }

   @Deprecated
   public static ViewTimeLineBinding inflate(LayoutInflater var0, Object var1) {
      return (ViewTimeLineBinding)ViewDataBinding.inflateInternal(var0, 2131493205, (ViewGroup)null, false, var1);
   }
}
