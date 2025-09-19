package com.tpln.desktop_login.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.tpln.desktop_login.R;
import com.tpln.view.widget.EditTextWithSouGouInput;

public abstract class ActivitySecuritySetBinding extends ViewDataBinding {
   public final ConstraintLayout clRoot;
   public final FrameLayout flBg;
   public final ImageView ivBack;
   public final ImageView ivSelector;
   public final EditTextWithSouGouInput tpLoginUpdateEncryptedEditAn;
   public final TextView tpLoginUpdateEncryptedEditOp;
   public final TextView tvTitle;
   public final TextView updateBtn;
   public final TextView updateEncryptedDesc;
   public final TextView updateEncryptedDescAn;
   public final TextView updateEncryptedDescOp;

   protected ActivitySecuritySetBinding(Object var1, View var2, int var3, ConstraintLayout var4, FrameLayout var5, ImageView var6, ImageView var7, EditTextWithSouGouInput var8, TextView var9, TextView var10, TextView var11, TextView var12, TextView var13, TextView var14) {
      super(var1, var2, var3);
      this.clRoot = var4;
      this.flBg = var5;
      this.ivBack = var6;
      this.ivSelector = var7;
      this.tpLoginUpdateEncryptedEditAn = var8;
      this.tpLoginUpdateEncryptedEditOp = var9;
      this.tvTitle = var10;
      this.updateBtn = var11;
      this.updateEncryptedDesc = var12;
      this.updateEncryptedDescAn = var13;
      this.updateEncryptedDescOp = var14;
   }

   public static ActivitySecuritySetBinding bind(View var0) {
      return bind(var0, DataBindingUtil.getDefaultComponent());
   }

   @Deprecated
   public static ActivitySecuritySetBinding bind(View var0, Object var1) {
      return (ActivitySecuritySetBinding)bind(var1, var0, R.layout.activity_security_set);
   }

   public static ActivitySecuritySetBinding inflate(LayoutInflater var0) {
      return inflate(var0, DataBindingUtil.getDefaultComponent());
   }

   public static ActivitySecuritySetBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2) {
      return inflate(var0, var1, var2, DataBindingUtil.getDefaultComponent());
   }

   @Deprecated
   public static ActivitySecuritySetBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2, Object var3) {
      return (ActivitySecuritySetBinding)ViewDataBinding.inflateInternal(var0, R.layout.activity_security_set, var1, var2, var3);
   }

   @Deprecated
   public static ActivitySecuritySetBinding inflate(LayoutInflater var0, Object var1) {
      return (ActivitySecuritySetBinding)ViewDataBinding.inflateInternal(var0, R.layout.activity_security_set, (ViewGroup)null, false, var1);
   }
}
