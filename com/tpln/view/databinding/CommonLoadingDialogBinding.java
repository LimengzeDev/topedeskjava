package com.tpln.view.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.airbnb.lottie.LottieAnimationView;
import com.tpln.view.R;

public abstract class CommonLoadingDialogBinding extends ViewDataBinding {
   public final ConstraintLayout dialogView;
   public final LottieAnimationView lottieBaseLoading;
   public final TextView tipTextView;

   protected CommonLoadingDialogBinding(Object var1, View var2, int var3, ConstraintLayout var4, LottieAnimationView var5, TextView var6) {
      super(var1, var2, var3);
      this.dialogView = var4;
      this.lottieBaseLoading = var5;
      this.tipTextView = var6;
   }

   public static CommonLoadingDialogBinding bind(View var0) {
      return bind(var0, DataBindingUtil.getDefaultComponent());
   }

   @Deprecated
   public static CommonLoadingDialogBinding bind(View var0, Object var1) {
      return (CommonLoadingDialogBinding)bind(var1, var0, R.layout.common_loading_dialog);
   }

   public static CommonLoadingDialogBinding inflate(LayoutInflater var0) {
      return inflate(var0, DataBindingUtil.getDefaultComponent());
   }

   public static CommonLoadingDialogBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2) {
      return inflate(var0, var1, var2, DataBindingUtil.getDefaultComponent());
   }

   @Deprecated
   public static CommonLoadingDialogBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2, Object var3) {
      return (CommonLoadingDialogBinding)ViewDataBinding.inflateInternal(var0, R.layout.common_loading_dialog, var1, var2, var3);
   }

   @Deprecated
   public static CommonLoadingDialogBinding inflate(LayoutInflater var0, Object var1) {
      return (CommonLoadingDialogBinding)ViewDataBinding.inflateInternal(var0, R.layout.common_loading_dialog, (ViewGroup)null, false, var1);
   }
}
