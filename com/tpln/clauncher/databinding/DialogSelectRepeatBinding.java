package com.tpln.clauncher.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;

public abstract class DialogSelectRepeatBinding extends ViewDataBinding {
   public final LayoutDialogTitleBinding lTitle;
   public final RecyclerView rvWeek;
   public final TextView tvNoRepeat;
   public final TextView tvRepeatEachDay;
   public final TextView tvRepeatWeekend;
   public final View vBg;
   public final View vLine;

   protected DialogSelectRepeatBinding(Object var1, View var2, int var3, LayoutDialogTitleBinding var4, RecyclerView var5, TextView var6, TextView var7, TextView var8, View var9, View var10) {
      super(var1, var2, var3);
      this.lTitle = var4;
      this.rvWeek = var5;
      this.tvNoRepeat = var6;
      this.tvRepeatEachDay = var7;
      this.tvRepeatWeekend = var8;
      this.vBg = var9;
      this.vLine = var10;
   }

   public static DialogSelectRepeatBinding bind(View var0) {
      return bind(var0, DataBindingUtil.getDefaultComponent());
   }

   @Deprecated
   public static DialogSelectRepeatBinding bind(View var0, Object var1) {
      return (DialogSelectRepeatBinding)bind(var1, var0, 2131493002);
   }

   public static DialogSelectRepeatBinding inflate(LayoutInflater var0) {
      return inflate(var0, DataBindingUtil.getDefaultComponent());
   }

   public static DialogSelectRepeatBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2) {
      return inflate(var0, var1, var2, DataBindingUtil.getDefaultComponent());
   }

   @Deprecated
   public static DialogSelectRepeatBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2, Object var3) {
      return (DialogSelectRepeatBinding)ViewDataBinding.inflateInternal(var0, 2131493002, var1, var2, var3);
   }

   @Deprecated
   public static DialogSelectRepeatBinding inflate(LayoutInflater var0, Object var1) {
      return (DialogSelectRepeatBinding)ViewDataBinding.inflateInternal(var0, 2131493002, (ViewGroup)null, false, var1);
   }
}
