package com.tpln.msgpush.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.tpln.msgpush.R;

public abstract class MsgPushDialogDisturbAddEditBinding extends ViewDataBinding {
   public final Button btnCommit;
   public final Button btnDelete;
   public final ConstraintLayout clEnd;
   public final ConstraintLayout clRepeat;
   public final ConstraintLayout clStart;
   public final ImageView ivClose;
   public final TextView tvEndContent;
   public final TextView tvEndTitle;
   public final TextView tvRepeatContent;
   public final TextView tvRepeatTitle;
   public final TextView tvStartContent;
   public final TextView tvStartTitle;
   public final TextView tvTitle;

   protected MsgPushDialogDisturbAddEditBinding(Object var1, View var2, int var3, Button var4, Button var5, ConstraintLayout var6, ConstraintLayout var7, ConstraintLayout var8, ImageView var9, TextView var10, TextView var11, TextView var12, TextView var13, TextView var14, TextView var15, TextView var16) {
      super(var1, var2, var3);
      this.btnCommit = var4;
      this.btnDelete = var5;
      this.clEnd = var6;
      this.clRepeat = var7;
      this.clStart = var8;
      this.ivClose = var9;
      this.tvEndContent = var10;
      this.tvEndTitle = var11;
      this.tvRepeatContent = var12;
      this.tvRepeatTitle = var13;
      this.tvStartContent = var14;
      this.tvStartTitle = var15;
      this.tvTitle = var16;
   }

   public static MsgPushDialogDisturbAddEditBinding bind(View var0) {
      return bind(var0, DataBindingUtil.getDefaultComponent());
   }

   @Deprecated
   public static MsgPushDialogDisturbAddEditBinding bind(View var0, Object var1) {
      return (MsgPushDialogDisturbAddEditBinding)bind(var1, var0, R.layout.msg_push_dialog_disturb_add_edit);
   }

   public static MsgPushDialogDisturbAddEditBinding inflate(LayoutInflater var0) {
      return inflate(var0, DataBindingUtil.getDefaultComponent());
   }

   public static MsgPushDialogDisturbAddEditBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2) {
      return inflate(var0, var1, var2, DataBindingUtil.getDefaultComponent());
   }

   @Deprecated
   public static MsgPushDialogDisturbAddEditBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2, Object var3) {
      return (MsgPushDialogDisturbAddEditBinding)ViewDataBinding.inflateInternal(var0, R.layout.msg_push_dialog_disturb_add_edit, var1, var2, var3);
   }

   @Deprecated
   public static MsgPushDialogDisturbAddEditBinding inflate(LayoutInflater var0, Object var1) {
      return (MsgPushDialogDisturbAddEditBinding)ViewDataBinding.inflateInternal(var0, R.layout.msg_push_dialog_disturb_add_edit, (ViewGroup)null, false, var1);
   }
}
