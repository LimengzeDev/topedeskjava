package com.tpln.msgpush.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.Switch;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.tpln.msgpush.R;

public abstract class MsgPushDialogDisturbSetBinding extends ViewDataBinding {
   public final ConstraintLayout clRepeat;
   public final ImageView ivClose;
   public final RecyclerView rvDisturb;
   public final Switch swEnableAll;
   public final TextView tvRegularContent;
   public final TextView tvRepeatContent;
   public final TextView tvRepeatTitle;
   public final TextView tvTitle;

   protected MsgPushDialogDisturbSetBinding(Object var1, View var2, int var3, ConstraintLayout var4, ImageView var5, RecyclerView var6, Switch var7, TextView var8, TextView var9, TextView var10, TextView var11) {
      super(var1, var2, var3);
      this.clRepeat = var4;
      this.ivClose = var5;
      this.rvDisturb = var6;
      this.swEnableAll = var7;
      this.tvRegularContent = var8;
      this.tvRepeatContent = var9;
      this.tvRepeatTitle = var10;
      this.tvTitle = var11;
   }

   public static MsgPushDialogDisturbSetBinding bind(View var0) {
      return bind(var0, DataBindingUtil.getDefaultComponent());
   }

   @Deprecated
   public static MsgPushDialogDisturbSetBinding bind(View var0, Object var1) {
      return (MsgPushDialogDisturbSetBinding)bind(var1, var0, R.layout.msg_push_dialog_disturb_set);
   }

   public static MsgPushDialogDisturbSetBinding inflate(LayoutInflater var0) {
      return inflate(var0, DataBindingUtil.getDefaultComponent());
   }

   public static MsgPushDialogDisturbSetBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2) {
      return inflate(var0, var1, var2, DataBindingUtil.getDefaultComponent());
   }

   @Deprecated
   public static MsgPushDialogDisturbSetBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2, Object var3) {
      return (MsgPushDialogDisturbSetBinding)ViewDataBinding.inflateInternal(var0, R.layout.msg_push_dialog_disturb_set, var1, var2, var3);
   }

   @Deprecated
   public static MsgPushDialogDisturbSetBinding inflate(LayoutInflater var0, Object var1) {
      return (MsgPushDialogDisturbSetBinding)ViewDataBinding.inflateInternal(var0, R.layout.msg_push_dialog_disturb_set, (ViewGroup)null, false, var1);
   }
}
