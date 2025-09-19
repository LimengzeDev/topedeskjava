package com.tpln.msgpush.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.tpln.msgpush.R;

public abstract class MsgPushDialogDeleteBinding extends ViewDataBinding {
   public final Button btnDelete;
   public final ImageView ivClose;
   public final TextView tvTitle;

   protected MsgPushDialogDeleteBinding(Object var1, View var2, int var3, Button var4, ImageView var5, TextView var6) {
      super(var1, var2, var3);
      this.btnDelete = var4;
      this.ivClose = var5;
      this.tvTitle = var6;
   }

   public static MsgPushDialogDeleteBinding bind(View var0) {
      return bind(var0, DataBindingUtil.getDefaultComponent());
   }

   @Deprecated
   public static MsgPushDialogDeleteBinding bind(View var0, Object var1) {
      return (MsgPushDialogDeleteBinding)bind(var1, var0, R.layout.msg_push_dialog_delete);
   }

   public static MsgPushDialogDeleteBinding inflate(LayoutInflater var0) {
      return inflate(var0, DataBindingUtil.getDefaultComponent());
   }

   public static MsgPushDialogDeleteBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2) {
      return inflate(var0, var1, var2, DataBindingUtil.getDefaultComponent());
   }

   @Deprecated
   public static MsgPushDialogDeleteBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2, Object var3) {
      return (MsgPushDialogDeleteBinding)ViewDataBinding.inflateInternal(var0, R.layout.msg_push_dialog_delete, var1, var2, var3);
   }

   @Deprecated
   public static MsgPushDialogDeleteBinding inflate(LayoutInflater var0, Object var1) {
      return (MsgPushDialogDeleteBinding)ViewDataBinding.inflateInternal(var0, R.layout.msg_push_dialog_delete, (ViewGroup)null, false, var1);
   }
}
