package com.tpln.desktop_login.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.tpln.desktop_login.R;

public abstract class DialogPayRenewalDialogBinding extends ViewDataBinding {
   public final ConstraintLayout clContent;
   public final Group groupExpireContent;
   public final Group groupQrCodeContent;
   public final ImageView ivQrCode;
   public final TextView tvContent;
   public final TextView tvLeftBtn;
   public final TextView tvQrBtn;
   public final TextView tvQrCodeContent;
   public final TextView tvRightBtn;
   public final TextView tvTip;
   public final TextView tvTitle;

   protected DialogPayRenewalDialogBinding(Object var1, View var2, int var3, ConstraintLayout var4, Group var5, Group var6, ImageView var7, TextView var8, TextView var9, TextView var10, TextView var11, TextView var12, TextView var13, TextView var14) {
      super(var1, var2, var3);
      this.clContent = var4;
      this.groupExpireContent = var5;
      this.groupQrCodeContent = var6;
      this.ivQrCode = var7;
      this.tvContent = var8;
      this.tvLeftBtn = var9;
      this.tvQrBtn = var10;
      this.tvQrCodeContent = var11;
      this.tvRightBtn = var12;
      this.tvTip = var13;
      this.tvTitle = var14;
   }

   public static DialogPayRenewalDialogBinding bind(View var0) {
      return bind(var0, DataBindingUtil.getDefaultComponent());
   }

   @Deprecated
   public static DialogPayRenewalDialogBinding bind(View var0, Object var1) {
      return (DialogPayRenewalDialogBinding)bind(var1, var0, R.layout.dialog_pay_renewal_dialog);
   }

   public static DialogPayRenewalDialogBinding inflate(LayoutInflater var0) {
      return inflate(var0, DataBindingUtil.getDefaultComponent());
   }

   public static DialogPayRenewalDialogBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2) {
      return inflate(var0, var1, var2, DataBindingUtil.getDefaultComponent());
   }

   @Deprecated
   public static DialogPayRenewalDialogBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2, Object var3) {
      return (DialogPayRenewalDialogBinding)ViewDataBinding.inflateInternal(var0, R.layout.dialog_pay_renewal_dialog, var1, var2, var3);
   }

   @Deprecated
   public static DialogPayRenewalDialogBinding inflate(LayoutInflater var0, Object var1) {
      return (DialogPayRenewalDialogBinding)ViewDataBinding.inflateInternal(var0, R.layout.dialog_pay_renewal_dialog, (ViewGroup)null, false, var1);
   }
}
