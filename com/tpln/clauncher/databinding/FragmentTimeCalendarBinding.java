package com.tpln.clauncher.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.lottie.LottieAnimationView;
import com.tpln.clauncher.view.PieChartView;
import com.tpln.clauncher.view.weekcalendar.view.WeekCalendar;

public abstract class FragmentTimeCalendarBinding extends ViewDataBinding {
   public final LottieAnimationView guideAnimation;
   public final ImageView imgNum;
   public final PieChartView pieChartView;
   public final RecyclerView rclData;
   public final ConstraintLayout rootLayout;
   public final TextView tvDkNum;
   public final TextView tvEmpty;
   public final TextView tvTips;
   public final TextView tvTips2;
   public final WeekCalendar weekCalendar;

   protected FragmentTimeCalendarBinding(Object var1, View var2, int var3, LottieAnimationView var4, ImageView var5, PieChartView var6, RecyclerView var7, ConstraintLayout var8, TextView var9, TextView var10, TextView var11, TextView var12, WeekCalendar var13) {
      super(var1, var2, var3);
      this.guideAnimation = var4;
      this.imgNum = var5;
      this.pieChartView = var6;
      this.rclData = var7;
      this.rootLayout = var8;
      this.tvDkNum = var9;
      this.tvEmpty = var10;
      this.tvTips = var11;
      this.tvTips2 = var12;
      this.weekCalendar = var13;
   }

   public static FragmentTimeCalendarBinding bind(View var0) {
      return bind(var0, DataBindingUtil.getDefaultComponent());
   }

   @Deprecated
   public static FragmentTimeCalendarBinding bind(View var0, Object var1) {
      return (FragmentTimeCalendarBinding)bind(var1, var0, 2131493036);
   }

   public static FragmentTimeCalendarBinding inflate(LayoutInflater var0) {
      return inflate(var0, DataBindingUtil.getDefaultComponent());
   }

   public static FragmentTimeCalendarBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2) {
      return inflate(var0, var1, var2, DataBindingUtil.getDefaultComponent());
   }

   @Deprecated
   public static FragmentTimeCalendarBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2, Object var3) {
      return (FragmentTimeCalendarBinding)ViewDataBinding.inflateInternal(var0, 2131493036, var1, var2, var3);
   }

   @Deprecated
   public static FragmentTimeCalendarBinding inflate(LayoutInflater var0, Object var1) {
      return (FragmentTimeCalendarBinding)ViewDataBinding.inflateInternal(var0, 2131493036, (ViewGroup)null, false, var1);
   }
}
