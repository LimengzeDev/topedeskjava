package com.tpln.clauncher.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;

public abstract class DialogNotificationBinding extends ViewDataBinding {
   public final ConstraintLayout clMoreNotify;
   public final ImageView ivClose;
   public final ImageView ivNotificationContentLogo;
   public final ImageView ivNotificationLogo;
   public final LinearLayout llCloseExpend;
   public final RecyclerView rvNotify;
   public final TextView tvClose;
   public final TextView tvContentAction;
   public final TextView tvNotificationTime;
   public final TextView tvNotificationTitle;
   public final TextView tvScrollTips;
   public final TextView tvSecondContent;

   protected DialogNotificationBinding(Object var1, View var2, int var3, ConstraintLayout var4, ImageView var5, ImageView var6, ImageView var7, LinearLayout var8, RecyclerView var9, TextView var10, TextView var11, TextView var12, TextView var13, TextView var14, TextView var15) {
      super(var1, var2, var3);
      this.clMoreNotify = var4;
      this.ivClose = var5;
      this.ivNotificationContentLogo = var6;
      this.ivNotificationLogo = var7;
      this.llCloseExpend = var8;
      this.rvNotify = var9;
      this.tvClose = var10;
      this.tvContentAction = var11;
      this.tvNotificationTime = var12;
      this.tvNotificationTitle = var13;
      this.tvScrollTips = var14;
      this.tvSecondContent = var15;
   }

   public static DialogNotificationBinding bind(View var0) {
      return bind(var0, DataBindingUtil.getDefaultComponent());
   }

   @Deprecated
   public static DialogNotificationBinding bind(View var0, Object var1) {
      return (DialogNotificationBinding)bind(var1, var0, 2131492991);
   }

   public static DialogNotificationBinding inflate(LayoutInflater var0) {
      return inflate(var0, DataBindingUtil.getDefaultComponent());
   }

   public static DialogNotificationBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2) {
      return inflate(var0, var1, var2, DataBindingUtil.getDefaultComponent());
   }

   @Deprecated
   public static DialogNotificationBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2, Object var3) {
      return (DialogNotificationBinding)ViewDataBinding.inflateInternal(var0, 2131492991, var1, var2, var3);
   }

   @Deprecated
   public static DialogNotificationBinding inflate(LayoutInflater var0, Object var1) {
      return (DialogNotificationBinding)ViewDataBinding.inflateInternal(var0, 2131492991, (ViewGroup)null, false, var1);
   }
}
