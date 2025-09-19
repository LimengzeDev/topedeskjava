package com.tpln.clauncher.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.Group;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.tpln.view.widget.xrecyclerview.XRecyclerView;

public abstract class LauncherDialogCommentMessageBinding extends ViewDataBinding {
   public final Group groupCommentDetail;
   public final Group groupDataTip;
   public final ImageView ivClose;
   public final ImageView ivLeft;
   public final TextView tvModify;
   public final TextView tvNext;
   public final TextView tvNoData;
   public final TextView tvPrev;
   public final TextView tvTip;
   public final TextView tvTitle;
   public final TextView tvWeekCommentContent;
   public final TextView tvWeekContent;
   public final TextView tvWeekTeacher;
   public final TextView tvWeekTime;
   public final View vLine;
   public final View vLineLeft;
   public final View vLineRight;
   public final XRecyclerView xrvComment;

   protected LauncherDialogCommentMessageBinding(Object var1, View var2, int var3, Group var4, Group var5, ImageView var6, ImageView var7, TextView var8, TextView var9, TextView var10, TextView var11, TextView var12, TextView var13, TextView var14, TextView var15, TextView var16, TextView var17, View var18, View var19, View var20, XRecyclerView var21) {
      super(var1, var2, var3);
      this.groupCommentDetail = var4;
      this.groupDataTip = var5;
      this.ivClose = var6;
      this.ivLeft = var7;
      this.tvModify = var8;
      this.tvNext = var9;
      this.tvNoData = var10;
      this.tvPrev = var11;
      this.tvTip = var12;
      this.tvTitle = var13;
      this.tvWeekCommentContent = var14;
      this.tvWeekContent = var15;
      this.tvWeekTeacher = var16;
      this.tvWeekTime = var17;
      this.vLine = var18;
      this.vLineLeft = var19;
      this.vLineRight = var20;
      this.xrvComment = var21;
   }

   public static LauncherDialogCommentMessageBinding bind(View var0) {
      return bind(var0, DataBindingUtil.getDefaultComponent());
   }

   @Deprecated
   public static LauncherDialogCommentMessageBinding bind(View var0, Object var1) {
      return (LauncherDialogCommentMessageBinding)bind(var1, var0, 2131493071);
   }

   public static LauncherDialogCommentMessageBinding inflate(LayoutInflater var0) {
      return inflate(var0, DataBindingUtil.getDefaultComponent());
   }

   public static LauncherDialogCommentMessageBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2) {
      return inflate(var0, var1, var2, DataBindingUtil.getDefaultComponent());
   }

   @Deprecated
   public static LauncherDialogCommentMessageBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2, Object var3) {
      return (LauncherDialogCommentMessageBinding)ViewDataBinding.inflateInternal(var0, 2131493071, var1, var2, var3);
   }

   @Deprecated
   public static LauncherDialogCommentMessageBinding inflate(LayoutInflater var0, Object var1) {
      return (LauncherDialogCommentMessageBinding)ViewDataBinding.inflateInternal(var0, 2131493071, (ViewGroup)null, false, var1);
   }
}
