package com.tpln.clauncher.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;

public abstract class DialogClockInCancelBinding extends ViewDataBinding {
   public final ImageView imgClose;
   public final ImageView imgIcon;
   public final ImageView imgIconBg;
   public final TextView tvClockInCancel;
   public final TextView tvPlanName;
   public final TextView tvPlanTime;
   public final TextView tvTips;
   public final TextView tvUpdate;

   protected DialogClockInCancelBinding(Object var1, View var2, int var3, ImageView var4, ImageView var5, ImageView var6, TextView var7, TextView var8, TextView var9, TextView var10, TextView var11) {
      super(var1, var2, var3);
      this.imgClose = var4;
      this.imgIcon = var5;
      this.imgIconBg = var6;
      this.tvClockInCancel = var7;
      this.tvPlanName = var8;
      this.tvPlanTime = var9;
      this.tvTips = var10;
      this.tvUpdate = var11;
   }

   public static DialogClockInCancelBinding bind(View var0) {
      return bind(var0, DataBindingUtil.getDefaultComponent());
   }

   @Deprecated
   public static DialogClockInCancelBinding bind(View var0, Object var1) {
      return (DialogClockInCancelBinding)bind(var1, var0, 2131492959);
   }

   public static DialogClockInCancelBinding inflate(LayoutInflater var0) {
      return inflate(var0, DataBindingUtil.getDefaultComponent());
   }

   public static DialogClockInCancelBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2) {
      return inflate(var0, var1, var2, DataBindingUtil.getDefaultComponent());
   }

   @Deprecated
   public static DialogClockInCancelBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2, Object var3) {
      return (DialogClockInCancelBinding)ViewDataBinding.inflateInternal(var0, 2131492959, var1, var2, var3);
   }

   @Deprecated
   public static DialogClockInCancelBinding inflate(LayoutInflater var0, Object var1) {
      return (DialogClockInCancelBinding)ViewDataBinding.inflateInternal(var0, 2131492959, (ViewGroup)null, false, var1);
   }
}
