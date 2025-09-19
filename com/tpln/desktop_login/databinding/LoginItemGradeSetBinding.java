package com.tpln.desktop_login.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.tpln.desktop_login.R;

public abstract class LoginItemGradeSetBinding extends ViewDataBinding {
   public final TextView tvGrade;

   protected LoginItemGradeSetBinding(Object var1, View var2, int var3, TextView var4) {
      super(var1, var2, var3);
      this.tvGrade = var4;
   }

   public static LoginItemGradeSetBinding bind(View var0) {
      return bind(var0, DataBindingUtil.getDefaultComponent());
   }

   @Deprecated
   public static LoginItemGradeSetBinding bind(View var0, Object var1) {
      return (LoginItemGradeSetBinding)bind(var1, var0, R.layout.login_item_grade_set);
   }

   public static LoginItemGradeSetBinding inflate(LayoutInflater var0) {
      return inflate(var0, DataBindingUtil.getDefaultComponent());
   }

   public static LoginItemGradeSetBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2) {
      return inflate(var0, var1, var2, DataBindingUtil.getDefaultComponent());
   }

   @Deprecated
   public static LoginItemGradeSetBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2, Object var3) {
      return (LoginItemGradeSetBinding)ViewDataBinding.inflateInternal(var0, R.layout.login_item_grade_set, var1, var2, var3);
   }

   @Deprecated
   public static LoginItemGradeSetBinding inflate(LayoutInflater var0, Object var1) {
      return (LoginItemGradeSetBinding)ViewDataBinding.inflateInternal(var0, R.layout.login_item_grade_set, (ViewGroup)null, false, var1);
   }
}
