package com.tpln.msgpush.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.tpln.msgpush.R;

public abstract class MsgPushDialogAddWeekBinding extends ViewDataBinding {
   public final Button btnCommit;
   public final CheckBox cbWeek1;
   public final CheckBox cbWeek2;
   public final CheckBox cbWeek3;
   public final CheckBox cbWeek4;
   public final CheckBox cbWeek5;
   public final CheckBox cbWeek6;
   public final CheckBox cbWeek7;
   public final ConstraintLayout clWeek1;
   public final ConstraintLayout clWeek2;
   public final ConstraintLayout clWeek3;
   public final ConstraintLayout clWeek4;
   public final ConstraintLayout clWeek5;
   public final ConstraintLayout clWeek6;
   public final ConstraintLayout clWeek7;
   public final ImageView ivClose;
   public final TextView tvTitle;
   public final TextView tvWeekTitle1;
   public final TextView tvWeekTitle2;
   public final TextView tvWeekTitle3;
   public final TextView tvWeekTitle4;
   public final TextView tvWeekTitle5;
   public final TextView tvWeekTitle6;
   public final TextView tvWeekTitle7;

   protected MsgPushDialogAddWeekBinding(Object var1, View var2, int var3, Button var4, CheckBox var5, CheckBox var6, CheckBox var7, CheckBox var8, CheckBox var9, CheckBox var10, CheckBox var11, ConstraintLayout var12, ConstraintLayout var13, ConstraintLayout var14, ConstraintLayout var15, ConstraintLayout var16, ConstraintLayout var17, ConstraintLayout var18, ImageView var19, TextView var20, TextView var21, TextView var22, TextView var23, TextView var24, TextView var25, TextView var26, TextView var27) {
      super(var1, var2, var3);
      this.btnCommit = var4;
      this.cbWeek1 = var5;
      this.cbWeek2 = var6;
      this.cbWeek3 = var7;
      this.cbWeek4 = var8;
      this.cbWeek5 = var9;
      this.cbWeek6 = var10;
      this.cbWeek7 = var11;
      this.clWeek1 = var12;
      this.clWeek2 = var13;
      this.clWeek3 = var14;
      this.clWeek4 = var15;
      this.clWeek5 = var16;
      this.clWeek6 = var17;
      this.clWeek7 = var18;
      this.ivClose = var19;
      this.tvTitle = var20;
      this.tvWeekTitle1 = var21;
      this.tvWeekTitle2 = var22;
      this.tvWeekTitle3 = var23;
      this.tvWeekTitle4 = var24;
      this.tvWeekTitle5 = var25;
      this.tvWeekTitle6 = var26;
      this.tvWeekTitle7 = var27;
   }

   public static MsgPushDialogAddWeekBinding bind(View var0) {
      return bind(var0, DataBindingUtil.getDefaultComponent());
   }

   @Deprecated
   public static MsgPushDialogAddWeekBinding bind(View var0, Object var1) {
      return (MsgPushDialogAddWeekBinding)bind(var1, var0, R.layout.msg_push_dialog_add_week);
   }

   public static MsgPushDialogAddWeekBinding inflate(LayoutInflater var0) {
      return inflate(var0, DataBindingUtil.getDefaultComponent());
   }

   public static MsgPushDialogAddWeekBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2) {
      return inflate(var0, var1, var2, DataBindingUtil.getDefaultComponent());
   }

   @Deprecated
   public static MsgPushDialogAddWeekBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2, Object var3) {
      return (MsgPushDialogAddWeekBinding)ViewDataBinding.inflateInternal(var0, R.layout.msg_push_dialog_add_week, var1, var2, var3);
   }

   @Deprecated
   public static MsgPushDialogAddWeekBinding inflate(LayoutInflater var0, Object var1) {
      return (MsgPushDialogAddWeekBinding)ViewDataBinding.inflateInternal(var0, R.layout.msg_push_dialog_add_week, (ViewGroup)null, false, var1);
   }
}
