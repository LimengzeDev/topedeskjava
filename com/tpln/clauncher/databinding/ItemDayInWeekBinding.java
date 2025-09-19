package com.tpln.clauncher.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.Bindable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.tpln.clauncher.bean.ChosenDay;

public abstract class ItemDayInWeekBinding extends ViewDataBinding {
   public final ImageView ivSelect;
   public final ConstraintLayout llContent;
   @Bindable
   protected ChosenDay mDay;
   public final TextView tvDayInWeek;
   public final View vLine;

   protected ItemDayInWeekBinding(Object var1, View var2, int var3, ImageView var4, ConstraintLayout var5, TextView var6, View var7) {
      super(var1, var2, var3);
      this.ivSelect = var4;
      this.llContent = var5;
      this.tvDayInWeek = var6;
      this.vLine = var7;
   }

   public static ItemDayInWeekBinding bind(View var0) {
      return bind(var0, DataBindingUtil.getDefaultComponent());
   }

   @Deprecated
   public static ItemDayInWeekBinding bind(View var0, Object var1) {
      return (ItemDayInWeekBinding)bind(var1, var0, 2131493047);
   }

   public static ItemDayInWeekBinding inflate(LayoutInflater var0) {
      return inflate(var0, DataBindingUtil.getDefaultComponent());
   }

   public static ItemDayInWeekBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2) {
      return inflate(var0, var1, var2, DataBindingUtil.getDefaultComponent());
   }

   @Deprecated
   public static ItemDayInWeekBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2, Object var3) {
      return (ItemDayInWeekBinding)ViewDataBinding.inflateInternal(var0, 2131493047, var1, var2, var3);
   }

   @Deprecated
   public static ItemDayInWeekBinding inflate(LayoutInflater var0, Object var1) {
      return (ItemDayInWeekBinding)ViewDataBinding.inflateInternal(var0, 2131493047, (ViewGroup)null, false, var1);
   }

   public ChosenDay getDay() {
      return this.mDay;
   }

   public abstract void setDay(ChosenDay var1);
}
