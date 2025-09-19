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
import com.tpln.view.NoShareEditText;
import com.tpln.view.widget.iv.round.RoundImageView;

public abstract class DialogSecurityPhoneCheckLayoutBinding extends ViewDataBinding {
   public final TextView cancel;
   public final TextView des;
   public final NoShareEditText etLoginSecurityCode;
   public final NoShareEditText etLoginSecurityPhoneCode;
   public final NoShareEditText etLoginSecurityPhoneNum;
   public final RoundImageView ivCode;
   public final ImageView ivDesktopClose;
   public final ImageView ivRegisterName;
   public final LinearLayout llPhone;
   public final RelativeLayout rlContent;
   public final TextView title;
   public final TextView tvCheckPhoneNumTips;
   public final TextView tvGetCode;

   protected DialogSecurityPhoneCheckLayoutBinding(Object var1, View var2, int var3, TextView var4, TextView var5, NoShareEditText var6, NoShareEditText var7, NoShareEditText var8, RoundImageView var9, ImageView var10, ImageView var11, LinearLayout var12, RelativeLayout var13, TextView var14, TextView var15, TextView var16) {
      super(var1, var2, var3);
      this.cancel = var4;
      this.des = var5;
      this.etLoginSecurityCode = var6;
      this.etLoginSecurityPhoneCode = var7;
      this.etLoginSecurityPhoneNum = var8;
      this.ivCode = var9;
      this.ivDesktopClose = var10;
      this.ivRegisterName = var11;
      this.llPhone = var12;
      this.rlContent = var13;
      this.title = var14;
      this.tvCheckPhoneNumTips = var15;
      this.tvGetCode = var16;
   }

   public static DialogSecurityPhoneCheckLayoutBinding bind(View var0) {
      return bind(var0, DataBindingUtil.getDefaultComponent());
   }

   @Deprecated
   public static DialogSecurityPhoneCheckLayoutBinding bind(View var0, Object var1) {
      return (DialogSecurityPhoneCheckLayoutBinding)bind(var1, var0, R.layout.dialog_security_phone_check_layout);
   }

   public static DialogSecurityPhoneCheckLayoutBinding inflate(LayoutInflater var0) {
      return inflate(var0, DataBindingUtil.getDefaultComponent());
   }

   public static DialogSecurityPhoneCheckLayoutBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2) {
      return inflate(var0, var1, var2, DataBindingUtil.getDefaultComponent());
   }

   @Deprecated
   public static DialogSecurityPhoneCheckLayoutBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2, Object var3) {
      return (DialogSecurityPhoneCheckLayoutBinding)ViewDataBinding.inflateInternal(var0, R.layout.dialog_security_phone_check_layout, var1, var2, var3);
   }

   @Deprecated
   public static DialogSecurityPhoneCheckLayoutBinding inflate(LayoutInflater var0, Object var1) {
      return (DialogSecurityPhoneCheckLayoutBinding)ViewDataBinding.inflateInternal(var0, R.layout.dialog_security_phone_check_layout, (ViewGroup)null, false, var1);
   }
}
