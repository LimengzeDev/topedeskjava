package com.tpln.clauncher.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.helper.widget.Layer;
import androidx.constraintlayout.widget.Group;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.tpln.clauncher.view.SlideDeleteRecyclerView;

public abstract class LayoutAddWeekPlanTextwinBinding extends ViewDataBinding {
   public final Group groupAddFirst;
   public final Group groupAddFirstTwo;
   public final ImageView ivSubjectFirst;
   public final Layer layerAddFirst;
   public final Layer layerAddFirstRead;
   public final Layer layerAddFirstText;
   public final SlideDeleteRecyclerView rvResourceFirst;
   public final TextView tvAddFirst;
   public final TextView tvAddFirstRead;
   public final TextView tvAddFirstText;
   public final ImageView tvSubjectArrowFirst;
   public final ImageView tvSubjectArrowFirstRead;
   public final ImageView tvSubjectArrowFirstText;
   public final TextView tvSubjectNameFirst;
   public final View viewAddFirst;
   public final View viewAddFirstRead;
   public final View viewAddFirstText;
   public final View viewAddStartFirst;
   public final View viewAddStartFirstRead;
   public final View viewAddStartFirstText;

   protected LayoutAddWeekPlanTextwinBinding(Object var1, View var2, int var3, Group var4, Group var5, ImageView var6, Layer var7, Layer var8, Layer var9, SlideDeleteRecyclerView var10, TextView var11, TextView var12, TextView var13, ImageView var14, ImageView var15, ImageView var16, TextView var17, View var18, View var19, View var20, View var21, View var22, View var23) {
      super(var1, var2, var3);
      this.groupAddFirst = var4;
      this.groupAddFirstTwo = var5;
      this.ivSubjectFirst = var6;
      this.layerAddFirst = var7;
      this.layerAddFirstRead = var8;
      this.layerAddFirstText = var9;
      this.rvResourceFirst = var10;
      this.tvAddFirst = var11;
      this.tvAddFirstRead = var12;
      this.tvAddFirstText = var13;
      this.tvSubjectArrowFirst = var14;
      this.tvSubjectArrowFirstRead = var15;
      this.tvSubjectArrowFirstText = var16;
      this.tvSubjectNameFirst = var17;
      this.viewAddFirst = var18;
      this.viewAddFirstRead = var19;
      this.viewAddFirstText = var20;
      this.viewAddStartFirst = var21;
      this.viewAddStartFirstRead = var22;
      this.viewAddStartFirstText = var23;
   }

   public static LayoutAddWeekPlanTextwinBinding bind(View var0) {
      return bind(var0, DataBindingUtil.getDefaultComponent());
   }

   @Deprecated
   public static LayoutAddWeekPlanTextwinBinding bind(View var0, Object var1) {
      return (LayoutAddWeekPlanTextwinBinding)bind(var1, var0, 2131493081);
   }

   public static LayoutAddWeekPlanTextwinBinding inflate(LayoutInflater var0) {
      return inflate(var0, DataBindingUtil.getDefaultComponent());
   }

   public static LayoutAddWeekPlanTextwinBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2) {
      return inflate(var0, var1, var2, DataBindingUtil.getDefaultComponent());
   }

   @Deprecated
   public static LayoutAddWeekPlanTextwinBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2, Object var3) {
      return (LayoutAddWeekPlanTextwinBinding)ViewDataBinding.inflateInternal(var0, 2131493081, var1, var2, var3);
   }

   @Deprecated
   public static LayoutAddWeekPlanTextwinBinding inflate(LayoutInflater var0, Object var1) {
      return (LayoutAddWeekPlanTextwinBinding)ViewDataBinding.inflateInternal(var0, 2131493081, (ViewGroup)null, false, var1);
   }
}
