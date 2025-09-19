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

public abstract class ActivitySetPrimaryPwdBinding extends ViewDataBinding {
   public final EditTextWithSouGouInput etLoginForgetPswOne;
   public final EditTextWithSouGouInput etLoginForgetPswTwo;
   public final ImageView ivBack;
   public final ImageView ivLoginSeePswOne;
   public final ImageView ivLoginSeePswTwo;
   public final ImageView ivPsw;
   public final ImageView ivPswTwo;
   public final ImageView ivSetPswClearOne;
   public final ImageView ivSetPswClearTwo;
   public final RelativeLayout layoutControl;
   public final LinearLayout llContent;
   public final LinearLayout llContentBg;
   public final RelativeLayout rlContent;
   public final RelativeLayout rlNewPwd;
   public final RelativeLayout rlPwd;
   public final RelativeLayout rlTitle;
   public final TextView tvDes;
   public final TextView tvLoginSetPswCancel;
   public final TextView tvLoginSetPswNext;
   public final TextView tvPwsTips;
   public final TextView tvTitle;
   public final View vLine;

   protected ActivitySetPrimaryPwdBinding(Object var1, View var2, int var3, EditTextWithSouGouInput var4, EditTextWithSouGouInput var5, ImageView var6, ImageView var7, ImageView var8, ImageView var9, ImageView var10, ImageView var11, ImageView var12, RelativeLayout var13, LinearLayout var14, LinearLayout var15, RelativeLayout var16, RelativeLayout var17, RelativeLayout var18, RelativeLayout var19, TextView var20, TextView var21, TextView var22, TextView var23, TextView var24, View var25) {
      super(var1, var2, var3);
      this.etLoginForgetPswOne = var4;
      this.etLoginForgetPswTwo = var5;
      this.ivBack = var6;
      this.ivLoginSeePswOne = var7;
      this.ivLoginSeePswTwo = var8;
      this.ivPsw = var9;
      this.ivPswTwo = var10;
      this.ivSetPswClearOne = var11;
      this.ivSetPswClearTwo = var12;
      this.layoutControl = var13;
      this.llContent = var14;
      this.llContentBg = var15;
      this.rlContent = var16;
      this.rlNewPwd = var17;
      this.rlPwd = var18;
      this.rlTitle = var19;
      this.tvDes = var20;
      this.tvLoginSetPswCancel = var21;
      this.tvLoginSetPswNext = var22;
      this.tvPwsTips = var23;
      this.tvTitle = var24;
      this.vLine = var25;
   }

   public static ActivitySetPrimaryPwdBinding bind(View var0) {
      return bind(var0, DataBindingUtil.getDefaultComponent());
   }

   @Deprecated
   public static ActivitySetPrimaryPwdBinding bind(View var0, Object var1) {
      return (ActivitySetPrimaryPwdBinding)bind(var1, var0, R.layout.activity_set_primary_pwd);
   }

   public static ActivitySetPrimaryPwdBinding inflate(LayoutInflater var0) {
      return inflate(var0, DataBindingUtil.getDefaultComponent());
   }

   public static ActivitySetPrimaryPwdBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2) {
      return inflate(var0, var1, var2, DataBindingUtil.getDefaultComponent());
   }

   @Deprecated
   public static ActivitySetPrimaryPwdBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2, Object var3) {
      return (ActivitySetPrimaryPwdBinding)ViewDataBinding.inflateInternal(var0, R.layout.activity_set_primary_pwd, var1, var2, var3);
   }

   @Deprecated
   public static ActivitySetPrimaryPwdBinding inflate(LayoutInflater var0, Object var1) {
      return (ActivitySetPrimaryPwdBinding)ViewDataBinding.inflateInternal(var0, R.layout.activity_set_primary_pwd, (ViewGroup)null, false, var1);
   }
}
