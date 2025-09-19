package com.tpln.desktop_login.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.contrarywind.view.WheelView;
import com.tpln.desktop_login.R;

public abstract class ActivityVersionSetBinding extends ViewDataBinding {
   public final ImageView ivBack;
   public final ImageView ivContentBg;
   public final TextView tvNextstep;
   public final View viewAddressBg;
   public final View viewTitleAlert;
   public final View viewTitleTag;
   public final WheelView wvAddress;

   protected ActivityVersionSetBinding(Object var1, View var2, int var3, ImageView var4, ImageView var5, TextView var6, View var7, View var8, View var9, WheelView var10) {
      super(var1, var2, var3);
      this.ivBack = var4;
      this.ivContentBg = var5;
      this.tvNextstep = var6;
      this.viewAddressBg = var7;
      this.viewTitleAlert = var8;
      this.viewTitleTag = var9;
      this.wvAddress = var10;
   }

   public static ActivityVersionSetBinding bind(View var0) {
      return bind(var0, DataBindingUtil.getDefaultComponent());
   }

   @Deprecated
   public static ActivityVersionSetBinding bind(View var0, Object var1) {
      return (ActivityVersionSetBinding)bind(var1, var0, R.layout.activity_version_set);
   }

   public static ActivityVersionSetBinding inflate(LayoutInflater var0) {
      return inflate(var0, DataBindingUtil.getDefaultComponent());
   }

   public static ActivityVersionSetBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2) {
      return inflate(var0, var1, var2, DataBindingUtil.getDefaultComponent());
   }

   @Deprecated
   public static ActivityVersionSetBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2, Object var3) {
      return (ActivityVersionSetBinding)ViewDataBinding.inflateInternal(var0, R.layout.activity_version_set, var1, var2, var3);
   }

   @Deprecated
   public static ActivityVersionSetBinding inflate(LayoutInflater var0, Object var1) {
      return (ActivityVersionSetBinding)ViewDataBinding.inflateInternal(var0, R.layout.activity_version_set, (ViewGroup)null, false, var1);
   }
}
