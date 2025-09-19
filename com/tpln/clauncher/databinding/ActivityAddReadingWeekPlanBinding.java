package com.tpln.clauncher.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;

public abstract class ActivityAddReadingWeekPlanBinding extends ViewDataBinding {
   public final ConstraintLayout clExercises;
   public final EditText etExercisesNum;
   public final EditText etNoteNum;
   public final EditText etReadNum;
   public final EditText etReadTimeHour;
   public final EditText etReadTimeMin;
   public final ImageView ivBack;
   public final ImageView ivExercisesSelect;
   public final ImageView ivNoteNumSelect;
   public final ImageView ivReadNumSelect;
   public final ImageView ivReadTimeSelect;
   public final ImageView ivSure;
   public final LinearLayout llRemindTips;
   public final TextView tvArticleName;
   public final TextView tvExercisesName;
   public final TextView tvExercisesTitle;
   public final TextView tvExercisesUnit;
   public final TextView tvNoRemindTip;
   public final TextView tvNoteNumTitle;
   public final TextView tvNoteNumUnit;
   public final TextView tvReadNumTitle;
   public final TextView tvReadNumUnit;
   public final TextView tvReadTimeTitle;
   public final TextView tvReadTimeUnit;
   public final TextView tvReadTimeUnitH;
   public final TextView tvTime2hour;
   public final TextView tvTime4hour;
   public final TextView tvTime8hour;
   public final TextView tvTitle;
   public final View viewStart;
   public final View viewStartArticle;

   protected ActivityAddReadingWeekPlanBinding(Object var1, View var2, int var3, ConstraintLayout var4, EditText var5, EditText var6, EditText var7, EditText var8, EditText var9, ImageView var10, ImageView var11, ImageView var12, ImageView var13, ImageView var14, ImageView var15, LinearLayout var16, TextView var17, TextView var18, TextView var19, TextView var20, TextView var21, TextView var22, TextView var23, TextView var24, TextView var25, TextView var26, TextView var27, TextView var28, TextView var29, TextView var30, TextView var31, TextView var32, View var33, View var34) {
      super(var1, var2, var3);
      this.clExercises = var4;
      this.etExercisesNum = var5;
      this.etNoteNum = var6;
      this.etReadNum = var7;
      this.etReadTimeHour = var8;
      this.etReadTimeMin = var9;
      this.ivBack = var10;
      this.ivExercisesSelect = var11;
      this.ivNoteNumSelect = var12;
      this.ivReadNumSelect = var13;
      this.ivReadTimeSelect = var14;
      this.ivSure = var15;
      this.llRemindTips = var16;
      this.tvArticleName = var17;
      this.tvExercisesName = var18;
      this.tvExercisesTitle = var19;
      this.tvExercisesUnit = var20;
      this.tvNoRemindTip = var21;
      this.tvNoteNumTitle = var22;
      this.tvNoteNumUnit = var23;
      this.tvReadNumTitle = var24;
      this.tvReadNumUnit = var25;
      this.tvReadTimeTitle = var26;
      this.tvReadTimeUnit = var27;
      this.tvReadTimeUnitH = var28;
      this.tvTime2hour = var29;
      this.tvTime4hour = var30;
      this.tvTime8hour = var31;
      this.tvTitle = var32;
      this.viewStart = var33;
      this.viewStartArticle = var34;
   }

   public static ActivityAddReadingWeekPlanBinding bind(View var0) {
      return bind(var0, DataBindingUtil.getDefaultComponent());
   }

   @Deprecated
   public static ActivityAddReadingWeekPlanBinding bind(View var0, Object var1) {
      return (ActivityAddReadingWeekPlanBinding)bind(var1, var0, 2131492897);
   }

   public static ActivityAddReadingWeekPlanBinding inflate(LayoutInflater var0) {
      return inflate(var0, DataBindingUtil.getDefaultComponent());
   }

   public static ActivityAddReadingWeekPlanBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2) {
      return inflate(var0, var1, var2, DataBindingUtil.getDefaultComponent());
   }

   @Deprecated
   public static ActivityAddReadingWeekPlanBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2, Object var3) {
      return (ActivityAddReadingWeekPlanBinding)ViewDataBinding.inflateInternal(var0, 2131492897, var1, var2, var3);
   }

   @Deprecated
   public static ActivityAddReadingWeekPlanBinding inflate(LayoutInflater var0, Object var1) {
      return (ActivityAddReadingWeekPlanBinding)ViewDataBinding.inflateInternal(var0, 2131492897, (ViewGroup)null, false, var1);
   }
}
