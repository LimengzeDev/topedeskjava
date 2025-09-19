package com.tpln.clauncher.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.databinding.Bindable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.tpln.clauncher.viewmodel.PersonCenterViewModel;
import com.tpln.view.widget.ShadowLayout;

public abstract class ActivityPswSetBinding extends ViewDataBinding {
   public final ImageView ivBack;
   public final ImageView ivPsw;
   public final ImageView ivQuestion;
   @Bindable
   protected PersonCenterViewModel mViewModel;
   public final ShadowLayout topPsw;
   public final ShadowLayout topQustion;
   public final TextView tvPsw;
   public final TextView tvQuestion;
   public final TextView tvSet1;
   public final TextView tvSet2;
   public final TextView tvTitle;

   protected ActivityPswSetBinding(Object var1, View var2, int var3, ImageView var4, ImageView var5, ImageView var6, ShadowLayout var7, ShadowLayout var8, TextView var9, TextView var10, TextView var11, TextView var12, TextView var13) {
      super(var1, var2, var3);
      this.ivBack = var4;
      this.ivPsw = var5;
      this.ivQuestion = var6;
      this.topPsw = var7;
      this.topQustion = var8;
      this.tvPsw = var9;
      this.tvQuestion = var10;
      this.tvSet1 = var11;
      this.tvSet2 = var12;
      this.tvTitle = var13;
   }

   public static ActivityPswSetBinding bind(View var0) {
      return bind(var0, DataBindingUtil.getDefaultComponent());
   }

   @Deprecated
   public static ActivityPswSetBinding bind(View var0, Object var1) {
      return (ActivityPswSetBinding)bind(var1, var0, 2131492919);
   }

   public static ActivityPswSetBinding inflate(LayoutInflater var0) {
      return inflate(var0, DataBindingUtil.getDefaultComponent());
   }

   public static ActivityPswSetBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2) {
      return inflate(var0, var1, var2, DataBindingUtil.getDefaultComponent());
   }

   @Deprecated
   public static ActivityPswSetBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2, Object var3) {
      return (ActivityPswSetBinding)ViewDataBinding.inflateInternal(var0, 2131492919, var1, var2, var3);
   }

   @Deprecated
   public static ActivityPswSetBinding inflate(LayoutInflater var0, Object var1) {
      return (ActivityPswSetBinding)ViewDataBinding.inflateInternal(var0, 2131492919, (ViewGroup)null, false, var1);
   }

   public PersonCenterViewModel getViewModel() {
      return this.mViewModel;
   }

   public abstract void setViewModel(PersonCenterViewModel var1);
}
