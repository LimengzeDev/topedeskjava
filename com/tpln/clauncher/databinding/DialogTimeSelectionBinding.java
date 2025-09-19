package com.tpln.clauncher.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.haibin.calendarview.CalendarView;

public abstract class DialogTimeSelectionBinding extends ViewDataBinding {
   public final CalendarView calendarView;
   public final TextView tvCancel;
   public final TextView tvConfirm;
   public final TextView tvTime;
   public final TextView tvTitle;

   protected DialogTimeSelectionBinding(Object var1, View var2, int var3, CalendarView var4, TextView var5, TextView var6, TextView var7, TextView var8) {
      super(var1, var2, var3);
      this.calendarView = var4;
      this.tvCancel = var5;
      this.tvConfirm = var6;
      this.tvTime = var7;
      this.tvTitle = var8;
   }

   public static DialogTimeSelectionBinding bind(View var0) {
      return bind(var0, DataBindingUtil.getDefaultComponent());
   }

   @Deprecated
   public static DialogTimeSelectionBinding bind(View var0, Object var1) {
      return (DialogTimeSelectionBinding)bind(var1, var0, 2131493004);
   }

   public static DialogTimeSelectionBinding inflate(LayoutInflater var0) {
      return inflate(var0, DataBindingUtil.getDefaultComponent());
   }

   public static DialogTimeSelectionBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2) {
      return inflate(var0, var1, var2, DataBindingUtil.getDefaultComponent());
   }

   @Deprecated
   public static DialogTimeSelectionBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2, Object var3) {
      return (DialogTimeSelectionBinding)ViewDataBinding.inflateInternal(var0, 2131493004, var1, var2, var3);
   }

   @Deprecated
   public static DialogTimeSelectionBinding inflate(LayoutInflater var0, Object var1) {
      return (DialogTimeSelectionBinding)ViewDataBinding.inflateInternal(var0, 2131493004, (ViewGroup)null, false, var1);
   }
}
