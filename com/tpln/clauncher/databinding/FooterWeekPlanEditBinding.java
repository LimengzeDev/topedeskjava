package com.tpln.clauncher.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Space;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;

public abstract class FooterWeekPlanEditBinding extends ViewDataBinding {
   public final ConstraintLayout clDelete;
   public final ConstraintLayout clPlan;
   public final Group groupArticle;
   public final Group groupExercises;
   public final ImageView ivArticleNoteNum;
   public final ImageView ivArticleReadNum;
   public final ImageView ivDelete;
   public final ImageView ivEdit;
   public final LinearLayout llRoot;
   public final Space spaceRvResource;
   public final TextView tvArticleNoteNum;
   public final TextView tvArticleReadNum;
   public final TextView tvDeleteLabel;
   public final TextView tvEditLabel;
   public final TextView tvExercisesNum;
   public final TextView tvResourceNameArticle;
   public final TextView tvResourceNameExercises;
   public final View viewDeleteClick;
   public final View viewEditClick;
   public final View viewStartArticle;
   public final View viewStartExercises;

   protected FooterWeekPlanEditBinding(Object var1, View var2, int var3, ConstraintLayout var4, ConstraintLayout var5, Group var6, Group var7, ImageView var8, ImageView var9, ImageView var10, ImageView var11, LinearLayout var12, Space var13, TextView var14, TextView var15, TextView var16, TextView var17, TextView var18, TextView var19, TextView var20, View var21, View var22, View var23, View var24) {
      super(var1, var2, var3);
      this.clDelete = var4;
      this.clPlan = var5;
      this.groupArticle = var6;
      this.groupExercises = var7;
      this.ivArticleNoteNum = var8;
      this.ivArticleReadNum = var9;
      this.ivDelete = var10;
      this.ivEdit = var11;
      this.llRoot = var12;
      this.spaceRvResource = var13;
      this.tvArticleNoteNum = var14;
      this.tvArticleReadNum = var15;
      this.tvDeleteLabel = var16;
      this.tvEditLabel = var17;
      this.tvExercisesNum = var18;
      this.tvResourceNameArticle = var19;
      this.tvResourceNameExercises = var20;
      this.viewDeleteClick = var21;
      this.viewEditClick = var22;
      this.viewStartArticle = var23;
      this.viewStartExercises = var24;
   }

   public static FooterWeekPlanEditBinding bind(View var0) {
      return bind(var0, DataBindingUtil.getDefaultComponent());
   }

   @Deprecated
   public static FooterWeekPlanEditBinding bind(View var0, Object var1) {
      return (FooterWeekPlanEditBinding)bind(var1, var0, 2131493018);
   }

   public static FooterWeekPlanEditBinding inflate(LayoutInflater var0) {
      return inflate(var0, DataBindingUtil.getDefaultComponent());
   }

   public static FooterWeekPlanEditBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2) {
      return inflate(var0, var1, var2, DataBindingUtil.getDefaultComponent());
   }

   @Deprecated
   public static FooterWeekPlanEditBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2, Object var3) {
      return (FooterWeekPlanEditBinding)ViewDataBinding.inflateInternal(var0, 2131493018, var1, var2, var3);
   }

   @Deprecated
   public static FooterWeekPlanEditBinding inflate(LayoutInflater var0, Object var1) {
      return (FooterWeekPlanEditBinding)ViewDataBinding.inflateInternal(var0, 2131493018, (ViewGroup)null, false, var1);
   }
}
