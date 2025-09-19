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

public abstract class ItemLoginNameBinding extends ViewDataBinding {
   public final ImageView ivDelete;
   public final LinearLayout llHeaderSettingTitle;
   public final TextView tvLoginName;

   protected ItemLoginNameBinding(Object var1, View var2, int var3, ImageView var4, LinearLayout var5, TextView var6) {
      super(var1, var2, var3);
      this.ivDelete = var4;
      this.llHeaderSettingTitle = var5;
      this.tvLoginName = var6;
   }

   public static ItemLoginNameBinding bind(View var0) {
      return bind(var0, DataBindingUtil.getDefaultComponent());
   }

   @Deprecated
   public static ItemLoginNameBinding bind(View var0, Object var1) {
      return (ItemLoginNameBinding)bind(var1, var0, R.layout.item_login_name);
   }

   public static ItemLoginNameBinding inflate(LayoutInflater var0) {
      return inflate(var0, DataBindingUtil.getDefaultComponent());
   }

   public static ItemLoginNameBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2) {
      return inflate(var0, var1, var2, DataBindingUtil.getDefaultComponent());
   }

   @Deprecated
   public static ItemLoginNameBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2, Object var3) {
      return (ItemLoginNameBinding)ViewDataBinding.inflateInternal(var0, R.layout.item_login_name, var1, var2, var3);
   }

   @Deprecated
   public static ItemLoginNameBinding inflate(LayoutInflater var0, Object var1) {
      return (ItemLoginNameBinding)ViewDataBinding.inflateInternal(var0, R.layout.item_login_name, (ViewGroup)null, false, var1);
   }
}
