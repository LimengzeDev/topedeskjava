package com.tpln.msgpush.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.contrarywind.view.WheelView;
import com.tpln.msgpush.R;

public abstract class MsgPushDialogTimePickerBinding extends ViewDataBinding {
   public final Button btnCommit;
   public final ImageView ivClose;
   public final TextView tvTitle;
   public final View vInd;
   public final WheelView weHour;
   public final WheelView weMinute;
   public final WheelView weTime;

   protected MsgPushDialogTimePickerBinding(Object var1, View var2, int var3, Button var4, ImageView var5, TextView var6, View var7, WheelView var8, WheelView var9, WheelView var10) {
      super(var1, var2, var3);
      this.btnCommit = var4;
      this.ivClose = var5;
      this.tvTitle = var6;
      this.vInd = var7;
      this.weHour = var8;
      this.weMinute = var9;
      this.weTime = var10;
   }

   public static MsgPushDialogTimePickerBinding bind(View var0) {
      return bind(var0, DataBindingUtil.getDefaultComponent());
   }

   @Deprecated
   public static MsgPushDialogTimePickerBinding bind(View var0, Object var1) {
      return (MsgPushDialogTimePickerBinding)bind(var1, var0, R.layout.msg_push_dialog_time_picker);
   }

   public static MsgPushDialogTimePickerBinding inflate(LayoutInflater var0) {
      return inflate(var0, DataBindingUtil.getDefaultComponent());
   }

   public static MsgPushDialogTimePickerBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2) {
      return inflate(var0, var1, var2, DataBindingUtil.getDefaultComponent());
   }

   @Deprecated
   public static MsgPushDialogTimePickerBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2, Object var3) {
      return (MsgPushDialogTimePickerBinding)ViewDataBinding.inflateInternal(var0, R.layout.msg_push_dialog_time_picker, var1, var2, var3);
   }

   @Deprecated
   public static MsgPushDialogTimePickerBinding inflate(LayoutInflater var0, Object var1) {
      return (MsgPushDialogTimePickerBinding)ViewDataBinding.inflateInternal(var0, R.layout.msg_push_dialog_time_picker, (ViewGroup)null, false, var1);
   }
}
