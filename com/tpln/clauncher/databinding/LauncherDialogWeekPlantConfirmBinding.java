package com.tpln.clauncher.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.airbnb.lottie.LottieAnimationView;

public abstract class LauncherDialogWeekPlantConfirmBinding extends ViewDataBinding {
   public final ConstraintLayout clContent;
   public final Group groupLoop;
   public final ImageView ivBg;
   public final ImageView ivLook;
   public final ImageView ivNameBg;
   public final ImageView ivReady;
   public final LottieAnimationView lavAnim;
   public final LottieAnimationView lavAnimOut;
   public final TextView tvContent;
   public final TextView tvName;
   public final TextView tvTitle;

   protected LauncherDialogWeekPlantConfirmBinding(Object var1, View var2, int var3, ConstraintLayout var4, Group var5, ImageView var6, ImageView var7, ImageView var8, ImageView var9, LottieAnimationView var10, LottieAnimationView var11, TextView var12, TextView var13, TextView var14) {
      super(var1, var2, var3);
      this.clContent = var4;
      this.groupLoop = var5;
      this.ivBg = var6;
      this.ivLook = var7;
      this.ivNameBg = var8;
      this.ivReady = var9;
      this.lavAnim = var10;
      this.lavAnimOut = var11;
      this.tvContent = var12;
      this.tvName = var13;
      this.tvTitle = var14;
   }

   public static LauncherDialogWeekPlantConfirmBinding bind(View var0) {
      return bind(var0, DataBindingUtil.getDefaultComponent());
   }

   @Deprecated
   public static LauncherDialogWeekPlantConfirmBinding bind(View var0, Object var1) {
      return (LauncherDialogWeekPlantConfirmBinding)bind(var1, var0, 2131493074);
   }

   public static LauncherDialogWeekPlantConfirmBinding inflate(LayoutInflater var0) {
      return inflate(var0, DataBindingUtil.getDefaultComponent());
   }

   public static LauncherDialogWeekPlantConfirmBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2) {
      return inflate(var0, var1, var2, DataBindingUtil.getDefaultComponent());
   }

   @Deprecated
   public static LauncherDialogWeekPlantConfirmBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2, Object var3) {
      return (LauncherDialogWeekPlantConfirmBinding)ViewDataBinding.inflateInternal(var0, 2131493074, var1, var2, var3);
   }

   @Deprecated
   public static LauncherDialogWeekPlantConfirmBinding inflate(LayoutInflater var0, Object var1) {
      return (LauncherDialogWeekPlantConfirmBinding)ViewDataBinding.inflateInternal(var0, 2131493074, (ViewGroup)null, false, var1);
   }
}
