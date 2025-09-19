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

public abstract class FragmentCheckPhoneBinding extends ViewDataBinding {
   public final EditTextWithSouGouInput etLoginForgetPswCheckPhone;
   public final EditTextWithSouGouInput etLoginForgetPswCode;
   public final ImageView ivDesktopClose;
   public final ImageView ivLoginCodeClear;
   public final ImageView ivLoginPhone;
   public final ImageView ivLoginPhoneClear;
   public final LinearLayout llContent;
   public final RelativeLayout rlLoginUsername;
   public final RelativeLayout rlSmsBg;
   public final TextView tvCheckPhoneNumTips;
   public final TextView tvCheckPhoneTips1;
   public final TextView tvLoginCheckPhoneNext;
   public final TextView tvLoginForgetPswGetCode;

   protected FragmentCheckPhoneBinding(Object var1, View var2, int var3, EditTextWithSouGouInput var4, EditTextWithSouGouInput var5, ImageView var6, ImageView var7, ImageView var8, ImageView var9, LinearLayout var10, RelativeLayout var11, RelativeLayout var12, TextView var13, TextView var14, TextView var15, TextView var16) {
      super(var1, var2, var3);
      this.etLoginForgetPswCheckPhone = var4;
      this.etLoginForgetPswCode = var5;
      this.ivDesktopClose = var6;
      this.ivLoginCodeClear = var7;
      this.ivLoginPhone = var8;
      this.ivLoginPhoneClear = var9;
      this.llContent = var10;
      this.rlLoginUsername = var11;
      this.rlSmsBg = var12;
      this.tvCheckPhoneNumTips = var13;
      this.tvCheckPhoneTips1 = var14;
      this.tvLoginCheckPhoneNext = var15;
      this.tvLoginForgetPswGetCode = var16;
   }

   public static FragmentCheckPhoneBinding bind(View var0) {
      return bind(var0, DataBindingUtil.getDefaultComponent());
   }

   @Deprecated
   public static FragmentCheckPhoneBinding bind(View var0, Object var1) {
      return (FragmentCheckPhoneBinding)bind(var1, var0, R.layout.fragment_check_phone);
   }

   public static FragmentCheckPhoneBinding inflate(LayoutInflater var0) {
      return inflate(var0, DataBindingUtil.getDefaultComponent());
   }

   public static FragmentCheckPhoneBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2) {
      return inflate(var0, var1, var2, DataBindingUtil.getDefaultComponent());
   }

   @Deprecated
   public static FragmentCheckPhoneBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2, Object var3) {
      return (FragmentCheckPhoneBinding)ViewDataBinding.inflateInternal(var0, R.layout.fragment_check_phone, var1, var2, var3);
   }

   @Deprecated
   public static FragmentCheckPhoneBinding inflate(LayoutInflater var0, Object var1) {
      return (FragmentCheckPhoneBinding)ViewDataBinding.inflateInternal(var0, R.layout.fragment_check_phone, (ViewGroup)null, false, var1);
   }
}
