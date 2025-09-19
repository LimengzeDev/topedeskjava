package com.tpln.clauncher.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;

public abstract class ItemNotificationLayoutBinding extends ViewDataBinding {
   public final ImageView ivNotificationContentLogo;
   public final ImageView ivNotificationLogo;
   public final TextView tvContent;
   public final TextView tvContentAction;
   public final TextView tvNotificationTime;
   public final TextView tvNotificationTitle;

   protected ItemNotificationLayoutBinding(Object var1, View var2, int var3, ImageView var4, ImageView var5, TextView var6, TextView var7, TextView var8, TextView var9) {
      super(var1, var2, var3);
      this.ivNotificationContentLogo = var4;
      this.ivNotificationLogo = var5;
      this.tvContent = var6;
      this.tvContentAction = var7;
      this.tvNotificationTime = var8;
      this.tvNotificationTitle = var9;
   }

   public static ItemNotificationLayoutBinding bind(View var0) {
      return bind(var0, DataBindingUtil.getDefaultComponent());
   }

   @Deprecated
   public static ItemNotificationLayoutBinding bind(View var0, Object var1) {
      return (ItemNotificationLayoutBinding)bind(var1, var0, 2131493059);
   }

   public static ItemNotificationLayoutBinding inflate(LayoutInflater var0) {
      return inflate(var0, DataBindingUtil.getDefaultComponent());
   }

   public static ItemNotificationLayoutBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2) {
      return inflate(var0, var1, var2, DataBindingUtil.getDefaultComponent());
   }

   @Deprecated
   public static ItemNotificationLayoutBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2, Object var3) {
      return (ItemNotificationLayoutBinding)ViewDataBinding.inflateInternal(var0, 2131493059, var1, var2, var3);
   }

   @Deprecated
   public static ItemNotificationLayoutBinding inflate(LayoutInflater var0, Object var1) {
      return (ItemNotificationLayoutBinding)ViewDataBinding.inflateInternal(var0, 2131493059, (ViewGroup)null, false, var1);
   }
}
