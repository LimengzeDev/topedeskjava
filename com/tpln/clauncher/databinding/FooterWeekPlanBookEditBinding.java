package com.tpln.clauncher.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;

public abstract class FooterWeekPlanBookEditBinding extends ViewDataBinding {
   public final ConstraintLayout clDelete;
   public final ConstraintLayout clPlan;
   public final Group groupExercises;
   public final ImageView ivDelete;
   public final ImageView ivEdit;
   public final FrameLayout llRoot;
   public final TextView tvDeleteLabel;
   public final TextView tvEditLabel;
   public final TextView tvExercisesNum;
   public final TextView tvResourceNameExercises;
   public final View viewDeleteClick;
   public final View viewEditClick;
   public final View viewStartExercises;

   protected FooterWeekPlanBookEditBinding(Object var1, View var2, int var3, ConstraintLayout var4, ConstraintLayout var5, Group var6, ImageView var7, ImageView var8, FrameLayout var9, TextView var10, TextView var11, TextView var12, TextView var13, View var14, View var15, View var16) {
      super(var1, var2, var3);
      this.clDelete = var4;
      this.clPlan = var5;
      this.groupExercises = var6;
      this.ivDelete = var7;
      this.ivEdit = var8;
      this.llRoot = var9;
      this.tvDeleteLabel = var10;
      this.tvEditLabel = var11;
      this.tvExercisesNum = var12;
      this.tvResourceNameExercises = var13;
      this.viewDeleteClick = var14;
      this.viewEditClick = var15;
      this.viewStartExercises = var16;
   }

   public static FooterWeekPlanBookEditBinding bind(View var0) {
      return bind(var0, DataBindingUtil.getDefaultComponent());
   }

   @Deprecated
   public static FooterWeekPlanBookEditBinding bind(View var0, Object var1) {
      return (FooterWeekPlanBookEditBinding)bind(var1, var0, 2131493016);
   }

   public static FooterWeekPlanBookEditBinding inflate(LayoutInflater var0) {
      return inflate(var0, DataBindingUtil.getDefaultComponent());
   }

   public static FooterWeekPlanBookEditBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2) {
      return inflate(var0, var1, var2, DataBindingUtil.getDefaultComponent());
   }

   @Deprecated
   public static FooterWeekPlanBookEditBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2, Object var3) {
      return (FooterWeekPlanBookEditBinding)ViewDataBinding.inflateInternal(var0, 2131493016, var1, var2, var3);
   }

   @Deprecated
   public static FooterWeekPlanBookEditBinding inflate(LayoutInflater var0, Object var1) {
      return (FooterWeekPlanBookEditBinding)ViewDataBinding.inflateInternal(var0, 2131493016, (ViewGroup)null, false, var1);
   }
}
