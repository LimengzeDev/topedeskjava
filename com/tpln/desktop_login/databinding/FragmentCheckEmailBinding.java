package com.tpln.desktop_login.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.tpln.desktop_login.R;
import com.tpln.view.widget.EditTextWithSouGouInput;

public abstract class FragmentCheckEmailBinding extends ViewDataBinding {
   public final EditTextWithSouGouInput etLoginForgetPswCheckPhone;
   public final EditTextWithSouGouInput etLoginForgetPswCode;
   public final ImageView ivDesktopClose;
   public final ImageView ivLoginCodeClear;
   public final ImageView ivLoginPhoneClear;
   public final LinearLayout llContent;
   public final RelativeLayout rlLoginUsername;
   public final RelativeLayout rlSmsBg;
   public final TextView tvCheckPhoneNumTips;
   public final TextView tvCheckPhoneTips1;
   public final TextView tvLoginCheckPhoneNext;
   public final TextView tvLoginForgetPswGetCode;

   protected FragmentCheckEmailBinding(Object var1, View var2, int var3, EditTextWithSouGouInput var4, EditTextWithSouGouInput var5, ImageView var6, ImageView var7, ImageView var8, LinearLayout var9, RelativeLayout var10, RelativeLayout var11, TextView var12, TextView var13, TextView var14, TextView var15) {
      super(var1, var2, var3);
      this.etLoginForgetPswCheckPhone = var4;
      this.etLoginForgetPswCode = var5;
      this.ivDesktopClose = var6;
      this.ivLoginCodeClear = var7;
      this.ivLoginPhoneClear = var8;
      this.llContent = var9;
      this.rlLoginUsername = var10;
      this.rlSmsBg = var11;
      this.tvCheckPhoneNumTips = var12;
      this.tvCheckPhoneTips1 = var13;
      this.tvLoginCheckPhoneNext = var14;
      this.tvLoginForgetPswGetCode = var15;
   }

   public static FragmentCheckEmailBinding bind(View var0) {
      return bind(var0, DataBindingUtil.getDefaultComponent());
   }

   @Deprecated
   public static FragmentCheckEmailBinding bind(View var0, Object var1) {
      return (FragmentCheckEmailBinding)bind(var1, var0, R.layout.fragment_check_email);
   }

   public static FragmentCheckEmailBinding inflate(LayoutInflater var0) {
      return inflate(var0, DataBindingUtil.getDefaultComponent());
   }

   public static FragmentCheckEmailBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2) {
      return inflate(var0, var1, var2, DataBindingUtil.getDefaultComponent());
   }

   @Deprecated
   public static FragmentCheckEmailBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2, Object var3) {
      return (FragmentCheckEmailBinding)ViewDataBinding.inflateInternal(var0, R.layout.fragment_check_email, var1, var2, var3);
   }

   @Deprecated
   public static FragmentCheckEmailBinding inflate(LayoutInflater var0, Object var1) {
      return (FragmentCheckEmailBinding)ViewDataBinding.inflateInternal(var0, R.layout.fragment_check_email, (ViewGroup)null, false, var1);
   }
}
