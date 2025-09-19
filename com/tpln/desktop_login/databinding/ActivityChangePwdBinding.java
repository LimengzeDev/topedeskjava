package com.tpln.desktop_login.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.tpln.desktop_login.R;
import com.tpln.view.widget.EditTextWithSouGouInput;
import com.tpln.view.widget.ShadowLayout;

public abstract class ActivityChangePwdBinding extends ViewDataBinding {
   public final ConstraintLayout clRoot;
   public final EditTextWithSouGouInput etLoginForgetPswOld;
   public final EditTextWithSouGouInput etLoginForgetPswOne;
   public final EditTextWithSouGouInput etLoginForgetPswTwo;
   public final ImageView ivBack;
   public final ImageView ivLoginSeePswOld;
   public final ImageView ivLoginSeePswOne;
   public final ImageView ivLoginSeePswTwo;
   public final ImageView ivSetPswClearOld;
   public final ImageView ivSetPswClearOne;
   public final ImageView ivSetPswClearTwo;
   public final ShadowLayout slLayout;
   public final TextView tvLoginSetPswNext;
   public final TextView tvTitle;

   protected ActivityChangePwdBinding(Object var1, View var2, int var3, ConstraintLayout var4, EditTextWithSouGouInput var5, EditTextWithSouGouInput var6, EditTextWithSouGouInput var7, ImageView var8, ImageView var9, ImageView var10, ImageView var11, ImageView var12, ImageView var13, ImageView var14, ShadowLayout var15, TextView var16, TextView var17) {
      super(var1, var2, var3);
      this.clRoot = var4;
      this.etLoginForgetPswOld = var5;
      this.etLoginForgetPswOne = var6;
      this.etLoginForgetPswTwo = var7;
      this.ivBack = var8;
      this.ivLoginSeePswOld = var9;
      this.ivLoginSeePswOne = var10;
      this.ivLoginSeePswTwo = var11;
      this.ivSetPswClearOld = var12;
      this.ivSetPswClearOne = var13;
      this.ivSetPswClearTwo = var14;
      this.slLayout = var15;
      this.tvLoginSetPswNext = var16;
      this.tvTitle = var17;
   }

   public static ActivityChangePwdBinding bind(View var0) {
      return bind(var0, DataBindingUtil.getDefaultComponent());
   }

   @Deprecated
   public static ActivityChangePwdBinding bind(View var0, Object var1) {
      return (ActivityChangePwdBinding)bind(var1, var0, R.layout.activity_change_pwd);
   }

   public static ActivityChangePwdBinding inflate(LayoutInflater var0) {
      return inflate(var0, DataBindingUtil.getDefaultComponent());
   }

   public static ActivityChangePwdBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2) {
      return inflate(var0, var1, var2, DataBindingUtil.getDefaultComponent());
   }

   @Deprecated
   public static ActivityChangePwdBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2, Object var3) {
      return (ActivityChangePwdBinding)ViewDataBinding.inflateInternal(var0, R.layout.activity_change_pwd, var1, var2, var3);
   }

   @Deprecated
   public static ActivityChangePwdBinding inflate(LayoutInflater var0, Object var1) {
      return (ActivityChangePwdBinding)ViewDataBinding.inflateInternal(var0, R.layout.activity_change_pwd, (ViewGroup)null, false, var1);
   }
}
