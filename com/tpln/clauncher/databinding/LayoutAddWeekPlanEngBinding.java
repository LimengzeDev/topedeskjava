package com.tpln.clauncher.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.helper.widget.Layer;
import androidx.constraintlayout.widget.Group;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.tpln.clauncher.view.SlideDeleteRecyclerView;

public abstract class LayoutAddWeekPlanEngBinding extends ViewDataBinding {
   public final Group groupAddBook;
   public final Group groupAddVisual;
   public final Group groupSecNoTitle;
   public final ImageView ivSubjectSec;
   public final Layer layerAddSec;
   public final Layer layerAddSecBook;
   public final Layer layerAddSecVisual;
   public final Layer layerSec;
   public final Layer layerSecTitle;
   public final SlideDeleteRecyclerView rvResourceSec;
   public final TextView tvAddSec;
   public final TextView tvAddSecBook;
   public final TextView tvAddSecVisual;
   public final ImageView tvSubjectArrowSec;
   public final ImageView tvSubjectArrowSecBook;
   public final ImageView tvSubjectArrowSecVisual;
   public final TextView tvSubjectNameSec;
   public final TextView tvSubjectProgressSec;
   public final View viewAddSec;
   public final View viewAddSecBook;
   public final View viewAddSecVisual;
   public final View viewAddStartSec;
   public final View viewAddStartSecBook;
   public final View viewAddStartSecVisual;
   public final View viewBottomSpace;

   protected LayoutAddWeekPlanEngBinding(Object var1, View var2, int var3, Group var4, Group var5, Group var6, ImageView var7, Layer var8, Layer var9, Layer var10, Layer var11, Layer var12, SlideDeleteRecyclerView var13, TextView var14, TextView var15, TextView var16, ImageView var17, ImageView var18, ImageView var19, TextView var20, TextView var21, View var22, View var23, View var24, View var25, View var26, View var27, View var28) {
      super(var1, var2, var3);
      this.groupAddBook = var4;
      this.groupAddVisual = var5;
      this.groupSecNoTitle = var6;
      this.ivSubjectSec = var7;
      this.layerAddSec = var8;
      this.layerAddSecBook = var9;
      this.layerAddSecVisual = var10;
      this.layerSec = var11;
      this.layerSecTitle = var12;
      this.rvResourceSec = var13;
      this.tvAddSec = var14;
      this.tvAddSecBook = var15;
      this.tvAddSecVisual = var16;
      this.tvSubjectArrowSec = var17;
      this.tvSubjectArrowSecBook = var18;
      this.tvSubjectArrowSecVisual = var19;
      this.tvSubjectNameSec = var20;
      this.tvSubjectProgressSec = var21;
      this.viewAddSec = var22;
      this.viewAddSecBook = var23;
      this.viewAddSecVisual = var24;
      this.viewAddStartSec = var25;
      this.viewAddStartSecBook = var26;
      this.viewAddStartSecVisual = var27;
      this.viewBottomSpace = var28;
   }

   public static LayoutAddWeekPlanEngBinding bind(View var0) {
      return bind(var0, DataBindingUtil.getDefaultComponent());
   }

   @Deprecated
   public static LayoutAddWeekPlanEngBinding bind(View var0, Object var1) {
      return (LayoutAddWeekPlanEngBinding)bind(var1, var0, 2131493080);
   }

   public static LayoutAddWeekPlanEngBinding inflate(LayoutInflater var0) {
      return inflate(var0, DataBindingUtil.getDefaultComponent());
   }

   public static LayoutAddWeekPlanEngBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2) {
      return inflate(var0, var1, var2, DataBindingUtil.getDefaultComponent());
   }

   @Deprecated
   public static LayoutAddWeekPlanEngBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2, Object var3) {
      return (LayoutAddWeekPlanEngBinding)ViewDataBinding.inflateInternal(var0, 2131493080, var1, var2, var3);
   }

   @Deprecated
   public static LayoutAddWeekPlanEngBinding inflate(LayoutInflater var0, Object var1) {
      return (LayoutAddWeekPlanEngBinding)ViewDataBinding.inflateInternal(var0, 2131493080, (ViewGroup)null, false, var1);
   }
}
