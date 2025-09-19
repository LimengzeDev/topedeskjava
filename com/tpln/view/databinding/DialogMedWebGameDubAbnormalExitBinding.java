package com.tpln.view.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.tpln.view.R;

public abstract class DialogMedWebGameDubAbnormalExitBinding extends ViewDataBinding {
   public final TextView initiationReceiveTvBtn;
   public final TextView initiationReceiveTvCancel;
   public final ImageView initiationTicketReceiveBg;
   public final ImageView ivClose;
   public final TextView tvTitle;

   protected DialogMedWebGameDubAbnormalExitBinding(Object var1, View var2, int var3, TextView var4, TextView var5, ImageView var6, ImageView var7, TextView var8) {
      super(var1, var2, var3);
      this.initiationReceiveTvBtn = var4;
      this.initiationReceiveTvCancel = var5;
      this.initiationTicketReceiveBg = var6;
      this.ivClose = var7;
      this.tvTitle = var8;
   }

   public static DialogMedWebGameDubAbnormalExitBinding bind(View var0) {
      return bind(var0, DataBindingUtil.getDefaultComponent());
   }

   @Deprecated
   public static DialogMedWebGameDubAbnormalExitBinding bind(View var0, Object var1) {
      return (DialogMedWebGameDubAbnormalExitBinding)bind(var1, var0, R.layout.dialog_med_web_game_dub_abnormal_exit);
   }

   public static DialogMedWebGameDubAbnormalExitBinding inflate(LayoutInflater var0) {
      return inflate(var0, DataBindingUtil.getDefaultComponent());
   }

   public static DialogMedWebGameDubAbnormalExitBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2) {
      return inflate(var0, var1, var2, DataBindingUtil.getDefaultComponent());
   }

   @Deprecated
   public static DialogMedWebGameDubAbnormalExitBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2, Object var3) {
      return (DialogMedWebGameDubAbnormalExitBinding)ViewDataBinding.inflateInternal(var0, R.layout.dialog_med_web_game_dub_abnormal_exit, var1, var2, var3);
   }

   @Deprecated
   public static DialogMedWebGameDubAbnormalExitBinding inflate(LayoutInflater var0, Object var1) {
      return (DialogMedWebGameDubAbnormalExitBinding)ViewDataBinding.inflateInternal(var0, R.layout.dialog_med_web_game_dub_abnormal_exit, (ViewGroup)null, false, var1);
   }
}
