package com.tpln.clauncher.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Space;
import android.widget.TextView;
import androidx.constraintlayout.helper.widget.Layer;
import androidx.constraintlayout.widget.Group;
import androidx.core.widget.NestedScrollView;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;

public abstract class ActivityAddWeekPlanBinding extends ViewDataBinding {
   public final FrameLayout flSelectModule;
   public final Group groupDate;
   public final Group groupDateSelect;
   public final Group groupPlanAlert;
   public final ImageView ivBack;
   public final ImageView ivComment;
   public final ImageView ivCommentStatus;
   public final ImageView ivNoteRemindTip;
   public final ImageView ivPlanAlert;
   public final ImageView ivPlanDate;
   public final ImageView ivPlanDateArrow;
   public final ImageView ivPlanDateCp;
   public final ImageView ivSure;
   public final Layer layerPlanAlert;
   public final Layer layerPlanDate;
   public final Layer layerPlanDateCp;
   public final Layer layerPlanDateSelect;
   public final LinearLayout llPlanContent;
   public final NestedScrollView nsvRoot;
   public final Space spaceEnd;
   public final Space spaceStart;
   public final TextView tvNoteRemind;
   public final TextView tvPlanAlert;
   public final TextView tvPlanAlertClose;
   public final TextView tvPlanDateEnd;
   public final TextView tvPlanDateEndLabel;
   public final TextView tvPlanDateLabel;
   public final TextView tvPlanDateLabelCp;
   public final TextView tvPlanDateSelect;
   public final TextView tvPlanDateStart;
   public final TextView tvPlanDateStartLabel;
   public final TextView tvTitle;
   public final View viewDateClick;
   public final View viewDateNewClick;
   public final View viewPlanDateLine;

   protected ActivityAddWeekPlanBinding(Object var1, View var2, int var3, FrameLayout var4, Group var5, Group var6, Group var7, ImageView var8, ImageView var9, ImageView var10, ImageView var11, ImageView var12, ImageView var13, ImageView var14, ImageView var15, ImageView var16, Layer var17, Layer var18, Layer var19, Layer var20, LinearLayout var21, NestedScrollView var22, Space var23, Space var24, TextView var25, TextView var26, TextView var27, TextView var28, TextView var29, TextView var30, TextView var31, TextView var32, TextView var33, TextView var34, TextView var35, View var36, View var37, View var38) {
      super(var1, var2, var3);
      this.flSelectModule = var4;
      this.groupDate = var5;
      this.groupDateSelect = var6;
      this.groupPlanAlert = var7;
      this.ivBack = var8;
      this.ivComment = var9;
      this.ivCommentStatus = var10;
      this.ivNoteRemindTip = var11;
      this.ivPlanAlert = var12;
      this.ivPlanDate = var13;
      this.ivPlanDateArrow = var14;
      this.ivPlanDateCp = var15;
      this.ivSure = var16;
      this.layerPlanAlert = var17;
      this.layerPlanDate = var18;
      this.layerPlanDateCp = var19;
      this.layerPlanDateSelect = var20;
      this.llPlanContent = var21;
      this.nsvRoot = var22;
      this.spaceEnd = var23;
      this.spaceStart = var24;
      this.tvNoteRemind = var25;
      this.tvPlanAlert = var26;
      this.tvPlanAlertClose = var27;
      this.tvPlanDateEnd = var28;
      this.tvPlanDateEndLabel = var29;
      this.tvPlanDateLabel = var30;
      this.tvPlanDateLabelCp = var31;
      this.tvPlanDateSelect = var32;
      this.tvPlanDateStart = var33;
      this.tvPlanDateStartLabel = var34;
      this.tvTitle = var35;
      this.viewDateClick = var36;
      this.viewDateNewClick = var37;
      this.viewPlanDateLine = var38;
   }

   public static ActivityAddWeekPlanBinding bind(View var0) {
      return bind(var0, DataBindingUtil.getDefaultComponent());
   }

   @Deprecated
   public static ActivityAddWeekPlanBinding bind(View var0, Object var1) {
      return (ActivityAddWeekPlanBinding)bind(var1, var0, 2131492898);
   }

   public static ActivityAddWeekPlanBinding inflate(LayoutInflater var0) {
      return inflate(var0, DataBindingUtil.getDefaultComponent());
   }

   public static ActivityAddWeekPlanBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2) {
      return inflate(var0, var1, var2, DataBindingUtil.getDefaultComponent());
   }

   @Deprecated
   public static ActivityAddWeekPlanBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2, Object var3) {
      return (ActivityAddWeekPlanBinding)ViewDataBinding.inflateInternal(var0, 2131492898, var1, var2, var3);
   }

   @Deprecated
   public static ActivityAddWeekPlanBinding inflate(LayoutInflater var0, Object var1) {
      return (ActivityAddWeekPlanBinding)ViewDataBinding.inflateInternal(var0, 2131492898, (ViewGroup)null, false, var1);
   }
}
