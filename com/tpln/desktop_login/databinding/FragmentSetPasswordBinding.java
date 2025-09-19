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

public abstract class FragmentSetPasswordBinding extends ViewDataBinding {
   public final EditTextWithSouGouInput etLoginForgetPswOne;
   public final EditTextWithSouGouInput etLoginForgetPswTwo;
   public final ImageView ivDesktopClose;
   public final ImageView ivLoginForgetPswOne;
   public final ImageView ivLoginForgetPswTwo;
   public final ImageView ivMobile;
   public final ImageView ivMobileTag;
   public final LinearLayout llContent;
   public final RelativeLayout rlLoginUsername;
   public final RelativeLayout rlLoginUsernameRe;
   public final TextView tvLoginSetPswNext;
   public final TextView tvPwsError;
   public final TextView tvPwsTip;

   protected FragmentSetPasswordBinding(Object var1, View var2, int var3, EditTextWithSouGouInput var4, EditTextWithSouGouInput var5, ImageView var6, ImageView var7, ImageView var8, ImageView var9, ImageView var10, LinearLayout var11, RelativeLayout var12, RelativeLayout var13, TextView var14, TextView var15, TextView var16) {
      super(var1, var2, var3);
      this.etLoginForgetPswOne = var4;
      this.etLoginForgetPswTwo = var5;
      this.ivDesktopClose = var6;
      this.ivLoginForgetPswOne = var7;
      this.ivLoginForgetPswTwo = var8;
      this.ivMobile = var9;
      this.ivMobileTag = var10;
      this.llContent = var11;
      this.rlLoginUsername = var12;
      this.rlLoginUsernameRe = var13;
      this.tvLoginSetPswNext = var14;
      this.tvPwsError = var15;
      this.tvPwsTip = var16;
   }

   public static FragmentSetPasswordBinding bind(View var0) {
      return bind(var0, DataBindingUtil.getDefaultComponent());
   }

   @Deprecated
   public static FragmentSetPasswordBinding bind(View var0, Object var1) {
      return (FragmentSetPasswordBinding)bind(var1, var0, R.layout.fragment_set_password);
   }

   public static FragmentSetPasswordBinding inflate(LayoutInflater var0) {
      return inflate(var0, DataBindingUtil.getDefaultComponent());
   }

   public static FragmentSetPasswordBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2) {
      return inflate(var0, var1, var2, DataBindingUtil.getDefaultComponent());
   }

   @Deprecated
   public static FragmentSetPasswordBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2, Object var3) {
      return (FragmentSetPasswordBinding)ViewDataBinding.inflateInternal(var0, R.layout.fragment_set_password, var1, var2, var3);
   }

   @Deprecated
   public static FragmentSetPasswordBinding inflate(LayoutInflater var0, Object var1) {
      return (FragmentSetPasswordBinding)ViewDataBinding.inflateInternal(var0, R.layout.fragment_set_password, (ViewGroup)null, false, var1);
   }
}
