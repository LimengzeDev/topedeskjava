package com.tpln.desktop_login.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.tpln.desktop_login.R;

public abstract class ActivityForgetPassWordBinding extends ViewDataBinding {
   public final FrameLayout flLoginContainer;

   protected ActivityForgetPassWordBinding(Object var1, View var2, int var3, FrameLayout var4) {
      super(var1, var2, var3);
      this.flLoginContainer = var4;
   }

   public static ActivityForgetPassWordBinding bind(View var0) {
      return bind(var0, DataBindingUtil.getDefaultComponent());
   }

   @Deprecated
   public static ActivityForgetPassWordBinding bind(View var0, Object var1) {
      return (ActivityForgetPassWordBinding)bind(var1, var0, R.layout.activity_forget_pass_word);
   }

   public static ActivityForgetPassWordBinding inflate(LayoutInflater var0) {
      return inflate(var0, DataBindingUtil.getDefaultComponent());
   }

   public static ActivityForgetPassWordBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2) {
      return inflate(var0, var1, var2, DataBindingUtil.getDefaultComponent());
   }

   @Deprecated
   public static ActivityForgetPassWordBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2, Object var3) {
      return (ActivityForgetPassWordBinding)ViewDataBinding.inflateInternal(var0, R.layout.activity_forget_pass_word, var1, var2, var3);
   }

   @Deprecated
   public static ActivityForgetPassWordBinding inflate(LayoutInflater var0, Object var1) {
      return (ActivityForgetPassWordBinding)ViewDataBinding.inflateInternal(var0, R.layout.activity_forget_pass_word, (ViewGroup)null, false, var1);
   }
}
