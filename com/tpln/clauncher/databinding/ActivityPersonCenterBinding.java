package com.tpln.clauncher.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.Bindable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.tpln.clauncher.viewmodel.PersonCenterViewModel;

public abstract class ActivityPersonCenterBinding extends ViewDataBinding {
   public final FrameLayout btmLayout;
   public final ImageView imgHeader;
   public final LinearLayoutCompat llClearCache;
   @Bindable
   protected PersonCenterViewModel mViewModel;
   public final ConstraintLayout rootCl;
   public final FrameLayout slLogout;
   public final FrameLayout topLayout;
   public final TextView tvAboutUs;
   public final TextView tvAccountInfo;
   public final TextView tvAccountRecharge;
   public final TextView tvAge;
   public final TextView tvArea;
   public final TextView tvClearCache;
   public final TextView tvClearCacheLabel;
   public final TextView tvContactUs;
   public final TextView tvEyeProtect;
   public final TextView tvGrade;
   public final TextView tvJacoco;
   public final TextView tvLanguage;
   public final TextView tvPswSet;
   public final TextView tvSex;
   public final TextView tvSystemUpdate;
   public final View tvSystemUpdateLine;
   public final TextView tvUserName;
   public final View vAccountInvalidRedDot;
   public final View vAccountRechargeLine;
   public final View vLanguageLine;
   public final View viewLineAccount;
   public final View viewLineClearCache;
   public final View viewLineContactUs;
   public final View viewLineEyeProtect;
   public final View viewLinePswSet;

   protected ActivityPersonCenterBinding(Object var1, View var2, int var3, FrameLayout var4, ImageView var5, LinearLayoutCompat var6, ConstraintLayout var7, FrameLayout var8, FrameLayout var9, TextView var10, TextView var11, TextView var12, TextView var13, TextView var14, TextView var15, TextView var16, TextView var17, TextView var18, TextView var19, TextView var20, TextView var21, TextView var22, TextView var23, TextView var24, View var25, TextView var26, View var27, View var28, View var29, View var30, View var31, View var32, View var33, View var34) {
      super(var1, var2, var3);
      this.btmLayout = var4;
      this.imgHeader = var5;
      this.llClearCache = var6;
      this.rootCl = var7;
      this.slLogout = var8;
      this.topLayout = var9;
      this.tvAboutUs = var10;
      this.tvAccountInfo = var11;
      this.tvAccountRecharge = var12;
      this.tvAge = var13;
      this.tvArea = var14;
      this.tvClearCache = var15;
      this.tvClearCacheLabel = var16;
      this.tvContactUs = var17;
      this.tvEyeProtect = var18;
      this.tvGrade = var19;
      this.tvJacoco = var20;
      this.tvLanguage = var21;
      this.tvPswSet = var22;
      this.tvSex = var23;
      this.tvSystemUpdate = var24;
      this.tvSystemUpdateLine = var25;
      this.tvUserName = var26;
      this.vAccountInvalidRedDot = var27;
      this.vAccountRechargeLine = var28;
      this.vLanguageLine = var29;
      this.viewLineAccount = var30;
      this.viewLineClearCache = var31;
      this.viewLineContactUs = var32;
      this.viewLineEyeProtect = var33;
      this.viewLinePswSet = var34;
   }

   public static ActivityPersonCenterBinding bind(View var0) {
      return bind(var0, DataBindingUtil.getDefaultComponent());
   }

   @Deprecated
   public static ActivityPersonCenterBinding bind(View var0, Object var1) {
      return (ActivityPersonCenterBinding)bind(var1, var0, 2131492917);
   }

   public static ActivityPersonCenterBinding inflate(LayoutInflater var0) {
      return inflate(var0, DataBindingUtil.getDefaultComponent());
   }

   public static ActivityPersonCenterBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2) {
      return inflate(var0, var1, var2, DataBindingUtil.getDefaultComponent());
   }

   @Deprecated
   public static ActivityPersonCenterBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2, Object var3) {
      return (ActivityPersonCenterBinding)ViewDataBinding.inflateInternal(var0, 2131492917, var1, var2, var3);
   }

   @Deprecated
   public static ActivityPersonCenterBinding inflate(LayoutInflater var0, Object var1) {
      return (ActivityPersonCenterBinding)ViewDataBinding.inflateInternal(var0, 2131492917, (ViewGroup)null, false, var1);
   }

   public PersonCenterViewModel getViewModel() {
      return this.mViewModel;
   }

   public abstract void setViewModel(PersonCenterViewModel var1);
}
