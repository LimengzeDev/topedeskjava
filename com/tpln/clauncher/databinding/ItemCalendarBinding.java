package com.tpln.clauncher.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;

public abstract class ItemCalendarBinding extends ViewDataBinding {
   public final LinearLayout llBg;
   public final LinearLayout llContent;
   public final TextView tvCalendarDay;
   public final TextView tvCalendarWeek;
   public final TextView tvMonth;

   protected ItemCalendarBinding(Object var1, View var2, int var3, LinearLayout var4, LinearLayout var5, TextView var6, TextView var7, TextView var8) {
      super(var1, var2, var3);
      this.llBg = var4;
      this.llContent = var5;
      this.tvCalendarDay = var6;
      this.tvCalendarWeek = var7;
      this.tvMonth = var8;
   }

   public static ItemCalendarBinding bind(View var0) {
      return bind(var0, DataBindingUtil.getDefaultComponent());
   }

   @Deprecated
   public static ItemCalendarBinding bind(View var0, Object var1) {
      return (ItemCalendarBinding)bind(var1, var0, 2131493043);
   }

   public static ItemCalendarBinding inflate(LayoutInflater var0) {
      return inflate(var0, DataBindingUtil.getDefaultComponent());
   }

   public static ItemCalendarBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2) {
      return inflate(var0, var1, var2, DataBindingUtil.getDefaultComponent());
   }

   @Deprecated
   public static ItemCalendarBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2, Object var3) {
      return (ItemCalendarBinding)ViewDataBinding.inflateInternal(var0, 2131493043, var1, var2, var3);
   }

   @Deprecated
   public static ItemCalendarBinding inflate(LayoutInflater var0, Object var1) {
      return (ItemCalendarBinding)ViewDataBinding.inflateInternal(var0, 2131493043, (ViewGroup)null, false, var1);
   }
}
