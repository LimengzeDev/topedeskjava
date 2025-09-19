package com.tpln.clauncher.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;

public abstract class ItemPlantContentAdjustBinding extends ViewDataBinding {
   public final EditText etNum;
   public final ImageView ivAdd;
   public final ImageView ivMinum;
   public final LinearLayout llEditNum;
   public final TextView tvContent;

   protected ItemPlantContentAdjustBinding(Object var1, View var2, int var3, EditText var4, ImageView var5, ImageView var6, LinearLayout var7, TextView var8) {
      super(var1, var2, var3);
      this.etNum = var4;
      this.ivAdd = var5;
      this.ivMinum = var6;
      this.llEditNum = var7;
      this.tvContent = var8;
   }

   public static ItemPlantContentAdjustBinding bind(View var0) {
      return bind(var0, DataBindingUtil.getDefaultComponent());
   }

   @Deprecated
   public static ItemPlantContentAdjustBinding bind(View var0, Object var1) {
      return (ItemPlantContentAdjustBinding)bind(var1, var0, 2131493064);
   }

   public static ItemPlantContentAdjustBinding inflate(LayoutInflater var0) {
      return inflate(var0, DataBindingUtil.getDefaultComponent());
   }

   public static ItemPlantContentAdjustBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2) {
      return inflate(var0, var1, var2, DataBindingUtil.getDefaultComponent());
   }

   @Deprecated
   public static ItemPlantContentAdjustBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2, Object var3) {
      return (ItemPlantContentAdjustBinding)ViewDataBinding.inflateInternal(var0, 2131493064, var1, var2, var3);
   }

   @Deprecated
   public static ItemPlantContentAdjustBinding inflate(LayoutInflater var0, Object var1) {
      return (ItemPlantContentAdjustBinding)ViewDataBinding.inflateInternal(var0, 2131493064, (ViewGroup)null, false, var1);
   }
}
