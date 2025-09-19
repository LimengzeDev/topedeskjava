package com.tpln.clauncher.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.airbnb.lottie.LottieAnimationView;

public abstract class DialogClockInEditBinding extends ViewDataBinding {
   public final ConstraintLayout cslContent;
   public final EditText etContent;
   public final ImageView imgIcon;
   public final ImageView imgIconBg;
   public final LottieAnimationView lottieAnimation;
   public final ConstraintLayout rootLayout;
   public final TextView tvCancel;
   public final TextView tvCommit;
   public final TextView tvNum;
   public final TextView tvPlanName;
   public final TextView tvPlanTime;

   protected DialogClockInEditBinding(Object var1, View var2, int var3, ConstraintLayout var4, EditText var5, ImageView var6, ImageView var7, LottieAnimationView var8, ConstraintLayout var9, TextView var10, TextView var11, TextView var12, TextView var13, TextView var14) {
      super(var1, var2, var3);
      this.cslContent = var4;
      this.etContent = var5;
      this.imgIcon = var6;
      this.imgIconBg = var7;
      this.lottieAnimation = var8;
      this.rootLayout = var9;
      this.tvCancel = var10;
      this.tvCommit = var11;
      this.tvNum = var12;
      this.tvPlanName = var13;
      this.tvPlanTime = var14;
   }

   public static DialogClockInEditBinding bind(View var0) {
      return bind(var0, DataBindingUtil.getDefaultComponent());
   }

   @Deprecated
   public static DialogClockInEditBinding bind(View var0, Object var1) {
      return (DialogClockInEditBinding)bind(var1, var0, 2131492961);
   }

   public static DialogClockInEditBinding inflate(LayoutInflater var0) {
      return inflate(var0, DataBindingUtil.getDefaultComponent());
   }

   public static DialogClockInEditBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2) {
      return inflate(var0, var1, var2, DataBindingUtil.getDefaultComponent());
   }

   @Deprecated
   public static DialogClockInEditBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2, Object var3) {
      return (DialogClockInEditBinding)ViewDataBinding.inflateInternal(var0, 2131492961, var1, var2, var3);
   }

   @Deprecated
   public static DialogClockInEditBinding inflate(LayoutInflater var0, Object var1) {
      return (DialogClockInEditBinding)ViewDataBinding.inflateInternal(var0, 2131492961, (ViewGroup)null, false, var1);
   }
}
