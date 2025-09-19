package com.tpln.desktop_login.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.tpln.desktop_login.R;
import com.tpln.view.widget.EditTextWithSouGouInput;
import com.tpln.view.widget.iv.round.RoundImageView;

public abstract class FragmentCheckNameBinding extends ViewDataBinding {
   public final EditTextWithSouGouInput etLoginForgetPswCheckName;
   public final EditTextWithSouGouInput etLoginForgetPswCode;
   public final RoundImageView ivCode;
   public final ImageView ivDesktopClose;
   public final ImageView ivLoginNameClear;
   public final ImageView ivLoginPhone;
   public final RelativeLayout rlContent;
   public final RelativeLayout rlLoginUsername;
   public final TextView tvCheckNameTips1;
   public final TextView tvCheckNameTitle;
   public final TextView tvLoginCheckNameNext;

   protected FragmentCheckNameBinding(Object var1, View var2, int var3, EditTextWithSouGouInput var4, EditTextWithSouGouInput var5, RoundImageView var6, ImageView var7, ImageView var8, ImageView var9, RelativeLayout var10, RelativeLayout var11, TextView var12, TextView var13, TextView var14) {
      super(var1, var2, var3);
      this.etLoginForgetPswCheckName = var4;
      this.etLoginForgetPswCode = var5;
      this.ivCode = var6;
      this.ivDesktopClose = var7;
      this.ivLoginNameClear = var8;
      this.ivLoginPhone = var9;
      this.rlContent = var10;
      this.rlLoginUsername = var11;
      this.tvCheckNameTips1 = var12;
      this.tvCheckNameTitle = var13;
      this.tvLoginCheckNameNext = var14;
   }

   public static FragmentCheckNameBinding bind(View var0) {
      return bind(var0, DataBindingUtil.getDefaultComponent());
   }

   @Deprecated
   public static FragmentCheckNameBinding bind(View var0, Object var1) {
      return (FragmentCheckNameBinding)bind(var1, var0, R.layout.fragment_check_name);
   }

   public static FragmentCheckNameBinding inflate(LayoutInflater var0) {
      return inflate(var0, DataBindingUtil.getDefaultComponent());
   }

   public static FragmentCheckNameBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2) {
      return inflate(var0, var1, var2, DataBindingUtil.getDefaultComponent());
   }

   @Deprecated
   public static FragmentCheckNameBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2, Object var3) {
      return (FragmentCheckNameBinding)ViewDataBinding.inflateInternal(var0, R.layout.fragment_check_name, var1, var2, var3);
   }

   @Deprecated
   public static FragmentCheckNameBinding inflate(LayoutInflater var0, Object var1) {
      return (FragmentCheckNameBinding)ViewDataBinding.inflateInternal(var0, R.layout.fragment_check_name, (ViewGroup)null, false, var1);
   }
}
