package com.tpln.clauncher.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.airbnb.lottie.LottieAnimationView;

public abstract class ActivityMainBinding extends ViewDataBinding {
   public final FrameLayout flFragment;
   public final LottieAnimationView lottieAnimation;

   protected ActivityMainBinding(Object var1, View var2, int var3, FrameLayout var4, LottieAnimationView var5) {
      super(var1, var2, var3);
      this.flFragment = var4;
      this.lottieAnimation = var5;
   }

   public static ActivityMainBinding bind(View var0) {
      return bind(var0, DataBindingUtil.getDefaultComponent());
   }

   @Deprecated
   public static ActivityMainBinding bind(View var0, Object var1) {
      return (ActivityMainBinding)bind(var1, var0, 2131492915);
   }

   public static ActivityMainBinding inflate(LayoutInflater var0) {
      return inflate(var0, DataBindingUtil.getDefaultComponent());
   }

   public static ActivityMainBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2) {
      return inflate(var0, var1, var2, DataBindingUtil.getDefaultComponent());
   }

   @Deprecated
   public static ActivityMainBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2, Object var3) {
      return (ActivityMainBinding)ViewDataBinding.inflateInternal(var0, 2131492915, var1, var2, var3);
   }

   @Deprecated
   public static ActivityMainBinding inflate(LayoutInflater var0, Object var1) {
      return (ActivityMainBinding)ViewDataBinding.inflateInternal(var0, 2131492915, (ViewGroup)null, false, var1);
   }
}
