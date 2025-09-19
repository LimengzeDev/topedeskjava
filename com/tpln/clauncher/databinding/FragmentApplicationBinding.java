package com.tpln.clauncher.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.tabs.TabLayout;

public abstract class FragmentApplicationBinding extends ViewDataBinding {
   public final ConstraintLayout clHeaderContent;
   public final ConstraintLayout clPlan;
   public final ImageView clPlanAdd;
   public final ConstraintLayout cslDailyPlan;
   public final View divider;
   public final Group groupAddPlan;
   public final Group groupWeekPlan;
   public final Group groupWeekPlanChinese;
   public final Group groupWeekPlanCountDown;
   public final Group groupWeekPlanEnglish;
   public final Group groupWeekPlanNew;
   public final ImageView imgHeader;
   public final ImageView imgHeaderBg;
   public final ImageView ivAddPlan;
   public final ImageView ivAddPlanTip;
   public final ImageView ivChineseDone;
   public final ImageView ivChineseIcon;
   public final ImageView ivCommentedModify;
   public final ImageView ivCommentedStatus;
   public final ImageView ivCountDown;
   public final ImageView ivEnglishDone;
   public final ImageView ivEnglishIcon;
   public final ImageView ivPlantContent;
   public final ImageView ivWeekChineseProgressBg;
   public final ImageView ivWeekEnglishProgressBg;
   public final ImageView ivWeekPlan;
   public final ImageView ivWeekPlanBottom;
   public final ImageView ivWeekPlanDone;
   public final RecyclerView rclDailyPlan;
   public final RecyclerView recylerview;
   public final SeekBar seekBarChineseProgress;
   public final SeekBar seekBarEnglishProgress;
   public final TabLayout tabLayoutContainer;
   public final TextView tvAdd;
   public final TextView tvChinese;
   public final TextView tvChineseProgress;
   public final TextView tvCommented;
   public final TextView tvContent;
   public final TextView tvEnglish;
   public final TextView tvEnglishProgress;
   public final TextView tvReCreate;
   public final TextView tvUserName;
   public final TextView tvWeekContent;
   public final TextView tvWeekCountDown;
   public final View vChineseTemp;
   public final View vCountDownLine;
   public final View vLine;
   public final View vTag;

   protected FragmentApplicationBinding(Object var1, View var2, int var3, ConstraintLayout var4, ConstraintLayout var5, ImageView var6, ConstraintLayout var7, View var8, Group var9, Group var10, Group var11, Group var12, Group var13, Group var14, ImageView var15, ImageView var16, ImageView var17, ImageView var18, ImageView var19, ImageView var20, ImageView var21, ImageView var22, ImageView var23, ImageView var24, ImageView var25, ImageView var26, ImageView var27, ImageView var28, ImageView var29, ImageView var30, ImageView var31, RecyclerView var32, RecyclerView var33, SeekBar var34, SeekBar var35, TabLayout var36, TextView var37, TextView var38, TextView var39, TextView var40, TextView var41, TextView var42, TextView var43, TextView var44, TextView var45, TextView var46, TextView var47, View var48, View var49, View var50, View var51) {
      super(var1, var2, var3);
      this.clHeaderContent = var4;
      this.clPlan = var5;
      this.clPlanAdd = var6;
      this.cslDailyPlan = var7;
      this.divider = var8;
      this.groupAddPlan = var9;
      this.groupWeekPlan = var10;
      this.groupWeekPlanChinese = var11;
      this.groupWeekPlanCountDown = var12;
      this.groupWeekPlanEnglish = var13;
      this.groupWeekPlanNew = var14;
      this.imgHeader = var15;
      this.imgHeaderBg = var16;
      this.ivAddPlan = var17;
      this.ivAddPlanTip = var18;
      this.ivChineseDone = var19;
      this.ivChineseIcon = var20;
      this.ivCommentedModify = var21;
      this.ivCommentedStatus = var22;
      this.ivCountDown = var23;
      this.ivEnglishDone = var24;
      this.ivEnglishIcon = var25;
      this.ivPlantContent = var26;
      this.ivWeekChineseProgressBg = var27;
      this.ivWeekEnglishProgressBg = var28;
      this.ivWeekPlan = var29;
      this.ivWeekPlanBottom = var30;
      this.ivWeekPlanDone = var31;
      this.rclDailyPlan = var32;
      this.recylerview = var33;
      this.seekBarChineseProgress = var34;
      this.seekBarEnglishProgress = var35;
      this.tabLayoutContainer = var36;
      this.tvAdd = var37;
      this.tvChinese = var38;
      this.tvChineseProgress = var39;
      this.tvCommented = var40;
      this.tvContent = var41;
      this.tvEnglish = var42;
      this.tvEnglishProgress = var43;
      this.tvReCreate = var44;
      this.tvUserName = var45;
      this.tvWeekContent = var46;
      this.tvWeekCountDown = var47;
      this.vChineseTemp = var48;
      this.vCountDownLine = var49;
      this.vLine = var50;
      this.vTag = var51;
   }

   public static FragmentApplicationBinding bind(View var0) {
      return bind(var0, DataBindingUtil.getDefaultComponent());
   }

   @Deprecated
   public static FragmentApplicationBinding bind(View var0, Object var1) {
      return (FragmentApplicationBinding)bind(var1, var0, 2131493019);
   }

   public static FragmentApplicationBinding inflate(LayoutInflater var0) {
      return inflate(var0, DataBindingUtil.getDefaultComponent());
   }

   public static FragmentApplicationBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2) {
      return inflate(var0, var1, var2, DataBindingUtil.getDefaultComponent());
   }

   @Deprecated
   public static FragmentApplicationBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2, Object var3) {
      return (FragmentApplicationBinding)ViewDataBinding.inflateInternal(var0, 2131493019, var1, var2, var3);
   }

   @Deprecated
   public static FragmentApplicationBinding inflate(LayoutInflater var0, Object var1) {
      return (FragmentApplicationBinding)ViewDataBinding.inflateInternal(var0, 2131493019, (ViewGroup)null, false, var1);
   }
}
