package com.tpln.clauncher.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;

public abstract class ActivityAccountInfoBinding extends ViewDataBinding {
   public final AppCompatImageView ivAccount;
   public final ImageView ivBack;
   public final ImageView ivRefresh;
   public final RelativeLayout rlAccountInfo;
   public final RecyclerView rvList;
   public final TextView tvAccountInfo;
   public final TextView tvAccountTest;
   public final TextView tvRuleDesc;
   public final TextView tvTitle;
   public final View vBgAccount;

   protected ActivityAccountInfoBinding(Object var1, View var2, int var3, AppCompatImageView var4, ImageView var5, ImageView var6, RelativeLayout var7, RecyclerView var8, TextView var9, TextView var10, TextView var11, TextView var12, View var13) {
      super(var1, var2, var3);
      this.ivAccount = var4;
      this.ivBack = var5;
      this.ivRefresh = var6;
      this.rlAccountInfo = var7;
      this.rvList = var8;
      this.tvAccountInfo = var9;
      this.tvAccountTest = var10;
      this.tvRuleDesc = var11;
      this.tvTitle = var12;
      this.vBgAccount = var13;
   }

   public static ActivityAccountInfoBinding bind(View var0) {
      return bind(var0, DataBindingUtil.getDefaultComponent());
   }

   @Deprecated
   public static ActivityAccountInfoBinding bind(View var0, Object var1) {
      return (ActivityAccountInfoBinding)bind(var1, var0, 2131492894);
   }

   public static ActivityAccountInfoBinding inflate(LayoutInflater var0) {
      return inflate(var0, DataBindingUtil.getDefaultComponent());
   }

   public static ActivityAccountInfoBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2) {
      return inflate(var0, var1, var2, DataBindingUtil.getDefaultComponent());
   }

   @Deprecated
   public static ActivityAccountInfoBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2, Object var3) {
      return (ActivityAccountInfoBinding)ViewDataBinding.inflateInternal(var0, 2131492894, var1, var2, var3);
   }

   @Deprecated
   public static ActivityAccountInfoBinding inflate(LayoutInflater var0, Object var1) {
      return (ActivityAccountInfoBinding)ViewDataBinding.inflateInternal(var0, 2131492894, (ViewGroup)null, false, var1);
   }
}
