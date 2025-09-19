package com.tpln.desktop_login.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.tpln.desktop_login.R;
import com.tpln.view.widget.EditTextWithSouGouInput;

public abstract class ActivityRegisterBinding extends ViewDataBinding {
   public final TextView btnRegister;
   public final EditTextWithSouGouInput etRegisterCode;
   public final EditTextWithSouGouInput etRegisterPhone;
   public final EditTextWithSouGouInput etRegisterPsw;
   public final EditTextWithSouGouInput etRegisterPswCheck;
   public final EditTextWithSouGouInput etRegisterUsername;
   public final ImageView ivLoginBack;
   public final ImageView ivRegisterName;
   public final ImageView ivRegisterPsw;
   public final ImageView ivRegisterPswCheck;
   public final ImageView ivRegisterUsername;
   public final LinearLayout llContainer;
   public final LinearLayout llPhone;
   public final LinearLayout llRoot;
   public final RelativeLayout rlRegisterCode;
   public final RelativeLayout rlRegisterName;
   public final RelativeLayout rlRegisterPsw;
   public final RelativeLayout rlRegisterPswCheck;
   public final RelativeLayout rlRegisterUsername;
   public final ScrollView scrollView;
   public final TextView tvRegisterGetCode;
   public final TextView tvRegisterPswTips;

   protected ActivityRegisterBinding(Object var1, View var2, int var3, TextView var4, EditTextWithSouGouInput var5, EditTextWithSouGouInput var6, EditTextWithSouGouInput var7, EditTextWithSouGouInput var8, EditTextWithSouGouInput var9, ImageView var10, ImageView var11, ImageView var12, ImageView var13, ImageView var14, LinearLayout var15, LinearLayout var16, LinearLayout var17, RelativeLayout var18, RelativeLayout var19, RelativeLayout var20, RelativeLayout var21, RelativeLayout var22, ScrollView var23, TextView var24, TextView var25) {
      super(var1, var2, var3);
      this.btnRegister = var4;
      this.etRegisterCode = var5;
      this.etRegisterPhone = var6;
      this.etRegisterPsw = var7;
      this.etRegisterPswCheck = var8;
      this.etRegisterUsername = var9;
      this.ivLoginBack = var10;
      this.ivRegisterName = var11;
      this.ivRegisterPsw = var12;
      this.ivRegisterPswCheck = var13;
      this.ivRegisterUsername = var14;
      this.llContainer = var15;
      this.llPhone = var16;
      this.llRoot = var17;
      this.rlRegisterCode = var18;
      this.rlRegisterName = var19;
      this.rlRegisterPsw = var20;
      this.rlRegisterPswCheck = var21;
      this.rlRegisterUsername = var22;
      this.scrollView = var23;
      this.tvRegisterGetCode = var24;
      this.tvRegisterPswTips = var25;
   }

   public static ActivityRegisterBinding bind(View var0) {
      return bind(var0, DataBindingUtil.getDefaultComponent());
   }

   @Deprecated
   public static ActivityRegisterBinding bind(View var0, Object var1) {
      return (ActivityRegisterBinding)bind(var1, var0, R.layout.activity_register);
   }

   public static ActivityRegisterBinding inflate(LayoutInflater var0) {
      return inflate(var0, DataBindingUtil.getDefaultComponent());
   }

   public static ActivityRegisterBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2) {
      return inflate(var0, var1, var2, DataBindingUtil.getDefaultComponent());
   }

   @Deprecated
   public static ActivityRegisterBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2, Object var3) {
      return (ActivityRegisterBinding)ViewDataBinding.inflateInternal(var0, R.layout.activity_register, var1, var2, var3);
   }

   @Deprecated
   public static ActivityRegisterBinding inflate(LayoutInflater var0, Object var1) {
      return (ActivityRegisterBinding)ViewDataBinding.inflateInternal(var0, R.layout.activity_register, (ViewGroup)null, false, var1);
   }
}
