package com.tpln.view.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.airbnb.lottie.LottieAnimationView;
import com.tpln.view.R;

public abstract class DialogLoadingLayoutBinding extends ViewDataBinding {
   public final ConstraintLayout dialogView;
   public final ImageView loadIv;
   public final LottieAnimationView loadLottie;
   public final TextView loadingTv;

   protected DialogLoadingLayoutBinding(Object var1, View var2, int var3, ConstraintLayout var4, ImageView var5, LottieAnimationView var6, TextView var7) {
      super(var1, var2, var3);
      this.dialogView = var4;
      this.loadIv = var5;
      this.loadLottie = var6;
      this.loadingTv = var7;
   }

   public static DialogLoadingLayoutBinding bind(View var0) {
      return bind(var0, DataBindingUtil.getDefaultComponent());
   }

   @Deprecated
   public static DialogLoadingLayoutBinding bind(View var0, Object var1) {
      return (DialogLoadingLayoutBinding)bind(var1, var0, R.layout.dialog_loading_layout);
   }

   public static DialogLoadingLayoutBinding inflate(LayoutInflater var0) {
      return inflate(var0, DataBindingUtil.getDefaultComponent());
   }

   public static DialogLoadingLayoutBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2) {
      return inflate(var0, var1, var2, DataBindingUtil.getDefaultComponent());
   }

   @Deprecated
   public static DialogLoadingLayoutBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2, Object var3) {
      return (DialogLoadingLayoutBinding)ViewDataBinding.inflateInternal(var0, R.layout.dialog_loading_layout, var1, var2, var3);
   }

   @Deprecated
   public static DialogLoadingLayoutBinding inflate(LayoutInflater var0, Object var1) {
      return (DialogLoadingLayoutBinding)ViewDataBinding.inflateInternal(var0, R.layout.dialog_loading_layout, (ViewGroup)null, false, var1);
   }
}
