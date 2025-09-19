package com.tpln.view.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.airbnb.lottie.LottieAnimationView;
import com.tpln.view.R;

public abstract class MedSkipDialogLandBinding extends ViewDataBinding {
   public final ImageView ivContinue;
   public final ImageView ivContinueNext;
   public final ImageView ivDialogBg;
   public final ImageView ivSingleSkip;
   public final ImageView ivSingleSkipNext;
   public final ImageView ivSkipAll;
   public final ImageView ivSkipAllNext;
   public final RelativeLayout llContinueTip;
   public final LottieAnimationView llContinueTipLottie;
   public final RelativeLayout llSingleSkipTip;
   public final LottieAnimationView llSingleSkipTipLottie;
   public final RelativeLayout llSkipAllTip;
   public final LottieAnimationView llSkipAllTipLottie;
   public final RelativeLayout rlBottomBtns;
   public final TextView tvContinue;
   public final TextView tvSingleSkip;
   public final TextView tvSkipAll;
   public final TextView tvTitle;
   public final LottieAnimationView waveHandLottie1;
   public final LottieAnimationView waveHandLottie2;
   public final LottieAnimationView waveHandLottie3;

   protected MedSkipDialogLandBinding(Object var1, View var2, int var3, ImageView var4, ImageView var5, ImageView var6, ImageView var7, ImageView var8, ImageView var9, ImageView var10, RelativeLayout var11, LottieAnimationView var12, RelativeLayout var13, LottieAnimationView var14, RelativeLayout var15, LottieAnimationView var16, RelativeLayout var17, TextView var18, TextView var19, TextView var20, TextView var21, LottieAnimationView var22, LottieAnimationView var23, LottieAnimationView var24) {
      super(var1, var2, var3);
      this.ivContinue = var4;
      this.ivContinueNext = var5;
      this.ivDialogBg = var6;
      this.ivSingleSkip = var7;
      this.ivSingleSkipNext = var8;
      this.ivSkipAll = var9;
      this.ivSkipAllNext = var10;
      this.llContinueTip = var11;
      this.llContinueTipLottie = var12;
      this.llSingleSkipTip = var13;
      this.llSingleSkipTipLottie = var14;
      this.llSkipAllTip = var15;
      this.llSkipAllTipLottie = var16;
      this.rlBottomBtns = var17;
      this.tvContinue = var18;
      this.tvSingleSkip = var19;
      this.tvSkipAll = var20;
      this.tvTitle = var21;
      this.waveHandLottie1 = var22;
      this.waveHandLottie2 = var23;
      this.waveHandLottie3 = var24;
   }

   public static MedSkipDialogLandBinding bind(View var0) {
      return bind(var0, DataBindingUtil.getDefaultComponent());
   }

   @Deprecated
   public static MedSkipDialogLandBinding bind(View var0, Object var1) {
      return (MedSkipDialogLandBinding)bind(var1, var0, R.layout.med_skip_dialog_land);
   }

   public static MedSkipDialogLandBinding inflate(LayoutInflater var0) {
      return inflate(var0, DataBindingUtil.getDefaultComponent());
   }

   public static MedSkipDialogLandBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2) {
      return inflate(var0, var1, var2, DataBindingUtil.getDefaultComponent());
   }

   @Deprecated
   public static MedSkipDialogLandBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2, Object var3) {
      return (MedSkipDialogLandBinding)ViewDataBinding.inflateInternal(var0, R.layout.med_skip_dialog_land, var1, var2, var3);
   }

   @Deprecated
   public static MedSkipDialogLandBinding inflate(LayoutInflater var0, Object var1) {
      return (MedSkipDialogLandBinding)ViewDataBinding.inflateInternal(var0, R.layout.med_skip_dialog_land, (ViewGroup)null, false, var1);
   }
}
