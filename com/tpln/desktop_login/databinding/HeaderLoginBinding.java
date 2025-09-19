package com.tpln.desktop_login.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.tpln.desktop_login.R;

public abstract class HeaderLoginBinding extends ViewDataBinding {
   public final ImageView ivLoginBack;
   public final ImageView ivPart;
   public final LinearLayout llHeaderSettingTitle;
   public final TextView tvLoginTitle;

   protected HeaderLoginBinding(Object var1, View var2, int var3, ImageView var4, ImageView var5, LinearLayout var6, TextView var7) {
      super(var1, var2, var3);
      this.ivLoginBack = var4;
      this.ivPart = var5;
      this.llHeaderSettingTitle = var6;
      this.tvLoginTitle = var7;
   }

   public static HeaderLoginBinding bind(View var0) {
      return bind(var0, DataBindingUtil.getDefaultComponent());
   }

   @Deprecated
   public static HeaderLoginBinding bind(View var0, Object var1) {
      return (HeaderLoginBinding)bind(var1, var0, R.layout.header_login);
   }

   public static HeaderLoginBinding inflate(LayoutInflater var0) {
      return inflate(var0, DataBindingUtil.getDefaultComponent());
   }

   public static HeaderLoginBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2) {
      return inflate(var0, var1, var2, DataBindingUtil.getDefaultComponent());
   }

   @Deprecated
   public static HeaderLoginBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2, Object var3) {
      return (HeaderLoginBinding)ViewDataBinding.inflateInternal(var0, R.layout.header_login, var1, var2, var3);
   }

   @Deprecated
   public static HeaderLoginBinding inflate(LayoutInflater var0, Object var1) {
      return (HeaderLoginBinding)ViewDataBinding.inflateInternal(var0, R.layout.header_login, (ViewGroup)null, false, var1);
   }
}
