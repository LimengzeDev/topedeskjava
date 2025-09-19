package com.tpln.clauncher.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;

public abstract class ActivityAddEnReadWeekPlanBinding extends ViewDataBinding {
   public final EditText etReadNum;
   public final EditText etReadTimeHour;
   public final EditText etReadTimeMin;
   public final ImageView ivBack;
   public final ImageView ivReadNumSelect;
   public final ImageView ivReadTimeSelect;
   public final ImageView ivSure;
   public final LinearLayout llRemindTips;
   public final TextView tvArticleName;
   public final TextView tvNoRemindTip;
   public final TextView tvReadNumTitle;
   public final TextView tvReadNumUnit;
   public final TextView tvReadTimeTitle;
   public final TextView tvReadTimeUnit;
   public final TextView tvReadTimeUnitH;
   public final TextView tvTime2hour;
   public final TextView tvTime4hour;
   public final TextView tvTime8hour;
   public final TextView tvTitle;
   public final View viewStartArticle;

   protected ActivityAddEnReadWeekPlanBinding(Object var1, View var2, int var3, EditText var4, EditText var5, EditText var6, ImageView var7, ImageView var8, ImageView var9, ImageView var10, LinearLayout var11, TextView var12, TextView var13, TextView var14, TextView var15, TextView var16, TextView var17, TextView var18, TextView var19, TextView var20, TextView var21, TextView var22, View var23) {
      super(var1, var2, var3);
      this.etReadNum = var4;
      this.etReadTimeHour = var5;
      this.etReadTimeMin = var6;
      this.ivBack = var7;
      this.ivReadNumSelect = var8;
      this.ivReadTimeSelect = var9;
      this.ivSure = var10;
      this.llRemindTips = var11;
      this.tvArticleName = var12;
      this.tvNoRemindTip = var13;
      this.tvReadNumTitle = var14;
      this.tvReadNumUnit = var15;
      this.tvReadTimeTitle = var16;
      this.tvReadTimeUnit = var17;
      this.tvReadTimeUnitH = var18;
      this.tvTime2hour = var19;
      this.tvTime4hour = var20;
      this.tvTime8hour = var21;
      this.tvTitle = var22;
      this.viewStartArticle = var23;
   }

   public static ActivityAddEnReadWeekPlanBinding bind(View var0) {
      return bind(var0, DataBindingUtil.getDefaultComponent());
   }

   @Deprecated
   public static ActivityAddEnReadWeekPlanBinding bind(View var0, Object var1) {
      return (ActivityAddEnReadWeekPlanBinding)bind(var1, var0, 2131492896);
   }

   public static ActivityAddEnReadWeekPlanBinding inflate(LayoutInflater var0) {
      return inflate(var0, DataBindingUtil.getDefaultComponent());
   }

   public static ActivityAddEnReadWeekPlanBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2) {
      return inflate(var0, var1, var2, DataBindingUtil.getDefaultComponent());
   }

   @Deprecated
   public static ActivityAddEnReadWeekPlanBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2, Object var3) {
      return (ActivityAddEnReadWeekPlanBinding)ViewDataBinding.inflateInternal(var0, 2131492896, var1, var2, var3);
   }

   @Deprecated
   public static ActivityAddEnReadWeekPlanBinding inflate(LayoutInflater var0, Object var1) {
      return (ActivityAddEnReadWeekPlanBinding)ViewDataBinding.inflateInternal(var0, 2131492896, (ViewGroup)null, false, var1);
   }
}
