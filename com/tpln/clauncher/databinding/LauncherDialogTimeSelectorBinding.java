package com.tpln.clauncher.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.widget.NestedScrollView;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;

public abstract class LauncherDialogTimeSelectorBinding extends ViewDataBinding {
   public final ImageView ivSelectEndPopup;
   public final NestedScrollView nsvContainer;
   public final TextView tvCancel;
   public final TextView tvConfirm;
   public final TextView tvRemind;
   public final TextView tvSelectEndPopup;
   public final TextView tvTitle;
   public final LauncherItemTimeMonthBinding vMonthFirst;
   public final LauncherItemTimeMonthBinding vMonthSecond;
   public final LauncherItemTimeMonthBinding vMonthThird;
   public final View vSplit;

   protected LauncherDialogTimeSelectorBinding(Object var1, View var2, int var3, ImageView var4, NestedScrollView var5, TextView var6, TextView var7, TextView var8, TextView var9, TextView var10, LauncherItemTimeMonthBinding var11, LauncherItemTimeMonthBinding var12, LauncherItemTimeMonthBinding var13, View var14) {
      super(var1, var2, var3);
      this.ivSelectEndPopup = var4;
      this.nsvContainer = var5;
      this.tvCancel = var6;
      this.tvConfirm = var7;
      this.tvRemind = var8;
      this.tvSelectEndPopup = var9;
      this.tvTitle = var10;
      this.vMonthFirst = var11;
      this.vMonthSecond = var12;
      this.vMonthThird = var13;
      this.vSplit = var14;
   }

   public static LauncherDialogTimeSelectorBinding bind(View var0) {
      return bind(var0, DataBindingUtil.getDefaultComponent());
   }

   @Deprecated
   public static LauncherDialogTimeSelectorBinding bind(View var0, Object var1) {
      return (LauncherDialogTimeSelectorBinding)bind(var1, var0, 2131493073);
   }

   public static LauncherDialogTimeSelectorBinding inflate(LayoutInflater var0) {
      return inflate(var0, DataBindingUtil.getDefaultComponent());
   }

   public static LauncherDialogTimeSelectorBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2) {
      return inflate(var0, var1, var2, DataBindingUtil.getDefaultComponent());
   }

   @Deprecated
   public static LauncherDialogTimeSelectorBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2, Object var3) {
      return (LauncherDialogTimeSelectorBinding)ViewDataBinding.inflateInternal(var0, 2131493073, var1, var2, var3);
   }

   @Deprecated
   public static LauncherDialogTimeSelectorBinding inflate(LayoutInflater var0, Object var1) {
      return (LauncherDialogTimeSelectorBinding)ViewDataBinding.inflateInternal(var0, 2131493073, (ViewGroup)null, false, var1);
   }
}
