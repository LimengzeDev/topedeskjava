package com.tpln.desktop_login.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.tpln.desktop_login.R;
import com.tpln.view.widget.EditTextWithSouGouInput;

public abstract class DialogSecurityQuestionCheckLayoutBinding extends ViewDataBinding {
   public final TextView cancel;
   public final TextView des;
   public final EditTextWithSouGouInput etLoginSecurityAnswer;
   public final ImageView ok;
   public final RelativeLayout rlContent;
   public final TextView title;

   protected DialogSecurityQuestionCheckLayoutBinding(Object var1, View var2, int var3, TextView var4, TextView var5, EditTextWithSouGouInput var6, ImageView var7, RelativeLayout var8, TextView var9) {
      super(var1, var2, var3);
      this.cancel = var4;
      this.des = var5;
      this.etLoginSecurityAnswer = var6;
      this.ok = var7;
      this.rlContent = var8;
      this.title = var9;
   }

   public static DialogSecurityQuestionCheckLayoutBinding bind(View var0) {
      return bind(var0, DataBindingUtil.getDefaultComponent());
   }

   @Deprecated
   public static DialogSecurityQuestionCheckLayoutBinding bind(View var0, Object var1) {
      return (DialogSecurityQuestionCheckLayoutBinding)bind(var1, var0, R.layout.dialog_security_question_check_layout);
   }

   public static DialogSecurityQuestionCheckLayoutBinding inflate(LayoutInflater var0) {
      return inflate(var0, DataBindingUtil.getDefaultComponent());
   }

   public static DialogSecurityQuestionCheckLayoutBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2) {
      return inflate(var0, var1, var2, DataBindingUtil.getDefaultComponent());
   }

   @Deprecated
   public static DialogSecurityQuestionCheckLayoutBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2, Object var3) {
      return (DialogSecurityQuestionCheckLayoutBinding)ViewDataBinding.inflateInternal(var0, R.layout.dialog_security_question_check_layout, var1, var2, var3);
   }

   @Deprecated
   public static DialogSecurityQuestionCheckLayoutBinding inflate(LayoutInflater var0, Object var1) {
      return (DialogSecurityQuestionCheckLayoutBinding)ViewDataBinding.inflateInternal(var0, R.layout.dialog_security_question_check_layout, (ViewGroup)null, false, var1);
   }
}
