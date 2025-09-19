package com.tpln.desktop_login.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.tpln.desktop_login.R;

public abstract class ItemUninstallPackageBinding extends ViewDataBinding {
   public final CheckBox cbUninstall;
   public final ConstraintLayout clRoot;
   public final TextView tvAppName;

   protected ItemUninstallPackageBinding(Object var1, View var2, int var3, CheckBox var4, ConstraintLayout var5, TextView var6) {
      super(var1, var2, var3);
      this.cbUninstall = var4;
      this.clRoot = var5;
      this.tvAppName = var6;
   }

   public static ItemUninstallPackageBinding bind(View var0) {
      return bind(var0, DataBindingUtil.getDefaultComponent());
   }

   @Deprecated
   public static ItemUninstallPackageBinding bind(View var0, Object var1) {
      return (ItemUninstallPackageBinding)bind(var1, var0, R.layout.item_uninstall_package);
   }

   public static ItemUninstallPackageBinding inflate(LayoutInflater var0) {
      return inflate(var0, DataBindingUtil.getDefaultComponent());
   }

   public static ItemUninstallPackageBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2) {
      return inflate(var0, var1, var2, DataBindingUtil.getDefaultComponent());
   }

   @Deprecated
   public static ItemUninstallPackageBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2, Object var3) {
      return (ItemUninstallPackageBinding)ViewDataBinding.inflateInternal(var0, R.layout.item_uninstall_package, var1, var2, var3);
   }

   @Deprecated
   public static ItemUninstallPackageBinding inflate(LayoutInflater var0, Object var1) {
      return (ItemUninstallPackageBinding)ViewDataBinding.inflateInternal(var0, R.layout.item_uninstall_package, (ViewGroup)null, false, var1);
   }
}
