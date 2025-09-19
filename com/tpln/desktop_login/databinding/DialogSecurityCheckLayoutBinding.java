package com.tpln.desktop_login.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.tpln.desktop_login.R;

public abstract class DialogSecurityCheckLayoutBinding extends ViewDataBinding {
   public final TextView cancel;
   public final TextView des;
   public final TextView ok;
   public final RelativeLayout rlRoot;
   public final TextView title;

   protected DialogSecurityCheckLayoutBinding(Object var1, View var2, int var3, TextView var4, TextView var5, TextView var6, RelativeLayout var7, TextView var8) {
      super(var1, var2, var3);
      this.cancel = var4;
      this.des = var5;
      this.ok = var6;
      this.rlRoot = var7;
      this.title = var8;
   }

   public static DialogSecurityCheckLayoutBinding bind(View var0) {
      return bind(var0, DataBindingUtil.getDefaultComponent());
   }

   @Deprecated
   public static DialogSecurityCheckLayoutBinding bind(View var0, Object var1) {
      return (DialogSecurityCheckLayoutBinding)bind(var1, var0, R.layout.dialog_security_check_layout);
   }

   public static DialogSecurityCheckLayoutBinding inflate(LayoutInflater var0) {
      return inflate(var0, DataBindingUtil.getDefaultComponent());
   }

   public static DialogSecurityCheckLayoutBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2) {
      return inflate(var0, var1, var2, DataBindingUtil.getDefaultComponent());
   }

   @Deprecated
   public static DialogSecurityCheckLayoutBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2, Object var3) {
      return (DialogSecurityCheckLayoutBinding)ViewDataBinding.inflateInternal(var0, R.layout.dialog_security_check_layout, var1, var2, var3);
   }

   @Deprecated
   public static DialogSecurityCheckLayoutBinding inflate(LayoutInflater var0, Object var1) {
      return (DialogSecurityCheckLayoutBinding)ViewDataBinding.inflateInternal(var0, R.layout.dialog_security_check_layout, (ViewGroup)null, false, var1);
   }
}
