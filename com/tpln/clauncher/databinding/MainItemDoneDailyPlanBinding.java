package com.tpln.clauncher.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;

public abstract class MainItemDoneDailyPlanBinding extends ViewDataBinding {
   public final ImageView imgIc;
   public final View lineBottom;
   public final View lineTop;
   public final LinearLayout llLine;
   public final LinearLayout llTime;
   public final TextView tvApm;
   public final TextView tvDkContent;
   public final TextView tvPlanName;
   public final TextView tvPunchTime;
   public final TextView tvTime;
   public final TextView tvTime2;

   protected MainItemDoneDailyPlanBinding(Object var1, View var2, int var3, ImageView var4, View var5, View var6, LinearLayout var7, LinearLayout var8, TextView var9, TextView var10, TextView var11, TextView var12, TextView var13, TextView var14) {
      super(var1, var2, var3);
      this.imgIc = var4;
      this.lineBottom = var5;
      this.lineTop = var6;
      this.llLine = var7;
      this.llTime = var8;
      this.tvApm = var9;
      this.tvDkContent = var10;
      this.tvPlanName = var11;
      this.tvPunchTime = var12;
      this.tvTime = var13;
      this.tvTime2 = var14;
   }

   public static MainItemDoneDailyPlanBinding bind(View var0) {
      return bind(var0, DataBindingUtil.getDefaultComponent());
   }

   @Deprecated
   public static MainItemDoneDailyPlanBinding bind(View var0, Object var1) {
      return (MainItemDoneDailyPlanBinding)bind(var1, var0, 2131493092);
   }

   public static MainItemDoneDailyPlanBinding inflate(LayoutInflater var0) {
      return inflate(var0, DataBindingUtil.getDefaultComponent());
   }

   public static MainItemDoneDailyPlanBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2) {
      return inflate(var0, var1, var2, DataBindingUtil.getDefaultComponent());
   }

   @Deprecated
   public static MainItemDoneDailyPlanBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2, Object var3) {
      return (MainItemDoneDailyPlanBinding)ViewDataBinding.inflateInternal(var0, 2131493092, var1, var2, var3);
   }

   @Deprecated
   public static MainItemDoneDailyPlanBinding inflate(LayoutInflater var0, Object var1) {
      return (MainItemDoneDailyPlanBinding)ViewDataBinding.inflateInternal(var0, 2131493092, (ViewGroup)null, false, var1);
   }
}
