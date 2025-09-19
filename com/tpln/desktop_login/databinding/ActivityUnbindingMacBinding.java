package com.tpln.desktop_login.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.Group;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.tpln.desktop_login.R;
import com.tpln.view.widget.EditTextWithSouGouInput;

public abstract class ActivityUnbindingMacBinding extends ViewDataBinding {
   public final EditTextWithSouGouInput etPassword;
   public final EditTextWithSouGouInput etPhoneNumber;
   public final Group groupNoBingMac;
   public final Group groupUnBingMac;
   public final AppCompatImageView ivBack;
   public final AppCompatImageView ivNoBingMac;
   public final AppCompatImageView ivPassword;
   public final AppCompatImageView ivPasswordStates;
   public final AppCompatImageView ivPhoneNumber;
   public final AppCompatTextView tvMac;
   public final AppCompatTextView tvMacValue;
   public final AppCompatTextView tvNoBingMacTip;
   public final AppCompatTextView tvSchool;
   public final AppCompatTextView tvSchoolName;
   public final AppCompatTextView tvTitle;
   public final AppCompatTextView tvUnBingMacBtn;
   public final View vHeaderInfoBg;
   public final View vHeaderInfoLine;
   public final View vPasswordBg;
   public final View vPhoneBg;
   public final View vUserInfoBg;

   protected ActivityUnbindingMacBinding(Object var1, View var2, int var3, EditTextWithSouGouInput var4, EditTextWithSouGouInput var5, Group var6, Group var7, AppCompatImageView var8, AppCompatImageView var9, AppCompatImageView var10, AppCompatImageView var11, AppCompatImageView var12, AppCompatTextView var13, AppCompatTextView var14, AppCompatTextView var15, AppCompatTextView var16, AppCompatTextView var17, AppCompatTextView var18, AppCompatTextView var19, View var20, View var21, View var22, View var23, View var24) {
      super(var1, var2, var3);
      this.etPassword = var4;
      this.etPhoneNumber = var5;
      this.groupNoBingMac = var6;
      this.groupUnBingMac = var7;
      this.ivBack = var8;
      this.ivNoBingMac = var9;
      this.ivPassword = var10;
      this.ivPasswordStates = var11;
      this.ivPhoneNumber = var12;
      this.tvMac = var13;
      this.tvMacValue = var14;
      this.tvNoBingMacTip = var15;
      this.tvSchool = var16;
      this.tvSchoolName = var17;
      this.tvTitle = var18;
      this.tvUnBingMacBtn = var19;
      this.vHeaderInfoBg = var20;
      this.vHeaderInfoLine = var21;
      this.vPasswordBg = var22;
      this.vPhoneBg = var23;
      this.vUserInfoBg = var24;
   }

   public static ActivityUnbindingMacBinding bind(View var0) {
      return bind(var0, DataBindingUtil.getDefaultComponent());
   }

   @Deprecated
   public static ActivityUnbindingMacBinding bind(View var0, Object var1) {
      return (ActivityUnbindingMacBinding)bind(var1, var0, R.layout.activity_unbinding_mac);
   }

   public static ActivityUnbindingMacBinding inflate(LayoutInflater var0) {
      return inflate(var0, DataBindingUtil.getDefaultComponent());
   }

   public static ActivityUnbindingMacBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2) {
      return inflate(var0, var1, var2, DataBindingUtil.getDefaultComponent());
   }

   @Deprecated
   public static ActivityUnbindingMacBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2, Object var3) {
      return (ActivityUnbindingMacBinding)ViewDataBinding.inflateInternal(var0, R.layout.activity_unbinding_mac, var1, var2, var3);
   }

   @Deprecated
   public static ActivityUnbindingMacBinding inflate(LayoutInflater var0, Object var1) {
      return (ActivityUnbindingMacBinding)ViewDataBinding.inflateInternal(var0, R.layout.activity_unbinding_mac, (ViewGroup)null, false, var1);
   }
}
