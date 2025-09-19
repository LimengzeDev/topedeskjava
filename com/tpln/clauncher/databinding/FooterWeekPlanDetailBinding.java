package com.tpln.clauncher.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.Space;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;

public abstract class FooterWeekPlanDetailBinding extends ViewDataBinding {
   public final ConstraintLayout clPlan;
   public final Group groupArticle;
   public final Group groupExercises;
   public final ImageView ivArticleNoteNum;
   public final ImageView ivArticleReadNum;
   public final ImageView ivState;
   public final ImageView ivStateArticleNote;
   public final ImageView ivStateArticleRead;
   public final ImageView ivStateExercises;
   public final Space spaceRvResource;
   public final TextView tvArticleNoteNum;
   public final TextView tvArticleReadNum;
   public final TextView tvExercisesNum;
   public final TextView tvResourceNameArticle;
   public final TextView tvResourceNameExercises;
   public final View viewStartArticle;
   public final View viewStartExercises;

   protected FooterWeekPlanDetailBinding(Object var1, View var2, int var3, ConstraintLayout var4, Group var5, Group var6, ImageView var7, ImageView var8, ImageView var9, ImageView var10, ImageView var11, ImageView var12, Space var13, TextView var14, TextView var15, TextView var16, TextView var17, TextView var18, View var19, View var20) {
      super(var1, var2, var3);
      this.clPlan = var4;
      this.groupArticle = var5;
      this.groupExercises = var6;
      this.ivArticleNoteNum = var7;
      this.ivArticleReadNum = var8;
      this.ivState = var9;
      this.ivStateArticleNote = var10;
      this.ivStateArticleRead = var11;
      this.ivStateExercises = var12;
      this.spaceRvResource = var13;
      this.tvArticleNoteNum = var14;
      this.tvArticleReadNum = var15;
      this.tvExercisesNum = var16;
      this.tvResourceNameArticle = var17;
      this.tvResourceNameExercises = var18;
      this.viewStartArticle = var19;
      this.viewStartExercises = var20;
   }

   public static FooterWeekPlanDetailBinding bind(View var0) {
      return bind(var0, DataBindingUtil.getDefaultComponent());
   }

   @Deprecated
   public static FooterWeekPlanDetailBinding bind(View var0, Object var1) {
      return (FooterWeekPlanDetailBinding)bind(var1, var0, 2131493017);
   }

   public static FooterWeekPlanDetailBinding inflate(LayoutInflater var0) {
      return inflate(var0, DataBindingUtil.getDefaultComponent());
   }

   public static FooterWeekPlanDetailBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2) {
      return inflate(var0, var1, var2, DataBindingUtil.getDefaultComponent());
   }

   @Deprecated
   public static FooterWeekPlanDetailBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2, Object var3) {
      return (FooterWeekPlanDetailBinding)ViewDataBinding.inflateInternal(var0, 2131493017, var1, var2, var3);
   }

   @Deprecated
   public static FooterWeekPlanDetailBinding inflate(LayoutInflater var0, Object var1) {
      return (FooterWeekPlanDetailBinding)ViewDataBinding.inflateInternal(var0, 2131493017, (ViewGroup)null, false, var1);
   }
}
