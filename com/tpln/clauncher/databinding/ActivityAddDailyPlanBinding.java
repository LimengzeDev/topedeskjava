package com.tpln.clauncher.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.Group;
import androidx.databinding.Bindable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;

public abstract class ActivityAddDailyPlanBinding extends ViewDataBinding {
   public final EditText etPlanName;
   public final Group gAlarm;
   public final Group gTimer;
   public final TextView iidEndMark;
   public final ImageView ivAlarmMusic;
   public final ImageView ivAlarmTime;
   public final ImageView ivAlarmToggle;
   public final ImageView ivBack;
   public final ImageView ivEditSure;
   public final ImageView ivIconSelector;
   public final ImageView ivParentToggle;
   public final ImageView ivSelectRepeat;
   public final ImageView ivSettingBg;
   public final ImageView ivSure;
   @Bindable
   protected Integer mFrom;
   public final TextView tvAlarm;
   public final TextView tvAlarmMusic;
   public final TextView tvAlarmMusicSpec;
   public final TextView tvAlarmTime;
   public final TextView tvAlarmTimeSpec;
   public final TextView tvDotTimer;
   public final TextView tvIsRepeat;
   public final TextView tvParentSight;
   public final TextView tvPeriodEndTimer;
   public final TextView tvPeriodStartTimer;
   public final TextView tvRepository;
   public final TextView tvSelectOption;
   public final TextView tvStartMark;
   public final TextView tvTextNum;
   public final TextView tvTitle;
   public final View vAlarm;
   public final View vLine;
   public final View vOption;
   public final View vOptionAlarm;
   public final View vTimeBg;

   protected ActivityAddDailyPlanBinding(Object var1, View var2, int var3, EditText var4, Group var5, Group var6, TextView var7, ImageView var8, ImageView var9, ImageView var10, ImageView var11, ImageView var12, ImageView var13, ImageView var14, ImageView var15, ImageView var16, ImageView var17, TextView var18, TextView var19, TextView var20, TextView var21, TextView var22, TextView var23, TextView var24, TextView var25, TextView var26, TextView var27, TextView var28, TextView var29, TextView var30, TextView var31, TextView var32, View var33, View var34, View var35, View var36, View var37) {
      super(var1, var2, var3);
      this.etPlanName = var4;
      this.gAlarm = var5;
      this.gTimer = var6;
      this.iidEndMark = var7;
      this.ivAlarmMusic = var8;
      this.ivAlarmTime = var9;
      this.ivAlarmToggle = var10;
      this.ivBack = var11;
      this.ivEditSure = var12;
      this.ivIconSelector = var13;
      this.ivParentToggle = var14;
      this.ivSelectRepeat = var15;
      this.ivSettingBg = var16;
      this.ivSure = var17;
      this.tvAlarm = var18;
      this.tvAlarmMusic = var19;
      this.tvAlarmMusicSpec = var20;
      this.tvAlarmTime = var21;
      this.tvAlarmTimeSpec = var22;
      this.tvDotTimer = var23;
      this.tvIsRepeat = var24;
      this.tvParentSight = var25;
      this.tvPeriodEndTimer = var26;
      this.tvPeriodStartTimer = var27;
      this.tvRepository = var28;
      this.tvSelectOption = var29;
      this.tvStartMark = var30;
      this.tvTextNum = var31;
      this.tvTitle = var32;
      this.vAlarm = var33;
      this.vLine = var34;
      this.vOption = var35;
      this.vOptionAlarm = var36;
      this.vTimeBg = var37;
   }

   public static ActivityAddDailyPlanBinding bind(View var0) {
      return bind(var0, DataBindingUtil.getDefaultComponent());
   }

   @Deprecated
   public static ActivityAddDailyPlanBinding bind(View var0, Object var1) {
      return (ActivityAddDailyPlanBinding)bind(var1, var0, 2131492895);
   }

   public static ActivityAddDailyPlanBinding inflate(LayoutInflater var0) {
      return inflate(var0, DataBindingUtil.getDefaultComponent());
   }

   public static ActivityAddDailyPlanBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2) {
      return inflate(var0, var1, var2, DataBindingUtil.getDefaultComponent());
   }

   @Deprecated
   public static ActivityAddDailyPlanBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2, Object var3) {
      return (ActivityAddDailyPlanBinding)ViewDataBinding.inflateInternal(var0, 2131492895, var1, var2, var3);
   }

   @Deprecated
   public static ActivityAddDailyPlanBinding inflate(LayoutInflater var0, Object var1) {
      return (ActivityAddDailyPlanBinding)ViewDataBinding.inflateInternal(var0, 2131492895, (ViewGroup)null, false, var1);
   }

   public Integer getFrom() {
      return this.mFrom;
   }

   public abstract void setFrom(Integer var1);
}
