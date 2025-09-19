package com.tpln.clauncher.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.tpln.view.widget.iv.round.RoundImageView;

public abstract class LayoutAppItemAllBinding extends ViewDataBinding {
   public final RoundImageView appicon;
   public final RoundImageView imgNopower;
   public final LinearLayout llApplicationDownload;
   public final TextView tvAppName;

   protected LayoutAppItemAllBinding(Object var1, View var2, int var3, RoundImageView var4, RoundImageView var5, LinearLayout var6, TextView var7) {
      super(var1, var2, var3);
      this.appicon = var4;
      this.imgNopower = var5;
      this.llApplicationDownload = var6;
      this.tvAppName = var7;
   }

   public static LayoutAppItemAllBinding bind(View var0) {
      return bind(var0, DataBindingUtil.getDefaultComponent());
   }

   @Deprecated
   public static LayoutAppItemAllBinding bind(View var0, Object var1) {
      return (LayoutAppItemAllBinding)bind(var1, var0, 2131493082);
   }

   public static LayoutAppItemAllBinding inflate(LayoutInflater var0) {
      return inflate(var0, DataBindingUtil.getDefaultComponent());
   }

   public static LayoutAppItemAllBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2) {
      return inflate(var0, var1, var2, DataBindingUtil.getDefaultComponent());
   }

   @Deprecated
   public static LayoutAppItemAllBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2, Object var3) {
      return (LayoutAppItemAllBinding)ViewDataBinding.inflateInternal(var0, 2131493082, var1, var2, var3);
   }

   @Deprecated
   public static LayoutAppItemAllBinding inflate(LayoutInflater var0, Object var1) {
      return (LayoutAppItemAllBinding)ViewDataBinding.inflateInternal(var0, 2131493082, (ViewGroup)null, false, var1);
   }
}
