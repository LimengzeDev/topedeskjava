package com.tpln.clauncher.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.databinding.Bindable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.github.gzuliyujiang.wheelview.widget.NumberWheelView;

public abstract class DialogTimeSelectBinding extends ViewDataBinding {
   public final ImageView ivSelectTime;
   public final LayoutDialogTitleBinding lTitle;
   @Bindable
   protected Boolean mPositive;
   public final NumberWheelView nwvFirst;
   public final NumberWheelView nwvFourth;
   public final NumberWheelView nwvSecond;
   public final NumberWheelView nwvThird;
   public final TextView tvDate;
   public final TextView tvTips;
   public final TextView tvWarnTips;
   public final View vBg;
   public final View vLine;
   public final View vRect1;
   public final View vRect2;
   public final View vRect3;
   public final View vRect4;

   protected DialogTimeSelectBinding(Object var1, View var2, int var3, ImageView var4, LayoutDialogTitleBinding var5, NumberWheelView var6, NumberWheelView var7, NumberWheelView var8, NumberWheelView var9, TextView var10, TextView var11, TextView var12, View var13, View var14, View var15, View var16, View var17, View var18) {
      super(var1, var2, var3);
      this.ivSelectTime = var4;
      this.lTitle = var5;
      this.nwvFirst = var6;
      this.nwvFourth = var7;
      this.nwvSecond = var8;
      this.nwvThird = var9;
      this.tvDate = var10;
      this.tvTips = var11;
      this.tvWarnTips = var12;
      this.vBg = var13;
      this.vLine = var14;
      this.vRect1 = var15;
      this.vRect2 = var16;
      this.vRect3 = var17;
      this.vRect4 = var18;
   }

   public static DialogTimeSelectBinding bind(View var0) {
      return bind(var0, DataBindingUtil.getDefaultComponent());
   }

   @Deprecated
   public static DialogTimeSelectBinding bind(View var0, Object var1) {
      return (DialogTimeSelectBinding)bind(var1, var0, 2131493003);
   }

   public static DialogTimeSelectBinding inflate(LayoutInflater var0) {
      return inflate(var0, DataBindingUtil.getDefaultComponent());
   }

   public static DialogTimeSelectBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2) {
      return inflate(var0, var1, var2, DataBindingUtil.getDefaultComponent());
   }

   @Deprecated
   public static DialogTimeSelectBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2, Object var3) {
      return (DialogTimeSelectBinding)ViewDataBinding.inflateInternal(var0, 2131493003, var1, var2, var3);
   }

   @Deprecated
   public static DialogTimeSelectBinding inflate(LayoutInflater var0, Object var1) {
      return (DialogTimeSelectBinding)ViewDataBinding.inflateInternal(var0, 2131493003, (ViewGroup)null, false, var1);
   }

   public Boolean getPositive() {
      return this.mPositive;
   }

   public abstract void setPositive(Boolean var1);
}
