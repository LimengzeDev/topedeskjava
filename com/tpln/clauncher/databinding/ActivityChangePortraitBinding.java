package com.tpln.clauncher.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.Bindable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.tpln.clauncher.viewmodel.PersonCenterViewModel;
import com.tpln.view.widget.ShadowLayout;

public abstract class ActivityChangePortraitBinding extends ViewDataBinding {
   public final FrameLayout btmLayout;
   public final Button btnSure;
   public final ConstraintLayout clRoot;
   public final ImageView imgHeader;
   public final ImageView ivBack;
   @Bindable
   protected PersonCenterViewModel mViewModel;
   public final RecyclerView recylerview;
   public final ShadowLayout slHeader;
   public final TextView tvHeader;
   public final TextView tvTitle;

   protected ActivityChangePortraitBinding(Object var1, View var2, int var3, FrameLayout var4, Button var5, ConstraintLayout var6, ImageView var7, ImageView var8, RecyclerView var9, ShadowLayout var10, TextView var11, TextView var12) {
      super(var1, var2, var3);
      this.btmLayout = var4;
      this.btnSure = var5;
      this.clRoot = var6;
      this.imgHeader = var7;
      this.ivBack = var8;
      this.recylerview = var9;
      this.slHeader = var10;
      this.tvHeader = var11;
      this.tvTitle = var12;
   }

   public static ActivityChangePortraitBinding bind(View var0) {
      return bind(var0, DataBindingUtil.getDefaultComponent());
   }

   @Deprecated
   public static ActivityChangePortraitBinding bind(View var0, Object var1) {
      return (ActivityChangePortraitBinding)bind(var1, var0, 2131492901);
   }

   public static ActivityChangePortraitBinding inflate(LayoutInflater var0) {
      return inflate(var0, DataBindingUtil.getDefaultComponent());
   }

   public static ActivityChangePortraitBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2) {
      return inflate(var0, var1, var2, DataBindingUtil.getDefaultComponent());
   }

   @Deprecated
   public static ActivityChangePortraitBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2, Object var3) {
      return (ActivityChangePortraitBinding)ViewDataBinding.inflateInternal(var0, 2131492901, var1, var2, var3);
   }

   @Deprecated
   public static ActivityChangePortraitBinding inflate(LayoutInflater var0, Object var1) {
      return (ActivityChangePortraitBinding)ViewDataBinding.inflateInternal(var0, 2131492901, (ViewGroup)null, false, var1);
   }

   public PersonCenterViewModel getViewModel() {
      return this.mViewModel;
   }

   public abstract void setViewModel(PersonCenterViewModel var1);
}
