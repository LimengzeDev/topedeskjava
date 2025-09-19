package com.tpln.desktop_login.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.tpln.desktop_login.R;

public abstract class ActivityUninstallBinding extends ViewDataBinding {
   public final Button btnSure;
   public final ImageView ivBack;
   public final RecyclerView rvPackage;
   public final TextView tvTitle;
   public final View vSwitch;

   protected ActivityUninstallBinding(Object var1, View var2, int var3, Button var4, ImageView var5, RecyclerView var6, TextView var7, View var8) {
      super(var1, var2, var3);
      this.btnSure = var4;
      this.ivBack = var5;
      this.rvPackage = var6;
      this.tvTitle = var7;
      this.vSwitch = var8;
   }

   public static ActivityUninstallBinding bind(View var0) {
      return bind(var0, DataBindingUtil.getDefaultComponent());
   }

   @Deprecated
   public static ActivityUninstallBinding bind(View var0, Object var1) {
      return (ActivityUninstallBinding)bind(var1, var0, R.layout.activity_uninstall);
   }

   public static ActivityUninstallBinding inflate(LayoutInflater var0) {
      return inflate(var0, DataBindingUtil.getDefaultComponent());
   }

   public static ActivityUninstallBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2) {
      return inflate(var0, var1, var2, DataBindingUtil.getDefaultComponent());
   }

   @Deprecated
   public static ActivityUninstallBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2, Object var3) {
      return (ActivityUninstallBinding)ViewDataBinding.inflateInternal(var0, R.layout.activity_uninstall, var1, var2, var3);
   }

   @Deprecated
   public static ActivityUninstallBinding inflate(LayoutInflater var0, Object var1) {
      return (ActivityUninstallBinding)ViewDataBinding.inflateInternal(var0, R.layout.activity_uninstall, (ViewGroup)null, false, var1);
   }
}
