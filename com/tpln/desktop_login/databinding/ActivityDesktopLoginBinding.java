package com.tpln.desktop_login.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.databinding.Bindable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.opensource.svgaplayer.SVGAImageView;
import com.tpln.desktop_login.R;
import com.tpln.desktop_login.viewmodel.LoginViewModel;
import com.tpln.view.widget.EditTextWithSouGouInput;

public abstract class ActivityDesktopLoginBinding extends ViewDataBinding {
   public final TextView btnLogin;
   public final LinearLayout contactUs;
   public final EditTextWithSouGouInput etLoginPsw;
   public final EditTextWithSouGouInput etLoginUsername;
   public final ImageView ivCustomer;
   public final ImageView ivDown;
   public final ImageView ivLoginName;
   public final ImageView ivLoginNameClear;
   public final ImageView ivLoginNetSetting;
   public final ImageView ivLoginPsw;
   public final ImageView ivLoginPswClear;
   public final ImageView ivPswVisible;
   public final LinearLayoutCompat llClear;
   @Bindable
   protected LoginViewModel mLoginViewModel;
   public final RelativeLayout rlLogin;
   public final RelativeLayout rlLoginPsw;
   public final RelativeLayout rlLoginUsername;
   public final RelativeLayout rlNetsetting;
   public final RelativeLayout rlSkipLogin;
   public final SVGAImageView svgMainBg;
   public final TextView tvCustomer;
   public final TextView tvInsure;
   public final TextView tvLoginForgetPsw;
   public final TextView tvLoginNetCheck;
   public final TextView tvLoginNetSetting;
   public final TextView tvLogoText;
   public final TextView tvVersion;

   protected ActivityDesktopLoginBinding(Object var1, View var2, int var3, TextView var4, LinearLayout var5, EditTextWithSouGouInput var6, EditTextWithSouGouInput var7, ImageView var8, ImageView var9, ImageView var10, ImageView var11, ImageView var12, ImageView var13, ImageView var14, ImageView var15, LinearLayoutCompat var16, RelativeLayout var17, RelativeLayout var18, RelativeLayout var19, RelativeLayout var20, RelativeLayout var21, SVGAImageView var22, TextView var23, TextView var24, TextView var25, TextView var26, TextView var27, TextView var28, TextView var29) {
      super(var1, var2, var3);
      this.btnLogin = var4;
      this.contactUs = var5;
      this.etLoginPsw = var6;
      this.etLoginUsername = var7;
      this.ivCustomer = var8;
      this.ivDown = var9;
      this.ivLoginName = var10;
      this.ivLoginNameClear = var11;
      this.ivLoginNetSetting = var12;
      this.ivLoginPsw = var13;
      this.ivLoginPswClear = var14;
      this.ivPswVisible = var15;
      this.llClear = var16;
      this.rlLogin = var17;
      this.rlLoginPsw = var18;
      this.rlLoginUsername = var19;
      this.rlNetsetting = var20;
      this.rlSkipLogin = var21;
      this.svgMainBg = var22;
      this.tvCustomer = var23;
      this.tvInsure = var24;
      this.tvLoginForgetPsw = var25;
      this.tvLoginNetCheck = var26;
      this.tvLoginNetSetting = var27;
      this.tvLogoText = var28;
      this.tvVersion = var29;
   }

   public static ActivityDesktopLoginBinding bind(View var0) {
      return bind(var0, DataBindingUtil.getDefaultComponent());
   }

   @Deprecated
   public static ActivityDesktopLoginBinding bind(View var0, Object var1) {
      return (ActivityDesktopLoginBinding)bind(var1, var0, R.layout.activity_desktop_login);
   }

   public static ActivityDesktopLoginBinding inflate(LayoutInflater var0) {
      return inflate(var0, DataBindingUtil.getDefaultComponent());
   }

   public static ActivityDesktopLoginBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2) {
      return inflate(var0, var1, var2, DataBindingUtil.getDefaultComponent());
   }

   @Deprecated
   public static ActivityDesktopLoginBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2, Object var3) {
      return (ActivityDesktopLoginBinding)ViewDataBinding.inflateInternal(var0, R.layout.activity_desktop_login, var1, var2, var3);
   }

   @Deprecated
   public static ActivityDesktopLoginBinding inflate(LayoutInflater var0, Object var1) {
      return (ActivityDesktopLoginBinding)ViewDataBinding.inflateInternal(var0, R.layout.activity_desktop_login, (ViewGroup)null, false, var1);
   }

   public LoginViewModel getLoginViewModel() {
      return this.mLoginViewModel;
   }

   public abstract void setLoginViewModel(LoginViewModel var1);
}
