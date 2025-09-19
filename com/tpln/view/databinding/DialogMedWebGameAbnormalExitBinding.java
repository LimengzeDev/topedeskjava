package com.tpln.view.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.tpln.view.R;

public abstract class DialogMedWebGameAbnormalExitBinding extends ViewDataBinding {
   public final TextView initiationReceiveTv;
   public final TextView initiationReceiveTvBtn;
   public final TextView initiationReceiveTvCancel;
   public final ImageView initiationTicketReceiveBg;
   public final ImageView ivClose;
   public final TextView tvTitle;

   protected DialogMedWebGameAbnormalExitBinding(Object var1, View var2, int var3, TextView var4, TextView var5, TextView var6, ImageView var7, ImageView var8, TextView var9) {
      super(var1, var2, var3);
      this.initiationReceiveTv = var4;
      this.initiationReceiveTvBtn = var5;
      this.initiationReceiveTvCancel = var6;
      this.initiationTicketReceiveBg = var7;
      this.ivClose = var8;
      this.tvTitle = var9;
   }

   public static DialogMedWebGameAbnormalExitBinding bind(View var0) {
      return bind(var0, DataBindingUtil.getDefaultComponent());
   }

   @Deprecated
   public static DialogMedWebGameAbnormalExitBinding bind(View var0, Object var1) {
      return (DialogMedWebGameAbnormalExitBinding)bind(var1, var0, R.layout.dialog_med_web_game_abnormal_exit);
   }

   public static DialogMedWebGameAbnormalExitBinding inflate(LayoutInflater var0) {
      return inflate(var0, DataBindingUtil.getDefaultComponent());
   }

   public static DialogMedWebGameAbnormalExitBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2) {
      return inflate(var0, var1, var2, DataBindingUtil.getDefaultComponent());
   }

   @Deprecated
   public static DialogMedWebGameAbnormalExitBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2, Object var3) {
      return (DialogMedWebGameAbnormalExitBinding)ViewDataBinding.inflateInternal(var0, R.layout.dialog_med_web_game_abnormal_exit, var1, var2, var3);
   }

   @Deprecated
   public static DialogMedWebGameAbnormalExitBinding inflate(LayoutInflater var0, Object var1) {
      return (DialogMedWebGameAbnormalExitBinding)ViewDataBinding.inflateInternal(var0, R.layout.dialog_med_web_game_abnormal_exit, (ViewGroup)null, false, var1);
   }
}
