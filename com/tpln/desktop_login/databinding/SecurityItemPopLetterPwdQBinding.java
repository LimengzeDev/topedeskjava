package com.tpln.desktop_login.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.tpln.desktop_login.R;

public abstract class SecurityItemPopLetterPwdQBinding extends ViewDataBinding {
   public final TextView tvQDesc;

   protected SecurityItemPopLetterPwdQBinding(Object var1, View var2, int var3, TextView var4) {
      super(var1, var2, var3);
      this.tvQDesc = var4;
   }

   public static SecurityItemPopLetterPwdQBinding bind(View var0) {
      return bind(var0, DataBindingUtil.getDefaultComponent());
   }

   @Deprecated
   public static SecurityItemPopLetterPwdQBinding bind(View var0, Object var1) {
      return (SecurityItemPopLetterPwdQBinding)bind(var1, var0, R.layout.security_item_pop_letter_pwd_q);
   }

   public static SecurityItemPopLetterPwdQBinding inflate(LayoutInflater var0) {
      return inflate(var0, DataBindingUtil.getDefaultComponent());
   }

   public static SecurityItemPopLetterPwdQBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2) {
      return inflate(var0, var1, var2, DataBindingUtil.getDefaultComponent());
   }

   @Deprecated
   public static SecurityItemPopLetterPwdQBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2, Object var3) {
      return (SecurityItemPopLetterPwdQBinding)ViewDataBinding.inflateInternal(var0, R.layout.security_item_pop_letter_pwd_q, var1, var2, var3);
   }

   @Deprecated
   public static SecurityItemPopLetterPwdQBinding inflate(LayoutInflater var0, Object var1) {
      return (SecurityItemPopLetterPwdQBinding)ViewDataBinding.inflateInternal(var0, R.layout.security_item_pop_letter_pwd_q, (ViewGroup)null, false, var1);
   }
}
