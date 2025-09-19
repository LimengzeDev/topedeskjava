package com.tpln.clauncher.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.tpln.view.widget.ShadowLayout;

public abstract class ActivityContactInfoBinding extends ViewDataBinding {
   public final ImageView ivBack;
   public final ShadowLayout slCustomer;
   public final TextView tvOnlineHelpTip;
   public final TextView tvTitle;

   protected ActivityContactInfoBinding(Object var1, View var2, int var3, ImageView var4, ShadowLayout var5, TextView var6, TextView var7) {
      super(var1, var2, var3);
      this.ivBack = var4;
      this.slCustomer = var5;
      this.tvOnlineHelpTip = var6;
      this.tvTitle = var7;
   }

   public static ActivityContactInfoBinding bind(View var0) {
      return bind(var0, DataBindingUtil.getDefaultComponent());
   }

   @Deprecated
   public static ActivityContactInfoBinding bind(View var0, Object var1) {
      return (ActivityContactInfoBinding)bind(var1, var0, 2131492905);
   }

   public static ActivityContactInfoBinding inflate(LayoutInflater var0) {
      return inflate(var0, DataBindingUtil.getDefaultComponent());
   }

   public static ActivityContactInfoBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2) {
      return inflate(var0, var1, var2, DataBindingUtil.getDefaultComponent());
   }

   @Deprecated
   public static ActivityContactInfoBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2, Object var3) {
      return (ActivityContactInfoBinding)ViewDataBinding.inflateInternal(var0, 2131492905, var1, var2, var3);
   }

   @Deprecated
   public static ActivityContactInfoBinding inflate(LayoutInflater var0, Object var1) {
      return (ActivityContactInfoBinding)ViewDataBinding.inflateInternal(var0, 2131492905, (ViewGroup)null, false, var1);
   }
}
