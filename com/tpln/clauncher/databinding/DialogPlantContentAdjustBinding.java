package com.tpln.clauncher.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;

public abstract class DialogPlantContentAdjustBinding extends ViewDataBinding {
   public final RecyclerView rvSelectContent;
   public final RecyclerView rvUnSelectContent;
   public final TextView tvCancel;
   public final TextView tvConfirm;
   public final TextView tvContent;
   public final TextView tvSelectContent;
   public final TextView tvTitle;
   public final TextView tvUnSelectContent;
   public final View vLeft;
   public final View vRight;
   public final View vTag;

   protected DialogPlantContentAdjustBinding(Object var1, View var2, int var3, RecyclerView var4, RecyclerView var5, TextView var6, TextView var7, TextView var8, TextView var9, TextView var10, TextView var11, View var12, View var13, View var14) {
      super(var1, var2, var3);
      this.rvSelectContent = var4;
      this.rvUnSelectContent = var5;
      this.tvCancel = var6;
      this.tvConfirm = var7;
      this.tvContent = var8;
      this.tvSelectContent = var9;
      this.tvTitle = var10;
      this.tvUnSelectContent = var11;
      this.vLeft = var12;
      this.vRight = var13;
      this.vTag = var14;
   }

   public static DialogPlantContentAdjustBinding bind(View var0) {
      return bind(var0, DataBindingUtil.getDefaultComponent());
   }

   @Deprecated
   public static DialogPlantContentAdjustBinding bind(View var0, Object var1) {
      return (DialogPlantContentAdjustBinding)bind(var1, var0, 2131492994);
   }

   public static DialogPlantContentAdjustBinding inflate(LayoutInflater var0) {
      return inflate(var0, DataBindingUtil.getDefaultComponent());
   }

   public static DialogPlantContentAdjustBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2) {
      return inflate(var0, var1, var2, DataBindingUtil.getDefaultComponent());
   }

   @Deprecated
   public static DialogPlantContentAdjustBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2, Object var3) {
      return (DialogPlantContentAdjustBinding)ViewDataBinding.inflateInternal(var0, 2131492994, var1, var2, var3);
   }

   @Deprecated
   public static DialogPlantContentAdjustBinding inflate(LayoutInflater var0, Object var1) {
      return (DialogPlantContentAdjustBinding)ViewDataBinding.inflateInternal(var0, 2131492994, (ViewGroup)null, false, var1);
   }
}
