package com.tpln.clauncher.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.lottie.LottieAnimationView;

public abstract class DialogClockInResultBinding extends ViewDataBinding {
   public final LinearLayout cslContent;
   public final ImageView imgClose;
   public final LottieAnimationView lottieAnimation;
   public final RecyclerView recyclerView;
   public final TextView tvDkTime;
   public final TextView tvTips;

   protected DialogClockInResultBinding(Object var1, View var2, int var3, LinearLayout var4, ImageView var5, LottieAnimationView var6, RecyclerView var7, TextView var8, TextView var9) {
      super(var1, var2, var3);
      this.cslContent = var4;
      this.imgClose = var5;
      this.lottieAnimation = var6;
      this.recyclerView = var7;
      this.tvDkTime = var8;
      this.tvTips = var9;
   }

   public static DialogClockInResultBinding bind(View var0) {
      return bind(var0, DataBindingUtil.getDefaultComponent());
   }

   @Deprecated
   public static DialogClockInResultBinding bind(View var0, Object var1) {
      return (DialogClockInResultBinding)bind(var1, var0, 2131492962);
   }

   public static DialogClockInResultBinding inflate(LayoutInflater var0) {
      return inflate(var0, DataBindingUtil.getDefaultComponent());
   }

   public static DialogClockInResultBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2) {
      return inflate(var0, var1, var2, DataBindingUtil.getDefaultComponent());
   }

   @Deprecated
   public static DialogClockInResultBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2, Object var3) {
      return (DialogClockInResultBinding)ViewDataBinding.inflateInternal(var0, 2131492962, var1, var2, var3);
   }

   @Deprecated
   public static DialogClockInResultBinding inflate(LayoutInflater var0, Object var1) {
      return (DialogClockInResultBinding)ViewDataBinding.inflateInternal(var0, 2131492962, (ViewGroup)null, false, var1);
   }
}
