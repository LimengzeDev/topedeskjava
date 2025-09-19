package com.tpln.desktop_login.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.tpln.desktop_login.R;

public abstract class SecurityPopLetterPwdQuestionBinding extends ViewDataBinding {
   public final RecyclerView recyclerView;

   protected SecurityPopLetterPwdQuestionBinding(Object var1, View var2, int var3, RecyclerView var4) {
      super(var1, var2, var3);
      this.recyclerView = var4;
   }

   public static SecurityPopLetterPwdQuestionBinding bind(View var0) {
      return bind(var0, DataBindingUtil.getDefaultComponent());
   }

   @Deprecated
   public static SecurityPopLetterPwdQuestionBinding bind(View var0, Object var1) {
      return (SecurityPopLetterPwdQuestionBinding)bind(var1, var0, R.layout.security_pop_letter_pwd_question);
   }

   public static SecurityPopLetterPwdQuestionBinding inflate(LayoutInflater var0) {
      return inflate(var0, DataBindingUtil.getDefaultComponent());
   }

   public static SecurityPopLetterPwdQuestionBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2) {
      return inflate(var0, var1, var2, DataBindingUtil.getDefaultComponent());
   }

   @Deprecated
   public static SecurityPopLetterPwdQuestionBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2, Object var3) {
      return (SecurityPopLetterPwdQuestionBinding)ViewDataBinding.inflateInternal(var0, R.layout.security_pop_letter_pwd_question, var1, var2, var3);
   }

   @Deprecated
   public static SecurityPopLetterPwdQuestionBinding inflate(LayoutInflater var0, Object var1) {
      return (SecurityPopLetterPwdQuestionBinding)ViewDataBinding.inflateInternal(var0, R.layout.security_pop_letter_pwd_question, (ViewGroup)null, false, var1);
   }
}
