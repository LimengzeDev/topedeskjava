package com.tpln.clauncher.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.contrarywind.view.WheelView;

public abstract class DialogAllWeekPlanBinding extends ViewDataBinding {
   public final ImageView ivWeekNext;
   public final ImageView ivWeekPrev;
   public final RecyclerView rvWeek;
   public final TextView tvYear;
   public final WheelView wvMonth;

   protected DialogAllWeekPlanBinding(Object var1, View var2, int var3, ImageView var4, ImageView var5, RecyclerView var6, TextView var7, WheelView var8) {
      super(var1, var2, var3);
      this.ivWeekNext = var4;
      this.ivWeekPrev = var5;
      this.rvWeek = var6;
      this.tvYear = var7;
      this.wvMonth = var8;
   }

   public static DialogAllWeekPlanBinding bind(View var0) {
      return bind(var0, DataBindingUtil.getDefaultComponent());
   }

   @Deprecated
   public static DialogAllWeekPlanBinding bind(View var0, Object var1) {
      return (DialogAllWeekPlanBinding)bind(var1, var0, 2131492957);
   }

   public static DialogAllWeekPlanBinding inflate(LayoutInflater var0) {
      return inflate(var0, DataBindingUtil.getDefaultComponent());
   }

   public static DialogAllWeekPlanBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2) {
      return inflate(var0, var1, var2, DataBindingUtil.getDefaultComponent());
   }

   @Deprecated
   public static DialogAllWeekPlanBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2, Object var3) {
      return (DialogAllWeekPlanBinding)ViewDataBinding.inflateInternal(var0, 2131492957, var1, var2, var3);
   }

   @Deprecated
   public static DialogAllWeekPlanBinding inflate(LayoutInflater var0, Object var1) {
      return (DialogAllWeekPlanBinding)ViewDataBinding.inflateInternal(var0, 2131492957, (ViewGroup)null, false, var1);
   }
}
