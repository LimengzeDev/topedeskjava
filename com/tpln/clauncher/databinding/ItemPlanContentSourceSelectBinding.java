package com.tpln.clauncher.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;

public abstract class ItemPlanContentSourceSelectBinding extends ViewDataBinding {
   public final ConstraintLayout clContent;
   public final EditText etNum;
   public final ImageView ivAdd;
   public final ImageView ivMinum;
   public final ImageView ivSelect;
   public final LinearLayout llEditNum;
   public final LinearLayout llRoot;
   public final TextView tvTitle;

   protected ItemPlanContentSourceSelectBinding(Object var1, View var2, int var3, ConstraintLayout var4, EditText var5, ImageView var6, ImageView var7, ImageView var8, LinearLayout var9, LinearLayout var10, TextView var11) {
      super(var1, var2, var3);
      this.clContent = var4;
      this.etNum = var5;
      this.ivAdd = var6;
      this.ivMinum = var7;
      this.ivSelect = var8;
      this.llEditNum = var9;
      this.llRoot = var10;
      this.tvTitle = var11;
   }

   public static ItemPlanContentSourceSelectBinding bind(View var0) {
      return bind(var0, DataBindingUtil.getDefaultComponent());
   }

   @Deprecated
   public static ItemPlanContentSourceSelectBinding bind(View var0, Object var1) {
      return (ItemPlanContentSourceSelectBinding)bind(var1, var0, 2131493061);
   }

   public static ItemPlanContentSourceSelectBinding inflate(LayoutInflater var0) {
      return inflate(var0, DataBindingUtil.getDefaultComponent());
   }

   public static ItemPlanContentSourceSelectBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2) {
      return inflate(var0, var1, var2, DataBindingUtil.getDefaultComponent());
   }

   @Deprecated
   public static ItemPlanContentSourceSelectBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2, Object var3) {
      return (ItemPlanContentSourceSelectBinding)ViewDataBinding.inflateInternal(var0, 2131493061, var1, var2, var3);
   }

   @Deprecated
   public static ItemPlanContentSourceSelectBinding inflate(LayoutInflater var0, Object var1) {
      return (ItemPlanContentSourceSelectBinding)ViewDataBinding.inflateInternal(var0, 2131493061, (ViewGroup)null, false, var1);
   }
}
