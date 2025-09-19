package com.tpln.clauncher.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.tpln.view.widget.ShadowLayout;

public abstract class ItemPortraitBinding extends ViewDataBinding {
   public final ConstraintLayout clPlan;
   public final ImageView imgHeader;
   public final ShadowLayout slHeader;

   protected ItemPortraitBinding(Object var1, View var2, int var3, ConstraintLayout var4, ImageView var5, ShadowLayout var6) {
      super(var1, var2, var3);
      this.clPlan = var4;
      this.imgHeader = var5;
      this.slHeader = var6;
   }

   public static ItemPortraitBinding bind(View var0) {
      return bind(var0, DataBindingUtil.getDefaultComponent());
   }

   @Deprecated
   public static ItemPortraitBinding bind(View var0, Object var1) {
      return (ItemPortraitBinding)bind(var1, var0, 2131493065);
   }

   public static ItemPortraitBinding inflate(LayoutInflater var0) {
      return inflate(var0, DataBindingUtil.getDefaultComponent());
   }

   public static ItemPortraitBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2) {
      return inflate(var0, var1, var2, DataBindingUtil.getDefaultComponent());
   }

   @Deprecated
   public static ItemPortraitBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2, Object var3) {
      return (ItemPortraitBinding)ViewDataBinding.inflateInternal(var0, 2131493065, var1, var2, var3);
   }

   @Deprecated
   public static ItemPortraitBinding inflate(LayoutInflater var0, Object var1) {
      return (ItemPortraitBinding)ViewDataBinding.inflateInternal(var0, 2131493065, (ViewGroup)null, false, var1);
   }
}
