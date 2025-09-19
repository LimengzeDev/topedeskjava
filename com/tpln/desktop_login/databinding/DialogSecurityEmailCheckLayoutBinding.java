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

public abstract class DialogSecurityEmailCheckLayoutBinding extends ViewDataBinding {
   public final TextView cancel;
   public final TextView des;
   public final NoShareEditText etLoginSecurityCode;
   public final NoShareEditText etLoginSecurityPhoneCode;
   public final NoShareEditText etLoginSecurityPhoneNum;
   public final RoundImageView ivCode;
   public final ImageView ivDesktopClose;
   public final LinearLayout llPhone;
   public final RelativeLayout rlContent;
   public final TextView title;
   public final TextView tvCheckPhoneNumTips;
   public final TextView tvGetCode;

   protected DialogSecurityEmailCheckLayoutBinding(Object var1, View var2, int var3, TextView var4, TextView var5, NoShareEditText var6, NoShareEditText var7, NoShareEditText var8, RoundImageView var9, ImageView var10, LinearLayout var11, RelativeLayout var12, TextView var13, TextView var14, TextView var15) {
      super(var1, var2, var3);
      this.cancel = var4;
      this.des = var5;
      this.etLoginSecurityCode = var6;
      this.etLoginSecurityPhoneCode = var7;
      this.etLoginSecurityPhoneNum = var8;
      this.ivCode = var9;
      this.ivDesktopClose = var10;
      this.llPhone = var11;
      this.rlContent = var12;
      this.title = var13;
      this.tvCheckPhoneNumTips = var14;
      this.tvGetCode = var15;
   }

   public static DialogSecurityEmailCheckLayoutBinding bind(View var0) {
      return bind(var0, DataBindingUtil.getDefaultComponent());
   }

   @Deprecated
   public static DialogSecurityEmailCheckLayoutBinding bind(View var0, Object var1) {
      return (DialogSecurityEmailCheckLayoutBinding)bind(var1, var0, R.layout.dialog_security_email_check_layout);
   }

   public static DialogSecurityEmailCheckLayoutBinding inflate(LayoutInflater var0) {
      return inflate(var0, DataBindingUtil.getDefaultComponent());
   }

   public static DialogSecurityEmailCheckLayoutBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2) {
      return inflate(var0, var1, var2, DataBindingUtil.getDefaultComponent());
   }

   @Deprecated
   public static DialogSecurityEmailCheckLayoutBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2, Object var3) {
      return (DialogSecurityEmailCheckLayoutBinding)ViewDataBinding.inflateInternal(var0, R.layout.dialog_security_email_check_layout, var1, var2, var3);
   }

   @Deprecated
   public static DialogSecurityEmailCheckLayoutBinding inflate(LayoutInflater var0, Object var1) {
      return (DialogSecurityEmailCheckLayoutBinding)ViewDataBinding.inflateInternal(var0, R.layout.dialog_security_email_check_layout, (ViewGroup)null, false, var1);
   }
}
