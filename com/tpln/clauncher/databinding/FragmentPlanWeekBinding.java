package com.tpln.clauncher.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.SeekBar;
import android.widget.Space;
import android.widget.TextView;
import androidx.constraintlayout.helper.widget.Layer;
import androidx.constraintlayout.widget.Group;
import androidx.core.widget.NestedScrollView;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;

public abstract class FragmentPlanWeekBinding extends ViewDataBinding {
   public final Group groupRoot;
   public final Group groupSec;
   public final Group groupSubjectProgressFirst;
   public final Group groupSubjectProgressSec;
   public final ImageView ivComment;
   public final ImageView ivCommentStatus;
   public final ImageView ivEmpty;
   public final ImageView ivEmptyAdd;
   public final ImageView ivPlanState;
   public final ImageView ivSubjectEditFirst;
   public final ImageView ivSubjectEditSec;
   public final ImageView ivSubjectFirst;
   public final ImageView ivSubjectProgressFirstBg;
   public final ImageView ivSubjectProgressSecBg;
   public final ImageView ivSubjectReviseFirst;
   public final ImageView ivSubjectReviseSec;
   public final ImageView ivSubjectSec;
   public final ImageView ivWeekNext;
   public final ImageView ivWeekPlanAdd;
   public final ImageView ivWeekPrev;
   public final Layer layerSec;
   public final RecyclerView rvResourceFirst;
   public final RecyclerView rvResourceSec;
   public final SeekBar sbSubjectProgressFirstProgress;
   public final SeekBar sbSubjectProgressSecProgress;
   public final Space spaceRvResourceSec;
   public final NestedScrollView svContent;
   public final TextView tvSubjectNameFirst;
   public final TextView tvSubjectNameSec;
   public final TextView tvSubjectProgressFirst;
   public final TextView tvSubjectProgressFirstProgress;
   public final TextView tvSubjectProgressSec;
   public final TextView tvSubjectProgressSecProgress;
   public final TextView tvWeekNext;
   public final TextView tvWeekPlanDate;
   public final TextView tvWeekPrev;
   public final TextView tvWeekTitle;
   public final View vPlanInfoBg;
   public final View viewPlanDateLeft;
   public final View viewSubjectProgressSec;

   protected FragmentPlanWeekBinding(Object var1, View var2, int var3, Group var4, Group var5, Group var6, Group var7, ImageView var8, ImageView var9, ImageView var10, ImageView var11, ImageView var12, ImageView var13, ImageView var14, ImageView var15, ImageView var16, ImageView var17, ImageView var18, ImageView var19, ImageView var20, ImageView var21, ImageView var22, ImageView var23, Layer var24, RecyclerView var25, RecyclerView var26, SeekBar var27, SeekBar var28, Space var29, NestedScrollView var30, TextView var31, TextView var32, TextView var33, TextView var34, TextView var35, TextView var36, TextView var37, TextView var38, TextView var39, TextView var40, View var41, View var42, View var43) {
      super(var1, var2, var3);
      this.groupRoot = var4;
      this.groupSec = var5;
      this.groupSubjectProgressFirst = var6;
      this.groupSubjectProgressSec = var7;
      this.ivComment = var8;
      this.ivCommentStatus = var9;
      this.ivEmpty = var10;
      this.ivEmptyAdd = var11;
      this.ivPlanState = var12;
      this.ivSubjectEditFirst = var13;
      this.ivSubjectEditSec = var14;
      this.ivSubjectFirst = var15;
      this.ivSubjectProgressFirstBg = var16;
      this.ivSubjectProgressSecBg = var17;
      this.ivSubjectReviseFirst = var18;
      this.ivSubjectReviseSec = var19;
      this.ivSubjectSec = var20;
      this.ivWeekNext = var21;
      this.ivWeekPlanAdd = var22;
      this.ivWeekPrev = var23;
      this.layerSec = var24;
      this.rvResourceFirst = var25;
      this.rvResourceSec = var26;
      this.sbSubjectProgressFirstProgress = var27;
      this.sbSubjectProgressSecProgress = var28;
      this.spaceRvResourceSec = var29;
      this.svContent = var30;
      this.tvSubjectNameFirst = var31;
      this.tvSubjectNameSec = var32;
      this.tvSubjectProgressFirst = var33;
      this.tvSubjectProgressFirstProgress = var34;
      this.tvSubjectProgressSec = var35;
      this.tvSubjectProgressSecProgress = var36;
      this.tvWeekNext = var37;
      this.tvWeekPlanDate = var38;
      this.tvWeekPrev = var39;
      this.tvWeekTitle = var40;
      this.vPlanInfoBg = var41;
      this.viewPlanDateLeft = var42;
      this.viewSubjectProgressSec = var43;
   }

   public static FragmentPlanWeekBinding bind(View var0) {
      return bind(var0, DataBindingUtil.getDefaultComponent());
   }

   @Deprecated
   public static FragmentPlanWeekBinding bind(View var0, Object var1) {
      return (FragmentPlanWeekBinding)bind(var1, var0, 2131493030);
   }

   public static FragmentPlanWeekBinding inflate(LayoutInflater var0) {
      return inflate(var0, DataBindingUtil.getDefaultComponent());
   }

   public static FragmentPlanWeekBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2) {
      return inflate(var0, var1, var2, DataBindingUtil.getDefaultComponent());
   }

   @Deprecated
   public static FragmentPlanWeekBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2, Object var3) {
      return (FragmentPlanWeekBinding)ViewDataBinding.inflateInternal(var0, 2131493030, var1, var2, var3);
   }

   @Deprecated
   public static FragmentPlanWeekBinding inflate(LayoutInflater var0, Object var1) {
      return (FragmentPlanWeekBinding)ViewDataBinding.inflateInternal(var0, 2131493030, (ViewGroup)null, false, var1);
   }
}
