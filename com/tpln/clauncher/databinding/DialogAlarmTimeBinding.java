package com.tpln.clauncher.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;

public abstract class DialogAlarmTimeBinding extends ViewDataBinding {
   public final ImageView ivTips;
   public final LayoutDialogTitleBinding lTitle;
   public final RecyclerView rvTime;
   public final View vLine;

   protected DialogAlarmTimeBinding(Object var1, View var2, int var3, ImageView var4, LayoutDialogTitleBinding var5, RecyclerView var6, View var7) {
      super(var1, var2, var3);
      this.ivTips = var4;
      this.lTitle = var5;
      this.rvTime = var6;
      this.vLine = var7;
   }

   public static DialogAlarmTimeBinding bind(View var0) {
      return bind(var0, DataBindingUtil.getDefaultComponent());
   }

   @Deprecated
   public static DialogAlarmTimeBinding bind(View var0, Object var1) {
      return (DialogAlarmTimeBinding)bind(var1, var0, 2131492955);
   }

   public static DialogAlarmTimeBinding inflate(LayoutInflater var0) {
      return inflate(var0, DataBindingUtil.getDefaultComponent());
   }

   public static DialogAlarmTimeBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2) {
      return inflate(var0, var1, var2, DataBindingUtil.getDefaultComponent());
   }

   @Deprecated
   public static DialogAlarmTimeBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2, Object var3) {
      return (DialogAlarmTimeBinding)ViewDataBinding.inflateInternal(var0, 2131492955, var1, var2, var3);
   }

   @Deprecated
   public static DialogAlarmTimeBinding inflate(LayoutInflater var0, Object var1) {
      return (DialogAlarmTimeBinding)ViewDataBinding.inflateInternal(var0, 2131492955, (ViewGroup)null, false, var1);
   }
}
