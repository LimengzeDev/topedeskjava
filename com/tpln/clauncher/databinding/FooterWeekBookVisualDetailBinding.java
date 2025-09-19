package com.tpln.clauncher.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;

public abstract class FooterWeekBookVisualDetailBinding extends ViewDataBinding {
   public final ConstraintLayout clBook;
   public final ConstraintLayout clVisual;
   public final ImageView ivBookState;
   public final ImageView ivStateBook;
   public final ImageView ivStateVisual;
   public final ImageView ivVisualState;
   public final TextView tvBookNum;
   public final TextView tvResourceNameBook;
   public final TextView tvResourceNameVisual;
   public final TextView tvVisualNum;
   public final View viewStartBook;
   public final View viewStartVisual;

   protected FooterWeekBookVisualDetailBinding(Object var1, View var2, int var3, ConstraintLayout var4, ConstraintLayout var5, ImageView var6, ImageView var7, ImageView var8, ImageView var9, TextView var10, TextView var11, TextView var12, TextView var13, View var14, View var15) {
      super(var1, var2, var3);
      this.clBook = var4;
      this.clVisual = var5;
      this.ivBookState = var6;
      this.ivStateBook = var7;
      this.ivStateVisual = var8;
      this.ivVisualState = var9;
      this.tvBookNum = var10;
      this.tvResourceNameBook = var11;
      this.tvResourceNameVisual = var12;
      this.tvVisualNum = var13;
      this.viewStartBook = var14;
      this.viewStartVisual = var15;
   }

   public static FooterWeekBookVisualDetailBinding bind(View var0) {
      return bind(var0, DataBindingUtil.getDefaultComponent());
   }

   @Deprecated
   public static FooterWeekBookVisualDetailBinding bind(View var0, Object var1) {
      return (FooterWeekBookVisualDetailBinding)bind(var1, var0, 2131493015);
   }

   public static FooterWeekBookVisualDetailBinding inflate(LayoutInflater var0) {
      return inflate(var0, DataBindingUtil.getDefaultComponent());
   }

   public static FooterWeekBookVisualDetailBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2) {
      return inflate(var0, var1, var2, DataBindingUtil.getDefaultComponent());
   }

   @Deprecated
   public static FooterWeekBookVisualDetailBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2, Object var3) {
      return (FooterWeekBookVisualDetailBinding)ViewDataBinding.inflateInternal(var0, 2131493015, var1, var2, var3);
   }

   @Deprecated
   public static FooterWeekBookVisualDetailBinding inflate(LayoutInflater var0, Object var1) {
      return (FooterWeekBookVisualDetailBinding)ViewDataBinding.inflateInternal(var0, 2131493015, (ViewGroup)null, false, var1);
   }
}
