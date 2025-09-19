package com.tpln.desktop_login.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.tpln.desktop_login.R;

public abstract class FragmentSetPasswordSuccessBinding extends ViewDataBinding {
   public final TextView tvLoginSetSuccess;

   protected FragmentSetPasswordSuccessBinding(Object var1, View var2, int var3, TextView var4) {
      super(var1, var2, var3);
      this.tvLoginSetSuccess = var4;
   }

   public static FragmentSetPasswordSuccessBinding bind(View var0) {
      return bind(var0, DataBindingUtil.getDefaultComponent());
   }

   @Deprecated
   public static FragmentSetPasswordSuccessBinding bind(View var0, Object var1) {
      return (FragmentSetPasswordSuccessBinding)bind(var1, var0, R.layout.fragment_set_password_success);
   }

   public static FragmentSetPasswordSuccessBinding inflate(LayoutInflater var0) {
      return inflate(var0, DataBindingUtil.getDefaultComponent());
   }

   public static FragmentSetPasswordSuccessBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2) {
      return inflate(var0, var1, var2, DataBindingUtil.getDefaultComponent());
   }

   @Deprecated
   public static FragmentSetPasswordSuccessBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2, Object var3) {
      return (FragmentSetPasswordSuccessBinding)ViewDataBinding.inflateInternal(var0, R.layout.fragment_set_password_success, var1, var2, var3);
   }

   @Deprecated
   public static FragmentSetPasswordSuccessBinding inflate(LayoutInflater var0, Object var1) {
      return (FragmentSetPasswordSuccessBinding)ViewDataBinding.inflateInternal(var0, R.layout.fragment_set_password_success, (ViewGroup)null, false, var1);
   }
}
