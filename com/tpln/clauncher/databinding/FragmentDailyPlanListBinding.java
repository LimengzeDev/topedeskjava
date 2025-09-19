package com.tpln.clauncher.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.ImageView;
import androidx.databinding.Bindable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.tpln.clauncher.view.DailyPlanListView;
import com.tpln.clauncher.view.weekcalendar.view.WeekCalendar;
import com.tpln.clauncher.viewmodel.DailyPlanViewModel;

public abstract class FragmentDailyPlanListBinding extends ViewDataBinding {
   public final CheckBox cbAll;
   public final DailyPlanListView dailyPlanListView;
   public final ImageView imgClockIn;
   public final ImageView imgClockInCommit;
   @Bindable
   protected DailyPlanViewModel mViewModel;
   public final WeekCalendar weekCalendar;

   protected FragmentDailyPlanListBinding(Object var1, View var2, int var3, CheckBox var4, DailyPlanListView var5, ImageView var6, ImageView var7, WeekCalendar var8) {
      super(var1, var2, var3);
      this.cbAll = var4;
      this.dailyPlanListView = var5;
      this.imgClockIn = var6;
      this.imgClockInCommit = var7;
      this.weekCalendar = var8;
   }

   public static FragmentDailyPlanListBinding bind(View var0) {
      return bind(var0, DataBindingUtil.getDefaultComponent());
   }

   @Deprecated
   public static FragmentDailyPlanListBinding bind(View var0, Object var1) {
      return (FragmentDailyPlanListBinding)bind(var1, var0, 2131493025);
   }

   public static FragmentDailyPlanListBinding inflate(LayoutInflater var0) {
      return inflate(var0, DataBindingUtil.getDefaultComponent());
   }

   public static FragmentDailyPlanListBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2) {
      return inflate(var0, var1, var2, DataBindingUtil.getDefaultComponent());
   }

   @Deprecated
   public static FragmentDailyPlanListBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2, Object var3) {
      return (FragmentDailyPlanListBinding)ViewDataBinding.inflateInternal(var0, 2131493025, var1, var2, var3);
   }

   @Deprecated
   public static FragmentDailyPlanListBinding inflate(LayoutInflater var0, Object var1) {
      return (FragmentDailyPlanListBinding)ViewDataBinding.inflateInternal(var0, 2131493025, (ViewGroup)null, false, var1);
   }

   public DailyPlanViewModel getViewModel() {
      return this.mViewModel;
   }

   public abstract void setViewModel(DailyPlanViewModel var1);
}
