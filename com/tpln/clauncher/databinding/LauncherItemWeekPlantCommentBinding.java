package com.tpln.clauncher.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;

public abstract class LauncherItemWeekPlantCommentBinding extends ViewDataBinding {
   public final ImageView ivCommentModify;
   public final ImageView ivCommentStatus;
   public final ImageView ivDiscipline;
   public final ImageView ivRevise;
   public final ImageView ivRight;
   public final TextView tvWeekCommentContent;
   public final TextView tvWeekCommentTime;
   public final TextView tvWeekContent;

   protected LauncherItemWeekPlantCommentBinding(Object var1, View var2, int var3, ImageView var4, ImageView var5, ImageView var6, ImageView var7, ImageView var8, TextView var9, TextView var10, TextView var11) {
      super(var1, var2, var3);
      this.ivCommentModify = var4;
      this.ivCommentStatus = var5;
      this.ivDiscipline = var6;
      this.ivRevise = var7;
      this.ivRight = var8;
      this.tvWeekCommentContent = var9;
      this.tvWeekCommentTime = var10;
      this.tvWeekContent = var11;
   }

   public static LauncherItemWeekPlantCommentBinding bind(View var0) {
      return bind(var0, DataBindingUtil.getDefaultComponent());
   }

   @Deprecated
   public static LauncherItemWeekPlantCommentBinding bind(View var0, Object var1) {
      return (LauncherItemWeekPlantCommentBinding)bind(var1, var0, 2131493077);
   }

   public static LauncherItemWeekPlantCommentBinding inflate(LayoutInflater var0) {
      return inflate(var0, DataBindingUtil.getDefaultComponent());
   }

   public static LauncherItemWeekPlantCommentBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2) {
      return inflate(var0, var1, var2, DataBindingUtil.getDefaultComponent());
   }

   @Deprecated
   public static LauncherItemWeekPlantCommentBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2, Object var3) {
      return (LauncherItemWeekPlantCommentBinding)ViewDataBinding.inflateInternal(var0, 2131493077, var1, var2, var3);
   }

   @Deprecated
   public static LauncherItemWeekPlantCommentBinding inflate(LayoutInflater var0, Object var1) {
      return (LauncherItemWeekPlantCommentBinding)ViewDataBinding.inflateInternal(var0, 2131493077, (ViewGroup)null, false, var1);
   }
}
